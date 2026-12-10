---
title: "CA 06B - Trigonometric substitution and partial fractions"
permalink: /ca/06b/
nav_order: 20
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 06B - Trigonometric substitution and partial fractions

**Goal:** integrate square roots of quadratics such as `√(1 - x²)` by a trigonometric substitution,
integrate rational functions by partial fractions, and read Leonardo's answers back into the
book's form.

**Before you start**

- **Prerequisites:** [CA 06A](../06a/) (trigonometric integrals) and [CA 04B](../04b/)
  (substitution in definite integrals).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 1.9, Trigonometric Substitution](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigsub.html),
  and [section 1.10, Partial Fractions](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_parfrac.html),
  subsections 1.10.1 and 1.10.2.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [6.4, Trigonometric Substitution](https://opentext.uleth.ca/apex-calculus/sec_trig_sub.html),
  and [6.5, Partial Fraction Decomposition](https://opentext.uleth.ca/apex-calculus/sec_partial_fraction.html).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration) on
radicals and rational functions,
[`expand`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands) to check a
decomposition, and
[`solveSystem`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solvesystem--linear-systems),
new in this course, for the coefficients.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Compute `∫ cos²u du`.
2. Compute `∫ x·eˣ dx`.
3. Differentiate `arcsin x`.

<details markdown="1">
<summary>Answers</summary>

1. `u/2 + sin(2u)/4 + C`, lowering the power with `cos²u = (1 + cos 2u)/2`
   ([CA 06A](../06a/)).
2. `x·eˣ - eˣ + C`, by parts with `u = x` ([CA 06A](../06a/)).
3. `1/√(1 - x²)` ([CA 02D](../02d/)). Read backwards, `arcsin x` is an antiderivative of `1/√(1 - x²)`,
   and a trigonometric substitution is how that is found.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Two more families of integrals reduce to ones you already know. A square root of `a² - x²`,
`a² + x²` or `x² - a²` disappears under a **trigonometric substitution**, and what is left is a
trigonometric integral of [CA 06A](../06a/). A **rational function**, a polynomial divided by a polynomial,
splits into **partial fractions**, each integrated by a logarithm or an arctangent. Areas of
circles and ellipses, and the logistic equation of population models, are integrals of these
kinds.

Think of both methods as a disguise and its removal. Under `x = sin u` the root `√(1 - x²)` takes
off its mask and shows its face, `cos u`; at the end the mask goes back on, and `u` becomes
`arcsin x` again. Leonardo hands its answers back half-unmasked: `cos(asin(x))` is
`√(1 - x²)`, and putting the mask back is your step. A rational function wears a disguise too: open
the coat of one long fraction, and inside stand simple fractions, put over a common denominator.

![Two panels. Left: at a masked ball, a figure holds up a mask labelled the square root of 1 minus x squared, tagged x = sin u; its own face reads cos u, and a guest says that under the mask it is just cos u. Right: a trench coat labelled x minus 3 over x squared minus 3x plus 2 opens, and inside two small figures stand one on the other's shoulders, holding signs reading 2 over x minus 1 and minus 1 over x minus 2; a detective with a magnifying glass says it was two simple ones all along.](CA%20-%2006B%20-%20Comic.svg)

The lesson has two cycles: **trigonometric substitution**, then **partial fractions**. A last
section shows a definite integral that only the antiderivative answers, because the integrand has
a vertical tangent at both ends.

## Trigonometric substitution

**Read:** CLP-2, [section 1.9](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigsub.html).
Study it before going on.

**Key idea.**

- `√(a² - x²)` takes `x = a sin u`; `√(a² + x²)` takes `x = a tan u`; `√(x² - a²)` takes
  `x = a sec u`. Each turns the radicand into a perfect square by `1 - sin² = cos²`,
  `1 + tan² = sec²` or `sec² - 1 = tan²`.
- Remember `dx`: with `x = a sin u`, `dx = a cos u du`.
- To return to `x`, draw the right triangle of the substitution: for `x = sin u`, the sides are
  `x`, `√(1 - x²)` and `1`, so `cos u = √(1 - x²)`. In a definite integral, change the limits
  instead and never return.
- A quadratic with a linear term is first written as a square plus a constant, by completing the
  square (CLP-2, Example 1.9.7).
- Leonardo answers with the substitution still showing, `cos(asin(x))` for `√(1 - x²)`, or uses
  a hyperbolic substitution, `acosh(x)` for `ln(x + √(x² - 1))`. `simplify` knows neither
  identity, so the triangle step is yours; check the result at a point.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-2's Example 1.9.1 computes the area of a quarter of the unit disc, `∫₀¹ √(1 - x²) dx`, with
`x = sin u`. Leonardo has no square-root function, so the root is the power `1/2`. *Predict* the
value. `consolidate` freezes the antiderivative into a name, as in CA 06A, and the name is read
at both ends ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("integral((1 - x^2)^(1/2), x)", "F := consolidate(integral((1 - x^2)^(1/2), x))",
            "x := 1", "F", "unset x", "x := 0", "F", "unset x", "pi/4",
            "integral((1 - x^2)^(1/2), x, 0, 1)")
```

Read the answer with `u = asin(x)`: it is the book's `(u + sin u cos u)/2`, the result of
`∫ cos²u du`, before the triangle turns `sin u` into `x` and `cos u` into `√(1 - x²)`. At `1`,
`u = π/2` and the value is `π/4`; the definite integral, on the last line, gives the same
decimal, with a note that it is an approximation.

Example 1.9.2, `∫ x²/√(1 - x²) dx`, ends at `(arcsin x)/2 - x√(1 - x²)/2`. Leonardo's answer is
the same before the triangle step, and agrees with the book's at a point:

```scala mdoc:passthrough
lesson.show("integral(x^2/(1 - x^2)^(1/2), x)", "W := integral(x^2/(1 - x^2)^(1/2), x)",
            "x := 1/2", "W == asin(x)/2 - x*(1 - x^2)^(1/2)/2", "unset x")
```

Example 1.9.6, `∫ x²/√(x² - 1) dx`, uses `x = sec u` and ends at
`x√(x² - 1)/2 + ln|x + √(x² - 1)|/2`. Leonardo substitutes `x = cosh u` instead, so its answer
has `acosh(x)`, which is `ln(x + √(x² - 1))`, and `sinh(acosh(x))`, which is `√(x² - 1)`, for
`x ≥ 1`. *Predict* the difference of the two answers at `x = 2`:

```scala mdoc:passthrough
lesson.show("integral(x^2/(x^2 - 1)^(1/2), x)", "Y := integral(x^2/(x^2 - 1)^(1/2), x)",
            "x := 2", "Y - (x*(x^2 - 1)^(1/2)/2 + ln(x + (x^2 - 1)^(1/2))/2)", "unset x")
```

The difference is `0.0`: at `x = 2` the two answers agree, and `==` on the two sides answers
`true` as well.

Example 1.9.7, `∫₃⁵ √(x² - 2x - 3)/(x - 1) dx`, completes the square, `x² - 2x - 3 = (x - 1)² - 4`,
then takes `x - 1 = 2 sec u`. Leonardo returns this one unevaluated, with limits or without
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)): the substitution is yours. It turns
the integral into the book's `∫₀^(π/3) 2 tan²u du`, which the tool finishes. The book's value is
`2(√3 - π/3)`:

```scala mdoc:passthrough
lesson.show("integral((x^2 - 2*x - 3)^(1/2)/(x - 1), x)",
            "integral((x^2 - 2*x - 3)^(1/2)/(x - 1), x, 3, 5)",
            "integral(2*tan(u)^2, u)", "integral(2*tan(u)^2, u, 0, pi/3)",
            "2*(3^(1/2) - pi/3) == integral(2*tan(u)^2, u, 0, pi/3)")
```

**Your turn.**

1. *By hand, then check.* Compute `∫₀^(5/2) dx/√(25 - x²)` with `x = 5 sin u`. (CLP-2, section
   1.9, exercise 7.)
2. *With the tool.* Find `∫ dx/(4 + x²)^(3/2)` by hand with `x = 2 tan u`, compare your
   antiderivative with Leonardo's at a point, and use it for `∫₀⁴ dx/(4 + x²)^(3/2)`. (CLP-2,
   section 1.9, exercises 5 and 6.) The link below opens the REPL with the integrand defined as
   `g`.
3. *Explain why.* `cos(asin(x))` is `√(1 - x²)`, never `-√(1 - x²)`, even for negative `x`. Why?

```scala mdoc:passthrough
lesson.prepare("g := 1/(4 + x^2)^(3/2)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `π/6`. With `x = 5 sin u`, `dx = 5 cos u du` and `√(25 - x²) = 5 cos u`, so the integrand
becomes `1`; the limits become `u = 0` and `u = arcsin(1/2) = π/6`. Leonardo's antiderivative is
`arcsin(x/5)`:

```scala mdoc:passthrough
lesson.show("integral(1/(25 - x^2)^(1/2), x)", "asin(1/2)", "pi/6",
            "integral(1/(25 - x^2)^(1/2), x, 0, 5/2)")
```

**2.** `∫ dx/(4 + x²)^(3/2) = x/(4√(4 + x²)) + C`, and the definite integral is
`1/√20 = √5/10 ≈ 0.22361`. With `x = 2 tan u`, `dx = 2 sec²u du` and `(4 + x²)^(3/2) = 8 sec³u`,
so the integral is `∫ cos u du/4 = sin u/4`. The triangle of `tan u = x/2` has hypotenuse
`√(4 + x²)`, so `sin u = x/√(4 + x²)`. Leonardo substitutes `x = 2 sinh u` instead and answers
`tanh(asinh(x/2))/4`, the mask still on: it is the same function, as the comparison at `x = 1`
shows. Then your antiderivative at both ends, and Leonardo's definite integral:

```scala mdoc:passthrough
lesson.show("integral(g, x)", "G(x) := x/(4*(4 + x^2)^(1/2))", "K(x) := 1/4*tanh(asinh(x/2))",
            "G(1) == K(1)", "G(4) - G(0)", "integral(g, x, 0, 4)")
```

**3.** `asin(x)` lies between `-π/2` and `π/2`, where the cosine is never negative. So
`cos(asin(x))` is the non-negative root of `1 - sin²(asin(x)) = 1 - x²`. This is why the
substitution `x = sin u` is taken with `u` in `[-π/2, π/2]`, and why `√(cos²u) = cos u` there
needs no absolute value. At `x = -1/2` both are `√3/2 ≈ 0.86603`:

```scala mdoc:passthrough
lesson.show("cos(asin(-1/2))", "(1 - (-1/2)^2)^(1/2)")
```

</details>

## Partial fractions

**Read:** CLP-2, [section 1.10](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_parfrac.html),
subsections 1.10.1 and 1.10.2. Study them before going on.

**Key idea.**

- The method needs a **proper** fraction: if the numerator's degree is not lower than the
  denominator's, divide first (CLP-2, Example 1.10.2).
- Factor the denominator into linear factors and irreducible quadratics.
- Each factor `(x - a)` gives a term `A/(x - a)`; a repeated factor `(x - a)ᵏ` gives `k` terms,
  up to `Aₖ/(x - a)ᵏ`; an irreducible quadratic gives `(Bx + C)/(x² + bx + c)` (Equation 1.10.7,
  Claims 1.10.8 and 1.10.9).
- Multiply through by the denominator and match the coefficients: the unknowns solve a linear
  system. `expand` then checks the decomposition, numerator against numerator.
- `A/(x - a)` integrates to `A ln|x - a|`; a quadratic term, after completing the square, to a
  logarithm plus an arctangent.
- Leonardo has no command that prints the decomposition: it integrates directly, and writes
  `ln(x - a)` without the absolute value, as in [CA 06A](../06a/).

**Worked example.** CLP-2's Example 1.10.1 integrates `(x - 3)/(x² - 3x + 2)`. The roots of the
denominator give its factors; `solve` binds them to `x_1` and `x_2`, leaving `x` free
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)), and the two `unset` lines free
those names again. Then
`x - 3 = A(x - 2) + B(x - 1)` matched coefficient by coefficient gives `A + B = 1` and
`-2A - B = -3`, a linear system, which
[LA 01A](../../la/01a/) solves with `solveSystem`. *Predict* `A` and `B`:

```scala mdoc:passthrough
lesson.show("solve(x^2 - 3*x + 2 = 0, x)", "unset x_1", "unset x_2",
            "solveSystem([[A + B = 1], [-2*A - B = -3]], A, B)",
            "expand 2*(x - 2) - (x - 1)", "integral((x - 3)/(x^2 - 3*x + 2), x)")
```

The decomposition is `2/(x - 1) - 1/(x - 2)`: `expand` gives back the numerator `x - 3`, and the
integral is `2 ln|x - 1| - ln|x - 2|`, as in the book.

Example 1.10.4 has a repeated factor, `x³ + 5x² + 8x + 4 = (x + 1)(x + 2)²`, and a numerator of
the same degree, so the division leaves `4`. The book's decomposition is
`4 + 1/(x + 1) + 2/(x + 2) + 3/(x + 2)²`. *Predict* the term that the repeated factor adds to the
integral. The first two lines check the factors and the decomposition:

```scala mdoc:passthrough
lesson.show("expand (x + 1)*(x + 2)^2",
            "expand 4*(x + 1)*(x + 2)^2 + (x + 2)^2 + 2*(x + 1)*(x + 2) + 3*(x + 1)",
            "integral((4*x^3 + 23*x^2 + 45*x + 27)/(x^3 + 5*x^2 + 8*x + 4), x)")
```

The term `3/(x + 2)²` integrates to `-3/(x + 2)`, with no logarithm.

An irreducible quadratic, from Example 1.10.10: `x² + 4x + 13 = (x + 2)² + 9` has no real root,
so `(2x + 7)/(x² + 4x + 13)` is already a partial fraction. The book integrates it to
`ln(((x + 2)/3)² + 1) + arctan((x + 2)/3)`. Leonardo's `3*atan((x + 2)/3)/3` is the same
arctangent, but its logarithm looks different:

```scala mdoc:passthrough
lesson.show("integral((2*x + 7)/(x^2 + 4*x + 13), x)",
            "P(x) := ln(x^2 + 4*x + 13) + atan((x + 2)/3)",
            "Q(x) := ln(((x + 2)/3)^2 + 1) + atan((x + 2)/3)", "P(0) - Q(0)", "P(5) - Q(5)", "ln(9)")
```

The difference is `ln 9` at both points: `(x + 2)² + 9 = 9·(((x + 2)/3)² + 1)`, so the two
logarithms differ by the constant `ln 9`, and both are antiderivatives.

**Your turn.**

1. *By hand, then check.* Compute `∫₁² dx/(x + x²)`. (CLP-2, section 1.10, exercise 7.)
2. *With the tool.* Decompose `(12x + 4)/((x - 3)(x² + 1))`: find the coefficients with
   `solveSystem`, check them with `expand`, and integrate. (CLP-2, section 1.10, exercise 9.) The
   link below opens the REPL with the integrand defined as `h`.
3. *Explain why.* Example 1.10.2 integrates `(3x³ - 8x² + 4x - 1)/(x² - 3x + 2)` and divides
   first. What goes wrong if you write it as `A/(x - 1) + B/(x - 2)` straight away?

```scala mdoc:passthrough
lesson.prepare("h := (12*x + 4)/((x - 3)*(x^2 + 1))")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `ln(4/3) ≈ 0.28768`. `x + x² = x(x + 1)`, and `1/(x(x + 1)) = 1/x - 1/(x + 1)`, so the
antiderivative is `ln x - ln(x + 1) = ln(x/(x + 1))`: `ln(2/3) - ln(1/2) = ln(4/3)`.

```scala mdoc:passthrough
lesson.show("integral(1/(x + x^2), x)", "ln(4/3)", "integral(1/(x + x^2), x, 1, 2)")
```

**2.** `(12x + 4)/((x - 3)(x² + 1)) = 4/(x - 3) - 4x/(x² + 1)`, and the integral is
`4 ln|x - 3| - 2 ln(x² + 1) + C`. The form is `A/(x - 3) + (Bx + C)/(x² + 1)`; multiplying
through, `12x + 4 = A(x² + 1) + (Bx + C)(x - 3)`, and the coefficients of `x²`, `x` and `1` give
the three equations below:

```scala mdoc:passthrough
lesson.show("solveSystem([[A + B = 0], [C - 3*B = 12], [A - 3*C = 4]], A, B, C)",
            "expand 4*(x^2 + 1) - 4*x*(x - 3)", "integral(h, x)")
```

**3.** The numerator has degree 3, and `A(x - 2) + B(x - 1)` has degree at most 1, so no `A` and
`B` can match it: the coefficients of `x³` and `x²` would have to be `0 = 3` and `0 = -8`. Long
division first gives `3x + 1` with remainder `x - 3`, the fraction of Example 1.10.1:

```scala mdoc:passthrough
lesson.show("expand (3*x + 1)*(x^2 - 3*x + 2) + (x - 3)",
            "integral((3*x^3 - 8*x^2 + 4*x - 1)/(x^2 - 3*x + 2), x)")
```

</details>

## Where the habit fails

The habit: a definite integral with a continuous integrand always comes back as a number. APEX's
Example 6.4.1 is the area of a half disc of radius 3, `9π/2`. *Predict* what Leonardo answers:

```scala mdoc:passthrough
lesson.show("integral((9 - x^2)^(1/2), x, -3, 3)", "9*pi/2")
```

It declines. The integrand is continuous, but it has a vertical tangent at both ends, where its
derivative is infinite, and there Leonardo's numerical method cannot vouch for its digits. The
antiderivative is exact; the trigonometric substitution is how to get it:

```scala mdoc:passthrough
lesson.show("H := consolidate(integral((9 - x^2)^(1/2), x))", "x := 3", "H", "unset x",
            "x := -3", "H", "unset x")
```

At `±3`, `asin(±1) = ±π/2` and the cosine is `0`, so the values are `±9π/4`, and their
difference is `9π/2 ≈ 14.13717`. Where the integrand has a vertical tangent at an end, expect
the numerical answer to be missing or rough, and go through the antiderivative.

## Recall

Close this page and write down, without looking:

1. which substitution goes with `√(a² - x²)`, `√(a² + x²)` and `√(x² - a²)`, and how to return
   to `x`;
2. the steps of a partial-fraction decomposition, and how to check one;
3. what Leonardo's `cos(asin(x))` and `acosh(x)` mean.

<details markdown="1">
<summary>Compare with</summary>

1. `x = a sin u`, `x = a tan u` and `x = a sec u`. Return through the right triangle of the
   substitution, or change the limits of a definite integral and never return.
2. Divide if the fraction is not proper; factor the denominator; write one term per factor, `k`
   terms for a repeated factor; multiply through and solve for the coefficients; check by
   expanding the numerator back. Then integrate term by term.
3. `cos(asin(x)) = √(1 - x²)`, the triangle step of `x = sin u`; `acosh(x) = ln(x + √(x² - 1))`
   for `x ≥ 1`, from a hyperbolic substitution. Check such answers at a point.

</details>

## Mixed practice

1. Compute `∫ dx/(x² - 1)`. (APEX, Example 6.5.3.)
2. Compute `∫ (x - 13)/(x² - x - 6) dx`. (CLP-2, section 1.10, exercise 11.)
3. Compute `∫ x√(1 - x²) dx`. Does it need a trigonometric substitution?
4. Compute `∫ dx/(x² + 2x + 5)`.
5. Compute `∫ sin²x dx`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper first.

<details markdown="1">
<summary>Solutions</summary>

**1.** `(1/2) ln|x - 1| - (1/2) ln|x + 1| + C`, from `1/(x² - 1) = (1/2)/(x - 1) - (1/2)/(x + 1)`:

```scala mdoc:passthrough
lesson.show("integral(1/(x^2 - 1), x)")
```

**2.** `3 ln|x + 2| - 2 ln|x - 3| + C`. The denominator is `(x - 3)(x + 2)`, and
`x - 13 = A(x + 2) + B(x - 3)` gives `A = -2` at `x = 3` and `B = 3` at `x = -2`:

```scala mdoc:passthrough
lesson.show("integral((x - 13)/(x^2 - x - 6), x)")
```

**3.** No: `-(1 - x²)^(3/2)/3 + C`, by the substitution `u = 1 - x²`, since `x dx` is `-du/2`
(CLP-2, Example 1.9.4, makes the same point). Leonardo leaves the two divisions unsimplified:

```scala mdoc:passthrough
lesson.show("integral(x*(1 - x^2)^(1/2), x)")
```

**4.** `(1/2) arctan((x + 1)/2) + C`. Completing the square, `x² + 2x + 5 = (x + 1)² + 4`, and
`∫ du/(u² + 4) = (1/2) arctan(u/2)`:

```scala mdoc:passthrough
lesson.show("integral(1/(x^2 + 2*x + 5), x)")
```

**5.** `x/2 - sin x cos x/2 + C`, by `sin²x = (1 - cos 2x)/2` ([CA 06A](../06a/)); `sin(2x)/4` is
`sin x cos x/2`:

```scala mdoc:passthrough
lesson.show("integral(sin(x)^2, x)")
```

</details>

## More practice

CLP-2's exercises in
[subsection 1.9.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigsub.html) (stage 2,
exercises 5 to 20) and
[subsection 1.10.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_parfrac.html) (stage 2,
exercises 7 to 17), and APEX's exercises at the end of
[6.4](https://opentext.uleth.ca/apex-calculus/sec_trig_sub.html) and
[6.5](https://opentext.uleth.ca/apex-calculus/sec_partial_fraction.html).

## Next

[CA 06C](../06c/) lets an end of the interval go to infinity, or the integrand blow up at an
end: the improper integrals, computed as limits of the integrals of this lesson.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their integrals from CLP-2: Examples 1.9.1,
1.9.2, 1.9.4, 1.9.6, 1.9.7, 1.10.1, 1.10.2, 1.10.4 and 1.10.10, exercises 5, 6 and 7 of section
1.9, and exercises 7, 9 and 11 of section 1.10. Two take theirs from Hartman et al., *APEX
Calculus* (CC BY-NC 4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)),
Examples 6.4.1 and 6.5.3. **Changes:** the integrals are computed and checked with Leonardo;
Leonardo's answers are read back into the books' forms and compared with them at a point; the
coefficients of the decompositions are found with `solveSystem`; Example 6.4.1 is computed from
its antiderivative where the numerical integral declines; and the prose is this course's own. No passage of
either book is reproduced. The warm-up, exercise 3 of the first cycle and mixed practice 3, 4
and 5 are the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font
License 1.1).

*Checked against Leonardo 3.9.0.*
