---
title: "CA 11C - Surface integrals and flux"
permalink: /ca/11c/
nav_order: 27
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 11C - Surface integrals and flux

**Goal:** parametrise a surface, find its normal vector with a cross product, and compute its
area, the integral of a function over it, and the flux of a vector field through it, each as an
iterated integral over the parameters.

**Before you start**

- **Prerequisites:** [CA 11B](../11b/) (vector fields and line integrals),
  [CA 10A](../10a/) (double integrals and polar coordinates), [CA 09B](../09b/) (the gradient)
  and [LA 01C](../../la/01c/) (the cross product).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus*,
  [section 3.1, Parametrized surfaces](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_paramSurfaces.html),
  [section 3.2, Tangent planes](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_tangentPlanes.html),
  [section 3.3, Surface integrals](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_surfaceIntegrals.html),
  subsections 3.3.1 to 3.3.4 (the gravity train of Example 3.3.11 and subsection 3.3.5 are
  optional), and
  [section 3.4, Interpretation of flux integrals](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_fluxIntegrals.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [15.5 Parametrized surfaces and surface area](https://opentext.uleth.ca/apex-calculus/sec_parametric_surfaces.html)
  and [15.6 Surface integrals](https://opentext.uleth.ca/apex-calculus/sec_surface_integral.html).
- **Time:** three sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`cross` and `norm`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms)
on the tangent vectors,
[`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) applied to a
column and to check an antiderivative, [`consolidate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment) to
store a computed normal,
[`grad`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus) for the normal
to a level surface, and
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration) for an
inner antiderivative and for the last single integral.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Compute `(1, 2, 0) × (0, 1, 3)`.
2. Compute `∬ (x² + y²) dA` over the disc of radius 3 centred at the origin.
3. `F = (2x, 2y)`. What work does `F` do along any path from `(0, 0)` to `(1, 2)`?

<details markdown="1">
<summary>Answers</summary>

1. `(6, -3, 1)`: the entries are `2·3 - 0·1`, `0·0 - 1·3` and `1·1 - 2·0`
   ([CA 09B](../09b/)).
2. `81π/2`: in polar coordinates the integrand is `r²·r`, and `2π · 3⁴/4 = 81π/2`
   ([CA 10A](../10a/)).
3. `5`: `F` is the gradient of `x² + y²`, so the work is that potential's change, `5 - 0`
   ([CA 11B](../11b/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

CA 11A and 11B integrated along curves: a curve is a parameter interval bent into space, and
every integral along it became an ordinary integral in the parameter. This lesson does the same
for surfaces, one dimension up. A surface is a rectangle of parameters `(u, v)` bent into space;
its two tangent vectors span a small parallelogram, and their cross product gives at once the
normal direction and the area of that parallelogram. With it, an area, a mass on a curved sheet
or the flow of a fluid through a membrane becomes a double integral in `u` and `v`: you do the
inner integral by hand, and Leonardo checks it and does the outer one. The flux is the idea that the integral theorems of [CA 11D](../11d/) are about.

Think of a fishing net held in a river. How much water passes through it depends on how you hold
it: face-on to the current, the whole stream goes through; turned edge-on, nothing does. Only the
part of the flow along the net's normal crosses it. A flux integral adds that up over the net,
patch by patch: the flow along the normal, times the patch's area. Turn the net around and the
same water crosses it the other way, so the flux changes sign.

![Two panels. Left: two stick figures stand in a river holding a round net face-on to the current, and one says that face-on the whole stream goes through. Right: they hold the same net edge-on, the current slides past it, and the other says that edge-on nothing goes through, because only the flow along the normal counts.](CA%20-%2011C%20-%20Comic.svg)

The lesson has three cycles: **parametrised surfaces and their normals**, **surface integrals**,
and **flux integrals**. A last section shows how the order of two tangent vectors decides the
sign of a flux.

## Parametrised surfaces and their normals

**Read:** CLP-4,
[section 3.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_paramSurfaces.html) and
[section 3.2](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_tangentPlanes.html). Study
them before going on.

**Key idea.**

- A parametrised surface is `r(u, v) = (x(u, v), y(u, v), z(u, v))` for `(u, v)` in a region of
  the plane. A graph `z = f(x, y)` is `r(x, y) = (x, y, f(x, y))`; spheres, cylinders and cones
  are parametrised by spherical or cylindrical coordinates (CLP-4, Examples 3.1.1 to 3.1.3).
- `T_u = ∂r/∂u` and `T_v = ∂r/∂v` are tangent to the surface, and `n = T_u × T_v` is normal to
  it wherever it is not zero (CLP-4, Theorem 3.2.1). For a level surface `G(x, y, z) = K`, the
  gradient `∇G` is normal instead.
- A normal need not have length 1, and its opposite is a normal too.
- The usual trap: a smooth-looking parametrisation can still give `n = 0` at a point, and there
  the surface may have no tangent plane at all.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-4, Example 3.2.2: the cone `r(u, v) = (u cos v, u sin v, u)`. A point of a surface is a
column, and `:=` names it ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)).
`derive` applied to a column differentiates each entry. *Predict* the two tangent vectors.

```scala mdoc:passthrough
lesson.show("K := [[u*cos(v)], [u*sin(v)], [u]]", "Tu := derive(K, u)", "Tv := derive(K, v)",
            "Tu", "Tv")
```

Now the normal. `consolidate` stores the vector computed now instead of the formula that computes it, so the
echo shows the normal itself (cheatsheet, *Assignment*); `expand` multiplies out its entries, and
`simplify` also applies `cos²v + sin²v = 1`:

```scala mdoc:passthrough
lesson.show("nK := consolidate(cross(Tu, Tv))", "expand nK", "simplify nK")
```

`expand` leaves the last entry as `u cos²v + u sin²v`, and `simplify` reduces it to `u`. The
normal is `(-u cos v, -u sin v, u)`, that is `(-x, -y, z)` at the point
`(x, y, z)` of the cone, as in CLP. The cone is also the level surface
`G = x² + y² - z² = 0`, and its gradient gives a normal from the other direction:

```scala mdoc:passthrough
lesson.show("grad(x^2 + y^2 - z^2, x, y, z)")
```

`∇G = (2x, 2y, -2z)` is `-2` times `(-x, -y, z)`: the same line, the opposite direction and a
different length, which is all a normal may differ by.

**Your turn.**

1. *By hand, then check.* The cylinder `x² + z² = 1` is `r(θ, y) = (cos θ, y, sin θ)` (CLP-4,
   Example 3.1.3). Compute `T_θ × T_y`. Does it point toward the cylinder's axis or away from
   it?
2. *With the tool.* Find a normal vector and the tangent plane to the hyperboloid
   `x² + y² - z² = 1` at `(1, 1, 1)`. (CLP-4, Example 3.2.3, at another point.) The link
   below opens the REPL with `G = x² + y² - z²` defined.
3. *Explain why.* The cone's parametrisation is smooth at `u = 0`, yet the cone has no tangent
   plane at its tip. What goes wrong there, in both descriptions of the cone?

```scala mdoc:passthrough
lesson.prepare("Cyl := [[cos(t)], [y], [sin(t)]]", "G := x^2 + y^2 - z^2")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `T_θ × T_y = (-cos θ, 0, -sin θ)`, which points toward the axis. `T_θ = (-sin θ, 0, cos θ)`
and `T_y = (0, 1, 0)`; at `θ = 0` the point is `(1, 0, 0)` and the normal is `(-1, 0, 0)`,
back toward the `y`-axis. The opposite order, `T_y × T_θ`, points away from it. Here `t` stands
for `θ`, and Leonardo leaves the zeros and ones of the product in place:

```scala mdoc:passthrough
lesson.show("cross(derive(Cyl, t), derive(Cyl, y))")
```

**2.** A normal is `(2, 2, -2)`, and the tangent plane is `x + y - z = 1`. The gradient of `G`
at `(1, 1, 1)` is the normal; `N` stores the gradient as a formula, and binding `x`, `y` and `z`
afterwards evaluates it there ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). The
plane through `(1, 1, 1)` with that normal is
`2(x - 1) + 2(y - 1) - 2(z - 1) = 0`:

```scala mdoc:passthrough
lesson.show("N := grad(G, x, y, z)", "x := 1", "y := 1", "z := 1", "N",
            "unset x", "unset y", "unset z")
```

**3.** Both normals vanish at the tip. `T_u × T_v = (-u cos v, -u sin v, u)` is the zero vector
at `u = 0`, and `∇G = (2x, 2y, -2z)` is zero at the origin, so neither description supplies a
normal there. That is no accident of the formulas: near its tip the cone is a corner, and no
plane touches it there.

```scala mdoc:passthrough
lesson.show("u := 0", "nK", "unset u")
```

</details>

## Surface integrals

**Read:** CLP-4,
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_surfaceIntegrals.html),
subsections 3.3.1 to 3.3.4. Study them before going on.

**Key idea.**

- The small patch `du × dv` of the parameter plane becomes a parallelogram on the surface with
  sides `T_u du` and `T_v dv`, whose area is `dS = |T_u × T_v| du dv` (CLP-4, Equation 3.3.1).
- So `∬_S ρ dS = ∬ ρ(r(u, v)) |T_u × T_v| du dv`, an ordinary double integral over the
  parameters. With `ρ = 1` it is the area of `S`.
- Special cases worth knowing by heart: for a graph `z = f(x, y)`,
  `dS = √(1 + f_x² + f_y²) dx dy` (Equation 3.3.2); on a sphere of radius `a`,
  `dS = a² sin φ dθ dφ`.
- To evaluate `ρ(x, y, z)` on the surface, bind `x`, `y` and `z` to the parametrisation with `:=`
  ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), and unset them afterwards.
- The method: simplify `|T_u × T_v|` by hand (Leonardo leaves the square root as it is), do the
  inner integral by hand and check its antiderivative with `derive(F, u) == integrand` (Leonardo
  echoes the two sides, and you read that they agree), or get it from `integral(integrand, u)`;
  then one `integral(g, v, a, b)` does the last single
  integral, with constant factors such as `2π` outside it. A nested `integral` answers some of
  these integrals, often as a decimal, and leaves others unevaluated.
- On a rectangle of parameters the order is free: integrate first in the variable that leaves
  the simplest last integral. An integrand that does not depend on `v` integrates over
  `0 ≤ v ≤ 2π` to `2π` times itself.
- The usual trap: forgetting the factor `|T_u × T_v|`. The parameters are not lengths on the
  surface.

**Worked example.** CLP-4, Example 3.3.6: the area of the hemisphere of radius `a`, through the
spherical parametrisation. Here `p` stands for the angle `φ` from the north pole and `q` for
`θ`.

```scala mdoc:passthrough
lesson.show("S := [[a*sin(p)*cos(q)], [a*sin(p)*sin(q)], [a*cos(p)]]",
            "nS := consolidate(cross(derive(S, p), derive(S, q)))")
```

The entries simplify, by hand, to `a² sin φ (sin φ cos θ, sin φ sin θ, cos φ)`: `a sin φ` times
the point itself. Its length is `a² sin φ`, the `dS` above. *Predict* the area for `a = 2`.
The length does not depend on `θ`, so the inner integral over `θ` is `2π a² sin φ`, and one
integral over `φ` is left:

```scala mdoc:passthrough
lesson.show("a := 2", "2*pi*a^2*integral(sin(p), p, 0, pi/2)", "unset a")
```

The area is `8π`, which is `2πa²` at `a = 2`, as in CLP: `∫₀^{2π} ∫₀^{π/2} a² sin φ dφ dθ`
is `2π · a² · 1`.

CLP-4, Example 3.3.9 integrates `x²y²z²` over the cone `x² + y² = z²`, `0 ≤ z ≤ 1`. That is the
cone of the first cycle, with `u` running from 0 to 1, and its normal `nK` is already defined.
The three bindings put the integrand on the cone. By hand,
`|nK| = √(u² cos²v + u² sin²v + u²) = √2 u`, so the integrand times `|nK|` is
`√2 u⁷ cos²v sin²v`: a function of `u` times a function of `v`, and the double integral is `√2`
times two single integrals.

```scala mdoc:passthrough
lesson.show("x := u*cos(v)", "y := u*sin(v)", "z := u", "expand x^2*y^2*z^2",
            "unset x", "unset y", "unset z",
            "integral(u^7, u, 0, 1)", "integral(cos(v)^2*sin(v)^2, v, 0, 2*pi)",
            "2^(1/2)/8*integral(cos(v)^2*sin(v)^2, v, 0, 2*pi) == pi*2^(1/2)/32")
```

The `v` integral comes back as the decimal `0.7854`, with a note. It is `π/4`:
`cos²v sin²v = sin²2v/4 = (1 - cos 4v)/8`, and `cos 4v` integrates to 0 over a full turn. So the
integral is `√2 · 1/8 · π/4 = π√2/32`, CLP's exact answer; the last line compares the two within
the tolerance of `==` ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)).

**Your turn.**

1. *By hand, then check.* Find the area of the part of the cone `z² = x² + y²` between `z = 2`
   and `z = 3`. (CLP-4, section 3.3, exercise 6.)
2. *With the tool.* Find the area of the part of `z = x² + 2y²` above the disc of radius 2
   centred at the origin, parametrised by `(2u cos v, 2u sin v, 4u² cos²v + 8u² sin²v)` with
   `0 ≤ u ≤ 1`, `0 ≤ v ≤ 2π`. (APEX, Example 15.5.21.) The link below opens the REPL with this
   parametrisation defined as `P2`.
3. *Explain why.* For a graph, `dS = √(1 + f_x² + f_y²) dx dy` is never smaller than `dx dy`.
   What does that say about the area of a surface compared with the area of its shadow on the
   `xy`-plane, and when are they equal?

```scala mdoc:passthrough
lesson.prepare("P2 := [[2*u*cos(v)], [2*u*sin(v)], [4*u^2*cos(v)^2 + 8*u^2*sin(v)^2]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The area is `5√2π`. On the cone, `dS = √2 u du dv` (the worked example). It does not
depend on `v`, so the inner integral over `v` is `2π √2 u`, and
`2π √2 ∫₂³ u du = 2π · √2 · 5/2`. The first line below is Leonardo's last integral, the second the
exact value:

```scala mdoc:passthrough
lesson.show("2*pi*integral(2^(1/2)*u, u, 2, 3)", "5*2^(1/2)*pi")
```

**2.** The area is about `53.585`, as APEX's `53.59`. By hand, through the graph `z = x² + 2y²`:
`f_x = 2x = 4u cos v`, `f_y = 4y = 8u sin v`, and `dx dy = 4u du dv` (polar coordinates of radius
`2u`), so `|T_u × T_v| = 4u √(1 + c u²)` with `c = 16 cos²v + 64 sin²v = 16 + 48 sin²v`. The
length is checked at the point `(u, v) = (1/2, 1)`, and Leonardo gives the antiderivative in `u`:

```scala mdoc:passthrough
lesson.show("nP2 := consolidate(cross(derive(P2, u), derive(P2, v)))",
            "u := 1/2", "v := 1", "norm(nP2) == 2*(1 + 4*cos(1)^2 + 16*sin(1)^2)^(1/2)",
            "unset u", "unset v", "integral(4*u*(1 + c*u^2)^(1/2), u)")
```

Between `u = 0` and `u = 1` that is `4((1 + c)^(3/2) - 1)/(3c)`. Its integral over `v` has no
closed-form antiderivative in sight, so this is a job for the numeric integral:

```scala mdoc:passthrough
lesson.show("integral(4*((17 + 48*sin(v)^2)^(3/2) - 1)/(3*(16 + 48*sin(v)^2)), v, 0, 2*pi)")
```

**3.** A surface is never smaller than its shadow. Each patch of the graph sits above a patch
`dx dy` of the plane, and it is tilted, so it is larger by the factor `1/cos γ`, where `γ` is the
angle between its normal and the `z`-axis (CLP-4, subsection 3.3.2). The two areas are equal
only where the tangent plane is horizontal, `f_x = f_y = 0`, everywhere. In exercise 2, the
shadow is a disc of area `4π`, between a fifth and a quarter of the surface's `53.585`: the
paraboloid climbs steeply near the rim.

```scala mdoc:passthrough
lesson.show("4*pi < 53.585/4", "4*pi > 53.585/5")
```

</details>

## Flux integrals

**Read:** CLP-4,
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_fluxIntegrals.html). Study it
before going on.

**Key idea.**

- The **flux** of `F` through an oriented surface `S` is `∬_S F · n̂ dS`, with `n̂` the unit
  normal on the chosen side. When `F` is the velocity of a fluid, it is the volume crossing `S`
  per unit time, positive in the direction of `n̂` (CLP-4, Lemma 3.4.1).
- With a parametrisation, `n̂ dS = ±(T_u × T_v) du dv` (Equation 3.3.1), so the flux is
  `±∬ F(r(u, v)) · (T_u × T_v) du dv`. The length of the normal cancels: no square root, and the
  integrand is often simple enough to integrate exactly by hand.
- The sign is the orientation: check at one convenient point which way `T_u × T_v` points, and
  change the sign if it is the wrong way. For a closed surface the convention is outward.
- A closed surface made of pieces (a can: side, top and bottom) gives one flux per piece, with
  each piece's own normal, and the total is their sum.
- The usual trap: a flux computed with the normal on the wrong side is the right number with the
  wrong sign.

**Worked example.** CLP-4, Example 3.4.4: the outward flux of `F = (x + y, y + z, x + z)`
through the closed can `x² + y² ≤ 9`, `0 ≤ z ≤ 5`. Start with the side, parametrised by the angle
`t` and the height `h`. *Predict* which way the normal points before you open the block.

```scala mdoc:passthrough
lesson.show("F := [[x + y], [y + z], [x + z]]", "C := [[3*cos(t)], [3*sin(t)], [h]]",
            "nC := consolidate(cross(derive(C, t), derive(C, h)))")
```

At `t = 0` the point is `(3, 0, h)` and the normal is `(3, 0, 0)`: away from the axis, outward,
as wanted. The bindings put `F` on the side; `expand` shows the integrand:

```scala mdoc:passthrough
lesson.show("x := 3*cos(t)", "y := 3*sin(t)", "z := h", "expand dot(F, nC)",
            "unset x", "unset y", "unset z")
```

By hand: `9 cos²t + 9 sin²t` is 9, so the integrand is `9 + 9 sin t cos t + 3h sin t`. Its
antiderivative in `t` is `9t + (9/2) sin²t - 3h cos t`; between 0 and 2π the last two terms come
back to where they started, so the inner integral is `18π` at every height. `derive` checks the
antiderivative (the two sides it echoes agree term by term), and the integral over the height
does the rest:

```scala mdoc:passthrough
lesson.show("derive(9*t + 9/2*sin(t)^2 - 3*h*cos(t), t) == 9 + 9*sin(t)*cos(t) + 3*h*sin(t)",
            "18*pi*integral(1, h, 0, 5)")
```

The side contributes `90π`, as in CLP. On the top, `z = 5` and `n̂ = k`, so `F · n̂ = x + 5`;
in polar coordinates over the disc of radius 3 ([CA 10A](../10a/)) the integrand is
`(r cos t + 5) r`. Take `t` first: the antiderivative `r² sin t + 5rt` gives `10πr` between 0
and 2π, and one integral in `r` is left:

```scala mdoc:passthrough
lesson.show("derive(r^2*sin(t) + 5*r*t, t) == (r*cos(t) + 5)*r", "10*pi*integral(r, r, 0, 3)")
```

That is `45π`. On the bottom, `z = 0` and `n̂ = -k`, so `F · n̂ = -x`, which integrates to 0
over the disc by symmetry. In the same order, the antiderivative of `-r² cos t` in `t` is
`-r² sin t`, which is 0 at both ends, so the inner integral is already 0 for every `r`:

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
3. *Explain why.* The upward flux of the constant field `(0, 0, 1)` is `π` both through the unit
   disc in the plane `z = 0` and through the dome `z = 1 - x² - y²`, `z ≥ 0`, which has the same
   edge. Why the same? And why does the field `(0, 0, z)` give `0` through the disc but not through
   the dome? (APEX, Example 15.6.7.) The dome is defined as `Pb`.

```scala mdoc:passthrough
lesson.prepare("E := [[2*cos(q)*sin(p)], [3*sin(q)*sin(p)], [cos(p)]]",
               "Fe := [[x^4], [2*y^2], [z]]", "Pb := [[u*cos(v)], [u*sin(v)], [1 - u^2]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The flux is `4`. The plane is the graph `z = 2 - x - y`, so
`n̂ dS = (1, 1, 1) dx dy` (CLP-4, Equation 3.3.2), and `F · (1, 1, 1) = x + y + z = 2` on the
plane. The shadow is the triangle `x, y ≥ 0`, `x + y ≤ 2`, of area 2, so the flux is `2 · 2`:

```scala mdoc:passthrough
lesson.show("integral(integral(2, y, 0, 2 - x), x, 0, 2)")
```

**2.** The flux is `4π`. The normal `T_φ × T_θ` has third entry `6 sin φ cos φ`, positive for
`0 < φ < π/2`, so it points up, as wanted:

```scala mdoc:passthrough
lesson.show("nE := consolidate(cross(derive(E, p), derive(E, q)))",
            "x := 2*cos(q)*sin(p)", "y := 3*sin(q)*sin(p)", "z := cos(p)", "expand dot(Fe, nE)",
            "unset x", "unset y", "unset z")
```

Take `θ` first. The antiderivatives of `cos⁵θ` and `sin³θ`, which Leonardo gives below, are
made of `sin θ` and `cos θ` alone, so they are the same at 0 and 2π and those terms contribute
nothing. The last two terms add up to `6 sin φ cos²φ`, which does not depend on `θ`, so the
inner integral is `12π sin φ cos²φ`, the one term CLP keeps:

```scala mdoc:passthrough
lesson.show("integral(cos(q)^5, q)", "integral(sin(q)^3, q)",
            "12*pi*integral(sin(p)*cos(p)^2, p, 0, pi/2)")
```

**3.** Through the disc, `(0, 0, 1) · k = 1`, so the flux is the disc's area, `π`. Through the
dome, the normal `T_u × T_v` has third entry `u`, so the integrand is `u` and the flux is `π`
again. The field is a steady flow straight up, created and destroyed nowhere, so whatever
crosses the disc must cross the dome too. `(0, 0, z)` is `0` on the disc, but it grows with
height, so fluid is created between the disc and the dome, and the dome lets out `π/2` that the
disc never saw. [CA 11D](../11d/) turns this bookkeeping into the divergence theorem. Leonardo
answers the two dome integrals as decimals, with a note: `3.14159` and `1.5708`, `π` and `π/2`.

```scala mdoc:passthrough
lesson.show("nPb := consolidate(cross(derive(Pb, u), derive(Pb, v)))",
            "integral(integral(dot([[0], [0], [1]], nPb), u, 0, 1), v, 0, 2*pi)",
            "z := 1 - u^2", "integral(integral(dot([[0], [0], [z]], nPb), u, 0, 1), v, 0, 2*pi)",
            "unset z")
```

</details>

## Where the habit fails

The habit: take the two tangent vectors in the order the parameters were named, and cross them.
The order decides the sign. On the unit sphere, with `p` the angle from the north pole and `q`
the angle around the axis, compute both orders, and look at them at the point `(1, 0, 0)`, where
`p = π/2` and `q = 0`. *Predict* which one points outward.

```scala mdoc:passthrough
lesson.show("U := [[sin(p)*cos(q)], [sin(p)*sin(q)], [cos(p)]]",
            "nOut := consolidate(cross(derive(U, p), derive(U, q)))",
            "nIn := consolidate(cross(derive(U, q), derive(U, p)))",
            "p := pi/2", "q := 0", "nOut", "nIn", "unset p", "unset q")
```

`T_φ × T_θ` points outward and
`T_θ × T_φ` inward. The outward flux of the position field
`(x, y, z)` through the unit sphere is its area, `4π`, because on the sphere the field is the
unit outward normal itself. With the other order the same computation gives `-4π`. `simplify`
reduces the two integrands to `sin³φ + cos²φ sin φ` and its opposite, that is `sin φ` and
`-sin φ`, the same at every `θ`, so the inner integral over `θ` is `2π` times each:

```scala mdoc:passthrough
lesson.show("x := sin(p)*cos(q)", "y := sin(p)*sin(q)", "z := cos(p)",
            "simplify dot([[x], [y], [z]], nOut)", "simplify dot([[x], [y], [z]], nIn)",
            "unset x", "unset y", "unset z",
            "2*pi*integral(sin(p), p, 0, pi)", "2*pi*integral(-sin(p), p, 0, pi)")
```

A surface integral `∬ ρ dS` uses `|T_u × T_v|` and never notices the order; a flux does. Before
integrating, evaluate the normal at one point where its direction is obvious.

## Recall

Close this page and write down, without looking:

1. how to get a normal vector from a parametrisation, and from an equation `G(x, y, z) = K`;
2. the formula for `dS` with a parametrisation, and for a graph `z = f(x, y)`;
3. the flux integral as a double integral over the parameters, and why it needs no square root;
4. how to make sure a flux has the right sign.

<details markdown="1">
<summary>Compare with</summary>

1. `n = T_u × T_v`, the cross product of the two partial derivatives of `r(u, v)`; for a level
   surface, `n = ∇G`. Either may be zero at a bad point, and either may be reversed.
2. `dS = |T_u × T_v| du dv`; for a graph, `dS = √(1 + f_x² + f_y²) dx dy`.
3. `∬ F(r(u, v)) · (T_u × T_v) du dv`, up to sign. `n̂ dS` is the normal itself times
   `du dv`: the unit normal's division by the length and `dS`'s multiplication by it cancel.
4. Evaluate `T_u × T_v` at one point where the wanted side is obvious, and change the sign if it
   points the other way; for a closed surface, outward.

</details>

## Mixed practice

1. A thin sheet is the part of the plane `2x + y + z = 3` above the triangle bounded by the axes
   and `y = 2 - 2x`, with density `x² + 5y + z`. Parametrise it by
   `(u, v(2 - 2u), 3 - 2u - v(2 - 2u))`, `0 ≤ u, v ≤ 1`, and find its mass. (APEX, Example
   15.6.2.)
2. Find the flux of `F = (1, x, -y)` through the same sheet, with the normal `T_u × T_v`.
   (APEX, Example 15.6.5.)
3. Find the area of the torus made by rotating the circle `(x - 2)² + z² = 1` about the
   `z`-axis, with the parametrisation of CLP-4, Example 3.1.5. (CLP-4, section 3.3,
   exercise 12, with `R = 2` and `r = 1`.)
4. Find the outward flux of the rotating field `F = (-y, x, 0)` through the side of the cylinder
   `x² + y² = 1`, `0 ≤ z ≤ 1`, and the work it does once around the circle `x² + y² = 1`,
   `z = 0`, anticlockwise ([CA 11B](../11b/)). Why is one zero and the other not?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The mass is `31/√6`, about `12.656`. The normal is `(4 - 4u, 2 - 2u, 2 - 2u)`, of length
`2√6 (1 - u)`, which does not depend on `v`. The parameters run over a square, so take `v`
first: Leonardo gives the antiderivative of the density in `v`, which between 0 and 1 is
`u² - 6u + 7`, and one integral in `u` is left. In exact mode it comes back as the surd `31√6/6`, which is `31/√6`, as the
last line shows:

```scala mdoc:passthrough
lesson.show("T := [[u], [v*(2 - 2*u)], [3 - 2*u - v*(2 - 2*u)]]",
            "nT := consolidate(cross(derive(T, u), derive(T, v)))", "expand nT",
            "x := u", "y := v*(2 - 2*u)", "z := 3 - 2*u - v*(2 - 2*u)",
            "integral(x^2 + 5*y + z, v)",
            "integral(2*6^(1/2)*(1 - u)*(u^2 - 6*u + 7), u, 0, 1)", "31/6^(1/2)")
```

**2.** The flux is `5/3`. The bindings of exercise 1 still hold, so `F` is already on the
sheet. The integrand is a polynomial in `u` and `v`, and `1.66667` is the decimal of `5/3`:

```scala mdoc:passthrough
lesson.show("integral(integral(dot([[1], [x], [-y]], nT), u, 0, 1), v, 0, 1)",
            "unset x", "unset y", "unset z")
```

**3.** The area is `8π²`, about `78.957`. With `a` the angle around the small circle and `b` the
angle around the axis, the torus is `((2 + cos a) cos b, (2 + cos a) sin b, sin a)`, and
`|T_a × T_b| = 2 + cos a`, which does not depend on `b`, so the area is
`2π ∫₀^{2π} (2 + cos a) da`. The antiderivative is `2a + sin a`, so the integral is `4π` and the
area `2π · 4π`. Leonardo prints that definite integral as the decimal `12.56637`, without a note;
it is `4π`:

```scala mdoc:passthrough
lesson.show("Tor := [[(2 + cos(a))*cos(b)], [(2 + cos(a))*sin(b)], [sin(a)]]",
            "nTor := consolidate(cross(derive(Tor, a), derive(Tor, b)))",
            "integral(2 + cos(a), a)", "integral(2 + cos(a), a, 0, 2*pi)")
```

**4.** The flux is `0` and the work is `2π`. On the cylinder the outward normal is
`(cos t, sin t, 0)` and `F = (-sin t, cos t, 0)`: the field runs around the cylinder, tangent to
it, and never crosses it (CLP-4's vortex, Example 3.4.3). Along the circle the field points the
way you walk, so the work adds up, to the decimal `6.28319` of `2π`:

```scala mdoc:passthrough
lesson.show("Cy := [[cos(t)], [sin(t)], [h]]",
            "nCy := consolidate(cross(derive(Cy, t), derive(Cy, h)))",
            "x := cos(t)", "y := sin(t)", "expand dot([[-y], [x], [0]], nCy)",
            "integral(dot([[-y], [x], [0]], derive(Cy, t)), t, 0, 2*pi)", "unset x", "unset y")
```

</details>

## More practice

CLP-4's exercises at the end of
[section 3.2](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_tangentPlanes.html), Stage 1
and Stage 2, and of
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_surfaceIntegrals.html),
numbers 4 to 7 (surface integrals and areas) and 16, 18, 23 and 24 (flux). The answers are in
the book's appendix.

## Next

[CA 11D](../11d/) defines the divergence and the curl, and turns this lesson's flux integrals
into the integral theorems: the flux out of a closed surface from the divergence inside it, and
the work around a closed curve from the flux of the curl through any surface it bounds.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus* (University of British
Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and
is shared under the same licence. The worked examples and some exercises take their numbers from
CLP-4: Examples 3.1.3, 3.1.5, 3.2.2, 3.2.3, 3.3.6, 3.3.9, 3.4.3, 3.4.4 and 3.4.5, and exercises
6, 12 and 28 of section 3.3. Examples 15.5.21, 15.6.2, 15.6.5 and 15.6.7 come from Hartman et
al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)). **Changes:** the
computations are done with Leonardo, and the prose is this course's own; no passage of either
book is reproduced. The warm-up, the remaining exercises and the solutions are the course's own.
The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
