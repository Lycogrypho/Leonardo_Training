---
title: "CA 10B - Triple integrals and changes of variables"
permalink: /ca/10b/
nav_order: 24
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 10B - Triple integrals and changes of variables

**Goal:** set up a triple integral over a solid in Cartesian, cylindrical or spherical
coordinates, compute it with Leonardo, and find the area or volume element of any change of
variables from its Jacobian determinant.

**Before you start**

- **Prerequisites:** [CA 10A](../10a/) (double integrals and polar coordinates),
  [CA 09A](../09a/) (partial derivatives) and
  [LA 03B](../../la/03b/) (determinants).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus*,
  [section 3.5, Triple integrals](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_3d_integrals.html);
  [section 3.6, Triple integrals in cylindrical coordinates](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_cylindrical.html),
  subsections 3.6.1 to 3.6.3;
  [section 3.7, Triple integrals in spherical coordinates](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_spherical.html),
  subsections 3.7.1, 3.7.2 and 3.7.4; and
  [section 3.8, Integrals in general coordinates](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_Jacobian.html),
  which the book marks optional.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [14.6](https://opentext.uleth.ca/apex-calculus/sec_triple_int.html) (triple integrals) and
  [14.7](https://opentext.uleth.ca/apex-calculus/sec_cylindrical_spherical.html) (cylindrical and
  spherical coordinates). APEX measures the spherical angle `φ` from the `xy` plane, not from the
  `z` axis; the second cycle says what changes. It has no section on general changes of
  variables.
- **Time:** three sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`jacobian`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus), the matrix
of partial derivatives of a change of variables, and
[`det`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations) from LA 03B for its
determinant;
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration),
indefinite for the antiderivatives of the inner integrals and definite for the last one; and
[`expand`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands) to tidy
a determinant.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Write the area of the disc of radius 2 as a double integral in polar coordinates, and compute
   it.
2. Find the partial derivatives of `x = (u² - v²)/2` with respect to `u` and to `v`.
3. The second-derivative test reads the sign of `D`, the determinant of the Hessian. What is
   `det [[a, b], [c, d]]`, and what does `D < 0` say about a critical point?

<details markdown="1">
<summary>Answers</summary>

1. `∫₀^2π ∫₀² r dr dθ = 2π · 2 = 4π`; the factor `r` is the area element of
   [CA 10A](../10a/).
2. `∂x/∂u = u` and `∂x/∂v = -v` ([CA 09A](../09a/)).
3. `ad - bc`. `D < 0` means a saddle point ([CA 09C](../09c/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

A triple integral adds up a function over a solid: a volume, a mass from a density, a moment of
inertia. It is three ordinary integrals nested, and as in CA 10A the work is in describing the
solid. Boxes and wedges suit Cartesian coordinates, solids with an axis suit cylindrical ones,
and balls and cones suit spherical ones. Each new coordinate system brings its own volume
element, `r` or `ρ² sin φ`, and the last cycle shows where they all come from.

Think of a change of variables as redrawing a grid on a rubber sheet. Each little tile `du dv`
of the new coordinates lands in the plane stretched, sheared or flipped, and the factor by which
its area changes is the absolute value of a determinant, the **Jacobian**. The `r` of polar
coordinates is that factor; so is `ρ² sin φ`. A tile that lands flipped has a negative
determinant but not a negative area, which is why the absolute value is there.

![Two panels. Left: a stick figure points at a small square grid with one shaded tile labelled du dv; an arrow labelled map leads to the same grid drawn slanted and stretched, the shaded tile now a larger parallelogram labelled with the absolute value of det J times du dv. A speech bubble says every little tile is stretched by the same rule, and its area is multiplied by the absolute value of det J. Right: a tile with the letter F is mapped by swapping x and y to a tile with the F mirrored. A child asks whether the flipped tile now has a negative area, and an adult answers that it is flipped, not negative, since area takes the absolute value of det J.](CA%20-%2010B%20-%20Comic.svg)

The lesson has three cycles: **triple integrals**, **cylindrical and spherical coordinates**,
and **changes of variables and the Jacobian**. A last section shows how the order of the
variables changes the sign of the Jacobian.

## Triple integrals

**Read:** CLP-3,
[section 3.5](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_3d_integrals.html). Study it
before going on.

**Key idea.**

- A solid over a region `D` of the `xy` plane, between the surfaces `z = B(x, y)` and
  `z = T(x, y)`, gives `∬_D (∫ f dz) dA`, the inner integral running from `B` to `T`. The double
  integral over `D`, the solid's shadow, is then set up as in CA 10A.
- There are six orders. In each, the outer limits are numbers, the middle limits may depend on
  the outer variable, and the inner limits on both.
- `f = 1` gives the volume; a density gives the mass.
- With Leonardo, work as the book does: the inner integrals by hand, each antiderivative given
  by `integral(g, x)` or checked with `derive`, and the last single integral by
  `integral(g, z, a, b)`. Some nested `integral` calls answer, as several below do; others come
  back unevaluated.
- The usual trap: when a boundary of the shadow changes partway, one order needs two pieces.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets and stacks a matrix
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)), which the Jacobians of the last
cycle use.

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-3, Example 3.5.2, describes the solid bounded by the planes `x = 0`, `y = 0`, `z = 0`,
`y = 4 - x` and the surface `z = 4 - x²` in two orders: `z` inside, then `y`, then `x`; and `y`
inside, then `x`, then `z`. With `f = 1` both give its volume. *Predict* which of the two is
less work by hand. The first order is one of the nested calls Leonardo answers:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(1, z, 0, 4 - x^2), y, 0, 4 - x), x, 0, 2)")
```

By hand, for each `x` the two inner integrals give the area of a rectangle,
`(4 - x)·(4 - x²)`, and the outer integral of that area is the volume:

```scala mdoc:passthrough
lesson.show("integral((4 - x)*(4 - x^2), x)", "integral((4 - x)*(4 - x^2), x, 0, 2)")
```

In the second order the inner integral is `∫₀^(4-x) dy = 4 - x`. Its antiderivative `4x - x²/2`,
taken from 0 to `√(4 - z)`, gives `4√(4 - z) - (4 - z)/2`, and the last integral runs over `z`:

```scala mdoc:passthrough
lesson.show("integral(4 - x, x)", "integral(4*(4 - z)^(1/2) - (4 - z)/2, z, 0, 4)")
```

Both orders give `52/3`. The first is the book's and the lighter: its limits are polynomials,
while the second carries a square root to the end.

CLP-3, Example 3.5.1, finds the mass of the unit ball with density `|xyz|`. By symmetry it is
eight times the mass of the first octant, where the density is `xyz`. The book's limits are
square roots that vanish on the sphere; *predict* what becomes of them once squared. The inner
integral, `x²yz/2` from 0 to `√(1 - y² - z²)`, is `(z/2)((1 - z²)y - y³)`. The middle one, from
0 to `√(1 - z²)`, is `(z/2)((1 - z²)²/2 - (1 - z²)²/4) = z(1 - z²)²/8`, and the factor 8
cancels the 8:

```scala mdoc:passthrough
lesson.show("integral(x*y*z, x)", "integral((1 - z^2)*y - y^3, y)",
            "integral(z*(1 - z^2)^2, z, 0, 1)")
```

The roots square away, and the mass is the book's `1/6`; the mixed practice computes it again in
spherical coordinates.

**Your turn.**

1. *By hand, then check.* Find the volume between the planes `z = 3x + y - 4` and
   `z = 8 - 3x - 2y` over the triangle `x ≥ 0`, `y ≥ 0`, `y ≤ 4 - 2x`. (APEX, Example 14.6.2.)
2. *With the tool.* Find the volume of the tetrahedron in the first octant under the plane
   `z = 2 - y/3 - 2x/3`, with `z` innermost, then again with `x` innermost. (APEX, Example 14.6.7.)
3. *Explain why.* CLP-3, Example 3.5.3, describes the solid `0 ≤ y ≤ 2`, `0 ≤ z ≤ 2 - y`,
   `0 ≤ x ≤ (2 - y)/2`. With `z` outermost and `y` innermost it needs two pieces, split at
   `x = z/2`. Why? Check that every description gives the same volume.

The link below opens the REPL with the two planes of exercise 1 defined as `top` and `bottom`:

```scala mdoc:passthrough
lesson.prepare("top := 8 - 3*x - 2*y", "bottom := 3*x + y - 4")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The volume is 16. The inner integral in `z` gives the height `12 - 6x - 3y`. The middle
one, in `y` from 0 to `4 - 2x`, gives `6(2 - x)²`, and `∫₀² 6(2 - x)² dx = 16`:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(1, z, bottom, top), y, 0, 4 - 2*x), x, 0, 2)")
```

**2.** The volume is 6 in both orders. With `x` innermost, solve the plane for `x`:
`x = (6 - y - 3z)/2`. The shadow on the `yz` plane is the triangle under `y = 6 - 3z`:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(1, z, 0, 2 - y/3 - 2*x/3), y, 0, 6 - 2*x), x, 0, 3)",
            "integral(integral(integral(1, x, 0, (6 - y - 3*z)/2), y, 0, 6 - 3*z), z, 0, 2)")
```

**3.** For a fixed `z`, the slice is the part of the triangle `0 ≤ x ≤ 1`, `0 ≤ y ≤ 2 - 2x` below
the line `y = 2 - z`. While `x ≤ z/2` the line is the lower of the two upper bounds on `y`; past
`x = z/2` the slanted side `y = 2 - 2x` is. One formula cannot describe a top that changes, so the
slice splits there. All three descriptions give `4/3`:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(1, x, 0, (2 - y)/2), z, 0, 2 - y), y, 0, 2)",
            "integral(integral(integral(1, x, 0, (2 - y)/2), y, 0, 2 - z), z, 0, 2)",
            "integral(integral(integral(1, y, 0, 2 - z), x, 0, z/2), z, 0, 2) + integral(integral(integral(1, y, 0, 2 - 2*x), x, z/2, 1), z, 0, 2)")
```

</details>

## Cylindrical and spherical coordinates

**Read:** CLP-3,
[section 3.6](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_cylindrical.html), subsections
3.6.1 to 3.6.3, and
[section 3.7](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_spherical.html), subsections
3.7.1, 3.7.2 and 3.7.4. Study them before going on.

**Key idea.**

- **Cylindrical** coordinates are polar coordinates in the `xy` plane, with `z` kept:
  `dV = r dr dθ dz` (CLP-3, Equation 3.6.3). They suit a solid with an axis.
- **Spherical** coordinates: `ρ` is the distance from the origin, `θ` is the cylindrical angle,
  and `φ` is the angle from the positive `z` axis, from 0 to `π`. Then `x = ρ sin φ cos θ`,
  `y = ρ sin φ sin θ`, `z = ρ cos φ`, and `dV = ρ² sin φ dρ dθ dφ` (Equations 3.7.2 and 3.7.3).
  A sphere is `ρ =` constant, a cone `φ =` constant.
- In Leonardo, write `t` for `θ`, `p` for `ρ` and `f` for `φ`.
- APEX measures `φ` from the `xy` plane, from `-π/2` to `π/2`, so its element is
  `ρ² cos φ dρ dθ dφ`. Check which convention a book uses before copying its limits.
- The usual trap: a missing `r` or `ρ² sin φ`, or `φ` run to `2π`.

**Worked example.** CLP-3, Example 3.6.4, finds the mass of the unit ball with density
`x² + y² = r²`. In the first octant, for each height `z` the radius runs to `√(1 - z²)`, and the
mass element is `r² · r dr dθ dz`. *Predict* whether the mass is more or less than half the
ball's volume `4π/3`. The inner integral is `r⁴/4` at `√(1 - z²)`, that is `(1 - z²)²/4`; the
`θ` integral multiplies it by `π/2`, and the factor 8 leaves `π(1 - z²)²`, with `π` kept
outside the last integral:

```scala mdoc:passthrough
lesson.show("integral(r^3, r)", "pi*integral((1 - z^2)^2, z, 0, 1)")
```

The mass is `8π/15`, two fifths of the volume `4π/3`: over the unit ball the density `r²`
averages `2/5`, less than a half.

CLP-3, Example 3.7.4, finds the volume of an ice-cream cone: the part of the ball `ρ ≤ a` inside
the cone `x² + y² = b²z²`, which is `φ = arctan b`. Take `a = 1`. The first line computes
four times the first-octant volume for `b = 1`; the next two sweep `b = 1, 2, 3` through the
integral and through the book's formula `(2π/3)(1 - 1/√(1 + b²))`:

```scala mdoc:passthrough
lesson.show("4*integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, atan(1)), t, 0, pi/2)",
            "tabulate(4*integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, atan(b)), t, 0, pi/2), b, 1, 3)",
            "tabulate(2*pi/3*(1 - 1/(1 + b^2)^(1/2)), b, 1, 3)",
            "4*integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, atan(1)), t, 0, pi/2) == 2*pi/3*(1 - 2^(1/2)/2)")
```

The integral answers in decimals, with a note, and the formula stays exact; `==` confirms that
they agree at `b = 1`. The cone fills more of the ball as it widens.

CLP-3, Example 3.7.5, drills a hole of radius `b` along the `z` axis through a ball of radius
`a`. Take `a = 2` and `b = 1`. In the first octant, `φ` runs from `arcsin(b/a)`, where the hole
meets the sphere, to `π/2`, and `ρ` from the hole, `ρ sin φ = b`, to the sphere:

```scala mdoc:passthrough
lesson.show("8*integral(integral(integral(p^2*sin(f), p, 1/sin(f), 2), f, asin(1/2), pi/2), t, 0, pi/2)",
            "4*pi/3*3^(3/2)",
            "8*integral(integral(integral(p^2*sin(f), p, 1/sin(f), 2), f, asin(1/2), pi/2), t, 0, pi/2) == 4*pi/3*3^(3/2)")
```

The cored apple has volume `(4π/3)(a² - b²)^(3/2) = 4√3·π`. It depends on `a² - b²` alone, which
is the square of half the height of the hole.

**Your turn.**

1. *By hand, then check.* Compute the volume of the unit ball in spherical coordinates.
2. *With the tool.* A solid cone of radius 1 and height 1, mass 1 and constant density, has its
   vertex at the origin and its axis along the positive `z` axis. Find its moment of inertia about
   the `y` axis, which passes through the vertex parallel to the base. (CLP-3, Example 3.6.6, with
   `a = h = M = 1`.)
3. *Explain why.* APEX, Example 14.7.18, computes the same ball as
   `∫₀^2π ∫₋π/₂^π/₂ ∫₀¹ ρ² cos φ dρ dφ dθ`. Why a cosine, and why those limits?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The volume is `4π/3`. The three integrals separate: `∫₀¹ ρ² dρ = 1/3`,
`∫₀^π sin φ dφ = 2` and `∫₀^2π dθ = 2π`:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, pi), t, 0, 2*pi)", "4*pi/3",
            "integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, pi), t, 0, 2*pi) == 4*pi/3")
```

**2.** The moment is `3/4`, the book's `(3/20)·M·(a² + 4h²)`. The cone is `0 ≤ r ≤ z`,
`0 ≤ z ≤ 1`; its volume is `π/3`, so the density is `3/π`. The squared distance to the `y` axis
is `x² + z² = r² cos² θ + z²`, so the integrand is `(3/π)(r³ cos² θ + z²r)`. The `r` integral,
up to `r = z`, gives `(3/π) z⁴ (cos² θ/4 + 1/2)`. Over a full turn `cos² θ` integrates to `π`,
so the `θ` integral is `5π/4`, and the last integrand is `15z⁴/4`:

```scala mdoc:passthrough
lesson.show("integral(r^3*cos(t)^2 + z^2*r, r)", "integral(cos(t)^2/4 + 1/2, t, 0, 2*pi) == 5*pi/4",
            "integral(15*z^4/4, z, 0, 1)")
```

`==` confirms the `θ` integral to the working precision, not exactly: Leonardo computes it as
a decimal.

**3.** APEX's `φ` is a latitude, measured up from the `xy` plane, and CLP's is measured down from
the `z` axis, so the APEX angle is `π/2` minus the CLP one. Then `sin` of the CLP angle is `cos` of
the APEX angle, and CLP's range from 0 to `π` becomes APEX's from `π/2` down to `-π/2`. Same
ball, same volume:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(p^2*cos(f), p, 0, 1), f, -pi/2, pi/2), t, 0, 2*pi)",
            "integral(integral(integral(p^2*cos(f), p, 0, 1), f, -pi/2, pi/2), t, 0, 2*pi) == 4*pi/3")
```

</details>

## Changes of variables and the Jacobian

**Read:** CLP-3,
[section 3.8](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_Jacobian.html). Study it before
going on.

**Key idea.**

- A change of variables `x = x(u, v)`, `y = y(u, v)` sends a small rectangle `du` by `dv` to
  nearly a parallelogram, whose area is `|det J| du dv`. `J` is the matrix of the partial
  derivatives of `x` and `y` (CLP-3, Equation 3.8.2 and Theorem 3.8.3). In three variables,
  `dV = |det J| du dv dw` (Equation 3.8.8).
- In Leonardo, `jacobian([[x], [y]], u, v)` has one row for each of `x` and `y` and one column for
  each of `u` and `v`. CLP writes the transpose; a matrix and its transpose have the same
  determinant ([LA 03B](../../la/03b/)), so `|det J|` is the same.
- `det` of a symbolic matrix comes back unsimplified. `expand` tidies it, and `simplify` also
  applies `cos² + sin² = 1`.
- The usual trap: the absolute value. `det J` can be negative; an area cannot.

**Worked example.** CLP-3, Example 3.8.5, recovers the `r` of polar coordinates. *Predict* the
determinant before you open the block.

```scala mdoc:passthrough
lesson.show("J := jacobian([[r*cos(t)], [r*sin(t)]], r, t)", "J", "det(J)", "expand det(J)",
            "simplify det(J)")
```

The determinant is `r·cos² t + r·sin² t`, and `simplify` reduces it to `r`.

CLP-3, Example 3.8.6, uses parabolic coordinates, `x = (u² - v²)/2` and `y = uv`. Here `expand`
reaches the book's answer outright:

```scala mdoc:passthrough
lesson.show("jacobian([[(u^2 - v^2)/2], [u*v]], u, v)", "expand det(jacobian([[(u^2 - v^2)/2], [u*v]], u, v))")
```

So `dA = (u² + v²) du dv`. Leonardo writes the entry `u` as `4*u/4`, unsimplified
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)).

CLP-3, Example 3.8.7, integrates `y/(1 + x)` over `0 ≤ x ≤ 1`, `1 + x ≤ y ≤ 2 + 2x`. The new
variables `s = x` and `t = y/(1 + x)` turn the region into the square `0 ≤ s ≤ 1`, `1 ≤ t ≤ 2` and
the integrand into `t`. Inverted, `x = s` and `y = t(1 + s)`. *Predict* the determinant, then
compare the two integrals.

```scala mdoc:passthrough
lesson.show("det(jacobian([[s], [t*(1 + s)]], s, t))", "integral(integral(y/(1 + x), y, 1 + x, 2 + 2*x), x, 0, 1)",
            "integral(integral(t*(1 + s), t, 1, 2), s, 0, 1)")
```

The determinant is `1 + s`, which Leonardo writes with a factor `1` and a term `0`. Both
integrals print `2.25`, with a note that points at the book's `9/4`.

**Your turn.**

1. *By hand, then check.* CLP-3, Example 3.8.4, swaps the axes: `x = Y`, `y = X`. Find `det J`
   and the area element.
2. *With the tool.* Find the volume element of cylindrical coordinates,
   `x = r cos θ`, `y = r sin θ`, `z = z`, from its Jacobian. (CLP-3, Example 3.8.9.)
3. *Explain why.* The linear map `x = 2u + v`, `y = u - v` sends the unit square of the `uv` plane
   to a parallelogram. Find its area from `det J`, and say why the formula takes the absolute
   value.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** `det J = -1`, so `dA = |-1| dX dY = dX dY`. `J = [[0, 1], [1, 0]]`, the identity with its
rows swapped, whose determinant is `-1`:

```scala mdoc:passthrough
lesson.show("det(jacobian([[Y], [X]], X, Y))", "abs(det(jacobian([[Y], [X]], X, Y)))")
```

**2.** `dV = r dr dθ dz`. The determinant comes back as `r·cos² θ + r·sin² θ` with zeros left
in, and `simplify` reduces it to `r`:

```scala mdoc:passthrough
lesson.show("K := det(jacobian([[r*cos(t)], [r*sin(t)], [z]], r, t, z))", "K", "simplify K")
```

**3.** The area is 3. `J = [[2, 1], [1, -1]]` has determinant `-3`; the map turns the square
over, as the swap of exercise 1 does. An area is never negative, so the area element is
`|det J| du dv = 3 du dv`:

```scala mdoc:passthrough
lesson.show("det(jacobian([[2*u + v], [u - v]], u, v))")
```

</details>

## Where the habit fails

The habit: the Jacobian determinant is the volume element. It is, up to sign, and the sign
depends on the order in which the variables are listed. CLP-3, Example 3.8.10, finds the
spherical element `ρ² sin φ`. Leonardo's determinant is too long to read, and `simplify` does not
shorten it enough, so evaluate it at a point, once with the variables in the order `(ρ, θ, φ)` and once in the order `(ρ, φ, θ)`.
*Predict* the two signs.

```scala mdoc:passthrough
lesson.show("S1 := det(jacobian([[p*sin(f)*cos(t)], [p*sin(f)*sin(t)], [p*cos(f)]], p, t, f))",
            "S2 := det(jacobian([[p*sin(f)*cos(t)], [p*sin(f)*sin(t)], [p*cos(f)]], p, f, t))",
            "p := 2", "f := 1/2", "t := 6/5", "S1", "S2", "p^2*sin(f)", "unset p", "unset f", "unset t")
```

With `(ρ, θ, φ)` the determinant is `-ρ² sin φ`; with `(ρ, φ, θ)` it is `+ρ² sin φ`. Swapping
two variables swaps two columns of `J`, and that changes the sign of the determinant
([LA 03B](../../la/03b/)). Neither order is wrong: the volume element is the absolute value,
`ρ² sin φ`, positive because `0 ≤ φ ≤ π`. A formula with `det J` and no absolute value bars
works only when the order happens to give a positive sign.

## Recall

Close this page and write down, without looking:

1. how a triple integral is set up from the shadow of the solid;
2. the volume elements in cylindrical and spherical coordinates, and the range of `φ`;
3. what the Jacobian determinant measures, and why the formula takes its absolute value;
4. how Leonardo's `jacobian` relates to CLP's matrix.

<details markdown="1">
<summary>Compare with</summary>

1. Over each point of the shadow `D` on a coordinate plane, the third variable runs between the
   bottom and the top surfaces; the double integral over `D` is then set up as in CA 10A. The
   outer limits are numbers, the inner ones may depend on the variables outside them.
2. `dV = r dr dθ dz` and `dV = ρ² sin φ dρ dθ dφ`, with `φ` from 0 to `π` measured from the
   positive `z` axis (APEX measures it from the `xy` plane and writes `cos φ`).
3. `|det J|` is the factor by which the change of variables stretches a small area or volume.
   `det J` is negative when the map turns things over, or when two variables are listed the other
   way round; an area or a volume is not.
4. Leonardo's matrix has a row for each old coordinate and a column for each new variable; CLP
   writes its transpose. The determinants are equal.

</details>

## Mixed practice

1. A solid occupies `0 ≤ r ≤ 2`, `0 ≤ z ≤ √(4 - r²) + 3`, with density `x² + y² + z + 1`. Find
   its mass, and compare it with the book's `1318π/15`. (APEX, Example 14.7.6.)
2. Find the area of the ellipse `x²/9 + y²/4 ≤ 1` through the change of variables
   `x = 3r cos θ`, `y = 2r sin θ`.
3. Compute the mass of CLP-3, Example 3.5.1, the unit ball with density `|xyz|`, in spherical
   coordinates.
4. Compute the volume of the unit ball once as the double integral of CA 10A, twice the height
   of the upper hemisphere over the unit disc in polar coordinates, and once as the triple
   integral of this lesson. Check both against `4π/3`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The mass is `1318π/15 ≈ 276.04`. In cylindrical coordinates the density is `r² + z + 1`,
times `r`. The `z` integral, from its antiderivative below at `h = √(4 - r²) + 3`, with
`h² = 13 - r² + 6√(4 - r²)`, leaves `r((r² + 4)√(4 - r²) + 5r²/2 + 19/2)`, and the `θ` integral
is a factor `2π`. Leonardo gives the `r` integral as a decimal, with a note. The substitution
`u = 4 - r²` turns its first part into `½ ∫₀⁴ (8 - u)√u du`, and the polynomial part is 29:

```scala mdoc:passthrough
lesson.show("integral((r^2 + z + 1)*r, z)",
            "integral(r*((r^2 + 4)*(4 - r^2)^(1/2) + 5*r^2/2 + 19/2), r, 0, 2)",
            "integral((8 - u)*u^(1/2), u, 0, 4)/2 + 29")
```

The decimal is `659/15` to every digit it prints, and the mass is `2π · 659/15 = 1318π/15`.

**2.** The area is `6π`. The determinant is `6r·cos² θ + 6r·sin² θ = 6r`, and the ellipse is
`0 ≤ r ≤ 1`, `0 ≤ θ ≤ 2π`. In general the ellipse with semi-axes `a` and `b` has area `πab`:

```scala mdoc:passthrough
lesson.show("simplify det(jacobian([[3*r*cos(t)], [2*r*sin(t)]], r, t))",
            "integral(integral(6*r, r, 0, 1), t, 0, 2*pi)", "6*pi",
            "integral(integral(6*r, r, 0, 1), t, 0, 2*pi) == 6*pi")
```

**3.** The mass is `1/6` again. In spherical coordinates `xyz = ρ³ sin² φ cos φ sin θ cos θ`,
times `ρ² sin φ`. In the first octant every limit is a number, so the integral splits into three
single ones. From the antiderivatives below, `∫₀¹ ρ⁵ dρ = 1/6` and
`∫₀^π/₂ sin³ φ cos φ dφ = 1/4`, and `8 · 1/6 · 1/4 = 1/3` multiplies the `θ` integral:

```scala mdoc:passthrough
lesson.show("integral(p^5, p)", "integral(sin(f)^3*cos(f), f)",
            "integral(sin(t)*cos(t), t, 0, pi/2)/3")
```

**4.** Both give `4.18879`, and `==` confirms each against `4π/3`. In the double integral the
inner integral `∫₀¹ √(1 - r²) r dr` is `1/3`, so the volume is `2 · 2π · 1/3`; in the triple
one the three integrals separate, as in exercise 1 of the second cycle:

```scala mdoc:passthrough
lesson.show("integral((1 - r^2)^(1/2)*r, r, 0, 1)",
            "2*integral(integral((1 - r^2)^(1/2)*r, r, 0, 1), t, 0, 2*pi)",
            "integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, pi), t, 0, 2*pi)", "4*pi/3",
            "2*integral(integral((1 - r^2)^(1/2)*r, r, 0, 1), t, 0, 2*pi) == 4*pi/3",
            "integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, pi), t, 0, 2*pi) == 4*pi/3")
```

</details>

## More practice

The exercises of CLP-3 at the end of
[section 3.5](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_3d_integrals.html),
[section 3.6](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_cylindrical.html) (subsection
3.6.4) and [section 3.7](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_spherical.html)
(subsection 3.7.5). In APEX, the exercises of sections 14.6 and 14.7.

## Next

[CA 11A](../11a/) leaves regions for curves: a curve's velocity and speed by `derive`, its arc
length, and integrals along it, each one an ordinary integral once the curve is parametrised.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence, CC BY-NC-SA 4.0. The worked examples and several exercises take their solids and maps
from its Examples 3.5.1, 3.5.2, 3.5.3, 3.6.4, 3.6.6, 3.7.4, 3.7.5, 3.8.4, 3.8.5, 3.8.6, 3.8.7,
3.8.9 and 3.8.10. Exercises also come from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)): Examples 14.6.2,
14.6.7, 14.7.6 and 14.7.18. **Changes:** the computations are done with Leonardo; the book's
general `a`, `b`, `h` and `M` are set to numbers; Examples 3.5.2 and 3.5.3 are computed as
volumes, with `f = 1`; and the prose is this course's own. No passage of either book is
reproduced. The warm-up, the sweep of the ice-cream cone, the linear map of exercise 3, the
ellipse, the comparison of the two volumes of the ball, and the section on the sign of the
Jacobian are the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font
License 1.1).

*Checked against Leonardo 3.9.0.*
