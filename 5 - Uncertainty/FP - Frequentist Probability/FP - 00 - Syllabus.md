---
title: "FP - Frequentist Probability"
permalink: /fp/
parent: "Uncertainty"
nav_order: 1
has_children: true
---
# FP - Frequentist Probability: syllabus

## Purpose

A computational companion to the probability chapters of Siegrist's *Probability, Mathematical
Statistics, and Stochastic Processes*. Every table lookup and calculator keystroke becomes a
computation, and every distribution is explored beyond the cases a book can print.

## Prerequisites

None required. **CA** is suggested: the primary book assumes calculus, and a density is read
through its integral.

## Base texts

- Kyle Siegrist, [*Probability, Mathematical Statistics, and Stochastic
  Processes*](https://www.randomservices.org/random/) (University of Alabama in Huntsville, CC BY
  2.0), the primary book. It is written for readers who know calculus. The lessons link its web
  edition at section level, and a lesson that adapts it credits the author and links the home
  site, as its licence asks.
- David M. Lane (project leader), [*Online Statistics Education: A Multimedia Course of
  Study*](https://onlinestatbook.com/) (Rice University, public domain), alongside: an
  algebra-level reading for the topics it covers, where Siegrist is heavy.

Cited as a reading only: Illowsky and Dean, OpenStax *Introductory Statistics 2e*, chapters 3 to
7.

## Lessons

| # | Lesson | Reading | Computed with Leonardo |
|---|---|---|---|
| 01 | Probability rules | Siegrist [1.3](https://www.randomservices.org/random/prob/Probability.html), [0.8](https://www.randomservices.org/random/foundations/Structures.html); Lane [5.2](https://onlinestatbook.com/2/probability/basic.html), [5.5](https://onlinestatbook.com/2/probability/permutations.html) | exact fractions with `exact on`, `binom` and `fact` for counting |
| 02A | Conditional probability and independence | Siegrist [1.4](https://www.randomservices.org/random/prob/Conditional.html)-[1.5](https://www.randomservices.org/random/prob/Independence.html); Lane [5.2](https://onlinestatbook.com/2/probability/basic.html) | tables as matrices, read with `at`, conditional probabilities exactly, independence tested on a whole table |
| 02B | Total probability and Bayes' theorem | Siegrist [1.4](https://www.randomservices.org/random/prob/Conditional.html); Lane [5.12](https://onlinestatbook.com/2/probability/base_rates.html) | a table built along its rows and read down a column, the posterior as a function of the base rate |
| 03 | Discrete random variables | Siegrist [2.2](https://www.randomservices.org/random/dist/Discrete.html), [3.1](https://www.randomservices.org/random/expect/Properties.html), [3.3](https://www.randomservices.org/random/expect/Variance.html) | expectation and variance as finite `sum`s |
| 04 | The binomial and Poisson distributions | Siegrist [10.2](https://www.randomservices.org/random/bernoulli/Binomial.html), [13.4](https://www.randomservices.org/random/poisson/Poisson.html); Lane [5.7](https://onlinestatbook.com/2/probability/binomial.html), [5.9](https://onlinestatbook.com/2/probability/poisson.html) | `binomial`, `poisson`, `pdf`, `cdf`, `prob` |
| 05 | The geometric and hypergeometric distributions | Siegrist [10.3](https://www.randomservices.org/random/bernoulli/Geometric.html), [11.2](https://www.randomservices.org/random/urn/Hypergeometric.html); Lane [5.11](https://onlinestatbook.com/2/probability/hypergeometric.html) | `geometric`, `hypergeometric` with every query |
| 06 | Continuous distributions | Siegrist [2.3](https://www.randomservices.org/random/dist/Continuous.html), [the uniform distribution](https://www.randomservices.org/random/special/UniformContinuous.html), [13.2](https://www.randomservices.org/random/poisson/Exponential.html) | `uniform`, `exponential`; probability as the integral of the density |
| 07 | The normal distribution | Siegrist [the normal distribution](https://www.randomservices.org/random/special/Normal.html); Lane [7.3](https://onlinestatbook.com/2/normal_distribution/areas_normal.html), [7.5](https://onlinestatbook.com/2/normal_distribution/standard_normal.html) | `normal`, `cdf`, `quantile`, in place of the printed table |
| 08 | Expectation and variance by linearity | Siegrist [3.1](https://www.randomservices.org/random/expect/Properties.html), [3.5](https://www.randomservices.org/random/expect/Covariance.html); Lane [effects of transformations](https://onlinestatbook.com/2/summarizing_distributions/transformations.html), [variance sum law](https://onlinestatbook.com/2/summarizing_distributions/variance_sum_law.html) | `expect`, `variance`, `E[aX + b]` |
| 09 | The central limit theorem | Siegrist [5.2](https://www.randomservices.org/random/sample/Mean.html)-[5.4](https://www.randomservices.org/random/sample/CLT.html); Lane [9.5](https://onlinestatbook.com/2/sampling_distributions/samp_dist_mean.html) | `draw` for seeded samples, `mean` of samples against the theorem, a histogram |

Siegrist's section numbers are chapter and section as its contents pages list them; its chapter
on special distributions has unnumbered sections, named instead. Lane's are the position in a
chapter's contents.

## Supplementary readings

- Lehman, Leighton and Meyer, *Mathematics for Computer Science* (CC BY-NC-SA 4.0), Ch 16-19: a
  more rigorous treatment of the discrete half (events, conditional probability, random
  variables, deviation), for lessons 01-05 and 08.
- MIT's *Math, Numerics, and Programming* (CC BY-NC-SA 4.0), Ch 9: random variables, the normal
  distribution and the central limit theorem, for lessons 06-09.

## Outside the course

- Set operations and Venn diagrams: probabilities are computed, regions are not drawn.
- Experiments that need data collected by hand: seeded draws stand in for them.
- Siegrist's measure-theoretic foundations (most of chapter 0) and its stochastic processes.

## Open questions

None at present.
