---
title: "FP 09 - The central limit theorem"
permalink: /fp/09/
nav_order: 10
parent: "FP - Frequentist Probability"
grand_parent: "Uncertainty"
---

# FP 09 - The central limit theorem

**Goal:** after this lesson you can find the mean and the standard error of a sample mean,
approximate a probability about a mean or a sum with the normal distribution, and check the
approximation against seeded draws.

**Before you start**

- **Prerequisites:** [FP 07](../07/) for normal probabilities with `cdf`, `prob` and `quantile`,
  and for standardising a value. FP 08 for the mean and the variance of a sum of independent
  variables. [FP 03](../03/) for the expectation and the variance of a discrete variable, such as
  the score of a die.
- **Study first:** Kyle Siegrist, *Probability, Mathematical Statistics, and Stochastic
  Processes*, chapter 5, Random Samples.
  - [5.2 The Sample Mean](https://www.randomservices.org/random/sample/Mean.html): read
    "Definition and Basic Properties" and "Histograms". This section describes a sample of data.
    You may skip the empirical density functions.
  - [5.3 The Law of Large Numbers](https://www.randomservices.org/random/sample/LLN.html): read
    "Moments" and the statement of the weak law. Skip the proofs, the strong law and the kinds of
    convergence.
  - [5.4 The Central Limit Theorem](https://www.randomservices.org/random/sample/CLT.html): read
    "Definitions" and "Moments" under "Partial Sum Processes", the statement of the theorem, the
    introduction to "Normal Approximations" and "The Continuity Correction". Skip the proof, which
    needs characteristic functions, and the section on a random number of terms.
- **Alternatives:** Lane, *Online Statistics Education*,
  [9.5 Sampling Distribution of the Mean](https://onlinestatbook.com/2/sampling_distributions/samp_dist_mean.html).
  It states the same results at the level of algebra, with simulations.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`draw`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#seeded-sampling-and-prbs) for
seeded samples;
[`mean`, `stddev`, `quantile` and `bincounts`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#descriptive-statistics-and-inference)
on a sample;
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms) to
collect many sample means in a row; and
[`hist`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands), which draws
a histogram in the browser.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson("fp/09")
```

## Warm-up

Answer on paper before you open the answers.

1. IQ scores follow `normal(100, 15)`. What share of people score above 130? ([FP 07](../07/))
2. Which score marks the top 2.5%? How many standard deviations above the mean is it?
   ([FP 07](../07/))
3. A fair die shows 1 to 6. Find the expectation and the variance of one throw.
   ([FP 03](../03/))

<details markdown="1">
<summary>Answers</summary>

1. About 2.3%. The score 130 is two standard deviations above the mean, since
   `(130 - 100)/15 = 2`. Then `1 - cdf(normal(100, 15), 130)` gives `0.02275`.
2. About 129.4. `quantile(normal(100, 15), 0.975)` gives `129.39946`. That is `1.96` standard
   deviations above 100, the same `1.96` that `quantile(normal(0, 1), 0.975)` gives.
3. The expectation is `7/2` and the variance is `35/12`. The expectation is
   `sum(k/6, k, 1, 6)`, and the variance is `sum(k^2/6, k, 1, 6) - (7/2)^2`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Why does the bell curve turn up in so many places: heights, measurement errors, the result of a
poll? Let's start from a case with no bell in sight. Pick a number at random between 0 and 12,
every value equally likely. A histogram of many such numbers is flat. Now pick thirty numbers and
take their average. Repeat that a thousand times. The thousand averages pile up around 6, and
their histogram is a bell.

This is the *central limit theorem*. The mean of many independent draws is close to normal,
whatever the shape of the distribution the draws come from. You need only two numbers from that
distribution: its mean and its standard deviation. So the normal distribution of
[FP 07](../07/) answers questions about averages and totals in every field. Polls, quality control
and the confidence intervals of statistics all rest on it.

Think of a greengrocer who weighs potatoes. One potato can be tiny or huge, so each single
weighing is a surprise. A bag of thirty potatoes is different. Its big potatoes balance its small
ones, so every bag's average potato weight comes out close to the same value. If the grocer writes
down the averages of many bags, they pile up in a bell. One potato is one draw. A bag is a sample,
and its average weight is the sample mean. The narrow pile of bag averages is the bell of the
theorem, and it appears even though single potatoes are lopsided.

![Two panels. Left: a stick figure puts a big potato on a kitchen scale that reads 410 g, beside a pile of potatoes of very different sizes, and says: this one weighs 90 g, the next one 410 g! Right: the figure stands by three bags marked 30 and points at a board titled bag averages, where the bars of a histogram rise and fall in a bell; the figure says: bags of 30 all average close to 200 g! The caption says that one potato can weigh anything, but a bag of 30 balances its big ones against its small ones; each bag's average weight lands near the mean, with a spread divided by the square root of 30; weigh many bags and the averages pile up in a bell, whatever the shape of one potato's weight.](FP%20-%2009%20-%20Comic.svg)

The lesson has two cycles. The first finds where the sample mean sits and how much it spreads.
The second finds its shape, the normal curve, and computes probabilities with it. Then "Where the
habit fails" separates two numbers that are easy to confuse: the size of each sample and the
number of samples.

## The sample mean and its spread

**Read:** Siegrist,
[section 5.2](https://www.randomservices.org/random/sample/Mean.html), "Definition and Basic
Properties", and [section 5.3](https://www.randomservices.org/random/sample/LLN.html), "Moments"
and the weak law of large numbers. Study them before going on.

**Key idea.**

- Take `n` independent draws from a distribution with mean `μ` and standard deviation `σ`. Their
  average, the *sample mean* `M`, is itself random: another sample gives another `M`.
- `M` has mean `μ` and variance `σ²/n` (Siegrist 5.3, "Moments"). So its standard deviation is
  `σ/√n`. This is the *standard error* of the mean.
- The *law of large numbers*: as `n` grows, `M` comes as close to `μ` as you like.
- `μ` and `σ` come from the distribution's parameters. The uniform distribution on `[a, b]` has
  `μ = (a + b)/2` and `σ = (b - a)/√12`. The exponential distribution with rate `r` has
  `μ = σ = 1/r`.
- The usual trap: the spread falls like `1/√n`, not like `1/n`. Four times the data only halves
  the standard error.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps fractions and square roots exact
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes
answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Our population is `uniform(0, 12)`: every number between 0 and 12 is equally likely. Its mean
and its standard deviation come from the formulas, `μ = (0 + 12)/2` and `σ = 12/√12`. What is the
standard error for a sample of 30? It is `σ/√30`, and since `σ² = 12`, that is `√(12/30)`.

```scala mdoc:passthrough
lesson.show("(0 + 12)/2", "12/√12", "√(12/30)")
```

So `μ = 6` and `σ = 2√3 ≈ 3.46`. The standard error of a mean of 30 draws is `√10/5 ≈ 0.632`.

Let's watch the law of large numbers first. `draw(uniform(0, 12), n, 42)` gives `n` draws as a
column. The seed, 42, makes them the same draws on every run. *Predict* how the mean of 10, 100,
1000, 10 000 and 100 000 draws behaves.

```scala mdoc:passthrough
lesson.show("tabulate(mean(draw(uniform(0, 12), 10^j, 42)), j, 1, 5)")
```

A sample is made of decimals, so Leonardo adds a note: no exact method answers this. Every answer
computed from draws carries that note. The mean of ten draws is far off, at 4.35. From a thousand
draws on, it stays within 0.06 of 6.

How much does the mean of 30 draws change from one sample to the next? One sample cannot tell us,
so let's take a thousand samples. `M(n, m)` is a row of `m` sample means, each of `n` draws.
Sample number `k` uses the seed `k`. `:=` with parameters defines `M` once for every `n` and `m`
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). `tabulate` makes at most 1000
terms, so `m` is at most 1000. *Predict* the mean and the standard deviation of the thousand
means.

```scala mdoc:passthrough
lesson.show("M(n, m) := tabulate(mean(draw(uniform(0, 12), n, k)), k, 1, m)", "mean(M(30, 1000))",
            "stddev(M(30, 1000))")
```

The thousand means average 6.02, close to `μ = 6`. Their standard deviation is 0.647, close to
the standard error 0.632. Notice that the prediction used only the two parameters of the
distribution.

Now let the sample size grow by fours: `n` is 1, 4, 16 and 64. *Predict* the four standard
deviations. The second line gives the theory, `σ/√n`.

```scala mdoc:passthrough
lesson.show("tabulate(stddev(M(4^j, 1000)), j, 0, 3)", "tabulate(12/√12/√(4^j), j, 0, 3)")
```

The simulated spreads are 3.52, 1.80, 0.89 and 0.42. The theory gives 3.46, 1.73, 0.87 and 0.43.
**Each time the sample grows four times, the standard error halves: that is the `√n` in
`σ/√n`.**

**Your turn.** The exercise's session has `M`. It also has `W(n, m)`, the same row of means for
draws of `exponential(1/2)`. The exponential distribution models waiting times, hence the `W`.

```scala mdoc:passthrough
lesson.prepare("W(n, m) := tabulate(mean(draw(exponential(1/2), n, k)), k, 1, m)")
```

1. *By hand, then check.* The exponential distribution with rate `1/2` has `μ = σ = 2`. Find the
   standard error of the mean of 40 draws. Then compare it with `stddev(W(40, 1000))`.
2. *With the tool.* How large must each sample of `uniform(0, 12)` be for the standard error to
   be `1/2`? Find `n` by hand from `σ/√n = 1/2`, then check it with `M`.
3. *Explain why.* The standard error divides `σ` by `√n`, not by `n`. Use the variance of a sum
   (FP 08) to explain why.

<details markdown="1">
<summary>Solutions</summary>

**1.** The standard error is `2/√40 = √10/10 ≈ 0.316`. The thousand means of 40 draws average
2.01, close to `μ = 2`. Their standard deviation is 0.318:

```scala mdoc:passthrough
lesson.show("2/√40", "mean(W(40, 1000))", "stddev(W(40, 1000))")
```

**2.** Each sample needs 48 draws. From `σ/√n = 1/2` we get `√n = 2σ = 4√3`, so `n = 48`. The
thousand means of 48 draws spread by 0.493, close to `1/2`:

```scala mdoc:passthrough
lesson.show("√(12/48)", "stddev(M(48, 1000))")
```

**3.** The sum grows like `√n`, and dividing it by `n` leaves `1/√n`. The draws are independent,
so the variance of their sum is the sum of their variances, `nσ²` (FP 08). The standard deviation
of the sum is therefore `√n·σ`, not `nσ`. The mean is the sum divided by `n`, and so is its
standard deviation: `√n·σ/n = σ/√n`. In words, the errors of the draws partly cancel, so the sum
spreads less than `n` times one draw.

</details>

## The shape: the central limit theorem

**Read:** Siegrist,
[section 5.4](https://www.randomservices.org/random/sample/CLT.html): under "Partial Sum
Processes", "Definitions" and "Moments"; the statement in "The Central Limit Theorem"; the
introduction to "Normal Approximations"; and "The Continuity Correction". Study them before going
on.

**Key idea.**

- A sum `Y = X₁ + ... + Xₙ` of independent draws has mean `nμ` and standard deviation `√n·σ`. The
  mean `M = Y/n` has mean `μ` and standard deviation `σ/√n`.
- The *standard score* is the same for both: `Z = (M - μ)/(σ/√n) = (Y - nμ)/(√n·σ)`.
- The *central limit theorem*: as `n` grows, the distribution of `Z` approaches the standard
  normal. This holds whatever the distribution of the draws, as long as its variance is finite.
- So, for large `n`, `M` is about `normal(μ, σ/√n)` and `Y` is about `normal(nμ, √n·σ)`.
  Siegrist's rule of thumb is that `n ≥ 30` usually suffices when the distribution is not too
  odd.
- A sum of whole numbers, such as a sum of dice, needs the *continuity correction*.
  `P(j ≤ Y ≤ k)` is about the normal probability between `j - 1/2` and `k + 1/2`.
- The usual trap: the theorem is about the mean and the sum, never about one draw. A single draw
  keeps the shape of its own distribution.

**Worked example.** What do a thousand single draws look like, next to a thousand means of 30?
`M(1, 1000)` holds a thousand single draws, since the mean of one draw is the draw itself. `hist`
draws a histogram of a sample, and the number after the sample is the number of bins. In the
browser, the line `hist M(1, 1000) 12` draws it
([R7](https://lycogrypho.github.io/Leonardo/lessons/r7.html) shows the drawing words). The same
lines draw the two histograms here. *Predict* both shapes before you look.

```scala mdoc:passthrough
lesson.figure("FP - 09 - Single draws.svg", "hist M(1, 1000) 12")
```

```scala mdoc:passthrough
lesson.figure("FP - 09 - Means of 30.svg", "hist M(30, 1000) 20")
```

The single draws are spread evenly from 0 to 12: the histogram is roughly flat. The means of 30
pile up in a bell around 6. They all lie between 4.04 and 8.12, a much narrower range.

Now a probability. How likely is the mean of 30 draws to be above 7? The theorem says that `M` is
about `normal(6, √10/5)`. The first line standardises 7. The second gives the normal probability
above it. The third counts the thousand simulated means above 7: `bincounts(x, lo, hi, 1)` counts
the values of `x` between `lo` and `hi`, and no mean is above 12. *Predict* the probability.

```scala mdoc:passthrough
lesson.show("(7 - 6)/(√10/5)", "1 - cdf(normal(6, √10/5), 7)", "bincounts(M(30, 1000), 7, 12, 1)")
```

The value 7 is `√10/2 ≈ 1.58` standard errors above the mean. The normal curve gives `0.0569`, a
decimal because the normal integral has no exact form ([FP 07](../07/)). The simulation finds 60
means above 7 out of a thousand, a share of `0.060`. The count prints as a decimal, `60.0`, but it
is the whole number 60. Theory and simulation agree to within one mean in a thousand.

**Your turn.** Work these from the run link above, where `M` and `W` are already defined.

1. *By hand, then check.* Siegrist, section 5.4, "The Continuity Correction": `Y` is the sum of
   20 throws of a fair die. Approximate `P(60 ≤ Y ≤ 75)`. Take the die's mean and variance from the
   warm-up, and check your result with `prob`.
2. *With the tool.* Siegrist, section 5.4, the first exercise of "Normal Approximations": `Y` is
   the sum of 30 draws of `uniform(0, 1)`. Approximate `P(13 < Y < 18)` and the 90th percentile
   of `Y`. Then compare them with a thousand simulated sums,
   `tabulate(30*mean(draw(uniform(0, 1), 30, k)), k, 1, 1000)`. `quantile(x, p)` of a sample is
   its sample quantile.
3. *Explain why.* Take the means of 10 draws of `exponential(1/2)`. By the theorem they are about
   `normal(2, 2/√10)`, so the normal curve puts the same small share above 3.5 and below 0.5.
   Count both tails in `W(10, 1000)`. Why do the two counts differ so much? Look at
   `hist W(1, 1000) 20` for a hint.

<details markdown="1">
<summary>Solutions</summary>

**1.** The probability is about `0.680`. One throw has mean `7/2` and variance `35/12`. So `Y`
has mean `20·7/2 = 70` and variance `20·35/12 = 175/3`. The sum takes whole values, so the range
60 to 75 becomes 59.5 to 75.5. The standard scores of the two ends are about -1.37 and 0.72:

```scala mdoc:passthrough
lesson.show("20*35/12", "(59.5 - 70)/√(175/3)", "(75.5 - 70)/√(175/3)",
            "prob(normal(70, √(175/3)), 59.5, 75.5)")
```

**2.** The probability is about `0.868`, and the 90th percentile is about `17.03`. One draw of
`uniform(0, 1)` has mean `1/2` and variance `1/12`. So `Y` has mean `30·1/2 = 15` and variance
`30/12 = 5/2`. The thousand simulated sums agree: 868 of them lie between 13 and 18, and their
90th percentile is `17.19`:

```scala mdoc:passthrough
lesson.show("30/12", "prob(normal(15, √(5/2)), 13, 18)", "quantile(normal(15, √(5/2)), 0.9)",
            "bincounts(tabulate(30*mean(draw(uniform(0, 1), 30, k)), k, 1, 1000), 13, 18, 1)",
            "quantile(tabulate(30*mean(draw(uniform(0, 1), 30, k)), k, 1, 1000), 0.9)")
```

**3.** The exponential distribution is lopsided, and ten draws do not hide it. The normal curve
predicts about 9 means in each tail, out of a thousand. The simulation finds 14 above 3.5 and none
below 0.5:

```scala mdoc:passthrough
lesson.show("2/√10", "1 - cdf(normal(2, √10/5), 3.5)", "cdf(normal(2, √10/5), 0.5)",
            "bincounts(W(10, 1000), 3.5, 20, 1)", "bincounts(W(10, 1000), 0, 0.5, 1)")
```

The histogram of single draws shows why. Most waiting times are short, and a few are very long:

```scala mdoc:passthrough
lesson.figure("FP - 09 - Exponential draws.svg", "hist W(1, 1000) 20")
```

A mean of ten draws cannot fall far below 2, because no draw is below 0. One long wait, though,
can pull it far above 2. So the means keep some of that lopsidedness, and their right tail is
heavier than the normal curve's. The histogram of the means of ten draws is already a bell, but a
lopsided one: its longer tail is on the right. As `n` grows, the bell straightens, and the tails
are the last part to fit:

```scala mdoc:passthrough
lesson.figure("FP - 09 - Exponential means.svg", "hist W(10, 1000) 20")
```

</details>

## Where the habit fails

The law of large numbers teaches a habit: more data, less spread. Suppose you want a narrower
bell of means. Should you take more samples, or bigger ones? *Predict* the spread of 100 means of
30 draws, of 1000 means of 30 draws, and of 1000 means of 120 draws.

```scala mdoc:passthrough
lesson.show("stddev(M(30, 100))", "stddev(M(30, 1000))", "stddev(M(120, 1000))", "√(12/120)")
```

Ten times as many means leave the spread where it was: 0.638 and 0.647, both near the standard
error 0.632. Four times as many draws in each sample halve it: 0.323, against
`√10/10 ≈ 0.316`. **The spread of the sample mean depends on the size of each sample, `n`, not on
how many samples you take.** More samples only draw the same bell more clearly. In practice you
usually have one sample, and its size decides how far its mean may stray from `μ`. The thousand
samples of this lesson are only a way to see the bell.

## Recall

Close this page and write down, without looking:

1. the mean and the standard error of the mean of `n` draws, and the mean and the standard
   deviation of their sum;
2. what the central limit theorem says, and when you can trust it;
3. what the continuity correction is for, and which number controls the spread of the mean.

<details markdown="1">
<summary>Compare with</summary>

1. The mean `M` of `n` draws has mean `μ` and standard error `σ/√n`. Their sum has mean `nμ` and
   standard deviation `√n·σ`. Four times the data halves the standard error.
2. For large `n`, the standard score `(M - μ)/(σ/√n)` is about standard normal, whatever the
   distribution of the draws, as long as its variance is finite. About 30 draws usually suffice.
   A lopsided distribution needs more, and the tails are the last part to fit.
3. The continuity correction widens the range of a sum of whole numbers by `1/2` at each end. The
   spread of the mean depends on the size of each sample, not on the number of samples.

</details>

## Mixed practice

The exercise's session has `M` and `W`:

```scala mdoc:passthrough
lesson.prepare("M(n, m) := tabulate(mean(draw(uniform(0, 12), n, k)), k, 1, m)",
               "W(n, m) := tabulate(mean(draw(exponential(1/2), n, k)), k, 1, m)")
```

1. A machine fills bags of flour. Each bag weighs 500 g on average, with a standard deviation of
   12 g, and nobody knows the shape of the distribution. A shop receives 36 bags. How likely is
   their mean weight to be below 497 g?
2. From [FP 07](../07/): find the interval, centred on 6, that holds the mean of 30 draws of
   `uniform(0, 12)` with probability 0.95. How many of the thousand means in `M(30, 1000)` fall
   inside it?
3. From [FP 03](../03/): you throw a fair die 20 times. What is the standard error of the average
   score? How likely is the average to be at least 4?
4. Siegrist, section 5.4, "Normal Approximation to the Gamma Distribution": `Y` is the sum of 10
   draws of `exponential(1/2)`. Approximate `P(18 ≤ Y ≤ 23)`. Then count the sums in that range
   among a thousand simulated ones. Hint: `Y` is between 18 and 23 exactly when the mean of the
   ten draws is between 1.8 and 2.3.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), from the exercise
link above. Where the numbers are small, work them on paper first.

<details markdown="1">
<summary>Solutions</summary>

**1.** The probability is about `0.067`. The standard error is `12/√36 = 2`, so 497 g is 1.5
standard errors below the mean. The shape of a single bag's weight does not matter, because the
theorem makes the mean of 36 bags about normal:

```scala mdoc:passthrough
lesson.show("12/√36", "(497 - 500)/2", "cdf(normal(500, 2), 497)")
```

**2.** The interval runs from about 4.76 to 7.24, and 950 of the thousand means fall inside it.
The mean is about `normal(6, √10/5)`, so the ends are its 0.025 and 0.975 quantiles. Each lies
1.96 standard errors from 6, as in [FP 07](../07/):

```scala mdoc:passthrough
lesson.show("quantile(normal(6, √10/5), 0.025)", "quantile(normal(6, √10/5), 0.975)",
            "bincounts(M(30, 1000), 4.76041, 7.23959, 1)")
```

**3.** The standard error is `√21/12 ≈ 0.38`, and the probability is about `0.107`. One throw has
variance `35/12`, so the average of 20 has variance `35/12/20`. An average of at least 4 means a
sum of at least 80. The sum has mean 70 and variance `175/3`, as in the first exercise of the
second cycle. With the continuity correction, the sum must reach 79.5:

```scala mdoc:passthrough
lesson.show("√(35/12/20)", "1 - cdf(normal(70, √(175/3)), 79.5)")
```

**4.** The probability is about `0.306`, and the simulation finds 292 sums in the range out of a
thousand. One draw has mean and standard deviation 2. So `Y` has mean `10·2 = 20` and standard
deviation `√10·2 = 2√10`:

```scala mdoc:passthrough
lesson.show("√10*2", "prob(normal(20, 2√10), 18, 23)", "bincounts(W(10, 1000), 1.8, 2.3, 1)")
```

Ten lopsided draws were too few for the tails in the second cycle. Here they are enough, because
this range lies in the middle of the distribution, where the normal curve fits first.

</details>

## More practice

Try Siegrist's exercises in
[section 5.3](https://www.randomservices.org/random/sample/LLN.html), "Probability Exercises":
the mean and the variance of a sample mean, for the density `12x²(1 - x)`, a Pareto distribution
and an ace-six flat die. Then try the computational exercises of
[section 5.4](https://www.randomservices.org/random/sample/CLT.html), "Normal Approximations": the
mean of 50 Pareto draws, and the chi-square and negative binomial approximations. Siegrist gives
the answer under each exercise. Compute each one with `cdf`, `prob` and `quantile` of `normal`.

## Next

This lesson closes the course. [SI - Statistical Inference](../../si/) builds on it. A confidence
interval and a test both start from the standard error and the normal shape of the mean. The
interval of the second mixed exercise is a first step towards a confidence interval.

## Sources and licence

This lesson adapts Kyle Siegrist, *Probability, Mathematical Statistics, and Stochastic
Processes* (University of Alabama in Huntsville,
[randomservices.org/random](https://www.randomservices.org/random/)), licensed
[CC BY 2.0](https://creativecommons.org/licenses/by/2.0/). The exercises on the sum of 20 dice,
the sum of 30 uniform draws and the sum of 10 exponential draws follow the computational exercises
of its section 5.4. **Changes:** the computations are done with Leonardo, seeded draws replace
Siegrist's simulation apps, and the prose is this course's own; no passage of the book is
reproduced. The alternative reading is Online Statistics Education: A Multimedia Course of Study
(http://onlinestatbook.com/), public domain. The warm-up, the worked examples, the other exercises
and all the solutions are the course's own. The comic is the course's own, set in Comic Neue (SIL
Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
