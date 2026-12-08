package it.grypho.courses

import it.grypho.scala.leonardo.cli.{Session, ShareEncoding}

/** A worked REPL transcript for a course page, executed at build time (D_0035).
 *
 *  Ported from Leonardo's `docs/helper/scala/Lesson.scala` (3.8.3), which rendered these pages
 *  until this repository had a build of its own. The page calls [[show]] from an
 *  `mdoc:passthrough` block: the session really runs, and the reader sees only the prompt and
 *  the answer, never the Scala around them.
 *
 *  {{{
 *  ```scala mdoc:invisible
 *  import it.grypho.courses.Lesson
 *  val lesson = Lesson()
 *  ```
 *
 *  ```scala mdoc:passthrough
 *  lesson.show("x := 3", "derive(sin(x), x)")
 *  ```
 *  }}}
 *
 *  **One instance per page, reused across blocks**: a lesson builds up state, and a fresh
 *  session per block would silently undefine every name an earlier paragraph introduced.
 *
 *  **Each transcript carries a run link** that reproduces the session at that point, so a reader
 *  may join at any paragraph. The fragment comes from Leonardo's own `ShareEncoding`, never from
 *  `java.net.URLEncoder`, which is form encoding (a space becomes `+`) and would corrupt the
 *  restored session (DesignNotes, "Porting the helper"). A session too long to carry gets no
 *  link rather than a truncated one, which would load as a different session.
 *
 *  **A `plot` line is never passed to [[show]]**: the browser intercepts it, so here it would
 *  echo a free variable instead of drawing. A figure goes through [[figure]].
 *
 *  @param pageDir    the page's own directory in the published site, its permalink without the
 *                    slashes (`"la/01a"`). Only [[figure]] needs it, to write its image where the
 *                    page's relative `src` finds it.
 *  @param outputRoot where mdoc writes the site
 */
final class Lesson(pageDir: String = "", outputRoot: java.nio.file.Path = Lesson.DefaultOutput):

  /** The session every call shares, so a page reads as one continuous sitting. */
  private val session = Session()

  /** Executes each line and prints the transcript block for `mdoc:passthrough` to splice in.
   *
   *  @param lines the commands, exactly as a reader types them at the prompt
   */
  def show(lines: String*): Unit = println(page(lines))

  /** Runs `lines` without printing them, and prints only a link that opens the REPL on the
   *  result: an exercise opens with its data loaded and its answer not shown.
   *
   *  The lines join the page's session, so a later [[show]] sees them.
   *
   *  @param lines the commands that set the exercise up
   */
  def prepare(lines: String*): Unit = println(preparation(lines))

  /** Draws `lines` as an SVG image beside the page and prints the `<img>` showing it.
   *
   *  The drawing commands are Leonardo's (`Session.figure`): `plot`, `curve`, `arrows`,
   *  `polygon` and the rest, several separated by `;` as layers on shared axes. They run in the
   *  page's session, so a figure draws what the transcripts above it defined. A page that draws
   *  states its directory, `Lesson("la/01a")`. A line that cannot be drawn **fails the build**:
   *  a lesson that promises a figure must not publish without it.
   *
   *  @param file  the image's file name, relative to the page
   *  @param lines the drawing commands
   */
  def figure(file: String, lines: String*): Unit = println(figureMarkup(file, lines))

  /** What [[figure]] prints, having written the file. */
  private[courses] def figureMarkup(file: String, lines: Seq[String]): String =
    session.figure(lines*) match
      case Left(why) => sys.error(s"lesson.figure($file): $why")
      case Right(svg) =>
        val target = outputRoot.resolve(pageDir).resolve(file)
        java.nio.file.Files.createDirectories(target.getParent)
        java.nio.file.Files.writeString(target, svg, java.nio.charset.StandardCharsets.UTF_8)
        s"""<img src="$file" alt="${Lesson.escapeXml(lines.mkString(" ; "))}">"""

  /** What [[prepare]] prints: the link alone, outside any fence.
   *
   *  **A session too long to carry fails the build**, unlike [[show]]'s link: there the
   *  transcript still teaches without it, while here the link is the whole output. **So does a
   *  line the session refuses**: the exercise would publish without its data under the same
   *  words, and nothing on the page would show it.
   *
   *  @param lines the commands to run, in order
   *  @return the markdown link
   */
  private[courses] def preparation(lines: Seq[String]): String =
    lines.foreach { line =>
      val answer = session.execute(line)
      if Lesson.Refusals.exists(answer.startsWith) then
        sys.error(s"lesson.prepare: `$line` was refused: ${answer.linesIterator.nextOption().getOrElse(answer)}")
    }
    linkTo(Lesson.ExerciseLabel)
      .getOrElse(sys.error(s"lesson.prepare: the session is too large to carry in a link (${lines.size} lines)"))

  /** The transcript for `lines` followed by its run link: what [[show]] prints.
   *
   *  @param lines the commands to run, in order
   *  @return the block, and the link beneath it when one could be built
   */
  private[courses] def page(lines: Seq[String]): String =
    val block = render(lines)
    runLink.fold(block)(link => s"$block\n\n$link")

  /** A link that opens the browser REPL on the session as it stands, or `None` if it is too big.
   *  Read after the lines have run, so it carries the state the reader has just been shown.
   */
  private[courses] def runLink: Option[String] = linkTo("run this session")

  /** The session as it stands, as a markdown link labelled `label`, or `None` if too big. */
  private def linkTo(label: String): Option[String] =
    ShareEncoding.fragmentFor(session.script).toOption
      .map(fragment => s"*[$label](${Lesson.AppUrl}#$fragment)*")

  /** The session's own script, so a test can compare a reloaded session against this one. */
  private[courses] def sessionScript: String = session.script

  /** The fenced transcript for `lines`, each run through the shared session.
   *
   *  Fenced as `text`, not `scala`: the REPL's command language is not Scala. A command whose
   *  answer is empty contributes its prompt line alone, since a blank line under it would read as
   *  a blank answer.
   *
   *  @param lines the commands to run, in order
   *  @return the transcript, fenced
   */
  private[courses] def render(lines: Seq[String]): String =
    val body = lines.flatMap(line => s"> $line" +: answerOf(line))
    (("```text" +: body) :+ "```").mkString("\n")

  /** The answer lines for one command, blank lines at either end dropped. */
  private def answerOf(line: String): Seq[String] =
    session.execute(line) match
      case ""     => Seq.empty
      case answer => answer.linesIterator.toSeq.dropWhile(_.isBlank).reverse.dropWhile(_.isBlank).reverse


object Lesson:

  /** The browser REPL a run link opens.
   *
   *  Leonardo's published app until the course site co-hosts the pinned release's app at
   *  `/courses/app/` (D_0036). Absolute on purpose: the app is not part of what mdoc and Jekyll
   *  build, so a relative link to it would not resolve in the site.
   */
  val AppUrl: String = "https://lycogrypho.github.io/Leonardo/app/"

  /** Where mdoc writes the site (`mdocOut` in `build.sbt`), relative to the build's directory. */
  val DefaultOutput: java.nio.file.Path = java.nio.file.Paths.get("target", "mdoc")

  /** The label of [[Lesson.prepare]]'s link: it opens an exercise rather than replaying a block. */
  val ExerciseLabel: String = "open this exercise"

  /** How the session's answer begins for a line it could not parse or evaluate, and for a
   *  command used wrongly. */
  val Refusals: Seq[String] = Seq("parse error:", "evaluation error:", "usage:")

  /** `text` made safe inside an XML attribute: an expression's `<` would otherwise end it. */
  private[courses] def escapeXml(text: String): String =
    text.flatMap {
      case '&'  => "&amp;"
      case '<'  => "&lt;"
      case '>'  => "&gt;"
      case '"'  => "&quot;"
      case '\'' => "&apos;"
      case c    => c.toString
    }
