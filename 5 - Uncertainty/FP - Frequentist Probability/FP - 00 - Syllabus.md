# FP - Frequentist Probability: preliminary syllabus

*Preliminary, 2026-10-17. The lesson list is planned; no lesson is written.*

## Purpose

A computational companion to the probability half of OpenStax *Introductory Statistics 2e*:
every table lookup and calculator keystroke replaced by a computation, and every distribution
explored beyond the cases the book can print.

## Prerequisites

None required; **CA** is suggested, since a density is read through its integral.

## Base text

OpenStax *Introductory Statistics 2e*, Barbara Illowsky and Susan Dean, 2023, chapters 3 to 7.
Licence CC BY-NC-SA 4.0: a lesson that adapts the text carries the same licence, credits the
book and its openstax.org page, and prints "Access for free at openstax.org." The book assumes
intermediate algebra, not calculus.

## Lessons

| # | Lesson | Reading | Computed with Leonardo |
|---|---|---|---|
| 01 | Probability rules | Ch 3.1-3.3 | exact fractions with `exact on` |
| 02 | Conditional probability and contingency tables | Ch 3.4-3.5 | tables as matrices, conditional probabilities exactly |
| 03 | Discrete random variables | Ch 4.1-4.2 | expectation and variance as finite `sum`s |
| 04 | The binomial and Poisson distributions | Ch 4.3, 4.6 | `binomial`, `poisson`, `pdf`, `cdf`, `prob` |
| 05 | The geometric and hypergeometric distributions | Ch 4.4-4.5 | `geometric`, `hypergeometric` with every query (F_0132, from the release after 3.8.2) |
| 06 | Continuous distributions | Ch 5 | `uniform`, `exponential`; probability as the integral of the density |
| 07 | The normal distribution | Ch 6 | `normal`, `cdf`, `quantile`, in place of the printed table |
| 08 | Expectation and variance by linearity | Ch 4.2, 7 | `expect`, `variance`, `E[aX + b]` |
| 09 | The central limit theorem | Ch 7 | `draw` for seeded samples, `mean` of samples against the theorem, `hist` in the browser (F_0135) |

## Supplementary readings

- Lehman, Leighton and Meyer, *Mathematics for Computer Science* (CC BY-NC-SA 4.0), Ch 16-19: a
  more rigorous treatment of the discrete half (events, conditional probability, random
  variables, deviation), for lessons 01-05 and 08.
- MIT's *Math, Numerics, and Programming* (CC BY-NC-SA 4.0), Ch 9: random variables, the normal
  distribution and the central limit theorem, for lessons 06-09.

## Outside the course

- Set operations and Venn diagrams (Ch 3.5 in part): probabilities are computed, regions are
  not drawn.
- The labs that need data collected in class.

## Open questions

- Whether lesson 05 is worth its place without geometric and hypergeometric distributions built
  into Leonardo.
