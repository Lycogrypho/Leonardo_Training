// The course site's build (D_0035).
//
//   sbt test    the helper's and the site tools' own suites (site/src/test)
//   sbt site    mdoc runs every transcript against the Leonardo release pinned below, then the
//               supporting files move beside their pages and every link is checked
//
// Jekyll then builds the site from target/mdoc (site/Gemfile says how). The build depends on
// Leonardo's PUBLISHED artifact, never on a ProjectRef or a publishLocal snapshot, so a lesson
// cannot pass against a fix that has not shipped (DesignNotes, "Verification against the
// published release").

ThisBuild / scalaVersion := "3.3.8"

/** The Leonardo release every page is verified against.
 *
 *  Raise it only after a full render against the new release reads clean, and change every
 *  page's "Checked against" line in the same commit: the line states this number.
 */
val LeonardoPin = "3.9.0"

/** The version this run renders against: the pin, unless a PREVIEW asks for another.
 *
 *  `sbt -Dleonardo.version=3.8.3+3-069d233-SNAPSHOT site` renders against a Leonardo build that
 *  `.claudetools/leonardo-preview.ps1` published to the local cache from Leonardo's committed
 *  `main`, to read fixes that no release carries yet. A preview is a reading aid only (author,
 *  2026-11-03): it never moves the pin or a page's "Checked against" line, CI never sets the
 *  property, and nothing rendered from it is published. The guarantee stays the published pin.
 */
val LeonardoVersion = sys.props.getOrElse("leonardo.version", LeonardoPin)

/** The folders whose pages are published: the numbered ones (the introduction and the five
 *  specializations) and DL. Everything else at the root is working material (ToDo.md,
 *  DesignNotes.md, the textbooks) and must never reach the site, so the build names what to
 *  take rather than what to leave.
 */
val PublishedFolder = """(\d - .+|DL - .+)""".r

lazy val stageSources = taskKey[File]("Copies the published course folders into mdoc's input directory")

// The machinery lives in site/: the Scala helper and tools under site/src, Jekyll's files beside
// them. It is a project of its own because mdoc refuses to read the directory of the project it
// runs in. The id is `courses`, not `site`: a project named like the `site` alias below would
// make `sbt site` ambiguous.
lazy val courses = (project in file("site"))
  .enablePlugins(MdocPlugin)
  .settings(
    name           := "leonardo-courses",
    publish / skip := true,
    target         := (ThisBuild / baseDirectory).value / "target" / "site-project",

    libraryDependencies ++= Seq(
      "it.grypho"     %% "leonardo-repl" % LeonardoVersion,
      "org.scalatest" %% "scalatest"     % "3.2.20" % Test
    ),

    // The site tools exit non-zero on a broken link; a forked run turns that into a failed task.
    // mdoc runs forked as well, from the same directory, so a figure's relative output path
    // (Lesson.DefaultOutput) lands in target/mdoc.
    Compile / run / fork          := true,
    Compile / run / baseDirectory := (ThisBuild / baseDirectory).value,

    // The author edits the pages in the course folders at the root, but mdoc cannot read the
    // root: it refuses an output directory inside its input. So the published folders are
    // copied to target/mdoc-in first, without the image-generator prompts, which are working
    // material for the author and not reading for learners. A message from mdoc names the
    // staged copy; the page to edit is the one at the same path under the root.
    mdocIn  := (ThisBuild / baseDirectory).value / "target" / "mdoc-in",
    mdocOut := (ThisBuild / baseDirectory).value / "target" / "mdoc",
    mdocVariables := Map("LEONARDO_VERSION" -> LeonardoVersion),
    // mdoc's own link check resolves a link against the source file, so it flags every link
    // between lessons, which are written to the permalink (`../02a/`). The assemble step checks
    // links against the published URLs instead, and fails the build where mdoc only warns.
    mdocExtraArguments += "--no-link-hygiene",

    stageSources := {
      val root = (ThisBuild / baseDirectory).value
      val in   = mdocIn.value
      IO.delete(in)
      IO.delete(mdocOut.value)
      val folders = IO.listFiles(root).filter(d => d.isDirectory && PublishedFolder.pattern.matcher(d.getName).matches)
      val files   = folders.flatMap(d => (d ** "*").get).filter(f => f.isFile && !f.getName.endsWith("Prompt.txt"))
      files.foreach(f => IO.copyFile(f, in / root.toPath.relativize(f.toPath).toString))
      streams.value.log.info(s"${files.size} file(s) from ${folders.size} folder(s) staged for mdoc")
      if (LeonardoVersion != LeonardoPin)
        streams.value.log.warn(
          s"PREVIEW: rendering against Leonardo $LeonardoVersion, not the pin $LeonardoPin. " +
            "Read it; do not publish it or change a 'Checked against' line from it.")
      in
    }
  )

// Stage, mdoc, then the supporting files beside their pages, the link check and the conventions
// check, which fail the build on a problem. The pin, not the rendered version, goes to the
// conventions check: a page states the release it was checked against, and a preview checks none.
addCommandAlias(
  "site",
  s"courses/stageSources; courses/mdoc; courses/runMain it.grypho.courses.site.assemble target/mdoc $LeonardoPin"
)
