---
title: "CA 02D - Implicit derivatives and the mean value theorem"
permalink: /ca/02d/
nav_order: 6
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 02D - Implicit derivatives and the mean value theorem

**Goal:** find the slope of a curve given by an equation, differentiate the inverse
trigonometric functions, and use the mean value theorem to locate a point and to bound a
function.

**Before you start**

- **Prerequisites:** [CA 02C](../02c/) (the chain rule and the logarithm), [CA 02B](../02b/)
  (the other rules of differentiation) and [CA 02A](../02a/) (tangent lines, reading a function
  at a point).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 2.11, Implicit Differentiation](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_11.html),
  [section 2.12, Inverse Trigonometric Functions](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_invTrig.html),
  and [section 2.13, The Mean Value Theorem](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_mvt.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [2.6, Implicit Differentiation](https://opentext.uleth.ca/apex-calculus/sec_imp_deriv.html),
  [2.7, Derivatives of Inverse Functions](https://opentext.uleth.ca/apex-calculus/sec_deriv_inverse_function.html),
  and [3.2, The Mean Value Theorem](https://opentext.uleth.ca/apex-calculus/sec_mvt.html).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:**
[`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation) for the
mean value point, [`unset`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands)
after it, [`asin`, `acos` and `atan`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#mathematical-functions),
and [`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) on formulas
in `x` and `y`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Differentiate `e^(x²)`.
2. Differentiate `x·ln x`.
3. Find the tangent line to `y = 1/x` at `x = 1`.

<details markdown="1">
<summary>Answers</summary>

1. `2x·e^(x²)`, by the chain rule.
2. `ln x + 1`, by the product rule: `1·ln x + x·(1/x)`.
3. `y = 2 - x`: the slope is `-1/x² = -1` at `x = 1`, and the line passes through `(1, 1)`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[CA 02B](../02b/) and [CA 02C](../02c/) differentiated formulas. Two tools take the derivative
further. Implicit differentiation finds slopes on curves that no single formula describes, such
as a circle, and through them the derivatives of the inverse trigonometric functions. The mean
value theorem links the derivative at one point to the change of the function over a whole
interval, and it is what lets a sign of `f'` say that `f` increases.

The mean value theorem is the average-speed camera. Two cameras on a motorway, 100 km apart,
record a car one hour apart: its average speed was 100 km/h. Then at some instant in between its
speedometer read exactly 100. The theorem guarantees that instant, but not where it is: finding
it is a separate job, here for `solve`.

![Two panels. Left: a car speeds past two roadside cameras, one stamped 12:00 at kilometre 0 and one stamped 13:00 at kilometre 100, and a sign reads average speed 100 km/h. Right: a police officer at the driver's window says that at some instant the speedometer read exactly 100, and the driver asks which instant; the officer answers that the theorem does not say.](CA%20-%2002D%20-%20Comic.svg)

The lesson has two cycles: **implicit differentiation and inverse functions**, then **the mean
value theorem**.

## Implicit differentiation and inverse functions

**Read:** CLP-1, [section 2.11](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_11.html)
and [section 2.12](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_invTrig.html). Study them
before going on.

**Key idea.**

- An equation `F(x, y) = 0` can define `y` as a function of `x` near a point, without a formula
  for it. Differentiate both sides in `x`, applying the chain rule to every `y`, which brings a
  factor `y'`; then solve for `y'`.
- Collected, the result is `y' = -Fₓ/Fᵧ`, where `Fₓ` is the derivative of `F` with `y` held
  fixed and `Fᵧ` the derivative with `x` held fixed. `derive(F, x)` treats `y` as a constant, so
  it computes `Fₓ`. The tangent is vertical where `Fᵧ = 0`.
- `arcsin` inverts `sin` restricted to `[-π/2, π/2]` (Definition 2.12.4). Differentiating
  `sin y = x` implicitly gives `y' = 1/cos y = 1/√(1 - x²)`, and `arccos`, `arctan` follow alike
  (Theorem 2.12.8). Leonardo spells them `asin`, `acos` and `atan`.
- The usual trap: the derivative of `y²` is `2y·y'`, not `2y`, because `y` depends on `x`.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-1's Example 2.11.1 asks for the tangent to `y = y³ + xy + x³` at `x = 1`. Move everything to
one side, `F = y³ + xy + x³ - y`, and the curve is `F = 0`. At `x = 1` the equation becomes
`y³ + 1 = 0`, so the point is `(1, -1)`. *Predict* the sign of the slope there.

```scala mdoc:passthrough
lesson.show("F := y^3 + x*y + x^3 - y", "slope := -derive(F, x)/derive(F, y)", "slope",
            "x := 1", "y := -1", "F", "slope", "unset x", "unset y", "expand -1 - 2/3*(x - 1)")
```

`F` is `0` at `(1, -1)`, which confirms that the point lies on the curve, and the slope is
`-2/3`. The tangent is `y = -2x/3 - 1/3`, the book's `2x + 3y = -1`. `slope` was defined while
`x` and `y` were free, so it stays a formula and gives its value wherever the names point
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)).

Example 2.11.3 crosses the `x`-axis twice: `x² - xy + y² = 3` meets `y = 0` at `x = ±√3`, typed
`3^(1/2)`. *Predict* how the two tangents compare.

```scala mdoc:passthrough
lesson.show("H := x^2 - x*y + y^2 - 3", "hs := -derive(H, x)/derive(H, y)", "y := 0",
            "x := 3^(1/2)", "H", "hs", "x := -3^(1/2)", "H", "hs", "unset x", "unset y")
```

The slope is `2` at both points, so the two tangents are parallel.

The inverse sine, implicitly: `y = arcsin x` means `sin y = x`, the curve `sin y - x = 0`. Then
the derivatives of the three inverse functions, and the values of Example 2.12.3:

```scala mdoc:passthrough
lesson.show("P := sin(y) - x", "-derive(P, x)/derive(P, y)", "derive(asin(x), x)", "derive(acos(x), x)",
            "derive(atan(x), x)", "x := 1/2", "derive(asin(x), x)", "unset x",
            "asin(1/2)", "asin(sin(11*pi/16))")
```

`-(-1/cos y)` is `1/cos y`, and with `cos y = √(1 - sin²y) = √(1 - x²)`, positive because
`y` lies in `[-π/2, π/2]`, it is the derivative of `asin`. At `x = 1/2` Leonardo gives the exact
`2√3/3 = 2/√3`. The values of `asin` come in decimals: `0.5236` is `π/6`, and `0.98175` is
`5π/16`, not `11π/16`, since `arcsin` always answers in `[-π/2, π/2]`.

**Your turn.**

1. *By hand, then check.* Find `dy/dx` for `xy + eˣ + eʸ = 1`. (CLP-1, section 2.11, exercise 4.)
2. *With the tool.* Find the slope of `y³ + x²y⁴ = 1 + 2x` at `(0, 1)`, and the tangent line
   there. (APEX, Example 2.6.5.) The link below opens the REPL with `G` defined as
   the curve, moved to one side.
3. *Explain why.* The derivative of `arcsin x + arccos x` is `0`. What does that say about the
   function? (CLP-1, section 2.12, exercise 12.)

```scala mdoc:passthrough
lesson.prepare("G := y^3 + x^2*y^4 - (1 + 2*x)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `dy/dx = -(y + eˣ)/(x + eʸ)`. Differentiating in `x` gives
`y + x·y' + eˣ + eʸ·y' = 0`, so `y'(x + eʸ) = -(y + eˣ)`. The same from `-Fₓ/Fᵧ`:

```scala mdoc:passthrough
lesson.show("-derive(x*y + exp(x) + exp(y) - 1, x)/derive(x*y + exp(x) + exp(y) - 1, y)")
```

**2.** The slope is `2/3`, and the tangent is `y = 2x/3 + 1`. `G` is `0` at `(0, 1)`, so the point
lies on the curve:

```scala mdoc:passthrough
lesson.show("gs := -derive(G, x)/derive(G, y)", "x := 0", "y := 1", "G", "gs", "unset x", "unset y")
```

**3.** That the function is constant on `(-1, 1)`: a function whose derivative is `0` on an
interval does not change there (Corollary 2.13.12, in the next cycle). Its value at any point
gives the constant, `π/2 ≈ 1.5708` (CLP-1, Example 2.13.14):

```scala mdoc:passthrough
lesson.show("derive(asin(x) + acos(x), x)", "asin(0) + acos(0)", "asin(1/2) + acos(1/2)")
```

</details>

## The mean value theorem

**Read:** CLP-1, [section 2.13](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_mvt.html).
Study it before going on.

**Key idea.**

- **Mean value theorem:** if `f` is continuous on `[a, b]` and differentiable on `(a, b)`, some `c`
  in `(a, b)` has `f'(c) = (f(b) - f(a))/(b - a)` (Theorem 2.13.5). **Rolle's theorem** is the
  case `f(a) = f(b)`, where `f'(c) = 0` (Theorem 2.13.1).
- The theorem says that `c` exists, not where. When `f'(x) = m` can be solved, `solve` finds the
  candidates; keep those inside `(a, b)`.
- Its uses: bounds (`f(b) = f(a) + f'(c)(b - a)` with `f'` bounded), counting roots (Rolle
  forbids two roots where `f' ≠ 0`), and `f' = 0` on an interval implying `f` constant
  (Corollaries 2.13.12 and 2.13.13).
- The hypotheses matter: without continuity on `[a, b]`, or differentiability on `(a, b)`, no `c`
  need exist (Examples 2.13.9 and 2.13.10).
- In Leonardo, define `f(x) := …` and read `f(a)` and `f(b)` directly
  ([CA 02A](../02a/)); `derive(f, x)` is still the derivative's formula.

**Worked example.** CLP-1's Example 2.13.6 takes `f(x) = 3x² - 4x + 2` on `[-1, 1]`. The block
reads `f(-1)` and `f(1)`:

```scala mdoc:passthrough
lesson.show("f(x) := 3*x^2 - 4*x + 2", "f(-1)", "f(1)")
```

The secant slope is `(1 - 9)/2 = -4`. *Predict* the point `c`, then let `solve` find it.
`solve` binds its unknown, so `x` is unset afterwards
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)):

```scala mdoc:passthrough
lesson.show("solve(derive(f, x) = -4, x)", "unset x")
```

`6c - 4 = -4` gives `c = 0`, in the middle of the interval. A cubic can have two such points.
APEX's Example 3.2.6 takes `x³ + 5x + 5` on `[-3, 3]`:

```scala mdoc:passthrough
lesson.show("q(x) := x^3 + 5*x + 5", "q(-3)", "q(3)", "solve(derive(q, x) = 14, x)", "unset x_1",
            "unset x_2")
```

The secant slope is `(47 + 37)/6 = 14`, and both roots of `3c² + 5 = 14`, `±√3`, lie inside
`(-3, 3)`. With two roots, `solve` binds `x_1` and `x_2`, and both are unset.

Rolle's theorem counts roots, in Example 2.13.3: `2x - 1 = sin x` has exactly one solution. The
function `2x - 1 - sin x` goes from `-1` at `0` to more than `0` at `2`, so it has a root; its
derivative `2 - cos x` is at least `1`, so by Rolle it cannot have two. `solve` finds the one:

```scala mdoc:passthrough
lesson.show("solve(2*x - 1 = sin(x), x)", "unset x")
```

The root is `0.88786`, the book's `0.887862…` to five places.

**Your turn.**

1. *By hand, then check.* Find the point that the mean value theorem promises for `x³` on
   `[0, 3]`.
2. *With the tool.* Find the point `c` that the mean value theorem promises for `eˣ` on `[0, T]`,
   first as a formula and then for `T = 3`. (CLP-1, section 2.13, exercise 16.)
3. *Explain why.* `f(x) = 1/x²` has `f(-1) = f(1) = 1`. Why is there no `c` in `(-1, 1)` with
   `f'(c) = 0`, and why does Rolle's theorem not fail? (APEX, Example 3.2.1.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** `c = √3`. The secant slope is `(27 - 0)/3 = 9`, and `3c² = 9` gives `c = ±√3`, of which
only `√3 ≈ 1.73` lies in `(0, 3)`:

```scala mdoc:passthrough
lesson.show("solve(3*x^2 = 9, x)", "unset x_1", "unset x_2")
```

**2.** `c = ln((eᵀ - 1)/T)`, which is `1.85032` for `T = 3`. The secant slope is `(eᵀ - 1)/T`,
and `eᶜ` equals it where `c` is its logarithm. `solve` and the formula agree:

```scala mdoc:passthrough
lesson.show("solve(exp(x) = (exp(3) - 1)/3, x)", "unset x", "ln((exp(3) - 1)/3)")
```

**3.** `f'(x) = -2/x³` is never `0`, so no `c` exists, and `solve` comes back as written
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). Rolle's
theorem does not fail, because its hypothesis fails: `1/x²` is not continuous on `[-1, 1]`, as it
is undefined at `0`.

```scala mdoc:passthrough
lesson.show("derive(1/x^2, x)", "solve(-2/x^3 = 0, x)")
```

</details>

## Recall

Close this page and write down, without looking:

1. the slope of the curve `F(x, y) = 0`, and how Leonardo computes it;
2. the derivatives of `arcsin x`, `arccos x` and `arctan x`;
3. the mean value theorem, with its hypotheses;
4. how Leonardo finds the point `c` of the mean value theorem.

<details markdown="1">
<summary>Compare with</summary>

1. `y' = -Fₓ/Fᵧ`, from differentiating `F(x, y(x)) = 0`: in Leonardo,
   `-derive(F, x)/derive(F, y)`, then `x` and `y` bound to the point.
2. `1/√(1 - x²)`, `-1/√(1 - x²)` and `1/(1 + x²)`.
3. If `f` is continuous on `[a, b]` and differentiable on `(a, b)`, then
   `f'(c) = (f(b) - f(a))/(b - a)` for some `c` in `(a, b)`.
4. `solve(derive(f, x) = m, x)`, with `m` the secant slope; keep the roots that lie in `(a, b)`,
   and `unset` the names that `solve` bound.

</details>

## Mixed practice

1. Find the tangent line to the circle `x² + y² = 25` at `(3, 4)`.
2. Differentiate `arcsin(x/3)`. Where does the derivative exist? (CLP-1, section 2.12,
   exercise 6.)
3. `f(0) = 3`, and `1 ≤ f'(x) ≤ 4` for every `x`. What can `f(2)` be?
4. Differentiate `ln(1 + x²)`. ([CA 02C](../02c/))

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `y = -3x/4 + 25/4`. The slope is `-x/y = -3/4` at `(3, 4)`:

```scala mdoc:passthrough
lesson.show("C := x^2 + y^2 - 25", "cs := -derive(C, x)/derive(C, y)", "x := 3", "y := 4", "C", "cs",
            "unset x", "unset y", "expand 4 - 3/4*(x - 3)")
```

**2.** `1/√(9 - x²)`, for `-3 < x < 3`. The chain rule gives `(1/√(1 - x²/9))·(1/3)`, which is
`1/√(9 - x²)`; at `x = ±3` the square root is `0`, and `arcsin(x/3)` is not defined beyond.

```scala mdoc:passthrough
lesson.show("derive(asin(x/3), x)")
```

**3.** `5 ≤ f(2) ≤ 11`. By the mean value theorem `f(2) = f(0) + 2f'(c) = 3 + 2f'(c)` for some `c`
in `(0, 2)`, and `f'(c)` lies between `1` and `4`.

**4.** `2x/(1 + x²)`, by the chain rule: the outside gives `1/(1 + x²)`, and the inside adds
`2x`:

```scala mdoc:passthrough
lesson.show("derive(ln(1 + x^2), x)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 2.11](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_11.html) (subsection 2.11.2),
[section 2.12](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_invTrig.html) (2.12.2) and
[section 2.13](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_mvt.html) (2.13.5).

## Next

[CA 02E](../02e/) differentiates again: derivatives of higher order, acceleration, and the second
derivative of a curve given by an equation.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples
2.11.1, 2.11.3, 2.12.3, 2.13.3, 2.13.6 and 2.13.14; exercise 4 of section 2.11; exercises 6 and
12 of section 2.12; and exercise 16 of section 2.13. Others take theirs from Hartman et al.,
*APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)): Examples 2.6.5,
3.2.1 and 3.2.6. **Changes:** the slopes of implicit curves are computed as `-Fₓ/Fᵧ`, which
collects the book's term-by-term differentiation; exercise 16 of section 2.13 is also evaluated
at `T = 3`; APEX's Example 3.2.1 is reduced to its first function; and the prose is this
course's own. No passage of either book is reproduced. The warm-up, the exercise on `x³`, and
mixed practice 1, 3 and 4 are the course's own. The comic is the course's own, set in Comic
Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
