---
title: "CA 09C - Maxima, minima and Lagrange multipliers"
permalink: /ca/09c/
nav_order: 29
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 09C - Maxima, minima and Lagrange multipliers

**Goal:** after this lesson you can find the critical points of a function of two variables and
classify them with the second-derivative test. You can find its largest and smallest values on a
closed region. And you can optimise it under a constraint with Lagrange multipliers.

**Before you start**

- **Prerequisites:** [CA 09B](../09b/) (the gradient), [CA 03E](../03e/) (optimisation in one
  variable), and [LA 08B](../../la/08b/) (the Hessian, definiteness and the second-derivative
  test).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus*,
  [section 2.9, Maximum and Minimum Values](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_max.html),
  and [section 2.10, Lagrange Multipliers](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_Lagrange.html)
  (the optional subsection 2.10.1 can wait).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [13.8](https://opentext.uleth.ca/apex-calculus/sec_multi_extreme_values.html) (extreme values,
  with the boundary of a region treated by substitution). APEX has no section on Lagrange
  multipliers.
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:**
[`stationary` and `lagrange`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#optimization),
[`hessian`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus) and
[`det`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Find `∇f` at `(1, 2)` for `f = x² + xy`. In which direction does `f` increase fastest there?
2. Find and classify the critical points of `x³ - 3x`.
3. For `f = x³y²`, find the second partials `f_xx`, `f_yy` and `f_xy`.

<details markdown="1">
<summary>Answers</summary>

1. `∇f = (2x + y, x) = (4, 1)`, and `f` increases fastest along `(4, 1)`, at the rate `√17`.
2. `x = 1` is a local minimum, and `x = -1` a local maximum. The derivative `3x² - 3` vanishes at
   `±1`, and the second derivative `6x` is positive at `1` and negative at `-1`.
3. `f_xx = 6xy²`, `f_yy = 2x³` and `f_xy = 6x²y`. They come from `f_x = 3x²y²` and
   `f_y = 2x³y`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Which box is cheapest? Which output brings the most profit? Which point is closest? Optimisation
is where calculus is most useful. In one variable you set the derivative to zero and checked the
second derivative ([CA 03E](../03e/)). In two variables you set the gradient to zero. The second
derivatives form a matrix, the Hessian, and its sign pattern decides the shape. Most real
problems also come with a *constraint*: a budget, or a surface the point must lie on. Lagrange's
method turns such a problem into an equation for the gradient again.

Think of the landscape once more. At a summit, at the bottom of a pit and at a mountain pass, the
ground is flat and the tangent plane is horizontal. The gradient is zero at all three. Only the
curvature tells them apart. A pass is shaped like a saddle: up along the ridge, down towards the
valleys. Now fence a trail across the map. The highest point of the trail is where the trail
stops crossing the contour lines and touches one. There the trail runs along the contour. So the
gradient of the height is perpendicular to the trail, like the gradient of the fence. In the
lesson, the fence is the constraint `g = 0`, and the two gradients are `∇f` and `∇g`.

![Two panels. In the first, a landscape with a summit carrying a flag, a pit with a ball at its bottom, and a pass with a horse saddle on it; a stick figure says it is flat at all three, and the second derivatives tell which is which. In the second, a map of oval contour lines with a straight fence running across them; a stick figure stands where the fence just touches one contour and says that the highest point of the fence is here, where it touches a contour. The caption reads: where the gradient is zero the ground is flat, at a summit, a pit or a pass; along a constraint, the extreme is where the constraint touches a level curve, so the two gradients are parallel.](CA%20-%2009C%20-%20Comic.svg)

The lesson has two cycles. The first covers critical points and the second-derivative test. The
second covers absolute extremes and Lagrange multipliers.

## Critical points and the second-derivative test

**Read:** CLP-3,
[section 2.9](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_max.html), subsections 2.9.1
and 2.9.2. Study them before going on.

**Key idea.**

- At a local maximum or minimum inside the domain, where the partials exist, `∇f = 0` (CLP-3,
  Theorem 2.9.2). Points with `∇f = 0` are *critical points*. Points where `∇f` does not exist
  are *singular points* (Definition 2.9.3). A critical point need not be an extremum
  (Warning 2.9.5): it can be a *saddle point* (Definition 2.9.14).
- **Second-derivative test** (Theorem 2.9.16): at a critical point, let
  `D = f_xx·f_yy - f_xy²`, the determinant of the Hessian. If `D > 0` and `f_xx > 0`, it is a
  local minimum. If `D > 0` and `f_xx < 0`, it is a local maximum. If `D < 0`, it is a saddle. If
  `D = 0`, the test gives no conclusion. [LA 08B](../../la/08b/) explains why, through the
  eigenvalues of the Hessian.
- `stationary(f, x, y)` lists the critical points and classifies them in a note. It does not
  see singular points, and it declines when it cannot prove its list complete.
- The usual trap is to forget that a local minimum need not be the smallest value of `f`.

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Where is this surface flat, and what shape does it have there? CLP's Example 2.9.17 takes
`f = 2x³ - 6xy + y² + 4y`. Its gradient `(6x² - 6y, -6x + 2y + 4)`
vanishes where `y = x²` and `x² - 3x + 2 = 0`. *Predict* the critical points, then the sign of `D`
at each.

```scala mdoc:passthrough
lesson.show("f := 2*x^3 - 6*x*y + y^2 + 4*y", "stationary(f, x, y)", "H := hessian(f, x, y)")
```

The critical points are `(1, 1)` and `(2, 4)`, and the note already classifies them. Let's check
the verdicts with `D`. As with `grad` in [CA 09B](../09b/), binding the variables evaluates the
Hessian
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("x := 1", "y := 1", "H", "det(H)", "x := 2", "y := 4", "H", "det(H)", "unset x", "unset y")
```

At `(1, 1)`, `D = -12 < 0`, so the point is a saddle. At `(2, 4)`, `D = 12 > 0` and
`f_xx = 24 > 0`, so the point is a local minimum. Both verdicts agree with the book and with the
note under `stationary`.

**Your turn.**

1. *By hand, then check.* Find and classify the critical points of `g = x² + y² + x²y + 4`.
   (CLP-3, exercise 2.9.4.9, where the function is called `f`.)
2. *With the tool.* Find and classify the critical points of `h = x(x² + xy + y² - 9)`, and
   confirm one verdict with `D`. (CLP-3, exercise 2.9.4.7, where the function is called `f`.)
3. *Explain why.* For which `c` does `z = x² + cxy + y²` have a saddle point at the origin? What
   happens at the boundary values of `c`? (CLP-3, exercise 2.9.4.5.)

The link under this block opens the REPL with `g` and `h` defined:

```scala mdoc:passthrough
lesson.prepare("g := x^2 + y^2 + x^2*y + 4", "h := x*(x^2 + x*y + y^2 - 9)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `(0, 0)` is a local minimum, and `(√2, -1)` and `(-√2, -1)` are saddle points. The
gradient is `(2x(1 + y), 2y + x²)`. It vanishes either when `x = 0`, and then `y = 0`, or when
`y = -1`, and then `x² = 2`. The Hessian `[[2 + 2y, 2x], [2x, 2]]` is `[[2, 0], [0, 2]]` at the
origin, with `D = 4`. At `(±√2, -1)` it has `D = -8`. The `±1.41421` below are `±√2` in decimals
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).

```scala mdoc:passthrough
lesson.show("stationary(g, x, y)", "hessian(g, x, y)")
```

**2.** `(-2, 1)` is a local maximum, `(2, -1)` a local minimum, and `(0, 3)` and `(0, -3)` are
saddle points. The partial `h_y = x(x + 2y)` vanishes in two cases. When `x = 0`, then
`h_x = y² - 9 = 0`. When `x = -2y`, then `h_x = 9y² - 9 = 0`. At `(-2, 1)` the Hessian is
`[[-10, -2], [-2, -4]]`, with `D = 36 > 0` and `h_xx = -10 < 0`:

```scala mdoc:passthrough
lesson.show("stationary(h, x, y)", "Hh := hessian(h, x, y)", "x := -2", "y := 1", "Hh",
            "det(Hh)", "unset x", "unset y")
```

**3.** For `c > 2` and `c < -2`. The Hessian is the constant `[[2, c], [c, 2]]`, so
`D = 4 - c²`. It is negative exactly when `|c| > 2`. For `|c| < 2` the origin is a minimum. At
`c = ±2`, `D = 0` and the test is silent. There `z = (x ± y)²`, which is never negative. So the
origin is a minimum, though not a strict one: `z = 0` all along the line `x = ∓y`.

```scala mdoc:passthrough
lesson.show("expand det(hessian(x^2 + c*x*y + y^2, x, y))")
```

</details>

## Absolute extremes and Lagrange multipliers

**Read:** CLP-3,
[section 2.9](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_max.html), subsection 2.9.3,
and [section 2.10](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_Lagrange.html) up to
Theorem 2.10.8. Study them before going on.

**Key idea.**

- A continuous function on a closed, bounded region has a largest and a smallest value. The
  candidates are the critical and singular points inside the region and the extremes on its
  boundary. You find the answer by comparing the values of `f` there (subsection 2.9.3).
- On a curve `g = 0`, at a local extreme of `f` where `∇g ≠ 0`, the gradients are parallel:
  `∇f = λ∇g` for some number `λ`, the *Lagrange multiplier* (Theorem 2.10.2). Together with
  `g = 0`, that gives as many equations as unknowns. With two constraints, `∇f = λ∇g + μ∇h` (Theorem 2.10.8).
- `lagrange(f, g, x, y)` solves that system, with `g = 0` as the constraint, and returns the
  candidate points, without `λ` and without classifying them. Two constraints go in a column,
  `[[g], [h]]`.
- **The usual trap: Lagrange gives candidates, not answers.** Evaluate `f` at each, and compare.

**Worked example.** Where are the extremes of `f = x² - 10x - y²` on the ellipse
`x² + 4y² = 16`? This is CLP's Example 2.10.3. *Predict* where they lie. A hint: the ellipse
meets the `x` axis at `±4`.

```scala mdoc:passthrough
lesson.show("f(x, y) := x^2 - 10*x - y^2", "lagrange(f(x, y), x^2 + 4*y^2 - 16, x, y)", "f(4, 0)",
            "f(-4, 0)")
```

There are two candidates, `(4, 0)` and `(-4, 0)`. The `4.0` is the exact `4`, as the note says.
So the minimum is `f(4, 0) = -24` and the maximum is `f(-4, 0) = 56`, as in the book.

What changes on a closed region? CLP's Example 2.9.22 looks for the extremes of
`k = x³ + xy² - 3x² - 4y² + 4` on the disc `x² + y² ≤ 1`. The candidates inside come from
`stationary`, and those on the circle come from `lagrange`. *Predict* which inside candidates
count.

```scala mdoc:passthrough
lesson.show("k(x, y) := x^3 + x*y^2 - 3*x^2 - 4*y^2 + 4", "stationary(k(x, y), x, y)",
            "lagrange(k(x, y), x^2 + y^2 - 1, x, y)")
```

`(2, 0)` lies outside the disc, so the inside candidate is `(0, 0)`. On the circle the
candidates are `(±1, 0)` and `(-1/2, ±√3/2)`. The `0.86603` is `√3/2`. In exact mode you type a
square root as a power, `3^(1/2)`. Here are the values:

```scala mdoc:passthrough
lesson.show("k(0, 0)", "k(1, 0)", "k(-1, 0)", "k(-1/2, 3^(1/2)/2)")
```

The largest value is `k(0, 0) = 4`, and the smallest is `k(-1/2, ±√3/2) = -1/4`, as in the book.
`k` is even in `y`, so both signs of `y` give the same value.

**Your turn.**

1. *By hand, then check.* Find the largest and smallest values of `xy` on the ellipse
   `x² + 2y² = 1`. (CLP-3, exercise 2.10.2.7.)
2. *With the tool.* The cone `x² + y² = z²` and the plane `x - 2z = 3` meet in a curve. Find the
   points of the curve nearest to and farthest from the origin, by optimising
   `x² + y² + z²` under both constraints. (CLP-3, Example 2.10.10.)
3. *Explain why.* A household with utility `U = 6w^(2/3)·c^(1/3)` must respect the budget
   `4w + 2c = 12`. `lagrange` declines this `U`, with its fractional powers. Explain why
   maximising `w²c` instead gives the same point, and find it. (CLP-3, Example 2.10.6, where `c`
   is called `κ`.)

There is no data to load here. Open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The largest value is `√2/4`, at `±(1/√2, 1/2)`, and the smallest `-√2/4`, at
`±(1/√2, -1/2)`. The condition `(y, x) = λ(2x, 4y)` gives `y = 2λx` and `x = 4λy`, so
`x = 8λ²x`. Could `x` be `0`? That would force `y = 0`, which is off the ellipse. So `λ² = 1/8`
and `x² = 2y²`. The constraint then gives `y = ±1/2` and `x = ±1/√2`, the `0.70711` below.

```scala mdoc:passthrough
lesson.show("lagrange(x*y, x^2 + 2*y^2 - 1, x, y)", "2^(1/2)/2*1/2")
```

**2.** The nearest point is `(1, 0, -1)`, at distance `√2`, and the farthest `(-3, 0, -3)`, at
distance `√18 = 3√2`. The curve is an ellipse, so both exist. `lagrange` returns exactly those
two candidates:

```scala mdoc:passthrough
lesson.show("lagrange(x^2 + y^2 + z^2, [[x^2 + y^2 - z^2], [x - 2*z - 3]], x, y, z)")
```

**3.** The point is `w = c = 2`, with `U = 12`. For `w, c ≥ 0`, `U³ = 216·w²c`. Cubing is
increasing, so `U` and `w²c` are largest at the same point of the budget line. `w²c` is a
polynomial, which `lagrange` handles. Its other candidate, `(0, 6)`, gives `U = 0`. That is the
smallest value, at an end of the budget line.

```scala mdoc:passthrough
lesson.show("lagrange(6*w^(2/3)*c^(1/3), 4*w + 2*c - 12, w, c)", "lagrange(w^2*c, 4*w + 2*c - 12, w, c)",
            "6*2^(2/3)*2^(1/3)")
```

The first call comes back as written. That is Leonardo's way of declining
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). The last answer, `12.0`, is a
decimal, because the fractional powers are computed numerically.

</details>

## Where the habit fails

Lagrange's theorem asks for `∇g ≠ 0`, and the habit is to forget it. Let's minimise `x` on the
cusp `y² = x³`. Every point of the curve has `x = (y²)^(1/3) ≥ 0`, so the minimum is `0`, at the
origin. But there `∇g = (-3x², 2y)` is zero. The condition `(1, 0) = λ(-3x², 2y)` has no
solution on the curve. Its second entry forces `λ = 0` or `y = 0`, and either way the first entry
reads `1 = 0`.

```scala mdoc:passthrough
lesson.show("lagrange(x, y^2 - x^3, x, y)")
```

`lagrange` finds no candidate and declines. **The method only sees points where the constraint
is smooth.** You have to add a corner, a cusp or the end of a curve to the list of candidates by
hand, like the singular points of `f`.

## Recall

Close this page and write down, without looking:

1. what a critical point is, and the second-derivative test;
2. how to find the largest and smallest values of `f` on a closed region;
3. the Lagrange condition, and what `lagrange` returns.

<details markdown="1">
<summary>Compare with</summary>

1. A critical point is a point where `∇f = 0`. Let `D = f_xx·f_yy - f_xy²` there. `D > 0` with
   `f_xx > 0` gives a local minimum, and `D > 0` with `f_xx < 0` a local maximum. `D < 0` gives a
   saddle, and `D = 0` no conclusion.
2. List the critical and singular points inside. Find the extremes on the boundary, by
   substitution or by Lagrange. Evaluate `f` at every candidate, and compare.
3. `∇f = λ∇g` together with `g = 0`, valid where `∇g ≠ 0`. `lagrange` returns the candidate
   points, without `λ` and without saying which is a maximum. Evaluate `f` at each.

</details>

## Mixed practice

1. Find the largest and smallest values of `f = 5 + 2x - x² - 4y²` on the rectangle
   `-1 ≤ x ≤ 3`, `-1 ≤ y ≤ 1`. (CLP-3, exercise 2.9.4.17.)
2. Find the points of the ellipse `2x² + 4xy + 5y² = 30` nearest to and farthest from the origin.
   How do the eigenvalues of its matrix, as in [LA 08A](../../la/08a/), predict the distances?
   (CLP-3, exercise 2.10.2.18.)
3. Does `x² + y²` have a largest or smallest value on the hyperbola `xy = 1`? Answer by
   substituting `y = 1/x`, as in [CA 03E](../03e/), and with `lagrange`. (CLP-3, exercise
   2.10.2.1.)
4. Find and classify the critical points of `x³ - y³ - 2xy + 6`. (CLP-3, exercise 2.9.4.6.)
5. Find the high and low points of `z = √(x² + y²)` on the square `|x| ≤ 1`, `|y| ≤ 1`. Why
   can `stationary` not find the low point? (CLP-3, exercise 2.9.4.2.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), and on paper where
the algebra is short.

<details markdown="1">
<summary>Solutions</summary>

**1.** The largest value is `6`, at `(1, 0)`, and the smallest `-2`, at the four corners. Inside,
the only critical point is `(1, 0)`. On the edges `y = ±1`, `f = 1 + 2x - x²`. It goes from `-2`
at `x = -1` and `x = 3` up to `2` at `x = 1`. On the edges `x = -1` and `x = 3`, `f = 2 - 4y²`.
It goes from `2` down to `-2` at the corners.

```scala mdoc:passthrough
lesson.show("q(x, y) := 5 + 2*x - x^2 - 4*y^2", "stationary(q(x, y), x, y)", "q(1, 0)", "q(3, 1)",
            "q(-1, 1)")
```

**2.** The nearest points are `±(1, 2)`, at distance `√5`, and the farthest `±(2√6, -√6)`, at
distance `√30`. The `4.89898` and `2.44949` below are `2√6` and `√6`. The ellipse is `q(x) = 30`
for the form with matrix `[[2, 2], [2, 5]]`, whose eigenvalues are `1` and `6`. Along an
eigenvector, `q = λ·r²`. So `r² = 30/6 = 5` along the eigenvector for `6`, and `r² = 30` along the
one for `1`.

```scala mdoc:passthrough
lesson.show("lagrange(x^2 + y^2, 2*x^2 + 4*x*y + 5*y^2 - 30, x, y)", "eigen([[2, 2], [2, 5]])")
```

**3.** The smallest value is `2`, at `(1, 1)` and `(-1, -1)`, and there is no largest value.
Along the hyperbola, `x² + 1/x²` grows without bound as `x → 0` or `x → ∞`. With `y = 1/x`,
`F(x) = x² + x⁻²` has `F'(x) = 2x - 2x⁻³ = 0` at `x = ±1`. `lagrange` returns the same two
points, and does not say which, if either, is a maximum. `solve` binds its two roots as `x_1` and
`x_2` ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)), so the block unsets them
afterwards:

```scala mdoc:passthrough
lesson.show("lagrange(x^2 + y^2, x*y - 1, x, y)", "solve(derive(x^2 + x^(-2), x) = 0, x)", "unset x_1",
            "unset x_2")
```

**4.** `(0, 0)` is a saddle and `(-2/3, 2/3)` a local maximum. The gradient
`(3x² - 2y, -3y² - 2x)` vanishes when `y = 3x²/2` and `x(27x³/4 + 2) = 0`. The Hessian
`[[6x, -2], [-2, -6y]]` has `D = -4` at the origin. At `(-2/3, 2/3)` it is `[[-4, -2], [-2, -4]]`,
with `D = 12`.

```scala mdoc:passthrough
lesson.show("stationary(x^3 - y^3 - 2*x*y + 6, x, y)")
```

**5.** The low point is `(0, 0)`, where `z = 0`, and the high points are the four corners
`(±1, ±1)`, where `z = √2`. Here `z` is the distance from the origin. The origin is a singular
point, the tip of a cone, where `z_x = x/√(x² + y²)` is not defined. So it is not a critical
point, and `stationary` declines:

```scala mdoc:passthrough
lesson.show("stationary((x^2 + y^2)^(1/2), x, y)")
```

</details>

## More practice

Try CLP-3's exercises: in
[section 2.9](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_max.html), exercises 10, 15,
16, 19, 27 and 31; in
[section 2.10](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_Lagrange.html), exercises 3,
9, 14, 19, 20 and 28. The answers are in the book's appendices.

## Next

[CA 10A](../10a/) turns from derivatives to integrals in two variables. It computes the volume
under a surface as an iterated integral over a region, one variable at a time.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), sections 2.9 and 2.10: Examples
2.9.17, 2.9.22, 2.10.3, 2.10.6 and 2.10.10, and exercises 2.9.4.2, 2.9.4.5, 2.9.4.6, 2.9.4.7,
2.9.4.9, 2.9.4.17, 2.10.2.1, 2.10.2.7 and 2.10.2.18; the results cited are Theorem 2.9.2,
Definition 2.9.3, Warning 2.9.5, Definition 2.9.14, Theorem 2.9.16 and Theorems 2.10.2 and
2.10.8. **Changes:** the computations are done with Leonardo, critical points by `stationary`,
boundary candidates by `lagrange`, and the Hessian evaluated at each point; some functions are
renamed (`g`, `h`, `k`, `q`), and Example 2.10.6's `κ` is written `c`; the prose is this course's
own, and no passage of the book is reproduced. The warm-up and the cusp in "Where the habit
fails" are the course's own. The lesson is shared under the same licence, CC BY-NC-SA 4.0. The
stick-figure picture is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
