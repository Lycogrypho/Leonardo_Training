---
title: "CA 11C - Parametrised surfaces and surface integrals"
permalink: /ca/11c/
nav_order: 36
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 11C - Parametrised surfaces and surface integrals

**Goal:** after this lesson you can parametrise a surface and find its normal vector with a
cross product. You can also compute its area, and the integral of a function over it, each as an
iterated integral over the parameters.

**Before you start**

- **Prerequisites:** [CA 11B](../11b/) (vector fields and line integrals),
  [CA 10A](../10a/) (double integrals and polar coordinates), [CA 09B](../09b/) (the gradient)
  and [LA 01C](../../la/01c/) (the cross product).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus*,
  [section 3.1, Parametrized surfaces](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_paramSurfaces.html),
  [section 3.2, Tangent planes](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_tangentPlanes.html),
  and [section 3.3, Surface integrals](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_surfaceIntegrals.html),
  subsections 3.3.1 to 3.3.4. The gravity train of Example 3.3.11 and subsection 3.3.5 are
  optional.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [15.5 Parametrized surfaces and surface area](https://opentext.uleth.ca/apex-calculus/sec_parametric_surfaces.html)
  and [15.6 Surface integrals](https://opentext.uleth.ca/apex-calculus/sec_surface_integral.html),
  up to the flux of a vector field.
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall
  and the mixed practice.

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

Answer on paper before you open the answers.

1. Compute `(1, 2, 0) × (0, 1, 3)`.
2. Compute `∬ (x² + y²) dA` over the disc of radius 3 centred at the origin.
3. `F = (2x, 2y)`. What work does `F` do along any path from `(0, 0)` to `(1, 2)`?

<details markdown="1">
<summary>Answers</summary>

1. The product is `(6, -3, 1)`. Its entries are `2·3 - 0·1`, `0·0 - 1·3` and `1·1 - 2·0`
   ([CA 09B](../09b/)).
2. The integral is `81π/2`. In polar coordinates the integrand is `r²·r`, and
   `2π · 3⁴/4 = 81π/2` ([CA 10A](../10a/)).
3. The work is `5`. `F` is the gradient of `x² + y²`, so the work is the change of that
   potential, `5 - 0` ([CA 11B](../11b/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How do you integrate over a curved sheet? CA 11A and 11B answered the same question for curves.
A curve is a parameter interval bent into space, and every integral along it became an ordinary
integral in the parameter. This lesson does the same for surfaces, one dimension up.

A surface is a rectangle of parameters `(u, v)` bent into space. Its two tangent vectors span a
small parallelogram. Their cross product gives two things at once: the normal direction and the
area of that parallelogram. With it, an area, a mass on a curved sheet or the flow of a fluid
through a membrane becomes a double integral in `u` and `v`. You do the inner integral by hand,
and Leonardo checks it and does the outer one.

This part builds the normal and the area. [CA 11D](../11d/) uses them for the flow through a
surface, the *flux*. The integral theorems of [CA 11E](../11e/) are about the flux.

Think of a fishing net. Laid flat, its meshes are equal little squares, one for each step `du`
and `dv` of the parameters. Bent over a round frame, each mesh becomes a small slanted
parallelogram, and the two tangent vectors `T_u` and `T_v` span it. Their cross product measures
the mesh in one step. Its length is the mesh's area, and its direction is the normal, the way the
mesh faces. The flat net is the rectangle of parameters, and the bent net is the surface. This
part makes the net and measures it, and CA 11D holds it in a flow.

![An old net-maker holds up a flat net of square meshes, one patch tied off with a red ribbon; beside him the same net is stretched over a dome-shaped frame, the ribboned patch now a slanted diamond, and a smiling apprentice holding a ruler talks about it. The caption reads: Same net. Flat, every mesh is a square; bent, every mesh is its own parallelogram.](CA%20-%2011C%20-%20Comic.png)

<!-- Alternative picture: CA - 11C - Comic.svg, the stick-figure version of the same metaphor, with the tangent vectors and the normal. -->

The lesson has two cycles. The first covers parametrised surfaces and their normals, and the
second covers surface integrals.

## Parametrised surfaces and their normals

**Read:** CLP-4,
[section 3.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_paramSurfaces.html) and
[section 3.2](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_tangentPlanes.html). Study
them before going on.

**Key idea.**

- A *parametrised surface* is `r(u, v) = (x(u, v), y(u, v), z(u, v))` for `(u, v)` in a region
  of the plane. A graph `z = f(x, y)` is `r(x, y) = (x, y, f(x, y))`. Spheres, cylinders and
  cones are parametrised by spherical or cylindrical coordinates (CLP-4, Examples 3.1.1 to 3.1.3).
- `T_u = ∂r/∂u` and `T_v = ∂r/∂v` are tangent to the surface. Their cross product
  `n = T_u × T_v` is normal to it wherever it is not zero (CLP-4, Theorem 3.2.1). For a level surface `G(x, y, z) = K`, the
  gradient `∇G` is normal instead.
- A normal need not have length 1, and its opposite is a normal too.
- The usual trap: a parametrisation can look smooth and still give `n = 0` at a point. There the
  surface may have no tangent plane at all.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What are the tangent vectors of a cone? Let's take CLP-4, Example 3.2.2, the cone
`r(u, v) = (u cos v, u sin v, u)`. In Leonardo a point of a surface is a column, and `:=` names it
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). `derive` applied to a column
differentiates each entry. *Predict* the two tangent vectors.

```scala mdoc:passthrough
lesson.show("K := [[u*cos(v)], [u*sin(v)], [u]]", "Tu := derive(K, u)", "Tv := derive(K, v)",
            "Tu", "Tv")
```

Now the normal. `consolidate` stores the vector computed now, not the formula that computes it.
So the echo shows the normal itself (cheatsheet, *Assignment*). `expand` multiplies out its
entries, and `simplify` also applies `cos²v + sin²v = 1`:

```scala mdoc:passthrough
lesson.show("nK := consolidate(cross(Tu, Tv))", "expand nK", "simplify nK")
```

`expand` leaves the last entry as `u cos²v + u sin²v`, and `simplify` reduces it to `u`. The
normal is `(-u cos v, -u sin v, u)`. At the point `(x, y, z)` of the cone, that is `(-x, -y, z)`,
as in CLP. Is there another way to get a normal? The cone is also the level surface
`G = x² + y² - z² = 0`, and its gradient gives a normal from the other direction:

```scala mdoc:passthrough
lesson.show("grad(x^2 + y^2 - z^2, x, y, z)")
```

`∇G = (2x, 2y, -2z)` is `-2` times `(-x, -y, z)`. It lies on the same line, but it points the
opposite way and has a different length. Those are the only ways in which two normals may differ.

**Your turn.**

1. *By hand, then check.* The cylinder `x² + z² = 1` is `r(θ, y) = (cos θ, y, sin θ)` (CLP-4,
   Example 3.1.3). Compute `T_θ × T_y`. Does it point toward the cylinder's axis or away from
   it?
2. *With the tool.* Find a normal vector and the tangent plane to the hyperboloid
   `x² + y² - z² = 1` at `(1, 1, 1)`. (CLP-4, Example 3.2.3, at another point.) The link
   below opens the REPL with `G = x² + y² - z²` defined.
3. *Explain why.* The cone's parametrisation is smooth at `u = 0`, but the cone has no tangent
   plane at its tip. What goes wrong there, in both descriptions of the cone?

```scala mdoc:passthrough
lesson.prepare("Cyl := [[cos(t)], [y], [sin(t)]]", "G := x^2 + y^2 - z^2")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `T_θ × T_y = (-cos θ, 0, -sin θ)`, which points toward the axis. The tangent vectors are
`T_θ = (-sin θ, 0, cos θ)` and `T_y = (0, 1, 0)`. At `θ = 0` the point is `(1, 0, 0)` and the
normal is `(-1, 0, 0)`, back toward the `y`-axis. The opposite order, `T_y × T_θ`, points away
from it. In the REPL, `t` stands for `θ`. Leonardo leaves the zeros and ones of the product in
place:

```scala mdoc:passthrough
lesson.show("cross(derive(Cyl, t), derive(Cyl, y))")
```

**2.** A normal is `(2, 2, -2)`, and the tangent plane is `x + y - z = 1`. The normal is the
gradient of `G` at `(1, 1, 1)`. `N` stores the gradient as a formula. Binding `x`, `y` and `z`
afterwards evaluates it at that point
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). The plane through `(1, 1, 1)` with
that normal is `2(x - 1) + 2(y - 1) - 2(z - 1) = 0`:

```scala mdoc:passthrough
lesson.show("N := grad(G, x, y, z)", "x := 1", "y := 1", "z := 1", "N",
            "unset x", "unset y", "unset z")
```

**3.** Both normals vanish at the tip. `T_u × T_v = (-u cos v, -u sin v, u)` is the zero vector
at `u = 0`. `∇G = (2x, 2y, -2z)` is zero at the origin. So neither description gives a normal
there. Is that only an accident of the formulas? No. Near its tip the cone is a corner, and no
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

- The small patch `du × dv` of the parameter plane becomes a parallelogram on the surface. Its
  sides are `T_u du` and `T_v dv`, and its area is `dS = |T_u × T_v| du dv` (CLP-4,
  Equation 3.3.1).
- So `∬_S ρ dS = ∬ ρ(r(u, v)) |T_u × T_v| du dv`. This is an ordinary double integral over the
  parameters. With `ρ = 1` it is the area of `S`.
- Two special cases are worth knowing by heart. For a graph `z = f(x, y)`,
  `dS = √(1 + f_x² + f_y²) dx dy` (Equation 3.3.2). On a sphere of radius `a`,
  `dS = a² sin φ dθ dφ`.
- To evaluate `ρ(x, y, z)` on the surface, bind `x`, `y` and `z` to the parametrisation with `:=`
  ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), and unset them afterwards.
- The method has three steps. First, simplify `|T_u × T_v|` by hand, because Leonardo leaves the
  square root as it is. Second, do the inner integral by hand and check its antiderivative with
  `derive(F, u) == integrand`. Leonardo echoes the two sides, and you read that they agree. You
  can also get the antiderivative from `integral(integrand, u)`. Third, one
  `integral(g, v, a, b)` does the last single integral, with constant factors such as `2π`
  outside it. A nested `integral` answers some of these integrals, often as a decimal, and leaves
  others unevaluated.
- On a rectangle of parameters you may choose the order. Integrate first in the variable that
  leaves the simplest last integral. An integrand that does not depend on `v` integrates over
  `0 ≤ v ≤ 2π` to `2π` times itself.
- The usual trap is to forget the factor `|T_u × T_v|`. The parameters are not lengths on the
  surface.

**Worked example.** What is the area of a hemisphere of radius `a`? CLP-4, Example 3.3.6 finds
it through the spherical parametrisation. Here `p` stands for the angle `φ` from the north pole,
and `q` stands for `θ`.

```scala mdoc:passthrough
lesson.show("S := [[a*sin(p)*cos(q)], [a*sin(p)*sin(q)], [a*cos(p)]]",
            "nS := consolidate(cross(derive(S, p), derive(S, q)))")
```

By hand, the entries simplify to `a² sin φ (sin φ cos θ, sin φ sin θ, cos φ)`. That is `a sin φ`
times the point itself. Its length is `a² sin φ`, the `dS` above. *Predict* the area for
`a = 2`. The length does not depend on `θ`, so the inner integral over `θ` is `2π a² sin φ`.
One integral over `φ` is left:

```scala mdoc:passthrough
lesson.show("a := 2", "2*pi*a^2*integral(sin(p), p, 0, pi/2)", "unset a")
```

The area is `8π`, which is `2πa²` at `a = 2`, as in CLP. The double integral
`∫₀^{2π} ∫₀^{π/2} a² sin φ dφ dθ` is `2π · a² · 1`.

Now a function that is not constant. CLP-4, Example 3.3.9 integrates `x²y²z²` over the cone
`x² + y² = z²`, `0 ≤ z ≤ 1`. That is the cone of the first cycle, with `u` running from 0 to 1.
Its normal `nK` is already defined. The three bindings put the integrand on the cone. By hand,
`|nK| = √(u² cos²v + u² sin²v + u²) = √2 u`. So the integrand times `|nK|` is
`√2 u⁷ cos²v sin²v`. This is a function of `u` times a function of `v`, so the double integral
is `√2` times two single integrals.

```scala mdoc:passthrough
lesson.show("x := u*cos(v)", "y := u*sin(v)", "z := u", "expand x^2*y^2*z^2",
            "unset x", "unset y", "unset z",
            "integral(u^7, u, 0, 1)", "integral(cos(v)^2*sin(v)^2, v, 0, 2*pi)",
            "2^(1/2)/8*integral(cos(v)^2*sin(v)^2, v, 0, 2*pi) == pi*2^(1/2)/32")
```

The `v` integral comes back as the decimal `0.7854`, with a note. What is it exactly? It is
`π/4`, because `cos²v sin²v = sin²2v/4 = (1 - cos 4v)/8`, and `cos 4v` integrates to 0 over a
full turn. So the integral is `√2 · 1/8 · π/4 = π√2/32`, CLP's exact answer. The last line
compares the two within the tolerance of `==` ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)).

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

**1.** The area is `5√2π`. On the cone, `dS = √2 u du dv`, as in the worked example. It does not
depend on `v`, so the inner integral over `v` is `2π √2 u`. Then
`2π √2 ∫₂³ u du = 2π · √2 · 5/2`. The first line below is Leonardo's last integral, and the
second is the exact value:

```scala mdoc:passthrough
lesson.show("2*pi*integral(2^(1/2)*u, u, 2, 3)", "5*2^(1/2)*pi")
```

**2.** The area is about `53.585`, which matches APEX's `53.59`. Let's work by hand through the
graph `z = x² + 2y²`. Here `f_x = 2x = 4u cos v` and `f_y = 4y = 8u sin v`. In polar coordinates
of radius `2u`, `dx dy = 4u du dv`. So `|T_u × T_v| = 4u √(1 + c u²)`, with
`c = 16 cos²v + 64 sin²v = 16 + 48 sin²v`. The block below checks the length at the point
`(u, v) = (1/2, 1)`, and Leonardo gives the antiderivative in `u`:

```scala mdoc:passthrough
lesson.show("nP2 := consolidate(cross(derive(P2, u), derive(P2, v)))",
            "u := 1/2", "v := 1", "norm(nP2) == 2*(1 + 4*cos(1)^2 + 16*sin(1)^2)^(1/2)",
            "unset u", "unset v", "integral(4*u*(1 + c*u^2)^(1/2), u)")
```

Between `u = 0` and `u = 1` that is `4((1 + c)^(3/2) - 1)/(3c)`. We see no closed-form
antiderivative for its integral over `v`. So we leave this one to the numeric integral:

```scala mdoc:passthrough
lesson.show("integral(4*((17 + 48*sin(v)^2)^(3/2) - 1)/(3*(16 + 48*sin(v)^2)), v, 0, 2*pi)")
```

**3.** A surface is never smaller than its shadow. Each patch of the graph sits above a patch
`dx dy` of the plane. The patch is tilted, so it is larger by the factor `1/cos γ`. Here `γ` is
the angle between its normal and the `z`-axis (CLP-4, subsection 3.3.2). The two areas are equal
only when the tangent plane is horizontal everywhere, that is `f_x = f_y = 0`. In exercise 2 the
shadow is a disc of area `4π`. That is between a fifth and a quarter of the surface's `53.585`,
because the paraboloid climbs steeply near the rim.

```scala mdoc:passthrough
lesson.show("4*pi < 53.585/4", "4*pi > 53.585/5")
```

</details>

## Recall

Close this page and write down, without looking:

1. how to get a normal vector from a parametrisation, and from an equation `G(x, y, z) = K`;
2. the formula for `dS` with a parametrisation, and for a graph `z = f(x, y)`;
3. why a surface integral needs the factor `|T_u × T_v|`, and what it is on a sphere.

<details markdown="1">
<summary>Compare with</summary>

1. `n = T_u × T_v`, the cross product of the two partial derivatives of `r(u, v)`. For a level
   surface, `n = ∇G`. Either may be zero at a bad point, and either may be reversed.
2. `dS = |T_u × T_v| du dv`. For a graph, `dS = √(1 + f_x² + f_y²) dx dy`.
3. The parameters are not lengths on the surface. The patch `du` by `dv` becomes a parallelogram
   of area `|T_u × T_v| du dv`. On a sphere of radius `a`, with `φ` measured from the north pole,
   `dS = a² sin φ dφ dθ`.

</details>

## Mixed practice

1. A thin sheet is the part of the plane `2x + y + z = 3` above the triangle bounded by the axes
   and `y = 2 - 2x`, with density `x² + 5y + z`. Parametrise it by
   `(u, v(2 - 2u), 3 - 2u - v(2 - 2u))`, `0 ≤ u, v ≤ 1`, and find its mass. (APEX, Example
   15.6.2.)
2. Find the area of the torus made by rotating the circle `(x - 2)² + z² = 1` about the
   `z`-axis, with the parametrisation of CLP-4, Example 3.1.5. (CLP-4, section 3.3,
   exercise 12, with `R = 2` and `r = 1`.)
3. Find the area of the part of the plane `z = 2x + 2y` above the square `0 ≤ x, y ≤ 1`, once
   with the area factor of a graph ([CA 10B](../10b/)) and once with `|T_u × T_v|`.
4. Find the work of `F = (y, x)` along the parabola `y = x²` from `(0, 0)` to `(1, 1)`. Why
   would any other path between the two points give the same? ([CA 11B](../11b/))

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, work on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** The mass is `31/√6`, about `12.656`. The normal is `(4 - 4u, 2 - 2u, 2 - 2u)`. Its length
`2√6 (1 - u)` does not depend on `v`. The parameters run over a square, so we take `v` first.
Leonardo gives the antiderivative of the density in `v`. Between 0 and 1 it is `u² - 6u + 7`, and
one integral in `u` is left. In exact mode that integral comes back as the surd `31√6/6`. This is
`31/√6`, as the last line shows:

```scala mdoc:passthrough
lesson.show("T := [[u], [v*(2 - 2*u)], [3 - 2*u - v*(2 - 2*u)]]",
            "nT := consolidate(cross(derive(T, u), derive(T, v)))", "expand nT",
            "x := u", "y := v*(2 - 2*u)", "z := 3 - 2*u - v*(2 - 2*u)",
            "integral(x^2 + 5*y + z, v)",
            "integral(2*6^(1/2)*(1 - u)*(u^2 - 6*u + 7), u, 0, 1)", "31/6^(1/2)",
            "unset x", "unset y", "unset z")
```

**2.** The area is `8π²`, about `78.957`. Let `a` be the angle around the small circle and `b` the
angle around the axis. Then the torus is `((2 + cos a) cos b, (2 + cos a) sin b, sin a)`, and
`|T_a × T_b| = 2 + cos a`. This does not depend on `b`, so the area is
`2π ∫₀^{2π} (2 + cos a) da`. The antiderivative is `2a + sin a`, so the integral is `4π` and the
area is `2π · 4π`. Leonardo prints that definite integral as the decimal `12.56637`, without a
note. It is `4π`:

```scala mdoc:passthrough
lesson.show("Tor := [[(2 + cos(a))*cos(b)], [(2 + cos(a))*sin(b)], [sin(a)]]",
            "nTor := consolidate(cross(derive(Tor, a), derive(Tor, b)))",
            "integral(2 + cos(a), a)", "integral(2 + cos(a), a, 0, 2*pi)")
```

**3.** The area is 3. For the graph `f = 2x + 2y`, `f_x = f_y = 2`. So
`dS = √(1 + 4 + 4) dx dy = 3 dx dy`, over a square of area 1. With `r(u, v) = (u, v, 2u + 2v)`,
the normal is `T_u × T_v = (-2, -2, 1)`, and its length is the same 3:

```scala mdoc:passthrough
lesson.show("Pl := [[u], [v], [2*u + 2*v]]",
            "nPl := consolidate(cross(derive(Pl, u), derive(Pl, v)))",
            "norm(nPl)", "(1 + 2^2 + 2^2)^(1/2)",
            "integral(integral(norm(nPl), u, 0, 1), v, 0, 1)")
```

**4.** The work is 1. On `r(s) = (s, s²)`, `F = (s², s)` and `r′ = (1, 2s)`. So `F · r′ = 3s²`,
and its integral from 0 to 1 is 1. Why would any other path give the same? `F` is the gradient
of `xy`. So along any path the work is the change of `xy` between the ends,
`1 · 1 - 0 · 0 = 1` ([CA 11B](../11b/)):

```scala mdoc:passthrough
lesson.show("C2 := [[s], [s^2]]", "integral(dot([[s^2], [s]], derive(C2, s)), s, 0, 1)",
            "grad(x*y, x, y)")
```

</details>

## More practice

Try CLP-4's exercises at the end of
[section 3.2](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_tangentPlanes.html), Stage 1
and Stage 2. Then try those at the end of
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_surfaceIntegrals.html),
numbers 4 to 7, on surface integrals and areas. The answers are in the book's appendix.

## Next

This lesson gave you the normal of a surface and its area element. [CA 11D](../11d/) turns the
normal into a measure of flow. That measure is the flux of a vector field through a surface,
`∬ F · n̂ dS`, counted on the side the normal points to.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus* (University of British
Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and
is shared under the same licence. The worked examples and some exercises take their numbers from
CLP-4: Examples 3.1.3, 3.1.5, 3.2.2, 3.2.3, 3.3.6 and 3.3.9, and exercises 6 and 12 of
section 3.3. Examples 15.5.21 and 15.6.2 come from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)). **Changes:** the
computations are done with Leonardo, and the prose is this course's own. No passage of either
book is reproduced. The warm-up, the remaining exercises and the solutions are the course's own.
The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
