package it.grypho.courses

import it.grypho.scala.leonardo.cli.Session
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

/** Pins the transcript helper, ported from Leonardo's `docs/helper/test/LessonTest.scala`.
 *
 *  The property worth protecting is that a transcript is **executed, not transcribed**: each
 *  assertion names an answer the helper could only produce by running the session.
 */
class LessonTest extends AnyFlatSpec with Matchers:

  /** The script a link carries, decoded. `URLDecoder` is safe here only because the encoder
   *  escapes a literal `+` as `%2B`, so none reaches it to be read as a space. */
  private def scriptOf(link: String): String =
    java.net.URLDecoder.decode(link.substring(link.indexOf("#s=") + 3, link.lastIndexOf(')')), "UTF-8")

  "render" should "fence the block as text rather than scala" in {
    val out = Lesson().render(Seq("1 + 1"))
    out should startWith("```text\n")
    out should endWith("\n```")
  }

  it should "prefix each command with the prompt" in {
    Lesson().render(Seq("1 + 1")) should include("> 1 + 1")
  }

  it should "carry the computed answer, not the input" in {
    Lesson().render(Seq("derive(sin(x), x)")) should include("cos(x)")
  }

  it should "keep session state across lines and across calls, as mdoc blocks do" in {
    val lesson = Lesson()
    lesson.render(Seq("x := 3", "y := 7"))
    lesson.render(Seq("x + y")) should include("10")
  }

  it should "preserve every line of a multi-line answer" in {
    Lesson().render(Seq("truth a and b")).linesIterator.count(_.nonEmpty) should be > 4
  }

  it should "not leave a blank line under a command with no output" in {
    Lesson().render(Seq("pretty off", "1 + 1")) should not include "\n\n"
  }

  "page" should "put the run link under the block, outside the fence" in {
    val out = Lesson().page(Seq("x := 3"))
    out.indexOf("run this session") should be > out.lastIndexOf("```")
    out should include(Lesson.AppUrl)
  }

  "the run link" should "reload to the same session, which is the only property that matters" in {
    val sender = Lesson()
    sender.render(Seq("precision 7", "x := 3.5", "f := sin(x) + x^2"))
    val receiver = Session()
    receiver.load(scriptOf(sender.runLink.getOrElse(fail("expected a link"))))
    receiver.script shouldBe sender.sessionScript
  }

  it should "carry a space as %20, never as + (the URLEncoder trap)" in {
    val link = Lesson().page(Seq("x := 3"))
    link should include("x%20%3A%3D%20")
    link should not include "x+%3A%3D"
  }

  it should "be omitted rather than truncated when the session is too large" in {
    val lesson = Lesson()
    for i <- 1 to 1200 do lesson.render(Seq(s"name_this_a_rather_long_identifier_$i := $i"))
    lesson.runLink shouldBe None
  }

  "figureMarkup" should "write the SVG in the page's directory and show it" in {
    val root   = java.nio.file.Files.createTempDirectory("lesson-figure")
    val lesson = Lesson("la/01a", root)
    lesson.render(Seq("A := [[2, 1], [1, 2]]"))
    val out = lesson.figureMarkup("unit.svg", Seq("curve A*[[cos(t)], [sin(t)]] t 0 6.2832 ; arrows A"))
    out should startWith("""<img src="unit.svg" alt="curve""")
    java.nio.file.Files.readString(root.resolve("la/01a/unit.svg")) should startWith("<svg")
  }

  it should "escape an expression in the alt text" in {
    Lesson.escapeXml("""x < 1 & "y" """) shouldBe "x &lt; 1 &amp; &quot;y&quot; "
  }

  it should "fail the build rather than publish a lesson without its figure" in {
    val root = java.nio.file.Files.createTempDirectory("lesson-figure")
    an[RuntimeException] should be thrownBy Lesson("", root).figureMarkup("bad.svg", Seq("arrows x"))
  }

  "preparation" should "print the link and nothing else" in {
    val out = Lesson().preparation(Seq("A := [[2, 1], [1, 2]]", "b := [[1], [0]]"))
    out should startWith(s"*[${Lesson.ExerciseLabel}](${Lesson.AppUrl}#s=")
    out should endWith(")*")
    out should not include "```"
    out.linesIterator.size shouldBe 1
  }

  it should "carry the prepared state, and leave it to the blocks that follow" in {
    val lesson   = Lesson()
    val receiver = Session()
    receiver.load(scriptOf(lesson.preparation(Seq("precision 7", "y := 7"))))
    receiver.script shouldBe lesson.sessionScript
    lesson.render(Seq("y + 1")) should include("8")
  }

  it should "fail the build on a setup line the session refuses" in {
    intercept[RuntimeException](Lesson().preparation(Seq("A := [[2, 1], [1, 2"))).getMessage should include("refused")
  }

  it should "fail rather than print nothing when the session is too large" in {
    val lines = (1 to 1200).map(i => s"name_this_a_rather_long_identifier_$i := $i")
    an[RuntimeException] should be thrownBy Lesson().preparation(lines)
  }
