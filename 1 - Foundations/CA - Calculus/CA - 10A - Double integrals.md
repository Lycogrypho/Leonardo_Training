---
title: "CA 10A - Double integrals"
permalink: /ca/10a/
nav_order: 30
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 10A - Double integrals

**Goal:** after this lesson you can write a double integral over a plane region as an iterated
integral, in either order or in polar coordinates, and compute it with Leonardo.

**Before you start**

- **Prerequisites:** [CA 04B](../04b/) (the antiderivative at both ends, against the numeric
  definite integral), [CA 05A](../05a/) (areas between curves) and [CA 09A](../09a/) (partial
  derivatives).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus*,
  [section 3.1, Double integrals](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_2d_integrals.html),
  subsections 3.1.1 to 3.1.4 and 3.1.6;
  [section 3.2, Double integrals in polar coordinates](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_polars.html),
  subsections 3.2.1 to 3.2.3.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [14.1](https://opentext.uleth.ca/apex-calculus/sec_iterated_integrals.html) and
  [14.2](https://opentext.uleth.ca/apex-calculus/sec_double_int_volume.html) (iterated integrals,
  the order of integration, volume) and
  [14.3](https://opentext.uleth.ca/apex-calculus/sec_double_int_polar.html) (polar coordinates).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:** the indefinite
[`integral(f, y)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration)
for an inner antiderivative, the outer variable kept as a parameter; the definite
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration) for the
last single integral, and nested inside itself where it answers; and
[`abs`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#mathematical-functions) for an
inner integral that leaves `|x|`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Find and classify the critical point of `f = x² + xy + y² - 3x`.
2. Compute `∫₀¹ (1 - x)² dx` from an antiderivative.
3. Find the area between `y = x²` and `y = x + 2`.

<details markdown="1">
<summary>Answers</summary>

1. `(2, -1)`, a local minimum. `f_x = 2x + y - 3` and `f_y = x + 2y` vanish together only there.
   The Hessian `[[2, 1], [1, 2]]` has determinant 3 and `f_xx = 2 > 0` ([CA 09C](../09c/)).
2. `1/3`. An antiderivative is `-(1 - x)³/3`, which is `0` at 1 and `-1/3` at 0
   ([CA 04B](../04b/)).
3. `9/2`. The curves meet at `x = -1` and `x = 2`, and `∫₋₁² (x + 2 - x²) dx = 9/2`
   ([CA 05A](../05a/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How do you add up a function over a region of the plane? A definite integral adds up a function
along an interval. A *double integral* adds it up over a region: a mass from a density, a volume
from a height. In [CA 10B](../10b/) it also gives an average, a centre of mass and the area of a
curved surface. The book computes each one as two ordinary integrals, one inside the other. The
skill lies in describing the region so that both integrals are easy.

Think of the region as a loaf of bread, and of the integral as its weight. You may slice the loaf
across or along. The slices differ, but the loaf weighs the same. That is the freedom to choose
the order of integration. A round cake is better cut into rings and wedges, and then the pieces
are no longer alike. A piece far from the centre is bigger than a piece near it, by a factor
equal to its distance `r`. That factor is the `r` in `r dr dθ`.

![Two panels. Left: a baker with a knife stands by a loaf on a board, its slices cut across, and says that whether you slice it across or along, the loaf weighs the same. Right: a round cake drawn from above on a board, cut by rings and radial lines into pieces; a shaded piece near the rim is much bigger than a shaded piece near the centre. A child says the middle pieces are tiny, and the baker answers that every piece is r dr dθ, so far out a piece is bigger.](CA%20-%2010A%20-%20Comic.svg)

The lesson has two cycles. The first covers iterated integrals and the order of integration. The
second covers polar coordinates.

## Iterated integrals and the order of integration

**Read:** CLP-3,
[section 3.1](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_2d_integrals.html),
subsections 3.1.1 to 3.1.4. Study them before going on.

**Key idea.**

- Over `R = {a ≤ x ≤ b, B(x) ≤ y ≤ T(x)}`, the double integral is `∫ₐᵇ (∫ f dy) dx`, with the
  inner integral running from `B(x)` to `T(x)`. The inner integral adds `f` along the vertical
  slice at `x`. Horizontal slices swap the roles of `x` and `y` (CLP-3, Definitions 3.1.1 and
  3.1.2).
- For a continuous `f` both orders give the same number (Fubini, CLP-3, Theorem 3.1.20).
  Choosing the order means choosing the easier inner integral, or the simpler description of
  the region.
- In Leonardo, work as the book does. Do the inner integral by hand: `integral(f, y)` gives its
  antiderivative, or `derive` checks it. Put in the limits `B(x)` and `T(x)` by hand. Then
  `integral(g, x, a, b)` does the last single integral. The nested form
  `integral(integral(f, y, B, T), x, a, b)` answers some iterated integrals and leaves others
  unevaluated.
- The last integral comes out exact or as a decimal. Compare a decimal with the value of your
  own antiderivative at the limits.
- The usual trap is the direction of dependence. The limits of the inner integral may depend on
  the outer variable, never the other way round.

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Does the order of the slices matter? CLP-3, Example 3.1.5, integrates `f = y` over the triangle
with vertices `(0, 0)`, `(1, 0)` and `(0, 1)`. In vertical slices, `0 ≤ y ≤ 1 - x` for
`0 ≤ x ≤ 1`. In horizontal slices, `0 ≤ x ≤ 1 - y` for `0 ≤ y ≤ 1`. *Predict* whether the two
orders agree, and to how many digits.

```scala mdoc:passthrough
lesson.show("integral(integral(y, y, 0, 1 - x), x, 0, 1)",
            "integral(integral(y, x, 0, 1 - y), y, 0, 1)")
```

Both orders give `1/6`, exactly. The book's way, one antiderivative at a time, is the method of
this lesson, and Leonardo checks each step. The inner antiderivative is `y²/2`. From `0` to
`1 - x` it gives `(1 - x)²/2`. The outer antiderivative is `G = -(1 - x)³/6`, and
`G(1) - G(0) = 0 - (-1/6) = 1/6`:

```scala mdoc:passthrough
lesson.show("integral(y, y)", "integral((1 - x)^2/2, x)", "integral((1 - x)^2/2, x, 0, 1)")
```

The order can decide whether the book's method works at all. CLP-3, Example 3.1.17, integrates
`sin(x)/x` over the triangle `0 ≤ y ≤ x ≤ 1`, posed with `x` inside. *Predict* which order
Leonardo can do.

```scala mdoc:passthrough
lesson.show("integral(integral(sin(x)/x, x, y, 1), y, 0, 1)", "integral(sin(x)/x, x)",
            "integral(integral(sin(x)/x, y, 0, x), x, 0, 1)")
```

With `x` inside, Leonardo answers with a decimal and a note. The antiderivative is `Si(x)`, the
sine integral, which is not elementary, so there is no exact value to give. With `y` inside,
Leonardo declines and says why ([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). At
`x = 0` the integrand `sin(x)/x` is undefined, although its limit there is 1. So is the reversed
order hopeless? No: by hand it is easy. The integrand does not depend on `y`, so the inner
integral is `x · sin(x)/x = sin(x)`. What is left is one ordinary integral:

```scala mdoc:passthrough
lesson.show("integral(sin(x), x, 0, 1)", "1 - cos(1)")
```

The answer is `1 - cos(1)`.

**Your turn.**

1. *By hand, then check.* Integrate `f = xy + eʸ` over the rectangle `3 ≤ x ≤ 4`, `1 ≤ y ≤ 2`.
   (APEX, Example 14.2.6.)
2. *With the tool.* Integrate `g = 3xy - x² - y² + 6` over the triangle bounded by `x = 0`,
   `y = 0` and `x/2 + y = 1`, in both orders. Which fraction is it? (APEX, Example 14.2.8.)
3. *Explain why.* `∫₀³ ∫ e^(-x²) dx dy`, with `x` running from `y` to 3, cannot be done by hand in
   this order. Reverse the order and do it. (APEX, Example 14.2.17.)

The link below opens the REPL with the three integrands defined as `f`, `g` and `k`:

```scala mdoc:passthrough
lesson.prepare("f := x*y + exp(y)", "g := 3*x*y - x^2 - y^2 + 6", "k := exp(-x^2)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The integral is `21/4 + e² - e ≈ 9.92`. The inner integral in `y` from 1 to 2 gives
`3x/2 + e² - e`. Its integral in `x` from 3 to 4 adds `(3/2)·(7/2)` to `e² - e`:

```scala mdoc:passthrough
lesson.show("integral(integral(f, y, 1, 2), x, 3, 4)", "21/4 + exp(2) - exp(1)")
```

**2.** Both orders give `17/3`. In vertical slices `0 ≤ y ≤ 1 - x/2` for `0 ≤ x ≤ 2`. In
horizontal slices `0 ≤ x ≤ 2 - 2y` for `0 ≤ y ≤ 1`, from solving `x/2 + y = 1` for `x`:

```scala mdoc:passthrough
lesson.show("integral(integral(g, y, 0, 1 - x/2), x, 0, 2)",
            "integral(integral(g, x, 0, 2 - 2*y), y, 0, 1)")
```

**3.** The value is `(1 - e⁻⁹)/2 ≈ 0.5`. As posed, the inner integral needs an antiderivative of
`e^(-x²)`, and the only one is the error function. The region is the triangle
`0 ≤ y ≤ x ≤ 3`, so in the other order `y` runs from 0 to `x`. The integrand does not depend on
`y`, so its antiderivative in `y` is `e^(-x²)·y`. The inner integral is then `x·e^(-x²)`. Its
antiderivative `-e^(-x²)/2` is elementary, and from 0 to 3 it gives `(1 - e⁻⁹)/2`. Leonardo gives
the same antiderivatives, with the error function in decimals and a note. The nested integral in
the reversed order agrees:

```scala mdoc:passthrough
lesson.show("integral(exp(-x^2), x)", "integral(k, y)", "integral(x*exp(-x^2), x)",
            "integral(integral(k, y, 0, x), x, 0, 3)", "(1 - exp(-9))/2")
```

</details>

## Polar coordinates

**Read:** CLP-3,
[section 3.2](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_polars.html), subsections
3.2.1 to 3.2.3. Study them before going on.

**Key idea.**

- With `x = r cos θ` and `y = r sin θ`, the small piece between radii `r` and `r + dr` and angles
  `θ` and `θ + dθ` has area about `r dr dθ`. So `dA = r dr dθ`.
- A region between the rays `θ = a`, `θ = b` and the curves `r = B(θ)`, `r = T(θ)` gives
  `∫ₐᵇ ∫ f(r cos θ, r sin θ) r dr dθ`, with `r` from `B(θ)` to `T(θ)` (CLP-3, Example 3.2.6).
  Discs, sectors, rings, petals and cardioids are such regions.
- In Leonardo, write `t` for `θ`. Binding `x := r*cos(t)` and `y := r*sin(t)` turns an integrand
  already defined in `x` and `y` into its polar form, by late binding
  ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). Unset both afterwards.
- The usual trap is forgetting the factor `r`.

**Worked example.** How big is one petal of a rose? CLP-3, Example 3.2.10, finds the area of one
petal of the rose `r = sin(3θ)`, traced as `θ` runs from 0 to `π/3`. *Predict* whether it is more
or less than a tenth of the unit disc.

```scala mdoc:passthrough
lesson.show("integral(integral(r, r, 0, sin(3*t)), t, 0, pi/3)", "pi/12",
            "integral(integral(r, r, 0, sin(3*t)), t, 0, pi/3) == pi/12")
```

The petal's area is `π/12`, a twelfth of the unit disc. In exact mode `pi/12` stays as written,
and `==` compares it with the decimal.

Polar coordinates also help when the integrand contains `x² + y²`. CLP-3, Example 3.2.12, converts
`∫₀¹ ∫₀ˣ y·√(x² + y²) dy dx` to polar coordinates. The region is the triangle under `y = x`. So
`θ` runs from 0 to `π/4`, and `r` from 0 to the line `x = 1`, where `r = 1/cos θ`. We define the
integrand once in `x` and `y`. Binding `x` and `y` then shows its polar form:

```scala mdoc:passthrough
lesson.show("w := y*(x^2 + y^2)^(1/2)", "integral(integral(w, y, 0, x), x, 0, 1)",
            "x := r*cos(t)", "y := r*sin(t)", "w", "unset x", "unset y",
            "integral(r^3*sin(t), r)", "integral(sin(t)/(4*cos(t)^4), t)",
            "integral(sin(t)/(4*cos(t)^4), t, 0, pi/4)", "(2*2^(1/2) - 1)/12")
```

Leonardo does not simplify `cos² + sin²` to 1. By hand the root is `r`, so `w·r` is
`r³ sin θ`. Its antiderivative `r⁴ sin θ/4` at `r = 1/cos θ` is `sin θ/(4 cos⁴ θ)`. Leonardo gives
the antiderivative of that as `sec³ θ/12`. By hand, `(sec³(π/4) - sec³ 0)/12 = (2√2 - 1)/12`.
The last integral prints `0.15237`, as the Cartesian form does. That is the decimal of the book's
value. In exact mode the last line keeps that value exact, rewritten as `√2/6 - 1/12`.

What if the region needs two descriptions? CLP-3, Example 3.2.14, finds the area inside the
circle `r = 4 cos θ` and to the left of the line `x = 1`. The circle and the line meet at
`θ = ±π/3`. For the upper half, the line `r = 1/cos θ` bounds `r` up to `π/3`, and the circle
bounds it from there to `π/2`. *Predict* the area of the rest of the disc, the cap to the right of
the line, before you open the block. The inner antiderivative is `r²/2`, so the two inner
integrals are `1/(2 cos² θ)` and `8 cos² θ`:

```scala mdoc:passthrough
lesson.show("integral(r, r)",
            "2*(integral(1/(2*cos(t)^2), t, 0, pi/3) + integral(8*cos(t)^2, t, pi/3, pi/2))",
            "4*pi/3 - 3^(1/2)",
            "4*pi - integral(8*cos(t)^2 - 1/(2*cos(t)^2), t, -pi/3, pi/3) == 4*pi/3 - 3^(1/2)")
```

The area is `4π/3 - √3 ≈ 2.45674`. By hand, the antiderivatives `tan θ/2` and
`4θ + 2 sin 2θ` give `√3/2` and `2π/3 - √3`. The last line checks it from the other side. The
circle has radius 2, so the whole disc has area `4π`. The cap to the right of the line is one
region in polar coordinates, with `r` from the line to the circle. Its inner integral is
`8 cos² θ - 1/(2 cos² θ)`.

**Your turn.**

1. *By hand, then check.* Integrate `h = 4 - x - 2y` over the unit disc. (APEX, Example 14.3.3.)
2. *With the tool.* Integrate `v = 4 - (x - 2)² - y²` over the region between the circles
   `r = 2 cos θ` and `r = 4 cos θ`. (APEX, Example 14.3.5.)
3. *Explain why.* `integral(integral(1, r, 0, 1), t, 0, 2*pi)` is meant to be the area of the
   unit disc. Why is it wrong, and by how much?

The link below opens the REPL with `h` and `v` defined:

```scala mdoc:passthrough
lesson.prepare("h := 4 - x - 2*y", "v := 4 - (x - 2)^2 - y^2")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The integral is `4π`. The disc is symmetric about both axes, so `x` and `y` integrate to
zero over it (CLP-3, Theorem 3.1.27). The constant 4 gives four times the area `π`. To check
it, write `h·r` in polar coordinates: `4r - r² cos θ - 2r² sin θ`. Its antiderivative from 0 to 1
gives `2 - cos θ/3 - 2 sin θ/3`, and that is the last integral:

```scala mdoc:passthrough
lesson.show("x := r*cos(t)", "y := r*sin(t)", "h*r", "unset x", "unset y",
            "integral(4*r - r^2*cos(t) - 2*r^2*sin(t), r)",
            "integral(2 - cos(t)/3 - 2*sin(t)/3, t, 0, 2*pi) == 4*pi")
```

**2.** The integral is `11π/2`. Both circles pass through the origin and lie to the right of the
`y` axis, so `θ` runs from `-π/2` to `π/2`, and `r` from the small circle to the large one. APEX
lets `θ` run from 0 to `π` instead, where `r` is negative past `π/2`. The value is the same.
Leonardo's antiderivative of `v·r` in `r` leaves the `r⁴` term as
`(-cos(t)^2 - sin(t)^2)*r^4/4`, which is `-r⁴/4`. So the antiderivative is
`4r³ cos θ/3 - r⁴/4`. From `2 cos θ` to `4 cos θ` it gives `(44/3) cos⁴ θ`:

```scala mdoc:passthrough
lesson.show("x := r*cos(t)", "y := r*sin(t)", "integral(v*r, r)", "unset x", "unset y",
            "integral(44*cos(t)^4/3, t, -pi/2, pi/2) == 11*pi/2")
```

**3.** It gives `2π`, twice the area of the unit disc, because the factor `r` is missing. Without
it the integral measures the rectangle `0 ≤ r ≤ 1`, `0 ≤ θ ≤ 2π` of the `(r, θ)` plane, which has
area `2π`. With `r`, the pieces near the centre count for less:

```scala mdoc:passthrough
lesson.show("integral(integral(1, r, 0, 1), t, 0, 2*pi)", "integral(integral(r, r, 0, 1), t, 0, 2*pi)")
```

</details>

## Recall

Close this page and write down, without looking:

1. how a double integral becomes an iterated one, and what decides the order;
2. the area element in polar coordinates, and why it has an `r`;
3. which regions and integrands call for polar coordinates;
4. how Leonardo takes part in an iterated integral.

<details markdown="1">
<summary>Compare with</summary>

1. Describe the region by slices: for each `x` between two numbers, `y` between two curves in
   `x` (or the reverse). The inner integral runs along a slice, the outer across the slices. Both
   orders agree for a continuous integrand. Pick the one with the easier inner antiderivative, or
   the simpler description of the region.
2. `dA = r dr dθ`. A polar piece of sides `dr` and `dθ` is `r dθ` wide, so pieces far from the
   origin are bigger.
3. Regions bounded by rays and by curves `r = B(θ)`, `r = T(θ)`: discs, sectors, rings, petals,
   cardioids. An integrand in `x² + y²` becomes one in `r²`.
4. You do the inner integrals by hand. `integral(f, y)` gives each antiderivative, or `derive`
   checks it. `integral` does the last single integral. You compare a decimal with the value of
   your own antiderivative. The nested `integral` answers some iterated integrals and leaves
   others unevaluated.

</details>

## Mixed practice

1. Find the volume under `z = x²·√(1 - y)` above the region between the `x` axis and
   `y = 1 - x²`. (CLP-3, Example 3.1.12.)
2. Integrate `1/(x² + y² + 1)` over the quarter of the unit disc in the first quadrant.
   (APEX, Example 14.3.7, with `a = 1`.)
3. CLP-3, Example 3.2.13, squares `∫₀^∞ e^(-x²) dx` into a double integral over the first
   quadrant and switches to polar coordinates. Leonardo takes `inf` as the upper limit of the
   inner integral. Cut it off at `R` as well, and watch the value settle as `R` grows, as in
   [CA 06C](../06c/). What is the integral?
4. Find the area between `y = x²` and `y = x`, once as a single integral, as in
   [CA 05A](../05a/), and once as a double integral of `1` in each order.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), and on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The volume is `2/9`. For each `x` between -1 and 1, `y` runs from 0 to `1 - x²`. The
inner antiderivative is `-(2/3)x²(1 - y)^(3/2)`. From 0 to `1 - x²` it gives
`x²·(2/3)(1 - (x²)^(3/2))`, that is `2x²/3 - 2|x|⁵/3`. The outer integral gives `4/9 - 2/9`. With
`abs`, Leonardo prints a decimal and a note that points at `2/9`. The integrand is even, so the
integral is also twice the integral from 0 to 1, where `|x| = x`. That gives `2/9` exactly:

```scala mdoc:passthrough
lesson.show("integral(x^2*(1 - y)^(1/2), y)", "integral(2*x^2/3 - 2*abs(x)^5/3, x, -1, 1)",
            "2*integral(2*x^2/3 - 2*x^5/3, x, 0, 1)")
```

**2.** The integral is `(π/4)·ln 2`. In polar coordinates the integrand is `1/(r² + 1)`, times
`r`. The inner integral is `ln(2)/2`, and `θ` contributes `π/2`:

```scala mdoc:passthrough
lesson.show("integral(integral(r/(r^2 + 1), r, 0, 1), t, 0, pi/2)",
            "integral(integral(r/(r^2 + 1), r, 0, 1), t, 0, pi/2) == pi*ln(2)/4")
```

**3.** The integral is `√π/2`, because its square is `π/4`. The cut-off integral approaches
`π/4`. From `R = 4` on, it agrees with `π/4` to five digits, because `e^(-R²)` is then below
`10⁻⁶`:

```scala mdoc:passthrough
lesson.show("integral(integral(r*exp(-r^2), r, 0, inf), t, 0, pi/2)",
            "tabulate(integral(integral(r*exp(-r^2), r, 0, R), t, 0, pi/2), R, 1, 5)", "pi/4")
```

**4.** The area is `1/6`. The curves meet where `x² = x`, at `x = 0` and `x = 1`. Between them
`y = x` is the upper one, so the single integral is `∫₀¹ (x - x²) dx = 1/2 - 1/3`. In
vertical slices `x² ≤ y ≤ x` for `0 ≤ x ≤ 1`. In horizontal slices `y ≤ x ≤ √y` for
`0 ≤ y ≤ 1`, from solving each curve for `x`. The inner integral of `1` is the length of the
slice, so the vertical order gives back the single integral:

```scala mdoc:passthrough
lesson.show("integral(x - x^2, x, 0, 1)", "integral(integral(1, y, x^2, x), x, 0, 1)",
            "integral(integral(1, x, y, y^(1/2)), y, 0, 1)")
```

</details>

## More practice

Try the exercises of CLP-3 at the end of
[section 3.1](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_2d_integrals.html) (subsection
3.1.7) and [section 3.2](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_polars.html)
(subsection 3.2.5). In APEX, try the exercises of sections 14.2 and 14.3.

## Next

[CA 10B](../10b/) puts these integrals to work. It computes the average of a function over a
region, the centre of mass and the moment of inertia of a plate, and the area of a curved surface.
It also shows a case where the Cartesian inner integral resists, at the edge of a disc, and polar
coordinates do not.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence, CC BY-NC-SA 4.0. The worked examples and several exercises take their integrals from
its Examples 3.1.5, 3.1.12, 3.1.17, 3.2.10, 3.2.12, 3.2.13 and 3.2.14. Exercises also come from Hartman et al., *APEX Calculus*
(CC BY-NC 4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)):
Examples 14.2.6, 14.2.8, 14.2.17, 14.3.3, 14.3.5 and 14.3.7. **Changes:** the computations are
done with Leonardo; the book's general radius `a` is set to a number where Leonardo needs one;
and the prose is this course's own. No passage of either book is reproduced. The warm-up, the
exercise on the missing `r`, the check of Example 3.2.14 from the complement, and the fourth
mixed exercise are the course's own. The picture is the
course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
