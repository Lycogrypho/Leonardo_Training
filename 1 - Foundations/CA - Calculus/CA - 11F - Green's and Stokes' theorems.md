---
title: "CA 11F - Green's and Stokes' theorems"
permalink: /ca/11f/
nav_order: 39
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 11F - Green's and Stokes' theorems

**Goal:** after this lesson you can check Green's theorem and Stokes' theorem by computing both
sides of each. You can use them to replace a hard line integral by an easy flux or an area. You
can also recognise a field for which they do not apply.

**Before you start**

- **Prerequisites:** [CA 11E](../11e/) (the curl, and the divergence theorem checked from both
  sides), [CA 11D](../11d/) (`n̂ dS` on a graph) and [CA 11B](../11b/) (line integrals of a
  vector field).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus*,
  [section 4.3, Green's theorem](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_GreenThm.html),
  and [section 4.4, Stokes' theorem](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_StokesThm.html),
  with subsection 4.4.1. The optional subsection 4.4.2, on Faraday's law, may wait.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [15.4 Flow, flux, Green's theorem and the divergence theorem](https://opentext.uleth.ca/apex-calculus/sec_greensthm.html)
  for Green's theorem, and
  [15.7 The divergence theorem and Stokes' theorem](https://opentext.uleth.ca/apex-calculus/sec_stokes_divergence.html)
  for Stokes' theorem.
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and
  twenty-five minutes for the warm-up, the recall and the mixed practice.

**You will use:** no new command. You use [`curl`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus)
from [CA 11E](../11e/), and `dot`, `derive` and the
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration) of
[CA 11B](../11b/), with [`:=` and `unset`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment)
to put a field on a curve.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Find the divergence and the curl of `F = (x², y², z²)`. ([CA 11E](../11e/))
2. State the divergence theorem with its condition, and name a field that breaks the condition
   inside the unit ball. ([CA 11E](../11e/))
3. Find the work of `F = (-y, x)` once anticlockwise around the unit circle. ([CA 11B](../11b/))

<details markdown="1">
<summary>Answers</summary>

1. `div F = 2x + 2y + 2z` and `curl F = 0`. Each component depends only on its own coordinate,
   so every cross derivative in the curl is 0.
2. `∬_{∂V} F · n̂ dS = ∭_V div F dV`, with `n̂` outward and `F` smooth at every point of `V`.
   The point source `r/|r|³` is undefined at the origin. Its divergence is 0 wherever it is
   defined, and its flux out of the unit sphere is `4π`.
3. The work is `2π`. With `r(t) = (cos t, sin t)`, `F · r'(t) = sin²t + cos²t = 1`, integrated
   over `0 ≤ t ≤ 2π`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

This is the last lesson of the course. [CA 11E](../11e/) added up the sources of a field inside
a region and found the flow out across its boundary. That was the divergence theorem. This lesson
does the same for the spin. The work of a field around a closed curve equals the flux of its curl
through any surface the curve bounds. That is Stokes' theorem, and Green's theorem is its flat
case, in the plane. Each side is an integral from [CA 11B](../11b/) or [CA 11D](../11d/), and
Leonardo computes both. Read one way, the theorem turns a line integral round several edges into
one double integral. Read the other way, it turns an area into a line integral.

Think of a pond full of tiny paddle wheels. A boatman rows once round the shore and measures how
much the current helped him along. A girl on the bank adds up how fast every wheel inside spins.
They get the same number. Where two wheels touch, their pushes on the water between them cancel.
So only the pushes along the shore are left, and that is Stokes' theorem. The shore is the
boundary curve, and the wheels are the curl inside. The bookkeeping has the same condition as the
sprinklers of [CA 11E](../11e/). Suppose no wheel turns and the current still carries the boat
round. Then there is a whirlpool at a single point, where the field is not defined.

![Two panels. Left: a girl with a clipboard stands on the bank of a pond with three small paddle wheels labelled 1, 2 and 3, and says that her wheels spin 1 plus 2 plus 3, six in all; a boatman in a boat at the edge of the pond, where arrows run round the shore, answers that the current round the shore gave him 6, the same. Right: the three paddle wheels stand still, labelled 0, but the arrows still run round the shore; the girl asks why the boat goes round, and the boatman points at a whirlpool at a single point in the middle.](CA%20-%2011F%20-%20Comic.svg)

The lesson has one cycle, Green's and Stokes' theorems. A last section shows the whirlpool. It
is a field whose curl is zero wherever it is defined, but whose work around a circle is not zero.

## Green's and Stokes' theorems

**Read:** CLP-4,
[section 4.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_GreenThm.html) and
[section 4.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_StokesThm.html), with
subsection 4.4.1. The optional subsection 4.4.2, on Faraday's law, may wait. Study them before
going on.

**Key idea.**

- *Stokes' theorem.* Take an oriented surface `S` with boundary curve `∂S`. Then
  `∮_{∂S} F · dr = ∬_S (curl F) · n̂ dS` (CLP-4, Theorem 4.4.1). The orientations match by the
  right-hand rule. When you walk along `∂S` with your head along `n̂`, the surface is on your left.
- *Green's theorem* is the flat case. Take a region `R` of the plane with its boundary traversed
  anticlockwise. Then `∮ F₁ dx + F₂ dy = ∬_R (∂F₂/∂x - ∂F₁/∂y) dA` (Theorem 4.3.2).
- Any two surfaces with the same boundary give the same flux of a curl, so choose the flattest
  one. With `curl F = 0` the work around every closed curve is 0 (Example 4.4.5).
- Take Green's theorem with a field whose `∂F₂/∂x - ∂F₁/∂y` is 1. It turns an area into a line
  integral: `Area(R) = ∮ x dy = -∮ y dx` (Corollary 4.3.5).
- There are two usual traps: the orientation of the curve, and a field that is undefined
  somewhere inside (Example 4.3.7).

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's try Green's theorem first, on CLP-4, Example 4.3.4. The field is `F = (x - xy, y³ + 1)`,
and the curve goes anticlockwise around the rectangle `1 ≤ x ≤ 2`, `0 ≤ y ≤ 1`. *Predict* the
integrand of the double integral.

```scala mdoc:passthrough
lesson.show("P := x - x*y", "Q := y^3 + 1", "derive(Q, x) - derive(P, y)",
            "integral(integral(x, y, 0, 1), x, 1, 2)")
```

The integrand is `x`, written `0 - (-x)`, and the double integral is `1.5`. The note gives it as
`3/2`. Now the other side. The line integral goes round the four edges. On a horizontal edge
`dy = 0`, so only `∫ F₁ dx` is left, with `y` fixed. On a vertical edge only `∫ F₂ dy` is left,
with `x` fixed. The edges in order are the bottom (`x` from 1 to 2), the right side, the top (`x`
from 2 back to 1) and the left side (`y` from 1 back to 0):

```scala mdoc:passthrough
lesson.show("y := 0", "integral(P, x, 1, 2)", "unset y", "x := 2", "integral(Q, y, 0, 1)", "unset x",
            "y := 1", "integral(P, x, 2, 1)", "unset y", "x := 1", "integral(Q, y, 1, 0)", "unset x")
```

`3/2 + 5/4 + 0 - 5/4 = 3/2`, so the two sides agree.

What happens when the curve is not flat? Stokes' theorem comes next, on CLP-4, Example 4.4.4.
The field is `F = (x + y, 2(x - z), y² + z)`, around the triangle
`(2, 0, 0) → (0, 3, 0) → (0, 0, 6) → (2, 0, 0)`. The triangle lies in the plane
`z = 6 - 3x - 2y`. Seen from above it runs anticlockwise, so `n̂` points up, and
`n̂ dS = (3, 2, 1) dx dy` ([CA 11D](../11d/)). Its shadow is `0 ≤ x ≤ 2`,
`0 ≤ y ≤ 3 - 3x/2`:

```scala mdoc:passthrough
lesson.show("W := [[x + y], [2*(x - z)], [y^2 + z]]", "CW := curl(W, x, y, z)", "CW",
            "dot(CW, [[3], [2], [1]])", "integral(integral(6*y + 7, y, 0, 3 - 3*x/2), x, 0, 2)")
```

`dot` leaves `(2y + 2)·3 + 0 + 1` unexpanded. It is `6y + 7`, the integrand typed in the last
line, and the flux of the curl is 39. Now the work, one edge at a time. Each edge is parametrised
for `0 ≤ t ≤ 1`, and binding puts `F` on it, as in [CA 11B](../11b/). *Predict* the sign of the
last edge's work.

```scala mdoc:passthrough
lesson.show("R1 := [[2 - 2*t], [3*t], [0]]", "x := 2 - 2*t", "y := 3*t", "z := 0",
            "integral(dot(W, derive(R1, t)), t, 0, 1)",
            "R2 := [[0], [3 - 3*t], [6*t]]", "x := 0", "y := 3 - 3*t", "z := 6*t",
            "integral(dot(W, derive(R2, t)), t, 0, 1)",
            "R3 := [[2*t], [0], [6 - 6*t]]", "x := 2*t", "y := 0", "z := 6 - 6*t",
            "integral(dot(W, derive(R3, t)), t, 0, 1)", "unset x", "unset y", "unset z")
```

`1 + 54 - 16 = 39`, as in CLP. **One double integral replaced three line integrals.**

**Your turn.**

1. *By hand, then check.* Find the work of `F = (-y, x² + 1)` once anticlockwise around the
   triangle with vertices `(-1, 0)`, `(1, 0)` and `(0, 2)`, by Green's theorem. (APEX, Example
   15.4.7.)
2. *With the tool.* `F = (z - y, -(x + z), -(x + y))` and `C` is the circle where the sphere
   `x² + y² + z² = 4` meets the plane `z = y`, anticlockwise seen from above, parametrised by
   `(2 cos t, √2 sin t, √2 sin t)`. Compute `∮_C F · dr` directly and by Stokes' theorem. (CLP-4,
   Example 4.4.7.) The link below opens the REPL with the field as `M` and the circle as `Cc`.
3. *Explain why.* CLP-4, Example 4.4.5 takes `F = (cos x + y + z, x + z, x + y)` around a curve
   where an ellipsoid meets a paraboloid. It answers 0 without parametrising the curve. Why is
   that allowed? The field is defined as `Ez`.

```scala mdoc:passthrough
lesson.prepare("M := [[z - y], [-(x + z)], [-(x + y)]]",
               "Cc := [[2*cos(t)], [2^(1/2)*sin(t)], [2^(1/2)*sin(t)]]",
               "Ez := [[cos(x) + y + z], [x + z], [x + y]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The work is `2`. `∂F₂/∂x - ∂F₁/∂y = 2x + 1`. The triangle is symmetric about the
`y`-axis, so `∬ 2x dA = 0`. `∬ 1 dA` is its area, `½ · 2 · 2 = 2`. If you slice it
horizontally, at height `y` it runs from `x = y/2 - 1` to `x = 1 - y/2`:

```scala mdoc:passthrough
lesson.show("integral(integral(2*x + 1, x, y/2 - 1, 1 - y/2), y, 0, 2)")
```

**2.** Both ways give `-4√2π`, about `-17.772`. `curl F = 2j`. The flat disc in the plane `z = y`
has the circle as boundary, radius 2 and area `4π`. Its upward unit normal is `(0, -1, 1)/√2`.
So `(curl F) · n̂ = -√2` everywhere on it, and the flux of the curl is `-√2 · 4π`. Here is the
direct computation:

```scala mdoc:passthrough
lesson.show("curl(M, x, y, z)", "x := 2*cos(t)", "y := 2^(1/2)*sin(t)", "z := 2^(1/2)*sin(t)",
            "integral(dot(M, derive(Cc, t)), t, 0, 2*pi)",
            "integral(dot(M, derive(Cc, t)), t, 0, 2*pi) == -4*2^(1/2)*pi",
            "unset x", "unset y", "unset z", "-4*2^(1/2)*pi")
```

**3.** `curl F = 0` on all of space. So by Stokes' theorem the work around any closed curve is
the flux of the zero field through a surface it bounds. There is a second way to see it. `F` is
the gradient of `sin x + xy + xz + yz`, and the work of a gradient around a closed curve is 0
([CA 11B](../11b/)):

```scala mdoc:passthrough
lesson.show("curl(Ez, x, y, z)", "grad(sin(x) + x*y + x*z + y*z, x, y, z)")
```

</details>

## Where the habit fails

Here is the habit: if the curl is zero, the work around every closed curve is zero. Let's test
it on the vortex `F = (-y, x)/(x² + y²)`. It is the rotation of the warm-up, divided by the
squared distance from the origin (CLP-4, Examples 4.3.7 and 4.3.8). First, its
`∂F₂/∂x - ∂F₁/∂y` at a point of your choice:

```scala mdoc:passthrough
lesson.show("Vt := [[-y/(x^2 + y^2)], [x/(x^2 + y^2)]]",
            "cV := derive(x/(x^2 + y^2), x) - derive(-y/(x^2 + y^2), y)", "cV",
            "x := 1/2", "y := 1/3", "cV", "unset x", "unset y")
```

Leonardo writes the difference of two fractions, `(-x² + y²)/(x² + y²)²` and
`-(x² - y²)/(x² + y²)²`. They are equal, but Leonardo does not cancel them. At `(1/2, 1/3)` the
difference is 0. It is 0 at every point except the origin, where `F` is not defined. *Predict*
the work once anticlockwise around the unit circle. Then compute it, with the circle as `Ct` and
`F` put on it by binding:

```scala mdoc:passthrough
lesson.show("Ct := [[cos(t)], [sin(t)]]", "x := cos(t)", "y := sin(t)",
            "simplify dot(Vt, derive(Ct, t))", "integral(dot(Vt, derive(Ct, t)), t, 0, 2*pi)",
            "integral(dot(Vt, derive(Ct, t)), t, 0, 2*pi) == 2*pi", "unset x", "unset y")
```

On the unit circle `x² + y² = 1`, so `F` is the rotation itself and `F · r'(t) = 1`. `simplify`
shows it. The work is `2π`. Leonardo answers it as the decimal `6.28319` and confirms it with
`==`. Why is it not 0? Green's theorem does not apply. `F` is undefined at the origin, inside the
disc, and the theorem needs it smooth at every point of the region. The `2π` is the whirlpool at
the origin. Every curve that goes once anticlockwise round the origin gives the same `2π`. The
divergence theorem fails the same way for the point source of [CA 11E](../11e/).

## Recall

Close this page and write down, without looking:

1. Stokes' theorem, with the orientation rule;
2. Green's theorem, and how it turns an area into a line integral;
3. why the work of a field with zero curl around a closed curve is 0, and when that fails.

<details markdown="1">
<summary>Compare with</summary>

1. `∮_{∂S} F · dr = ∬_S (curl F) · n̂ dS`, with `S` on your left as you walk along `∂S` with
   your head along `n̂`. Any surface with the same boundary gives the same flux of the curl.
2. `∮ F₁ dx + F₂ dy = ∬ (∂F₂/∂x - ∂F₁/∂y) dA`, the boundary traversed anticlockwise. With
   `F = (0, x)` or `(-y, 0)` the integrand is 1, so `Area(R) = ∮ x dy = -∮ y dx`.
3. By Stokes' theorem the work is the flux of the zero field through a surface the curve bounds.
   That needs `F` smooth on the whole surface. The vortex `(-y, x)/(x² + y²)` has zero curl
   wherever it is defined, but its work around the unit circle is `2π`, the whirlpool at the
   origin.

</details>

## Mixed practice

1. Find the area enclosed by the curve `r(t) = (t - t³, t²)`, `-1 ≤ t ≤ 1`, as `-∮ y dx`.
   (APEX, Example 15.4.11.)
2. Find the outward flux of `F = (x, 2y, 3z)` through the unit sphere.
3. `F = (2z + sin(x¹⁴⁶), -5z, -5y)`. Find `∮ F · dr` once anticlockwise, seen from above,
   around the circle `x² + y² = 4`, `z = 1`. (CLP-4, Example 4.4.2.)
4. Find the work of `F = (y², 2xy)` along the parabola `y = x²` from `(0, 0)` to `(1, 1)`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, work on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** The area is `8/15`. With `x = t - t³` and `y = t²`, `-∮ y dx = ∫₋₁¹ -t²(1 - 3t²) dt`, and
`-2/3 + 6/5 = 8/15`. The curve runs anticlockwise, down its left half and up its right half:

```scala mdoc:passthrough
lesson.show("Td := [[t - t^3], [t^2]]", "x := t - t^3", "y := t^2",
            "integral(dot([[-y], [0]], derive(Td, t)), t, -1, 1)", "unset x", "unset y", "8/15")
```

**2.** The flux is `8π`, by the divergence theorem ([CA 11E](../11e/)). `div F = 1 + 2 + 3 = 6`
at every point, and the unit ball has volume `4π/3`. So the flux is `6 · 4π/3`. The field is
smooth everywhere, so the theorem applies:

```scala mdoc:passthrough
lesson.show("div([[x], [2*y], [3*z]], x, y, z)")
```

**3.** The work is `0`. `curl F = 2j`, and the flat disc inside the circle has `n̂ = k`. So
`(curl F) · n̂ = 0` at every point. You never have to integrate the awkward `sin(x¹⁴⁶)`:

```scala mdoc:passthrough
lesson.show("curl([[2*z + sin(x^146)], [-5*z], [-5*y]], x, y, z)")
```

**4.** The work is `1`. `F` is the gradient of `xy²`, so the work is `xy²` at the end minus `xy²`
at the start, `1 - 0` ([CA 11B](../11b/)). You can also compute it directly. With
`r(t) = (t, t²)`, `F · r'(t) = t⁴ + 4t⁴ = 5t⁴`, and its integral over `0 ≤ t ≤ 1` is 1:

```scala mdoc:passthrough
lesson.show("grad(x*y^2, x, y)", "Fp := [[y^2], [2*x*y]]", "Rp := [[t], [t^2]]", "x := t", "y := t^2",
            "integral(dot(Fp, derive(Rp, t)), t, 0, 1)", "unset x", "unset y")
```

</details>

## More practice

Try the Stage 1 and Stage 2 exercises at the end of CLP-4's
[section 4.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_GreenThm.html) and
[section 4.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_StokesThm.html). For each
theorem, compute both sides of at least one exercise. The answers are in the book's appendix.

## Next

This is the last lesson of CA. Where do you go from here? The specialization Dynamics builds on
it. NM, Numerical Methods, shows what floating point does to numeric answers like the ones this
course read to five digits. DE, Differential Equations, builds on the derivatives, integrals and
series of CA. It solves equations whose unknown is a function, and it checks each answer with the
tools used here. The specialization Signals and Control comes after Dynamics. Its transforms are
integrals of the kind this course computed. The divergence and the Laplacian return wherever a
quantity flows and is conserved: heat, charge, fluid.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus* (University of British
Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and
is shared under the same licence. The worked examples and some exercises take their numbers from
CLP-4: Examples 4.3.4, 4.3.7, 4.3.8, 4.4.2, 4.4.4, 4.4.5 and 4.4.7. Examples 15.4.7 and 15.4.11
come from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)). **Changes:** the
computations are done with Leonardo, and the prose is this course's own. No passage of either
book is reproduced. The warm-up, the remaining exercises and the solutions are the course's own.
The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
