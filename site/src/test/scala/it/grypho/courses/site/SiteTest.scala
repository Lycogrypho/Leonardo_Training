package it.grypho.courses.site

import java.nio.charset.StandardCharsets.UTF_8
import java.nio.file.{Files, Path}
import org.scalatest.LoneElement
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

/** Pins the two site steps on a miniature of mdoc's output: a course folder with two lessons, a
 *  comic, a prompt and the introduction. */
class SiteTest extends AnyFlatSpec with Matchers with LoneElement:

  private def page(title: String, permalink: String, body: String): String =
    s"---\ntitle: \"$title\"\npermalink: $permalink\n---\n\n$body\n"

  /** A fresh miniature site; `extra` adds or replaces files by relative path. */
  private def site(extra: (String, String)*): Path =
    val root = Files.createTempDirectory("site")
    val files = Map(
      "0 - Introduction/00 - Introduction.md" ->
        page("Introduction", "/", "[How to study](01%20-%20How%20to%20study.md)"),
      "0 - Introduction/01 - How to study.md" -> page("How to study", "/how-to-study/", "Text."),
      "1 - F/LA - L/LA - 01A - Vectors.md" ->
        page("LA 01A", "/la/01a/", "![comic](LA%20-%2001A%20-%20Comic.svg)\n\n[next](../01b/) [study](../../how-to-study/)"),
      "1 - F/LA - L/LA - 01A - Comic.svg" -> "<svg/>",
      "1 - F/LA - L/LA - 01B - Products.md" ->
        page("LA 01B", "/la/01b/", "![comic](LA%20-%2001B%20-%20Comic.svg)\n\n[back](../01a/#goal)"),
      "1 - F/LA - L/LA - 01B - Comic.svg" -> "<svg/>"
    ) ++ extra
    files.foreach { (name, text) =>
      val f = root.resolve(name)
      Files.createDirectories(f.getParent)
      Files.writeString(f, text, UTF_8)
    }
    root

  private def assembled(root: Path): (Vector[String], Int) =
    Supporting.place(root, Site.walk(root).filter(_.toString.endsWith(".md")).map(Page.read))
    Links.offences(root)

  "frontMatterOf" should "read flat keys and strip quotes" in {
    Page.frontMatterOf(page("LA 01A - Vectors: a start", "/la/01a/", "x: y")) shouldBe
      Map("title" -> "LA 01A - Vectors: a start", "permalink" -> "/la/01a/")
  }

  it should "find none on a page that does not open with it" in {
    Page.frontMatterOf("# Title\n\n---\n") shouldBe Map.empty
  }

  "lessonOf" should "take the code and number, letter included" in {
    Supporting.lessonOf("LA - 01A - Comic.svg") shouldBe Some("LA - 01A")
    Supporting.lessonOf("LA - 10 - Comic.svg") shouldBe Some("LA - 10")
    Supporting.lessonOf("LA - 06A_2 - Comic.png") shouldBe Some("LA - 06A")
    Supporting.lessonOf("00 - Introduction.md") shouldBe None
  }

  "place" should "move each comic to its own lesson's permalink, and only there" in {
    val root = site()
    assembled(root)
    Files.exists(root.resolve("la/01a/LA - 01A - Comic.svg")) shouldBe true
    Files.exists(root.resolve("la/01b/LA - 01B - Comic.svg")) shouldBe true
    Files.exists(root.resolve("1 - F/LA - L/LA - 01A - Comic.svg")) shouldBe false
  }

  it should "drop a lesson's picture that no page links, rather than publish it" in {
    val root = site("1 - F/LA - L/LA - 01A_1 - Comic.png" -> "png", "1 - F/LA - L/LA - 01B - Comic_v2.png" -> "png")
    assembled(root)
    Site.walk(root).map(_.getFileName.toString).filter(_.endsWith(".png")) shouldBe empty
    Files.exists(root.resolve("la/01a/LA - 01A - Comic.svg")) shouldBe true
  }

  it should "keep a picture that another lesson links" in {
    val root = site(
      "1 - F/LA - L/LA - 01A_1 - Comic.png" -> "png",
      "1 - F/LA - L/LA - 01B - Products.md" ->
        page("LA 01B", "/la/01b/", "![comic](LA%20-%2001B%20-%20Comic.svg) ![alt](../01a/LA%20-%2001A_1%20-%20Comic.png)")
    )
    assembled(root) shouldBe ((Vector.empty, 4))
    Files.exists(root.resolve("la/01a/LA - 01A_1 - Comic.png")) shouldBe true
  }

  "offences" should "accept a clean site" in {
    assembled(site()) shouldBe ((Vector.empty, 4))
  }

  it should "refuse a link to a lesson that does not exist" in {
    val (found, _) = assembled(site("1 - F/LA - L/LA - 01B - Products.md" -> page("LA 01B", "/la/01b/", "[x](../02/)")))
    found.loneElement should include("resolves to /la/02/")
  }

  it should "refuse a link that differs from the file only in case" in {
    val (found, _) = assembled(site("1 - F/LA - L/LA - 01B - Products.md" -> page("LA 01B", "/la/01b/", "![c](la%20-%2001b%20-%20comic.svg)")))
    found.loneElement should include("broken link")
  }

  it should "refuse a site-absolute link, which would miss the base path" in {
    val (found, _) = assembled(site("1 - F/LA - L/LA - 01B - Products.md" -> page("LA 01B", "/la/01b/", "[x](/la/01a/)")))
    found.loneElement should include("site-absolute")
  }

  it should "refuse a page without front matter, which Jekyll would publish as plain text" in {
    val (found, _) = assembled(site("1 - F/LA - L/LA - 00 - Syllabus.md" -> "# LA\n"))
    found.loneElement should include("no front matter")
  }

  it should "refuse two pages with one permalink" in {
    val (found, _) = assembled(site("1 - F/LA - L/LA - 01C - Dots.md" -> page("LA 01C", "/la/01b/", "Text.")))
    found.loneElement should include("/la/01b/ is the permalink of")
  }

  it should "skip samples, anchors and absolute URLs" in {
    val body = "[a](#goal) [b](https://example.org/x) <img src=\"https://e.org/i.png\">\n```text\n[c](nowhere/)\n```"
    assembled(site("1 - F/LA - L/LA - 01B - Products.md" -> page("LA 01B", "/la/01b/", body)))._1 shouldBe empty
  }

  it should "report a malformed percent escape, naming the page, rather than abort" in {
    val (found, _) = assembled(site("1 - F/LA - L/LA - 01B - Products.md" ->
      page("LA 01B", "/la/01b/", "![comic](LA%20-%2001B%20-%20Comic.svg) [x](100%.html)")))
    found.loneElement should (include("LA - 01B - Products.md:") and include("malformed"))
  }

  it should "close a fence only on its own marker, so a ``` line inside ~~~ hides nothing" in {
    val body = "![comic](LA%20-%2001B%20-%20Comic.svg)\n~~~\n```\n~~~\n[x](../02/)"
    val (found, _) = assembled(site("1 - F/LA - L/LA - 01B - Products.md" -> page("LA 01B", "/la/01b/", body)))
    found.loneElement should include("resolves to /la/02/")
  }

  it should "keep a ``` sample inside a four-backtick fence unchecked" in {
    val body = "![comic](LA%20-%2001B%20-%20Comic.svg)\n````\n```\n[c](nowhere/)\n```\n````\n[x](../02/)"
    val (found, _) = assembled(site("1 - F/LA - L/LA - 01B - Products.md" -> page("LA 01B", "/la/01b/", body)))
    found.loneElement should include("resolves to /la/02/")
  }

  private val checked = "\n\n*Checked against Leonardo 3.9.0.*"

  /** The miniature site's convention breaches, its lessons stating the pin unless replaced. */
  private def breaches(extra: (String, String)*): Vector[String] =
    val lessons = Seq(
      "1 - F/LA - L/LA - 01A - Vectors.md" -> page("LA 01A", "/la/01a/", "![comic](LA%20-%2001A%20-%20Comic.svg)" + checked),
      "1 - F/LA - L/LA - 01B - Products.md" -> page("LA 01B", "/la/01b/", "![comic](LA%20-%2001B%20-%20Comic.svg)" + checked)
    )
    val root = site(lessons ++ extra*)
    Conventions.offences(root, Site.walk(root).filter(_.toString.endsWith(".md")).map(Page.read), "3.9.0")

  "Conventions" should "accept lessons that state the pin and pages without workflow traces" in {
    breaches() shouldBe empty
  }

  it should "refuse an internal ID on a published page" in {
    breaches("0 - Introduction/01 - How to study.md" -> page("How to study", "/how-to-study/", "As D_0061 decided."))
      .loneElement should include("D_0061")
  }

  it should "refuse a status line" in {
    breaches("0 - Introduction/01 - How to study.md" -> page("How to study", "/how-to-study/", "**Status:** requested"))
      .loneElement should include("status line")
  }

  it should "ignore an ID inside a fenced sample" in {
    breaches("0 - Introduction/01 - How to study.md" -> page("How to study", "/how-to-study/", "```text\nL_0001\n```")) shouldBe empty
  }

  it should "refuse a lesson checked against another release" in {
    breaches("1 - F/LA - L/LA - 01B - Products.md" ->
      page("LA 01B", "/la/01b/", "![comic](LA%20-%2001B%20-%20Comic.svg)\n\n*Checked against Leonardo 3.8.3.*"))
      .loneElement should include("3.8.3")
  }

  it should "refuse a lesson that states no release" in {
    breaches("1 - F/LA - L/LA - 01B - Products.md" -> page("LA 01B", "/la/01b/", "![comic](LA%20-%2001B%20-%20Comic.svg)"))
      .loneElement should include("Checked against")
  }

  it should "not ask a syllabus for the line" in {
    breaches("1 - F/LA - L/LA - 00 - Syllabus.md" -> page("LA", "/la/", "Lessons.")) shouldBe empty
  }

  "normalize" should "resolve dot segments and keep the trailing slash" in {
    Links.normalize("/la/01a/../../how-to-study/") shouldBe "/how-to-study/"
    Links.normalize("/la/./01a/x.svg") shouldBe "/la/01a/x.svg"
  }
