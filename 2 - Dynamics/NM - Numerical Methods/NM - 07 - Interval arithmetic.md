---
title: "NM 07 - Interval arithmetic"
permalink: /nm/07/
nav_order: 7
parent: "NM - Numerical Methods"
grand_parent: "Dynamics"
---

# NM 07 - Interval arithmetic

**Goal:** compute with intervals in Leonardo, read each answer as a guaranteed enclosure, tell
when an enclosure is wider than the true range, and narrow it by rewriting the formula or
splitting the interval.

**Before you start**

- **Prerequisites:** [CA 03E](../../ca/03e/) (the extreme values of a function on a closed
  interval) and [CA 01B](../../ca/01b/) (continuity and the intermediate value theorem), with
  NM 01 (what a `Double` holds).
- **Study first:** nothing. This lesson stands on its own: each cycle opens with its problem,
  stated in a few sentences.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:** intervals
[`[lo, hi]`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#intervals), with their
arithmetic, their functions and their comparisons, new in this lesson;
[`exact off` and `precision`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands)
to compute in `Double` and to show more decimals;
[`samples`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands), met in
Leonardo's [R7](https://lycogrypho.github.io/Leonardo/lessons/r7.html), to evaluate a function at
a few points; and
[`stationary`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#optimization), met in
[CA 03E](../../ca/03e/), for critical points.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Find the smallest and the largest value of `x² - 2x + 2` on `[0, 3]`.
   ([CA 03E](../../ca/03e/))
2. `f` is continuous on `[1, 2]`, with `f(1) = -1` and `f(2) = 3`. What does the intermediate
   value theorem guarantee, and what does it leave open? ([CA 01B](../../ca/01b/))
3. Why can a table of values mislead you about a limit? ([CA 01A](../../ca/01a/))

<details markdown="1">
<summary>Answers</summary>

1. The smallest is `1`, at `x = 1`, and the largest `5`, at `x = 3`. The derivative `2x - 2`
   vanishes at `1`, and the candidates are `f(0) = 2`, `f(1) = 1` and `f(3) = 5`.
2. A root somewhere between `1` and `2`. It does not say where, or how many there are.
3. It samples finitely many points, and the function may do anything between them.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

A length is measured to within a tolerance, a parameter is known only to a range, and a `Double`
stands for a real number it does not hold exactly. Interval arithmetic computes with the ranges
themselves: each input is an interval `[lo, hi]`, and each answer is an interval guaranteed to
contain every value the computation can take. It never gives a wrong answer; it can give a
uselessly wide one. This lesson measures how wide, and why: a formula and its algebraically
equal rewrite can give enclosures, one five times as wide as the other.

Think of a tailor's clerk who writes every measurement as a range. She never says "175 cm"; she
says "between 170 and 180", and she is never wrong. Ask her how much taller you are than your
reflection in the mirror, and she measures the two of you separately: you are between 170 and
180, and so is the reflection, so the difference is anything from 10 cm shorter to 10 cm taller.
She is still not wrong, since 0 lies in that range, but she has forgotten that the two are the
same person. Interval arithmetic does the same with every occurrence of a variable.

![A tailor's fitting room. A smiling customer points at a tall mirror, where his smiling reflection looks back; between them a cheerful clerk with a clipboard holds up a ruler beside each of them, mouth open as she gives her verdict. The caption reads: You are between 170 and 180 centimetres tall, and so is your reflection. So you two may differ by up to 10.](NM%20-%2007_2%20-%20Comic.png)

<!-- Alternative pictures: NM - 07_1 - Comic.png (the reflection is not drawn); NM - 07 - Comic.svg, the stick-figure version, with x - x over [1, 2] and (x - 1)² - 1 in its caption. -->

The lesson has two cycles: **intervals and containment**, the arithmetic and its guarantee, then
**dependency widening**, why the same quantity written twice widens the answer and how to narrow
it. "Where the habit fails" then sets an interval beside the habit of sampling a function at a
few points.

## Intervals and containment

**The problem.** An input is known only to lie in a range: a length measured as 2 m give or take
5 cm, or a number that a `Double` can only approximate. We want an answer with the same kind of
guarantee: a range that certainly contains the true result, whatever the inputs are within their
ranges.

**Key idea.**

- `[lo, hi]` is one unknown number known to lie between `lo` and `hi`. Every operation returns
  an interval that contains every value it can take on its operands.
- `[a, b] + [c, d] = [a + c, b + d]`, and `[a, b] - [c, d] = [a - d, b - c]`: the smallest
  minus the largest, the largest minus the smallest. A product's ends are the smallest and the
  largest of `ac`, `ad`, `bc` and `bd`. Dividing by an interval that excludes 0 multiplies by
  `[1/d, 1/c]`.
- A function's range is not its values at the two ends when an extremum lies inside:
  `[-2, 1]^2` is `[0, 4]`. Leonardo finds such inside extremes for the functions the cheatsheet
  lists.
- In `Double`, each end of a result is rounded **outward**, down at the bottom and up at the
  top, and the display rounds outward too, so the printed interval still contains the exact answer. A plain
  `Double` is rounded to the nearest, which may fall on either side.
- A comparison of intervals answers `true` or `false` only when it holds, or fails, for every
  pair of points, and `unknown` otherwise. A `true` is a proof for every input in the ranges.
- The usual trap: reading an interval as an estimate with an error bar. Its ends are bounds, and
  the true value may be anywhere between them, an end included.

**Worked example.** First switch on the two settings every page of this course starts with:
exact arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)) and the
display that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

*Predict* three answers: a quotient, a product of intervals with mixed signs, and a square
across zero.

```scala mdoc:passthrough
lesson.show("[2, 4]/3", "[1, 2] * [-1, 3]", "[-2, 1]^2")
```

In exact mode the ends are exact fractions. The product's ends come from `2·(-1)` and `2·3`, and
the square starts at `0`, reached at `x = 0` inside the interval, not at either end.

Now the same quotient in `Double`: `exact off` switches the session to floating point, and the
rest of the lesson stays there. *Predict* whether `[2, 4]/3` prints the same ends as `2/3` and
`4/3`.

```scala mdoc:passthrough
lesson.show("exact off", "[2, 4]/3", "2/3", "4/3")
```

The plain quotients are rounded to the nearest: `0.66667` lies above `2/3`, and `1.33333` below
`4/3`. The interval rounds each end outward instead, to `0.66666` and `1.33334`, so it still
contains the exact `[2/3, 4/3]`. Read as bounds, the pair of nearest values would be wrong at
both ends.

A plate is measured as 2 m by 3 m, each side to within 5 cm. `:=` names each interval
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). *Predict* the range of its area
and of its perimeter.

```scala mdoc:passthrough
lesson.show("L := [1.95, 2.05]", "W := [2.95, 3.05]", "L*W", "2*(L + W)")
```

The echo of `L` shows the display at work: `1.95` is not a `Double` (NM 01), the `Double` that
stands for it lies just below it, and the display rounds a lower end down, to `1.94999`. The
`Double` for `2.95` lies just above it, and `W` shows `2.95`: a typed end is stored as its nearest
`Double`, not rounded outward, so this interval starts a hair above the `2.95` typed. The area lies between about 5.7525 and 6.2525 m², and the perimeter between 9.8 and 10.2 m: both
grow with each side, so each end comes from the two lower or the two upper ends.

Is the area certainly above 5.7 m²? Above 6? Below 6.3?

```scala mdoc:passthrough
lesson.show("L*W > 5.7", "L*W > 6", "L*W < 6.3")
```

The two `true` answers hold for every plate within the tolerance. `unknown` is not `false`: some
of those plates have an area above 6 m², and some below.

**Your turn.**

1. *By hand, then check.* Compute `[-1, 2]·[3, 4]` and `[2, 3] - [1, 5]`.
2. *With the tool.* A current `amps` in `[1.9, 2.1]` A flows through a resistance `ohms` in
   `[9.5, 10.5]` Ω. Enclose the power `amps²·ohms`, and decide whether it is certainly below
   50 W, and whether it is certainly above 40 W.
3. *Explain why.* `[1, 2] == [1, 2]` answers `unknown`, not `true`.

The link below opens the REPL with `amps` and `ohms` defined:

```scala mdoc:passthrough
lesson.prepare("amps := [1.9, 2.1]", "ohms := [9.5, 10.5]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `[-4, 8]` and `[-3, 2]`. The four products are `-3`, `-4`, `6` and `8`; the difference
runs from `2 - 5` to `3 - 1`.

```scala mdoc:passthrough
lesson.show("[-1, 2]*[3, 4]", "[2, 3] - [1, 5]")
```

**2.** The power lies between about 34.3 and 46.3 W: certainly below 50 W, but not certainly
above 40 W. Both factors are positive and the power grows with each, so the ends are
`1.9²·9.5 = 34.295` and `2.1²·10.5 = 46.305`, each rounded outward.

```scala mdoc:passthrough
lesson.show("amps^2*ohms", "amps^2*ohms < 50", "amps^2*ohms > 40")
```

**3.** Each interval is a separate unknown number in `[1, 2]`: one may be `1` and the other `2`,
and then they differ. They may also both be `1.5`, so the answer cannot be `false` either.
Naming the interval does not help: `t1 == t1` is `unknown` too, for the reason the next cycle
explains.

```scala mdoc:passthrough
lesson.show("[1, 2] == [1, 2]", "t1 := [1, 2]", "t1 == t1", "unset t1")
```

</details>

## Dependency widening

**The problem.** `x² - 2x`, `x(x - 2)` and `(x - 1)² - 1` are the same function. On `[1, 2]`
it rises from `-1` at `x = 1` to `0` at `x = 2`, so its range there is `[-1, 0]`. We evaluate
the three forms on the interval, and measure how far each answer is from that range.

**Key idea.**

- Interval arithmetic treats each occurrence of a variable as an independent quantity in its
  interval. `x0 - x0` means "a number in `[1, 2]` minus a possibly different one", so it is
  `[-1, 1]`, not `0`. This is the **dependency problem**: the answer still contains the true
  range, but it may be much wider.
- So algebraically equal formulas give different enclosures. Measure each by its width,
  `hi - lo`, against the width of the true range.
- When each variable occurs **once**, and every function is continuous on the interval, the
  enclosure is the true range, up to the outward rounding. A power counts as one occurrence:
  `[-2, 1]^2` is `[0, 4]`, but the product of two separate intervals `[-2, 1]` is `[-2, 4]`.
- When no such form is at hand, split the interval, evaluate on each piece and take the union,
  from the smallest lower end to the largest upper end. Halving the pieces roughly halves the
  excess width.
- The usual trap: reading `unknown` as "it might fail". It says only that this formula, on this
  interval, could not decide.

**Worked example.** *Predict* the width of each enclosure.

```scala mdoc:passthrough
lesson.show("x0 := [1, 2]", "x0 - x0", "x0^2 - 2*x0", "x0*(x0 - 2)", "(x0 - 1)^2 - 1",
            "[-2, 1]*[-2, 1]")
```

Three forms of one function, three enclosures: `[-3, 2]`, `[-2, 0]` and `[-1, 0]`, of widths 5,
2 and 1. All three contain the true range `[-1, 0]`; only the last, where `x0` occurs once, is
it. In `x0^2 - 2*x0` the lower end pairs the square at its smallest, `1` at `x = 1`, with `2x`
at its largest, `4` at `x = 2`: `1 - 4 = -3`, though no single `x` does both. The last line is
the product of two separate intervals, which may pair `-2` with `1`; the square of one interval,
in the key idea, may not.

Most formulas have no rewrite with each variable once. Splitting works on any of them: evaluate
the expanded form on the two halves of `[1, 2]`.

```scala mdoc:passthrough
lesson.show("f(x) := x^2 - 2*x", "f([1, 1.5])", "f([1.5, 2])")
```

The union of the two pieces is `[-2, 1]`, of width 3, so the excess over the true width has
fallen from 4 to 2. Four pieces bring it to 1 (mixed practice 4).

**Your turn.**

1. *By hand, then check.* On `[0, 1]`, enclose `x(1 - x)` and `1/4 - (x - 1/2)²`, which are the
   same function, and compare both with its true range. The interval is `u`.
2. *With the tool.* Two resistors in parallel, `ra` in `[99, 101]` Ω and `rb` in `[198, 202]` Ω,
   have the resistance `ra·rb/(ra + rb)`, which is also `1/(1/ra + 1/rb)`. Enclose both forms,
   and find the true range: the resistance grows with each resistor, so it is reached at the
   corners.
3. *Explain why.* The warm-up found that `x² - 2x + 2` ranges over `[1, 5]` on `[0, 3]`. With
   `y0` the interval `[0, 3]`, `y0^2 - 2*y0 + 2 > 0` answers `unknown`, and
   `(y0 - 1)^2 + 1 > 0` answers `true`. Which answer proves that the polynomial has no root in
   `[0, 3]`, and what does the `unknown` say?

The link below opens the REPL with `u`, `ra`, `rb` and `y0` defined:

```scala mdoc:passthrough
lesson.prepare("u := [0, 1]", "ra := [99, 101]", "rb := [198, 202]", "y0 := [0, 3]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `[0, 1]` and `[0, 1/4]`, and the true range is `[0, 1/4]`: `0` at both ends, `1/4` at
`x = 1/2`. In `x(1 - x)` the variable occurs twice, and the product `[0, 1]·[0, 1]` pairs
`x = 1` with `1 - x = 1`. In the completed square it occurs once: `(x - 1/2)²` is `[0, 1/4]`, and
`1/4` minus it is `[0, 1/4]`.

```scala mdoc:passthrough
lesson.show("u*(1 - u)", "1/4 - (u - 1/2)^2")
```

**2.** The true range is `[66, 202/3]`, about `[66, 67.333]`, from the corners `99·198/297` and
`101·202/303`. The form with each resistor once gives it, rounded outward to `65.99999` and
`67.33334`. The product form, with each resistor twice, gives about `[64.69, 68.69]`, three
times as wide.

```scala mdoc:passthrough
lesson.show("ra*rb/(ra + rb)", "1/(1/ra + 1/rb)", "99*198/(99 + 198)", "101*202/(101 + 202)")
```

**3.** The `true` proves it: `(y0 - 1)^2 + 1` lies in `[1, 5]` for every `x` in `[0, 3]`, so the
polynomial is never 0 there. The `unknown` comes from the expanded form's enclosure, `[-4, 11]`,
widened by the two occurrences of `y0`: it holds negative numbers that no `x` reaches, so it can
decide nothing. It does not hint at a root.

```scala mdoc:passthrough
lesson.show("y0^2 - 2*y0 + 2 > 0", "(y0 - 1)^2 + 1 > 0", "y0^2 - 2*y0 + 2", "(y0 - 1)^2 + 1")
```

</details>

## Where the habit fails

The habit from computing with single numbers is to find a range by evaluating the function at a
few points. Take `g(x) = 1/(1 + 100(x - 0.3)²)` on `[0, 1]`, and sample it at three points with
`samples`. *Predict* the largest value the samples show, then the interval.

```scala mdoc:passthrough
lesson.show("g(x) := 1/(1 + 100*(x - 0.3)^2)", "samples g(x) x 0 1 3", "g([0, 1])")
```

The samples at 0, 0.5 and 1 give 0.1, 0.2 and 0.02, and suggest the range `[0.02, 0.2]`. The
true largest value is `g(0.3) = 1`: the peak lies between the samples, and the sampled maximum is
five times too small. The interval cannot miss it. `x` occurs once in `g`, so `g([0, 1])` is the
true range `[0.02, 1]`, its lower end rounded outward to `0.01999`. A finer grid would find this
peak, but a narrower one escapes any grid fixed in advance. Samples are values the function
takes, so they give a range from the inside; an interval gives bounds it cannot exceed, a range
from the outside. Where the two meet, the range is known.

## Recall

Close this page and write down, without looking:

1. what an interval answer promises, and how outward rounding keeps that promise in `Double`;
2. why `x² - 2x` and `(x - 1)² - 1` give different intervals on `[1, 2]`, and two ways to narrow
   an enclosure;
3. what `true`, `false` and `unknown` mean when intervals are compared.

<details markdown="1">
<summary>Compare with</summary>

1. It contains every value the computation can take for inputs in their intervals. Each end of
   a result is rounded away from the inside, down at the bottom and up at the top, the display included, so
   rounding never pushes a true value out.
2. Each occurrence of `x` varies on its own, so `x² - 2x` pairs the square at one end with `2x`
   at the other: `[-3, 2]` against the true `[-1, 0]`. Write each variable once, or split the
   interval and take the union of the pieces.
3. `true` and `false`: the relation holds, or fails, for every pair of points in the intervals,
   which is a proof. `unknown`: the enclosures could not decide. The relation may hold for some
   points and fail for others, or the enclosure may only be too wide, widened by dependency.

</details>

## Mixed practice

1. From [CA 03E](../../ca/03e/): find the range of `x³ - 3x` on `[-2, 2]` from its critical
   points, then enclose it as `v^3 - 3*v` and as `v*(v^2 - 3)`, with `v` the interval `[-2, 2]`.
   Which enclosure is narrower, and why?
2. At `precision 15`, `[1, 2]/10` prints neither `0.1` nor `0.2` as an end. Why? Return to
   `precision 5` afterwards.
3. `1/[1, 2]` is an interval, and `1/[-1, 1]` comes back as written. Why?
4. Split `[1, 2]` into four equal pieces and enclose `f(x) = x² - 2x`, the `f` of the second
   cycle, on each. What is the union, and how does its width compare with one piece and with two?
5. `cos(0) = 1` and `cos(4) ≈ -0.654`. What is the range of `cos` on `[0, 4]`, and does
   `cos([0, 4])` find it?

The link below opens the REPL with `v` defined:

```scala mdoc:passthrough
lesson.prepare("v := [-2, 2]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The range is `[-2, 2]`, and `v*(v^2 - 3)` is the narrower enclosure, `[-6, 6]` against
`[-14, 14]`. The critical points `x = ±1` give `2` and `-2`, and the ends give `-2` and `2`. In
`v^3 - 3*v`, `v^3` is `[-8, 8]` and `3*v` is `[-6, 6]`, and their difference pairs opposite
extremes. In the factored form, `v^2 - 3` is exactly `[-3, 1]`, by the power rule, and the
widening enters only once, in the product with `v`.

```scala mdoc:passthrough
lesson.show("stationary(x^3 - 3*x, x)", "v^3 - 3*v", "v*(v^2 - 3)")
```

**2.** Neither `0.1` nor `0.2` is a `Double` (NM 01). The quotient's ends are `Double`s on the
safe side of each, just below `0.1` and just above `0.2`, and the display rounds each outward
again, at 15 decimals.

```scala mdoc:passthrough
lesson.show("precision 15", "[1, 2]/10", "precision 5")
```

**3.** `1/[1, 2]` is `[1/2, 1]`. The divisor `[-1, 1]` contains `0`, and the quotients form two
rays, from minus infinity to `-1` and from `1` to infinity, which no interval holds; Leonardo
leaves the division as written rather than answer with something else
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)).

```scala mdoc:passthrough
lesson.show("1/[1, 2]", "1/[-1, 1]")
```

**4.** The union is `[-1.5, 0.5]`, of width 2. One piece gave width 5 and two pieces width 3, so
the excess over the true width 1 goes 4, 2, 1: it halves with the pieces.

```scala mdoc:passthrough
lesson.show("f([1, 1.25])", "f([1.25, 1.5])", "f([1.5, 1.75])", "f([1.75, 2])")
```

**5.** The range is `[-1, 1]`, and `cos([0, 4])` finds it. The minimum `-1` is at `x = π`, inside
`[0, 4]`, and the maximum `1` at `x = 0`. The two ends alone would suggest `[-0.654, 1]`.

```scala mdoc:passthrough
lesson.show("cos(0)", "cos(4)", "cos([0, 4])")
```

</details>

## More practice

The course has no book for this lesson. Take the functions of [CA 03E](../../ca/03e/) that come
with a closed interval: `x³ - 6x` on `[-2, 3]`, `x² + 6x - 10` on `[-5, 5]`, `x⁵ - 5x + 2` on
`[-2, 0]`, and the fenced area `50x - x²/2` on `[0, 100]`. Find each range from the critical
points and the ends, then enclose two algebraically equal forms of the function and measure how
much wider each is. Where the widening is large, split the interval until the union is wider than
the true range by less than a tenth of its width.

## Next

NM 08 leaves enclosures for estimates: it measures a derivative by the difference quotient as
the step shrinks, where the truncation error falls and the rounding error grows. Looking back,
the bisection of NM 06 keeps an interval across which the function changes sign, which the
intermediate value theorem guarantees holds a root. An enclosure of the function that excludes
`0`, as in the second cycle, is the opposite certificate: no root there.

## Sources and licence

This lesson adapts no book: its text, its examples and its exercises are the course's own. The
comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
