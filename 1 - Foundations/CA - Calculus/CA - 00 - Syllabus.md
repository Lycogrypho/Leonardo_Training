---
title: "CA - Calculus"
permalink: /ca/
parent: "Foundations"
nav_order: 2
has_children: true
---
# CA - Calculus: syllabus

## Purpose

A computational companion to *CLP Calculus*. CA is for **verification and review**: its reader
has met calculus by hand and uses Leonardo to check answers, sweep parameters and reach examples
too long for paper. It is not a first course in calculus.

## Prerequisites

None among the courses. Precalculus is assumed; OpenStax *Precalculus 2e* is the refresher, and
the appendices of CLP-1 collect the high-school material the book relies on.

## Base texts

- Feldman, Rechnitzer and Yeager, [*CLP Calculus*](https://personal.math.ubc.ca/~CLP/)
  (University of British Columbia, CC BY-NC-SA 4.0), the primary book: CLP-1 *Differential
  Calculus*, CLP-2 *Integral Calculus*, CLP-3 *Multivariable Calculus* and CLP-4 *Vector
  Calculus*, each with a problem book. The lessons link the web edition at section level.
- Hartman et al., [*APEX Calculus*](https://opentext.uleth.ca/apex-calculus/) (CC BY-NC 4.0), for
  alternative presentations and further examples.

Cited as a reading only: Strang and Herman, OpenStax *Calculus*, volumes 1 to 3.

## Lessons

Each lesson takes about an hour. A topic too long for one hour is split into parts, numbered
01A, 01B and so on.

| # | Lesson | Reading (CLP) | Computed with Leonardo |
|---|---|---|---|
| 01A | Limits and the limit laws | CLP-1 [1.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_first_lim.html)-[1.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_4.html) | `limit`, approach tables with `tabulate`, one-sided limits |
| 01B | Limits at infinity and continuity | CLP-1 [1.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_5.html)-[1.6](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_6.html) | `limit` at `inf`, degree comparison, continuity checked at a point, `solve` for an interval |
| 02A | The definition of the derivative | CLP-1 [2.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_1.html)-[2.3](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_3.html) | the difference quotient through `limit` at a point, `derive`, tangent lines |
| 02B | The rules of differentiation | CLP-1 [2.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_4.html)-[2.10](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_diff_logs.html) | `derive` for products, quotients, exponentials, trigonometric functions and the chain rule, checked by `simplify` and `==` |
| 02C | Implicit derivatives, the mean value theorem and higher derivatives | CLP-1 [2.11](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_11.html)-[2.14](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_higher_diff.html) | implicit derivatives as `-F_x/F_y` from partials, inverse trigonometric functions, `solve` for the mean value point, nested `derive` |
| 03A | Rates: velocity, related rates, growth and decay | CLP-1 [3.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_vel_acc.html)-[3.3](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_ExpGthDecay.html) | `derive` in time, `solve` for an instant, `ode` for growth and decay |
| 03B | Taylor polynomials and l'Hôpital's rule | CLP-1 [3.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_DIFFTaylor.html), [3.7](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_4_7.html) | `taylor`, `maclaurin`, the error against the function, indeterminate forms through `limit` |
| 03C | Optimisation and sketching graphs | CLP-1 [3.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_optimise.html)-[3.6](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_curve_sketch.html) | `stationary` with its classification, `solve` on the second derivative, `minimize` |
| 04A | Antiderivatives and the definite integral | CLP-1 [4.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_antidiff.html); CLP-2 [1.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_intdef.html)-[1.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_def_int.html) | `integral` indefinite, checked by `derive`; Riemann sums with `sum` and `tabulate` against the definite `integral` |
| 04B | The fundamental theorem and substitution | CLP-2 [1.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_fundamental.html)-[1.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_subs.html) | `F(b) - F(a)` from the antiderivative, exactly, against the definite `integral`; substitution |
| 05A | Areas and volumes | CLP-2 [1.5](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_area.html)-[1.6](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_int_volumes.html) | intersections by `solve`, areas and volumes as definite integrals |
| 05B | Work, averages, centres of mass and separable equations | CLP-2 [2.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_work.html)-[2.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_sep_de.html) | the same integrals with a physical meaning; a separable equation solved by hand and checked with `ode` |
| 06A | Integration by parts and trigonometric integrals | CLP-2 [1.7](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_intbyparts.html)-[1.8](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigint.html) | `integral` checked by differentiating back |
| 06B | Trigonometric substitution and partial fractions | CLP-2 [1.9](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigsub.html)-[1.10](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_parfrac.html) | `integral` on radicals and rational functions, the decomposition checked by `expand` |
| 06C | Improper integrals | CLP-2 [1.12](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_improp_int.html) | `integral` with an infinite or singular end, checked by the antiderivative and `limit`; comparison |
| 07A | Sequences and series | CLP-2 [3.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-3.html)-[3.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-4.html) | terms with `tabulate`, partial sums with `sum`, limits of sequences |
| 07B | Convergence tests | CLP-2 [3.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html)-[3.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-6.html) | the limits the tests need, partial sums against a known sum |
| 08A | Power series | CLP-2 [3.5](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-7.html) | radius of convergence by `limit`, partial sums |
| 08B | Taylor series | CLP-2 [3.6](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-8.html) | `taylor`, `maclaurin`, the remainder against the function, `pade` |
| 09A | Partial derivatives and the chain rule | CLP-3 [2.1](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_limits.html)-[2.4](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_chain_rule.html) | `derive` in one variable at a time, mixed partials |
| 09B | Tangent planes, linear approximation and the gradient | CLP-3 [2.5](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_tangent_planes.html)-[2.7](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_directional_derivatives.html) | `grad`, directional derivatives with `dot`, the linearisation's error |
| 09C | Maxima, minima and Lagrange multipliers | CLP-3 [2.9](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_max.html)-[2.10](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_Lagrange.html) | `stationary` with its classification, `hessian`, `lagrange` |
| 10A | Double integrals | CLP-3 [3.1](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_2d_integrals.html)-[3.4](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_surface_area.html) | iterated `integral` with variable inner limits, polar coordinates |
| 10B | Triple integrals and changes of variables | CLP-3 [3.5](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_3d_integrals.html)-[3.8](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_Jacobian.html) | triple iterated `integral`, `det(jacobian(...))` |
| 11A | Curves and integrals along curves | CLP-4 [1.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_curve_derivs.html), [1.6](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_lineIntegral.html) | velocity and speed by `derive`, arc length and integrals along a curve as ordinary integrals |
| 11B | Vector fields and line integrals | CLP-4 [2.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_vfDefs.html), [2.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_conservativeFields.html)-[2.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_workIntegrals.html) | `grad` for a potential, `curl` as the test, work integrals parametrised |
| 11C | Surface integrals and flux | CLP-4 [3.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_paramSurfaces.html)-[3.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_fluxIntegrals.html) | normals by `cross`, surface and flux integrals as iterated integrals |
| 11D | Divergence, curl and the integral theorems | CLP-4 [4.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_graadDivCurl.html)-[4.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_StokesThm.html) | `div`, `curl`, `laplacian` in Cartesian, cylindrical and spherical coordinates; both sides of each theorem computed |

## Outside the course

- CLP-1 chapter 0 and the appendices of high-school material: the prerequisites.
- Numerical integration (CLP-2 1.11), Newton's method (CLP-1 appendix C) and numerical
  differential equations (CLP-2 appendix D) belong to **NM**.
- Vectors, lines and planes (CLP-3 chapter 1) are covered by **LA**.
- Sums of infinite series in general: `sum` takes finite bounds only. Where it closes a partial
  sum (polynomial and geometric terms), `limit` takes that to infinity; otherwise Leonardo gives
  partial sums and the limits the convergence tests need.
- Three-dimensional graphics: quadric surfaces, level surfaces and vector-field plots.
- The optional sections of CLP-4 (polar coordinates, central forces, planetary motion).
