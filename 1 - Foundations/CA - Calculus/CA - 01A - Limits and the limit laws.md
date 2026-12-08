---
title: "CA 01A - Limits and the limit laws"
permalink: /ca/01a/
nav_order: 1
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 01A - Limits and the limit laws

**Goal:** find the limit of a function at a point from a table, from each side and with the limit
laws, and say why a limit fails to exist when it does.

**Before you start**

- **Prerequisites:** none among the courses. Precalculus is assumed: factoring a quadratic,
  simplifying a rational expression, rationalising a square root. The appendix
  [A, High School Material](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/app_highschool.html)
  of CLP-1 and OpenStax [*Precalculus 2e*](https://openstax.org/details/books/precalculus-2e),
  chapter 1, are the refreshers.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 1.1, Drawing Tangents and a First Limit](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_first_lim.html),
  [section 1.2, Another Limit and Computing Velocity](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_velocity.html),
  [section 1.3, The Limit of a Function](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_lim_func.html),
  and [section 1.4, Calculating Limits with Limit Laws](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_4.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [1.1, An Introduction to Limits](https://opentext.uleth.ca/apex-calculus/sec_limit_intro.html),
  [1.3, Finding Limits Analytically](https://opentext.uleth.ca/apex-calculus/sec_limit_analytically.html)
  and [1.4, One-Sided Limits](https://opentext.uleth.ca/apex-calculus/sec_limits_one_sided.html).
- **New to these courses?** Read [How to study with these courses](../../how-to-study/). If the
  Leonardo prompt is new to you, Leonardo's own lessons
  [R1 to R3](https://lycogrypho.github.io/Leonardo/lessons/r1.html) take about fifteen minutes.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:** [`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits), from
both sides and from one;
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms) for
tables of values; naming with
[`:=`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment), which also defines a
function, `g(x) := …`, and
[`unset`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands); and
[`step` and `abs`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#mathematical-functions)
for functions with a jump.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

This is the course's first lesson, so the warm-up reaches back to what you bring with you. Answer
on paper before opening the answers.

1. Factor `x² + x - 6`.
2. Simplify `(x³ - x²)/(x - 1)` for `x ≠ 1`.
3. Multiply out `(√(1 + x) - 1)·(√(1 + x) + 1)`.

<details markdown="1">
<summary>Answers</summary>

1. `(x + 3)(x - 2)`: two numbers with product `-6` and sum `1`.
2. `x²`: the numerator is `x²(x - 1)`, and the factor `x - 1` cancels.
3. `x`: it is `(√(1 + x))² - 1² = (1 + x) - 1`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Calculus rests on one question: what does a quantity approach as its input approaches a point,
without ever arriving there? The slope of a tangent is the limit of slopes of secants, and a
velocity at an instant is the limit of average velocities over shorter and shorter times. At the
point itself both are `0/0`, and only the approach gives an answer. Every derivative and every
integral of this course is a limit.

Think of the point as a canyon with a broken bridge. Two hikers walk towards it, one along the
path on the left bank and one along the path on the right. The limit asks where their paths lead,
not what stands at the canyon: the bridge may be broken, missing, or somewhere else entirely, and
the answer does not change. If both paths lead to the same spot, that spot is the limit. If they
lead to different heights, there is no limit, only two one-sided ones.

![Two panels. Left: two stick-figure hikers walk towards a canyon from either side, along paths that both end at the same spot marked L; a sign at the canyon reads f(a): bridge out, and one hiker says that they both arrive at L, so the bridge does not matter. Right: the two paths end at different heights, 2 on the left and 5 on the right; one hiker calls across that he is at 2 and the other is at 5, and the other answers: no meeting point, no limit.](CA%20-%2001A%20-%20Comic.svg)

The lesson has two cycles: **limits from tables and from each side**, then **the limit laws**,
which compute limits without tables. A last section shows how a table of values can lie.

## Limits from tables and from each side

**Read:** CLP-1,
[sections 1.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_first_lim.html) to
[1.3](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_lim_func.html). Study them before
going on.

**Key idea.**

- `lim_{x→a} f(x) = L` means that `f(x)` is as close to `L` as you like for every `x` close
  enough to `a`, with `x ≠ a` (CLP-1, Definition 1.3.3). The value `f(a)` plays no part: it may
  differ from `L`, or not exist.
- The **one-sided limits** let `x` approach from the left (`x → a⁻`, `x < a`) or from the right
  (`x → a⁺`, `x > a`). The limit exists exactly when both one-sided limits exist and agree
  (Theorem 1.3.8).
- `lim f(x) = +∞` says that `f(x)` grows without bound near `a` (Definition 1.3.11). It describes
  how the limit fails to exist; `∞` is not a number.
- The slope of a tangent and an instantaneous velocity are both limits of
  `(f(a + h) - f(a))/h` as `h → 0` (sections 1.1 and 1.2).
- The usual trap: a table of values suggests a limit, it never proves one.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-1 section 1.1 finds the tangent to `y = x²` at `(1, 1)` from the secant through
`(1 + h, (1 + h)²)`, whose slope is `((1 + h)² - 1)/h`. `tabulate(e, k, 1, 4)` lists `e` for
`k = 1, 2, 3, 4`, so `h = 10^(-k)` runs through `0.1`, `0.01`, `0.001` and `0.0001`.
*Predict* the row, then the limit, before you open the block.

```scala mdoc:passthrough
lesson.show("tabulate(((1 + 10^(-k))^2 - 1)/10^(-k), k, 1, 4)", "limit(((1 + h)^2 - 1)/h, h, 0)")
```

The slopes `21/10`, `201/100`, `2001/1000`, `20001/10000`, that is 2.1, 2.01, 2.001 and 2.0001,
approach 2, the book's answer. `limit` answers this one in decimals even in exact mode, and its
note offers the exact number they stand for ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).

CLP-1 Example 1.3.4 asks for the limit of `g(x) = (x - 2)/(x² + x - 6)` at 2, where `g` is
`0/0`. A definition with a parameter list, `g(x) := …`, is a function, applied as `g(3)`
([`:=`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment)), so
`g(2 + 10^(-k))` lets `tabulate` read `g` just to the right of 2, and `g(2 - 10^(-k))` just to
its left. *Predict* where both rows go.

```scala mdoc:passthrough
lesson.show("g(x) := (x - 2)/(x^2 + x - 6)", "tabulate(g(2 + 10^(-k)), k, 1, 4)",
            "tabulate(g(2 - 10^(-k)), k, 1, 4)", "limit(g(x), x, 2)")
```

Both rows close in on `1/5`, from either side, and `limit` answers `1/5` exactly: the book's
`0.2`. Factoring the denominator as in the warm-up shows why: `g(x) = 1/(x + 3)` for `x ≠ 2`.

A jump, from CLP-1 Example 1.3.6: `f(x)` is `x` left of 2 and `x + 3` right of it. `step(x - 2)`
is 0 for `x < 2` and 1 from 2 on, so `x + 3·step(x - 2)` is this function. The book sets
`f(2) = -1` and this formula gives 5, but no limit looks at the value at 2. `limit(e, x, a, -)`
approaches from the left, `+` from the right.

```scala mdoc:passthrough
lesson.show("j := x + 3*step(x - 2)", "limit(j, x, 2, -)", "limit(j, x, 2, +)", "limit(j, x, 2)")
```

The one-sided limits are 2 and 5. They differ, so the limit does not exist, and Leonardo returns
the two-sided call unevaluated ([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)).
The limits of this lesson that do not exist come back the same way, some with a note. The
one-sided limits come in decimals, and their note says that no exact method answers them here.

An infinite limit, from the text after CLP-1 Definition 1.3.11:

```scala mdoc:passthrough
lesson.show("limit(1/x^2, x, 0)")
```

**Your turn.**

1. *By hand, then check.* A particle is at `s(t) = 3t² + 5` at time `t`. Find its average
   velocity from `t = 3` to `t = 5`, and its velocity at `t = 1`. (CLP-1, section 1.2,
   exercise 7.)
2. *With the tool.* Estimate the limit of `q(x) = (x² - x - 6)/(6x² - 19x + 3)` at 3 from tables
   on both sides, then find it exactly. (APEX, Example 1.1.6, which estimates it from a graph and
   a table.)
3. *Explain why.* What are `lim_{x→0⁻} 1/x` and `lim_{x→0} 1/x`? Why does Leonardo answer one
   and not the other? (CLP-1, section 1.3, exercises 13 and 14.)

Exercises 1 and 3 need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
Exercise 2 opens with `q` defined:

```scala mdoc:passthrough
lesson.prepare("q(x) := (x^2 - x - 6)/(6*x^2 - 19*x + 3)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The average velocity is 24 and the velocity at `t = 1` is 6. The average is
`(s(5) - s(3))/(5 - 3) = (80 - 32)/2`. Over `[1, 1 + h]` it is
`(3(1 + h)² + 5 - 8)/h = 6 + 3h`, which tends to 6:

```scala mdoc:passthrough
lesson.show("(3*5^2 + 5 - (3*3^2 + 5))/(5 - 3)", "limit((3*(1 + h)^2 + 5 - 8)/h, h, 0)")
```

**2.** The limit is `5/17 ≈ 0.294`. Both tables approach it, and the exact value comes from the
factors: `q(x) = (x - 3)(x + 2)/((x - 3)(6x - 1)) = (x + 2)/(6x - 1)` for `x ≠ 3`, which is
`5/17` at 3.

```scala mdoc:passthrough
lesson.show("tabulate(q(3 + 10^(-k)), k, 1, 4)", "tabulate(q(3 - 10^(-k)), k, 1, 4)", "limit(q(x), x, 3)")
```

**3.** From the left `1/x` tends to `-∞`, and the two-sided limit does not exist. Left of 0,
`1/x` is negative and grows without bound; right of 0 it is positive and grows without bound. The
two one-sided limits differ, so there is no limit, and Leonardo returns the two-sided call
unevaluated:

```scala mdoc:passthrough
lesson.show("limit(1/x, x, 0, -)", "limit(1/x, x, 0, +)", "limit(1/x, x, 0)")
```

</details>

## The limit laws

**Read:** CLP-1, [section 1.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_4.html).
Study it before going on.

**Key idea.**

- **The limit laws** (CLP-1, Theorem 1.4.3): when `lim f = F` and `lim g = G` exist, the limit
  of a sum, difference, constant multiple or product is the same combination of `F` and `G`, and
  the limit of `f/g` is `F/G` when `G ≠ 0`. Powers and roots follow (Theorem 1.4.9).
- So a polynomial, or a rational function defined at `a`, has its value as its limit:
  substitute (Theorem 1.4.11).
- When the denominator tends to 0 the quotient law does not apply. If the numerator tends to a
  number other than 0, the limit is infinite or does not exist (Example 1.4.8). If both tend to
  0, anything can happen (Example 1.4.7): cancel the common factor, or rationalise, since two
  functions that agree except at `a` have the same limit there (Theorem 1.4.13).
- **The squeeze theorem** (Theorem 1.4.18): a function trapped between two functions with the
  same limit has that limit too.
- The usual trap: `0/0` is not an answer, and not a number. It says that more work is needed.

**Worked example.** CLP-1 Examples 1.4.5 and 1.4.8. *Predict* the three limits at 1 from the
signs of the numerator and of the two factors `(x - 1)(x + 6)` of the denominator.

```scala mdoc:passthrough
lesson.show("limit(4*x^2 - 1, x, 3)", "limit((2*x - 3)/(x^2 + 5*x - 6), x, 2)",
            "limit((2*x - 3)/(x^2 + 5*x - 6), x, 1)",
            "limit((2*x - 3)/(x^2 + 5*x - 6), x, 1, -)", "limit((2*x - 3)/(x^2 + 5*x - 6), x, 1, +)")
```

At 3 and at 2 the laws apply, and substituting gives 35 and `1/8`. At 1 the denominator
vanishes but the numerator tends to `-1`. Just left of 1 the factor `x - 1` is a small negative
number, so the quotient is a large positive one; just right of 1 it is large and negative. The
two sides disagree, so there is no limit.

CLP-1 Example 1.4.12 is a genuine `0/0`. `r(1)` shows what substitution gives: Leonardo cannot
divide by zero, so it returns the quotient unevaluated. `simplify` does not cancel this common
factor, so the cancellation of the warm-up is yours to do; `limit` does not need it:

```scala mdoc:passthrough
lesson.show("r(x) := (x^3 - x^2)/(x - 1)", "r(1)", "simplify r(x)", "limit(r(x), x, 1)")
```

The limit is 1, the value of `x²` at 1. A square root in a `0/0`, from CLP-1 Example 1.4.17.
Leonardo has no `sqrt` function: write the root as a power, `(1 + x)^(1/2)`.

```scala mdoc:passthrough
lesson.show("limit(x/((1 + x)^(1/2) - 1), x, 0)")
```

Rationalising, as in the warm-up, turns the quotient into `√(1 + x) + 1`, which is 2 at 0.
Finally the squeeze, CLP-1 Example 1.4.19: `x²·sin(π/x)` lies between `-x²` and `x²`, and both
tend to 0.

```scala mdoc:passthrough
lesson.show("limit(x^2*sin(pi/x), x, 0)")
```

**Your turn.**

1. *By hand, then check.* Find `lim_{x→2} (x² + x - 6)/(x - 2)`. (CLP-1, section 1.4,
   exercise 17.)
2. *With the tool.* Find `lim_{x→-1} (√(x² + 8) - 3)/(x + 1)` with Leonardo, then confirm it by
   rationalising the numerator. (CLP-1, section 1.4, exercise 20.)
3. *Explain why.* Does `lim_{x→0} (3 + |x|/x)` exist? Why can the limit laws not answer it? (CLP-1,
   section 1.4, exercise 39.)

Exercises 1 and 3 need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
Exercise 2 opens with the function defined as `u`:

```scala mdoc:passthrough
lesson.prepare("u := ((x^2 + 8)^(1/2) - 3)/(x + 1)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The limit is 5. The numerator factors as `(x + 3)(x - 2)`, so the quotient is `x + 3` for
`x ≠ 2`, which is 5 at 2:

```scala mdoc:passthrough
lesson.show("limit((x^2 + x - 6)/(x - 2), x, 2)")
```

**2.** The limit is `-1/3`. Multiplying above and below by `√(x² + 8) + 3` turns the numerator
into `x² + 8 - 9 = (x + 1)(x - 1)`, and after cancelling `x + 1` the quotient is
`(x - 1)/(√(x² + 8) + 3)`, which is `-2/6` at `-1`. The rationalised form has no `0/0`, and
its limit agrees:

```scala mdoc:passthrough
lesson.show("limit(u, x, -1)", "limit((x - 1)/((x^2 + 8)^(1/2) + 3), x, -1)")
```

**3.** No: the one-sided limits are 2 and 4. For `x < 0`, `|x|/x = -1`; for `x > 0` it is 1. The
laws need the limit of every piece to exist, and `|x|/x` has none at 0:

```scala mdoc:passthrough
lesson.show("limit(3 + abs(x)/x, x, 0, -)", "limit(3 + abs(x)/x, x, 0, +)", "limit(3 + abs(x)/x, x, 0)")
```

</details>

## Where the habit fails

A table is the natural first look at a limit, and it can lie. Take `sin(π/x)` near 0, CLP-1
Example 1.3.5. Sampled at `x = 1/k`, it is `sin(kπ)`; sampled at `x = 2/(4k + 1)`, it is
`sin((4k + 1)π/2)`. Both sets of points close in on 0. *Predict* each row.

```scala mdoc:passthrough
lesson.show("tabulate(sin(k*pi), k, 1, 4)", "tabulate(sin((4*k + 1)*pi/2), k, 1, 4)",
            "limit(sin(pi/x), x, 0)")
```

The first row is all 0, the second all 1. Points chosen one way say the limit is 0, chosen
another way they say 1, and in fact there is none: between any point and 0, `sin(π/x)` runs
through every value from `-1` to 1 infinitely often. Leonardo declines the limit, and the call
comes back unevaluated. Multiplied by `x²`, the same
function was squeezed to 0 in the last cycle. A table is evidence; the laws and the squeeze are
the proof.

## Recall

Close this page and write down, without looking:

1. what `lim_{x→a} f(x) = L` means, and what `f(a)` has to do with it;
2. how one-sided limits decide whether a limit exists;
3. what to do with a limit of the form `0/0`, and with `(nonzero)/0`;
4. why a table of values cannot settle a limit.

<details markdown="1">
<summary>Compare with</summary>

1. `f(x)` gets as close to `L` as you like for every `x ≠ a` close enough to `a`. The value
   `f(a)` plays no part: it may differ from `L` or not exist.
2. The limit exists exactly when both one-sided limits exist and are equal.
3. `0/0`: cancel the common factor or rationalise, then use the laws on what is left.
   `(nonzero)/0`: the limit is infinite or does not exist, and the sign of the denominator on
   each side decides which.
4. It samples finitely many points, and different points can suggest different limits, as
   `sin(π/x)` shows.

</details>

## Mixed practice

1. Find `lim_{x→4} (x² - 4x)/(x² - 16)`.
2. Find `lim_{x→9} (√x - 3)/(x - 9)`.
3. For which constant `a` does `lim_{x→-2} (x² + ax + 3)/(x² + x - 2)` exist? What is the limit
   then?
4. `f(x)` is `x + 3` for `x ≤ 0` and `x² + 2` for `x > 0`. Find its one-sided limits at 0, its
   limit there, and `f(0)`.
5. A body is at `s(t) = √t` at time `t`. Find its average velocity from `t = 1` to `t = 9`, and
   its velocity at `t = 1` and at `t = 9`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The limit is `1/2`. Both numerator and denominator vanish at 4: the quotient is
`x(x - 4)/((x - 4)(x + 4)) = x/(x + 4)` for `x ≠ 4`, which is `4/8`. (CLP-1, section 1.4,
exercise 16.)

```scala mdoc:passthrough
lesson.show("limit((x^2 - 4*x)/(x^2 - 16), x, 4)")
```

**2.** The limit is `1/6`. `x - 9 = (√x - 3)(√x + 3)`, so the quotient is `1/(√x + 3)` for
`x ≠ 9`. (APEX, Example 1.3.17.)

```scala mdoc:passthrough
lesson.show("limit((x^(1/2) - 3)/(x - 9), x, 9)")
```

**3.** `a = 7/2`, and the limit is then `1/6`. The denominator `(x + 2)(x - 1)` vanishes at
`-2`, so the numerator must vanish there too, or the limit is infinite: `4 - 2a + 3 = 0`. Then
the numerator is `(x + 2)(x + 3/2)` and the quotient tends to `(-1/2)/(-3)`. `solve` binds `a`
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)), so the limit below uses
`a = 7/2`, and `unset a` frees it. (CLP-1, section 1.4, exercise 43.)

```scala mdoc:passthrough
lesson.show("solve(4 - 2*a + 3 = 0, a)", "limit((x^2 + a*x + 3)/(x^2 + x - 2), x, -2)", "unset a")
```

**4.** The left limit is 3, the right limit is 2, there is no limit, and `f(0) = 3`. Each
one-sided limit sees only one branch: `x + 3` from the left, `x² + 2` from the right. The value
`f(0)` comes from the first branch, and it changes none of the limits. (APEX, section 1.4,
exercise 13.)

```scala mdoc:passthrough
lesson.show("limit(x + 3, x, 0)", "limit(x^2 + 2, x, 0)")
```

**5.** The average velocity is `1/4`; the velocity is `1/2` at `t = 1` and `1/6` at `t = 9`.
The average is `(√9 - √1)/(9 - 1) = 2/8`. The velocities are the limits of
`(√(a + h) - √a)/h` as `h → 0`, which rationalise to `1/(√(a + h) + √a)`. `limit` prints them
in decimals, and its notes give the fractions. (CLP-1, section 1.2, exercise 8.)

```scala mdoc:passthrough
lesson.show("limit(((1 + h)^(1/2) - 1)/h, h, 0)", "limit(((9 + h)^(1/2) - 3)/h, h, 0)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 1.3](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_lim_func.html) (subsection
1.3.2), exercises 10 to 17, and at the end of
[section 1.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_4.html) (subsection 1.4.2),
exercises 6 to 44. APEX's exercises at the end of
[section 1.3](https://opentext.uleth.ca/apex-calculus/sec_limit_analytically.html) and of
[section 1.4](https://opentext.uleth.ca/apex-calculus/sec_limits_one_sided.html).

## Next

[CA 01B](../01b/) lets `x` grow without bound instead of approaching a point, and names the
functions whose limit is simply their value: the continuous ones.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)),
and is shared under the same licence. Its worked examples and some exercises take their
functions from the book: the tangent of section 1.1, Examples 1.3.4, 1.3.5 and 1.3.6, the infinite
limit after Definition 1.3.11, Examples 1.4.5, 1.4.8, 1.4.12, 1.4.17 and 1.4.19, exercises 7 and
8 of section 1.2, exercises 13 and 14 of section 1.3, and exercises 16, 17, 20, 39 and 43 of
section 1.4. Example 1.1.6, Example 1.3.17 and exercise 13 of section 1.4 come from Hartman et
al., *APEX Calculus* (CC BY-NC 4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)).
**Changes:** the computations are done with Leonardo; the jump of Example 1.3.6 is written with
`step`, which gives the function a different value at 2; the sampling of `sin(π/x)` at two
families of points is the course's own; and the prose is this course's own. No passage of
either book is reproduced. The warm-up is the course's own. The picture is the course's own, set
in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
