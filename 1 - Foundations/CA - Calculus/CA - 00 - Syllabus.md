# CA - Calculus: preliminary syllabus

*Preliminary, 2026-10-17. The lesson list and its readings are planned; no lesson is written.*

## Purpose

A computational companion to OpenStax *Calculus*. CA is for **verification and review**: its
reader has met calculus by hand and uses Leonardo to check answers, sweep parameters and reach
examples too long for paper. It is not a first course in calculus.

## Prerequisites

None among the courses. Precalculus is assumed; OpenStax *Precalculus 2e* is the refresher.

## Base text

OpenStax *Calculus*, volumes 1 to 3, Gilbert Strang and Edwin Herman, 2016. Licence CC BY-NC-SA
4.0: a lesson that adapts the text carries the same licence, credits the book and its
openstax.org page, and prints "Access for free at openstax.org."

## Lessons

| # | Lesson | Reading | Computed with Leonardo |
|---|---|---|---|
| 01 | Limits | Vol 1 Ch 2 | `limit` (one-sided, at infinity), approach tables with `tabulate`, `solve` an inequality for δ |
| 02 | Derivatives | Vol 1 Ch 3 | `derive`; the difference quotient through `limit`; implicit derivatives as `-F_x/F_y` from partials |
| 03 | Applications of derivatives | Vol 1 Ch 4 (4.1-4.8, 4.10) | `stationary`, `solve` on the second derivative, `taylor` of order 1, L'Hôpital through `limit`, `minimize` |
| 04 | Integration | Vol 1 Ch 5 | Riemann sums with `sum` against `integral`, antiderivatives checked by `derive` |
| 05 | Applications of integration | Vol 1 Ch 6 | intersections by `solve`, areas, volumes and arc lengths as definite integrals, growth and decay with `ode` |
| 06 | Techniques of integration | Vol 2 Ch 3 (3.1-3.5, 3.7) | `integral` (parts, trigonometric powers and substitution, partial fractions), checked by differentiating back; improper integrals by `limit` |
| 07 | Sequences and series | Vol 2 Ch 5 | terms and partial sums with `tabulate` and `sum`, ratio and root limits with `limit` |
| 08 | Power series | Vol 2 Ch 6 | `taylor`, `maclaurin`, the remainder against the function, `pade` for comparison |
| 09 | Functions of several variables | Vol 3 Ch 2 (primer), Ch 4 (4.3-4.8) | partial `derive`, `grad`, `hessian`, `stationary` with classification, `lagrange` |
| 10 | Multiple integration | Vol 3 Ch 5 | iterated `integral` with variable inner limits; change of variables with `det(jacobian(...))` |
| 11 | Vector calculus | Vol 3 Ch 6 (6.1, 6.3, 6.5, 6.7, 6.8) | `div`, `curl`, `laplacian` in Cartesian, cylindrical and spherical coordinates; potentials by `integral`; line and surface integrals parametrised into ordinary integrals |

## Outside the course

- Vol 1 Ch 1 (precalculus review) and Vol 2 Ch 1-2, which repeat Vol 1 Ch 5-6.
- Parametric and polar curves (Vol 2 Ch 7, the same as Vol 3 Ch 1) and space curves (Vol 3
  Ch 3): their integrals can be set up by hand, but Leonardo draws neither kind of curve. An
  optional lesson at most.
- Convergence verdicts for infinite series: Leonardo computes partial sums and the limits the
  tests need, never a sum to infinity.
- Three-dimensional graphics: quadric surfaces, level surfaces, vector-field plots.
- Vol 2 Ch 4 and Vol 3 Ch 7 belong to **DE**; Vol 1 4.9, Vol 2 3.6 and 4.2 to **NM**.

## Open questions

- Whether lesson 07 earns a place of its own or folds into lesson 08.
- Which [T] (technology) exercises of the book each lesson reproduces.
