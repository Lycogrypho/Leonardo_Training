---
title: "CA 10B - Averages, centres of mass and surface area"
permalink: /ca/10b/
nav_order: 31
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 10B - Averages, centres of mass and surface area

**Goal:** after this lesson you can compute, each as a double integral, the average of a function
over a plane region, the centre of mass and the moment of inertia of a plate, and the area of a
surface `z = f(x, y)`. You can also switch to polar coordinates when the Cartesian inner integral
resists.

**Before you start**

- **Prerequisites:** [CA 10A](../10a/) (iterated integrals, polar coordinates) and
  [CA 09A](../09a/) (partial derivatives, for the area of a surface).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus*,
  [section 3.3, Applications of double integrals](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_int_2d_applications.html),
  subsections 3.3.1 to 3.3.3, and
  [section 3.4, Surface area](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_surface_area.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [14.4](https://opentext.uleth.ca/apex-calculus/sec_center_of_mass.html) (centre of mass) and
  [14.5](https://opentext.uleth.ca/apex-calculus/sec_surface_area.html) (surface area).
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and fifteen
  minutes for the warm-up, the recall and the mixed practice.

**You will use:** [`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation)
from CA 09A, here for the area factor of a surface. As in CA 10A, you also use the definite
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration), nested
inside itself where it answers, and the indefinite
[`integral(f, r)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration)
for an inner antiderivative.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Over the triangle `0 ≤ y ≤ x ≤ 1`, write `∬ f dA` as an iterated integral in both orders.
   ([CA 10A](../10a/))
2. Write the area of the disc of radius 3 as a double integral in polar coordinates, and find it.
   What would you get without the factor `r`? ([CA 10A](../10a/))
3. Find `f_x` and `f_y` for `f = x²y + y³`. ([CA 09A](../09a/))

<details markdown="1">
<summary>Answers</summary>

1. In vertical slices it is `∫₀¹ ∫₀ˣ f dy dx`, and in horizontal ones `∫₀¹ ∫_y¹ f dx dy`. For each
   `x`, `y` runs from 0 up to the line `y = x`. For each `y`, `x` runs from the line to 1.
2. The area is `∫₀^2π ∫₀³ r dr dθ = 9π`. The inner integral is `9/2`, and `θ` contributes `2π`.
   Without `r` the integral is `3·2π = 6π`. That is the area of the rectangle `0 ≤ r ≤ 3`,
   `0 ≤ θ ≤ 2π` of the `(r, θ)` plane, not the area of the disc.
3. `f_x = 2xy` and `f_y = x² + 3y²`. Each derivative holds the other variable fixed.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What is a double integral good for, once you can compute it? [CA 10A](../10a/) computed double
integrals, and this lesson puts them to work. Divide a double integral by an area, and it becomes
an average. Weight it by `x` or by `y`, and it locates the centre of mass of a plate. Weight it by
the squared distance to an axis, and it gives the moment of inertia, which resists turning about
that axis. Put the right factor under it, and it measures a curved surface instead of the flat
region below it.

Think of a heap of sand on a half-round tray. Rake it flat without spilling any. The level where
it settles is its average height: its volume, spread evenly over the tray. Then cut a quarter of a
round tray out of cardboard, and look for the point where it balances on one fingertip. That point
is its centre of mass. It lies a little less than halfway out from the corner along each straight
edge. Both pictures replace a whole region by one number or one point, and each is a double
integral divided by another.

![Two panels. Left: a child rakes a dome-shaped heap of sand on a half-round tray, and a dashed line marks the level it settles at when flat, two thirds as high as the top of the heap; the child says that raked flat, the heap stands at its average height. Right: a figure balances a quarter of a round tray on one fingertip, under a point a little less than halfway out from the corner, and says that it balances here, a little less than halfway out. Caption: an average spreads a double integral evenly over the region, and a centre of mass is the point where the region balances.](CA%20-%2010B%20-%20Comic.svg)

The lesson has one cycle, on averages, centres of mass and surface area. Then "Where the habit
fails" shows where the inner integral resists: at the edge of a disc.

## Averages, centres of mass and surface area

**Read:** CLP-3,
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_int_2d_applications.html),
subsections 3.3.1 to 3.3.3, and
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_surface_area.html). Study them
before going on.

**Key idea.**

- The *average* of `f` over `R` is `∬ f dA` divided by the area `∬ dA` (CLP-3, Definition
  3.3.2).
- The *centre of mass* of a plate of density `ρ` has `x̄ = ∬ x ρ dA / ∬ ρ dA`, and `ȳ` is found
  the same way. With `ρ = 1` it is the *centroid*, a property of the shape alone.
- The *moment of inertia* about an axis is `∬ D² ρ dA`, where `D` is the distance to the axis
  (CLP-3, Definition 3.3.15).
- The *area of the surface* `z = f(x, y)` over `D` is `∬ √(1 + f_x² + f_y²) dA` (CLP-3,
  Equation 3.4.1). `derive` computes the factor.
- **The usual trap: look for symmetry first.** Over a region symmetric about an axis, an odd
  integrand integrates to zero (CLP-3, Theorem 3.1.27). Then half of the centre of mass comes for
  free.

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

How high does a hemisphere stand, on average? CLP-3, Example 3.3.3, averages the height of the
hemisphere `z = √(a² - x² - y²)` over the half-disc `x ≤ 0`. Take `a = 1`. In polar coordinates the
half-disc is `π/2 ≤ θ ≤ 3π/2`. *Predict* the average: is it more or less than half the radius?

```scala mdoc:passthrough
lesson.show("V := integral(integral((1 - r^2)^(1/2)*r, r, 0, 1), t, pi/2, 3*pi/2)",
            "A := integral(integral(r, r, 0, 1), t, pi/2, 3*pi/2)", "V/A")
```

The book's answer is `2a/3`. The volume is `π/3` and the area is `π/2`. Both print as decimals, and
their quotient is `2/3`.

Now let's find a balance point. CLP-3, Example 3.3.10, finds the centroid of the quarter disc
`x ≥ 0`, `y ≥ 0`, `x² + y² ≤ r²`. Take radius 1. Then `x̄` is the integral of `x = r cos θ` over
the region, divided by the area. By symmetry, `ȳ` is the same:

```scala mdoc:passthrough
lesson.show("integral(integral(r*cos(t)*r, r, 0, 1), t, 0, pi/2) / integral(integral(r, r, 0, 1), t, 0, pi/2)",
            "4/(3*pi)")
```

The centroid is at `x̄ = ȳ = 4/(3π) ≈ 0.42`, a little less than halfway out.

A curved surface is larger than the flat region under it, but by how much? CLP-3, Example 3.4.6,
finds the area of the part of `z = 2 - x² - y²` above the `xy` plane. That part lies over the disc
`x² + y² ≤ 2`. Leonardo writes the area factor. In polar coordinates, `4x² + 4y² = 4r²`:

```scala mdoc:passthrough
lesson.show("p := 2 - x^2 - y^2", "(1 + derive(p, x)^2 + derive(p, y)^2)^(1/2)",
            "integral(integral((1 + 4*r^2)^(1/2)*r, r, 0, 2^(1/2)), t, 0, 2*pi)", "13*pi/3")
```

The surface has area `13π/3`. That is more than the `2π` of the disc beneath it, as it must be for
a tilted surface.

**Your turn.**

1. *By hand, then check.* Find the moment of inertia of the disc `x² + y² ≤ 4`, density 1, about
   the `x` axis. (CLP-3, Example 3.3.16, with `a = 2`.)
2. *With the tool.* Find the area of the cone `z = √(x² + y²)` for `0 ≤ z ≤ 1`. Compute the area
   factor with `derive`: does Leonardo simplify it? (CLP-3, Example 3.4.3, with `a = 1`.)
3. *Explain why.* Without integrating, why is the integral of `2x + 3y` over the disc
   `(x - 1)² + y² ≤ 1` equal to `2π`? (CLP-3, Example 3.3.12.)

The link below opens the REPL with the cone `c` and the integrand `m` of exercise 3 already
defined:

```scala mdoc:passthrough
lesson.prepare("c := (x^2 + y^2)^(1/2)", "m := 2*x + 3*y")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The moment is `4π`. The distance to the `x` axis is `|y|`, so the integrand is
`y² = r² sin² θ`, times `r`. By hand, `∫₀² r³ dr = 4` and `∫₀^2π sin² θ dθ = π`. The book's
formula is `πa⁴/4`. Leonardo gives the inner antiderivative, which is `4 sin² θ` at `r = 2`:

```scala mdoc:passthrough
lesson.show("integral((r*sin(t))^2*r, r)", "integral(4*sin(t)^2, t, 0, 2*pi) == 4*pi")
```

**2.** The area is `√2·π`. Leonardo leaves the factor unsimplified, because it finds no common
factor to cancel. Yet at any point the factor is 2 (try another point). It is `x² + y²` over
itself, plus 1. So `dS = √2 dA` over the unit disc:

```scala mdoc:passthrough
lesson.show("q := 1 + derive(c, x)^2 + derive(c, y)^2", "simplify q", "x := 3", "y := -4", "q",
            "unset x", "unset y", "integral(integral(2^(1/2)*r, r, 0, 1), t, 0, 2*pi)", "2^(1/2)*pi")
```

**3.** By the definition of the centroid, the integral of `2x + 3y` is `2x̄·A + 3ȳ·A`. The disc
has centre `(1, 0)` and area `π`, so this is `2·1·π + 3·0·π = 2π`. Polar coordinates check it. In
them the circle is `r = 2 cos θ`, and `m·r` is `2r² cos θ + 3r² sin θ`. Its antiderivative is
`(2 cos θ + 3 sin θ) r³/3`, which at `r = 2 cos θ` is `16 cos⁴ θ/3 + 8 sin θ cos³ θ`:

```scala mdoc:passthrough
lesson.show("x := r*cos(t)", "y := r*sin(t)", "m*r", "unset x", "unset y",
            "integral(2*r^2*cos(t) + 3*r^2*sin(t), r)",
            "integral(16*cos(t)^4/3 + 8*sin(t)*cos(t)^3, t, -pi/2, pi/2) == 2*pi")
```

</details>

## Where the habit fails

The habit is this: write the region as the book does, in whichever coordinates, and do the inner
integral first. At the edge of a disc, this habit fails. Take the hemisphere of the first worked
example in Cartesian coordinates, with `y` between `±√(1 - x²)`. *Predict* whether Leonardo finds
the inner antiderivative.

```scala mdoc:passthrough
lesson.show("integral((1 - x^2 - y^2)^(1/2), y)", "integral((1 - y^2)^(1/2), y)",
            "integral((1 - r^2)^(1/2)*r, r)")
```

With `x` free, the inner antiderivative comes back unevaluated. On the slice `x = 0`, Leonardo
answers with arcsines. Why the difference? In Cartesian coordinates the inner integral needs a
trigonometric substitution, and its limits are square roots that vanish at `x = ±1`. In polar
coordinates the inner antiderivative is `-(1 - r²)^(3/2)/3`, and the edge is the plain line
`r = 1`. That is why the average above came out at once.

By hand there is a shortcut. The slice at `x` is a half-disc of radius `√(1 - x²)`, so the inner
integral is its area, `π(1 - x²)/2`. One ordinary integral is left:

```scala mdoc:passthrough
lesson.show("pi/2*integral(1 - x^2, x, -1, 0)")
```

It is `π/2 · 2/3 = π/3`, the volume `V` of the first worked example.

Are square roots in the limits always a problem? No. CLP-3, Example 3.1.16, describes the region
between `y = x²` and `y = x + 2` in both orders. It is the region of [CA 05A](../05a/). In
horizontal slices it takes two pieces, because the left boundary changes at `y = 1`:

```scala mdoc:passthrough
lesson.show("integral(integral(1, y, x^2, x + 2), x, -1, 2)",
            "integral(integral(1, x, -(y^(1/2)), y^(1/2)), y, 0, 1) + integral(integral(1, x, y - 2, y^(1/2)), y, 1, 4)")
```

Both orders give exactly `9/2`. Every antiderivative here is elementary, and Leonardo evaluates it
at the limits, square roots included. **When the integrand or a limit is a square root that
vanishes on the boundary, and no antiderivative helps, switch to coordinates in which the boundary
is simple.**

## Recall

Close this page and write down, without looking:

1. the formulas for an average, a centre of mass and a moment of inertia;
2. the area of a surface `z = f(x, y)`, and what Leonardo computes for it;
3. how symmetry shortens these integrals;
4. where the Cartesian inner integral resists, and what to do there.

<details markdown="1">
<summary>Compare with</summary>

1. Average: `∬ f dA / ∬ dA`. Centre of mass: `x̄ = ∬ x ρ dA / ∬ ρ dA`, and `ȳ` the same way.
   Moment of inertia: `∬ D² ρ dA`, where `D` is the distance to the axis.
2. The area is `∬ √(1 + f_x² + f_y²) dA`. `derive` gives the partial derivatives in the factor.
   Leonardo may leave the factor unsimplified, and its value at a point shows what it is.
3. Over a region symmetric about an axis, an odd integrand integrates to zero, and the centre of
   mass lies on the axis.
4. The Cartesian inner integral resists where a square root vanishes on the boundary of the
   region, as at the edge of a disc. There it needs a trigonometric substitution, so use polar
   coordinates.

</details>

## Mixed practice

1. Find the moment of inertia of the cardioid `r = 1 + cos θ`, density 1, about the axis through
   the origin perpendicular to the plane. (CLP-3, Example 3.3.17, with `a = 1`.)
2. Find the centroid of the triangle with vertices `(0, 0)`, `(1, 0)` and `(0, 1)`.
3. Find the area of the part of the plane `z = 1 + x + 2y` that lies over the unit disc.
4. Find the average distance from the origin of the points of the unit disc.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Use paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The moment is `35π/16`. The squared distance to the axis is `x² + y² = r²`, so the
integrand is `r² · r`. Its antiderivative `r⁴/4` gives `(1 + cos θ)⁴/4` at the cardioid:

```scala mdoc:passthrough
lesson.show("integral(r^3, r)", "integral((1 + cos(t))^4/4, t, 0, 2*pi) == 35*pi/16")
```

**2.** The centroid is `(1/3, 1/3)`. The area is `1/2`, and [CA 10A](../10a/) found
`∬ y dA = 1/6` over this triangle (CLP-3, Example 3.1.5). So `ȳ = (1/6)/(1/2) = 1/3`. The
triangle is symmetric about the line `y = x`, so `x̄ = ȳ`. You can also compute `x̄` directly. The
inner antiderivative of `x` in `y` is `x·y`. From 0 to `1 - x` it gives `x(1 - x)`, and the
integral of that from 0 to 1 is `1/6`:

```scala mdoc:passthrough
lesson.show("integral(integral(x, y, 0, 1 - x), x, 0, 1)", "integral(integral(1, y, 0, 1 - x), x, 0, 1)",
            "integral(x, y)", "integral(x*(1 - x), x, 0, 1)")
```

**3.** The area is `√6·π`. With `f = 1 + x + 2y`, `f_x = 1` and `f_y = 2`. So the factor is
`√(1 + 1 + 4) = √6` everywhere, and the area is `√6` times the area `π` of the disc. A plane tilts
every piece of the disc by the same amount. The double integral prints `7.6953`, the decimal of
`√6·π`:

```scala mdoc:passthrough
lesson.show("s := 1 + x + 2*y", "(1 + derive(s, x)^2 + derive(s, y)^2)^(1/2)",
            "integral(integral(6^(1/2)*r, r, 0, 1), t, 0, 2*pi)", "6^(1/2)*pi")
```

**4.** The average is `2/3`. The distance is `r`, so the integral is `∬ r · r dr dθ = 2π/3`,
and the area is `π`. Why is it more than `1/2`? A disc has more points far from its centre than
near it. This is the `r` in `dA` again:

```scala mdoc:passthrough
lesson.show("integral(integral(r*r, r, 0, 1), t, 0, 2*pi)",
            "integral(integral(r*r, r, 0, 1), t, 0, 2*pi) / integral(integral(r, r, 0, 1), t, 0, 2*pi)")
```

</details>

## More practice

In CLP-3, the exercises at the end of
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_int_2d_applications.html)
(subsection 3.3.4) and of
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_surface_area.html). In APEX,
the exercises of sections 14.4 and 14.5.

## Next

This lesson turned double integrals into averages, balance points and areas. [CA 10C](../10c/)
adds a third variable: triple integrals, in cylindrical and spherical coordinates. Then
[CA 10D](../10d/) finds the Jacobian determinant. It explains every area and volume element,
including the `r` of this lesson.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence, CC BY-NC-SA 4.0. The worked examples and several exercises take their integrals from
its Examples 3.1.5, 3.1.16, 3.3.3, 3.3.10, 3.3.12, 3.3.16, 3.3.17, 3.4.3 and 3.4.6.
**Changes:** the computations are done with Leonardo; the book's general radius `a` is set to a
number where Leonardo needs one; Example 3.1.16 is computed as an area; and the prose is this
course's own. No passage of the book is reproduced. The warm-up, the section on the edge of a
disc, and the second, third and fourth mixed exercises are the course's own. The picture is the
course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
