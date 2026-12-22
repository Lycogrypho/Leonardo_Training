---
title: "CA 11D - Flux integrals"
permalink: /ca/11d/
nav_order: 37
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 11D - Flux integrals

**Goal:** after this lesson you can compute the flux of a vector field through a parametrised
surface as an iterated integral over the parameters. You put the normal on the side the problem
asks for.

**Before you start**

- **Prerequisites:** [CA 11C](../11c/) (parametrised surfaces, their normals and `dS`),
  [CA 11B](../11b/) (vector fields and line integrals) and [CA 10A](../10a/) (double integrals in
  polar coordinates).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus*,
  [section 3.4, Interpretation of flux integrals](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_fluxIntegrals.html),
  with its examples in subsection 3.4.1. Then look again at Equation 3.3.1 in
  [subsection 3.3.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_surfaceIntegrals.html),
  and above all at its `±`.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [15.6 Surface integrals](https://opentext.uleth.ca/apex-calculus/sec_surface_integral.html), from
  the flux of a vector field on.
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and
  twenty minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`dot`, `cross`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms)
for `F · (T_u × T_v)`, [`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation)
for the tangent vectors and to check an antiderivative,
[`consolidate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment) to store a
computed normal, and
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration) for an
inner antiderivative and for the last single integral, all as in CA 11C.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. The graph `z = f(x, y)` is the surface `r(x, y) = (x, y, f(x, y))`. Compute `T_x × T_y`.
   Does it point up or down?
2. Write `dS` on the sphere of radius `a`, with `φ` measured from the north pole, and the area
   of the whole sphere.
3. Along a path `r(t)`, the work of `F` is `∫ F · r′(t) dt`. What does it mean when `F · r′` is
   0 all along the path?

<details markdown="1">
<summary>Answers</summary>

1. The product is `(-f_x, -f_y, 1)`, and it points up. `T_x = (1, 0, f_x)` and
   `T_y = (0, 1, f_y)`, and the third entry of their cross product is `1 · 1 - 0 · 0 = 1`
   ([CA 11C](../11c/)).
2. `dS = a² sin φ dφ dθ`. The area is `2π · a² · ∫₀^π sin φ dφ = 4πa²`
   ([CA 11C](../11c/)).
3. The field is at right angles to the motion everywhere, so it does no work
   ([CA 11B](../11b/)). In this lesson you meet the same right angle between a field and a normal.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How much of a flow passes through a surface? [CA 11C](../11c/) built a surface's normal
`T_u × T_v` and its area. This lesson lets a vector field flow through the surface and asks how
much of it crosses. That amount is the *flux*. Only the part of the field along the normal
crosses. The normal also says which way counts as forward. So a flux has a sign, and an area does
not.

Think of a turnstile at a stadium gate. It has a counter, and an arrow painted on it says which
way is in. Each person who walks through along the arrow adds one. Each person who walks through
against it takes one away. People who walk along the fence do not count at all. If you mount the
same turnstile the other way round, the same crowd gives the opposite count. A surface's normal is
that arrow. The flux counts the flow through the surface along it. Turning the normal around
changes the sign of the flux, never its size.

![Two panels. Left: a crowd of stick figures walks from left to right through a turnstile in a fence; a sign on the turnstile carries an arrow n pointing the same way, and the counter reads plus 3. The box says that through along the arrow n, each person counts plus 1. Right: the same turnstile is mounted the other way round, its arrow n pointing left; the same crowd walks through from left to right, and the counter reads minus 3. The box says that turned around, the arrow n says out, and the same crowd counts minus 1 each. The caption says that flux counts the flow through a surface along its normal n, patch by patch; that flow along the surface does not count and flow against n counts negative; and that turning the normal around gives the same flow the opposite flux.](CA%20-%2011D%20-%20Comic.svg)

The lesson has one cycle, flux integrals. "Where the habit fails" then shows how the order of the
two tangent vectors decides the sign of a flux.

## Flux integrals

**Read:** CLP-4,
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_fluxIntegrals.html). Study it
before going on.

**Key idea.**

- The *flux* of `F` through an oriented surface `S` is `∬_S F · n̂ dS`, with `n̂` the unit
  normal on the chosen side. When `F` is the velocity of a fluid, the flux is the volume crossing
  `S` per unit time, positive in the direction of `n̂` (CLP-4, Lemma 3.4.1).
- With a parametrisation, `n̂ dS = ±(T_u × T_v) du dv` (Equation 3.3.1). So the flux is
  `±∬ F(r(u, v)) · (T_u × T_v) du dv`. The length of the normal cancels, so there is no square
  root. The integrand is often simple enough to integrate exactly by hand.
- The sign is the orientation. Check at one convenient point which way `T_u × T_v` points, and
  change the sign if it is the wrong way. For a closed surface the convention is outward.
- A closed surface may be made of pieces, as a can has a side, a top and a bottom. Each piece
  gives one flux, with its own normal, and the total is their sum.
- **The usual trap: a flux computed with the normal on the wrong side is the right number with
  the wrong sign.**

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

How much of a field flows out of a closed can? CLP-4, Example 3.4.4 asks for the outward flux of
`F = (x + y, y + z, x + z)` through the can `x² + y² ≤ 9`, `0 ≤ z ≤ 5`. Let's start with the
side, parametrised by the angle `t` and the height `h`. *Predict* which way the normal points
before you open the block.

```scala mdoc:passthrough
lesson.show("F := [[x + y], [y + z], [x + z]]", "C := [[3*cos(t)], [3*sin(t)], [h]]",
            "nC := consolidate(cross(derive(C, t), derive(C, h)))")
```

At `t = 0` the point is `(3, 0, h)` and the normal is `(3, 0, 0)`. It points away from the axis,
outward, as wanted. The bindings put `F` on the side, and `expand` shows the integrand:

```scala mdoc:passthrough
lesson.show("x := 3*cos(t)", "y := 3*sin(t)", "z := h", "expand dot(F, nC)",
            "unset x", "unset y", "unset z")
```

Now by hand. `9 cos²t + 9 sin²t` is 9, so the integrand is `9 + 9 sin t cos t + 3h sin t`. Its
antiderivative in `t` is `9t + (9/2) sin²t - 3h cos t`. Between 0 and 2π the last two terms come
back to where they started. So the inner integral is `18π` at every height. `derive` checks the
antiderivative: the two sides it echoes agree term by term. The integral over the height does
the rest:

```scala mdoc:passthrough
lesson.show("derive(9*t + 9/2*sin(t)^2 - 3*h*cos(t), t) == 9 + 9*sin(t)*cos(t) + 3*h*sin(t)",
            "18*pi*integral(1, h, 0, 5)")
```

The side contributes `90π`, as in CLP. On the top, `z = 5` and `n̂ = k`, so `F · n̂ = x + 5`.
In polar coordinates over the disc of radius 3 ([CA 10A](../10a/)), the integrand is
`(r cos t + 5) r`. We take `t` first. The antiderivative `r² sin t + 5rt` gives `10πr` between 0
and 2π, and one integral in `r` is left:

```scala mdoc:passthrough
lesson.show("derive(r^2*sin(t) + 5*r*t, t) == (r*cos(t) + 5)*r", "10*pi*integral(r, r, 0, 3)")
```

That is `45π`. On the bottom, `z = 0` and `n̂ = -k`, so `F · n̂ = -x`. By symmetry, `-x`
integrates to 0 over the disc. In the same order, the antiderivative of `-r² cos t` in `t` is
`-r² sin t`. It is 0 at both ends, so the inner integral is already 0 for every `r`:

```scala mdoc:passthrough
lesson.show("derive(-r^2*sin(t), t) == -r*cos(t)*r")
```

The outward flux is `90π + 45π + 0 = 135π`.

**Your turn.**

1. *By hand, then check.* Find the flux of `F = x i + y j + z k` through the part of the plane
   `x + y + z = 2` in the first octant, with the normal whose `z`-component is positive. (CLP-4,
   section 3.3, exercise 28.)
2. *With the tool.* Find the upward flux of `F = x⁴ i + 2y² j + z k` through the upper half of
   the ellipsoid `x²/4 + y²/9 + z² = 1`, parametrised by
   `(2 cos θ sin φ, 3 sin θ sin φ, cos φ)` with `0 ≤ φ ≤ π/2`. (CLP-4, Example 3.4.5, solution 1.)
   The link below opens the REPL with the parametrisation defined as `E` and the field as `Fe`.
3. *Explain why.* The upward flux of the constant field `(0, 0, 1)` is `π` through the unit disc
   in the plane `z = 0`. It is also `π` through the dome `z = 1 - x² - y²`, `z ≥ 0`, which has
   the same edge. Why the same? And why does the field `(0, 0, z)` give `0` through the disc but not through
   the dome? (APEX, Example 15.6.7.) The dome is defined as `Pb`.

```scala mdoc:passthrough
lesson.prepare("E := [[2*cos(q)*sin(p)], [3*sin(q)*sin(p)], [cos(p)]]",
               "Fe := [[x^4], [2*y^2], [z]]", "Pb := [[u*cos(v)], [u*sin(v)], [1 - u^2]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The flux is `4`. The plane is the graph `z = 2 - x - y`, so
`n̂ dS = (1, 1, 1) dx dy` (CLP-4, Equation 3.3.2). On the plane,
`F · (1, 1, 1) = x + y + z = 2`. The shadow is the triangle `x, y ≥ 0`, `x + y ≤ 2`, of area 2.
So the flux is `2 · 2`:

```scala mdoc:passthrough
lesson.show("integral(integral(2, y, 0, 2 - x), x, 0, 2)")
```

**2.** The flux is `4π`. The normal `T_φ × T_θ` has third entry `6 sin φ cos φ`. That entry is
positive for `0 < φ < π/2`, so the normal points up, as wanted:

```scala mdoc:passthrough
lesson.show("nE := consolidate(cross(derive(E, p), derive(E, q)))",
            "x := 2*cos(q)*sin(p)", "y := 3*sin(q)*sin(p)", "z := cos(p)", "expand dot(Fe, nE)",
            "unset x", "unset y", "unset z")
```

We take `θ` first. Leonardo gives the antiderivatives of `cos⁵θ` and `sin³θ` below. They are
made of `sin θ` and `cos θ` alone, so they are the same at 0 and 2π, and those terms contribute
nothing. The last two terms add up to `6 sin φ cos²φ`, which does not depend on `θ`. So the
inner integral is `12π sin φ cos²φ`, the one term CLP keeps:

```scala mdoc:passthrough
lesson.show("integral(cos(q)^5, q)", "integral(sin(q)^3, q)",
            "12*pi*integral(sin(p)*cos(p)^2, p, 0, pi/2)")
```

**3.** Through the disc, `(0, 0, 1) · k = 1`, so the flux is the disc's area, `π`. Through the
dome, the normal `T_u × T_v` has third entry `u`. So the integrand is `u`, and the flux is `π`
again. The field is a steady flow straight up, and nothing creates or destroys it anywhere. So
whatever crosses the disc must cross the dome too. What changes with `(0, 0, z)`? It is `0` on the
disc, but it grows with height. So fluid is created between the disc and the dome, and the dome
lets out `π/2` that the disc never saw. [CA 11E](../11e/) turns this bookkeeping into the
divergence theorem. Leonardo answers the two dome integrals as decimals, with a note: `3.14159`
and `1.5708`, that is `π` and `π/2`.

```scala mdoc:passthrough
lesson.show("nPb := consolidate(cross(derive(Pb, u), derive(Pb, v)))",
            "integral(integral(dot([[0], [0], [1]], nPb), u, 0, 1), v, 0, 2*pi)",
            "z := 1 - u^2", "integral(integral(dot([[0], [0], [z]], nPb), u, 0, 1), v, 0, 2*pi)",
            "unset z")
```

</details>

## Where the habit fails

Here is the habit. You take the two tangent vectors in the order the parameters were named, and
you cross them. But the order decides the sign. Let's try it on the unit sphere, with `p` the
angle from the north pole and `q` the angle around the axis. We compute both orders and look at
them at the point `(1, 0, 0)`, where `p = π/2` and `q = 0`. *Predict* which one points outward.

```scala mdoc:passthrough
lesson.show("U := [[sin(p)*cos(q)], [sin(p)*sin(q)], [cos(p)]]",
            "nOut := consolidate(cross(derive(U, p), derive(U, q)))",
            "nIn := consolidate(cross(derive(U, q), derive(U, p)))",
            "p := pi/2", "q := 0", "nOut", "nIn", "unset p", "unset q")
```

`T_φ × T_θ` points outward, and `T_θ × T_φ` points inward. Does it matter for a flux? The
outward flux of the position field `(x, y, z)` through the unit sphere is its area, `4π`. On the
sphere, the field is the unit outward normal itself. With the other order the same computation
gives `-4π`. `simplify` reduces the two integrands to `sin³φ + cos²φ sin φ` and its opposite,
that is `sin φ` and `-sin φ`. These are the same at every `θ`, so the inner integral over `θ`
is `2π` times each:

```scala mdoc:passthrough
lesson.show("x := sin(p)*cos(q)", "y := sin(p)*sin(q)", "z := cos(p)",
            "simplify dot([[x], [y], [z]], nOut)", "simplify dot([[x], [y], [z]], nIn)",
            "unset x", "unset y", "unset z",
            "2*pi*integral(sin(p), p, 0, pi)", "2*pi*integral(-sin(p), p, 0, pi)")
```

A surface integral `∬ ρ dS` uses `|T_u × T_v|`, so it never notices the order. A flux does.
**Before you integrate, evaluate the normal at one point where its direction is easy to see.**

## Recall

Close this page and write down, without looking:

1. the flux integral as a double integral over the parameters, and why it needs no square root;
2. how to make sure a flux has the right sign;
3. how to find the flux out of a closed surface made of pieces.

<details markdown="1">
<summary>Compare with</summary>

1. `∬ F(r(u, v)) · (T_u × T_v) du dv`, up to sign. `n̂ dS` is the normal itself times `du dv`.
   The unit normal divides by the length, `dS` multiplies by it, and the two cancel.
2. Evaluate `T_u × T_v` at one point where the wanted side is easy to see. Change the sign if it
   points the other way. For a closed surface, the wanted side is outward.
3. Compute one flux per piece, each with its own outward normal, and add them up. For the can,
   the pieces are the side, the top and the bottom.

</details>

## Mixed practice

1. A thin sheet is the part of the plane `2x + y + z = 3` above the triangle bounded by the axes
   and `y = 2 - 2x`, parametrised by `(u, v(2 - 2u), 3 - 2u - v(2 - 2u))`, `0 ≤ u, v ≤ 1`
   ([CA 11C](../11c/) found its mass). Find the flux of `F = (1, x, -y)` through it, with the
   normal `T_u × T_v`. (APEX, Example 15.6.5.) The link below opens the REPL with the sheet
   defined as `T`.
2. Find the outward flux of the rotating field `F = (-y, x, 0)` through the side of the cylinder
   `x² + y² = 1`, `0 ≤ z ≤ 1`, and the work it does once around the circle `x² + y² = 1`,
   `z = 0`, anticlockwise ([CA 11B](../11b/)). Why is one zero and the other not?
3. Find the mass of the upper half of the unit sphere with density `z` ([CA 11C](../11c/)), and
   the upward flux of the constant field `(0, 0, 1)` through it. Why are the two equal?

```scala mdoc:passthrough
lesson.prepare("T := [[u], [v*(2 - 2*u)], [3 - 2*u - v*(2 - 2*u)]]")
```

Work the others in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the
numbers are small, work on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** The flux is `5/3`. The normal is `(4 - 4u, 2 - 2u, 2 - 2u)`, as in CA 11C. The bindings
put `F` on the sheet. The integrand is a polynomial in `u` and `v`, and `1.66667` is the decimal
of `5/3`:

```scala mdoc:passthrough
lesson.show("nT := consolidate(cross(derive(T, u), derive(T, v)))",
            "x := u", "y := v*(2 - 2*u)", "z := 3 - 2*u - v*(2 - 2*u)",
            "integral(integral(dot([[1], [x], [-y]], nT), u, 0, 1), v, 0, 1)",
            "unset x", "unset y", "unset z")
```

**2.** The flux is `0` and the work is `2π`. On the cylinder the outward normal is
`(cos t, sin t, 0)`, and `F = (-sin t, cos t, 0)`. The field runs around the cylinder, tangent to
it, and never crosses it (CLP-4's vortex, Example 3.4.3). Along the circle the field points the
way you walk, so the work adds up. It comes to the decimal `6.28319` of `2π`:

```scala mdoc:passthrough
lesson.show("Cy := [[cos(t)], [sin(t)], [h]]",
            "nCy := consolidate(cross(derive(Cy, t), derive(Cy, h)))",
            "x := cos(t)", "y := sin(t)", "expand dot([[-y], [x], [0]], nCy)",
            "integral(dot([[-y], [x], [0]], derive(Cy, t)), t, 0, 2*pi)", "unset x", "unset y")
```

**3.** Both are `π`. Let `p` be the angle from the north pole and `q` the angle around the axis.
Then `dS = sin φ dφ dθ` and the density is `cos φ`, so the mass is
`2π ∫₀^{π/2} cos φ sin φ dφ`. The normal `T_φ × T_θ` is `sin φ` times the point itself. It
points outward, and so upward on the upper half. `dot` with `(0, 0, 1)` picks out its third
entry, with Leonardo's zeros and ones left in place. By hand it is `cos φ sin φ`, the same
integrand as the mass. Why do they agree? On the unit sphere the unit outward normal is
`(x, y, z)` itself, so `(0, 0, 1) · n̂ = z`. So the flux of `(0, 0, 1)` is the integral of `z`.
The last integral is `1/2`, and the turn gives `2π`:

```scala mdoc:passthrough
lesson.show("H := [[sin(p)*cos(q)], [sin(p)*sin(q)], [cos(p)]]",
            "nH := consolidate(cross(derive(H, p), derive(H, q)))",
            "dot([[0], [0], [1]], nH)", "integral(cos(p)*sin(p), p, 0, pi/2)")
```

</details>

## More practice

Try CLP-4's exercises at the end of
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_surfaceIntegrals.html),
numbers 16, 18, 23 and 24, on flux. The answers are in the book's appendix. Section 3.4 has no
exercises of its own.

## Next

You can now compute a flux with the right sign. [CA 11E](../11e/) defines the divergence and the
curl. It turns the flux out of a closed surface into the divergence inside it. [CA 11F](../11f/)
turns the work around a closed curve into the flux of the curl through any surface the curve
bounds.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus* (University of British
Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and
is shared under the same licence. The worked examples and some exercises take their numbers from
CLP-4: Examples 3.4.3, 3.4.4 and 3.4.5, and exercise 28 of section 3.3. Examples 15.6.5 and
15.6.7 come from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)). **Changes:** the
computations are done with Leonardo, and the prose is this course's own. No passage of either
book is reproduced. The warm-up, the remaining exercises, the solutions and the section on the
order of the tangent vectors are the course's own. The comic is the course's own, set in Comic
Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
