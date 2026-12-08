---
title: "CA 05A - Areas and volumes"
permalink: /ca/05a/
nav_order: 11
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 05A - Areas and volumes

**Goal:** find where two curves meet, compute the area between them, and compute the volume of a
solid by slicing it into discs, washers, shells or other cross-sections.

**Before you start**

- **Prerequisites:** [CA 04B](../04b/) (the exact value of a definite integral from the
  antiderivative at both ends, against Leonardo's definite `integral`) and [CA 01B](../01b/) (`solve`).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 1.5, Area between curves](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_area.html),
  and [section 1.6, Volumes](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_int_volumes.html),
  with its optional subsection 1.6.1 on cylindrical shells.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [7.1 Area between curves](https://opentext.uleth.ca/apex-calculus/sec_ABC.html),
  [7.2 Volume by cross-sectional area; disk and washer methods](https://opentext.uleth.ca/apex-calculus/sec_disk.html)
  and [7.3 The shell method](https://opentext.uleth.ca/apex-calculus/sec_shell_method.html).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation) for the
points where two curves meet, the indefinite
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration) and
the definite one
([`integral(f, x, a, b)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration)).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Compute `∫₀² x³ dx`.
2. Find `∫ x(x² + 1)⁴ dx`.
3. Differentiate `x·ln x`.

<details markdown="1">
<summary>Answers</summary>

1. `4`: the antiderivative `x⁴/4` is `4` at 2 and `0` at 0 ([CA 04B](../04b/)).
2. `(x² + 1)⁵/10 + C`, with `u = x² + 1` and `du = 2x dx` ([CA 04B](../04b/)).
3. `ln x + 1`, by the product rule ([CA 02B](../02b/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[CA 04A](../04a/) built the definite integral as a sum of thin rectangles under one curve. This
lesson keeps the sum and changes what is being sliced: a region between two curves, then a solid.
The integral is the easy part, and Leonardo does it. The work is in the setup: where the region
starts and stops, which curve is on top, what shape each slice has. That setup is what engineers
do when they size a tank, and what every later application of integration repeats.

Think of a deli slicer. To know how much salami is on the counter, slice it thin: each slice is
almost a flat disc, its volume is its area times its thickness, and the salami is the sum of its
slices. A pineapple ring is a slice with a hole, so its area is the big circle minus the hole. An
area between two curves is the same idea one dimension down: thin strips, each as tall as the top
curve minus the bottom one.

![Two panels. Left: a butcher behind a deli counter slices a salami into thin round slices, and says that to know how much salami there is, he adds up the slices, area times thickness. Right: the butcher holds up a pineapple ring; a customer says that this one has a hole, and the butcher answers that it is the big circle minus the hole, pi times R squared minus r squared.](CA%20-%2005A%20-%20Comic.svg)

The lesson has two cycles: **the area between curves**, then **volumes** by discs, washers,
shells and other cross-sections. A last section shows what happens when the two curves cross.

## Area between curves

**Read:** CLP-2,
[section 1.5](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_area.html). Study it before
going on.

**Key idea.**

- The area between a top curve `T(x)` and a bottom curve `B(x)` for `a ≤ x ≤ b` is
  `∫ₐᵇ (T(x) - B(x)) dx`: each vertical strip is `T(x) - B(x)` tall.
- The limits are often the points where the curves meet: solve `T(x) = B(x)`.
- When the region is bounded on the left and right by curves `x = L(y)` and `x = R(y)`, slice it
  horizontally: the area is `∫ (R(y) - L(y)) dy`, with limits in `y`.
- Leonardo's definite integral is exact when the value is a fraction ([CA 04B](../04b/)), and
  in decimals when it is irrational.
- The usual trap: `T - B` must be top minus bottom on the whole interval. Where the curves cross
  they swap roles, and the interval has to be split ("Where the habit fails", below).

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-2, Example 1.5.3: the region between `y = x²` and `y = 6x - 2x²`. *Predict* where the two
curves meet. `solve` binds the roots it finds to `x_1` and `x_2`
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)), and the two `unset` lines free
those names again:

```scala mdoc:passthrough
lesson.show("solve(x^2 = 6*x - 2*x^2, x)", "unset x_1", "unset x_2")
```

The curves meet at `x = 0` and `x = 2`. At `x = 1` the first gives 1 and the second 4, so
`6x - 2x²` is on top. The block gives the antiderivative of top minus bottom, then the
definite integral ([CA 04B](../04b/)):

```scala mdoc:passthrough
lesson.show("integral((6*x - 2*x^2) - x^2, x)", "integral((6*x - 2*x^2) - x^2, x, 0, 2)")
```

The area is 4, as in CLP. Leonardo leaves the antiderivative unsimplified
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)); it is `3x² - x³`, which is 4 at
2 and 0 at 0.

CLP-2, Example 1.5.4: the region between `y² = 2x + 6` and `y = x - 1`. The parabola is
easier to read as `x = y²/2 - 3`, a left boundary, and the line as `x = y + 1`, a right one, so
the slices are horizontal and the limits are values of `y`. *Predict* them.

```scala mdoc:passthrough
lesson.show("solve(y^2/2 - 3 = y + 1, y)", "unset y_1", "unset y_2",
            "integral((y + 1) - (y^2/2 - 3), y, -2, 4)")
```

The curves meet at `y = -2` and `y = 4`, and the area is 18.

**Your turn.**

1. *By hand, then check.* Find the area of the finite region between `y = x` and
   `y = 3x - x²`. (CLP-2, section 1.5, exercise 8.)
2. *With the tool.* Find the total area enclosed by `f(x) = 2x² + 5x - 3` and
   `g(x) = x² + 4x - 1`. (APEX, section 7.1, exercise 13.) The link below opens the REPL with
   `f` and `g` defined.
3. *Explain why.* Slicing Example 1.5.4 vertically needs two integrals, not one. Why? And which
   way of slicing is the better one?

```scala mdoc:passthrough
lesson.prepare("f := 2*x^2 + 5*x - 3", "g := x^2 + 4*x - 1")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The area is `4/3`. The curves meet where `x = 3x - x²`, at `x = 0` and `x = 2`. At
`x = 1` the parabola gives 2 and the line 1, so the parabola is on top, and
`∫₀² (2x - x²) dx = 4 - 8/3 = 4/3`. Leonardo gives the same fraction:

```scala mdoc:passthrough
lesson.show("solve(3*x - x^2 = x, x)", "unset x_1", "unset x_2",
            "integral((3*x - x^2) - x, x, 0, 2)")
```

**2.** The area is `9/2`. The curves meet at `x = -2` and `x = 1`. At `x = 0`, `g` gives `-1` and
`f` gives `-3`, so `g` is on top:

```scala mdoc:passthrough
lesson.show("solve(f = g, x)", "unset x_1", "unset x_2", "integral(g - f, x, -2, 1)")
```

**3.** For `-3 ≤ x ≤ -1` a vertical strip runs between the two halves of the parabola,
`y = ±√(2x + 6)`, so it is `2√(2x + 6)` tall. For `-1 ≤ x ≤ 5` it runs from the line up to the
upper half. The bottom curve changes at `x = -1`, so the area is two integrals:

```scala mdoc:passthrough
lesson.show("integral(2*(2*x + 6)^(1/2), x, -3, -1) + integral((2*x + 6)^(1/2) - (x - 1), x, -1, 5)")
```

Both ways give 18, but the vertical slices need two integrals of a square root, and the
horizontal ones a single polynomial. The slicing direction that gives the simpler integrand is
the better one.

</details>

## Volumes

**Read:** CLP-2,
[section 1.6](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_int_volumes.html), with
subsection 1.6.1. Study it before going on.

**Key idea.**

- The volume of a solid is `∫ A(x) dx`, where `A(x)` is the area of its cross-section at `x`.
- A region rotated about an axis has round slices: a **disc** of radius `r`, area `πr²`, or a
  **washer** with outer radius `R` and inner radius `r`, area `π(R² - r²)`. Radii are measured from
  the axis of rotation.
- Rotated about a vertical axis, the region can be sliced horizontally, integrating in `y`, or cut
  into **cylindrical shells**, `∫ 2π·(radius)·(height) dx` (CLP subsection 1.6.1).
- In exact mode `pi` stays a symbol, but an integral with `π` inside comes in decimals. For an
  exact volume, keep `π` outside the integral: integrate the rest exactly and multiply by `π`.
- The usual trap: a washer's area is `π(R² - r²)`, not `π(R - r)²`.

**Worked example.** CLP-2, Examples 1.6.4, 1.6.5 and 1.6.9 rotate one region, under `y = √x` for
`0 ≤ x ≤ 4`, about two axes. About the `x`-axis each slice is a disc of radius `√x`, with area
`πx`:

```scala mdoc:passthrough
lesson.show("integral(x, x, 0, 4)")
```

The volume is `8π`. Now rotate the same region about the `y`-axis. *Predict* whether the volume
is larger or smaller than `8π`. Sliced horizontally, at height `y` the region runs from `x = y²`
to `x = 4`, so each slice is a washer with `R = 4` and `r = y²`, and area `π(16 - y⁴)`, for
`0 ≤ y ≤ 2`. With `π` kept outside:

```scala mdoc:passthrough
lesson.show("integral(16 - y^4, y, 0, 2)")
```

The volume is `128π/5`, larger than `8π`: the region's far edge, at `x = 4`, now sweeps the
largest circle. Cylindrical shells give the same volume from a second direction: the shell at `x`
has radius `x` and height `√x`, so the integrand is `2πx·√x`:

```scala mdoc:passthrough
lesson.show("integral(2*x*x^(1/2), x, 0, 4)")
```

Both give `128/5`. With `π` outside the integral the volume stays exact; with `π` inside it
comes in decimals, and `==` confirms that the two agree
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)):

```scala mdoc:passthrough
lesson.show("pi*integral(16 - y^4, y, 0, 2)", "integral(pi*(16 - y^4), y, 0, 2)",
            "integral(pi*(16 - y^4), y, 0, 2) == 128*pi/5")
```

A washer between two curves, from APEX, Example 7.2.14: the region between
`y = x² - 2x + 2` and `y = 2x - 1`, rotated about the `x`-axis. At `x = 2` the line gives 3 and
the parabola 2, so the line is the outer radius. *Predict* the limits.

```scala mdoc:passthrough
lesson.show("solve(x^2 - 2*x + 2 = 2*x - 1, x)", "unset x_1", "unset x_2",
            "integral((2*x - 1)^2 - (x^2 - 2*x + 2)^2, x, 1, 3)")
```

The volume is `104π/15`. The integral with `π` inside agrees, in decimals:

```scala mdoc:passthrough
lesson.show("integral(pi*((2*x - 1)^2 - (x^2 - 2*x + 2)^2), x, 1, 3)",
            "integral(pi*((2*x - 1)^2 - (x^2 - 2*x + 2)^2), x, 1, 3) == 104*pi/15")
```

**Your turn.**

1. *By hand, then check.* A solid is 2 m high, and its horizontal cross-section at height `x` is
   a square of side `2/(1 + x)` m. Find its volume. (CLP-2, section 1.6, exercise 14.)
2. *With the tool.* A solid's base is the region between `y = x²` and `y = 8 - x²`, and its
   cross-sections perpendicular to the `x`-axis are squares with one side in the base. Find its
   volume exactly. (CLP-2, section 1.6, exercise 15.) The link below opens the REPL with the two
   curves defined as `top` and `bottom`.
3. *Explain why.* For the region of APEX's Example 7.2.14, a classmate takes each washer's area
   as `π(R - r)²`. Why is that wrong, and how far off is the answer?

```scala mdoc:passthrough
lesson.prepare("top := 8 - x^2", "bottom := x^2")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The volume is `8/3` m³. A square of side `2/(1 + x)` has area `4/(1 + x)²`, and
`∫₀² 4/(1 + x)² dx = 4(1 - 1/3) = 8/3`:

```scala mdoc:passthrough
lesson.show("integral(4/(1 + x)^2, x, 0, 2)")
```

**2.** The volume is `2048/15`. The curves meet at `x = ±2`, and the square at `x` has side
`top - bottom = 8 - 2x²`, so its area is `(top - bottom)²`:

```scala mdoc:passthrough
lesson.show("solve(top = bottom, x)", "unset x_1", "unset x_2", "integral((top - bottom)^2, x, -2, 2)")
```

**3.** `π(R - r)²` is the area of a disc whose radius is the washer's width, not the area of the
washer. A washer is the big disc minus the hole, `πR² - πr²`, and `R² - r²` is not `(R - r)²`.
The wrong formula gives about `3.35` where the right one gives about `21.78`:

```scala mdoc:passthrough
lesson.show("integral(pi*((2*x - 1) - (x^2 - 2*x + 2))^2, x, 1, 3)")
```

</details>

## Where the habit fails

The habit from the first cycle is to integrate top minus bottom once, from the first meeting
point to the last. CLP-2, Example 1.5.5 asks for the area between `y = sin x` and `y = 1/√2` for
`0 ≤ x ≤ π/2`. The curves cross at `x = π/4`, so neither is on top throughout. `1/√2` is typed
as `2^(-1/2)`, and the first line checks the crossing point. *Predict* the sign of the second
answer.

```scala mdoc:passthrough
lesson.show("sin(pi/4) == 2^(-1/2)", "integral(sin(x) - 2^(-1/2), x, 0, pi/2)",
            "integral(abs(sin(x) - 2^(-1/2)), x, 0, pi/2)",
            "integral(2^(-1/2) - sin(x), x, 0, pi/4) + integral(sin(x) - 2^(-1/2), x, pi/4, pi/2)",
            "integral(abs(sin(x) - 2^(-1/2)), x, 0, pi/2) == 2^(1/2) - 1")
```

The single integral is negative: it adds the part where the sine is on top and subtracts the part
where it is below, so the two pieces partly cancel. An area counts both pieces positively. Either
integrate `|T - B|`, or split at the crossing point and take top minus bottom on each piece, as
CLP does. Both give `0.41421`, and `==` confirms CLP's exact answer `√2 - 1`.

## Recall

Close this page and write down, without looking:

1. the integral for the area between two curves, and where its limits come from;
2. when to slice horizontally instead of vertically;
3. the area of a disc slice, of a washer slice, and the integrand of a cylindrical shell;
4. what to do when the two curves cross inside the interval.

<details markdown="1">
<summary>Compare with</summary>

1. `∫ₐᵇ (T(x) - B(x)) dx`, top minus bottom. The limits are given, or are the points where the
   curves meet, found by solving `T(x) = B(x)`.
2. When the boundaries are easier to write as `x = L(y)` and `x = R(y)`, or when vertical strips
   would change their bottom or top curve partway: then `∫ (R(y) - L(y)) dy`.
3. A disc has area `πr²`, a washer `π(R² - r²)` with the radii measured from the axis, and a
   shell contributes `2π·(radius)·(height)` per unit thickness.
4. Split the interval at the crossing point, so that top minus bottom is positive on each piece,
   or integrate the absolute value of the difference.

</details>

## Mixed practice

1. Find the area of the region bounded by `x = 0`, `x = 3`, `y = x + 2` and `y = x²`. (CLP-2,
   section 1.5, exercise 15.)
2. Find the volume of the solid made by rotating the finite region between `y = 1/x` and
   `3x + 3y = 10` about the `x`-axis. (CLP-2, section 1.6, exercise 9.)
3. Two wooden balls, of radius 2 and of radius 5, are each drilled straight through the centre,
   so that what is left is a ring 2 high. Which ring holds more wood? (Modelled on CLP-2,
   Example 1.6.7.)
4. For which `c > 0` does the region between `y = x²` and `y = c` have area 36?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The area is `31/6`. The curves cross where `x² = x + 2`, at `x = -1` and `x = 2`, and
only `x = 2` is inside `[0, 3]`. On `[0, 2]` the line is on top; on `[2, 3]` the parabola is. So
the area is the integral of line minus parabola on `[0, 2]`, minus the same integral on `[2, 3]`:

```scala mdoc:passthrough
lesson.show("solve(x^2 = x + 2, x)", "unset x_1", "unset x_2",
            "integral(x + 2 - x^2, x, 0, 2) - integral(x + 2 - x^2, x, 2, 3)",
            "integral(abs(x + 2 - x^2), x, 0, 3)")
```

The integral of the absolute value agrees, in decimals.

**2.** The volume is `512π/81`. The line is `y = 10/3 - x`. Multiplying `1/x = 10/3 - x` by `x`
gives `x² - 10x/3 + 1 = 0`, so the curves meet at `x = 1/3` and `x = 3`; between them the line is
above the hyperbola, so it gives the outer radius:

```scala mdoc:passthrough
lesson.show("solve(x^2 - 10*x/3 + 1 = 0, x)", "unset x_1", "unset x_2",
            "integral((10/3 - x)^2 - 1/x^2, x, 1/3, 3)",
            "integral(pi*((10/3 - x)^2 - 1/x^2), x, 1/3, 3) == 512*pi/81")
```

The integral without `π` is `512/81`, and with `π` inside it agrees with `512π/81`.

**3.** Both rings hold `4π/3` of wood. A ring 2 high is left when the hole's radius is
`√(R² - 1)`, for a ball of radius `R`. At height `z` the washer has outer radius `√(R² - z²)`, so
its area is `π((R² - z²) - (R² - 1)) = π(1 - z²)`: `R` cancels before any integral is taken. The
bigger ball loses a wider hole, and the two effects balance exactly:

```scala mdoc:passthrough
lesson.show("ring(R) := integral((R^2 - z^2) - (R^2 - 1), z, -1, 1)", "ring(2)", "ring(5)")
```

**4.** `c = 9`. The curves meet at `x = ±√c`, and by symmetry the area is
`2∫₀^√c (c - x²) dx = (4/3)c^(3/2)`:

```scala mdoc:passthrough
lesson.show("solve(4/3*c^(3/2) = 36, c)", "unset c")
```

</details>

## More practice

CLP-2's exercises at the end of
[section 1.5](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_area.html), numbers 7 to 13, and
of [section 1.6](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_int_volumes.html), numbers 8
to 16. The answers are in the book's appendix.

## Next

[CA 05B](../05b/) gives these integrals a physical meaning: the work done by a varying force, the
average of a function, the centre of mass of a region, and separable differential equations.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus* (University of
British Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)),
and is shared under the same licence. The worked examples and some exercises take their numbers
from CLP-2: Examples 1.5.3, 1.5.4, 1.5.5, 1.6.4, 1.6.5 and 1.6.9; exercises 8 and 15 of section
1.5 and 9, 14 and 15 of section 1.6; mixed-practice exercise 3 is modelled on Example 1.6.7.
Example 7.2.14 and exercise 13 of section 7.1 come from Hartman et al., *APEX Calculus*
(CC BY-NC 4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)).
**Changes:** the computations are done with Leonardo, and the prose is this course's own; no
passage of either book is reproduced. The warm-up, the remaining exercises and the solutions are
the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
