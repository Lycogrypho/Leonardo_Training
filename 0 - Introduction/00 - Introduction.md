# Introduction to the Leonardo courses

These are free courses in mathematics, with Leonardo as the instrument rather than the subject.
A course on control theory teaches control theory; Leonardo, a computer algebra system written
in Scala, does the algebra and the arithmetic so that the lesson can spend its time on the
problem. A course has done its job when you have learned the mathematics and barely noticed the
tool.

This page describes every course, says what each one assumes and which book it reads, and helps
you choose where to start.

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

Every textbook named below is free to read online. Each course's syllabus lists its lessons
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

### 1 - Foundations

**LA - Linear Algebra.** Matrices as the language of linear systems: elimination, determinants
and inverses, rank and null space, orthogonality and least squares, eigenvalues and
diagonalisation, definiteness and the Cholesky factor, and the singular value decomposition. It
ends with the matrix exponential and matrix equations. Exact rational arithmetic lets a hand
computation be checked exactly, not just to a tolerance. It follows Austin, *Understanding Linear
Algebra*, with Kuttler's *A First Course in Linear Algebra* and Nicholson's *Linear Algebra with
Applications* for alternative presentations, the Jordan form and the matrix exponential.

**CA - Calculus.** Limits, derivatives and their applications, integration and its techniques,
sequences and power series, then several variables: partial derivatives, optimisation with
Lagrange multipliers, multiple integrals, and vector calculus. **CA is a course for verification
and review, not a first course in calculus.** Its reader has done the work by hand and uses the
computer to check an answer, to explore what changes as a parameter moves, and to reach examples
too long to do on paper. It follows OpenStax *Calculus*, volumes 1 to 3 (Strang and Herman).

### 2 - Dynamics

**NM - Numerical Methods: what floating point does to your answers.** Rounding, cancellation and
conditioning, and why the textbook formula is often the badly conditioned one. It covers stable
alternatives, exact rational arithmetic as a reference, interval arithmetic with guaranteed
bounds, root finding, numerical integration, and the accuracy of differential-equation steppers.
This is the one subject where nobody learns by doing the arithmetic by hand, so the computer
shortcuts nothing. The course has no base textbook; its recommended reading is MIT's *Math,
Numerics, and Programming* (Yano, Penn, Konidaris and Patera), with the numerical sections of
OpenStax *Calculus*.

**DE - Differential Equations.** First-order initial-value problems (separable, logistic and
linear), then second-order linear equations and their applications to oscillation and circuits,
the Laplace-transform method, linear systems solved exactly through the matrix exponential, and
nonlinear systems in the phase plane, solved numerically with each answer checked by step
doubling. Partial differential equations, series solutions and stiff problems are outside its
scope. It follows OpenStax *Calculus* volume 2, chapter 4, and volume 3, chapter 7, with
Hallauer, *Introduction to Linear Time-Invariant Dynamic Systems*, for the Laplace method, and
Woolf et al., *Chemical Process Dynamics and Controls*, for systems.

### 3 - Signals and Control

**ST - Signal Theory.** Continuous-time signals and systems: Fourier series, the Fourier and
Laplace transforms with their inverses, transfer functions, and frequency response read from
Bode and Nyquist diagrams. Then sampling, the one-sided z-transform, difference equations, and
discrete-time Fourier analysis: the discrete Fourier transform, convolution and the DTFT. It
follows Baraniuk et al., *Signals and Systems*, with Iqbal (below) for Bode and Nyquist diagrams
and for discretisation.

**CT - Control Theory.** Transfer functions and their interconnection, poles, zeros and
stability, step and impulse responses, steady-state error, PID structures, the root locus, and
Bode and Nyquist analysis. It moves on to sampled-data control, state space, pole placement, LQR
and the Kalman filter, and closes with MPC prediction matrices and ARX system identification.
This is the subject the library covers most fully. It follows Iqbal, *Introduction to Control
Systems*.

### 4 - Reasoning

The three courses are one idea, generalised twice. Inside Leonardo the three logics share a
single set of rules, and the boolean tables are the graded ones restricted to true and false. So
the path can show, course by course, which laws survive each step.

**BL - Binary Logic.** Connectives, truth tables, equivalence and the algebraic laws,
simplification, normal forms, validity and satisfiability, and bits and gates. It follows
chapter 3 of Lehman, Leighton and Meyer, *Mathematics for Computer Science*.

**TL - Ternary Logic.** Kleene's three-valued logic with `unknown`: which classical laws fail,
why the excluded middle is the first casualty, and the symmetric `{-1, 0, 1}` encoding with its
link to balanced ternary.

**FL - Fuzzy Logic.** Truth as a degree in `[0, 1]`: membership curves, hedges, the min-max,
product and Łukasiewicz families of connectives, and defuzzification.

No open textbook covers TL or FL at this level, so their base texts are still being chosen.

### 5 - Uncertainty

A fuzzy membership degree is not a degree of belief, so probability lives here, apart from
Reasoning.

**FP - Frequentist Probability.** Probability rules and conditional probability, discrete
distributions (binomial, Poisson, geometric, hypergeometric), continuous distributions (uniform,
exponential, normal), expectation and variance, and the central limit theorem with reproducible
random sampling. It follows OpenStax *Introductory
Statistics 2e* (Illowsky and Dean), chapters 3 to 7.

**SI - Statistical Inference.** Descriptive statistics (centre, spread, quartiles), confidence
intervals, one-sample and two-sample tests, chi-squared tests, analysis of variance, and simple
and multiple regression. It follows OpenStax *Introductory Statistics 2e*, chapters 2 and 8 to
13, with chapter 13 of OpenStax *Introductory Business Statistics 2e* for multiple regression.

**BP - Bayesian Probability.** Bayes' theorem over a finite set of hypotheses, computed exactly,
and conjugate updating for the Beta-Binomial, Gamma-Poisson and Normal-Normal (known variance)
pairs. BP covers conjugate and discrete inference; general posteriors and Monte Carlo sampling
are outside its scope. Its base textbook is still being chosen.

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
import it.grypho.scala.leonardo.docs.Lesson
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
