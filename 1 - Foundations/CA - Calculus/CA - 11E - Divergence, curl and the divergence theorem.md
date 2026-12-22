---
title: "CA 11E - Divergence, curl and the divergence theorem"
permalink: /ca/11e/
nav_order: 38
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 11E - Divergence, curl and the divergence theorem

**Goal:** after this lesson you can compute the divergence, the curl and the Laplacian in
Cartesian, cylindrical and spherical coordinates. You can also check the divergence theorem by
computing both of its sides.

**Before you start**

- **Prerequisites:** [CA 11D](../11d/) (flux integrals), [CA 11B](../11b/) (the curl test) and
  [CA 10C](../10c/) (triple integrals in cylindrical and spherical coordinates).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus*,
  [section 4.1, Gradient, divergence and curl](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_graadDivCurl.html),
  and [section 4.2, The divergence theorem](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_divergenceThm.html).
  Its optional subsections 4.2.1, 4.2.4 and 4.2.5, on the heat equation, torque and Poisson's
  equation, may wait.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [15.2 Vector fields](https://opentext.uleth.ca/apex-calculus/sec_vector_fields.html) for the
  divergence and the curl, and
  [15.7 The divergence theorem and Stokes' theorem](https://opentext.uleth.ca/apex-calculus/sec_stokes_divergence.html)
  for the divergence theorem.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`div`, `curl` and `laplacian`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus),
with the keywords `cylindrical` and `spherical`, alongside `grad`.
[`consolidate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment) stores a
computed field. From [CA 11C](../11c/) you also use `cross`, `dot` and the iterated
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Find the upward flux of `F = (0, 0, 3)` through the disc `x² + y² ≤ 4` in the plane `z = 1`.
2. Is `F = (y, x, 0)` conservative? If so, give a potential.
3. Find the volume of the ball of radius 2 with a triple integral in spherical coordinates.

<details markdown="1">
<summary>Answers</summary>

1. The flux is `12π`. `F · k = 3` everywhere on the disc, and the disc's area is `4π`
   ([CA 11D](../11d/)).
2. Yes. Its curl is `(0, 0, 1 - 1) = 0` on all of space, and `xy` is a potential
   ([CA 11B](../11b/)).
3. The volume is `32π/3`. The integral is
   `∫₀^{2π} ∫₀^π ∫₀² ρ² sin φ dρ dφ dθ = 2π · 2 · 8/3` ([CA 10C](../10c/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Can you learn what happens inside a region by watching only its boundary? This lesson and the
next, the last two of the course, tie the last four together. The *divergence* of a field
measures how much fluid is created at a point. The *curl* measures how fast a tiny paddle wheel
would spin there.

The integral theorems say that you can learn about the inside of a region from its boundary, or
the other way round. The divergence theorem, in this lesson, says that the flux out of a closed
surface equals the divergence added up inside. Stokes' theorem, and Green's theorem in the plane,
say that the work around a closed curve equals the flux of the curl through any surface the curve
bounds. They are in [CA 11F](../11f/). Each side is an integral from [CA 10A](../10a/) to
[CA 11D](../11d/), and Leonardo computes or checks both. Fluid flow, electromagnetism and heat
conduction are written in this language.

Think of a field of sprinklers behind a fence. An inspector walks along the fence and measures
all the water that leaves across it. The farmer, inside, adds up what each sprinkler gives. They
get the same number, and that is the divergence theorem. The fence is the boundary surface, and
the sprinklers are the divergence inside. The bookkeeping has one condition. Suppose the
inspector measures water leaving a field where no sprinkler can be seen. Then there is a source
the farmer has not counted. It is a spring at a single point, where the field is not defined.

![A farmer in a straw hat stands in a round fenced meadow among sprinklers tagged 3, 4 and 5, with a fourth jet of water rising in the far corner, and water trickles out under the fence on every side; an inspector in a raincoat studies a clipboard. The caption reads: What leaves across the fence is what the sources inside give. Count the spring too.](CA%20-%2011E%20-%20Comic.png)

<!-- Alternative picture: CA - 11E - Comic.svg, the stick-figure version of the same metaphor, with the spring in a field of its own. -->

The lesson has two cycles. The first covers divergence, curl and the Laplacian, and the second
covers the divergence theorem. A last section shows the spring. It is a field whose divergence is
zero wherever it is defined, but whose flux is not zero.

## Divergence, curl and the Laplacian

**Read:** CLP-4,
[section 4.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_graadDivCurl.html). Study it
before going on.

**Key idea.**

- `div F = ∇ · F = ∂F₁/∂x + ∂F₂/∂y + ∂F₃/∂z` is a number at each point. It is the rate at
  which fluid leaves a small sphere, per unit volume (CLP-4, Equation 4.1.19).
- `curl F = ∇ × F` is a vector at each point. A paddle wheel with axle along `n̂` spins at
  `½ (curl F) · n̂` (Equation 4.1.24). The *Laplacian* is `∇²f = div grad f`.
- Two identities hold for every smooth field: `curl grad f = 0` and `div curl F = 0` (Theorem
  4.1.7). So a field with nonzero divergence is not a curl, and one with nonzero curl is not a
  gradient.
- In cylindrical and spherical coordinates the components are taken along the unit vectors
  `r̂, θ̂, ẑ` and `r̂, θ̂, φ̂`, and the formulas change. Leonardo's `spherical` takes the angle
  from the north pole second, in the order used in physics. That is the angle CLP calls `φ`.
- The usual trap: Leonardo's answers in these coordinates are quotients it does not cancel.
  Evaluate one at a point to see its value.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start with two fields we can picture. CLP-4, Examples 4.1.21 and 4.1.27 take the position
field `(x, y, z)` and the rotation `(-y, x, 0)`. In Leonardo a field is a column, and the
coordinates follow it, in order. *Predict* a divergence and a curl.

```scala mdoc:passthrough
lesson.show("div([[x], [y], [z]], x, y, z)", "curl([[-y], [x], [0]], x, y, z)")
```

The position field is a source of strength 3 everywhere. The rotation spins a paddle wheel with a
vertical axle at `½ · 2 = 1` radian per unit time, its own angular speed. Next come the two
identities, on fields of your own choosing. `:=` stores a field to reuse it
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("f := x^2*y*z^3", "curl(grad(f, x, y, z), x, y, z)",
            "F := [[x*y^2], [y*z^2], [z*x^2]]", "div(curl(F, x, y, z), x, y, z)")
```

Can a field be the curl of another field? CLP-4, Example 4.1.14 finds a *vector potential* for
`B = (yz, zx, xy)`, that is, a field `A` with `curl A = B`. Leonardo's curl of CLP's `A` is right
but not simplified. So the second line subtracts `B` and multiplies out. The third line checks
the screening test, `div B = 0` (Theorem 4.1.12):

```scala mdoc:passthrough
lesson.show("B := [[y*z], [z*x], [x*y]]", "A := [[x*z^2/2], [x^2*y/2 - y*z^2/2], [0]]",
            "curl(A, x, y, z)", "expand curl(A, x, y, z) - B", "div(B, x, y, z)")
```

Now other coordinates. The rotation `(-y, x, 0)` is `r θ̂` in cylindrical coordinates. Its
components are `(0, r, 0)` in the order `(r, θ, z)`. The position field is `r r̂` in spherical
coordinates, `(r, 0, 0)`. Here `t` is the angle from the north pole, and `p` is the angle around
the axis:

```scala mdoc:passthrough
lesson.show("curl([[0], [r], [0]], r, t, z, cylindrical)", "div([[r], [0], [0]], r, t, p, spherical)",
            "simplify div([[r], [0], [0]], r, t, p, spherical)")
```

The curl is `2r/r` along `ẑ`, that is `2k` as in Cartesian coordinates. The divergence is
`(2r² sin t + r² sin t)/(r² sin t)`, which is 3. `div` does not cancel the common factor, and
`simplify` does. Next, take the point source `r̂/r²`, the field of a charge, and the potential
`1/r`. Both give quotients that are zero, and binding `r` and `t` to numbers shows it. Leonardo
computes the divergence and the Laplacian before it substitutes the bindings:

```scala mdoc:passthrough
lesson.show("V := div([[1/r^2], [0], [0]], r, t, p, spherical)",
            "L := laplacian(1/r, r, t, p, spherical)",
            "r := 2", "t := 1", "V", "L", "unset r", "unset t")
```

Both vanish wherever they are defined, that is, away from the origin. Keep the point source in mind. It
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
`(∂F₃/∂y - ∂F₂/∂z, ∂F₁/∂z - ∂F₃/∂x, ∂F₂/∂x - ∂F₁/∂y) = (1 + 1, 1 - 1, -1 - 1)`. It is the
same at every point:

```scala mdoc:passthrough
lesson.show("div([[x^2 + y + z], [-x - z], [x + y]], x, y, z)",
            "curl([[x^2 + y + z], [-x - z], [x + y]], x, y, z)")
```

**2.** `curl A2 = B2` and `div B2 = 0`. The curl's entries are
`(0 + 2x, 2z - 2x - 0, 2x - 2z - 0)`:

```scala mdoc:passthrough
lesson.show("curl(A2, x, y, z)", "expand curl(A2, x, y, z) - B2", "div(B2, x, y, z)")
```

**3.** Its divergence is 3, not 0. If it were `curl A` for some smooth `A`, its divergence would
be `div curl A = 0` (Theorem 4.1.7). The worked example computed that divergence. A field with
sources is never a curl.

</details>

## The divergence theorem

**Read:** CLP-4,
[section 4.2](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_divergenceThm.html), at least
up to Example 4.2.7. Study it before going on.

**Key idea.**

- Take a bounded solid `V` with outward unit normal `n̂` on its boundary `∂V`. Let `F` have
  continuous first partial derivatives on all of `V`. Then
  `∬_{∂V} F · n̂ dS = ∭_V div F dV` (CLP-4, Theorem 4.2.2).
- Use it to replace a hard flux by an easy volume integral, or the reverse.
- An open surface can be closed with flat caps. The flux through the surface is then the volume
  integral minus the flux through the caps, each cap with its outward normal (Example 4.2.5).
- **The usual trap: the theorem needs `F` smooth at every point of `V`** (Warning 4.2.3).

**Worked example.** Some fluxes are hard to compute directly. CLP-4, Example 4.2.5 asks for the
outward flux of `F = (3x, 5y + e^{cos x}, z)` through the side of the cone `x² + y² = z²`,
`1 ≤ z ≤ 2`. Let's close the side with the discs at `z = 1` and `z = 2`. Then it bounds the
solid `V = {x² + y² ≤ z², 1 ≤ z ≤ 2}`. *Predict* the divergence.

```scala mdoc:passthrough
lesson.show("G := [[3*x], [5*y + exp(cos(x))], [z]]", "div(G, x, y, z)",
            "integral(9*pi*z^2, z, 1, 2)", "21*pi", "integral(9*pi*z^2, z, 1, 2) == 21*pi")
```

The divergence is 9, because `e^{cos x}` does not depend on `y`. The slice of `V` at height `z`
is a disc of area `πz²`, so `∭_V 9 dV = 9 · 7π/3 = 21π`. Now the caps, by hand. On the top,
`z = 2`, `n̂ = k` and `F · n̂ = 2` over a disc of area `4π`, so the top gives `8π`. On the
bottom, `z = 1`, `n̂ = -k` and `F · n̂ = -1` over a disc of area `π`, so the bottom gives `-π`.
The side gets the rest: `21π - 8π - (-π) = 14π`.

Does the direct route agree? Let's compute the other side of the theorem, the flux through the
side, as in [CA 11D](../11d/). With `z` and the angle `t` as parameters, the cone is
`(z cos t, z sin t, z)`. The coordinate `z` is its own parameter, so only `x` and `y` need
binding. First, check the normal at `z = 1`, `t = 0`:

```scala mdoc:passthrough
lesson.show("K := [[z*cos(t)], [z*sin(t)], [z]]", "nK := cross(derive(K, z), derive(K, t))",
            "z := 1", "t := 0", "nK", "unset z", "unset t")
```

At `(1, 0, 1)`, `(-1, 0, 1)` points up and toward the axis, into `V`. So the outward normal is
`-nK`. Leonardo leaves a nested `integral` like this one unevaluated. So we do the inner
integral, over `t`, by hand, as in CLP. Leonardo expands the integrand, gives the antiderivative
of its polynomial part, and does the last integral:

```scala mdoc:passthrough
lesson.show("x := z*cos(t)", "y := z*sin(t)", "expand dot(G, -nK)",
            "integral(2*z^2*cos(t)^2 + 4*z^2*sin(t)^2, t)", "pi*integral(6*z^2, z, 1, 2)",
            "unset x", "unset y")
```

What about the exponential term? The term `z sin t e^{cos(z cos t)}` has no elementary
antiderivative. But `t → 2π - t` changes its sign, so it integrates to 0 over a full turn. In the
antiderivative of the rest, the `sin t cos t` terms vanish at both ends, and `t = 2π` leaves
`2z²π + 4z²π = 6πz²`. Both sides give `14π`. The theorem never met the exponential term. The
direct route removed it only by symmetry.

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

**1.** Both fluxes are `π/2`. `div F = 1`, so the flux out of `D` is its volume. In cylindrical
coordinates, `∫₀^{2π} ∫₀¹ (1 - r²) r dr dt = 2π · 1/4 = π/2`. On the bottom disc `z = 0`, so
`F = 0` there and the disc contributes nothing. The dome carries all of it, as
[CA 11D](../11d/) found by parametrising it. Leonardo answers the volume as the decimal `1.5708`,
the decimal of `π/2`.

```scala mdoc:passthrough
lesson.show("integral(integral(integral(r, z, 0, 1 - r^2), r, 0, 1), t, 0, 2*pi)")
```

**2.** The flux is `8/3`, from one triple integral instead of six faces. The divergence is
`2xy + 2z + 3x²z²`, and its antiderivative in `x` is `x²y + 2zx + x³z²`. From `x = -1` to `1`
that gives `(y + 2z + z²) - (y - 2z - z²) = 4z + 2z²`. It does not depend on `y`, so
`-1 ≤ y ≤ 1` doubles it, to `8z + 4z²`. `consolidate` stores the computed divergence. The second
line checks the antiderivative, and the third does the last integral:

```scala mdoc:passthrough
lesson.show("dH := consolidate(div(H, x, y, z))",
            "expand derive(x^2*y + 2*z*x + x^3*z^2, x) - dH", "integral(8*z + 4*z^2, z, -1, 1)")
```

You can also use symmetry. `2xy` and `2z` are odd, so they integrate to 0 over the
cube, and `∭ 3x²z² dV = 3 · 2/3 · 2 · 2/3 = 8/3`.

**3.** The term `e^{cos y}` sits in the third component. The divergence differentiates that
component with respect to `z` only, and the term does not depend on `z`. So
`div F = z² + x² + y² = ρ²`, and the flux is
`∫₀^{2π} ∫₀^{π/2} ∫₀^a ρ² · ρ² sin φ dρ dφ dθ = 2πa⁵/5`. For `a = 1` it is `2π/5`. Here `p`
stands for `ρ`, `w` for `φ` and `q` for `θ`:

```scala mdoc:passthrough
lesson.show("div(J, x, y, z)", "integral(integral(integral(p^4*sin(w), p, 0, 1), w, 0, pi/2), q, 0, 2*pi)",
            "2*pi/5", "integral(integral(integral(p^4*sin(w), p, 0, 1), w, 0, pi/2), q, 0, 2*pi) == 2*pi/5")
```

</details>

## Where the habit fails

Here is the habit: if the divergence is zero, the flux out of every closed surface is zero. Let's
test it on the point source `F = r/|r|³` of CLP-4, Example 4.2.7. It is the `r̂/r²` of the first
cycle, written in Cartesian coordinates. First, its divergence at a point of your choice:

```scala mdoc:passthrough
lesson.show("Ps := [[x/(x^2 + y^2 + z^2)^(3/2)], [y/(x^2 + y^2 + z^2)^(3/2)], [z/(x^2 + y^2 + z^2)^(3/2)]]",
            "D := div(Ps, x, y, z)", "x := 1/2", "y := 1/3", "z := 2", "D",
            "unset x", "unset y", "unset z")
```

It is 0 there, and at every point except the origin. *Predict* the outward flux through the unit
sphere. Then compute it with the sphere's outward normal from [CA 11C](../11c/). On the unit
sphere `|r| = 1`, so `F` is the point `Sp` itself, the unit outward normal. So
`F · nSp = Sp · nSp`:

```scala mdoc:passthrough
lesson.show("Sp := [[sin(p)*cos(q)], [sin(p)*sin(q)], [cos(p)]]",
            "nSp := consolidate(cross(derive(Sp, p), derive(Sp, q)))",
            "simplify dot(Sp, nSp)", "2*pi*integral(sin(p), p, 0, pi)")
```

`sin³p + cos²p sin p` is `sin p`. It does not depend on `q`, so the integral over `0 ≤ q ≤ 2π`
multiplies it by `2π`. The last line does the integral over `p`. The flux is `4π`, the sphere's
area, not 0. Does this contradict the divergence theorem? No: the theorem does not apply here.
`F` is undefined at the origin, inside `V`, and the theorem needs it smooth at every point. The
`4π` is the spring at the origin. Every closed surface around the origin lets out the same `4π`
(APEX, Example 15.7.6, finds it through a cube). [CA 11F](../11f/) meets the same trap in the
plane, with Green's theorem.

## Recall

Close this page and write down, without looking:

1. what the divergence and the curl measure, and the two identities they obey;
2. the divergence theorem, with its condition;
3. how the divergence theorem gives the flux through an open surface;
4. why a field with zero divergence can still have a nonzero flux through a closed surface.

<details markdown="1">
<summary>Compare with</summary>

1. `div F` is the outflow per unit volume at a point, a source strength. `curl F` is a vector,
   and `½ (curl F) · n̂` is the spin of a paddle wheel with axle `n̂`. `curl grad f = 0` and
   `div curl F = 0`.
2. `∬_{∂V} F · n̂ dS = ∭_V div F dV`, with `n̂` outward and `F` smooth at every point of `V`.
3. Close the surface with flat caps. The flux through it is the volume integral of `div F` over
   the closed solid minus the flux through each cap, each with its outward normal.
4. The field may be undefined at a point inside, like the point source at the origin. The
   theorem then does not apply, and the flux measures the source hidden there.

</details>

## Mixed practice

1. Find the divergence and the curl of `F = (e^{xy}, sin(x + z), x² + y)`. (APEX, Example
   15.2.10, second field.)
2. Is `F = (2x + y, x + 2yz, y²)` conservative? If so, give a potential.
3. Compute the Laplacian of `x² + y² + z²` in Cartesian coordinates, and of `r²` in spherical
   coordinates. Should they agree?
4. Find the outward flux of the position field `(x, y, z)` through the surface of the box
   `[0, 1] × [0, 2] × [0, 3]`. The method of [CA 11D](../11d/) would need six faces. (CLP-4,
   section 3.3, exercise 16.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, work on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** `div F = y e^{xy}`, and `curl F = (1 - cos(x + z), -2x, cos(x + z) - x e^{xy})`:

```scala mdoc:passthrough
lesson.show("div([[exp(x*y)], [sin(x + z)], [x^2 + y]], x, y, z)",
            "curl([[exp(x*y)], [sin(x + z)], [x^2 + y]], x, y, z)")
```

**2.** Yes. Its curl is 0 on all of space, and `x² + xy + y²z` is a potential. The curl's
entries are `2y - 2y`, `0 - 0` and `1 - 1`. Leonardo writes the first without cancelling it. For
the potential, integrate `2x + y` in `x` to get `x² + xy`. Then add `y²z` for the `2yz` that the
second component still needs. The third component, `y²`, then comes out right. `grad` gives `F`
back ([CA 11B](../11b/)):

```scala mdoc:passthrough
lesson.show("curl([[2*x + y], [x + 2*y*z], [y^2]], x, y, z)", "grad(x^2 + x*y + y^2*z, x, y, z)")
```

**3.** Both are 6, and they must agree. `x² + y² + z²` and `r²` are the same function, and the
Laplacian does not depend on the coordinates it is computed in. The spherical answer is the
quotient `(4r² sin t + 2r² sin t)/(r² sin t)`, not cancelled, and `simplify` cancels it:

```scala mdoc:passthrough
lesson.show("laplacian(x^2 + y^2 + z^2, x, y, z)", "laplacian(r^2, r, t, p, spherical)",
            "simplify laplacian(r^2, r, t, p, spherical)")
```

**4.** The flux is `18`. `div (x, y, z) = 3`, and the box has volume `1 · 2 · 3 = 6`:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(3, x, 0, 1), y, 0, 2), z, 0, 3)")
```

</details>

## More practice

Try CLP-4's exercises at the end of
[section 4.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_graadDivCurl.html), and the
Stage 1 and Stage 2 exercises at the end of
[section 4.2](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_divergenceThm.html). Compute
both sides of the divergence theorem in at least one exercise. The answers are in the book's appendix.

## Next

This lesson related the flux out of a closed surface to the sources inside. [CA 11F](../11f/)
turns from the sources to the spin. There, the work of a field around a closed curve equals the
flux of its curl through a surface the curve bounds. That is Stokes' theorem, and Green's theorem
in the plane. CA 11F checks both sides as this lesson did. It also meets the same trap: a field
undefined at one point inside, a whirlpool instead of a spring.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus* (University of British
Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and
is shared under the same licence. The worked examples and some exercises take their numbers from
CLP-4: Examples 4.1.14, 4.1.15, 4.1.21, 4.1.27, 4.2.4, 4.2.5 and 4.2.7, and exercise 16 of
section 3.3. Examples 15.2.10, 15.7.4, 15.7.6 and 15.7.8 come from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)). **Changes:** the
computations are done with Leonardo, and the prose is this course's own. No passage of either
book is reproduced. The warm-up, the remaining exercises and the solutions are the course's own.
The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
