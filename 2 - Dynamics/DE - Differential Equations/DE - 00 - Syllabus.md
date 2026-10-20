# DE - Differential Equations: preliminary syllabus

*Preliminary, 2026-10-17. The lesson list and its readings are planned; no lesson is written.*

## Purpose

A computational companion for ordinary differential equations: closed-form solutions checked by
substitution, numerical solutions checked by their own certificate, and models read from both.

## Prerequisites

**CA**. **LA** helps for lessons 09 and 10.

## Base texts

- OpenStax *Calculus* volume 2, chapter 4, and volume 3, chapter 7 (Strang and Herman, CC
  BY-NC-SA 4.0), for first- and second-order equations.
- Hallauer, *Introduction to Linear Time-Invariant Dynamic Systems for Students of Engineering*
  (Virginia Tech; LibreTexts, CC BY-NC 4.0), for the Laplace-transform method and engineering
  examples of second-order systems.
- Woolf et al., *Chemical Process Dynamics and Controls* (University of Michigan; LibreTexts, CC
  BY 3.0), §10.1-10.5, for linear systems, linearisation and the phase plane.

These replace Lebl's *Differential Equations for Engineers*, planned in 2026-09 but not in the
textbook folder. Woolf is a process-control book of uneven rigour, so lessons 09 and 10 lean on
the computation more than on the reading.

## Lessons

| # | Lesson | Reading | Computed with Leonardo |
|---|---|---|---|
| 01 | Initial-value problems and direction fields | Calculus Vol 2 4.1-4.2 | `ode`, slopes tabulated with `tabulate`, `odeSolve` with `euler` |
| 02 | Separable equations | Calculus Vol 2 4.3 | `ode` closed forms, equilibria by `solve` |
| 03 | The logistic equation | Calculus Vol 2 4.4 | `ode`, equilibria and their stability, `plot` |
| 04 | First-order linear equations | Calculus Vol 2 4.5; Hallauer Ch 3 | `ode` by integrating factor, checked by `derive`; time constants |
| 05 | Second-order linear equations | Calculus Vol 3 7.1; Hallauer Ch 7, 9 | characteristic roots by `solve` (complex included), the Wronskian by `det`, the equation as a first-order system |
| 06 | Nonhomogeneous equations | Calculus Vol 3 7.2 | undetermined coefficients checked by `derive` |
| 07 | Oscillations and circuits | Calculus Vol 3 7.3; Hallauer Ch 10 | damping and resonance swept over a parameter; spring-mass and RLC models |
| 08 | The Laplace-transform method | Hallauer Ch 2, 8 | `laplace`, `invlaplace`, partial fractions, the impulse response |
| 09 | Linear systems | Woolf §10.3-10.4; Hallauer Ch 12 | `eig`, `expm`, `ode` with a column of states |
| 10 | Nonlinear systems and the phase plane | Woolf §10.1-10.2, 10.5 | equilibria by `solve`, `jacobian` and `eigen` at each, `odeSolve` with `rk45` |
| 11 | Trusting a numerical solution | MIT *Math, Numerics, and Programming* Ch 21 | step doubling, stiffness, the three steppers compared |

## Outside the course

- Partial differential equations and boundary-value problems.
- Series solutions and Bessel functions (Calculus Vol 3 7.4): a truncated series can be checked
  with `taylor`, but Leonardo neither solves recurrences nor has Bessel functions.
- Implicit methods for stiff problems: Leonardo declines a stiff problem rather than answer it.

## Open questions

- Whether lesson 11 stays here or is left to **NM** lesson 11.
