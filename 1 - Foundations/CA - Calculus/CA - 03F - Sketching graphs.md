---
title: "CA 03F - Sketching graphs"
permalink: /ca/03f/
nav_order: 13
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 03F - Sketching graphs

**Goal:** collect the facts a sketch of a graph needs (its domain, its asymptotes, where it rises
and falls, where it bends) and draw the graph from them.

**Before you start**

- **Prerequisites:** [CA 03E](../03e/) (critical points and the second derivative test),
  [CA 02E](../02e/) (higher derivatives), and [CA 01B](../01b/) (limits at infinity, continuity,
  `solve` on an inequality).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 3.6, Sketching Graphs](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_curve_sketch.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [3.3, Increasing and Decreasing Functions](https://opentext.uleth.ca/apex-calculus/sec_incr_decr.html),
  [3.4, Concavity and the Second Derivative](https://opentext.uleth.ca/apex-calculus/sec_concavity.html),
  and [3.5, Curve Sketching](https://opentext.uleth.ca/apex-calculus/sec_sketch.html).
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`domain` and `singularities`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#domain-analysis),
new in this lesson, with
[`solve` on inequalities](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--inequalities),
[`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits), and
[`stationary`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#optimization) from
[CA 03E](../03e/).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Where can the global maximum of a continuous function on `[a, b]` be? ([CA 03E](../03e/))
2. `x⁴` has a critical point at `0` where `f''(0) = 0`, so the second derivative test is silent.
   What decides, and what is `0`? ([CA 03E](../03e/))
3. Compute the limit of `(2x² + 1)/(x² - 3)` as `x → ∞`. ([CA 01B](../01b/))

<details markdown="1">
<summary>Answers</summary>

1. At a critical point, a singular point or an endpoint: list them all and compare the values of
   `f` there.
2. The sign of `f' = 4x³` on each side: negative before `0` and positive after, so `0` is a
   minimum.
3. `2`: divide the numerator and the denominator by `x²`, and only the ratio of the leading
   coefficients is left.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[CA 03E](../03e/) used the derivative to find a function's highest and lowest points. The same
facts, with a few limits, draw its portrait: where it is defined, where it runs off to infinity or
levels off, where it rises and falls, and where it bends. A sketch is not a plot of many points;
it is a handful of facts, each one certain, and a curve that obeys them all.

Think of drawing a mountain road you have never seen, from its road signs alone. One sign says
the road goes downhill, the next that it reaches the bottom of a valley, the next that it climbs,
the last that it levels off. Between two signs the road can do nothing the signs do not allow, so
the signs fix its shape. The sign of `f'` says uphill or downhill, the sign of `f''` which way the
road bends, and the limits where it levels off or drops into a gorge.

![Two panels. Left: a stick figure stands before four road signs on posts, reading down, lowest, up, and levels off, and says that it has never seen the road, only its signs. Right: the same four signs stand along a road that falls into a valley, climbs out of it and levels off under a dashed line; the figure says that the signs alone fix the shape of the road. The caption says that a sketch is a road drawn from its signs: the first derivative says up or down, the second which way the road bends, and the limits where it levels off; between the places where a sign changes, the road cannot surprise you.](CA%20-%2003F%20-%20Comic.svg)

The lesson has one cycle, **sketching graphs**. "Where the habit fails" then shows a zero of the
denominator that is no asymptote.

## Sketching graphs

**Read:** CLP-1,
[section 3.6](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_curve_sketch.html). Study it
before going on.

**Key idea.**

- The checklist (CLP-1, subsection 3.6.5): domain, intercepts, asymptotes and symmetry; then
  `f'`, for where `f` rises and falls and its local extrema; then `f''`, for where it is concave
  up or down.
- An **inflection point** is where `f''` changes sign (Definition 3.6.3). `f''(c) = 0` alone is
  not enough.
- In Leonardo: `domain(f, x)` and `singularities(f, x)` (the location of each pole above its
  order) for the domain and the vertical asymptotes; `limit` at `±inf` and one-sided limits for
  the asymptotes; `solve` on an inequality, with the derivative written out, for the signs.
- A picture: in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/),
  `plot (x^2 - 9)/(x^2 + 3) x -6 6` draws the graph. Draw your sketch first, then compare.
- The usual trap: a sign is decided between the zeros **and** the singular points. A rational
  function can change sign across a vertical asymptote.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-1's Example 3.6.9 sketches `g(x) = (x² - 9)/(x² + 3)`. It is even, so
the picture is symmetric. *Predict* the horizontal asymptote and the lowest point before you open
the block.

```scala mdoc:passthrough
lesson.show("g(x) := (x^2 - 9)/(x^2 + 3)", "limit(g, x, inf)", "limit(g, x, -inf)", "expand derive(g, x)",
            "solve(24*x/(x^2 + 3)^2 > 0, x)", "stationary(g, x)", "solve(derive(derive(g, x), x) = 0, x)",
            "unset x_1", "unset x_2", "g(1)")
```

The line `y = 1` is the asymptote at both ends. `g` falls until `0` and rises after it, with its
minimum `-3` at `0`. `g''` vanishes at `±1`, and since `g''` is `72(1 - x²)/(x² + 3)³` it
changes sign there: the inflection points are `(±1, -2)`.

CLP-1's Example 3.6.15, `h(x) = x/(x² - 4)`, has vertical asymptotes. The row `[-2, 2]` from
`singularities` holds the poles, and the row under it their orders:

```scala mdoc:passthrough
lesson.show("h := x/(x^2 - 4)", "domain(h, x)", "singularities(h, x)", "limit(h, x, 2, +)",
            "limit(h, x, 2, -)", "limit(h, x, inf)", "stationary(h, x)",
            "solve(derive(derive(h, x), x) = 0, x)", "unset x")
```

`h` jumps from `-∞` to `+∞` across `x = 2`, and the other way across `-2` by symmetry, since `h`
is odd. `stationary` answers `false`: there are provably no critical points, and `h` falls on
each piece of its domain. `h''` vanishes only at `0`, where the concavity changes: `(0, 0)` is
an inflection point.

**Your turn.**

1. *By hand, then check.* Find the local extrema and the inflection point of
   `x³ - 6x² + 9x - 54`. (CLP-1, Example 3.6.14.)
2. *With the tool.* For `m(x) = x⁴ - 4x³`, find where it rises and falls, its local extrema, where
   it is concave up or down, and its inflection points. (CLP-1, Example 3.6.13.) The link under
   the next block opens the REPL with `m` defined.
3. *Explain why.* If `f''(3) = 0`, is `x = 3` an inflection point? (CLP-1, exercises for
   § 3.6.3, exercise 3.)

```scala mdoc:passthrough
lesson.prepare("m(x) := x^4 - 4*x^3")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** A local maximum at `(1, -50)`, a local minimum at `(3, -54)`, and an inflection point at
`(2, -52)`. `f' = 3(x - 1)(x - 3)` and `f'' = 6x - 12`, which changes sign at `2`:

```scala mdoc:passthrough
lesson.show("p(x) := x^3 - 6*x^2 + 9*x - 54", "stationary(p, x)", "solve(derive(derive(p, x), x) = 0, x)",
            "unset x", "p(1)", "p(3)", "p(2)")
```

**2.** `m` falls until `3` and rises after it, with a local minimum at `(3, -27)`; it is concave
up before `0` and after `2`, concave down between, with inflection points at `(0, 0)` and
`(2, -16)`. `m' = 4x²(x - 3)` has the sign of `x - 3`, since `4x² ≥ 0`: the flat point at `0` is
no extremum, and `stationary` leaves it undecided because `m''(0) = 0`. `m'' = 12x(x - 2)`:

```scala mdoc:passthrough
lesson.show("stationary(m, x)", "solve(derive(derive(m, x), x) = 0, x)", "unset x_1", "unset x_2",
            "solve(12*x*(x - 2) > 0, x)", "solve(12*x*(x - 2) < 0, x)", "m(2)", "m(3)")
```

**3.** Not necessarily: an inflection point needs a change of concavity, and `f''(3) = 0` does
not give one. `(x - 3)⁴` has `f''(3) = 0`, but `f'' = 12(x - 3)²` is positive on both sides, so
the graph is concave up throughout and `3` is a minimum:

```scala mdoc:passthrough
lesson.show("stationary((x - 3)^4, x)", "solve(12*(x - 3)^2 > 0, x)")
```

</details>

## Where the habit fails

The habit is to read the vertical asymptotes off the denominator: where it is zero, the graph
shoots off to infinity. `r(x) = (x² - 4)/(x - 2)` has a zero denominator at `2`. *Predict* what
the graph does there.

```scala mdoc:passthrough
lesson.show("r(x) := (x^2 - 4)/(x - 2)", "domain(r, x)", "singularities(r, x)", "limit(r, x, 2)", "r(2)",
            "singularities((x^2 - 4)/(x - 2)^2, x)", "limit((x^2 - 4)/(x - 2)^2, x, 2, +)")
```

`2` is outside the domain, and `r(2)` comes back as written, a `0/0`
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). But `singularities` gives `2` the
order `0`: the factor `x - 2` cancels, and no pole is left. The limit is `4`, so the graph is the
line `y = x + 2` with a hole at `(2, 4)`, and no asymptote. With `(x - 2)²` downstairs one factor
survives the cancellation, the order is `1`, and the graph does shoot up to `+∞`.

Before calling a zero of the denominator an asymptote, cancel the common factors, or take the
limit there.

## Recall

Close this page and write down, without looking:

1. the checklist for a sketch;
2. what an inflection point is, and why `f''(c) = 0` is not enough;
3. where the sign of `f'` or `f''` can change, and when a zero of the denominator is a vertical
   asymptote.

<details markdown="1">
<summary>Compare with</summary>

1. Domain, intercepts, asymptotes, symmetry; the sign of `f'`, for where `f` rises and falls and
   its local extrema; the sign of `f''`, for where it is concave up or down.
2. A point where `f''` changes sign. `f''(c) = 0` without a change of sign, as for `(x - 3)⁴` at
   `3`, is no inflection point.
3. Only at its zeros and at the singular points, vertical asymptotes included. A zero of the
   denominator is an asymptote only if the function goes to infinity there: cancel the common
   factors first, or take the limit.

</details>

## Mixed practice

1. Find the asymptotes of `x(2x + 1)(x - 7)/(3x³ - 81)`. (CLP-1, exercises for § 3.6.1,
   exercise 4.)
2. From [CA 03E](../03e/): find the global extrema of `x/(x² + 1)` on `[0, 3]`.
3. Where is `e^(-x²)` concave up, where concave down, and where are its inflection points?
4. `1/x` has the derivative `-1/x²`, negative wherever it is defined, and yet `1/(-1) < 1/1`. Is
   `1/x` a decreasing function?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The horizontal asymptote is `y = 2/3`, the ratio of the leading coefficients, and the
vertical one is `x = 3`, the one real root of `3x³ - 81`; the numerator is `-84` there, not
zero. `singularities` finds a single pole, at `3`, of order 1:

```scala mdoc:passthrough
lesson.show("fr := x*(2*x + 1)*(x - 7)/(3*x^3 - 81)", "limit(fr, x, inf)", "singularities(fr, x)",
            "solve(3*x^3 - 81 = 0, x)", "unset x")
```

**2.** The global maximum is `1/2`, at `x = 1`, and the global minimum `0`, at `x = 0`. The
critical points are `±1`, which `stationary` gives in decimals; only `1` lies in `[0, 3]`, and the
values at `0`, `1` and the endpoint `3` are `0`, `1/2` and `3/10`:

```scala mdoc:passthrough
lesson.show("u(x) := x/(x^2 + 1)", "stationary(u, x)", "u(0)", "u(1)", "u(3)")
```

**3.** Concave down for `-√2/2 < x < √2/2`, concave up outside, with inflection points at
`x = ±√2/2 ≈ ±0.70711`. The second derivative is `(4x² - 2)e^(-x²)`, and `e^(-x²) > 0`, so it has
the sign of `4x² - 2`. `solve` gives its zeros in decimals, and the interval where it is negative
exactly:

```scala mdoc:passthrough
lesson.show("solve(derive(derive(exp(-x^2), x), x) = 0, x)", "unset x_1", "unset x_2",
            "solve(4*x^2 - 2 < 0, x)")
```

**4.** On each piece of its domain, yes; across `0`, no. A negative derivative makes a function
decreasing on an interval, and the domain of `1/x` is two intervals with the vertical asymptote
`x = 0` between them. The graph falls on each piece, and jumps from `-∞` up to `+∞` across `0`:

```scala mdoc:passthrough
lesson.show("k(x) := 1/x", "derive(1/x, x)", "solve(-1/x^2 < 0, x)", "k(-1)", "k(1)",
            "limit(1/x, x, 0, -)", "limit(1/x, x, 0, +)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 3.6](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_curve_sketch.html) (subsection
3.6.7). APEX's exercises of
[section 3.5](https://opentext.uleth.ca/apex-calculus/sec_sketch.html) add more sketches.

## Next

[CA 04A](../04a/) runs differentiation backwards: antiderivatives, and the definite integral as
the limit of Riemann sums.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples 3.6.9,
3.6.13, 3.6.14 and 3.6.15, and exercises 4 for § 3.6.1 and 3 for § 3.6.3. Hartman et al.,
*APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)) is cited as an
alternative reading. **Changes:** the computations are done with Leonardo, and the prose is this
course's own; no passage of either book is reproduced. The warm-up, "Where the habit fails", and
mixed practice 2 to 4 are the course's own. The picture is the course's own, set in Comic Neue
(SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
