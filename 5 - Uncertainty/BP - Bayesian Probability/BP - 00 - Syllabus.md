# BP - Bayesian Probability: preliminary syllabus

*Preliminary, 2026-10-17. The lesson list is planned; no lesson is written and no base text is
chosen.*

## Purpose

Probability as a degree of belief updated by evidence, computed exactly where it can be: Bayes'
theorem over finite hypotheses, and conjugate updating for the classical pairs.

## Prerequisites

**FP**.

## Base text

**Not chosen.** None of the books surveyed on 2026-10-17 treats Bayesian inference beyond Bayes'
rule itself, and none has conjugate priors. Readings for lessons 01-03:

- Lehman, Leighton and Meyer, *Mathematics for Computer Science* (CC BY-NC-SA 4.0), §17.4-17.5:
  Bayes' rule, the mammogram example, the law of total probability.
- Penfield, *Information and Entropy* (MIT, CC BY-NC-SA 4.0), §5.4 and §8.1: finite-hypothesis
  inference through a noisy channel.

Candidates to survey for lessons 04-07, licences unchecked: *Think Bayes* (Downey) and *Bayes
Rules!* (Johnson, Ott and Dogucu).

## Lessons

| # | Lesson | Computed with Leonardo |
|---|---|---|
| 01 | Bayes' theorem | `bayes(prior, likelihood)`, exact on exact input; the screening-test example |
| 02 | Discrete hypotheses | a prior and likelihood as rows, the posterior and its normalisation |
| 03 | Sequential updating | each posterior used as the next prior |
| 04 | The beta-binomial model | `betadist`, `posterior` with `binomial(n, p)` |
| 05 | The gamma-Poisson model | `gammadist` (shape and rate), `posterior` with `poisson(lambda)` |
| 06 | The normal-normal model | `posterior` with known standard deviation |
| 07 | Reading a posterior | `mean`, `variance`, `quantile` and credible intervals of the result |
| 08 | Maximum entropy (optional) | entropy as a finite `sum`, the maximum-entropy distribution by `lagrange`; Penfield Ch 8-9 |

## Outside the course

- General posteriors with no closed form, and Monte Carlo sampling.
- Hierarchical models and model comparison.

## Open questions

- The base text and its licence (step 0).
