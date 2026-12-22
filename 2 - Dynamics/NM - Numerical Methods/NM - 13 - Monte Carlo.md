---
title: "NM 13 - Monte Carlo"
permalink: /nm/13/
nav_order: 13
parent: "NM - Numerical Methods"
grand_parent: "Dynamics"
---

# NM 13 - Monte Carlo

**Goal:** after this lesson you can estimate an integral or an area from seeded random samples,
attach a standard error to the estimate, and measure its real error against the exact `integral`.

**Before you start**

- **Prerequisites:** [CA 05B](../../ca/05b/) (the average of a function) and
  [CA 10A](../../ca/10a/) (double integrals). NM 03 (the variance) helps. This lesson is optional,
  because no other lesson builds on it.
- **Study first:** Yano, Penn, Konidaris and Patera, *Math, Numerics, and Programming (for
  Mechanical Engineers)* (MNP), Unit II:
  [section 10.2, The Sample Mean](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29/02%3A_Unit_II_-_Monte_Carlo_Methods/10%3A_Statistical_Estimation-_the_Normal_Density/10.02%3A_The_Sample_Mean_-_An_Estimator___Estimate),
  [section 10.3, Confidence Intervals](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29/02%3A_Unit_II_-_Monte_Carlo_Methods/10%3A_Statistical_Estimation-_the_Normal_Density/10.03%3A_Confidence_Intervals),
  [section 12.1, Calculating an Area](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29/02%3A_Unit_II_-_Monte_Carlo_Methods/12%3A_Monte_Carlo-_General_Integration_Procedures/12.01%3A_Calculating_an_Area),
  and
  [section 12.2, Calculation of Volumes in Higher Dimensions](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29/02%3A_Unit_II_-_Monte_Carlo_Methods/12%3A_Monte_Carlo-_General_Integration_Procedures/12.02%3A_Calculation_of_Volumes_in_Higher_Dimensions),
  subsection *General d-Dimensions*.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`draw`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#seeded-sampling-and-prbs) with a
seed, on
[`uniform`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#distributions--first-class-values).
[`mean` and `stddev`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#descriptive-statistics-and-inference)
give the estimate and its error bar.
[`step`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#mathematical-functions) tests a
point, and [`at`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indexing-decomposition-results)
takes a number out of a draw.
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded) and
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms)
count and sweep. You also write definitions with a
[parameter](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment), `mc(n) := ...`,
and use the definite
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration) for the
exact answer.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. What is the average value of `eˣ` on `[0, 1]`? ([CA 05B](../../ca/05b/))
2. Write the area of the quarter of the unit disc in the first quadrant as a double integral, and
   give its value. ([CA 10A](../../ca/10a/))
3. NM 03 computes a sample's variance in two passes. What can the one-pass formula
   `E[X²] - E[X]²` do on a sample whose mean is large compared with its spread? (NM 03)

<details markdown="1">
<summary>Answers</summary>

1. `e - 1 ≈ 1.71828`. The average is `∫₀¹ eˣ dx = e - 1` divided by the length of the interval,
   which is `1`.
2. `π/4`. As an iterated integral, the area is `∫₀¹ ∫₀^√(1 - x²) 1 dy dx`. In polar coordinates it
   is `∫₀^(π/2) ∫₀¹ r dr dθ = π/4`.
3. It can lose every digit. The formula subtracts two large, nearly equal numbers, and what is left
   is rounding error. That error can even make the variance negative.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What if a computation gave a slightly different answer each time you ran it? Every method in
this course so far was deterministic. Run it twice and you get the same answer, wrong in the same
way. Monte Carlo methods compute with random samples, so the answer itself is a random variable.

In exchange, they ask almost nothing of the problem. An integral over a strange region, or in ten
dimensions, is as easy to sample as one on `[0, 1]`. The error also shrinks at the same rate in
every dimension. The price is that an estimate is only half an answer. The other half is its error
bar, and the error bar is only honest if the samples are honest too.

Think of rain falling on a square yard with a pond in one corner, shaped like a quarter of a disc.
Count the drops. The share that fell in the pond estimates the pond's share of the yard, which is
`π/4`, so four times that share estimates `π`. More drops give a better count, but slowly: you need
a hundred times the drops for one more correct digit. The drops must also fall independently. If
the east coordinate of every drop equals its north coordinate, every drop lands on the diagonal.
Then the count is wrong, and it looks as trustworthy as ever. The drops are the random samples,
and the pond's share of them is the estimate.

![A walled courtyard in the rain, with a pond shaped like a quarter of a disc fitted into one corner. Raindrops have spotted the whole yard and rippled the pond. A smiling groundskeeper in a raincoat, clipboard in hand, points at the pond and talks to a group of smiling onlookers under umbrellas. The caption reads: Count the drops that land in the pond: its share of the drops is its share of the yard.](NM%20-%2013_2%20-%20Comic.png)

<!-- Alternative pictures: NM - 13_1 - Comic.png (the pond is round and in the middle); NM - 13 - Comic.svg, the stick-figure version, with the second panel where every drop falls on the diagonal. -->

The lesson has two cycles. The first computes an integral as an average, with the standard error
that goes with it. The second finds areas by hit or miss, where `π` comes out of a count. Then
"Where the habit fails" reuses a seed.

## An integral as an average

**Read:** MNP,
[section 10.2](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29/02%3A_Unit_II_-_Monte_Carlo_Methods/10%3A_Statistical_Estimation-_the_Normal_Density/10.02%3A_The_Sample_Mean_-_An_Estimator___Estimate)
and
[section 10.3](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29/02%3A_Unit_II_-_Monte_Carlo_Methods/10%3A_Statistical_Estimation-_the_Normal_Density/10.03%3A_Confidence_Intervals).
They build the sample mean of a coin flip and its confidence interval. The same reasoning holds
for the mean of any `f(U)`. Study them before going on.

**Key idea.**

- If `U` is uniform on `[a, b]`, the mean of `f(U)` is the average value of `f`,
  `(1/(b - a))·∫ₐᵇ f dx` ([CA 05B](../../ca/05b/)). So `(b - a)` times the mean of `f` at `n`
  random points estimates the integral.
- The estimate is random. Its standard deviation is `σ/√n`, where `σ²` is the variance of
  `f(U)`. The sample's own `stddev`, `s`, estimates `σ`. That gives the *standard error*
  `(b - a)·s/√n`. About 95% of runs land within `1.96` standard errors of the truth (MNP §10.3).
- `1/√n` is slow. Each extra correct digit costs a hundred times the samples.
- `draw(d, n, seed)` returns `n` draws from the distribution `d` as a column. The same seed always
  returns the same numbers, so you can reproduce and check a Monte Carlo result.
- The usual trap is to trust every printed digit. An estimate printed with five decimals and a
  standard error of `0.016` has only one decimal you can trust.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

How close do a thousand random points come to `∫₀¹ eˣ dx = e - 1`? This integral is our
reference. `integral` finds it by the antiderivative, and exact mode keeps it to thirty digits.
The draws are `Double`s in either mode. In exact mode, each estimate would also come with a note
that no exact method answers it. So the rest of the page computes outside exact mode, against the
exact `I`. `mc(n)` is the estimate from the first `n` draws of seed 42, and `se(n)` is its
standard error. `:=` with a parameter defines them once for every `n`
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). *Predict* how many
decimals of `mc(1000)` are right.

```scala mdoc:passthrough
lesson.show("I := integral(exp(x), x, 0, 1)", "exact off",
            "mc(n) := mean(exp(draw(uniform(0, 1), n, 42)))",
            "se(n) := stddev(exp(draw(uniform(0, 1), n, 42)))/n^(1/2)",
            "mc(1000)", "se(1000)", "mc(1000) - I")
```

The estimate `1.73078` misses by `0.0125`, which is inside its standard error of `0.016`. So the
first decimal is right. Notice that the standard error said so before we knew the exact value.
Now let's sweep `n` over powers of ten. *Predict* how the error shrinks from one column to the
next.

```scala mdoc:passthrough
lesson.show("tabulate(mc(10^k) - I, k, 1, 5)", "tabulate(se(10^k), k, 1, 5)")
```

The standard error falls by about `√10 ≈ 3.16` at each step, from `0.168` at ten draws to
`0.00155` at a hundred thousand. Does the error fall the same way? Only on average. At `10⁵` it is
`0.00257`, hardly smaller than the `0.00263` at `10⁴`. A single run is one draw from a spread of
possible errors, and the standard error is the width of that spread.

**Your turn.**

1. *By hand, then check.* The variance of `e^U`, with `U` uniform on `[0, 1]`, is
   `σ² = ∫₀¹ e²ˣ dx - (∫₀¹ eˣ dx)²`. Compute it, and predict the standard error of `mc(10000)`.
2. *With the tool.* Estimate `∫₀^π sin x dx` from 1000 draws of `uniform(0, pi)` with seed 5.
   Give its error and its standard error. How many draws bring the standard error near `0.003`?
3. *Explain why.* In the sweep, `10⁵` draws miss by `0.00257`, hardly closer than `10⁴`. Does that
   contradict the `1/√n` law? Look at seeds 1 to 4 at `10⁵` draws.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Start from the run link
under the sweep, where `I`, `mc` and `se` are already defined.

<details markdown="1">
<summary>Solutions</summary>

**1.** `σ² ≈ 0.24204`, so the standard error of `mc(10000)` is about `0.00492`. The integral of
`e²ˣ` is `(e² - 1)/2`, so `σ² = (e² - 1)/2 - (e - 1)²`. The prediction is `√(σ²/10000)`.
`se(10000)` knows only the sample, and it agrees:

```scala mdoc:passthrough
lesson.show("integral(exp(2*x), x, 0, 1) - I^2", "((integral(exp(2*x), x, 0, 1) - I^2)/10000)^(1/2)",
            "se(10000)")
```

**2.** The estimate is `1.99139`, which is `0.00861` below the exact `2`. Its standard error is
`0.03049`. About a hundred times the draws, `10⁵`, bring it to `0.003`. The interval has length
`π`, so `π` multiplies both the mean and the standard error:

```scala mdoc:passthrough
lesson.show("pi*mean(sin(draw(uniform(0, pi), 1000, 5)))", "pi*mean(sin(draw(uniform(0, pi), 1000, 5))) - 2",
            "pi*stddev(sin(draw(uniform(0, pi), 1000, 5)))/1000^(1/2)",
            "pi*stddev(sin(draw(uniform(0, pi), 100000, 5)))/100000^(1/2)",
            "pi*mean(sin(draw(uniform(0, pi), 100000, 5))) - 2")
```

At `10⁵` draws the standard error is `0.00306` and the error is `0.00223`.

**3.** No. The law is about the typical size of the error, not about each run. At `10⁵` the
standard error is `0.00155`, and seed 42 missed by `1.7` of them. That is unlucky but not rare:
about one run in ten strays that far. Four other seeds miss by `0.00068`, `0.00064`, `0.00092` and
`0.00124`, all within one standard error:

```scala mdoc:passthrough
lesson.show("tabulate(mean(exp(draw(uniform(0, 1), 100000, s))) - I, s, 1, 4)")
```

</details>

## Areas by hit or miss

**Read:** MNP,
[section 12.1](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29/02%3A_Unit_II_-_Monte_Carlo_Methods/12%3A_Monte_Carlo-_General_Integration_Procedures/12.01%3A_Calculating_an_Area),
with Example 12.1.1, and
[section 12.2](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29/02%3A_Unit_II_-_Monte_Carlo_Methods/12%3A_Monte_Carlo-_General_Integration_Procedures/12.02%3A_Calculation_of_Volumes_in_Higher_Dimensions),
subsection *General d-Dimensions*. Study them before going on.

**Key idea.**

- A region `D` inside a box `R` of known area has `area(D) = area(R)·θ`, where `θ` is the chance
  that a uniform point of `R` lands in `D`. Each point is a coin flip: a hit or a miss. The
  share of hits, `p`, estimates `θ`.
- The standard error of `p` is `√(p(1 - p)/n)`. The standard error of the area is `area(R)` times
  that (MNP §12.1).
- The error falls like `1/√n` in any dimension (MNP §12.2). A grid of `n` points in `d`
  dimensions has only `n^(1/d)` points per side, so its error grows worse as `d` grows. That is
  where Monte Carlo wins.
- In Leonardo, `step(c)` is `1` when `c ≥ 0` and `0` otherwise. So `step(1 - x^2 - y^2)` is the
  hit test for the unit disc.
- `draw(uniform(0, 1), 1, 1, k)` is one draw of seed 1, after skipping the first `k`.
  `at(..., 1, 1)` takes the number out of the 1×1 column. `X(k)` names that draw, counting from
  `X(0)`, so no 1000-row column has to be stored. `sum` folds at most 1000 terms per call.
- The usual trap is to forget that the coordinates of a point must be independent. Each coordinate
  takes its own seed.

**Worked example.** Can a count of random points find `π`? MNP, Example 12.1.1, places the
quarter of the unit disc in the unit square. Its share of the square is `π/4`. `X(k)` and `Y(k)`
are draw `k` of seeds 1 and 2, counting from 0. They are the two coordinates of point `k`.
*Predict* how many of 1000 points land in the quarter disc.

```scala mdoc:passthrough
lesson.show("X(k) := at(draw(uniform(0, 1), 1, 1, k), 1, 1)", "Y(k) := at(draw(uniform(0, 1), 1, 2, k), 1, 1)",
            "hits := sum(step(1 - X(k)^2 - Y(k)^2), k, 0, 999)", "p := hits/1000", "4*p", "4*p - pi",
            "4*(p*(1 - p)/1000)^(1/2)")
```

There are 781 hits, against the `785.4` that `π/4` predicts. The estimate `3.124` misses `π` by
`0.018`. That is a third of its standard error, `0.052`, so the 95% interval `3.124 ± 0.103`
contains `π`. A thousand points gave only two correct digits, so Monte Carlo is not the way to
compute `π`. But the same count works for a region that nobody can integrate by hand.

**Your turn.** The exercise's session has `X` and `Y`. It also has a third coordinate, `Z(k)`,
the draws of seed 3:

```scala mdoc:passthrough
lesson.prepare("Z(k) := at(draw(uniform(0, 1), 1, 3, k), 1, 1)")
```

1. *By hand, then check.* MNP, Example 12.1.2, takes the rectangle
   `D = [0.2, 0.7] × [0.2, 0.8]` in the unit square. By hand, find its area and the standard error
   of a 1000-point hit-or-miss estimate. Then estimate the area with `X` and `Y`. A point is in `D`
   when `x - 0.2`, `0.7 - x`, `y - 0.2` and `0.8 - y` are all at least 0, so multiply four `step`s.
2. *With the tool.* In MNP, Example 12.2.1, an eighth of the unit ball fills `π/6` of the unit
   cube. Estimate `π` from 1000 points `(X, Y, Z)`, with its standard error.
3. *Explain why.* How many points halve the standard error of the estimate of `π`? Count the
   points 1000 to 1999 of the same two seeds, so that all 2000 are distinct. Then compare the error
   and the standard error with those of the worked example.

<details markdown="1">
<summary>Solutions</summary>

**1.** The area is `0.5 × 0.6 = 0.3`, and the standard error is `√(0.3 × 0.7/1000) ≈ 0.01449`.
The estimate `0.325` misses by `0.025`, which is `1.7` standard errors. That is inside the 95% band
of `1.96`.

```scala mdoc:passthrough
lesson.show("sum(step(X(k) - 0.2)*step(0.7 - X(k))*step(Y(k) - 0.2)*step(0.8 - Y(k)), k, 0, 999)/1000",
            "(0.3*0.7/1000)^(1/2)")
```

**2.** About `3.27`, with a standard error of `0.094`. The hit test in three dimensions is
`step(1 - x^2 - y^2 - z^2)`. Six times the share of hits estimates `π`:

```scala mdoc:passthrough
lesson.show("q := sum(step(1 - X(k)^2 - Y(k)^2 - Z(k)^2), k, 0, 999)/1000", "6*q", "6*q - pi",
            "6*(q*(1 - q)/1000)^(1/2)")
```

The error, `0.128`, is `1.4` standard errors. The count is the same coin flip as in two
dimensions, so the same `1/√n` law holds. Why is the error bar wider? The factor is 6 instead of
4, and the share of hits is nearer one half.

**3.** Four times as many, because the standard error goes like `1/√n`. Doubling to 2000 points
divides it by about `√2`, from `0.05231` to `0.03717`:

```scala mdoc:passthrough
lesson.show("hits2 := sum(step(1 - X(k)^2 - Y(k)^2), k, 1000, 1999)", "p2 := (hits + hits2)/2000",
            "4*p2 - pi", "4*(p2*(1 - p2)/2000)^(1/2)")
```

Yet the error itself grew, from `0.018` to `0.030`. The new thousand points happened to fall
short, with 775 hits. The standard error says how far an estimate typically strays. It never says
which way the next thousand points will push it.

</details>

## Where the habit fails

The habit is to treat a random generator as a tap of fresh randomness. You call it twice, and you
get two independent samples. With a seed, the generator is more like a recording: the same seed
plays the same numbers. Suppose a typing slip defines the second coordinate with seed 1 again.
Let's repeat the count with it. *Predict* the estimate of `π`.

```scala mdoc:passthrough
lesson.show("W(k) := at(draw(uniform(0, 1), 1, 1, k), 1, 1)", "tabulate(X(k), k, 0, 3)",
            "tabulate(W(k), k, 0, 3)", "bad := sum(step(1 - X(k)^2 - W(k)^2), k, 0, 999)/1000", "4*bad",
            "4*bad - pi", "4*(bad*(1 - bad)/1000)^(1/2)", "4/2^(1/2)")
```

The formula is the same as in the worked example, but the answer is `2.92`. What went wrong?
Every point is `(x, x)`, on the diagonal. It hits when `2x² ≤ 1`, that is when `x ≤ 1/√2`. So the
share of hits tends to `1/√2`, and the estimate tends to `4/√2 ≈ 2.83`, not `π`.

Worse, the standard error, `0.056`, looks as healthy as before. The 95% interval `2.92 ± 0.11`
leaves `π` far outside. **The error bar measures only the scatter of the samples: it cannot see
that they are not independent.** More points only tighten it around the wrong number. Give each
coordinate its own seed, or its own stretch of one stream.

## Recall

Close this page and write down, without looking:

1. how Monte Carlo estimates `∫ₐᵇ f dx`, and how to attach an error bar to the estimate;
2. how the error depends on the number of samples, and on the dimension;
3. how hit or miss estimates an area, and what the seeds must do.

<details markdown="1">
<summary>Compare with</summary>

1. The estimate is `(b - a)` times the mean of `f` at `n` uniform draws. The standard error is
   `(b - a)·s/√n`, where `s` is the sample's standard deviation. About 95% of runs land within
   `1.96` standard errors of the truth.
2. The error falls like `1/√n`, in any dimension. One more digit costs a hundred times the
   samples. A single run's error is random, and only its typical size follows the law. A grid's
   error grows worse with the dimension.
3. The area is the share of hits `p` times the area of the box. Its standard error is
   `√(p(1 - p)/n)` times the same area. Each coordinate needs its own seed. With one seed for two
   coordinates, the points fall on a line, and the estimate is wrong by more than any error bar
   shows.

</details>

## Mixed practice

The exercise's session has everything above. It also has `U(k)`, the draws of seed 42 one at a
time:

```scala mdoc:passthrough
lesson.prepare("U(k) := at(draw(uniform(0, 1), 1, 42, k), 1, 1)")
```

1. From [CA 04A](../../ca/04a/): the midpoint sum with ten pieces,
   `sum(exp((k - 1/2)/10), k, 1, 10)/10`, also estimates `∫₀¹ eˣ dx`. Compare its error with that
   of `mc(100000)`, and explain the outcome.
2. `e^(-x²)` has no elementary antiderivative. Estimate `∫₀¹ e^(-x²) dx` from the 1000 draws
   `U(0)` to `U(999)`, and compare it with `integral`. Then find the standard error from two
   integrals, as in the first exercise of the first cycle.
3. From [CA 05B](../../ca/05b/): estimate the average value of `sin x` on `[0, π]` from 1000
   draws of `uniform(0, pi)` with seed 5. Why does no factor `(b - a)` appear?
4. From [CA 10A](../../ca/10a/): estimate `∬ xy dA` over the unit square from the points
   `(X(k), Y(k))`, and compare with the iterated integral.

<details markdown="1">
<summary>Solutions</summary>

**1.** Ten midpoints miss by about `0.00072`. A hundred thousand random draws miss by `0.00257`:

```scala mdoc:passthrough
lesson.show("sum(exp((k - 1/2)/10), k, 1, 10)/10 - I", "mc(100000) - I")
```

Why does the grid win? In one dimension a smooth integrand favours the grid. The midpoint sum's
error falls like `1/n²`, and Monte Carlo's like `1/√n`. Monte Carlo is worth its cost only where a
grid needs too many points, that is in many dimensions (MNP §12.2).

**2.** The estimate is `0.74096`, against `0.74682`. The error is `0.00586` and the standard error
is `0.00636`, so the error is within one standard error. The variance is
`∫₀¹ e^(-2x²) dx - (∫₀¹ e^(-x²) dx)²`:

```scala mdoc:passthrough
lesson.show("sum(exp(-U(k)^2), k, 0, 999)/1000", "integral(exp(-x^2), x, 0, 1)",
            "sum(exp(-U(k)^2), k, 0, 999)/1000 - integral(exp(-x^2), x, 0, 1)",
            "((integral(exp(-2*x^2), x, 0, 1) - integral(exp(-x^2), x, 0, 1)^2)/1000)^(1/2)")
```

**3.** The estimate is `0.63388`, against the exact `2/π ≈ 0.63662`. It is the first cycle's
`1.99139` divided by `π`, since the draws are the same. The average value is the integral divided
by `b - a`. The mean of the samples estimates that average directly, so no factor `(b - a)`
appears:

```scala mdoc:passthrough
lesson.show("mean(sin(draw(uniform(0, pi), 1000, 5)))", "2/pi", "mean(sin(draw(uniform(0, pi), 1000, 5))) - 2/pi")
```

**4.** The estimate is `0.24939`, against the exact `1/4`. The unit square has area 1, so the mean
of `xy` at random points estimates the double integral. Its error follows the same `1/√n` law as
in one dimension:

```scala mdoc:passthrough
lesson.show("sum(X(k)*Y(k), k, 0, 999)/1000", "integral(integral(x*y, y, 0, 1), x, 0, 1)",
            "sum(X(k)*Y(k), k, 0, 999)/1000 - 1/4")
```

</details>

## More practice

Rework MNP's other examples with the tools of this page. The first is Example 12.1.3 in
[section 12.1](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29/02%3A_Unit_II_-_Monte_Carlo_Methods/12%3A_Monte_Carlo-_General_Integration_Procedures/12.01%3A_Calculating_an_Area).
A point is inside when `√(x² + y²) ≤ 2/3 + cos(40θ)/3`, with `θ = atan(y/x)`, and the region's
area is `π/8`. The second is Example 12.2.4 in
[section 12.2](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29/02%3A_Unit_II_-_Monte_Carlo_Methods/12%3A_Monte_Carlo-_General_Integration_Procedures/12.02%3A_Calculation_of_Volumes_in_Higher_Dimensions),
in five dimensions. There the share of the unit cube inside the unit ball is `π²/60`. Five
coordinates take five seeds.

## Next

This is the course's last lesson. The confidence intervals used here are the subject of
[SI - Statistical Inference](../../si/). That course builds them from their formulas, together
with the tests that go with them.

## Sources and licence

This lesson adapts examples of Yano, Penn, Konidaris and Patera, *Math, Numerics, and
Programming (for Mechanical Engineers)* (MIT, LibreTexts edition,
[eng.libretexts.org](https://eng.libretexts.org/Bookshelves/Mechanical_Engineering/Math_Numerics_and_Programming_%28for_Mechanical_Engineers%29),
CC BY-NC-SA 4.0), and is shared under the same licence. Examples 12.1.1, 12.1.2 and 12.2.1, the
data of Examples 12.1.3 and 12.2.4 in "More practice", and the confidence interval of section
10.3 come from MNP. **Changes:** the computations are done
with Leonardo, with this course's sample sizes and seeds. The prose is this course's own, and no
passage of the book is reproduced. The integrals of the first cycle, the warm-up, "Where the habit
fails", the mixed practice and the solutions are the course's own. The comic is the course's own,
set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
