---
title: "CA 10C - Triple integrals"
permalink: /ca/10c/
nav_order: 32
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 10C - Triple integrals

**Goal:** after this lesson you can set up a triple integral over a solid in Cartesian,
cylindrical or spherical coordinates, and compute it with Leonardo: the inner integrals by hand,
the last one by `integral`.

**Before you start**

- **Prerequisites:** [CA 10A](../10a/) (double integrals and polar coordinates) and
  [CA 10B](../10b/) (mass and centre of mass from a density).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus*,
  [section 3.5, Triple integrals](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_3d_integrals.html);
  [section 3.6, Triple integrals in cylindrical coordinates](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_cylindrical.html),
  subsections 3.6.1 to 3.6.3;
  [section 3.7, Triple integrals in spherical coordinates](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_spherical.html),
  subsections 3.7.1, 3.7.2 and 3.7.4.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [14.6](https://opentext.uleth.ca/apex-calculus/sec_triple_int.html) (triple integrals) and
  [14.7](https://opentext.uleth.ca/apex-calculus/sec_cylindrical_spherical.html) (cylindrical and
  spherical coordinates). APEX measures the spherical angle `φ` from the `xy` plane, not from the
  `z` axis. The second cycle says what changes.
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall
  and the mixed practice.

**You will use:**
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration). The
indefinite form gives the antiderivatives of the inner integrals, and the definite form computes
the last one.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Write the area of the disc of radius 2 as a double integral in polar coordinates, and compute
   it.
2. A plate fills a region `R` of the plane with density `ρ(x, y)`. Write its mass, and the `x`
   coordinate of its centre of mass, as double integrals.
3. Compute `∫₀^π sin x dx` from an antiderivative.

<details markdown="1">
<summary>Answers</summary>

1. The area is `∫₀^2π ∫₀² r dr dθ = 2π · 2 = 4π`. The factor `r` is the area element of
   [CA 10A](../10a/).
2. The mass is `M = ∬_R ρ dA`, and `x̄ = (1/M) ∬_R x ρ dA` ([CA 10B](../10b/)). This lesson
   does the same over a solid, with a triple integral.
3. The integral is `2`. An antiderivative is `-cos x`, and `-cos π + cos 0 = 2` ([CA 04B](../04b/)).
   This integral comes back as the `φ` integral of spherical coordinates.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How do you weigh a solid whose density changes from point to point? A triple integral adds up a
function over a solid. It can give a volume, a mass from a density, or a moment of inertia. It is
three ordinary integrals, nested. As in CA 10A, the real work is in describing the solid. Boxes
and wedges suit Cartesian coordinates. Solids with an axis suit cylindrical ones. Balls and cones
suit spherical ones. Each new coordinate system brings its own volume element, `r` or `ρ² sin φ`,
and [CA 10D](../10d/) shows where they all come from.

Think of cutting a solid into small pieces to weigh it. A loaf cuts neatly into little boxes,
`dx dy dz`. A round cake cuts better into rings and wedges. There, a piece far from the centre is
bigger than one near it. Its volume is `r dr dθ dz`, and the `r` measures how much bigger it is.
An orange cuts into segments and shells, and its pieces have volume `ρ² sin φ dρ dφ dθ`. To choose
the coordinates is to choose the cut that fits the solid.

![Two smiling bakers at a counter. The first has cut a loaf into equal cubes; the second, mouth open, holds up a wedge from a round layer cake cut into rings and wedges like a dartboard, and beside it an orange lies open in its segments on a plate. The caption reads: Cut each solid by its shape. The pieces at the rim are bigger.](CA%20-%2010C%20-%20Comic.png)

<!-- Alternative picture: CA - 10C - Comic.svg, the stick-figure version of the same metaphor, with the volume elements. -->

The lesson has two cycles. The first covers triple integrals. The second covers cylindrical and
spherical coordinates.

## Triple integrals

**Read:** CLP-3,
[section 3.5](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_3d_integrals.html). Study it
before going on.

**Key idea.**

- Take a solid over a region `D` of the `xy` plane, between the surfaces `z = B(x, y)` and
  `z = T(x, y)`. Its integral is `∬_D (∫ f dz) dA`, with the inner integral running from `B` to
  `T`. You then set up the double integral over `D`, the solid's *shadow*, as in CA 10A.
- There are six orders. In each, the outer limits are numbers. The middle limits may depend on
  the outer variable, and the inner limits may depend on both.
- `f = 1` gives the volume, and a density gives the mass.
- With Leonardo, work as the book does. Do the inner integrals by hand, and get each
  antiderivative from `integral(g, x)` or check it with `derive`. Then compute the last single
  integral with `integral(g, z, a, b)`. Some nested `integral` calls answer, as several below do.
  Others come back unevaluated.
- **The usual trap: when a boundary of the shadow changes partway, one order needs two pieces.**

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Does the order of integration matter for the work you do? CLP-3, Example 3.5.2, describes the
solid bounded by the planes `x = 0`, `y = 0`, `z = 0`, `y = 4 - x` and the surface `z = 4 - x²`.
It does so in two orders. The first has `z` inside, then `y`, then `x`. The second has `y` inside,
then `x`, then `z`. With `f = 1` both give the volume of the solid. *Predict* which of the two is
less work by hand. Leonardo answers the first order as one nested call:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(1, z, 0, 4 - x^2), y, 0, 4 - x), x, 0, 2)")
```

By hand, for each `x` the two inner integrals give the area of a rectangle, `(4 - x)·(4 - x²)`.
The outer integral of that area is the volume:

```scala mdoc:passthrough
lesson.show("integral((4 - x)*(4 - x^2), x)", "integral((4 - x)*(4 - x^2), x, 0, 2)")
```

In the second order the inner integral is `∫₀^(4-x) dy = 4 - x`. Its antiderivative is
`4x - x²/2`. Taken from 0 to `√(4 - z)`, it gives `4√(4 - z) - (4 - z)/2`. The last integral runs
over `z`:

```scala mdoc:passthrough
lesson.show("integral(4 - x, x)", "integral(4*(4 - z)^(1/2) - (4 - z)/2, z, 0, 4)")
```

Both orders give `52/3`. The first is the book's order, and it is the lighter one. Its limits are
polynomials, while the second order carries a square root to the end.

Now a solid with a density. CLP-3, Example 3.5.1, finds the mass of the unit ball with density
`|xyz|`. By symmetry, it is eight times the mass of the first octant, where the density is `xyz`.
The book's limits are square roots that vanish on the sphere. *Predict* what becomes of them once
they are squared. The inner integral is `x²yz/2` from 0 to `√(1 - y² - z²)`, which is
`(z/2)((1 - z²)y - y³)`. The middle one runs from 0 to `√(1 - z²)` and gives
`(z/2)((1 - z²)²/2 - (1 - z²)²/4) = z(1 - z²)²/8`. The factor 8 of the symmetry cancels this 8:

```scala mdoc:passthrough
lesson.show("integral(x*y*z, x)", "integral((1 - z^2)*y - y^3, y)",
            "integral(z*(1 - z^2)^2, z, 0, 1)")
```

The roots square away, and the mass is the book's `1/6`. The mixed practice computes it again in
spherical coordinates.

**Your turn.**

1. *By hand, then check.* Find the volume between the planes `z = 3x + y - 4` and
   `z = 8 - 3x - 2y` over the triangle `x ≥ 0`, `y ≥ 0`, `y ≤ 4 - 2x`. (APEX, Example 14.6.2.)
2. *With the tool.* Find the volume of the tetrahedron in the first octant under the plane
   `z = 2 - y/3 - 2x/3`, with `z` innermost, then again with `x` innermost. (APEX, Example 14.6.7.)
3. *Explain why.* CLP-3, Example 3.5.3, describes the solid `0 ≤ y ≤ 2`, `0 ≤ z ≤ 2 - y`,
   `0 ≤ x ≤ (2 - y)/2`. With `z` outermost and `y` innermost it needs two pieces, split at
   `x = z/2`. Why? Check that every description gives the same volume.

The link below opens the REPL with the two planes of exercise 1 already defined as `top` and
`bottom`:

```scala mdoc:passthrough
lesson.prepare("top := 8 - 3*x - 2*y", "bottom := 3*x + y - 4")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The volume is 16. The inner integral in `z` gives the height `12 - 6x - 3y`. The middle
one, in `y` from 0 to `4 - 2x`, gives `6(2 - x)²`. Finally, `∫₀² 6(2 - x)² dx = 16`:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(1, z, bottom, top), y, 0, 4 - 2*x), x, 0, 2)")
```

**2.** The volume is 6 in both orders. With `x` innermost, solve the plane for `x`:
`x = (6 - y - 3z)/2`. The shadow on the `yz` plane is the triangle under `y = 6 - 3z`:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(1, z, 0, 2 - y/3 - 2*x/3), y, 0, 6 - 2*x), x, 0, 3)",
            "integral(integral(integral(1, x, 0, (6 - y - 3*z)/2), y, 0, 6 - 3*z), z, 0, 2)")
```

**3.** The top of the slice changes at `x = z/2`, so the slice splits there. For a fixed `z`, the
slice is the part of the triangle `0 ≤ x ≤ 1`, `0 ≤ y ≤ 2 - 2x` below the line `y = 2 - z`. While
`x ≤ z/2`, the line is the lower of the two upper bounds on `y`. Past `x = z/2`, the slanted side
`y = 2 - 2x` is the lower one. One formula cannot describe a top that changes. All three
descriptions give `4/3`:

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

- *Cylindrical* coordinates are polar coordinates in the `xy` plane, with `z` kept. Their volume
  element is `dV = r dr dθ dz` (CLP-3, Equation 3.6.3). They suit a solid with an axis.
- In *spherical* coordinates, `ρ` is the distance from the origin and `θ` is the cylindrical angle.
  The angle `φ` is measured from the positive `z` axis, from 0 to `π`. Then `x = ρ sin φ cos θ`,
  `y = ρ sin φ sin θ`, `z = ρ cos φ`, and `dV = ρ² sin φ dρ dθ dφ` (Equations 3.7.2 and 3.7.3).
  A sphere is `ρ =` constant, and a cone is `φ =` constant.
- In Leonardo, write `t` for `θ`, `p` for `ρ` and `f` for `φ`.
- APEX measures `φ` from the `xy` plane, from `-π/2` to `π/2`, so its element is
  `ρ² cos φ dρ dθ dφ`. Check which convention a book uses before you copy its limits.
- **The usual trap: a missing `r` or `ρ² sin φ`, or `φ` run to `2π`.**

**Worked example.** A density that grows away from the axis: how much does the ball weigh? CLP-3,
Example 3.6.4, finds the mass of the unit ball with density `x² + y² = r²`. In the first octant,
for each height `z`, the radius runs to `√(1 - z²)`. The mass element is `r² · r dr dθ dz`.
*Predict* whether the mass is more or less than half the ball's volume `4π/3`. The inner integral
is `r⁴/4` at `√(1 - z²)`, that is `(1 - z²)²/4`. The `θ` integral multiplies it by `π/2`. The
factor 8 then leaves `π(1 - z²)²`, with `π` kept outside the last integral:

```scala mdoc:passthrough
lesson.show("integral(r^3, r)", "pi*integral((1 - z^2)^2, z, 0, 1)")
```

The mass is `8π/15`, two fifths of the volume `4π/3`. Over the unit ball the density `r²`
averages `2/5`, which is less than a half.

Next, an ice-cream cone. CLP-3, Example 3.7.4, finds its volume: the part of the ball `ρ ≤ a`
inside the cone `x² + y² = b²z²`. In spherical coordinates that cone is `φ = arctan b`. Take
`a = 1`. The first line computes four times the first-octant volume for `b = 1`. The next two lines
sweep `b = 1, 2, 3`, once through the integral and once through the book's formula
`(2π/3)(1 - 1/√(1 + b²))`:

```scala mdoc:passthrough
lesson.show("4*integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, atan(1)), t, 0, pi/2)",
            "tabulate(4*integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, atan(b)), t, 0, pi/2), b, 1, 3)",
            "tabulate(2*pi/3*(1 - 1/(1 + b^2)^(1/2)), b, 1, 3)",
            "4*integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, atan(1)), t, 0, pi/2) == 2*pi/3*(1 - 2^(1/2)/2)")
```

The integral answers in decimals, with a note, while the formula stays exact. `==` confirms that
the two agree at `b = 1`. The cone fills more of the ball as it widens.

What is left of a ball after you drill a hole through it? CLP-3, Example 3.7.5, drills a hole of
radius `b` along the `z` axis through a ball of radius `a`. Take `a = 2` and `b = 1`. In the first
octant, `φ` runs from `arcsin(b/a)`, where the hole meets the sphere, to `π/2`. The radius `ρ`
runs from the hole, `ρ sin φ = b`, to the sphere:

```scala mdoc:passthrough
lesson.show("8*integral(integral(integral(p^2*sin(f), p, 1/sin(f), 2), f, asin(1/2), pi/2), t, 0, pi/2)",
            "4*pi/3*3^(3/2)",
            "8*integral(integral(integral(p^2*sin(f), p, 1/sin(f), 2), f, asin(1/2), pi/2), t, 0, pi/2) == 4*pi/3*3^(3/2)")
```

The cored apple has volume `(4π/3)(a² - b²)^(3/2) = 4√3·π`. It depends on `a² - b²` alone, and
`a² - b²` is the square of half the height of the hole.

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
`0 ≤ z ≤ 1`. Its volume is `π/3`, so the density is `3/π`. The squared distance to the `y` axis
is `x² + z² = r² cos² θ + z²`, so the integrand is `(3/π)(r³ cos² θ + z²r)`. The `r` integral,
up to `r = z`, gives `(3/π) z⁴ (cos² θ/4 + 1/2)`. Over a full turn, `cos² θ` integrates to `π`.
So the `θ` integral is `5π/4`, and the last integrand is `15z⁴/4`:

```scala mdoc:passthrough
lesson.show("integral(r^3*cos(t)^2 + z^2*r, r)", "integral(cos(t)^2/4 + 1/2, t, 0, 2*pi) == 5*pi/4",
            "integral(15*z^4/4, z, 0, 1)")
```

Here `==` confirms the `θ` integral to the working precision, not exactly. Leonardo computes that
integral as a decimal.

**3.** APEX's `φ` is a latitude, measured up from the `xy` plane. CLP's `φ` is measured down from
the `z` axis. So the APEX angle is `π/2` minus the CLP one. Then `sin` of the CLP angle is `cos` of
the APEX angle. CLP's range from 0 to `π` becomes APEX's range from `π/2` down to `-π/2`. It is
the same ball, with the same volume:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(p^2*cos(f), p, 0, 1), f, -pi/2, pi/2), t, 0, 2*pi)",
            "integral(integral(integral(p^2*cos(f), p, 0, 1), f, -pi/2, pi/2), t, 0, 2*pi) == 4*pi/3")
```

</details>

## Recall

Close this page and write down, without looking:

1. how a triple integral is set up from the shadow of the solid;
2. the volume elements in cylindrical and spherical coordinates, and the range of `φ`;
3. which coordinates suit which solids, and what goes wrong without the factor `r` or
   `ρ² sin φ`.

<details markdown="1">
<summary>Compare with</summary>

1. Over each point of the shadow `D` on a coordinate plane, the third variable runs between the
   bottom and the top surfaces. You then set up the double integral over `D` as in CA 10A. The
   outer limits are numbers, and the inner ones may depend on the variables outside them.
2. The elements are `dV = r dr dθ dz` and `dV = ρ² sin φ dρ dθ dφ`. The angle `φ` runs from 0
   to `π`, measured from the positive `z` axis. (APEX measures it from the `xy` plane and writes
   `cos φ`.)
3. Cartesian coordinates suit boxes and wedges, cylindrical ones a solid with an axis, and
   spherical ones balls and cones. The small box `dr dθ dz` or `dρ dθ dφ` is not a cube of side 1.
   Its volume is `r` or `ρ² sin φ` times the product of the three steps. Without that factor, the
   integral adds up the wrong volumes.

</details>

## Mixed practice

1. A solid occupies `0 ≤ r ≤ 2`, `0 ≤ z ≤ √(4 - r²) + 3`, with density `x² + y² + z + 1`. Find
   its mass, and compare it with the book's `1318π/15`. (APEX, Example 14.7.6.)
2. Compute the mass of CLP-3, Example 3.5.1, the unit ball with density `|xyz|`, in spherical
   coordinates.
3. Compute the volume of the unit ball twice. First use the double integral of CA 10A: twice the
   height of the upper hemisphere over the unit disc, in polar coordinates. Then use the triple
   integral of this lesson. Check both against `4π/3`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The mass is `1318π/15 ≈ 276.04`. In cylindrical coordinates the density is `r² + z + 1`,
times `r`. Take the `z` integral from its antiderivative below, at `h = √(4 - r²) + 3`, with
`h² = 13 - r² + 6√(4 - r²)`. It leaves `r((r² + 4)√(4 - r²) + 5r²/2 + 19/2)`. The `θ` integral
is a factor `2π`. Leonardo gives the `r` integral as a decimal, with a note. The substitution
`u = 4 - r²` turns its first part into `½ ∫₀⁴ (8 - u)√u du`, and the polynomial part is 29:

```scala mdoc:passthrough
lesson.show("integral((r^2 + z + 1)*r, z)",
            "integral(r*((r^2 + 4)*(4 - r^2)^(1/2) + 5*r^2/2 + 19/2), r, 0, 2)",
            "integral((8 - u)*u^(1/2), u, 0, 4)/2 + 29")
```

The decimal is `659/15` to every digit it prints, and the mass is `2π · 659/15 = 1318π/15`.

**2.** The mass is `1/6` again. In spherical coordinates `xyz = ρ³ sin² φ cos φ sin θ cos θ`,
times `ρ² sin φ`. In the first octant every limit is a number, so the integral splits into three
single ones. From the antiderivatives below, `∫₀¹ ρ⁵ dρ = 1/6` and
`∫₀^π/₂ sin³ φ cos φ dφ = 1/4`. Then `8 · 1/6 · 1/4 = 1/3` multiplies the `θ` integral:

```scala mdoc:passthrough
lesson.show("integral(p^5, p)", "integral(sin(f)^3*cos(f), f)",
            "integral(sin(t)*cos(t), t, 0, pi/2)/3")
```

**3.** Both give `4.18879`, and `==` confirms each against `4π/3`. In the double integral the
inner integral `∫₀¹ √(1 - r²) r dr` is `1/3`, so the volume is `2 · 2π · 1/3`. In the triple
integral the three integrals separate, as in exercise 1 of the second cycle:

```scala mdoc:passthrough
lesson.show("integral((1 - r^2)^(1/2)*r, r, 0, 1)",
            "2*integral(integral((1 - r^2)^(1/2)*r, r, 0, 1), t, 0, 2*pi)",
            "integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, pi), t, 0, 2*pi)", "4*pi/3",
            "2*integral(integral((1 - r^2)^(1/2)*r, r, 0, 1), t, 0, 2*pi) == 4*pi/3",
            "integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, pi), t, 0, 2*pi) == 4*pi/3")
```

</details>

## More practice

In CLP-3, the exercises at the end of
[section 3.5](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_3d_integrals.html),
[section 3.6](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_cylindrical.html) (subsection
3.6.4) and [section 3.7](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_spherical.html)
(subsection 3.7.5). In APEX, the exercises of sections 14.6 and 14.7.

## Next

This lesson used the factors `r` and `ρ² sin φ` without deriving them. [CA 10D](../10d/) asks
where they come from. Any change of variables stretches the small boxes of its coordinates by a
factor, the Jacobian determinant, and `jacobian` and `det` compute it. A well-chosen change also
turns an awkward region into a rectangle.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence, CC BY-NC-SA 4.0. The worked examples and several exercises take their solids from its
Examples 3.5.1, 3.5.2, 3.5.3, 3.6.4, 3.6.6, 3.7.4 and 3.7.5. Exercises also come from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)): Examples 14.6.2,
14.6.7, 14.7.6 and 14.7.18. **Changes:** the computations are done with Leonardo; the book's
general `a`, `b`, `h` and `M` are set to numbers; Examples 3.5.2 and 3.5.3 are computed as
volumes, with `f = 1`; and the prose is this course's own. No passage of either book is
reproduced. The warm-up, the sweep of the ice-cream cone and the comparison of the two volumes
of the ball are the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font
License 1.1).

*Checked against Leonardo 3.9.0.*
