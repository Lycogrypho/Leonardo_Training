---
title: "NM 03 - Cancellation: the variance"
permalink: /nm/03/
nav_order: 3
parent: "NM - Numerical Methods"
grand_parent: "Dynamics"
---

# NM 03 - Cancellation: the variance

**Goal:** after this lesson you can compute the variance of a sample with a large mean by the
one-pass formula `E[X²] - E[X]²` and by the two-pass one, tell which answer to trust, and measure
how many digits the other one loses.

**Before you start**

- **Prerequisites:** [CA 05B](../../ca/05b/) (averages, and the centre of mass as an average
  position) and [CA 04A](../../ca/04a/) (`sum`, which you met there for Riemann sums). NM 01
  (what a `Double` holds) and NM 02 (cancellation in the quadratic formula) come before this
  lesson in the course. This lesson states what it needs from them.
- **Study first:** nothing. This lesson stands on its own. Each cycle states its problem in a few
  sentences, and the transcripts do the rest.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`mean`, `variance` and `pvariance`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#descriptive-statistics-and-inference)
for the mean, the sample variance and the population variance. Later you also use `pstddev` and
`covariance` from the same table.
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded)
with [`at`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indexing-decomposition-results)
writes the one-pass formula out.
[`exact on` and `exact off`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands)
compare the two kinds of arithmetic.
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms) and
[`ones`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#constructors) sweep the mean. The
mixed practice also uses
[`uniform`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#distributions--first-class-values)
with a definite
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Write the right Riemann sum of `x²` on `[0, 2]` with four rectangles as a `sum`. Is it above
   or below `∫₀² x² dx = 8/3`?
2. Four 1 kg masses sit at `x = 4`, `7`, `13` and `16` on a light rod. Where is its centre of
   mass, and how far is each mass from it?
3. Find the average of `x²` on `[0, 3]`.

<details markdown="1">
<summary>Answers</summary>

1. `sum((k/2)^2/2, k, 1, 4)`, which is `15/4 = 3.75`. That is above `8/3`. Here `Δx = 1/2` and
   the right ends are `k/2`. Since `x²` increases on `[0, 2]`, a right sum overshoots
   ([CA 04A](../../ca/04a/)).
2. At `x = 10`, the mean of the positions. Moment over mass is `(4 + 7 + 13 + 16)/4 = 40/4`. The
   masses are 6, 3, 3 and 6 from it ([CA 05B](../../ca/05b/)).
3. `3`. The integral `∫₀³ x² dx = 9` is divided by the length `3` ([CA 05B](../../ca/05b/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How far does a sample spread around its mean? The variance answers that question. Books give two
formulas for it. The first is the definition: the mean of the squared deviations from the mean.
The second is a shortcut: the mean of the squares minus the square of the mean, `E[X²] - E[X]²`.
The two are equal in algebra. The shortcut is popular because it needs only one pass over the
data and two running totals.

In floating point, though, the shortcut subtracts two huge numbers that agree in almost every
digit. When the mean is large compared with the spread, what is left is rounding. It can be any
number at all, a negative variance included. Timestamps in seconds since 1970, about
`1.7 × 10⁹`, are such a sample whenever the events lie close together.

Think of weighing a lorry driver on a weighbridge built for lorries. You weigh the lorry with him
in the cab, then without him, and you subtract. The weighbridge is accurate to about a hundred
kilograms either way. So its error is bigger than the driver, and the difference can come out as
minus 100 kg. The one-pass formula weighs the lorry twice: both of its terms are about `10¹⁸`,
where the `Double`s are 128 apart. The two-pass formula is the bathroom scale. It takes the mean
off first, and weighs only the small deviations.

![A lorry depot. A big lorry stands on a weighbridge; in front of it a smiling driver in a cap and overalls stands on a small bathroom scale with his arms raised, and the weighbridge operator, smiling, points at the little scale. The caption reads: Don't weigh the lorry twice and subtract. Weigh the driver on his own.](NM%20-%2003%20-%20Comic.png)

<!-- Alternative picture: NM - 03 - Comic.svg, the stick-figure version of the same metaphor, with the weighbridge's two readings. -->

The lesson has two cycles. The first, two formulas for one variance, sets them side by side. The
second, where the digits go, explains the failure and cures it. Then "Where the habit fails"
sweeps the mean from 10 to `10⁹` and watches the shortcut break.

## Two formulas for one variance

**The problem.** A sample `x₁, …, xₙ` with mean `x̄` has the population variance
`(1/n)·Σ(xₖ - x̄)²`. The sample variance divides the same sum by `n - 1` instead. If you expand
the square, the first becomes `(1/n)·Σxₖ² - x̄²`. This form needs only two running totals, `Σxₖ`
and `Σxₖ²`. Do the two formulas still agree in a `Double`?

**Key idea.**

- The *two-pass* formula takes the mean first, then the squared deviations from it. `pvariance`
  divides their sum by `n`, and `variance` divides it by `n - 1` (Bessel's correction).
- The *one-pass* formula `E[X²] - E[X]²` gives the same number in exact arithmetic, and that
  number is never negative.
- In a `Double`, both terms are rounded first. With a large mean they share nearly every digit,
  and the subtraction keeps only the rounding. This is *cancellation*, as in NM 02.
- **The trap: the wrong answer looks like any other number.** Only a negative one gives itself
  away.
- `at(d, 1, k)` reads the `k`-th entry of a row `d`. Note that `d^2` is a matrix power, not the
  squares.

**Worked example.** First, switch on the two settings this course starts from. One is exact
arithmetic, so that a number you type is held exactly
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

This course is about the arithmetic of `Double`s, so the next line switches exact arithmetic off
again. From here on, every number is a `Double` unless a transcript says `exact on`.

Let's start with four readings just above a billion: `10⁹ + 4`, `10⁹ + 7`, `10⁹ + 13` and
`10⁹ + 16`. Their mean is `10⁹ + 10`. The deviations from it are `-6`, `-3`, `3` and `6`, and
their squares add up to 90. *Predict* the population variance (`90/4`) and the sample variance
(`90/3`). Then let the two-pass formulas compute them. `d :=` names the sample
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("exact off", "d := [[1e9 + 4, 1e9 + 7, 1e9 + 13, 1e9 + 16]]", "mean(d)", "variance(d)",
            "pvariance(d)")
```

The answers are `22.5` and `30`, as predicted. Now let's write the one-pass formula out: the mean
of the four squares, minus the square of the mean. *Predict* its answer before you run it.

```scala mdoc:passthrough
lesson.show("sum(at(d, 1, k)^2, k, 1, 4)/4 - mean(d)^2")
```

The answer is `-128`, a negative variance, which no sample can have. The error is `150.5`, more
than six times the answer itself, and not one digit is right. Is the formula wrong? No. In exact
arithmetic, the same data and the same formula agree with the two-pass one. Exact arithmetic
keeps every digit, so it has nothing to lose:

```scala mdoc:passthrough
lesson.show("exact on", "dq := [[1e9 + 4, 1e9 + 7, 1e9 + 13, 1e9 + 16]]", "pvariance(dq)",
            "sum(at(dq, 1, k)^2, k, 1, 4)/4 - mean(dq)^2", "exact off")
```

Both give `45/2`, which is `22.5`. So the formula is right. The arithmetic it runs in is not
enough for it.

**Your turn.**

1. *By hand, then check.* Find the population and the sample variance of `3, 5, 8, 12` with
   both formulas.
2. *With the tool.* The sample `w9` is `10⁹ + 3`, `10⁹ + 5`, `10⁹ + 8` and `10⁹ + 12`. It is the
   sample of exercise 1 with each value raised by `10⁹`. *Predict* its variance, then compute it
   with `variance` and with the one-pass formula.
3. *Explain why.* In exact arithmetic, the one-pass formula can never give a negative answer.
   Why not? And how can it give `-128` in a `Double`?

Exercise 1 opens with the sample loaded as `w`:

```scala mdoc:passthrough
lesson.prepare("w := [[3, 5, 8, 12]]")
```

Exercise 2 opens with `w9`:

```scala mdoc:passthrough
lesson.prepare("w9 := [[1e9 + 3, 1e9 + 5, 1e9 + 8, 1e9 + 12]]")
```

Exercise 3 needs only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The population variance is `11.5` and the sample variance is `46/3 ≈ 15.333`, by both
formulas. The mean is 7, and the deviations are `-4`, `-2`, `1` and `5`. Their squares add up to
46, which gives `46/4 = 11.5` and `46/3`. The one-pass formula gives
`(9 + 25 + 64 + 144)/4 - 7² = 60.5 - 49 = 11.5`. The numbers are small, and the two formulas
agree:

```scala mdoc:passthrough
lesson.show("variance(w)", "pvariance(w)", "sum(at(w, 1, k)^2, k, 1, 4)/4 - mean(w)^2")
```

**2.** The variance is unchanged, `15.333`, and so is the population variance, `11.5`. But the
one-pass formula answers `0` instead of `11.5`, so the whole answer is lost. Why is the variance
unchanged? Adding the same number to every value moves the mean by that number and leaves every
deviation as it was. So `variance` and `pvariance` agree with exercise 1. The one-pass formula,
however, now subtracts two terms near `10¹⁸`, and the `Double`s round them to the same number:

```scala mdoc:passthrough
lesson.show("variance(w9)", "pvariance(w9)", "sum(at(w9, 1, k)^2, k, 1, 4)/4 - mean(w9)^2")
```

**3.** In exact arithmetic, `E[X²] - E[X]²` equals `(1/n)·Σ(xₖ - x̄)²`. That is a sum of squares,
so it is never negative. In a `Double`, the two terms are rounded before they are subtracted.
Their rounding errors are larger than the true difference, `22.5`. Rounding can go either way, so
the result can land above or below the truth. Here it lands below zero. The next cycle shows
exactly where.

</details>

## Where the digits go

**The problem.** A `Double` keeps 53 significant bits. Between `2⁵⁹ ≈ 5.8 × 10¹⁷` and
`2⁶⁰ ≈ 1.15 × 10¹⁸`, that leaves no room for anything finer than `2⁷ = 128`. The `Double`s there
are the multiples of 128. Both terms of the one-pass formula for `d` lie in that range, so each is
rounded to a multiple of 128. Their true difference, though, is `22.5`. Where does each term
land, and which formula avoids the subtraction?

**Key idea.**

- Cancellation does not make the error. It exposes it. Each term is right to about 16 digits.
  The subtraction removes the digits they share and leaves the rounding.
- **Measure it:** about `log₁₀(x̄²/σ²)` leading digits cancel, out of 16, where `σ²` is the
  variance. For `d`, `x̄²/σ² ≈ 10¹⁸/22.5 ≈ 4 × 10¹⁶`. So 16.6 digits cancel, and none is left.
- **Cure one, two passes:** subtract the mean, then square. Nothing large is ever subtracted.
- **Cure two, a shift:** moving every value by the same amount leaves the variance alone. So
  subtract a value near the mean, such as the first reading, then use the one-pass formula.

**Worked example.** Let's look at the two terms separately. Exactly,
`E[X²] = 10¹⁸ + 2 × 10¹⁰ + 122.5` and `E[X]² = (10⁹ + 10)² = 10¹⁸ + 2 × 10¹⁰ + 100`. The
`Double`s nearest to them are `10¹⁸ + 2 × 10¹⁰`, a multiple of 128, and the next one up, 128
further. *Predict* where each term lands, and what adding 100 to `10¹⁸` does:

```scala mdoc:passthrough
lesson.show("sum(at(d, 1, k)^2, k, 1, 4)/4", "mean(d)^2", "1e18 + 100 - 1e18")
```

The square of the mean lands on the upper `Double`, the one nearest to its `+ 100`. The trailing
`1` in its printout is how the display tells it apart from its neighbour 128 below. The mean of
the squares was rounded at every square and at every addition. It lost its `122.5` altogether
and landed on the lower one. So the formula computes `0 - 128 = -128`. The last line shows the
same rounding on its own: `10¹⁸ + 100` is stored as `10¹⁸ + 128`.

Now let's try the two cures. First, the two-pass formula written out, with `m1` naming the mean:

```scala mdoc:passthrough
lesson.show("m1 := mean(d)", "sum((at(d, 1, k) - m1)^2, k, 1, 4)/4", "sum((at(d, 1, k) - m1)^2, k, 1, 4)/3")
```

Then the one-pass formula after a shift by the first reading, `a1`. The shifted readings are
`0`, `3`, `9` and `12`, and their mean is `m1 - a1 = 6`:

```scala mdoc:passthrough
lesson.show("a1 := at(d, 1, 1)", "sum((at(d, 1, k) - a1)^2, k, 1, 4)/4 - (m1 - a1)^2")
```

Both cures give `22.5`. Their error is 0, against the one-pass formula's `150.5`.

**Your turn.**

1. *By hand, then check.* How far apart are the `Double`s just above `2⁶⁰`? *Predict*
   `2^60 + 100 - 2^60` and `2^60 + 200 - 2^60`.
2. *With the tool.* Compute the population and the sample variance of `w9`, from the previous
   cycle, with the one-pass formula after a shift by its first value.
3. *Explain why.* The two-pass formula subtracted `m1` from numbers near `10⁹` without losing
   anything. Why was that subtraction exact? And why would a small error in the mean do little
   harm?

Exercise 1 needs only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Exercise 2
opens with `w9` loaded:

```scala mdoc:passthrough
lesson.prepare("w9 := [[1e9 + 3, 1e9 + 5, 1e9 + 8, 1e9 + 12]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** They are 256 apart, so the first line gives `0` and the second gives `256`. Between `2⁶⁰`
and `2⁶¹`, the 53 bits of a `Double` reach down only to `2⁶⁰⁻⁵² = 2⁸ = 256`. So a `Double` there
holds only the multiples of 256. `2⁶⁰ + 100` is nearer to `2⁶⁰` than to `2⁶⁰ + 256`, and
`2⁶⁰ + 200` is nearer to the second:

```scala mdoc:passthrough
lesson.show("2^60", "2^60 + 100 - 2^60", "2^60 + 200 - 2^60")
```

**2.** The population variance is `11.5` and the sample variance `15.333`, as in exercise 1 of
the first cycle. With `b1` the first value, the shifted values are `0`, `2`, `5` and `9`, and
their mean is `4`. So the population variance is `(0 + 4 + 25 + 81)/4 - 4² = 27.5 - 16`. The
sample variance is `(Σ(xₖ - b1)² - 4·(x̄ - b1)²)/3`:

```scala mdoc:passthrough
lesson.show("b1 := at(w9, 1, 1)", "sum((at(w9, 1, k) - b1)^2, k, 1, 4)/4 - (mean(w9) - b1)^2",
            "sum((at(w9, 1, k) - b1)^2, k, 1, 4)/3 - 4/3*(mean(w9) - b1)^2")
```

**3.** A `Double` holds every whole number up to `2⁵³ ≈ 9 × 10¹⁵` exactly. The readings, their
sum (about `4 × 10⁹`) and the mean `10⁹ + 10` are all such numbers. So each deviation `xₖ - m1`
is exact. What if the readings are not whole? Then the mean carries a rounding error `δ`, and
every deviation shifts by `-δ`. The sum of their squares then grows only by `n·δ²`. The term in
`δ` alone cancels, because the deviations add up to zero. So an error of about `10⁻⁷` in the
mean, the spacing of the `Double`s near `10⁹`, changes the variance by about `10⁻¹⁴`.

</details>

## Where the habit fails

The habit is to test a formula on small, friendly numbers and to trust it once it passes. With
the readings `4`, `7`, `13` and `16`, the one-pass formula is exact. The sweep below adds `10ᵐ`
to each reading, for `m` from 1 to 9, and computes the population variance both ways. In it,
`c + 10^m*ones(1, 4)` adds `10ᵐ` to every entry. *Predict* where the one-pass row first goes
wrong.

```scala mdoc:passthrough
lesson.show("c := [[4, 7, 13, 16]]",
            "tabulate(sum((10^m + at(c, 1, k))^2, k, 1, 4)/4 - (10^m + mean(c))^2, m, 1, 9)",
            "tabulate(pvariance(c + 10^m*ones(1, 4)), m, 1, 9)")
```

The one-pass formula is right up to a mean of `10⁷`. At `10⁸` it gives `22.0`, off by `0.5`, and
at `10⁹` it gives `-128`. The two-pass row stays at `22.5` throughout. The rule of the last cycle
predicts the edge. At `10⁸`, `x̄²/σ² ≈ 4 × 10¹⁴`, so about 14.6 of the 16 digits cancel and one
or two survive. At `10⁹`, none does. **The failure gives no warning on the way: every friendly
test passes, and the first sign is a wrong answer.**

> **From Leonardo's development.** Leonardo's own `variance` takes the two passes on purpose. Its
> test suite keeps five readings just above a billion, `10⁹ + 1` to `10⁹ + 5`, whose variance is
> `2.5`. The tests check both that the two-pass formula gets it and that the one-pass formula
> does not. So the choice rests on evidence, not on a comment in the code.

## Recall

Close this page and write down, without looking:

1. the two formulas for the variance, and the one Leonardo's `variance` uses;
2. why the one-pass formula fails on a large mean, and how to tell how many digits it keeps;
3. two cures, and which of them still needs only one pass.

<details markdown="1">
<summary>Compare with</summary>

1. The two-pass formula, `(1/n)·Σ(xₖ - x̄)²` (or over `n - 1`), and the one-pass formula,
   `E[X²] - E[X]²`. Leonardo's `variance` and `pvariance` take two passes.
2. Its two terms are close to `x̄²` and agree in their leading digits. Each is rounded, and the
   subtraction leaves only the rounding. About `log₁₀(x̄²/σ²)` digits cancel, out of the 16 a
   `Double` holds.
3. Subtract the mean before squaring (two passes). Or subtract any value near the mean, such as
   the first reading, and use the one-pass formula on the rest. That second cure still needs only
   one pass.

</details>

## Mixed practice

1. The covariance has a one-pass formula too, `E[XY] - E[X]·E[Y]`. Take the samples `xs`
   (`10⁹ + 1` to `10⁹ + 4`) and `ys` (`10⁹ + 2`, `+ 4`, `+ 5`, `+ 9`). Compute their population
   covariance both ways, and compare with `covariance`, which divides by `n - 1`.
2. The population standard deviation of `d` is the square root of its variance. What does the
   one-pass route give for it? Compare with `pstddev(d)`.
3. The uniform distribution on `[0, 12]` has density `1/12`. So its mean, `∫x/12 dx`, is the
   average of `x` on `[0, 12]` ([CA 05B](../../ca/05b/)). Compute its variance as
   `∫x²/12 dx - (∫x/12 dx)²` over `[0, 12]`, and compare with `variance(uniform(0, 12))`. Is the
   one-pass form safe here?
4. A sensor sends readings one at a time. You may keep only the first reading and two running
   totals. Which totals give the variance safely? Check them on `d`.

Exercise 1 opens with the two samples loaded. Exercises 2 and 4 use `d` and `a1` from the
transcripts above, and exercise 3 needs nothing:

```scala mdoc:passthrough
lesson.prepare("xs := [[1e9 + 1, 1e9 + 2, 1e9 + 3, 1e9 + 4]]", "ys := [[1e9 + 2, 1e9 + 4, 1e9 + 5, 1e9 + 9]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The population covariance is `2.75`, but the one-pass formula answers `0`. The deviations
of `xs` from its mean are `-1.5`, `-0.5`, `0.5` and `1.5`. Those of `ys` are `-3`, `-1`, `0` and
`4`. Their products add up to 11, so the population covariance is `11/4 = 2.75`, and
`covariance` gives `11/3`. The one-pass terms are both near `10¹⁸`, as in the variance:

```scala mdoc:passthrough
lesson.show("sum((at(xs, 1, k) - mean(xs))*(at(ys, 1, k) - mean(ys)), k, 1, 4)/4",
            "sum(at(xs, 1, k)*at(ys, 1, k), k, 1, 4)/4 - mean(xs)*mean(ys)", "covariance(xs, ys)")
```

**2.** It gives an imaginary number, `√(-128) = 8√2·i ≈ 11.314i`, against the true
`√22.5 ≈ 4.743`. A wrong variance at least looks like a number. Its square root no longer looks
like a standard deviation:

```scala mdoc:passthrough
lesson.show("pstddev(d)", "(sum(at(d, 1, k)^2, k, 1, 4)/4 - mean(d)^2)^(1/2)")
```

**3.** Both give `12`, and the one-pass form is safe. The integrals are `∫₀¹² x²/12 dx = 48` and
`∫₀¹² x/12 dx = 6`, so the variance is `48 - 36 = 12`. Here `x̄²/σ² = 36/12 = 3`, so less than
one digit cancels:

```scala mdoc:passthrough
lesson.show("integral(x^2/12, x, 0, 12) - integral(x/12, x, 0, 12)^2", "variance(uniform(0, 12))")
```

**4.** Keep `Σ(xₖ - x₁)` and `Σ(xₖ - x₁)²`. The variance is then
`Σ(xₖ - x₁)²/n - (Σ(xₖ - x₁)/n)²`. This is the shift of the second cycle, done one reading at a
time. For `d`, the totals are 24 and 234, and `234/4 - 6² = 22.5`:

```scala mdoc:passthrough
lesson.show("s1 := sum(at(d, 1, k) - a1, k, 1, 4)", "s2 := sum((at(d, 1, k) - a1)^2, k, 1, 4)", "s2/4 - (s1/4)^2")
```

</details>

## More practice

The course has no base text, so these exercises come without printed answers. You can check each
one with `variance`.

1. Compute the variance of `10⁹ + 1`, …, `10⁹ + 5` by both formulas. This is the sample that
   Leonardo's own tests use.
2. Write the one-pass formula for the sample variance, `(Σxₖ² - n·x̄²)/(n - 1)`, and run it on `d`.
3. Repeat the sweep of "Where the habit fails" with the readings `40`, `70`, `130` and `160`,
   which are ten times as spread out. At which `m` does the one-pass formula first go wrong? Does
   the rule of the second cycle predict it?

## Next

This lesson showed a formula that loses digits on good data. NM 04 turns from a badly chosen
formula to a badly conditioned problem. It studies the Hilbert matrix, its determinant in exact
arithmetic and in `Double`s, and `cond`, which measures how much a problem magnifies the errors in
its data.

## Sources and licence

This lesson adapts no textbook. Its text, its examples and its exercises are the course's own,
and no passage of any book is reproduced. The comic is the course's own, set in Comic Neue (SIL
Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
