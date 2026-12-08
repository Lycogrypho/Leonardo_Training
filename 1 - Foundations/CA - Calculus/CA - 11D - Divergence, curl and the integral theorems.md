---
title: "CA 11D - Divergence, curl and the integral theorems"
permalink: /ca/11d/
nav_order: 28
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 11D - Divergence, curl and the integral theorems

**Goal:** compute the divergence, the curl and the Laplacian in Cartesian, cylindrical and
spherical coordinates, and check the divergence theorem, Green's theorem and Stokes' theorem by
computing both sides of each.

**Before you start**

- **Prerequisites:** [CA 11C](../11c/) (flux integrals), [CA 11B](../11b/) (line integrals and
  the curl test) and [CA 10B](../10b/) (triple integrals in cylindrical and spherical
  coordinates).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus*,
  [section 4.1, Gradient, divergence and curl](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_graadDivCurl.html),
  [section 4.2, The divergence theorem](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_divergenceThm.html)
  (its optional subsections 4.2.1, 4.2.4 and 4.2.5, on the heat equation, torque and Poisson's
  equation, may wait),
  [section 4.3, Green's theorem](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_GreenThm.html),
  and [section 4.4, Stokes' theorem](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_StokesThm.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [15.2 Vector fields](https://opentext.uleth.ca/apex-calculus/sec_vector_fields.html) (its
  divergence and curl),
  [15.4 Flow, flux, Green's theorem and the divergence theorem](https://opentext.uleth.ca/apex-calculus/sec_greensthm.html)
  and [15.7 The divergence theorem and Stokes' theorem](https://opentext.uleth.ca/apex-calculus/sec_stokes_divergence.html).
- **Time:** three sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`div`, `curl` and `laplacian`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus),
with the keywords `cylindrical` and `spherical`, alongside `grad`;
[`consolidate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment) to store a
computed field; and, from [CA 11C](../11c/), `cross`, `dot` and the iterated
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Find the upward flux of `F = (0, 0, 3)` through the disc `x² + y² ≤ 4` in the plane `z = 1`.
2. Is `F = (y, x, 0)` conservative? If so, give a potential.
3. Find the volume of the ball of radius 2 with a triple integral in spherical coordinates.

<details markdown="1">
<summary>Answers</summary>

1. `12π`: `F · k = 3` everywhere on the disc, whose area is `4π` ([CA 11C](../11c/)).
2. Yes: its curl is `(0, 0, 1 - 1) = 0` on all of space, and `xy` is a potential
   ([CA 11B](../11b/)).
3. `32π/3`: `∫₀^{2π} ∫₀^π ∫₀² ρ² sin φ dρ dφ dθ = 2π · 2 · 8/3` ([CA 10B](../10b/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

This is the last lesson of the course, and it ties the last four together. The divergence of a
field measures how much fluid is created at a point; the curl measures how fast a tiny paddle
wheel would spin there. The integral theorems then say that you can learn about the inside of a
region from its boundary, or the other way round: the flux out of a closed surface equals the
divergence added up inside (the divergence theorem), and the work around a closed curve equals
the flux of the curl through any surface the curve bounds (Stokes' theorem, and Green's theorem
in the plane). Each side is an integral from [CA 10A](../10a/) to [CA 11C](../11c/), and Leonardo
computes or checks both. Fluid flow, electromagnetism and heat conduction are written in this
language.

Think of a field of sprinklers behind a fence. An inspector walks along the fence and measures
all the water that leaves across it; the farmer, inside, adds up what each sprinkler gives. They
get the same number: that is the divergence theorem. The bookkeeping has one condition. If the
inspector measures water leaving a field where no sprinkler is to be seen, there is a source the
farmer has not counted: a spring at a single point, where the field is not defined.

![Two panels. Left: an inspector with a clipboard stands at the fence of a field with three sprinklers and says she measured everything that leaves across the fence; the farmer, among the sprinklers, answers that he added up his sprinklers and got the same number. Right: the field has no sprinklers, but water still leaves across the fence; the inspector asks where it comes from, and the farmer points at a spring bubbling up at one point in the middle.](CA%20-%2011D%20-%20Comic.svg)

The lesson has three cycles: **divergence, curl and the Laplacian**, **the divergence theorem**,
and **Green's and Stokes' theorems**. A last section shows the spring: a field whose divergence is
zero wherever it is defined, and whose flux is not.

## Divergence, curl and the Laplacian

**Read:** CLP-4,
[section 4.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_graadDivCurl.html). Study it
before going on.

**Key idea.**

- `div F = ∇ · F = ∂F₁/∂x + ∂F₂/∂y + ∂F₃/∂z` is a number at each point: the rate at which
  fluid leaves a small sphere, per unit volume (CLP-4, Equation 4.1.19).
- `curl F = ∇ × F` is a vector at each point: a paddle wheel with axle along `n̂` spins at
  `½ (curl F) · n̂` (Equation 4.1.24). The Laplacian is `∇²f = div grad f`.
- Two identities hold for every smooth field: `curl grad f = 0` and `div curl F = 0` (Theorem
  4.1.7). So a field with nonzero divergence is not a curl, and one with nonzero curl is not a
  gradient.
- In cylindrical and spherical coordinates the components are taken along the unit vectors
  `r̂, θ̂, ẑ` and `r̂, θ̂, φ̂`, and the formulas change. Leonardo's `spherical` takes the angle
  from the north pole **second** (the order used in physics); that is the angle CLP calls `φ`.
- The usual trap: Leonardo's curvilinear answers are quotients it does not cancel. Evaluate one
  at a point to see its value.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

A field is a column, and the coordinates follow it, in order. CLP-4, Examples 4.1.21 and 4.1.27:
the position field `(x, y, z)` and the rotation `(-y, x, 0)`. *Predict* a divergence and a curl.

```scala mdoc:passthrough
lesson.show("div([[x], [y], [z]], x, y, z)", "curl([[-y], [x], [0]], x, y, z)")
```

The position field is a source of strength 3 everywhere; the rotation spins a paddle wheel with a
vertical axle at `½ · 2 = 1` radian per unit time, its own angular speed. The two identities,
on fields of your own choosing; `:=` stores a field to reuse it
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("f := x^2*y*z^3", "curl(grad(f, x, y, z), x, y, z)",
            "F := [[x*y^2], [y*z^2], [z*x^2]]", "div(curl(F, x, y, z), x, y, z)")
```

CLP-4, Example 4.1.14 finds a **vector potential** for `B = (yz, zx, xy)`: a field `A` with
`curl A = B`. Leonardo's curl of CLP's `A` is right but unsimplified, so the second line
subtracts `B` and multiplies out; the third line checks the screening test, `div B = 0`
(Theorem 4.1.12):

```scala mdoc:passthrough
lesson.show("B := [[y*z], [z*x], [x*y]]", "A := [[x*z^2/2], [x^2*y/2 - y*z^2/2], [0]]",
            "curl(A, x, y, z)", "expand curl(A, x, y, z) - B", "div(B, x, y, z)")
```

Now other coordinates. The rotation `(-y, x, 0)` is `r θ̂` in cylindrical coordinates: the
components `(0, r, 0)` in the order `(r, θ, z)`. The position field is `r r̂` in spherical
coordinates, `(r, 0, 0)`. Here `t` is the angle from the north pole and `p` the angle around the
axis:

```scala mdoc:passthrough
lesson.show("curl([[0], [r], [0]], r, t, z, cylindrical)", "div([[r], [0], [0]], r, t, p, spherical)",
            "simplify div([[r], [0], [0]], r, t, p, spherical)")
```

The curl is `2r/r` along `ẑ`, that is `2k` as in Cartesian coordinates. The divergence is
`(2r² sin t + r² sin t)/(r² sin t)`, which is 3: `div` does not cancel the common factor, and
`simplify` does. The point source `r̂/r²`, the field of a charge, and the potential `1/r` both give
quotients that are zero; binding `r` and `t` to numbers shows it.
Leonardo computes the divergence and the Laplacian before it substitutes the bindings:

```scala mdoc:passthrough
lesson.show("V := div([[1/r^2], [0], [0]], r, t, p, spherical)",
            "L := laplacian(1/r, r, t, p, spherical)",
            "r := 2", "t := 1", "V", "L", "unset r", "unset t")
```

Both vanish, away from the origin where they are defined. Keep the point source in mind: it
returns in "Where the habit fails".

**Your turn.**

1. *By hand, then check.* Find the divergence and the curl of
   `F = (x² + y + z, -x - z, x + y)`. (APEX, Example 15.2.10, first field.)
2. *With the tool.* Check that `A = (z² - 2xz, x² - 2xz, 0)` is a vector potential for
   `B = (2x, 2z - 2x, 2x - 2z)`, and that `B` passes the screening test. (CLP-4, Example 4.1.15.)
   The link below opens the REPL with them defined as `A2` and `B2`.
3. *Explain why.* Why is the position field `(x, y, z)` not the curl of any field?

```scala mdoc:passthrough
lesson.prepare("A2 := [[z^2 - 2*x*z], [x^2 - 2*x*z], [0]]", "B2 := [[2*x], [2*z - 2*x], [2*x - 2*z]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `div F = 2x` and `curl F = (2, 0, -2)`. The divergence is `2x + 0 + 0`. The curl is
`(∂F₃/∂y - ∂F₂/∂z, ∂F₁/∂z - ∂F₃/∂x, ∂F₂/∂x - ∂F₁/∂y) = (1 + 1, 1 - 1, -1 - 1)`, the same
at every point:

```scala mdoc:passthrough
lesson.show("div([[x^2 + y + z], [-x - z], [x + y]], x, y, z)",
            "curl([[x^2 + y + z], [-x - z], [x + y]], x, y, z)")
```

**2.** `curl A2 = B2` and `div B2 = 0`. The curl's entries are
`(0 + 2x, 2z - 2x - 0, 2x - 2z - 0)`:

```scala mdoc:passthrough
lesson.show("curl(A2, x, y, z)", "expand curl(A2, x, y, z) - B2", "div(B2, x, y, z)")
```

**3.** Because its divergence is 3, not 0. If it were `curl A` for some smooth `A`, its divergence
would be `div curl A = 0` (Theorem 4.1.7). The worked example computed that divergence: a field
with sources is never a curl.

</details>

## The divergence theorem

**Read:** CLP-4,
[section 4.2](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_divergenceThm.html), at least
up to Example 4.2.7. Study it before going on.

**Key idea.**

- For a bounded solid `V` with outward unit normal `n̂` on its boundary `∂V`, and `F` with
  continuous first partial derivatives on all of `V`:
  `∬_{∂V} F · n̂ dS = ∭_V div F dV` (CLP-4, Theorem 4.2.2).
- Use it to replace a hard flux by an easy volume integral, or the reverse.
- An open surface can be closed with flat caps: the flux through the surface is the volume
  integral minus the flux through the caps, each cap with its outward normal (Example 4.2.5).
- The usual trap: the theorem needs `F` smooth at **every** point of `V` (Warning 4.2.3).

**Worked example.** CLP-4, Example 4.2.5: the outward flux of
`F = (3x, 5y + e^{cos x}, z)` through the side of the cone `x² + y² = z²`, `1 ≤ z ≤ 2`. Closed
with the discs at `z = 1` and `z = 2`, the side bounds the solid
`V = {x² + y² ≤ z², 1 ≤ z ≤ 2}`. *Predict* the divergence.

```scala mdoc:passthrough
lesson.show("G := [[3*x], [5*y + exp(cos(x))], [z]]", "div(G, x, y, z)",
            "integral(9*pi*z^2, z, 1, 2)", "21*pi", "integral(9*pi*z^2, z, 1, 2) == 21*pi")
```

The divergence is 9: `e^{cos x}` does not depend on `y`. The slice of `V` at height `z` is a disc
of area `πz²`, so `∭_V 9 dV = 9 · 7π/3 = 21π`. The caps, by hand: on the top, `z = 2`, `n̂ = k`
and `F · n̂ = 2` over a disc of area `4π`, so `8π`; on the bottom, `z = 1`, `n̂ = -k` and
`F · n̂ = -1` over a disc of area `π`, so `-π`. The side gets the rest:
`21π - 8π - (-π) = 14π`.

Now the other side of the theorem: the flux through the side computed directly, as in
[CA 11C](../11c/). With `z` and the angle `t` as parameters the cone is `(z cos t, z sin t, z)`;
the coordinate `z` is its own parameter, so only `x` and `y` need binding. Check the normal at
`z = 1`, `t = 0` first:

```scala mdoc:passthrough
lesson.show("K := [[z*cos(t)], [z*sin(t)], [z]]", "nK := cross(derive(K, z), derive(K, t))",
            "z := 1", "t := 0", "nK", "unset z", "unset t")
```

At `(1, 0, 1)`, `(-1, 0, 1)` points up and toward the axis, into `V`. The outward normal is
`-nK`. Leonardo leaves a nested `integral` like this one unevaluated, so the inner integral, over
`t`, goes by hand, as in CLP: Leonardo expands the integrand, gives the antiderivative of its
polynomial part, and does the last integral:

```scala mdoc:passthrough
lesson.show("x := z*cos(t)", "y := z*sin(t)", "expand dot(G, -nK)",
            "integral(2*z^2*cos(t)^2 + 4*z^2*sin(t)^2, t)", "pi*integral(6*z^2, z, 1, 2)",
            "unset x", "unset y")
```

The term `z sin t e^{cos(z cos t)}` has no elementary antiderivative, but `t → 2π - t` changes its
sign, so it integrates to 0 over a full turn. In the antiderivative of the rest the `sin t cos t`
terms vanish at both ends, and `t = 2π` leaves `2z²π + 4z²π = 6πz²`. Both sides give `14π`; the
theorem never met the exponential term, which the direct route removed only by symmetry.

**Your turn.**

1. *By hand, then check.* The solid `D` lies under the paraboloid `z = 1 - x² - y²` and above the
   `xy`-plane. Find the outward flux of `F = (0, 0, z)` through its boundary, and then through the
   dome alone. (APEX, Example 15.7.4.)
2. *With the tool.* Find the outward flux of `F = (x²y, 2yz, x²z³)` through the surface of the
   cube `-1 ≤ x, y, z ≤ 1`. (APEX, Example 15.7.8.) The link below opens the REPL with the field
   defined as `H`.
3. *Explain why.* CLP-4, Example 4.2.4 uses
   `F = (xz², x²y - z³, 2xy + y²z + e^{cos y})` on the solid half-ball `x² + y² + z² ≤ a²`,
   `z ≥ 0`. Why does the term `e^{cos y}` not matter? Find the outward flux for `a = 1`. The field
   is defined as `J`.

```scala mdoc:passthrough
lesson.prepare("H := [[x^2*y], [2*y*z], [x^2*z^3]]",
               "J := [[x*z^2], [x^2*y - z^3], [2*x*y + y^2*z + exp(cos(y))]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** Both fluxes are `π/2`. `div F = 1`, so the flux out of `D` is its volume; in cylindrical
coordinates, `∫₀^{2π} ∫₀¹ (1 - r²) r dr dt = 2π · 1/4 = π/2`. On the bottom disc `z = 0`, so
`F = 0` there and the disc contributes nothing: the dome carries all of it, as
[CA 11C](../11c/) found by parametrising it. Leonardo answers the volume as the decimal `1.5708`,
that of `π/2`.

```scala mdoc:passthrough
lesson.show("integral(integral(integral(r, z, 0, 1 - r^2), r, 0, 1), t, 0, 2*pi)")
```

**2.** The flux is `8/3`, from one triple integral instead of six faces. The divergence is
`2xy + 2z + 3x²z²`, with antiderivative `x²y + 2zx + x³z²` in `x`; from `x = -1` to `1` that
gives `(y + 2z + z²) - (y - 2z - z²) = 4z + 2z²`. It does not depend on `y`, so `-1 ≤ y ≤ 1`
doubles it, to `8z + 4z²`. `consolidate` stores the computed divergence, the second line checks
the antiderivative, and the third does the last integral:

```scala mdoc:passthrough
lesson.show("dH := consolidate(div(H, x, y, z))",
            "expand derive(x^2*y + 2*z*x + x^3*z^2, x) - dH", "integral(8*z + 4*z^2, z, -1, 1)")
```

Or by symmetry: `2xy` and `2z` are odd, so they integrate to 0 over the cube, and
`∭ 3x²z² dV = 3 · 2/3 · 2 · 2/3 = 8/3`.

**3.** The term `e^{cos y}` sits in the third component, which the divergence differentiates
with respect to `z` only, and it does not depend on `z`. So `div F = z² + x² + y² = ρ²`, and the
flux is `∫₀^{2π} ∫₀^{π/2} ∫₀^a ρ² · ρ² sin φ dρ dφ dθ = 2πa⁵/5`, `2π/5` for `a = 1`. Here
`p` stands for `ρ`, `w` for `φ` and `q` for `θ`:

```scala mdoc:passthrough
lesson.show("div(J, x, y, z)", "integral(integral(integral(p^4*sin(w), p, 0, 1), w, 0, pi/2), q, 0, 2*pi)",
            "2*pi/5", "integral(integral(integral(p^4*sin(w), p, 0, 1), w, 0, pi/2), q, 0, 2*pi) == 2*pi/5")
```

</details>

## Green's and Stokes' theorems

**Read:** CLP-4,
[section 4.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_GreenThm.html) and
[section 4.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_StokesThm.html), with
subsection 4.4.1; the optional subsection 4.4.2, on Faraday's law, may wait. Study them before
going on.

**Key idea.**

- **Stokes:** for an oriented surface `S` with boundary curve `∂S`,
  `∮_{∂S} F · dr = ∬_S (curl F) · n̂ dS` (CLP-4, Theorem 4.4.1). The orientations match by the
  right-hand rule: walking along `∂S` with your head along `n̂`, the surface is on your left.
- **Green** is the flat case: for a region `R` of the plane with its boundary traversed
  anticlockwise, `∮ F₁ dx + F₂ dy = ∬_R (∂F₂/∂x - ∂F₁/∂y) dA` (Theorem 4.3.2).
- Any two surfaces with the same boundary give the same flux of a curl, so choose the flattest
  one. With `curl F = 0` the work around every closed curve is 0 (Example 4.4.5).
- Green with a field whose `∂F₂/∂x - ∂F₁/∂y` is 1 turns an area into a line integral:
  `Area(R) = ∮ x dy = -∮ y dx` (Corollary 4.3.5).
- The usual traps: the orientation of the curve, and a field that is undefined somewhere inside
  (Example 4.3.7).

**Worked example.** Green first, on CLP-4, Example 4.3.4: `F = (x - xy, y³ + 1)` around the
rectangle `1 ≤ x ≤ 2`, `0 ≤ y ≤ 1`, anticlockwise. *Predict* the integrand of the double
integral.

```scala mdoc:passthrough
lesson.show("P := x - x*y", "Q := y^3 + 1", "derive(Q, x) - derive(P, y)",
            "integral(integral(x, y, 0, 1), x, 1, 2)")
```

The integrand is `x`, written `0 - (-x)`, and the double integral is `1.5`, which the note gives as
`3/2`. The line integral
goes round the four edges. On a horizontal edge `dy = 0` and only `∫ F₁ dx` is left, with `y`
fixed; on a vertical edge only `∫ F₂ dy`, with `x` fixed. The edges in order are the bottom
(`x` from 1 to 2), the right side, the top (`x` from 2 back to 1) and the left side (`y` from 1
back to 0):

```scala mdoc:passthrough
lesson.show("y := 0", "integral(P, x, 1, 2)", "unset y", "x := 2", "integral(Q, y, 0, 1)", "unset x",
            "y := 1", "integral(P, x, 2, 1)", "unset y", "x := 1", "integral(Q, y, 1, 0)", "unset x")
```

`3/2 + 5/4 + 0 - 5/4 = 3/2`: the two sides agree.

Stokes next, on CLP-4, Example 4.4.4: `F = (x + y, 2(x - z), y² + z)` around the triangle
`(2, 0, 0) → (0, 3, 0) → (0, 0, 6) → (2, 0, 0)`. The triangle lies in the plane
`z = 6 - 3x - 2y`, and seen from above it runs anticlockwise, so `n̂` points up:
`n̂ dS = (3, 2, 1) dx dy` ([CA 11C](../11c/)). Its shadow is `0 ≤ x ≤ 2`,
`0 ≤ y ≤ 3 - 3x/2`:

```scala mdoc:passthrough
lesson.show("W := [[x + y], [2*(x - z)], [y^2 + z]]", "CW := curl(W, x, y, z)", "CW",
            "dot(CW, [[3], [2], [1]])", "integral(integral(6*y + 7, y, 0, 3 - 3*x/2), x, 0, 2)")
```

`dot` leaves `(2y + 2)·3 + 0 + 1` unexpanded; it is `6y + 7`, the integrand typed in the last
line, and the flux of the curl is 39. Now the work, one edge at a time, each edge parametrised for
`0 ≤ t ≤ 1` and `F` put on it by binding, as in [CA 11B](../11b/). *Predict* the sign of the
last edge's work.

```scala mdoc:passthrough
lesson.show("R1 := [[2 - 2*t], [3*t], [0]]", "x := 2 - 2*t", "y := 3*t", "z := 0",
            "integral(dot(W, derive(R1, t)), t, 0, 1)",
            "R2 := [[0], [3 - 3*t], [6*t]]", "x := 0", "y := 3 - 3*t", "z := 6*t",
            "integral(dot(W, derive(R2, t)), t, 0, 1)",
            "R3 := [[2*t], [0], [6 - 6*t]]", "x := 2*t", "y := 0", "z := 6 - 6*t",
            "integral(dot(W, derive(R3, t)), t, 0, 1)", "unset x", "unset y", "unset z")
```

`1 + 54 - 16 = 39`, as in CLP. One double integral replaced three line integrals.

**Your turn.**

1. *By hand, then check.* Find the work of `F = (-y, x² + 1)` once anticlockwise around the
   triangle with vertices `(-1, 0)`, `(1, 0)` and `(0, 2)`, by Green's theorem. (APEX, Example
   15.4.7.)
2. *With the tool.* `F = (z - y, -(x + z), -(x + y))` and `C` is the circle where the sphere
   `x² + y² + z² = 4` meets the plane `z = y`, anticlockwise seen from above, parametrised by
   `(2 cos t, √2 sin t, √2 sin t)`. Compute `∮_C F · dr` directly and by Stokes' theorem. (CLP-4,
   Example 4.4.7.) The link below opens the REPL with the field as `M` and the circle as `Cc`.
3. *Explain why.* CLP-4, Example 4.4.5 takes `F = (cos x + y + z, x + z, x + y)` around a curve
   where an ellipsoid meets a paraboloid, and answers 0 without parametrising the curve. Why may
   it? The field is defined as `Ez`.

```scala mdoc:passthrough
lesson.prepare("M := [[z - y], [-(x + z)], [-(x + y)]]",
               "Cc := [[2*cos(t)], [2^(1/2)*sin(t)], [2^(1/2)*sin(t)]]",
               "Ez := [[cos(x) + y + z], [x + z], [x + y]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The work is `2`. `∂F₂/∂x - ∂F₁/∂y = 2x + 1`. The triangle is symmetric about the
`y`-axis, so `∬ 2x dA = 0`, and `∬ 1 dA` is its area, `½ · 2 · 2 = 2`. Sliced horizontally, at
height `y` it runs from `x = y/2 - 1` to `x = 1 - y/2`:

```scala mdoc:passthrough
lesson.show("integral(integral(2*x + 1, x, y/2 - 1, 1 - y/2), y, 0, 2)")
```

**2.** Both ways give `-4√2π`, about `-17.772`. `curl F = 2j`. The flat disc in the plane `z = y`
has the circle as boundary, radius 2 and area `4π`, and its upward unit normal is
`(0, -1, 1)/√2`, so `(curl F) · n̂ = -√2` everywhere on it, and the flux of the curl is
`-√2 · 4π`. Directly:

```scala mdoc:passthrough
lesson.show("curl(M, x, y, z)", "x := 2*cos(t)", "y := 2^(1/2)*sin(t)", "z := 2^(1/2)*sin(t)",
            "integral(dot(M, derive(Cc, t)), t, 0, 2*pi)",
            "integral(dot(M, derive(Cc, t)), t, 0, 2*pi) == -4*2^(1/2)*pi",
            "unset x", "unset y", "unset z", "-4*2^(1/2)*pi")
```

**3.** Because `curl F = 0` on all of space, so by Stokes' theorem the work around any closed
curve is the flux of the zero field through a surface it bounds. Equivalently, `F` is the
gradient of `sin x + xy + xz + yz`, and the work of a gradient around a closed curve is 0
([CA 11B](../11b/)):

```scala mdoc:passthrough
lesson.show("curl(Ez, x, y, z)", "grad(sin(x) + x*y + x*z + y*z, x, y, z)")
```

</details>

## Where the habit fails

The habit: if the divergence is zero, the flux out of every closed surface is zero. Take the point
source `F = r/|r|³`, CLP-4, Example 4.2.7, the `r̂/r²` of the first cycle written in Cartesian
coordinates. Its divergence, at a point of your choice:

```scala mdoc:passthrough
lesson.show("Ps := [[x/(x^2 + y^2 + z^2)^(3/2)], [y/(x^2 + y^2 + z^2)^(3/2)], [z/(x^2 + y^2 + z^2)^(3/2)]]",
            "D := div(Ps, x, y, z)", "x := 1/2", "y := 1/3", "z := 2", "D",
            "unset x", "unset y", "unset z")
```

It is 0 there, and at every point except the origin. *Predict* the outward flux through the unit
sphere, then compute it with the sphere's outward normal from [CA 11C](../11c/). On the unit
sphere `|r| = 1`, so `F` is the point `Sp` itself, the unit outward normal, and
`F · nSp = Sp · nSp`:

```scala mdoc:passthrough
lesson.show("Sp := [[sin(p)*cos(q)], [sin(p)*sin(q)], [cos(p)]]",
            "nSp := consolidate(cross(derive(Sp, p), derive(Sp, q)))",
            "simplify dot(Sp, nSp)", "2*pi*integral(sin(p), p, 0, pi)")
```

`sin³p + cos²p sin p` is `sin p`. It does not depend on `q`, so the integral over `0 ≤ q ≤ 2π`
multiplies it by `2π`, and the last line does the integral over `p`. The flux is `4π`, not 0: the
sphere's area. The divergence theorem does not apply: `F` is undefined at the origin, inside
`V`, and the theorem needs it smooth at every point. The `4π` is the spring at the origin, and
every closed surface around the origin lets out the same `4π` (APEX, Example 15.7.6, finds it
through a cube). In the plane, Green's theorem fails the same way for `(-y, x)/(x² + y²)` around
the origin (CLP-4, Examples 4.3.7 and 4.3.8).

## Recall

Close this page and write down, without looking:

1. what the divergence and the curl measure, and the two identities they obey;
2. the divergence theorem, with its condition;
3. Stokes' theorem and Green's theorem, with the orientation rule;
4. why a field with zero divergence can still have a nonzero flux through a closed surface.

<details markdown="1">
<summary>Compare with</summary>

1. `div F` is the outflow per unit volume at a point, a source strength; `curl F` is a vector,
   and `½ (curl F) · n̂` is the spin of a paddle wheel with axle `n̂`. `curl grad f = 0` and
   `div curl F = 0`.
2. `∬_{∂V} F · n̂ dS = ∭_V div F dV`, with `n̂` outward and `F` smooth at every point of `V`.
3. `∮_{∂S} F · dr = ∬_S (curl F) · n̂ dS`, with `S` on your left as you walk along `∂S` with
   your head along `n̂`. Green is the flat case:
   `∮ F₁ dx + F₂ dy = ∬ (∂F₂/∂x - ∂F₁/∂y) dA`, anticlockwise.
4. The field may be undefined at a point inside, like the point source at the origin. The
   theorem then does not apply, and the flux measures the source hidden there.

</details>

## Mixed practice

1. Find the area enclosed by the curve `r(t) = (t - t³, t²)`, `-1 ≤ t ≤ 1`, as `-∮ y dx`.
   (APEX, Example 15.4.11.)
2. Find the divergence and the curl of `F = (e^{xy}, sin(x + z), x² + y)`. (APEX, Example
   15.2.10, second field.)
3. Compute the Laplacian of `x² + y² + z²` in Cartesian coordinates, and of `r²` in spherical
   coordinates. Should they agree?
4. `F = (2z + sin(x¹⁴⁶), -5z, -5y)`. Find `∮ F · dr` once anticlockwise, seen from above,
   around the circle `x² + y² = 4`, `z = 1`. (CLP-4, Example 4.4.2.)
5. Find the outward flux of the position field `(x, y, z)` through the surface of the box
   `[0, 1] × [0, 2] × [0, 3]`. ([CA 11C](../11c/) would need six faces; CLP-4, section 3.3,
   exercise 16.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The area is `8/15`. With `x = t - t³` and `y = t²`, `-∮ y dx = ∫₋₁¹ -t²(1 - 3t²) dt`, and
`-2/3 + 6/5 = 8/15`. The curve runs anticlockwise, down its left half and up its right one:

```scala mdoc:passthrough
lesson.show("Td := [[t - t^3], [t^2]]", "x := t - t^3", "y := t^2",
            "integral(dot([[-y], [0]], derive(Td, t)), t, -1, 1)", "unset x", "unset y", "8/15")
```

**2.** `div F = y e^{xy}`, and `curl F = (1 - cos(x + z), -2x, cos(x + z) - x e^{xy})`:

```scala mdoc:passthrough
lesson.show("div([[exp(x*y)], [sin(x + z)], [x^2 + y]], x, y, z)",
            "curl([[exp(x*y)], [sin(x + z)], [x^2 + y]], x, y, z)")
```

**3.** Both are 6, and they must agree: `x² + y² + z²` and `r²` are the same function, and the
Laplacian does not depend on the coordinates it is computed in. The spherical answer is the
quotient `(4r² sin t + 2r² sin t)/(r² sin t)`, uncancelled, and `simplify` cancels it:

```scala mdoc:passthrough
lesson.show("laplacian(x^2 + y^2 + z^2, x, y, z)", "laplacian(r^2, r, t, p, spherical)",
            "simplify laplacian(r^2, r, t, p, spherical)")
```

**4.** The work is `0`. `curl F = 2j`, and the flat disc inside the circle has `n̂ = k`, so
`(curl F) · n̂ = 0` at every point. The awkward `sin(x¹⁴⁶)` never has to be integrated:

```scala mdoc:passthrough
lesson.show("curl([[2*z + sin(x^146)], [-5*z], [-5*y]], x, y, z)")
```

**5.** The flux is `18`. `div (x, y, z) = 3`, and the box has volume `1 · 2 · 3 = 6`:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(3, x, 0, 1), y, 0, 2), z, 0, 3)")
```

</details>

## More practice

CLP-4's exercises at the end of
[section 4.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_graadDivCurl.html), and the
Stage 1 and Stage 2 exercises at the end of
[section 4.2](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_divergenceThm.html),
[section 4.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_GreenThm.html) and
[section 4.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_StokesThm.html). For each
theorem, compute both sides of at least one exercise. The answers are in the book's appendix.

## Next

This is the last lesson of CA. The specialization **Dynamics** builds on it. **NM**, Numerical
Methods, shows what floating point does to numeric answers like the ones this course read to
five digits. **DE**, Differential Equations, builds on its derivatives, integrals and series: it
solves equations whose unknown is a function, and checks each answer with the tools used here. The specialization **Signals and
Control** comes after Dynamics, and its transforms are integrals of the kind this course
computed. The divergence and the Laplacian return wherever a quantity flows and is conserved:
heat, charge, fluid.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus* (University of British
Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and
is shared under the same licence. The worked examples and some exercises take their numbers from
CLP-4: Examples 4.1.14, 4.1.15, 4.1.21, 4.1.27, 4.2.4, 4.2.5, 4.2.7, 4.3.4, 4.4.2, 4.4.4, 4.4.5
and 4.4.7, and exercise 16 of section 3.3. Examples 15.2.10, 15.4.7, 15.4.11, 15.7.4, 15.7.6
and 15.7.8 come from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)). **Changes:** the
computations are done with Leonardo, and the prose is this course's own; no passage of either
book is reproduced. The warm-up, the remaining exercises and the solutions are the course's own.
The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
