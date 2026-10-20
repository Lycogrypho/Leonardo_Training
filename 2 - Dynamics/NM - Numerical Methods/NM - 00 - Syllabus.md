# NM - Numerical Methods: preliminary syllabus

*Preliminary, 2026-10-17. The lesson list is planned; no lesson is written. NM is the first
course to be written.*

## Purpose

What floating point does to your answers. Every lesson sets a computation that is
algebraically right and numerically wrong beside one that is right, and measures the
difference. Nobody learns floating-point behaviour by hand, so here the computer shortcuts
nothing.

## Prerequisites

**CA**. Elementary matrices help for lessons 04 and 05.

## Base text

None by design: no open text is about what floating point does to answers. The recommended
reading is MIT's *Math, Numerics, and Programming (for Mechanical Engineers)* (Yano, Penn,
Konidaris and Patera; LibreTexts, CC BY-NC-SA 4.0), cited below as MNP, with the numerical
sections of OpenStax *Calculus* (Strang and Herman, CC BY-NC-SA 4.0). MNP's chapters 22-23 are
empty in the LibreTexts edition, and about a quarter of it teaches MATLAB, which the companion
replaces. The worked material of lessons 02-06 and 12 comes from Leonardo's own development
record, where each case was a real defect.

## Lessons

| # | Lesson | Reading | Computed with Leonardo |
|---|---|---|---|
| 01 | What a floating-point number holds | MNP §4.6 | `exact on` and `off`: `0.1` as a decimal and as the binary fraction a `Double` stores |
| 02 | Cancellation: the quadratic formula | none | `solve` on `x^2 + 1e8x + 1 = 0`, the textbook root against the stable form |
| 03 | Cancellation: the variance | none | `variance` two-pass against the one-pass `E[X²] - E[X]²` on a sample with a large mean |
| 04 | Conditioning | MNP §17.3.10 | the Hilbert matrix: exact `det` against the `Double` one, `cond` |
| 05 | Rank, units and thresholds | MNP §16.4 | `rank`, `svd`, why a fixed threshold is a claim about units |
| 06 | Interval arithmetic | none | intervals `[lo, hi]`, containment, dependency widening |
| 07 | Root finding | MNP Ch 29; Calculus Vol 1 4.9 | bisection and Newton's method by repeated assignment, against `solve` |
| 08 | Differentiation and linear approximation | MNP Ch 3; Calculus Vol 1 4.2 | the difference quotient against `derive` as the step shrinks: truncation against rounding |
| 09 | Numerical integration | MNP Ch 7; Calculus Vol 1 5.1, Vol 2 3.6 | midpoint, trapezoid and Simpson as `sum`s against `integral`; the error bounds (MNP has no Simpson's rule) |
| 10 | Approximation by series | Calculus Vol 2 6.3-6.4 | `taylor` and its remainder, `pade` |
| 11 | Differential-equation steppers | MNP Ch 21; Calculus Vol 2 4.2 | `odeStep` with `euler`, `rk4`, `rk45`: order of accuracy, step doubling, absolute stability and stiffness, a stiff problem declined |
| 12 | The cost of exactness | none | `exact precision`: time against digits, and when a `Double` is enough |
| 13 | Monte Carlo (optional) | MNP Unit II | `draw` with a seed, estimates and their error against the exact `integral` |

## Outside the course

- Large sparse systems, iterative linear solvers, eigenvalue algorithms as a subject.
- Partial differential equations and implicit (stiff) methods.

## Open questions

- Whether lesson 06 moves after lesson 07, so that intervals meet root bracketing.
- How much of the development record each lesson quotes.
