---
title: "FP 07 - The normal distribution"
permalink: /fp/07/
nav_order: 8
parent: "FP - Frequentist Probability"
grand_parent: "Uncertainty"
---

# FP 07 - The normal distribution

**Goal:** after this lesson you can find the probability that a normal variable falls in an
interval, find the value that leaves a given probability below it, and turn any normal question
into a question about the standard normal with a standard score.

**Before you start**

- **Prerequisites:** FP 06 for a density, its distribution function and probability as an area,
  and [FP 03](../03/) for the mean and the standard deviation of a random variable.
  [CA 04A](../../ca/04a/) shows the definite integral as an area, if you want to revise it.
- **Study first:** Siegrist, *Probability, Mathematical Statistics, and Stochastic Processes*,
  [The Normal Distribution](https://www.randomservices.org/random/special/Normal.html), in the
  chapter on special distributions. Read the opening, then the two parts "The Standard Normal
  Distribution" and "The General Normal Distribution". In each part read the distribution
  functions, and in the moments read only the mean and the variance. In "Related distributions"
  read the results on linear transformations and the standard score. You may skip the proofs
  under "Details", the higher moments, skewness and kurtosis, the generating functions, and
  everything after the standard score.
- **Alternatives:** Lane, *Online Statistics Education*,
  [7.3 Areas under normal distributions](https://onlinestatbook.com/2/normal_distribution/areas_normal.html)
  and [7.5 Standard normal distribution](https://onlinestatbook.com/2/normal_distribution/standard_normal.html).
  They need only algebra, and they are a gentler start than Siegrist.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`normal(m, s)` with `cdf`, `prob` and `quantile`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#distributions--first-class-values),
in place of the printed table.
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms)
lists several answers in one row, and the definite
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration) measures
an area under the bell.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. A random variable `X` takes the values 0, 1 and 2 with probabilities 1/4, 1/2 and 1/4. Find
   its mean and its variance. ([FP 03](../03/))
2. For the same `X`, what is the probability that `X ≤ 1`? ([FP 03](../03/))
3. Find the area under the line `y = 2x` between `x = 0` and `x = 1/2`.
   ([CA 04A](../../ca/04a/))

<details markdown="1">
<summary>Answers</summary>

1. The mean is 1 and the variance is 1/2. The mean is `0·1/4 + 1·1/2 + 2·1/4 = 1`. The variance
   is `(0 - 1)²·1/4 + (1 - 1)²·1/2 + (2 - 1)²·1/4 = 1/2`.
2. The probability is 3/4, the sum `1/4 + 1/2` of the probabilities of 0 and 1.
3. The area is 1/4. It is `∫₀^(1/2) 2x dx`, a triangle with base 1/2 and height 1.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Why does the same bell-shaped curve turn up for heights, test scores, measurement errors and the
volume of beer in a bottle? Siegrist's opening gives the reason: a quantity that adds up many
small independent effects tends to be normal. [FP 09](../09/) shows this at work. In this lesson
you learn to compute with the curve. You will find the probability of an interval, and the value
that cuts off a given probability. Books do this with a printed table of one curve, the
*standard normal*. Leonardo computes the same numbers directly, for any mean and standard
deviation.

Think of the bell as a pile of sand on flat ground, one kilogram in all. The probability that
the variable falls in an interval is the share of sand above that stretch of ground. Now lay two
rulers along the ground under the pile. The first is marked in the units of the question, such as
litres. The second is marked in standard deviations from the middle: -2, -1, 0, 1, 2. Changing
ruler moves no sand. So 0.48 litres on the first ruler and -2 on the second mark the same spot,
with the same sand to their left. The pile is the distribution, the sand is the probability, and
the second ruler is the standard score.

![Two panels. Left: a bell-shaped pile of sand, the volume of a bottle with mean 0.50 L and standard deviation 0.01 L, stands above two rulers, one in litres from 0.48 to 0.52 and one marked z from -2 to 2. A dashed line joins 0.48 to -2, and a stick figure says: 0.48 litres on this ruler is -2 on the other one. Right: the sand left of that mark is shaded, and the figure scoops it into a bucket, saying: same spot, same sand, about 2% of the pile. A second figure raises both arms: one table for every normal! The caption says that the probability of an interval is the share of sand above it, that the standard score is a second ruler marked in standard deviations, and that changing ruler moves no sand, so the standard normal answers every normal question.](FP%20-%2007%20-%20Comic.svg)

The lesson has two cycles. The first works with the standard normal, the second with any normal
distribution and its standard score. Then "Where the habit fails" shows how fast the bell's tails
thin out.

## The standard normal distribution

**Read:** Siegrist,
[The Normal Distribution](https://www.randomservices.org/random/special/Normal.html), the part
"The Standard Normal Distribution": its distribution functions, and the mean and variance in its
moments. Study them before going on.

**Key idea.**

- The *standard normal* variable `Z` has the density `φ(z) = e^(-z²/2)/√(2π)`. Its graph is a
  bell, symmetric about 0, with mean 0 and standard deviation 1.
- Its distribution function `Φ(z) = P(Z ≤ z)` is the area under the bell to the left of `z`.
  It has no formula in elementary functions. Books print a table of it, and Leonardo answers
  `cdf(normal(0, 1), z)`.
- The area between `a` and `b` is `Φ(b) - Φ(a)`, which is `prob(normal(0, 1), a, b)`.
- By symmetry, `Φ(-z) = 1 - Φ(z)`. Half of the area lies on each side of 0.
- The *quantile* of order `p` is the `z` with area `p` to its left, `Φ⁻¹(p)`. Leonardo answers
  `quantile(normal(0, 1), p)`.
- About 68%, 95% and 99.7% of the area lie within 1, 2 and 3 standard deviations of the mean.
- The usual trap: `cdf` gives the area to the left. The area to the right of `z` is `1 - Φ(z)`.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes
answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Lane's table in 7.5 gives the area below `z = -2.5` as 0.0062. *Predict* the area above
`z = 2.5`. Then let Leonardo read both:

```scala mdoc:passthrough
lesson.show("cdf(normal(0, 1), -2.5)", "1 - cdf(normal(0, 1), 2.5)")
```

The two areas are equal, as the symmetry promises. You may wonder why the answer is a decimal
under `exact on`. Leonardo's note says it: the area under the bell has no exact closed form, so a
decimal is the honest answer. Every normal probability on this page is a decimal for that reason.

Is `cdf` really an area? Let's measure the area under the density between -1 and 1 with the
integral of [CA 04A](../../ca/04a/), and compare it with `prob`. Then `tabulate` repeats `prob`
for 1, 2 and 3 standard deviations. *Predict* the three numbers in the row.

```scala mdoc:passthrough
lesson.show("integral(exp(-x^2/2)/√(2*pi), x, -1, 1)", "prob(normal(0, 1), -1, 1)",
            "tabulate(prob(normal(0, 1), -k, k), k, 1, 3)")
```

The integral and `prob` agree on 0.68269. The row is the 68-95-99.7 rule, with more digits.

Now the other direction. Which `z` leaves 97.5% of the area to its left? *Predict* it from the
row above: 95% lies between -2 and 2, so the answer is close to 2.

```scala mdoc:passthrough
lesson.show("quantile(normal(0, 1), 0.975)")
```

The answer is 1.96, to two decimals. It is the 1.96 that statistics books quote for a 95%
interval, and the second cycle comes back to it.

**Your turn.**

1. *By hand, then check.* You are told that `Φ(1) = 0.84134`. Find `P(Z > 1)`, `P(Z < -1)` and
   `P(-1 < Z < 1)` without a table.
2. *With the tool.* Find the first and the third quartiles of the standard normal, and the
   interquartile range between them. Then find the quantiles of order 0.05 and 0.95. (Siegrist,
   the exercises on quantiles in "The Standard Normal Distribution".)
3. *Explain why.* `quantile(normal(0, 1), 0.025)` is the negative of
   `quantile(normal(0, 1), 0.975)`. Explain why, with the picture of the bell.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** `P(Z > 1)` and `P(Z < -1)` are both 0.15866, and `P(-1 < Z < 1)` is 0.68268. The area
above 1 is `1 - 0.84134 = 0.15866`. By symmetry the area below -1 is the same. The middle is what
is left, `1 - 2·0.15866 = 0.68268`. Leonardo agrees:

```scala mdoc:passthrough
lesson.show("1 - cdf(normal(0, 1), 1)", "cdf(normal(0, 1), -1)", "prob(normal(0, 1), -1, 1)")
```

Why 0.68269 and not 0.68268? Your value of `Φ(1)` was rounded to five decimals, and doubling the
rounded tail moves the last digit. Leonardo works from the unrounded tail.

**2.** The quartiles are -0.67449 and 0.67449, so the interquartile range is 1.34898. The
quantiles of order 0.05 and 0.95 are -1.64485 and 1.64485.

```scala mdoc:passthrough
lesson.show("quantile(normal(0, 1), 0.25)", "quantile(normal(0, 1), 0.75)",
            "quantile(normal(0, 1), 0.75) - quantile(normal(0, 1), 0.25)",
            "quantile(normal(0, 1), 0.05)", "quantile(normal(0, 1), 0.95)")
```

Each pair is symmetric about 0, which is the point of exercise 3.

**3.** The bell is symmetric about 0. The quantile of order 0.975 leaves 2.5% of the area to its
right. Its mirror image leaves the same 2.5% to its left, so it is the quantile of order 0.025. In
symbols, `Φ⁻¹(p) = -Φ⁻¹(1 - p)`, as Siegrist states.

```scala mdoc:passthrough
lesson.show("quantile(normal(0, 1), 0.025)", "quantile(normal(0, 1), 0.975)")
```

</details>

## Any normal distribution and the standard score

**Read:** Siegrist,
[The Normal Distribution](https://www.randomservices.org/random/special/Normal.html), the part
"The General Normal Distribution": its distribution functions, the mean and variance, and the
results on linear transformations and the standard score. Study them before going on.

**Key idea.**

- A normal variable `X` with mean `μ` and standard deviation `σ` is `X = μ + σZ`. The bell moves
  to `μ` and stretches by the factor `σ`.
- The *standard score* of a value `x` is `z = (x - μ)/σ`. It says how many standard deviations
  `x` lies from the mean.
- **So `P(X ≤ x) = Φ((x - μ)/σ)`: every normal question is a standard normal question about the
  standard score.**
- Quantiles go the other way: the quantile of order `p` is `μ + σ·Φ⁻¹(p)`.
- Leonardo answers directly with `cdf(normal(m, s), x)`, `prob(normal(m, s), a, b)` and
  `quantile(normal(m, s), p)`. The second parameter `s` is the standard deviation.
- The usual trap: many books write `N(μ, σ²)`, with the variance in second place. A normal
  variable with variance 4 is `normal(0, 2)` in Leonardo, not `normal(0, 4)`.

**Worked example.** Lane's 7.5 takes a normal distribution with mean 50 and standard deviation
10, and asks for the share below 26. *Predict* the standard score of 26 first. Then compare the
standard normal at that score with the original distribution at 26:

```scala mdoc:passthrough
lesson.show("(26 - 50)/10", "cdf(normal(0, 1), -12/5)", "cdf(normal(50, 10), 26)")
```

The score is -12/5, that is -2.4, and both lines give 0.0082. That is the 0.82% that Lane finds in
the table. The two rulers of the comic mark the same spot.

Lane's 7.3 takes mean 90 and standard deviation 12. What share lies above 110? And which score
has 75% of the distribution below it? The score 110 lies `20/12 ≈ 1.67` standard deviations above
the mean. *Predict* whether the share above it is more or less than 5%.

```scala mdoc:passthrough
lesson.show("1 - cdf(normal(90, 12), 110)", "quantile(normal(90, 12), 0.75)",
            "90 + 12*quantile(normal(0, 1), 0.75)")
```

The share is 0.04779, just under 5%, and Lane rounds it to 0.0478. The 75th percentile is 98.09.
The last line builds it from the standard quartile, as `μ + σ·Φ⁻¹(p)`, and gets the same value.

**Your turn.**

1. *By hand, then check.* Siegrist's first computational exercise fills beer bottles with a
   normal volume of mean 0.5 L and standard deviation 0.01 L. Estimate the probability that a
   bottle holds at least 0.48 L, using the 68-95-99.7 rule only. Then check it.
2. *With the tool.* For the same bottles, find the volume that 95% of the bottles stay below.
   Check it with `μ + σ·Φ⁻¹(p)`.
3. *Explain why.* Lane's 7.3 says that the middle 95% of a normal distribution with mean 75 and
   standard deviation 10 runs from 55.4 to 94.6. Why is the middle 95% of every normal
   distribution `μ ± 1.96σ`?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The rule gives about 0.975, and the exact probability is 0.97725. The standard score of
0.48 is `(0.48 - 0.5)/0.01 = -2`. About 95% lies within 2 standard deviations, so about 2.5% lies
below -2, and about 97.5% lies above it. The rule rounds 95.45% down to 95%, so the true answer
is a little higher. Siegrist gives 0.9772:

```scala mdoc:passthrough
lesson.show("(0.48 - 0.5)/0.01", "1 - cdf(normal(0.5, 0.01), 0.48)", "1 - cdf(normal(0, 1), -2)")
```

The bottle and the standard score give the same 0.97725.

**2.** The volume is 0.51645 L, as in Siegrist. It is the quantile of order 0.95. The standard
quantile of order 0.95 is 1.64485, and `0.5 + 0.01·1.64485` gives the same volume:

```scala mdoc:passthrough
lesson.show("quantile(normal(0.5, 0.01), 0.95)", "0.5 + 0.01*quantile(normal(0, 1), 0.95)")
```

**3.** The middle 95% leaves 2.5% in each tail. So it runs from the quantile of order 0.025 to the
quantile of order 0.975. Each quantile is `μ + σ·Φ⁻¹(p)`, and the standard quantiles are -1.96 and
1.96, to two decimals. So the ends are `μ - 1.96σ` and `μ + 1.96σ`, for any `μ` and `σ`. With
Lane's numbers they are `75 ± 19.6`:

```scala mdoc:passthrough
lesson.show("quantile(normal(75, 10), 0.025)", "quantile(normal(75, 10), 0.975)")
```

</details>

## Where the habit fails

About 16% of a normal distribution lies more than one standard deviation above the mean. How much
lies more than two above it? Twice the distance, so half the share: many people guess 8%. The
habit is to expect a probability to shrink in proportion, the way a straight line does. *Predict* the
four tails above 1, 2, 3 and 4 standard deviations.

```scala mdoc:passthrough
lesson.show("tabulate(1 - cdf(normal(0, 1), k), k, 1, 4)")
```

The last entry is written in scientific notation: `3.0E-5` means `3.0·10⁻⁵`, or 3 in 100 000.
The tail falls from about 16% to about 2.3%, then to 0.13%, then to 0.003%. Each step of one
standard deviation divides it by a larger factor: about 7, then 17, then more than 40. **The tails
of the normal do not shrink in proportion: they collapse faster and faster.** The reason is the
square in the exponent of `e^(-z²/2)`.

This matters when you meet data. If values four standard deviations from the mean turn up often,
the data are not normal, however bell-shaped their middle looks.

## Recall

Close this page and write down, without looking:

1. what `Φ(z)` is, and how to find the probability between two values from it;
2. the standard score, and how it turns a normal question into a standard normal one;
3. the 68-95-99.7 rule, and what `quantile` answers.

<details markdown="1">
<summary>Compare with</summary>

1. `Φ(z)` is the area under the standard normal bell to the left of `z`, the probability
   `P(Z ≤ z)`. The probability between `a` and `b` is `Φ(b) - Φ(a)`. The area to the right of `z`
   is `1 - Φ(z)`, and `Φ(-z) = 1 - Φ(z)`.
2. The standard score is `z = (x - μ)/σ`, the distance from the mean in standard deviations. Then
   `P(X ≤ x) = Φ(z)`, and a quantile is `μ + σ·Φ⁻¹(p)`.
3. About 68%, 95% and 99.7% of a normal distribution lie within 1, 2 and 3 standard deviations of
   the mean. `quantile(d, p)` answers the value with probability `p` to its left.

</details>

## Mixed practice

1. Intelligence test scores are often scaled to a normal distribution with mean 100 and standard
   deviation 15. What share of people score above 130? Which score do only 1% of people exceed?
2. One student scores 80 on a test with mean 70 and standard deviation 5. Another scores 85 on a
   test with mean 75 and standard deviation 10. Both tests are normal. Who did better compared
   with their own class?
3. In Lane's 7.3, with mean 90 and standard deviation 12, find the share between 115 and 120.
4. From [FP 03](../03/): a random variable takes the values 1, 2 and 3 with probabilities 1/6,
   1/3 and 1/2. Find its mean and its variance.
5. From [CA 04A](../../ca/04a/): measure the area under the standard normal density between -2
   and 2 with `integral`, and compare it with the 68-95-99.7 rule.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Exercise 4 opens
with the values in a row `V` and the probabilities in a row `P`:

```scala mdoc:passthrough
lesson.prepare("V := [[1, 2, 3]]", "P := [[1/6, 1/3, 1/2]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** About 2.3% score above 130, and only 1% exceed about 135. The score 130 is two standard
deviations above the mean, so its tail is the 0.02275 of "Where the habit fails". The score that
1% exceed is the quantile of order 0.99:

```scala mdoc:passthrough
lesson.show("1 - cdf(normal(100, 15), 130)", "quantile(normal(100, 15), 0.99)")
```

**2.** The first student did better. The standard scores are `(80 - 70)/5 = 2` and
`(85 - 75)/10 = 1`. The first student is two standard deviations above the class mean, and the
second only one. In shares, about 97.7% of the first class scored lower, against about 84.1% of
the second:

```scala mdoc:passthrough
lesson.show("(80 - 70)/5", "(85 - 75)/10", "cdf(normal(70, 5), 80)", "cdf(normal(75, 10), 85)")
```

The higher raw score is not the better result. The standard score puts both on the same ruler.

**3.** The share is 0.0124, as Lane says. It is the area between the two scores:

```scala mdoc:passthrough
lesson.show("prob(normal(90, 12), 115, 120)")
```

**4.** The mean is 7/3 and the variance is 5/9. The mean is the row of values times the column of
probabilities. The mean of the squares comes the same way from the row of squares, `[[1, 4, 9]]`.
The variance is the mean of the squares minus the square of the mean:

```scala mdoc:passthrough
lesson.show("V * transpose(P)", "[[1, 4, 9]] * transpose(P)", "6 - (7/3)^2", "unset V", "unset P")
```

**5.** The area is 0.9545, the "95" of the rule with more digits. The integral and `prob` agree:

```scala mdoc:passthrough
lesson.show("integral(exp(-x^2/2)/√(2*pi), x, -2, 2)", "prob(normal(0, 1), -2, 2)")
```

</details>

## More practice

Siegrist's [The Normal Distribution](https://www.randomservices.org/random/special/Normal.html):
the exercises on quantiles, and the exercises with the quantile app and the special distribution
simulator, in both parts. Its other computational exercises add normal variables together: keep
them for FP 08. Lane's [7.3](https://onlinestatbook.com/2/normal_distribution/areas_normal.html)
and [7.5](https://onlinestatbook.com/2/normal_distribution/standard_normal.html) each end with a
link to their questions.

## Next

The standard score rests on one fact: `μ + σZ` has mean `μ` and standard deviation `σ`. FP 08
proves facts of this kind for every random variable, with the expectation and the variance of
`aX + b` and of a sum. Those rules solve Siegrist's exercises that add normal variables, such as
the total weight of five peaches.

## Sources and licence

This lesson adapts Kyle Siegrist, *Probability, Mathematical Statistics, and Stochastic
Processes* (University of Alabama in Huntsville,
[randomservices.org/random](https://www.randomservices.org/random/),
[CC BY 2.0](https://creativecommons.org/licenses/by/2.0/)), the section "The Normal
Distribution". Its first computational exercise, on beer bottles, gives the numbers of the second
cycle's exercises 1 and 2, and its exercises on quantiles give exercise 2 of the first cycle. The worked examples, the second cycle's exercise 3 and mixed practice 3 take their
numbers from Online Statistics Education: A Multimedia Course of Study
(http://onlinestatbook.com/), Lane, sections 7.3 and 7.5, which is in the public domain.
**Changes:** the table lookups and the calculator are replaced by computations with Leonardo,
the standard score is checked against the direct answer, and the prose is this course's own; no
passage of either source is reproduced. The warm-up, the remaining exercises and all the
solutions are the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font
License 1.1).

*Checked against Leonardo 3.9.0.*
