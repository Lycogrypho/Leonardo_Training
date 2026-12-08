---
title: "CA 10A - Double integrals"
permalink: /ca/10a/
nav_order: 23
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 10A - Double integrals

**Goal:** write a double integral over a plane region as an iterated integral in either order or
in polar coordinates, compute it with Leonardo, and use it for averages, centres of mass and the
area of a surface.

**Before you start**

- **Prerequisites:** [CA 04B](../04b/) (the antiderivative at both ends, against the numeric
  definite integral), [CA 05A](../05a/) (areas between curves) and [CA 09A](../09a/) (partial
  derivatives).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus*,
  [section 3.1, Double integrals](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_2d_integrals.html),
  subsections 3.1.1 to 3.1.4 and 3.1.6;
  [section 3.2, Double integrals in polar coordinates](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_polars.html),
  subsections 3.2.1 to 3.2.3;
  [section 3.3, Applications of double integrals](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_int_2d_applications.html),
  subsections 3.3.1 to 3.3.3; and
  [section 3.4, Surface area](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_surface_area.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [14.1](https://opentext.uleth.ca/apex-calculus/sec_iterated_integrals.html) and
  [14.2](https://opentext.uleth.ca/apex-calculus/sec_double_int_volume.html) (iterated integrals,
  the order of integration, volume),
  [14.3](https://opentext.uleth.ca/apex-calculus/sec_double_int_polar.html) (polar coordinates),
  [14.4](https://opentext.uleth.ca/apex-calculus/sec_center_of_mass.html) (centre of mass) and
  [14.5](https://opentext.uleth.ca/apex-calculus/sec_surface_area.html) (surface area).
- **Time:** three sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:** the indefinite
[`integral(f, y)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration)
for an inner antiderivative, the outer variable kept as a parameter; the definite
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration) for the
last single integral, and nested inside itself where it answers;
[`abs`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#mathematical-functions) for an
inner integral that leaves `|x|`; and
[`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) from CA 09A,
here for the area factor of a surface.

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

1. `(2, -1)`, a local minimum. `f_x = 2x + y - 3` and `f_y = x + 2y` vanish together only there;
   the Hessian `[[2, 1], [1, 2]]` has determinant 3 and `f_xx = 2 > 0` ([CA 09C](../09c/)).
2. `1/3`: an antiderivative is `-(1 - x)³/3`, which is `0` at 1 and `-1/3` at 0
   ([CA 04B](../04b/)).
3. `9/2`: the curves meet at `x = -1` and `x = 2`, and `∫₋₁² (x + 2 - x²) dx = 9/2`
   ([CA 05A](../05a/)). This region comes back in this lesson.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

A definite integral adds up a function along an interval. A **double integral** adds it up over
a region of the plane: a mass from a density, a volume from a height, an average, a centre of
mass, the area of a curved surface. The book computes each one as two ordinary integrals, one
inside the other, and the craft lies in describing the region so that both are easy.

Think of the region as a loaf of bread and of the integral as its weight. You may slice the loaf
across or along: the slices differ, the loaf weighs the same, and that is the freedom to choose
the order of integration. A round cake is better cut into rings and wedges, and then the pieces
are no longer alike. A piece far from the centre is bigger than a piece near it, by a factor equal
to its distance `r`: that factor is the `r` in `r dr dθ`.

![Two panels. Left: a baker with a knife stands by a loaf on a board, its slices cut across, and says that whether you slice it across or along, the loaf weighs the same. Right: a round cake drawn from above on a board, cut by rings and radial lines into pieces; a shaded piece near the rim is much bigger than a shaded piece near the centre. A child says the middle pieces are tiny, and the baker answers that every piece is r dr dθ, so far out a piece is bigger.](CA%20-%2010A%20-%20Comic.svg)

The lesson has three cycles: **iterated integrals and the order of integration**, **polar
coordinates**, and **averages, centres of mass and surface area**. A last section shows where
the inner integral resists: at the edge of a disc.

## Iterated integrals and the order of integration

**Read:** CLP-3,
[section 3.1](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_2d_integrals.html),
subsections 3.1.1 to 3.1.4. Study them before going on.

**Key idea.**

- Over `R = {a ≤ x ≤ b, B(x) ≤ y ≤ T(x)}`, the double integral is `∫ₐᵇ (∫ f dy) dx`, the inner
  integral running from `B(x)` to `T(x)`. The inner integral adds `f` along the vertical slice at
  `x`; horizontal slices swap the roles of `x` and `y` (CLP-3, Definitions 3.1.1 and 3.1.2).
- For a continuous `f` both orders give the same number (Fubini, CLP-3, Theorem 3.1.20).
  Choosing the order means choosing the easier inner integral, or the simpler description of
  the region.
- In Leonardo, work as the book does: the inner integral by hand, its antiderivative given by
  `integral(f, y)` (or checked with `derive`), the limits `B(x)` and `T(x)` put in by hand, and
  the last single integral by `integral(g, x, a, b)`. The nested form
  `integral(integral(f, y, B, T), x, a, b)` answers some iterated integrals and leaves others
  unevaluated.
- The last integral comes out exact or as a decimal. Compare a decimal with the value of your
  own antiderivative at the limits.
- The usual trap: the limits of the inner integral may depend on the outer variable, never the
  other way round.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-3, Example 3.1.5, integrates `f = y` over the triangle with vertices `(0, 0)`, `(1, 0)` and
`(0, 1)`. In vertical slices, `0 ≤ y ≤ 1 - x` for `0 ≤ x ≤ 1`; in horizontal slices,
`0 ≤ x ≤ 1 - y` for `0 ≤ y ≤ 1`. *Predict* whether the two orders agree, and to how many digits.

```scala mdoc:passthrough
lesson.show("integral(integral(y, y, 0, 1 - x), x, 0, 1)",
            "integral(integral(y, x, 0, 1 - y), y, 0, 1)")
```

Both orders give `1/6`, exactly. The book's way, one antiderivative at a time, is the method of
this lesson, and Leonardo checks each step. The inner antiderivative is `y²/2`, which from `0`
to `1 - x` gives `(1 - x)²/2`; the outer one is `G = -(1 - x)³/6`, and `G(1) - G(0) = 0 - (-1/6) = 1/6`:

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

With `x` inside, Leonardo answers with a decimal and a note: the antiderivative is `Si(x)`, the
sine integral, which is not elementary, so there is no exact value to give. With `y` inside,
Leonardo declines and says why ([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)): at
`x = 0` the integrand `sin(x)/x` is undefined, although its limit there is 1. By hand
the reversed order is easy. The integrand does not depend on `y`, so the inner integral is
`x · sin(x)/x = sin(x)`, and what is left is one ordinary integral:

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
`3x/2 + e² - e`, and its integral in `x` from 3 to 4 adds `(3/2)·(7/2)` to `e² - e`:

```scala mdoc:passthrough
lesson.show("integral(integral(f, y, 1, 2), x, 3, 4)", "21/4 + exp(2) - exp(1)")
```

**2.** Both orders give `17/3`. In vertical slices `0 ≤ y ≤ 1 - x/2` for `0 ≤ x ≤ 2`; in
horizontal slices `0 ≤ x ≤ 2 - 2y` for `0 ≤ y ≤ 1`, from solving `x/2 + y = 1` for `x`:

```scala mdoc:passthrough
lesson.show("integral(integral(g, y, 0, 1 - x/2), x, 0, 2)",
            "integral(integral(g, x, 0, 2 - 2*y), y, 0, 1)")
```

**3.** The value is `(1 - e⁻⁹)/2 ≈ 0.5`. As posed, the inner integral needs an antiderivative of
`e^(-x²)`, and the only one is the error function. The region is the triangle
`0 ≤ y ≤ x ≤ 3`, so in the other order `y` runs from 0 to `x`. The integrand does not depend on
`y`: its antiderivative in `y` is `e^(-x²)·y`, so the inner integral is `x·e^(-x²)`, whose
antiderivative `-e^(-x²)/2` is elementary; from 0 to 3 it gives `(1 - e⁻⁹)/2`. Leonardo gives
the same antiderivatives (the error function in decimals, with a note), and the nested integral
in the reversed order agrees:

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
- The usual trap: forgetting the factor `r`.

**Worked example.** CLP-3, Example 3.2.10, finds the area of one petal of the rose
`r = sin(3θ)`, traced as `θ` runs from 0 to `π/3`. *Predict* whether it is more or less than a
tenth of the unit disc.

```scala mdoc:passthrough
lesson.show("integral(integral(r, r, 0, sin(3*t)), t, 0, pi/3)", "pi/12",
            "integral(integral(r, r, 0, sin(3*t)), t, 0, pi/3) == pi/12")
```

The petal's area is `π/12`, a twelfth of the unit disc. In exact mode `pi/12` stays as written,
and `==` compares it with the decimal.

CLP-3, Example 3.2.12, converts `∫₀¹ ∫₀ˣ y·√(x² + y²) dy dx` to polar coordinates. The region is
the triangle under `y = x`, so `θ` runs from 0 to `π/4`, and `r` from 0 to the line `x = 1`,
where `r = 1/cos θ`. The integrand is defined once in `x` and `y`; binding `x` and `y` then shows
its polar form:

```scala mdoc:passthrough
lesson.show("w := y*(x^2 + y^2)^(1/2)", "integral(integral(w, y, 0, x), x, 0, 1)",
            "x := r*cos(t)", "y := r*sin(t)", "w", "unset x", "unset y",
            "integral(r^3*sin(t), r)", "integral(sin(t)/(4*cos(t)^4), t)",
            "integral(sin(t)/(4*cos(t)^4), t, 0, pi/4)", "(2*2^(1/2) - 1)/12")
```

Leonardo does not simplify `cos² + sin²` to 1. By hand the root is `r`, so `w·r` is
`r³ sin θ`. Its antiderivative `r⁴ sin θ/4` at `r = 1/cos θ` is `sin θ/(4 cos⁴ θ)`, whose
antiderivative Leonardo gives as `sec³ θ/12`; by hand, `(sec³(π/4) - sec³ 0)/12 = (2√2 - 1)/12`.
The last integral prints `0.15237`, as the Cartesian form does, the decimal of the book's value;
in exact mode the last line keeps that value exact, rewritten as `√2/6 - 1/12`.

CLP-3, Example 3.2.14, finds the area inside the circle `r = 4 cos θ` and to the left of the line
`x = 1`. They meet at `θ = ±π/3`. For the upper half, the line `r = 1/cos θ` bounds `r` up to
`π/3`, and the circle bounds it from there to `π/2`. *Predict* the area of the rest of the disc,
the cap to the right of the line, before you open the block. The inner antiderivative is
`r²/2`, so the two inner integrals are `1/(2 cos² θ)` and `8 cos² θ`:

```scala mdoc:passthrough
lesson.show("integral(r, r)",
            "2*(integral(1/(2*cos(t)^2), t, 0, pi/3) + integral(8*cos(t)^2, t, pi/3, pi/2))",
            "4*pi/3 - 3^(1/2)",
            "4*pi - integral(8*cos(t)^2 - 1/(2*cos(t)^2), t, -pi/3, pi/3) == 4*pi/3 - 3^(1/2)")
```

The area is `4π/3 - √3 ≈ 2.45674`. By hand, the antiderivatives `tan θ/2` and
`4θ + 2 sin 2θ` give `√3/2` and `2π/3 - √3`. The last line checks it from the other side: the
circle has radius 2, so the whole disc has area `4π`, and the cap to the right of the line is one
region in polar coordinates, `r` from the line to the circle, with inner integral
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
zero over it (CLP-3, Theorem 3.1.27), and the constant 4 gives four times the area `π`. To check
it, `h·r` is `4r - r² cos θ - 2r² sin θ` in polar coordinates; its antiderivative from 0 to 1
gives `2 - cos θ/3 - 2 sin θ/3`, and that is the last integral:

```scala mdoc:passthrough
lesson.show("x := r*cos(t)", "y := r*sin(t)", "h*r", "unset x", "unset y",
            "integral(4*r - r^2*cos(t) - 2*r^2*sin(t), r)",
            "integral(2 - cos(t)/3 - 2*sin(t)/3, t, 0, 2*pi) == 4*pi")
```

**2.** The integral is `11π/2`. Both circles pass through the origin and lie to the right of the
`y` axis, so `θ` runs from `-π/2` to `π/2`, and `r` from the small circle to the large one. APEX
lets `θ` run from 0 to `π` instead, where `r` is negative past `π/2`; the value is the same.
Leonardo's antiderivative of `v·r` in `r` leaves the `r⁴` term as
`(-cos(t)^2 - sin(t)^2)*r^4/4`, which is `-r⁴/4`, so the antiderivative is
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

## Averages, centres of mass and surface area

**Read:** CLP-3,
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_int_2d_applications.html),
subsections 3.3.1 to 3.3.3, and
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_surface_area.html). Study them
before going on.

**Key idea.**

- The **average** of `f` over `R` is `∬ f dA` divided by the area `∬ dA` (CLP-3, Definition
  3.3.2).
- The **centre of mass** of a plate of density `ρ` has `x̄ = ∬ x ρ dA / ∬ ρ dA`, and `ȳ` alike.
  With `ρ = 1` it is the centroid, a property of the shape alone.
- The **moment of inertia** about an axis is `∬ D² ρ dA`, `D` being the distance to the axis
  (CLP-3, Definition 3.3.15).
- The **area of the surface** `z = f(x, y)` over `D` is `∬ √(1 + f_x² + f_y²) dA` (CLP-3,
  Equation 3.4.1). `derive` computes the factor.
- The usual trap: symmetry first. Over a region symmetric about an axis, an odd integrand
  integrates to zero (CLP-3, Theorem 3.1.27), and half of the centre of mass is free.

**Worked example.** CLP-3, Example 3.3.3, averages the height of the hemisphere
`z = √(a² - x² - y²)` over the half-disc `x ≤ 0`. Take `a = 1`: the half-disc is
`π/2 ≤ θ ≤ 3π/2`. *Predict* the average: more or less than half the radius?

```scala mdoc:passthrough
lesson.show("V := integral(integral((1 - r^2)^(1/2)*r, r, 0, 1), t, pi/2, 3*pi/2)",
            "A := integral(integral(r, r, 0, 1), t, pi/2, 3*pi/2)", "V/A")
```

The book's answer is `2a/3`. The volume is `π/3` and the area `π/2`, both printed as decimals,
and their quotient is `2/3`.

CLP-3, Example 3.3.10, finds the centroid of the quarter disc `x ≥ 0`, `y ≥ 0`,
`x² + y² ≤ r²`. With radius 1, `x̄` is the integral of `x = r cos θ` over the area, and `ȳ` is
the same by symmetry:

```scala mdoc:passthrough
lesson.show("integral(integral(r*cos(t)*r, r, 0, 1), t, 0, pi/2) / integral(integral(r, r, 0, 1), t, 0, pi/2)",
            "4/(3*pi)")
```

The centroid is at `x̄ = ȳ = 4/(3π) ≈ 0.42`, a little less than halfway out.

CLP-3, Example 3.4.6, finds the area of the part of `z = 2 - x² - y²` above the `xy` plane, which
lies over the disc `x² + y² ≤ 2`. Leonardo writes the area factor, and in polar coordinates
`4x² + 4y² = 4r²`:

```scala mdoc:passthrough
lesson.show("p := 2 - x^2 - y^2", "(1 + derive(p, x)^2 + derive(p, y)^2)^(1/2)",
            "integral(integral((1 + 4*r^2)^(1/2)*r, r, 0, 2^(1/2)), t, 0, 2*pi)", "13*pi/3")
```

The surface has area `13π/3`, more than the `2π` of the disc beneath it, as a tilted surface must.

**Your turn.**

1. *By hand, then check.* Find the moment of inertia of the disc `x² + y² ≤ 4`, density 1, about
   the `x` axis. (CLP-3, Example 3.3.16, with `a = 2`.)
2. *With the tool.* Find the area of the cone `z = √(x² + y²)` for `0 ≤ z ≤ 1`. Compute the area
   factor with `derive`: does Leonardo simplify it? (CLP-3, Example 3.4.3, with `a = 1`.)
3. *Explain why.* Without integrating, why is the integral of `2x + 3y` over the disc
   `(x - 1)² + y² ≤ 1` equal to `2π`? (CLP-3, Example 3.3.12.)

The link below opens the REPL with the cone `c` and the integrand `m` of exercise 3 defined:

```scala mdoc:passthrough
lesson.prepare("c := (x^2 + y^2)^(1/2)", "m := 2*x + 3*y")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The moment is `4π`. The distance to the `x` axis is `|y|`, so the integrand is
`y² = r² sin² θ`, times `r`. By hand, `∫₀² r³ dr = 4` and `∫₀^2π sin² θ dθ = π`. The book's
formula is `πa⁴/4`. Leonardo gives the inner antiderivative, which at `r = 2` is `4 sin² θ`:

```scala mdoc:passthrough
lesson.show("integral((r*sin(t))^2*r, r)", "integral(4*sin(t)^2, t, 0, 2*pi) == 4*pi")
```

**2.** The area is `√2·π`. Leonardo leaves the factor unsimplified, because it cancels no common
factor, but at any point it is 2 (try another point): `x² + y²` over itself, plus 1. So
`dS = √2 dA` over the unit disc:

```scala mdoc:passthrough
lesson.show("q := 1 + derive(c, x)^2 + derive(c, y)^2", "simplify q", "x := 3", "y := -4", "q",
            "unset x", "unset y", "integral(integral(2^(1/2)*r, r, 0, 1), t, 0, 2*pi)", "2^(1/2)*pi")
```

**3.** The integral of `2x + 3y` is `2x̄·A + 3ȳ·A`, by the definition of the centroid. The disc
has centre `(1, 0)` and area `π`, so this is `2·1·π + 3·0·π = 2π`. In polar coordinates the
circle is `r = 2 cos θ`, which checks it. There `m·r` is `2r² cos θ + 3r² sin θ`, whose
antiderivative `(2 cos θ + 3 sin θ) r³/3` at `r = 2 cos θ` is `16 cos⁴ θ/3 + 8 sin θ cos³ θ`:

```scala mdoc:passthrough
lesson.show("x := r*cos(t)", "y := r*sin(t)", "m*r", "unset x", "unset y",
            "integral(2*r^2*cos(t) + 3*r^2*sin(t), r)",
            "integral(16*cos(t)^4/3 + 8*sin(t)*cos(t)^3, t, -pi/2, pi/2) == 2*pi")
```

</details>

## Where the habit fails

The habit: write the region as the book does, in whichever coordinates, and do the inner
integral first. At the edge of a disc it fails. Take the hemisphere of the last cycle in
Cartesian coordinates, `y` between `±√(1 - x²)`. *Predict* whether Leonardo finds the inner
antiderivative.

```scala mdoc:passthrough
lesson.show("integral((1 - x^2 - y^2)^(1/2), y)", "integral((1 - y^2)^(1/2), y)",
            "integral((1 - r^2)^(1/2)*r, r)")
```

With `x` free, the inner antiderivative comes back unevaluated. On the slice `x = 0` Leonardo
answers with arcsines: in Cartesian coordinates the inner integral needs a trigonometric
substitution, and its limits are square roots that vanish at `x = ±1`. In polar coordinates the
inner antiderivative is `-(1 - r²)^(3/2)/3`, and the edge is simply `r = 1`: the average above
came out at once. By hand there is a shortcut: the slice at `x` is a half-disc of radius
`√(1 - x²)`, so the inner integral is its area, `π(1 - x²)/2`, and one ordinary integral is left:

```scala mdoc:passthrough
lesson.show("pi/2*integral(1 - x^2, x, -1, 0)")
```

It is `π/2 · 2/3 = π/3`, the volume `V` of the last cycle.

Square roots in the limits are not always a problem. CLP-3, Example 3.1.16, describes the region
between `y = x²` and `y = x + 2`, the region of the warm-up, in both orders. In horizontal slices
it takes two pieces, because the left boundary changes at `y = 1`:

```scala mdoc:passthrough
lesson.show("integral(integral(1, y, x^2, x + 2), x, -1, 2)",
            "integral(integral(1, x, -(y^(1/2)), y^(1/2)), y, 0, 1) + integral(integral(1, x, y - 2, y^(1/2)), y, 1, 4)")
```

Both orders give `9/2`, exactly: every antiderivative here is elementary, and Leonardo evaluates
it at the limits, square roots included. When the integrand or a limit is a square root that
vanishes on the boundary, and no antiderivative helps, switch to coordinates in which the
boundary is simple.

## Recall

Close this page and write down, without looking:

1. how a double integral becomes an iterated one, and what decides the order;
2. the area element in polar coordinates, and why it has an `r`;
3. the formulas for an average, a centre of mass and the area of a surface `z = f(x, y)`;
4. how Leonardo takes part in an iterated integral, and where the inner integral resists.

<details markdown="1">
<summary>Compare with</summary>

1. Describe the region by slices: for each `x` between two numbers, `y` between two curves in
   `x` (or the reverse). The inner integral runs along a slice, the outer across the slices. Both
   orders agree for a continuous integrand; pick the one with the easier inner antiderivative, or
   the simpler description of the region.
2. `dA = r dr dθ`: a polar piece of sides `dr` and `dθ` is `r dθ` wide, so pieces far from the
   origin are bigger.
3. Average: `∬ f dA / ∬ dA`. Centre of mass: `x̄ = ∬ x ρ dA / ∬ ρ dA`, `ȳ` alike. Surface area:
   `∬ √(1 + f_x² + f_y²) dA`.
4. The inner integrals by hand, each antiderivative given by `integral(f, y)` or checked with
   `derive`, and the last single integral by `integral`; a decimal is compared with the value of
   your own antiderivative. The nested `integral` answers some iterated integrals and leaves
   others unevaluated. Where a square root vanishes on the boundary of the region, the Cartesian
   inner integral needs a trigonometric substitution: use polar coordinates.

</details>

## Mixed practice

1. Find the volume under `z = x²·√(1 - y)` above the region between the `x` axis and
   `y = 1 - x²`. (CLP-3, Example 3.1.12.)
2. Integrate `1/(x² + y² + 1)` over the quarter of the unit disc in the first quadrant.
   (APEX, Example 14.3.7, with `a = 1`.)
3. Find the moment of inertia of the cardioid `r = 1 + cos θ`, density 1, about the axis through
   the origin perpendicular to the plane. (CLP-3, Example 3.3.17, with `a = 1`.)
4. CLP-3, Example 3.2.13, squares `∫₀^∞ e^(-x²) dx` into a double integral over the first
   quadrant and switches to polar coordinates. Leonardo takes `inf` as the upper limit of the
   inner integral; cut it off at `R` as well, and watch the value settle as `R` grows (as in
   [CA 06C](../06c/)). What is the integral?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The volume is `2/9`. For each `x` between -1 and 1, `y` runs from 0 to `1 - x²`. The
inner antiderivative is `-(2/3)x²(1 - y)^(3/2)`; from 0 to `1 - x²` it gives
`x²·(2/3)(1 - (x²)^(3/2))`, so `2x²/3 - 2|x|⁵/3`, and the outer one gives `4/9 - 2/9`. With
`abs` Leonardo prints a decimal and a note that points at `2/9`; the integrand is even, so it is
also twice the integral from 0 to 1, where `|x| = x`, and that gives `2/9` exactly:

```scala mdoc:passthrough
lesson.show("integral(x^2*(1 - y)^(1/2), y)", "integral(2*x^2/3 - 2*abs(x)^5/3, x, -1, 1)",
            "2*integral(2*x^2/3 - 2*x^5/3, x, 0, 1)")
```

**2.** The integral is `(π/4)·ln 2`. In polar coordinates the integrand is `1/(r² + 1)`, times
`r`; the inner integral is `ln(2)/2`, and `θ` contributes `π/2`:

```scala mdoc:passthrough
lesson.show("integral(integral(r/(r^2 + 1), r, 0, 1), t, 0, pi/2)",
            "integral(integral(r/(r^2 + 1), r, 0, 1), t, 0, pi/2) == pi*ln(2)/4")
```

**3.** The moment is `35π/16`. The squared distance to the axis is `x² + y² = r²`, so the
integrand is `r² · r`. Its antiderivative `r⁴/4` gives `(1 + cos θ)⁴/4` at the cardioid:

```scala mdoc:passthrough
lesson.show("integral(r^3, r)", "integral((1 + cos(t))^4/4, t, 0, 2*pi) == 35*pi/16")
```

**4.** The integral is `√π/2`: its square is `π/4`. The cut-off integral approaches `π/4`, and
from `R = 4` on it agrees with it to five digits, because `e^(-R²)` is then below `10⁻⁶`:

```scala mdoc:passthrough
lesson.show("integral(integral(r*exp(-r^2), r, 0, inf), t, 0, pi/2)",
            "tabulate(integral(integral(r*exp(-r^2), r, 0, R), t, 0, pi/2), R, 1, 5)", "pi/4")
```

</details>

## More practice

The exercises of CLP-3 at the end of
[section 3.1](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_2d_integrals.html) (subsection
3.1.7), [section 3.2](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_polars.html)
(subsection 3.2.5),
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_int_2d_applications.html)
(subsection 3.3.4) and
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_surface_area.html). In APEX,
the exercises of sections 14.2 and 14.3.

## Next

[CA 10B](../10b/) adds a third variable: triple integrals, cylindrical and spherical coordinates,
and the Jacobian determinant that explains every area and volume element, the `r` of this lesson
included.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence, CC BY-NC-SA 4.0. The worked examples and several exercises take their integrals from
its Examples 3.1.5, 3.1.12, 3.1.16, 3.1.17, 3.2.10, 3.2.12, 3.2.13, 3.2.14, 3.3.3, 3.3.10,
3.3.12, 3.3.16, 3.3.17, 3.4.3 and 3.4.6. Exercises also come from Hartman et al., *APEX Calculus*
(CC BY-NC 4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)):
Examples 14.2.6, 14.2.8, 14.2.17, 14.3.3, 14.3.5 and 14.3.7. **Changes:** the computations are
done with Leonardo; the book's general radius `a` is set to a number where Leonardo needs one;
Example 3.1.16 is computed as an area; and the prose is this course's own. No passage of either
book is reproduced. The warm-up, the exercise on the missing `r`, the check of Example 3.2.14 from
the complement, and the section on the edge of a disc are the course's own. The picture is the
course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
