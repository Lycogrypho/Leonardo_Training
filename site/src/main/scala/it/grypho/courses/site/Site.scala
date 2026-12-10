package it.grypho.courses.site

import java.nio.charset.StandardCharsets.UTF_8
import java.nio.file.{Files, Path, Paths, StandardCopyOption}
import scala.jdk.CollectionConverters.*
import scala.util.Using

/** A page of mdoc's output, read once: its text, and the front matter Jekyll will read from it. */
final case class Page(file: Path, text: String):

  /** The front matter's flat keys. */
  lazy val frontMatter: Map[String, String] = Page.frontMatterOf(text)

  /** The URL the page is published at, if it states one. */
  def permalink: Option[String] = frontMatter.get("permalink")

object Page:

  /** Reads a page. */
  def read(file: Path): Page = Page(file, Files.readString(file, UTF_8))

  /** The `key: value` lines between the opening `---` and the next, quotes stripped; empty when
   *  the text does not open with front matter. Only flat keys are read, which is all a course
   *  page uses.
   */
  private[site] def frontMatterOf(text: String): Map[String, String] =
    val lines = text.linesIterator.toVector
    if !lines.headOption.exists(_.trim == "---") then Map.empty
    else
      lines.drop(1).takeWhile(_.trim != "---").flatMap { line =>
        line.split(":", 2) match
          case Array(key, value) if key.nonEmpty && !key.head.isWhitespace && !key.startsWith("#") =>
            Some(key.trim -> value.trim.stripPrefix("\"").stripSuffix("\""))
          case _ => None
      }.toMap

/** What [[Supporting.place]] did: the files moved beside their pages, and those dropped.
 *
 *  @param moved   one line per file moved, from and to, relative to the output root
 *  @param dropped the files deleted because no page links them, relative to the output root
 */
final case class Placed(moved: Vector[String], dropped: Vector[String])

/** Moves each lesson's supporting files beside the page that shows them.
 *
 *  A lesson is edited at `1 - Foundations/LA - Linear Algebra/LA - 01A - <title>.md`, with its
 *  comic beside it, and the comic is linked by its bare name so the author's preview finds it.
 *  The page is published at its permalink, `/la/01a/`, where that bare name would 404. So every
 *  file that shares the page's code and number (`LA - 01A - Comic.svg`, the naming rule of
 *  CLAUDE.md) moves to the permalink's directory, and the same link works in both places.
 *
 *  **A file no page links is dropped, not published** (D_0109). The course folders also hold the
 *  author's alternatives and old variants (`LA - 06A_2 - Comic.png`, `Comic_v2.png`) while the
 *  pictures are chosen; on 2026-12-10 they were 100 files and 591 of the site's 744 MB.
 */
object Supporting:

  /** `<CODE> - <NN>[letter][_variant] - <rest>`: a numbered variant (`LA - 06A_1 - Comic.png`)
   *  is an alternative picture for the same lesson, and travels with it. */
  private val LessonName = """^([A-Z]{2} - \d{2}[A-Z]?)(?:_\d+)? - .+""".r

  /** The lesson a file name belongs to (`LA - 01A`), when it follows the naming rule. */
  def lessonOf(name: String): Option[String] = name match
    case LessonName(id) => Some(id)
    case _              => None

  /** Moves the linked supporting files of every page that has a permalink of its own, and
   *  deletes the ones no page links.
   *
   *  @param root  mdoc's output directory
   *  @param pages the pages under it
   *  @return what was moved and what was dropped
   */
  def place(root: Path, pages: Seq[Page]): Placed =
    val linked = linkedNames(pages)
    val outcomes = pages.toVector.flatMap { page =>
      val target = page.permalink.map(_.stripPrefix("/")).filter(_.nonEmpty)
      (target, lessonOf(page.file.getFileName.toString)) match
        case (Some(dir), Some(id)) =>
          val siblings = Using.resource(Files.list(page.file.getParent))(_.iterator.asScala.toVector)
          siblings
            .filter(f => Files.isRegularFile(f) && !f.toString.endsWith(".md"))
            .filter(f => lessonOf(f.getFileName.toString).contains(id))
            .map { f =>
              val name = f.getFileName.toString
              if linked(name) then
                val to = root.resolve(dir).resolve(name)
                Files.createDirectories(to.getParent)
                Files.move(f, to, StandardCopyOption.REPLACE_EXISTING)
                Left(s"${Site.relative(root, f)} -> ${Site.relative(root, to)}")
              else
                Files.delete(f)
                Right(Site.relative(root, f))
            }
        case _ => Vector.empty
    }
    val (moved, dropped) = outcomes.partitionMap(identity)
    Placed(moved, dropped)

  /** The file names the pages link, decoded, whatever the directory in the link: a supporting
   *  file is published only if one of them names it. A target that cannot be decoded is skipped
   *  here; the link check reports it.
   */
  private[site] def linkedNames(pages: Seq[Page]): Set[String] =
    pages.iterator
      .flatMap(page => Links.targetsOf(page.text))
      .flatMap((target, _) => scala.util.Try(Links.decode(target.takeWhile(c => c != '#' && c != '?'))).toOption)
      .map(_.split('/').last)
      .toSet

/** Refuses a page or a link that the published site would get wrong.
 *
 *  It reads mdoc's output after [[Supporting.place]], so it sees the files where Jekyll will
 *  publish them, and it resolves each link the way a browser will: against the page's URL, which
 *  is its permalink, not its folder. Leonardo's `CheckDocLinks` resolves against the source tree,
 *  which is right for its site and wrong for this one.
 *
 *  **Case counts.** The comparison is exact, as on the Linux server that serves the site, where
 *  a link that differs only in case 404s even though Windows and macOS find the file.
 *
 *  What it ignores: absolute URLs, `mailto:`, bare anchors, mdoc variables, and anything inside a
 *  fenced block, since a sample is not a link.
 */
object Links:

  /** Markdown `](target)`, with an optional title, and HTML `src="…"` and `href="…"`. */
  private val Targets = """\]\(([^)\s]+)(?:\s+"[^"]*")?\)|(?:src|href)="([^"\s]+)"""".r

  private def external(target: String): Boolean =
    target.startsWith("#") || target.startsWith("//") || target.startsWith("@") ||
      target.matches("""^[a-zA-Z][a-zA-Z0-9+.-]*:.*""")

  /** The link targets of a page's text, with fenced code skipped.
   *
   *  @return each target with the 1-based line it is on
   */
  private[site] def targetsOf(text: String): Vector[(String, Int)] =
    Site.unfenced(text).flatMap { (line, n) =>
      Targets.findAllMatchIn(line).map(m => Option(m.group(1)).getOrElse(m.group(2)))
        .filterNot(external).map(t => (t, n))
    }

  /** The URL Jekyll gives a page: its permalink, or its path with `.html` for `.md`. */
  private[site] def urlOf(root: Path, page: Page): String =
    page.permalink.getOrElse("/" + Site.relative(root, page.file).stripSuffix(".md") + ".html")

  /** Percent-decoding of a URL path. `+` stays a plus: it is a space only in form encoding. */
  private[site] def decode(path: String): String =
    java.net.URLDecoder.decode(path.replace("+", "%2B"), UTF_8)

  /** `path` with its `.` and `..` segments resolved; a trailing slash is kept. */
  private[site] def normalize(path: String): String =
    val segments = path.split("/", -1).toVector
    val kept = segments.foldLeft(Vector.empty[String]) {
      case (acc, ".")  => acc
      case (acc, "..") => if acc.size > 1 then acc.init else acc
      case (acc, s)    => acc :+ s
    }
    kept.mkString("/").replaceAll("/{2,}", "/")

  /** Every problem the published site would have, as one message each.
   *
   *  @param root mdoc's output directory, after [[Supporting.place]]
   *  @return the findings, and how many pages were read
   */
  def offences(root: Path): (Vector[String], Int) =
    val files  = Site.walk(root)
    val pages  = files.filter(_.toString.endsWith(".md")).map(Page.read)
    val urls   = pages.map(p => urlOf(root, p) -> p).toMap
    val static = files.filterNot(_.toString.endsWith(".md")).map(f => "/" + Site.relative(root, f)).toSet
    def where(page: Page, line: Int) = s"${Site.relative(root, page.file)}:$line"

    val pageProblems = pages.flatMap { page =>
      if page.frontMatter.isEmpty then
        Vector(s"${where(page, 1)}: no front matter, so Jekyll would publish the page as plain text")
      else
        Vector("title", "permalink").filterNot(page.frontMatter.contains)
          .map(key => s"${where(page, 1)}: no `$key` in the front matter")
    }
    val duplicates = pages.groupBy(p => urlOf(root, p)).collect {
      case (url, ps) if ps.size > 1 => s"$url is the permalink of ${ps.map(p => Site.relative(root, p.file)).mkString(" and ")}"
    }.toVector

    /** The problem with one decoded link target of `page`, if any. */
    def problemWith(page: Page, target: String, line: Int, path: String): Option[String] =
        val url  = urlOf(root, page)
        val base = url.take(url.lastIndexOf('/') + 1)
        if path.isEmpty then None
        else if path.startsWith("/") then
          Some(s"${where(page, line)}: '$target' is site-absolute, so it misses the site's base path; link relatively")
        else if path.endsWith(".md") then
          // jekyll-relative-links turns a link to a source page into that page's permalink.
          val file = page.file.getParent.resolve(path).normalize
          Option.when(!pages.exists(_.file == file))(s"${where(page, line)}: broken link '$target', no such page")
        else
          val resolved = normalize(base + path)
          val found = urls.contains(resolved) || urls.contains(resolved + "/") || static.contains(resolved)
          Option.when(!found)(s"${where(page, line)}: broken link '$target', which resolves to $resolved")

    // A `%` that starts no escape is reported, not thrown: the build names the page and line.
    val linkProblems = pages.flatMap { page =>
      targetsOf(page.text).flatMap { (target, line) =>
        scala.util.Try(decode(target.takeWhile(c => c != '#' && c != '?'))).toEither match
          case Left(_)     => Some(s"${where(page, line)}: malformed percent escape in '$target'")
          case Right(path) => problemWith(page, target, line, path)
      }
    }
    (pageProblems ++ duplicates ++ linkProblems, pages.size)

/** Refuses a published page that breaks a convention nothing else would catch (D_0110).
 *
 *  - **No workflow traces** (CLAUDE.md, the author's rule of 2026-10-24): an internal ID, four
 *    digits after `F_`, `D_`, `L_` or `R_`, or a bold status line, outside fenced blocks. HTML
 *    comments count, since they ship in the page's source.
 *  - **Every lesson states the pin**: its closing "Checked against Leonardo N.N.N" line names
 *    the release the build pins. The line is written by hand in each lesson, so a pin move that
 *    misses a page would otherwise publish a false claim. A syllabus (`00`) has no such line.
 */
object Conventions:

  private val InternalId     = """\b[FDLR]_\d{4}\b""".r
  private val StatusLine     = """^\s*\*\*Status:\*\*""".r
  private val CheckedAgainst = """Checked against Leonardo ([0-9][^\s*]*?)\.?\*""".r

  /** Every breach, as one message each.
   *
   *  @param root  mdoc's output directory
   *  @param pages the pages under it
   *  @param pin   the Leonardo release every lesson states it was checked against
   */
  def offences(root: Path, pages: Seq[Page], pin: String): Vector[String] =
    pages.toVector.flatMap { page =>
      val text = page.text
      def where(line: Int) = s"${Site.relative(root, page.file)}:$line"
      val traces = Site.unfenced(text).flatMap { (line, n) =>
        InternalId.findAllIn(line).map(id => s"${where(n)}: internal ID $id on a published page").toVector ++
          StatusLine.findFirstIn(line).map(_ => s"${where(n)}: a status line on a published page")
      }
      val release =
        if !isLesson(page) then None
        else
          CheckedAgainst.findFirstMatchIn(text) match
            case None =>
              Some(s"${where(1)}: no \"Checked against Leonardo $pin\" line")
            case Some(m) if m.group(1) != pin =>
              val line = text.substring(0, m.start).count(_ == '\n') + 1
              Some(s"${where(line)}: checked against Leonardo ${m.group(1)}, but the pin is $pin")
            case _ => None
      traces ++ release
    }

  /** A lesson page, as opposed to a syllabus or a page outside the courses. */
  private def isLesson(page: Page): Boolean =
    Supporting.lessonOf(page.file.getFileName.toString).exists(id => !id.endsWith(" - 00"))

object Site:

  /** A fence line: its marker, three or more backticks or tildes, and what follows it. */
  private val Fence = """^\s*(`{3,}|~{3,})(.*)$""".r

  /** The lines of `text` outside fenced blocks, each with its 1-based number.
   *
   *  As in CommonMark, a fence closes only on a line of the same character, at least as long as
   *  the opening marker, with nothing after it (D_0111): a ```` ``` ```` sample inside a `~~~` or
   *  a four-backtick fence stays inside.
   */
  def unfenced(text: String): Vector[(String, Int)] =
    text.linesIterator.zipWithIndex.foldLeft((Vector.empty[(String, Int)], Option.empty[String])) {
      case ((acc, None), (Fence(marker, _), _))  => (acc, Some(marker))
      case ((acc, None), (line, i))              => (acc :+ (line -> (i + 1)), None)
      case ((acc, Some(open)), (Fence(marker, rest), _))
          if marker.head == open.head && marker.length >= open.length && rest.isBlank => (acc, None)
      case ((acc, open), _)                      => (acc, open)
    }._1

  /** Every regular file under `root`. */
  def walk(root: Path): Vector[Path] =
    Using.resource(Files.walk(root))(_.iterator.asScala.filter(Files.isRegularFile(_)).toVector)

  /** `file` relative to `root`, with forward slashes on every platform. */
  def relative(root: Path, file: Path): String =
    root.relativize(file).iterator.asScala.map(_.toString).mkString("/")

/** Prepares mdoc's output for Jekyll, and fails when the site would publish a broken link.
 *
 *  @param args mdoc's output directory (`target/mdoc` when absent), then the Leonardo pin, which
 *              every lesson's "Checked against" line must name
 */
@main def assemble(args: String*): Unit =
  val root  = Paths.get(args.headOption.getOrElse("target/mdoc")).toAbsolutePath.normalize
  val pages = Site.walk(root).filter(_.toString.endsWith(".md")).map(Page.read)
  val placed = Supporting.place(root, pages)
  println(s"${placed.moved.size} supporting file(s) moved beside their pages, ${placed.dropped.size} dropped as linked by no page")
  val pin   = args.lift(1).getOrElse(sys.error("assemble: the Leonardo pin is the second argument"))
  val (broken, checked) = Links.offences(root)
  val found = broken ++ Conventions.offences(root, pages, pin)
  found.foreach(println)
  println(s"$checked page(s) checked, ${found.size} problem(s)")
  if found.nonEmpty then sys.exit(1)
