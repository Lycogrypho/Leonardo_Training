# SI - Statistical Inference: preliminary syllabus

*Preliminary, 2026-10-17. The lesson list is planned; no lesson is written. The features marked
in the last column (F_0129-F_0131, F_0135) were added on 2026-10-17 and reach readers with the
release after 3.8.2.*

## Purpose

A computational companion to the inference half of OpenStax *Introductory Statistics 2e*:
intervals and tests computed from their formulas, so the reader sees each statistic rather than
a calculator's answer.

## Prerequisites

**FP**.

## Base texts

- OpenStax *Introductory Statistics 2e*, Barbara Illowsky and Susan Dean, 2023, chapters 2 and
  8 to 13.
- OpenStax *Introductory Business Statistics 2e*, Alexander Holmes, Barbara Illowsky and Susan
  Dean, 2023, chapter 13, the only one of the books with multiple regression.

Both are licensed CC BY-NC-SA 4.0: a lesson that adapts them carries the same licence, credits
the book and its openstax.org page, and prints "Access for free at openstax.org."

## Lessons

| # | Lesson | Reading | Computed with Leonardo | Added by |
|---|---|---|---|---|
| 01 | Describing a sample | Intro Stats Ch 2 | `mean`, `variance`, `stddev`, `pvariance`; median, quartiles and the five-number summary; a histogram in the browser | F_0129, F_0135 |
| 02 | Confidence intervals | Intro Stats Ch 8 | `confint`; z and proportion intervals from `quantile` | |
| 03 | Hypothesis tests on one sample | Intro Stats Ch 9 | `ttest`; one-sided and proportion tests from `cdf` | |
| 04 | Two samples | Intro Stats Ch 10 | the two-sample t-test (Welch and pooled), two proportions, matched pairs | F_0130 |
| 05 | Chi-squared tests | Intro Stats Ch 11 | `chisqtest` for goodness of fit and on a contingency table for independence and homogeneity | F_0130 |
| 06 | Correlation and simple regression | Intro Stats Ch 12 | `correlation`, `covariance`, `regress` | |
| 07 | Analysis of variance | Intro Stats Ch 13 | the F distribution, the test of two variances, one-way ANOVA | F_0131 |
| 08 | Multiple regression | Business Stats Ch 13 | `regress` with several columns, dummy variables, log transforms | |
| 09 | Regression done carefully | none | QR against the normal equations, `wregress`, ridge `regress(X, y, lambda)` | |

## Supplementary readings

- MIT's *Math, Numerics, and Programming* (CC BY-NC-SA 4.0), Ch 10 and 19: confidence intervals
  and regression inference in engineering examples, for lessons 02, 06 and 08.
- Standridge, *Beyond Lean: Simulation in Practice* (CC BY-NC-SA 4.0), Ch 3-4: fitting
  distributions and comparing scenarios, for lessons 02-04.

## Outside the course

- The labs that need data collected in class.
- Nonparametric tests.

## Open questions

- Whether lesson 09 belongs here or in **NM**.
