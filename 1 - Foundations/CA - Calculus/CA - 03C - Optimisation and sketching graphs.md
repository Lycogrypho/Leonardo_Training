---
title: "CA 03C - Optimisation and sketching graphs"
permalink: /ca/03c/
nav_order: 8
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 03C - Optimisation and sketching graphs

**Goal:** find and classify the extreme values of a function, global ones on an interval
included, solve applied optimisation problems, and collect the facts a sketch of a graph needs.

**Before you start**

- **Prerequisites:** [CA 03B](../03b/) (Taylor polynomials), [CA 02C](../02c/) (higher
  derivatives), and [CA 01B](../01b/) (limits at infinity, continuity, `solve` on an
  inequality).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 3.5, Optimisation](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_optimise.html),
  and [section 3.6, Sketching Graphs](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_curve_sketch.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [3.1, Extreme Values](https://opentext.uleth.ca/apex-calculus/sec_extreme_values.html),
  [3.3, Increasing and Decreasing Functions](https://opentext.uleth.ca/apex-calculus/sec_incr_decr.html),
  [3.4, Concavity and the Second Derivative](https://opentext.uleth.ca/apex-calculus/sec_concavity.html),
  [3.5, Curve Sketching](https://opentext.uleth.ca/apex-calculus/sec_sketch.html), and
  [4.3, Optimization](https://opentext.uleth.ca/apex-calculus/sec_optimization.html).
- **Time:** three sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`stationary` and `minimize`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#optimization),
and [`domain` and `singularities`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#domain-analysis),
new in this lesson, with
[`solve` on inequalities](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--inequalities)
and [`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Write the Maclaurin polynomial of order 2 of `cos x`.
2. Compute the limit of `(1 - cos x)/x²` as `x → 0`.
3. Solve `x² - 4 > 0`.

<details markdown="1">
<summary>Answers</summary>

1. `1 - x²/2`: the value at `0` is `1`, the slope `0`, and the second derivative `-1`.
2. `1/2`: `1 - cos x` starts with `x²/2`, or apply l'Hôpital's rule twice.
3. `x < -2` or `x > 2`: the parabola is positive outside its roots `±2`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

The largest area a fence can enclose, the cheapest box, the shortest path: optimisation is the
application of the derivative that pays its way in every field. The same tools also draw a
function's portrait: where it rises and falls, where it bends, where it runs off to infinity.
This lesson does both, with the derivative's sign as the common thread.

Think of a hiker on a fenced plot of hilly land, in fog so thick that she sees only the ground
under her boots. She cannot see the summit, but she can feel the slope. Where the ground is flat,
she may stand on a top, in a hollow, or on a ledge where the path goes on climbing. At the fence
the ground need not be flat at all, and yet the highest point of her plot may be right there. To
find the highest and lowest points she lists every flat spot, every sharp kink, and both fences,
and compares their heights.

![Two panels. Left: a hiker in thick fog stands on a flat spot of a hilly path inside a fenced plot and says that flat ground can be a top, a hollow, or just a ledge. Right: the same hiker stands at the fence, where the path is still climbing, and says that the highest point of the plot is at the fence.](CA%20-%2003C%20-%20Comic.svg)

The lesson has three cycles: **local and global extrema**, **optimisation problems**, then
**sketching graphs**.

## Local and global extrema

**Read:** CLP-1, [section 3.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_optimise.html),
subsections 3.5.1 and 3.5.2. Study them before going on.

**Key idea.**

- At an interior local maximum or minimum where `f'` exists, `f' = 0` (CLP-1, Theorem 3.5.4).
  Points with `f'(c) = 0` are **critical points**; points where `f'(c)` does not exist are
  **singular points** (Definition 3.5.6).
- **Second derivative test:** at a critical point, `f'' < 0` gives a local maximum and `f'' > 0`
  a local minimum (Theorem 3.5.5).
- **Global extrema on `[a, b]`:** a continuous `f` has both, and they sit at critical points,
  singular points or the endpoints, so compare `f` at all of them (Corollary 3.5.13).
- `stationary(f, x)` lists the points where `f' = 0` and classifies each in a note by the
  second derivative test. It binds nothing, and it gives irrational points in decimals;
  `solve(derive(f, x) = 0, x)` gives them exactly, and binds them
  ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)).
- The usual trap: `f'(c) = 0` does not make `c` an extremum (`x³` at `0`), and an extremum need
  not have `f' = 0` (an endpoint, or `|x|` at `0`).

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-1's Example 3.5.8 asks for the global extrema of `f(x) = x³ - 6x` on `[-2, 3]`. *Predict*
which candidate wins each title. `stationary` finds and classifies the critical points; `solve`
finds them exactly. `f` is a function, so `f(3)` is its value at each candidate
([CA 02A](../02a/)):

```scala mdoc:passthrough
lesson.show("f(x) := x^3 - 6*x", "stationary(f, x)", "solve(derive(f, x) = 0, x)", "unset x_1", "unset x_2",
            "f(-2)", "f(2^(1/2))", "f(-2^(1/2))", "f(3)")
```

The candidates are the endpoints `-2` and `3` and the critical points `±√2`. The global maximum
is `9`, at the endpoint `3`, where `f'` is not zero; the global minimum is `-4√2 ≈ -5.66`, at
`√2`.

CLP-1's Example 3.5.9: `x³` has a critical point at `0` that is neither a maximum nor a minimum.
`f''(0) = 0`, and the test is silent:

```scala mdoc:passthrough
lesson.show("stationary(x^3, x)")
```

**Your turn.**

1. *By hand, then check.* Find the global extrema of `x² + 6x - 10` on `[-5, 5]`. (CLP-1,
   exercises for § 3.5.2, exercise 4.)
2. *With the tool.* Find the global extrema of `x⁵ - 5x + 2` on `[-2, 0]`. (CLP-1, exercises for
   § 3.5.3, exercise 1.) The link under the next block opens the REPL with the function `f1`
   defined.
3. *Explain why.* `|x|` has its global minimum at `0`. Why does `stationary` not find it, and what
   kind of point is `0`? (CLP-1, Example 3.5.10.)

```scala mdoc:passthrough
lesson.prepare("f1(x) := x^5 - 5*x + 2")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The global minimum is `-19`, at `x = -3`, and the global maximum `45`, at `x = 5`. The
only critical point is `-3`, from `2x + 6 = 0`; the values at `-5`, `-3` and `5` are `-15`,
`-19` and `45`:

```scala mdoc:passthrough
lesson.show("q(x) := x^2 + 6*x - 10", "stationary(q, x)", "q(-5)", "q(-3)", "q(5)")
```

**2.** The global maximum is `6`, at `x = -1`, and the global minimum `-20`, at `x = -2`. Of the
critical points `±1`, only `-1` lies in `[-2, 0]`; compare it with the endpoints:

```scala mdoc:passthrough
lesson.show("stationary(f1, x)", "f1(-2)", "f1(-1)", "f1(0)")
```

**3.** Because `0` is a singular point, not a critical point: `|x|` has a corner there, and its
derivative, `x/|x|`, is `-1` on the left, `1` on the right, and undefined at `0`. `stationary`
looks only for `f' = 0`, so it finds nothing and leaves the call as written
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). Singular points have to be
listed by hand:

```scala mdoc:passthrough
lesson.show("stationary(abs(x), x)", "derive(abs(x), x)")
```

</details>

## Optimisation problems

**Read:** CLP-1, [section 3.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_optimise.html),
subsection 3.5.3. Study it before going on.

**Key idea.**

- The steps: draw the situation, name the quantities, write the one to optimise, use the
  constraint to leave it in **one** variable, find the domain, then compare the candidates.
- The modelling is yours; Leonardo does the last step, and checks it.
- A domain that is not closed and bounded needs an argument of its own: for a function that grows
  without bound at both ends of its domain, a global minimum sits at a critical or singular point
  (CLP-1, Theorem 3.5.17).
- `minimize(f, [[x]], [[x0]], newton)` searches numerically from `x0` and returns a **local**
  minimiser, only when it can certify it; with bounds,
  `minimize(f, [[x]], [[x0]], lo, hi, pbfgs)` searches inside `[lo, hi]`.
- The usual trap: forgetting the domain. A critical point outside it is no answer, and an
  endpoint inside it may be.

**Worked example.** CLP-1's Example 3.5.16: squares of side `x` are cut from the corners of a
6 × 9 inch sheet, and the sides folded up into an open box. Its volume is
`x(6 - 2x)(9 - 2x)`, on `0 ≤ x ≤ 3`. *Predict* which of the two critical points is the answer.

```scala mdoc:passthrough
lesson.show("W(x) := x*(6 - 2*x)*(9 - 2*x)", "expand W", "stationary(W, x)", "solve(derive(W, x) = 0, x)",
            "unset x_1", "unset x_2", "W(5/2 - 7^(1/2)/2)")
```

Only `(5 - √7)/2 ≈ 1.18` lies in `[0, 3]`, and the volume is zero at both endpoints, so the best
box has corners of `1.18` inches and holds `10 + 7√7 ≈ 28.5` cubic inches. The other critical
point, `3.82`, would need more sheet than there is.

CLP-1's Example 3.5.25: a rod is carried horizontally round the corner from a corridor 3 m wide
into one 2 m wide. Touching the corner at angle `θ`, it spans `3/sin θ + 2/cos θ`, and the
longest rod that fits is the minimum of that length. The equation `ℓ'(θ) = 0` is awkward, so
`minimize` searches from `θ = 0.7`, and CLP's closed form checks it:

```scala mdoc:passthrough
lesson.show("ell(th) := 3/sin(th) + 2/cos(th)", "minimize(ell, [[th]], [[7/10]], newton)", "ell(0.85277)",
            "(2^(2/3) + 3^(2/3))^(3/2)")
```

`minimize` answers with a column, in decimals, and `ell(0.85277)` reads the length there. A rod
of about 7.02 m is the longest that goes round the corner.

**Your turn.**

1. *By hand, then check.* CLP-1's Example 3.5.15 leaves an open box with a square base of side
   `b` and a volume of `V(b) = 18b - (3/2)b³`, for `0 ≤ b ≤ √12`. Find the largest volume.
2. *With the tool.* A soda can holds 355 cm³. Which radius uses the least metal, and how tall is
   that can? (APEX, section 4.3, exercise 9.) Work it in the
   [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
3. *Explain why.* CLP-1's Example 3.5.18 finds the point of the line `y = 6 - 3x` closest to
   `(7, 5)` by minimising the **squared** distance `10(x² - 2x + 5)`. Why does that give the same
   point as minimising the distance itself?

<details markdown="1">
<summary>Solutions</summary>

**1.** The largest volume is `24` m³, at `b = 2`. `V'(b) = 18 - (9/2)b²` is zero at `b = ±2`; only
`2` is in the domain, and `V(0) = 0` and `V(√12) = 0` at the endpoints:

```scala mdoc:passthrough
lesson.show("V(b) := 18*b - 3/2*b^3", "stationary(V, b)", "V(2)")
```

**2.** The radius is about 3.84 cm and the height about 7.67 cm, exactly twice the radius. With
radius `r`, the height is `355/(πr²)`, so the metal is `S = 2πr² + 710/r`, which grows without
bound as `r → 0` and as `r → ∞`. Its one critical point is then the global minimum (Theorem
3.5.17). `solve` finds it in decimals and binds it to `r`, and the height there equals `2r`.
Real cans, about 12 cm tall, are not shaped to save metal:

```scala mdoc:passthrough
lesson.show("S(r) := 2*pi*r^2 + 710/r", "solve(derive(S, r) = 0, r)", "2*r", "355/(pi*r^2) == 2*r",
            "unset r")
```

**3.** Because the square root is increasing: for distances, which are never negative,
`ℓ₁ < ℓ₂` exactly when `ℓ₁² < ℓ₂²`, so the two functions are smallest at the same `x`. The
square has no root in it, so its derivative is simpler. The closest point is `(1, 3)`, at
distance `2√10`:

```scala mdoc:passthrough
lesson.show("L2(x) := 10*(x^2 - 2*x + 5)", "stationary(L2, x)", "L2(1)^(1/2)")
```

</details>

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

**Worked example.** CLP-1's Example 3.6.9 sketches `g(x) = (x² - 9)/(x² + 3)`. It is even, so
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

The second derivative test is quick, and it is easy to read its silence as "neither". At a
critical point where `f'' = 0` it says nothing at all. `x⁴`, `-x⁴` and `x³` all have
`f'(0) = f''(0) = 0`. *Predict* what each has at `0`.

```scala mdoc:passthrough
lesson.show("stationary(x^4, x)", "stationary(-x^4, x)")
```

`stationary` cannot decide either. The sign of `f'` on each side can: tabulated from `-2` to
`2`, the derivatives `4x³`, `-4x³` and `3x²` show a minimum (falling, then rising), a maximum
(rising, then falling), and neither (rising on both sides):

```scala mdoc:passthrough
lesson.show("tabulate(4*j^3, j, -2, 2)", "tabulate(-4*j^3, j, -2, 2)", "tabulate(3*j^2, j, -2, 2)")
```

When the second derivative is zero, go back to the first: where `f'` changes from negative to
positive there is a minimum, from positive to negative a maximum, and with no change, neither.

## Recall

Close this page and write down, without looking:

1. where the global extrema of a continuous function on `[a, b]` can be;
2. the second derivative test, and what to do when it is silent;
3. the steps of an optimisation problem;
4. the checklist for a sketch, and what an inflection point is.

<details markdown="1">
<summary>Compare with</summary>

1. At critical points (`f' = 0`), singular points (`f'` undefined) or the endpoints; compare the
   values of `f` at all of them.
2. At a critical point, `f'' < 0` gives a local maximum and `f'' > 0` a local minimum. When
   `f'' = 0`, look at the sign of `f'` on each side.
3. Draw, name, write the quantity to optimise in one variable using the constraint, find the
   domain, compare the candidates.
4. Domain, intercepts, asymptotes, symmetry; the sign of `f'`; the sign of `f''`. An inflection
   point is where `f''` changes sign.

</details>

## Mixed practice

1. Find the local maximum and the local minimum of `x³ - 12x + 4`, with their values. (CLP-1,
   exercises for § 3.5.3, exercise 4.)
2. 100 ft of fence enclose a rectangle along a stream, which needs no fence. Which rectangle has
   the largest area? (APEX, Example 4.3.4.)
3. Find the asymptotes of `x(2x + 1)(x - 7)/(3x³ - 81)`. (CLP-1, exercises for § 3.6.1,
   exercise 4.)
4. From [CA 03B](../03b/): `eˣ - x` has a critical point at `0`. Classify it with its Taylor
   polynomial of order 2.
5. Check the worked example of the first cycle with `minimize`: the global minimum of
   `x³ - 6x` on `[-2, 3]`, and its global maximum as the minimum of `6x - x³`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** A local maximum `20` at `x = -2`, and a local minimum `-12` at `x = 2`, from
`3x² - 12 = 0`:

```scala mdoc:passthrough
lesson.show("c(x) := x^3 - 12*x + 4", "stationary(c, x)", "c(-2)", "c(2)")
```

**2.** The side along the stream is 50 ft and the other two 25 ft, for 1250 ft². With `x` the
side along the stream, the other two are `(100 - x)/2`, and the area is `50x - x²/2` on
`[0, 100]`, zero at both ends:

```scala mdoc:passthrough
lesson.show("stationary(50*x - x^2/2, x)")
```

**3.** The horizontal asymptote is `y = 2/3`, the ratio of the leading coefficients, and the
vertical one is `x = 3`, the one real root of `3x³ - 81`; the numerator is `-84` there, not
zero. `singularities` finds a single pole, at `3`, of order 1:

```scala mdoc:passthrough
lesson.show("fr := x*(2*x + 1)*(x - 7)/(3*x^3 - 81)", "limit(fr, x, inf)", "singularities(fr, x)",
            "solve(3*x^3 - 81 = 0, x)", "unset x")
```

**4.** A local minimum. Near `0`, `eˣ - x ≈ 1 + x²/2`, which is smallest at `0`. `stationary`
leaves this function as written, so `solve` finds the critical point and the Taylor polynomial
classifies it:

```scala mdoc:passthrough
lesson.show("stationary(exp(x) - x, x)", "solve(exp(x) - 1 = 0, x)", "unset x",
            "maclaurin(exp(x) - x, x, 2)")
```

**5.** The minimum is at `√2 ≈ 1.41421` and the maximum at the endpoint `3`, as the worked example
found. `minimize` searches locally, so each search starts near its answer. Both answers come in
decimals, and their notes say so: no exact method answers a numerical search.

```scala mdoc:passthrough
lesson.show("minimize(x^3 - 6*x, [[x]], [[1]], -2, 3, pbfgs)", "minimize(6*x - x^3, [[x]], [[2]], -2, 3, pbfgs)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 3.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_optimise.html) (subsection
3.5.4) and of
[section 3.6](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_curve_sketch.html) (subsection
3.6.7). APEX's exercises of
[section 4.3](https://opentext.uleth.ca/apex-calculus/sec_optimization.html) add more
optimisation problems.

## Next

[CA 04A](../04a/) runs differentiation backwards: antiderivatives, and the definite integral as
the limit of Riemann sums.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples 3.5.8,
3.5.9, 3.5.10, 3.5.15, 3.5.16, 3.5.18, 3.5.25, 3.6.9, 3.6.13, 3.6.14 and 3.6.15; exercise 4 for
§ 3.5.2; exercises 1 and 4 for § 3.5.3; and exercises 4 for § 3.6.1 and 3 for § 3.6.3. Two
exercises take their data from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)): Example 4.3.4 and
exercise 9 of section 4.3. **Changes:** the computations are done with Leonardo; Example 3.5.15
starts from its volume function; Example 3.5.25 is solved numerically and checked against CLP's
closed form; and the prose is this course's own. No passage of either book is reproduced. The
warm-up, "Where the habit fails", and mixed practice 4 and 5 are the course's own. The picture is
the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.8.3.*
