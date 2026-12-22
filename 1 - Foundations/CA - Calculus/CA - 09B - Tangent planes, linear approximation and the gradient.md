---
title: "CA 09B - Tangent planes, linear approximation and the gradient"
permalink: /ca/09b/
nav_order: 28
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 09B - Tangent planes, linear approximation and the gradient

**Goal:** after this lesson you can write the tangent plane to a surface at a point, and use it to
approximate a function and bound the error. You can also compute the gradient and the rate of
change in any direction, including the directions of fastest increase and of no change.

**Before you start**

- **Prerequisites:** [CA 09A](../09a/) (partial derivatives and the chain rule),
  [CA 03C](../03c/) (the tangent line as an approximation), and [LA 01C](../../la/01c/) (the dot
  and cross products).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus*,
  [section 2.5, Tangent Planes and Normal Lines](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_tangent_planes.html),
  [section 2.6, Linear Approximations and Error](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_lin_approx.html)
  (the optional subsection 2.6.2 can wait) and
  [section 2.7, Directional Derivatives and the Gradient](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_directional_derivatives.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [13.4](https://opentext.uleth.ca/apex-calculus/sec_total_differential.html) (the total
  differential and the tangent plane approximation),
  [13.6](https://opentext.uleth.ca/apex-calculus/sec_directional_derivative.html) (directional
  derivatives) and
  [13.7](https://opentext.uleth.ca/apex-calculus/sec_multi_tangent.html) (tangent lines, normal
  lines and tangent planes).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`grad`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus), the gradient as
a column; [`dot`, `norm` and `cross`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms);
[`solveSystem`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solvesystem--linear-systems);
and, as before, [`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. For `f = x²y`, find `f_x` and `f_y` at `(1, 2)`.
2. Estimate `√4.1` with the tangent line of `√x` at `x = 4`.
3. Find the slope `dy/dx` of the circle `x² + y² = 25` at the point `(3, 4)`.

<details markdown="1">
<summary>Answers</summary>

1. `f_x = 2xy = 4` and `f_y = x² = 1` (CA 09A).
2. `2.025`. The tangent line is `2 + (x - 4)/4`, since the derivative `1/(2√x)` is `1/4` at `4`
   (CA 03C).
3. `-3/4`. Differentiating both sides gives `2x + 2y·dy/dx = 0`, so `dy/dx = -x/y`. At `(3, 4)`
   that is `-3/4` (CA 02D).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What does a smooth surface look like when you zoom in? In one variable, a differentiable function
looks like its tangent line. In two variables it looks like a plane, the *tangent plane*, tilted
by the two partial derivatives of [CA 09A](../09a/). That plane does most of the work in applied
calculus. It estimates a value near a known one. It says how errors in the inputs spread to the
output. And its tilt, packed into one vector called the *gradient*, gives the slope in every
direction at once.

Think of a smooth hill and a flat board. Close to the point where you stand, the hill and a board
laid on it are almost the same. The board is the tangent plane. Now paint on the board an arrow
pointing straight uphill, as long as the steepest slope. The arrow is the gradient. Walk along the
arrow, and you climb fastest. Walk across it, along the contour, and you stay level. In any other
direction, the slope is the arrow's dot product with your unit step.

![Two panels. In the first, a stick figure lays a flat board on a round hill and says that close to here the hill is this board. In the second, the board has an arrow painted on it pointing uphill; one figure climbs along the arrow, saying this way is steepest, while another walks across it along a contour line, saying this way stays level. The caption reads: near a point, a smooth surface is its tangent plane; the gradient is the arrow pointing straight uphill on that plane, as long as the steepest slope; the slope in any direction is the arrow's dot product with a unit step that way, and it is zero across the arrow.](CA%20-%2009B%20-%20Comic.svg)

The lesson has two cycles. The first covers tangent planes and the linear approximation. The
second covers the gradient and directional derivatives.

## Tangent planes and the linear approximation

**Read:** CLP-3,
[section 2.5](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_tangent_planes.html),
subsections 2.5.1 and 2.5.2, and
[section 2.6](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_lin_approx.html) up to
Example 2.6.15. Study them before going on.

**Key idea.**

- The tangent plane to `z = f(x, y)` at `(x₀, y₀)` is
  `z = f(x₀, y₀) + f_x·(x - x₀) + f_y·(y - y₀)`, with the partials taken at `(x₀, y₀)` (CLP-3,
  Theorem 2.5.1).
- For a surface `G(x, y, z) = K`, the gradient `∇G = (G_x, G_y, G_z)` at the point is a normal
  vector. The plane is `∇G·(x - x₀, y - y₀, z - z₀) = 0` (Theorem 2.5.5). **Evaluate `∇G` at the
  point first, then write the plane** (Warning 2.5.9).
- The *linear approximation* `f(x₀ + Δx, y₀ + Δy) ≈ f + f_xΔx + f_yΔy` is the tangent plane
  read as an estimate (Equation 2.6.1). Suppose every second partial is at most `M` in size near
  the point. Then its error is at most `(M/2)(|Δx| + |Δy|)²` (Equation 2.6.14).
- In Leonardo, `grad` answers the column of partials as formulas. A name defined as a `grad`
  follows the bindings of the variables, like any other definition. So you read it at a point by
  binding the variables.
- The usual trap is angles in degrees. The derivatives of `sin` and `cos` are the familiar ones
  only in radians.

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's find a tangent plane. CLP's Example 2.5.7 asks for the tangent plane to `z = x² + 5xy - 2y²`
at `(1, 2, 3)`. We write the surface as the level surface `G = x² + 5xy - 2y² - z = 0`. *Predict*
the normal `∇G(1, 2, 3)` before you open the block. As in [CA 09A](../09a/), we bind the
variables to read a value at the point, and unset them afterwards
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)).

```scala mdoc:passthrough
lesson.show("G := x^2 + 5*x*y - 2*y^2 - z", "n := grad(G, x, y, z)", "x := 1", "y := 2",
            "z := 3", "G", "n", "unset x", "unset y", "unset z",
            "expand dot([[12], [-3], [-1]], [[x - 1], [y - 2], [z - 3]])")
```

`G = 0` confirms that the point is on the surface, and the normal is `(12, -3, -1)`. The last
line is the left side of `∇G·(x - 1, y - 2, z - 3) = 0`. So the tangent plane is
`12x - 3y - z = 3`, as in the book.

How good is the plane as an estimate? CLP's Example 2.6.7 estimates `f = x³/y` at `(0.998, 1.003)`
from the point `(1, 1)`. *Predict* `f`, `f_x` and `f_y` at `(1, 1)`, and the estimate.

```scala mdoc:passthrough
lesson.show("f := x^3/y", "fx := derive(f, x)", "fy := derive(f, y)", "x := 1", "y := 1", "f", "fx",
            "fy", "unset x", "unset y")
```

So `f ≈ L = 1 + 3(x - 1) - (y - 1)` near `(1, 1)`. In exact mode, Leonardo reads a decimal you
type as the fraction it is ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). So the
comparison below is exact:

```scala mdoc:passthrough
lesson.show("L := 1 + 3*(x - 1) - (y - 1)", "x := 0.998", "y := 1.003", "L", "f", "f - L",
            "f - L < 0.000039", "unset x", "unset y")
```

The estimate is `991/1000 = 0.991`. The error, `2437/62687500`, is about `0.0000389`. CLP's
Example 2.6.15 bounds it by `0.000039` with Equation 2.6.14. The last line confirms that the
bound holds.

**Your turn.**

1. *By hand, then check.* Find the tangent plane and the normal line to `z = x² - y²` at
   `(-2, 1)`. (CLP-3, exercise 2.5.3.7(a).)
2. *With the tool.* Estimate `g = xy√(x² + y²)` at `(3.02, 3.96)` with the linear
   approximation at `(3, 4)`, and compare with the true value. (CLP-3, exercise 2.6.3.16, where
   the function is called `f`.)
3. *Explain why.* Linearising `Y = r sin θ` about `(r, θ) = (1, 0)` to estimate `Y` at `r = 0.9`,
   `θ = 2°` gives `Y ≈ 2`, which is absurd. What went wrong, and what is the right estimate?
   (CLP-3, exercise 2.6.3.2.)

The link under this block opens the REPL with `g` defined:

```scala mdoc:passthrough
lesson.prepare("g := x*y*(x^2 + y^2)^(1/2)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The tangent plane is `z = -4x - 2y - 3`, and the normal line is
`(x, y, z) = (-2, 1, 3) + t(4, 2, 1)`. At `(-2, 1)`, `z = 3`, `f_x = 2x = -4` and
`f_y = -2y = -2`. So the plane is `z = 3 - 4(x + 2) - 2(y - 1)`, and the normal is
`(-f_x, -f_y, 1)`. Written as a level surface, `x² - y² - z = 0` has the opposite normal:

```scala mdoc:passthrough
lesson.show("S := x^2 - y^2 - z", "nS := grad(S, x, y, z)", "x := -2", "y := 1", "z := 3",
            "S", "nS", "unset x", "unset y", "unset z")
```

**2.** The estimate is `59.56`, and the true value is about `59.5587`. At `(3, 4)`,
`√(x² + y²) = 5`, so `g = 60`, `g_x = y√(x² + y²) + x²y/√(x² + y²) = 136/5` and
`g_y = 123/5`. With `Δx = 0.02` and `Δy = -0.04`, the estimate is `60 + 0.544 - 0.984`.

```scala mdoc:passthrough
lesson.show("gx := derive(g, x)", "gy := derive(g, y)", "x := 3", "y := 4", "g", "gx", "gy",
            "g + gx*0.02 + gy*(-0.04)", "unset x", "unset y")
```

The true value is an irrational number, and exact mode keeps it as a surd. So we read the
comparison in decimals:

```scala mdoc:passthrough
lesson.show("exact off", "x := 3.02", "y := 3.96", "g", "unset x", "unset y", "exact on")
```

**3.** The angle was used in degrees. The linearisation is `Y ≈ sin θ₀·Δr + r₀ cos θ₀·Δθ`.
At `(1, 0)` it reduces to `Δθ`, so with `Δθ = 2` it says `2`. The derivative of `sin θ` is
`cos θ` only in radians. So `Δθ` must be `2π/180 ≈ 0.0349`, and that is the right estimate. The
true value is `0.9 sin(2°) ≈ 0.0314`:

```scala mdoc:passthrough
lesson.show("grad(r*sin(th), r, th)", "2*pi/180", "0.9*sin(2*pi/180)")
```

</details>

## The gradient and directional derivatives

**Read:** CLP-3,
[section 2.7](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_directional_derivatives.html),
subsection 2.7.1. Study it before going on.

**Key idea.**

- The *gradient* `∇f = (f_x, f_y)` collects the partials into a vector (CLP-3, Definition
  2.7.1). With three variables it has three entries.
- The rate of change of `f` per unit distance in the direction of `v` is
  `D = ∇f·v/|v|` (Equation 2.7.4, Definition 2.7.5). Without dividing by `|v|`, `∇f·v` is the rate
  per unit time when you move with velocity `v` (Equation 2.7.3).
- For a unit `u`, `∇f·u = |∇f| cos θ`. So `f` increases fastest along `∇f`, at the rate `|∇f|`.
  It decreases fastest along `-∇f`. At right angles to `∇f`, along the level curve, it does not
  change to first order (Example 2.7.8).
- So `∇f` is perpendicular to the level curves of `f`, as `∇G` was normal to the surface `G = K`.
- The usual trap is forgetting to divide by `|v|`. That scales the answer by the length of `v`.

**Worked example.** How fast does `k = e^(x + y²)` change at `(0, 1)` in the direction of
`v = (-1, 1)`? This is CLP's Example 2.7.6. *Predict* `∇k(0, 1)` in terms of `e`.

```scala mdoc:passthrough
lesson.show("k := exp(x + y^2)", "gk := grad(k, x, y)", "x := 0", "y := 1", "gk",
            "v := [[-1], [1]]", "dot(gk, v)/norm(v)", "unset x", "unset y")
```

The gradient is `(e, 2e)`. It prints in decimals because `e` is irrational
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The rate is
`(-e + 2e)/√2 = e/√2 ≈ 1.922`, as in the book.

Which way is steepest? CLP's Example 2.7.8 asks where `p = 5 - x² - 2y²` changes fastest at `(-1, -1)`. *Predict* the
largest rate, and a direction of no change.

```scala mdoc:passthrough
lesson.show("p := 5 - x^2 - 2*y^2", "gp := grad(p, x, y)", "x := -1", "y := -1", "gp",
            "norm(gp)", "dot(gp, [[2], [-1]])", "unset x", "unset y")
```

The gradient is `(2, 4)`. So `p` rises fastest along `(1, 2)/√5`, at the rate `|∇p| = 2√5`. It
falls fastest in the opposite direction, at the rate `-2√5`. The direction `(2, -1)` is at right
angles to the gradient. Along it the rate is `0`, and it is tangent to the level curve through
`(-1, -1)`.

**Your turn.**

1. *By hand, then check.* A hiker is at `(2, 1, 4)` on the hill `z = 6 - xy²`. In which direction
   should she walk to climb most steeply, and what is that slope? What is the slope if she walks
   north (along `(0, 1)`)? In which direction does she stay at the same height? (CLP-3, exercise
   2.7.2.8.)
2. *With the tool.* A point moves along the curve where `G = 2x² - y² + 2z² = 25` meets
   `H = x² - y² + z² = 0`, passing `(3, 5, 4)` with `x` increasing. At what rate per unit
   distance does `F = x² + y² + z²` change there? The curve's tangent is `∇G × ∇H`. (CLP-3,
   Example 2.7.9, where the function is called `f`.)
3. *Explain why.* The rate of change of `f` at `(a, b)` is `3√2` in the direction `(1, 1)/√2`, and
   `5` in the direction `(3, -4)/5`. Find `∇f(a, b)`, and explain why two directions are enough.
   (CLP-3, exercise 2.7.2.5.)

The link under this block opens the REPL with the hill, called `hz`, and `F`, `G` and `H`
defined:

```scala mdoc:passthrough
lesson.prepare("hz := 6 - x*y^2", "F := x^2 + y^2 + z^2", "G := 2*x^2 - y^2 + 2*z^2", "H := x^2 - y^2 + z^2")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The steepest climb is along `(-1, -4)/√17`, with slope `√17`. Walking north, the slope is
`-4`. The height stays the same along `±(4, -1)/√17`. The gradient `(-y², -2xy)` is `(-1, -4)` at
`(2, 1)`. North gives `∇·(0, 1) = -4`. And `(4, -1)` is at right angles to `(-1, -4)`.

```scala mdoc:passthrough
lesson.show("gh := grad(hz, x, y)", "x := 2", "y := 1", "hz", "gh", "norm(gh)",
            "dot(gh, [[0], [1]])", "dot(gh, [[4], [-1]])", "unset x", "unset y")
```

**2.** The rate is `0`. At `(3, 5, 4)`, `∇G = (12, -10, 16)` and `∇H = (6, -10, 8)`. Their cross
product `(80, 0, -60) = 20·(4, 0, -3)` is tangent to the curve, with `x` increasing. Its dot
product with `∇F = (6, 10, 8)` is `0`. Is that an accident of this point? No: `F = 50` all along
the curve. Subtracting `H = 0` from `G = 25` gives `x² + z² = 25`, and then `H = 0` gives
`y² = x² + z² = 25`.

```scala mdoc:passthrough
lesson.show("gF := grad(F, x, y, z)", "gG := grad(G, x, y, z)", "gH := grad(H, x, y, z)", "x := 3", "y := 5", "z := 4", "G", "H",
            "T := cross(gG, gH)", "T", "dot(gF, T)/norm(T)", "unset x", "unset y", "unset z")
```

**3.** `∇f(a, b) = (7, -1)`. Write `∇f = (fa, fb)`. The two rates say `(fa + fb)/√2 = 3√2` and
`(3fa - 4fb)/5 = 5`, that is `fa + fb = 6` and `3fa - 4fb = 25`. Two directions that are not
parallel give two independent linear equations for the two unknown partials. So they determine
the gradient, and with it the rate in every other direction.

```scala mdoc:passthrough
lesson.show("solveSystem([[fa + fb = 6], [3*fa - 4*fb = 25]], fa, fb)")
```

</details>

## Where the habit fails

The formula `D = ∇f·u` needs `f` to be differentiable. Having two partial derivatives does not
guarantee that. CLP's exercise 2.2.2.3 takes `Q = x²y/(x² + y²)`, with `Q(0, 0) = 0`. `Q` is `0`
on both axes, so both partials are `0` at the origin, and `∇Q(0, 0) = (0, 0)`. The formula would
predict a flat tangent plane, `z = 0`, and a zero rate in every direction. But what happens along
the diagonal `x = y = t`?

```scala mdoc:passthrough
lesson.show("Q := x^2*y/(x^2 + y^2)", "x := t", "y := t", "Q", "limit(Q/t, t, 0)", "unset x",
            "unset y")
```

There `Q = t/2`. So moving with velocity `(1, 1)`, the rate is `1/2`. The `0.5` in the answer is
that exact value, as the note says. Yet `∇Q·(1, 1) = 0`. The graph has a crease at the origin, and
no plane fits it. The functions of this course have continuous partials away from a few singular
points, and away from them the formula holds. **At those points, check before you trust it.**

## Recall

Close this page and write down, without looking:

1. the tangent plane to `z = f(x, y)`, and to a surface `G(x, y, z) = K`, at a point;
2. the linear approximation, and what controls its error;
3. the rate of change of `f` in the direction of `v`;
4. the directions of fastest increase, fastest decrease and no change, and the rates.

<details markdown="1">
<summary>Compare with</summary>

1. `z = f + f_x(x - x₀) + f_y(y - y₀)`, with everything at `(x₀, y₀)`. And
   `∇G(P)·(x - x₀, y - y₀, z - z₀) = 0`, with the gradient evaluated at the point first.
2. `f(x₀ + Δx, y₀ + Δy) ≈ f + f_xΔx + f_yΔy`. The error is at most `(M/2)(|Δx| + |Δy|)²` when
   the second partials are at most `M` in size. It shrinks like the square of the step.
3. `∇f·v/|v|` per unit distance, and `∇f·v` per unit time when moving with velocity `v`.
4. The fastest increase is along `∇f`, at the rate `|∇f|`. The fastest decrease is along `-∇f`,
   at the rate `-|∇f|`. There is no change at right angles to `∇f`, along the level curve: the
   rate is `0`.

</details>

## Mixed practice

1. Find the tangent plane to `27/√(x² + y² + z² + 3) = 9` at `(2, 1, 1)`. Can you simplify the
   surface first? (CLP-3, exercise 2.5.3.6.)
2. The legs of a right triangle measure `3 ± 0.1` and `4 ± 0.2`. Estimate the largest error in
   the hypotenuse. (CLP-3, exercise 2.6.3.6.)
3. At the origin, `f` increases fastest in the direction `(1, 2)`. Find a unit vector tangent to the
   level curve of `f` through the origin. (CLP-3, exercise 2.7.2.19.)
4. Find the linear approximation of `e²ˣ sin(3y)` at the origin, and the quadratic one by
   multiplying Maclaurin polynomials, as in [CA 08B](../08b/). (CLP-3, Example 2.6.17.)
5. Find the rate of change of `f = 3x - 4y` at `(0, 2)` in the direction of `-2i`. (CLP-3, exercise
   2.7.2.3(a).)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), and on paper where
the algebra is short.

<details markdown="1">
<summary>Solutions</summary>

**1.** `2x + y + z = 6`. The surface is the sphere `x² + y² + z² = 6`, since the equation says
`√(x² + y² + z² + 3) = 3`. Its normal at `(2, 1, 1)` is `(4, 2, 2)`. The gradient of the
unsimplified left side points the opposite way, and it gives the same plane:

```scala mdoc:passthrough
lesson.show("B := 27*(x^2 + y^2 + z^2 + 3)^(-1/2)", "nB := grad(B, x, y, z)", "x := 2",
            "y := 1", "z := 1", "B", "nB", "unset x", "unset y", "unset z")
```

**2.** About `0.22`. Let `c = √(a² + b²)`. At `(3, 4)`, `c_a = a/c = 3/5` and `c_b = b/c = 4/5`.
In the worst case the errors add up: `3/5·0.1 + 4/5·0.2 = 11/50`.

```scala mdoc:passthrough
lesson.show("c := (a^2 + b^2)^(1/2)", "ca := derive(c, a)", "cb := derive(c, b)", "a := 3", "b := 4",
            "ca*0.1 + cb*0.2", "unset a", "unset b")
```

**3.** `±(2, -1)/√5`. The gradient points along `(1, 2)`, and the level curve runs at right
angles to it. `(2, -1)` is at right angles to `(1, 2)`. Dividing by `√5` makes it a unit vector.

```scala mdoc:passthrough
lesson.show("dot([[1], [2]], [[2], [-1]])", "norm([[2], [-1]])")
```

**4.** The linear approximation is `3y`, and the quadratic one is `3y + 6xy`. The product of the
Maclaurin polynomials `1 + 2x` and `3y` holds every term of degree at most two, because `sin(3y)`
has no term in `y²`. The term `6xy` is the mixed partial `f_xy(0, 0) = 6` at work.

```scala mdoc:passthrough
lesson.show("expand maclaurin(exp(2*x), x, 1)*maclaurin(sin(3*y), y, 1)")
```

**5.** `-3`. The gradient is the constant `(3, -4)`, and the unit vector along `-2i` is `(-1, 0)`.

```scala mdoc:passthrough
lesson.show("dot(grad(3*x - 4*y, x, y), [[-2], [0]])/norm([[-2], [0]])")
```

</details>

## More practice

Try CLP-3's exercises: in
[section 2.5](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_tangent_planes.html),
exercises 5, 8, 10 and 16; in
[section 2.6](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_lin_approx.html), exercises
4, 7, 12, 18 and 24; in
[section 2.7](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_directional_derivatives.html),
exercises 10, 12, 14, 17 and 34. The answers are in the book's appendices.

## Next

[CA 09C](../09c/) looks for the points where the tangent plane is flat, `∇f = 0`, and sorts them
into maxima, minima and saddles. With a constraint `g = 0`, it looks for the points where `∇f` is
parallel to `∇g`.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), sections 2.5 to 2.7: Examples
2.5.7, 2.6.7, 2.6.15, 2.6.17, 2.7.6, 2.7.8 and 2.7.9, and exercises 2.2.2.3, 2.5.3.6, 2.5.3.7(a),
2.6.3.2, 2.6.3.6, 2.6.3.16, 2.7.2.3(a), 2.7.2.5, 2.7.2.8 and 2.7.2.19; the results cited are
Theorems 2.5.1 and 2.5.5, Warning 2.5.9, Equations 2.6.1, 2.6.14, 2.7.3 and 2.7.4, and
Definitions 2.7.1 and 2.7.5. **Changes:** the computations are done with Leonardo, gradients and
normals as columns, tangent vectors by `cross`; some functions are renamed (`g`, `hz`, `F`, `Q`);
the prose is this course's own, and no passage of the book is reproduced. The warm-up is the
course's own. The lesson is shared under the same licence, CC BY-NC-SA 4.0. The stick-figure
picture is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
