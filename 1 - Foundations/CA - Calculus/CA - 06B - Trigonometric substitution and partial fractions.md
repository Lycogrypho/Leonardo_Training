---
title: "CA 06B - Trigonometric substitution and partial fractions"
permalink: /ca/06b/
nav_order: 20
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 06B - Trigonometric substitution and partial fractions

**Goal:** after this lesson you can integrate square roots of quadratics such as `√(1 - x²)` by a
trigonometric substitution, integrate rational functions by partial fractions, and read Leonardo's
answers back into the book's form.

**Before you start**

- **Prerequisites:** [CA 06A](../06a/) for trigonometric integrals, and [CA 04B](../04b/) for
  substitution in definite integrals.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 1.9, Trigonometric Substitution](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigsub.html),
  and [section 1.10, Partial Fractions](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_parfrac.html).
  In section 1.10, read subsections 1.10.1 and 1.10.2.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [6.4, Trigonometric Substitution](https://opentext.uleth.ca/apex-calculus/sec_trig_sub.html),
  and [6.5, Partial Fraction Decomposition](https://opentext.uleth.ca/apex-calculus/sec_partial_fraction.html).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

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

Answer on paper before you open the answers.

1. Compute `∫ cos²u du`.
2. Compute `∫ x·eˣ dx`.
3. Differentiate `arcsin x`.

<details markdown="1">
<summary>Answers</summary>

1. The answer is `u/2 + sin(2u)/4 + C`. Lower the power with `cos²u = (1 + cos 2u)/2`
   ([CA 06A](../06a/)).
2. The answer is `x·eˣ - eˣ + C`, by parts with `u = x` ([CA 06A](../06a/)).
3. The answer is `1/√(1 - x²)` ([CA 02D](../02d/)). Read backwards, this says that `arcsin x` is
   an antiderivative of `1/√(1 - x²)`. A trigonometric substitution is how you find it.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How do you integrate `√(1 - x²)`, or a fraction of two polynomials? Two more families of integrals
reduce to ones you already know. A square root of `a² - x²`, `a² + x²` or `x² - a²` disappears
under a *trigonometric substitution*. What is left is a trigonometric integral of
[CA 06A](../06a/). A *rational function* is a polynomial divided by a polynomial. It splits into
*partial fractions*, and each one integrates to a logarithm or an arctangent. Areas of circles and
ellipses, and the logistic equation of population models, are integrals of these kinds.

Think of both methods as a disguise and its removal. Under `x = sin u` the root `√(1 - x²)` takes
off its mask and shows its face, `cos u`. At the end the mask goes back on, and `u` becomes
`arcsin x` again. Leonardo hands its answers back half-unmasked. For example, `cos(asin(x))` is
`√(1 - x²)`, and putting the mask back is your step. A rational function wears a disguise too.
Open the coat of one long fraction, and inside stand simple fractions, put over a common
denominator. The mask is the substitution, and the coat is the common denominator.

![Two panels. Left: at a masked ball, a figure holds up a mask labelled the square root of 1 minus x squared, tagged x = sin u; its own face reads cos u, and a guest says that under the mask it is just cos u. Right: a trench coat labelled x minus 3 over x squared minus 3x plus 2 opens, and inside two small figures stand one on the other's shoulders, holding signs reading 2 over x minus 1 and minus 1 over x minus 2; a detective with a magnifying glass says it was two simple ones all along.](CA%20-%2006B%20-%20Comic.svg)

The lesson has two cycles. The first is trigonometric substitution. The second is partial
fractions. A last section shows a definite integral that only the antiderivative answers, because
the integrand has a vertical tangent at both ends.

## Trigonometric substitution

**Read:** CLP-2, [section 1.9](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigsub.html).
Study it before going on.

**Key idea.**

- `√(a² - x²)` takes `x = a sin u`. `√(a² + x²)` takes `x = a tan u`. `√(x² - a²)` takes
  `x = a sec u`. Each one turns the radicand into a perfect square, by `1 - sin² = cos²`,
  `1 + tan² = sec²` or `sec² - 1 = tan²`.
- Remember `dx`: with `x = a sin u`, `dx = a cos u du`.
- To return to `x`, draw the right triangle of the substitution. For `x = sin u`, the sides are
  `x`, `√(1 - x²)` and `1`, so `cos u = √(1 - x²)`. In a definite integral, change the limits
  instead, and never return.
- A quadratic with a linear term comes first. Write it as a square plus a constant, by completing
  the square (CLP-2, Example 1.9.7).
- Leonardo answers with the substitution still showing, such as `cos(asin(x))` for `√(1 - x²)`.
  Or it uses a hyperbolic substitution, such as `acosh(x)` for `ln(x + √(x² - 1))`. `simplify`
  knows neither identity, so the triangle step is yours. Check the result at a point.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes
answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What is the area of a quarter of the unit disc? CLP-2's Example 1.9.1 computes it as
`∫₀¹ √(1 - x²) dx`, with `x = sin u`. Leonardo has no square-root function, so we write the root
as the power `1/2`. *Predict* the value. `consolidate` freezes the antiderivative into a name, as
in CA 06A. Then we read the name at both ends
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("integral((1 - x^2)^(1/2), x)", "F := consolidate(integral((1 - x^2)^(1/2), x))",
            "x := 1", "F", "unset x", "x := 0", "F", "unset x", "pi/4",
            "integral((1 - x^2)^(1/2), x, 0, 1)")
```

Read the answer with `u = asin(x)`. It is the book's `(u + sin u cos u)/2`, the result of
`∫ cos²u du`. The triangle step has not happened yet: it would turn `sin u` into `x` and `cos u`
into `√(1 - x²)`. At `1`, `u = π/2` and the value is `π/4`. The definite integral, on the last
line, gives the same decimal, with a note that it is an approximation.

Next, Example 1.9.2, `∫ x²/√(1 - x²) dx`, ends at `(arcsin x)/2 - x√(1 - x²)/2`. Leonardo's
answer is the same before the triangle step. It agrees with the book's at a point:

```scala mdoc:passthrough
lesson.show("integral(x^2/(1 - x^2)^(1/2), x)", "W := integral(x^2/(1 - x^2)^(1/2), x)",
            "x := 1/2", "W == asin(x)/2 - x*(1 - x^2)^(1/2)/2", "unset x")
```

Example 1.9.6, `∫ x²/√(x² - 1) dx`, uses `x = sec u`. It ends at
`x√(x² - 1)/2 + ln|x + √(x² - 1)|/2`. Leonardo substitutes `x = cosh u` instead. So its answer
has `acosh(x)`, which is `ln(x + √(x² - 1))`, and `sinh(acosh(x))`, which is `√(x² - 1)`, for
`x ≥ 1`. *Predict* the difference of the two answers at `x = 2`:

```scala mdoc:passthrough
lesson.show("integral(x^2/(x^2 - 1)^(1/2), x)", "Y := integral(x^2/(x^2 - 1)^(1/2), x)",
            "x := 2", "Y - (x*(x^2 - 1)^(1/2)/2 + ln(x + (x^2 - 1)^(1/2))/2)", "unset x")
```

The difference is `0.0`, so at `x = 2` the two answers agree. `==` on the two sides answers `true`
as well.

What if the quadratic has a linear term? Example 1.9.7, `∫₃⁵ √(x² - 2x - 3)/(x - 1) dx`, completes
the square, `x² - 2x - 3 = (x - 1)² - 4`. Then it takes `x - 1 = 2 sec u`. Leonardo returns this
one unevaluated, with limits or without
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). So the substitution is yours. It
turns the integral into the book's `∫₀^(π/3) 2 tan²u du`, which the tool finishes. The book's
value is `2(√3 - π/3)`:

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

**1.** The value is `π/6`. With `x = 5 sin u`, we get `dx = 5 cos u du` and
`√(25 - x²) = 5 cos u`. So the integrand becomes `1`. The limits become `u = 0` and
`u = arcsin(1/2) = π/6`. Leonardo's antiderivative is `arcsin(x/5)`:

```scala mdoc:passthrough
lesson.show("integral(1/(25 - x^2)^(1/2), x)", "asin(1/2)", "pi/6",
            "integral(1/(25 - x^2)^(1/2), x, 0, 5/2)")
```

**2.** The antiderivative is `∫ dx/(4 + x²)^(3/2) = x/(4√(4 + x²)) + C`, and the definite
integral is `1/√20 = √5/10 ≈ 0.22361`. With `x = 2 tan u`, we get `dx = 2 sec²u du` and
`(4 + x²)^(3/2) = 8 sec³u`. So the integral is `∫ cos u du/4 = sin u/4`. The triangle of
`tan u = x/2` has hypotenuse `√(4 + x²)`, so `sin u = x/√(4 + x²)`. Leonardo substitutes
`x = 2 sinh u` instead, and answers `tanh(asinh(x/2))/4`, with the mask still on. It is the same
function, as the comparison at `x = 1` shows. The last two lines give your antiderivative at both
ends, and Leonardo's definite integral:

```scala mdoc:passthrough
lesson.show("integral(g, x)", "G(x) := x/(4*(4 + x^2)^(1/2))", "K(x) := 1/4*tanh(asinh(x/2))",
            "G(1) == K(1)", "G(4) - G(0)", "integral(g, x, 0, 4)")
```

**3.** The reason is the range of `asin`. `asin(x)` lies between `-π/2` and `π/2`, where the
cosine is never negative. So `cos(asin(x))` is the non-negative root of
`1 - sin²(asin(x)) = 1 - x²`. This is why the substitution `x = sin u` is taken with `u` in
`[-π/2, π/2]`. It is also why `√(cos²u) = cos u` needs no absolute value there. At `x = -1/2`
both are `√3/2 ≈ 0.86603`:

```scala mdoc:passthrough
lesson.show("cos(asin(-1/2))", "(1 - (-1/2)^2)^(1/2)")
```

</details>

## Partial fractions

**Read:** CLP-2, [section 1.10](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_parfrac.html),
subsections 1.10.1 and 1.10.2. Study them before going on.

**Key idea.**

- The method needs a *proper* fraction. If the numerator's degree is not lower than the
  denominator's, divide first (CLP-2, Example 1.10.2).
- Factor the denominator into linear factors and irreducible quadratics.
- Each factor `(x - a)` gives a term `A/(x - a)`. A repeated factor `(x - a)ᵏ` gives `k` terms,
  up to `Aₖ/(x - a)ᵏ`. An irreducible quadratic gives `(Bx + C)/(x² + bx + c)` (Equation 1.10.7,
  Claims 1.10.8 and 1.10.9).
- Multiply through by the denominator and match the coefficients. The unknowns then solve a
  linear system. `expand` checks the decomposition, numerator against numerator.
- `A/(x - a)` integrates to `A ln|x - a|`. A quadratic term, after completing the square,
  integrates to a logarithm plus an arctangent.
- Leonardo has no command that prints the decomposition. It integrates directly, and it writes
  `ln(x - a)` without the absolute value, as in [CA 06A](../06a/).

**Worked example.** Let's split a fraction and find its pieces. CLP-2's Example 1.10.1 integrates
`(x - 3)/(x² - 3x + 2)`. The roots of the denominator give its factors. `solve` binds them to
`x_1` and `x_2` and leaves `x` free
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). The two `unset` lines free those
names again. Then we match `x - 3 = A(x - 2) + B(x - 1)` coefficient by coefficient. This gives
`A + B = 1` and `-2A - B = -3`, a linear system.
[LA 01A](../../la/01a/) solves such a system with `solveSystem`. *Predict* `A` and `B`:

```scala mdoc:passthrough
lesson.show("solve(x^2 - 3*x + 2 = 0, x)", "unset x_1", "unset x_2",
            "solveSystem([[A + B = 1], [-2*A - B = -3]], A, B)",
            "expand 2*(x - 2) - (x - 1)", "integral((x - 3)/(x^2 - 3*x + 2), x)")
```

The decomposition is `2/(x - 1) - 1/(x - 2)`. `expand` gives back the numerator `x - 3`. The
integral is `2 ln|x - 1| - ln|x - 2|`, as in the book.

What changes when a factor repeats? Example 1.10.4 has a repeated factor,
`x³ + 5x² + 8x + 4 = (x + 1)(x + 2)²`. Its numerator has the same degree, so the division leaves
`4`. The book's decomposition is `4 + 1/(x + 1) + 2/(x + 2) + 3/(x + 2)²`. *Predict* the term that
the repeated factor adds to the integral. The first two lines check the factors and the
decomposition:

```scala mdoc:passthrough
lesson.show("expand (x + 1)*(x + 2)^2",
            "expand 4*(x + 1)*(x + 2)^2 + (x + 2)^2 + 2*(x + 1)*(x + 2) + 3*(x + 1)",
            "integral((4*x^3 + 23*x^2 + 45*x + 27)/(x^3 + 5*x^2 + 8*x + 4), x)")
```

The term `3/(x + 2)²` integrates to `-3/(x + 2)`, with no logarithm.

Now an irreducible quadratic, from Example 1.10.10. The quadratic `x² + 4x + 13 = (x + 2)² + 9`
has no real root. So `(2x + 7)/(x² + 4x + 13)` is already a partial fraction. The book integrates
it to `ln(((x + 2)/3)² + 1) + arctan((x + 2)/3)`. Leonardo's `3*atan((x + 2)/3)/3` is the same
arctangent, but its logarithm looks different:

```scala mdoc:passthrough
lesson.show("integral((2*x + 7)/(x^2 + 4*x + 13), x)",
            "P(x) := ln(x^2 + 4*x + 13) + atan((x + 2)/3)",
            "Q(x) := ln(((x + 2)/3)^2 + 1) + atan((x + 2)/3)", "P(0) - Q(0)", "P(5) - Q(5)", "ln(9)")
```

The difference is `ln 9` at both points. Why? Because `(x + 2)² + 9 = 9·(((x + 2)/3)² + 1)`. So
the two logarithms differ by the constant `ln 9`, and both are antiderivatives.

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

**1.** The value is `ln(4/3) ≈ 0.28768`. Factor `x + x² = x(x + 1)`. Then
`1/(x(x + 1)) = 1/x - 1/(x + 1)`, so the antiderivative is `ln x - ln(x + 1) = ln(x/(x + 1))`.
At the ends this gives `ln(2/3) - ln(1/2) = ln(4/3)`.

```scala mdoc:passthrough
lesson.show("integral(1/(x + x^2), x)", "ln(4/3)", "integral(1/(x + x^2), x, 1, 2)")
```

**2.** The decomposition is `(12x + 4)/((x - 3)(x² + 1)) = 4/(x - 3) - 4x/(x² + 1)`, and the
integral is `4 ln|x - 3| - 2 ln(x² + 1) + C`. The form is `A/(x - 3) + (Bx + C)/(x² + 1)`.
Multiplying through gives `12x + 4 = A(x² + 1) + (Bx + C)(x - 3)`. The coefficients of `x²`, `x`
and `1` give the three equations below:

```scala mdoc:passthrough
lesson.show("solveSystem([[A + B = 0], [C - 3*B = 12], [A - 3*C = 4]], A, B, C)",
            "expand 4*(x^2 + 1) - 4*x*(x - 3)", "integral(h, x)")
```

**3.** No `A` and `B` can match the numerator. The numerator has degree 3, and
`A(x - 2) + B(x - 1)` has degree at most 1. The coefficients of `x³` and `x²` would have to
satisfy `0 = 3` and `0 = -8`. Long division first gives `3x + 1`, with remainder `x - 3`. That
remainder over the denominator is the fraction of Example 1.10.1:

```scala mdoc:passthrough
lesson.show("expand (3*x + 1)*(x^2 - 3*x + 2) + (x - 3)",
            "integral((3*x^3 - 8*x^2 + 4*x - 1)/(x^2 - 3*x + 2), x)")
```

</details>

## Where the habit fails

The habit is this: a definite integral with a continuous integrand always comes back as a number.
Is that true? APEX's Example 6.4.1 is the area of a half disc of radius 3, `9π/2`. *Predict* what
Leonardo answers:

```scala mdoc:passthrough
lesson.show("integral((9 - x^2)^(1/2), x, -3, 3)", "9*pi/2")
```

It declines. The integrand is continuous, but it has a vertical tangent at both ends. There its
derivative is infinite, and Leonardo's numerical method cannot guarantee its digits. The
antiderivative is exact, and the trigonometric substitution is how to get it:

```scala mdoc:passthrough
lesson.show("H := consolidate(integral((9 - x^2)^(1/2), x))", "x := 3", "H", "unset x",
            "x := -3", "H", "unset x")
```

At `±3`, `asin(±1) = ±π/2` and the cosine is `0`. So the values are `±9π/4`, and their
difference is `9π/2 ≈ 14.13717`. **Where the integrand has a vertical tangent at an end, expect
the numerical answer to be missing or rough, and go through the antiderivative.**

## Recall

Close this page and write down, without looking:

1. which substitution goes with `√(a² - x²)`, `√(a² + x²)` and `√(x² - a²)`, and how to return
   to `x`;
2. the steps of a partial-fraction decomposition, and how to check one;
3. what Leonardo's `cos(asin(x))` and `acosh(x)` mean.

<details markdown="1">
<summary>Compare with</summary>

1. The substitutions are `x = a sin u`, `x = a tan u` and `x = a sec u`. Return through the right
   triangle of the substitution. Or change the limits of a definite integral, and never return.
2. Divide if the fraction is not proper. Factor the denominator. Write one term per factor, and
   `k` terms for a repeated factor. Multiply through and solve for the coefficients. Check by
   expanding the numerator back. Then integrate term by term.
3. `cos(asin(x)) = √(1 - x²)` is the triangle step of `x = sin u`. `acosh(x) = ln(x + √(x² - 1))`
   for `x ≥ 1` comes from a hyperbolic substitution. Check such answers at a point.

</details>

## Mixed practice

1. Compute `∫ dx/(x² - 1)`. (APEX, Example 6.5.3.)
2. Compute `∫ (x - 13)/(x² - x - 6) dx`. (CLP-2, section 1.10, exercise 11.)
3. Compute `∫ x√(1 - x²) dx`. Does it need a trigonometric substitution?
4. Compute `∫ dx/(x² + 2x + 5)`.
5. Compute `∫ sin²x dx`.

Work them on paper first, then in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The answer is `(1/2) ln|x - 1| - (1/2) ln|x + 1| + C`. It comes from the decomposition
`1/(x² - 1) = (1/2)/(x - 1) - (1/2)/(x + 1)`:

```scala mdoc:passthrough
lesson.show("integral(1/(x^2 - 1), x)")
```

**2.** The answer is `3 ln|x + 2| - 2 ln|x - 3| + C`. The denominator is `(x - 3)(x + 2)`. Then
`x - 13 = A(x + 2) + B(x - 3)` gives `A = -2` at `x = 3`, and `B = 3` at `x = -2`:

```scala mdoc:passthrough
lesson.show("integral((x - 13)/(x^2 - x - 6), x)")
```

**3.** No. The answer is `-(1 - x²)^(3/2)/3 + C`, by the substitution `u = 1 - x²`, since `x dx`
is `-du/2`. CLP-2, Example 1.9.4, makes the same point. Leonardo leaves the two divisions
unsimplified:

```scala mdoc:passthrough
lesson.show("integral(x*(1 - x^2)^(1/2), x)")
```

**4.** The answer is `(1/2) arctan((x + 1)/2) + C`. Complete the square,
`x² + 2x + 5 = (x + 1)² + 4`. Then `∫ du/(u² + 4) = (1/2) arctan(u/2)`:

```scala mdoc:passthrough
lesson.show("integral(1/(x^2 + 2*x + 5), x)")
```

**5.** The answer is `x/2 - sin x cos x/2 + C`, by `sin²x = (1 - cos 2x)/2` ([CA 06A](../06a/)).
The term `sin(2x)/4` is `sin x cos x/2`:

```scala mdoc:passthrough
lesson.show("integral(sin(x)^2, x)")
```

</details>

## More practice

Try CLP-2's exercises in
[subsection 1.9.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigsub.html) (stage 2,
exercises 5 to 20) and
[subsection 1.10.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_parfrac.html) (stage 2,
exercises 7 to 17). Then try APEX's exercises at the end of
[6.4](https://opentext.uleth.ca/apex-calculus/sec_trig_sub.html) and
[6.5](https://opentext.uleth.ca/apex-calculus/sec_partial_fraction.html).

## Next

[CA 06C](../06c/) lets an end of the interval go to infinity, or lets the integrand grow without
bound at an end. These are the improper integrals, and you compute them as limits of the integrals of this
lesson.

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
