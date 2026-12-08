---
title: "Introduction"
permalink: /
nav_order: 1
---
# Introduction to the Leonardo courses

These are free courses in mathematics, with Leonardo as the instrument rather than the subject.
A course on control theory teaches control theory; Leonardo, a computer algebra system written
in Scala, does the algebra and the arithmetic so that the lesson can spend its time on the
problem. A course has done its job when you have learned the mathematics and barely noticed the
tool.

This page introduces the specializations and their courses, says what each one assumes, and
helps you choose where to start. Each specialization's own page describes its courses and the
books they read.

## Who the courses are for

College students and upward: undergraduates, postgraduates, academics and working
professionals. The courses assume you have met the mathematics before, or are meeting it in a
textbook alongside.

A computer algebra system is a shortcut, and a shortcut taken too early skips the learning. If
you have never differentiated a product by hand, do that first: the manual work is how the ideas
settle. The tool earns its place afterwards, when solving quickly is what lets you see the larger
picture. So the lessons **assume the mathematics and teach the modelling**. They set up
problems, compute the answers, read them, and show what becomes possible once the arithmetic is
free.

## How a course works

Most courses are **computational companions to an open textbook**: the book derives the theory,
and the companion computes it. A companion lesson follows a chapter, reproduces its worked
examples, and goes further where computation helps: a parameter swept across its range, a case
where the textbook's shortcut fails, or an answer checked from a second direction. A course with
no suitable open textbook stands on its own; **NM** is the first such course.

Every textbook the courses name is free to read online. Each course's syllabus lists its lessons
with the chapters they follow.

Every lesson has the same shape: short cycles of reading, a key idea, a worked example and
exercises, opened by a warm-up and closed by a recall. [How to study with these
courses](01%20-%20How%20to%20study.md) explains why, and how to get the most from it.

You need nothing installed. Every lesson runs in the browser REPL:

<https://lycogrypho.github.io/Leonardo/app/>

Lessons carry links that open the REPL with the session already set up at that point, so you
can join a lesson at any paragraph. If you would rather work in your own Scala program, the
library is on Maven Central as `"it.grypho" %% "leonardo" % "<version>"`. Each course states the
release its lessons were checked against. The library's own manual, which teaches Leonardo
itself, is at <https://lycogrypho.github.io/Leonardo/>.

## Specializations and courses

The courses are grouped into five **specializations**. A specialization is a short path with a
recommended order inside it. Prerequisites between paths are recommendations only, never
enforced. Each course has a two-letter **code**, and that code is how courses refer to one
another.

| Specialization | Courses, in recommended order | Recommended before it |
|---|---|---|
| **1 - Foundations** | **LA** Linear Algebra · **CA** Calculus (independent of each other) | nothing |
| **2 - Dynamics** | **NM** Numerical Methods · **DE** Differential Equations (each needs CA) | Foundations |
| **3 - Signals and Control** | **ST** Signal Theory, then **CT** Control Theory (CT also needs DE) | Dynamics |
| **4 - Reasoning** | **BL** Binary Logic, then **TL** Ternary Logic, then **FL** Fuzzy Logic | nothing |
| **5 - Uncertainty** | **FP** Frequentist Probability, then **SI** Statistical Inference and **BP** Bayesian Probability (each needs FP) | CA, suggested |

A sixth course, **DL** Developing Leonardo, sits outside the specializations. It is for
programmers who want to change the library, and it assumes Scala rather than mathematics.

Each specialization has a page of its own that describes its courses, their content and the
books they follow.

- **[1 - Foundations](foundations/)**: linear algebra and calculus, the language of matrices and
  the language of change that most other paths rely on.
- **[2 - Dynamics](dynamics/)**: how systems change in time, and what floating point does to
  the numbers that describe them.
- **[3 - Signals and Control](signals-and-control/)**: signals and systems in time and in
  frequency, then making a system behave by feedback.
- **[4 - Reasoning](reasoning/)**: logic as an algebra that can be computed, from two truth
  values to three and then to a whole interval of degrees.
- **[5 - Uncertainty](uncertainty/)**: chance and data, from probability models to conclusions
  drawn from samples and beliefs updated by evidence.

## Choosing where to start

There are three entry points that need nothing before them:

- **Foundations** (LA or CA), if you are heading for Dynamics or Signals and Control. Those paths
  lean on calculus throughout.
- **Reasoning** (BL), if your interest is logic. It needs no other course.
- **Uncertainty** (FP), if your interest is probability and statistics. CA helps but is not
  required.

You can skip a recommended prerequisite whenever you already know its material. The table above
shows what each course draws on, so you can decide. The courses are being written one at a
time, starting with **LA**, then **CA** and **BL**, so check each course's folder for the
lessons published so far.

## Background reading

If a prerequisite is rusty, two free OpenStax books cover the ground below these courses:

- *Precalculus 2e* (Abramson): functions, trigonometry, complex numbers in polar form, partial
  fractions, matrices and elimination, and a first look at limits and derivatives.
- *Contemporary Mathematics* (Kirk et al.): chapter 2 introduces propositional logic, chapter 4
  number bases, and chapters 7 and 8 elementary probability and statistics.

## One line from each specialization

Open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/) and type any of these:

- Foundations: `derive(sin(x)*exp(-x), x)`
- Dynamics: `ode(-2*y, y, t, 0, 1, 1)`, which gives the value at `t = 1` of the solution of
  `y' = -2y`, `y(0) = 1`
- Signals and Control: `tfpoles(1/(s^2 + 2*s + 5), s)`
- Reasoning: `truth3 a or not a`
- Uncertainty: `cdf(normal(0, 1), 1.96)`

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE PAGE: the transcript below runs against a real REPL
// session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

This is what each one answers:

```scala mdoc:passthrough
lesson.show("derive(sin(x)*exp(-x), x)", "ode(-2*y, y, t, 0, 1, 1)", "tfpoles(1/(s^2 + 2*s + 5), s)",
            "truth3 a or not a", "cdf(normal(0, 1), 1.96)")
```

## How the material is laid out

Each specialization has a numbered folder, and each course a folder named after its code. Every
file of a lesson is named `<code> - <number> - <title>.<extension>`, for example
`NM - 01 - <title>.md`. A lesson may have several files, the lesson itself and its supporting
material, and they all share the code and the lesson number. Elsewhere a lesson is cited by
code and number together, such as NM 1. Lesson number 00 of each course is its syllabus. A
lesson longer than about an hour is split into parts that add a letter to the number, such as
LA 01A and LA 01B.

## Licence

The courses are free. The OpenStax books named here are licensed CC BY-NC-SA 4.0, and so is any
lesson that adapts one of them. Such a lesson credits the book, marks what it changed, and
carries the line "Access for free at openstax.org." A course that adapts another open textbook
follows that textbook's terms in the same way.
