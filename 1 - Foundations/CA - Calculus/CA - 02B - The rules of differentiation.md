---
title: "CA 02B - The rules of differentiation"
permalink: /ca/02b/
nav_order: 4
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 02B - The rules of differentiation

**Goal:** differentiate sums, products, quotients, exponentials, trigonometric functions,
compositions and logarithms by the rules, without a limit, and check a derivative found by hand
against Leonardo's.

**Before you start**

- **Prerequisites:** [CA 02A](../02a/) (the derivative as a limit, `derive`, reading a function at
  a point) and [CA 01A](../01a/) (limits).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 2.4, Arithmetic of Derivatives](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_4.html),
  [section 2.6, Using the Arithmetic of Derivatives](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_6.html),
  [section 2.7, Derivatives of Exponential Functions](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_exp_func.html),
  [section 2.8, Derivatives of Trigonometric Functions](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_diff_trig.html),
  [section 2.9, the Chain Rule](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_chain_rule.html),
  and [section 2.10, The Natural Logarithm](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_diff_logs.html).
  [Section 2.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_proof_arith_deriv.html) proves
  the rules of 2.4: read it if you want the proofs.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [2.3, Basic Differentiation Rules](https://opentext.uleth.ca/apex-calculus/sec_basic_diff_rules.html),
  [2.4, The Product and Quotient Rules](https://opentext.uleth.ca/apex-calculus/sec_prod_quot_rules.html),
  and [2.5, The Chain Rule](https://opentext.uleth.ca/apex-calculus/sec_chainrule.html).
- **Time:** three sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:** [`expand`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands)
to tidy a derivative, the comparison
[`==`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#equation-relations) at a point,
[`exp` and `ln`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#mathematical-functions),
and [`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) throughout.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Find the tangent line to `y = x²` at `x = 1`.
2. Where is `|x + 2|` not differentiable?
3. `lim_{x→a} f(x) = 3` and `lim_{x→a} g(x) = -2`. What are the limits of `f·g` and of `f/g` at
   `a`?

<details markdown="1">
<summary>Answers</summary>

1. `y = 2x - 1`: the slope is `2·1 = 2`, and the line passes through `(1, 1)`.
2. At `x = -2` only, the corner of the graph: the slopes there are `-1` from the left and `1` from
   the right.
3. `-6` and `-3/2`, by the limit laws for a product and a quotient, since `-2 ≠ 0`
   ([CA 01A](../01a/)). This lesson's rules for products and quotients are their counterparts for
   derivatives.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Computing every derivative from its limit, as CA 02A did, would be slow and fragile. This lesson
collects the rules that replace the limit. A handful of derivatives (powers, `eˣ`, `sin`, `cos`,
`ln`) plus four ways of combining functions (sums, products, quotients, compositions) reach every
formula built from them. Leonardo's `derive` uses the same rules, so its answer and yours can be
compared line by line.

Think of a formula as a machine assembled from parts. Differentiating it is taking it apart: find
the last joint that was made, a product, a quotient or a composition, and apply that joint's rule.
Each rule asks for the derivatives of the parts, so you open them in turn, until only parts with
known derivatives are left on the bench.

![Two panels. Left: a mechanic in overalls faces a large machine whose front panel reads x² sin(x) / (1 + eˣ), and says that there are no limits today: find the last joint, and use its rule. Right: the machine lies taken apart on a workbench, in boxes labelled quotient, product, x², sin x and 1 + eˣ, and the mechanic says that every part has a rule and that the derivative is the parts put back together.](CA%20-%2002B%20-%20Comic.svg)

The lesson has three cycles: **sums, products and quotients**, **exponentials and trigonometric
functions**, then **the chain rule and the logarithm**. A last section shows the rule that
intuition gets wrong.

## Sums, products and quotients

**Read:** CLP-1, [section 2.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_4.html) and
[section 2.6](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_6.html). Study them before
going on.

**Key idea.**

- Differentiation is **linear**: `(αf + βg)' = αf' + βg'` (CLP-1, Theorem 2.4.2).
- **Product rule:** `(fg)' = f'g + fg'`. **Quotient rule:** `(f/g)' = (f'g - fg')/g²`, wherever
  `g ≠ 0` (Theorems 2.4.3 and 2.4.5).
- **Power rule:** `(xᵃ)' = a·xᵃ⁻¹`, for every rational `a` (Corollary 2.6.17), and for every
  real `a` once logarithms are in hand (Example 2.10.5).
- `derive` applies the rules and tidies a short answer, but leaves a longer one as the rules
  wrote it. `expand` collects a polynomial; for a quotient, expand its numerator.
- `==` compares values, not formulas: between two formulas in a free `x` it stays unevaluated.
  Bind `x` to a number, and it decides there. Agreement at a few points is a check, not a proof.
  `simplify` of the difference proves some identities, such as `sin²x + cos²x = 1`, by
  answering `0`.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-1's Examples 2.6.2 and 2.6.3 differentiate `x(4x + 7)` and `x/(4x + 7)`. *Predict* both
derivatives, then compare:

```scala mdoc:passthrough
lesson.show("derive(x*(4*x + 7), x)", "derive(x/(4*x + 7), x)")
```

The product rule gives `1·(4x + 7) + x·4`, and Leonardo collects it into the book's `8x + 7`.
The quotient rule gives `(4x + 7 - 4x)` over `(4x + 7)²`, and Leonardo cancels it to the book's
`7/(4x + 7)²`.

Examples 2.6.11 and 2.6.12 are longer. For the quotient, the block expands the numerator
Leonardo printed, `12x² - 7` being `4·3x² - 7` and `8x` being `4·2x`, then compares the two
formulas at two points:

```scala mdoc:passthrough
lesson.show("expand derive((3*x + 9)*(x^2 + 4*x^3), x)",
            "derive((4*x^3 - 7*x)/(4*x^2 + 1), x)",
            "expand (12*x^2 - 7)*(4*x^2 + 1) - (4*x^3 - 7*x)*8*x",
            "derive((4*x^3 - 7*x)/(4*x^2 + 1), x) == (16*x^4 + 40*x^2 - 7)/(4*x^2 + 1)^2",
            "x := 1",
            "derive((4*x^3 - 7*x)/(4*x^2 + 1), x) == (16*x^4 + 40*x^2 - 7)/(4*x^2 + 1)^2",
            "x := -3",
            "derive((4*x^3 - 7*x)/(4*x^2 + 1), x) == (16*x^4 + 40*x^2 - 7)/(4*x^2 + 1)^2",
            "unset x")
```

The expanded numerator is the book's `16x⁴ + 40x² - 7`. With `x` free, `==` comes back as
written; at `x = 1` and at `x = -3` it answers `true`. With `x` bound, `derive` gives the value of
the derivative there.

**Your turn.**

1. *By hand, then check.* Differentiate `(7x + 2)/(x² + 3)`. (CLP-1, section 2.6, exercise 7.)
2. *With the tool.* Find `f'(0)` for `f(x) = (3x³ + 4x² + x + 1)(2x + 5)`. (CLP-1, section 2.6,
   exercise 8.) The link below opens the REPL with this `f` defined.
3. *Explain why.* For which `x` does the derivative of `√x/(1 - x²)` exist? (CLP-1, section 2.6,
   exercise 13.)

```scala mdoc:passthrough
lesson.prepare("f(x) := (3*x^3 + 4*x^2 + x + 1)*(2*x + 5)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The derivative is `(21 - 4x - 7x²)/(x² + 3)²`. The quotient rule gives the numerator
`7(x² + 3) - (7x + 2)·2x`; Leonardo writes the same, `expand` collects it, and the two formulas
agree at `x = 2`:

```scala mdoc:passthrough
lesson.show("derive((7*x + 2)/(x^2 + 3), x)", "expand 7*(x^2 + 3) - (7*x + 2)*2*x",
            "x := 2", "derive((7*x + 2)/(x^2 + 3), x) == (21 - 4*x - 7*x^2)/(x^2 + 3)^2", "unset x")
```

**2.** `f'(0) = 7`. By the product rule, `f'(0) = (9·0² + 8·0 + 1)(2·0 + 5) + (0 + 1)·2 = 5 + 2`:
only the constant and linear terms of each factor matter at `0`. As in [CA 02A](../02a/), the
derivative is read at `0` by binding `x`:

```scala mdoc:passthrough
lesson.show("x := 0", "derive(f, x)", "unset x")
```

**3.** For `x > 0` with `x ≠ 1`. `√x` has a derivative only for `x > 0` (CA 02A), and the quotient
rule needs a denominator that is not zero, so `x = 1` is excluded too; `x = -1` already lies
outside `x > 0`. The derivative Leonardo prints shows both: `x^(-1/2)` from `√x`, and the square
of `1 - x²` below:

```scala mdoc:passthrough
lesson.show("derive(x^(1/2)/(1 - x^2), x)")
```

</details>

## Exponentials and trigonometric functions

**Read:** CLP-1, [section 2.7](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_exp_func.html)
and [section 2.8](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_diff_trig.html). The
proofs in 2.8 are optional; its results are not. Study them before going on.

**Key idea.**

- The derivative of `aˣ` is `C(a)·aˣ`, where `C(a)` is the limit of `(aʰ - 1)/h` as `h → 0`. The
  number `e` is the base with `C(e) = 1`, so `(eˣ)' = eˣ` (Theorem 2.7.5); section 2.10 shows
  that `C(a) = ln a`.
- Type `eˣ` as `exp(x)` or as `e^x`: the name `e` is Euler's number, kept exact. `ln(2)` is
  irrational, and prints as a decimal.
- `(sin x)' = cos x`, `(cos x)' = -sin x`, `(tan x)' = sec²x = 1/cos²x`, and the reciprocal
  functions follow by the quotient rule (Theorem 2.8.5). These hold in radians only.

**Worked example.** CLP-1's Example 2.7.1 estimates `C(2)` from the quotient `(2ʰ - 1)/h`.
*Predict* the number the row settles on.

```scala mdoc:passthrough
lesson.show("tabulate((2^(1/10^k) - 1)/(1/10^k), k, 1, 5)", "ln(2)", "limit((exp(h) - 1)/h, h, 0)",
            "derive(exp(x), x)", "derive(2^x, x)", "derive(e^x, x)")
```

The row settles on `0.69315 = ln 2`, and the quotient for base `e` tends to `1`. `derive` agrees:
`(eˣ)' = eˣ`, and `(2ˣ)' = 2ˣ·ln 2` with `ln 2` as a decimal. Typed as `e^x`, the last line
gives `eˣ` again.

The trigonometric derivatives, and `tan` both ways: by its own rule and by the quotient rule on
`sin x/cos x` (CLP-1, section 2.8, exercise 19). `simplify` compares the two:

```scala mdoc:passthrough
lesson.show("derive(sin(x), x)", "derive(cos(x), x)", "derive(tan(x), x)", "derive(sin(x)/cos(x), x)",
            "simplify derive(tan(x), x) - derive(sin(x)/cos(x), x)")
```

The quotient rule gives `(cos²x + sin²x)/cos²x`, which is `1/cos²x = sec²x` because
`cos²x + sin²x = 1`: Leonardo applies that identity itself and prints `sec(x)^2`. Its rule for
`tan` prints `1/(cos x·cos x)`, the same function written another way, and the difference
simplifies to `0`.

**Your turn.**

1. *By hand, then check.* Differentiate `(eˣ + 1)(eˣ - 1)`. (CLP-1, section 2.7, exercise 10.)
2. *With the tool.* Find the tangent line to `y = cos x + 2x` at `x = π/2`. (CLP-1, section 2.8,
   exercise 15.)
3. *Explain why.* The derivative of `sin²x + cos²x` is `0`. Why, and what do the rules give
   before their terms are collected? (CLP-1, section 2.8, exercise 5.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The derivative is `2e²ˣ`. The product rule gives `eˣ(eˣ - 1) + (eˣ + 1)eˣ = 2(eˣ)²`;
multiplying out first gives `e²ˣ - 1` and the same derivative. `expand` collects Leonardo's
answer, and the check at `x = 1` compares it with `2e²ˣ`:

```scala mdoc:passthrough
lesson.show("derive((exp(x) + 1)*(exp(x) - 1), x)", "expand derive((exp(x) + 1)*(exp(x) - 1), x)",
            "x := 1", "derive((exp(x) + 1)*(exp(x) - 1), x) == 2*exp(2*x)", "unset x")
```

**2.** `y = x + π/2`. The slope is `-sin(π/2) + 2 = 1`, and the point is `(π/2, π)`, so the line
is `y = π + (x - π/2)`. `pi` stays exact, and `y(π/2)` comes back as `0 + 2·π/2`, which is `π`;
the slope is read by binding `x`:

```scala mdoc:passthrough
lesson.show("y(x) := cos(x) + 2*x", "y(pi/2)", "x := pi/2", "derive(y, x)", "unset x")
```

**3.** `sin²x + cos²x` is the constant `1`, and a constant has derivative `0`. The rules do not
use the identity: they give `2 sin x cos x + 2 cos x·(-sin x)`, two terms that cancel. Leonardo
collects them and prints `0`:

```scala mdoc:passthrough
lesson.show("derive(sin(x)^2 + cos(x)^2, x)")
```

</details>

## The chain rule and the logarithm

**Read:** CLP-1, [section 2.9](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_chain_rule.html)
and [section 2.10](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_diff_logs.html). Study
them before going on.

**Key idea.**

- **Chain rule:** `(f(g(x)))' = f'(g(x))·g'(x)` (Theorem 2.9.3); in Leibniz's notation,
  `dy/dx = dy/du · du/dx`. Differentiate the outside, keep the inside, multiply by the derivative
  of the inside.
- `(ln x)' = 1/x` for `x > 0` (Theorem 2.10.1), and `(ln|x|)' = 1/x` for every `x ≠ 0` (Example
  2.10.4). Then `(aˣ)' = ln(a)·aˣ` (Corollary 2.10.6).
- CLP writes `log` for the natural logarithm. In Leonardo the natural logarithm is `ln`, and
  `log` is the logarithm to base 10.
- **Logarithmic differentiation** handles a variable exponent: `ln(xˣ) = x ln x`, so
  `(xˣ)' = xˣ(ln x + 1)`.
- The usual trap: forgetting the factor `g'(x)`.

**Worked example.** CLP-1's Examples 2.9.7, 2.9.11 and 2.9.12. *Predict* the factor that each
chain rule adds, then compare:

```scala mdoc:passthrough
lesson.show("derive(cos(3*x - 2), x)", "derive((1 + 3*x)^75, x)", "derive(sin(x^2), x)")
```

The added factors are `3`, `3` and `2x`, and `75·3 = 225` gives the book's `225(1 + 3x)⁷⁴`.
Example 2.9.13 composes three functions, `∛(sin(x²))`:

```scala mdoc:passthrough
lesson.show("derive(sin(x^2)^(1/3), x)")
```

Leonardo writes the power rule as `(1/3)·u^(-2/3)·u'`, with `u = sin(x²)` and
`u' = cos(x²)·2x`: the book's `(2x/3)·cos(x²)/sin(x²)^(2/3)`.

The logarithm, from Examples 2.10.2 and 2.10.4, then the base-10 `log` and `xˣ`:

```scala mdoc:passthrough
lesson.show("derive(ln(x), x)", "derive(ln(3*x), x)", "derive(ln(abs(x)), x)", "derive(log(x), x)",
            "derive(x^x, x)")
```

`3/(3x) = 1/x`: since `ln 3x = ln 3 + ln x`, the constant `3` changes nothing. `x/|x|/|x|` is
`1/x` for every `x ≠ 0`, on both sides of `0`. The base-10 logarithm brings the factor
`1/ln 10`, and `xˣ(ln x + 1.0)` is `xˣ(ln x + 1)`, as its note says.

**Your turn.**

1. *By hand, then check.* Differentiate `(x² + 2)⁵`. (CLP-1, section 2.9, exercise 4.)
2. *With the tool.* A particle has position `s(t) = e^(t³ - 7t² + 8t)`. When is its velocity zero?
   (CLP-1, section 2.9, exercise 16.) The link below opens the REPL with `s`
   defined.
3. *Explain why.* Why does `derive(log(x), x)` print `1/(x·2.30259)` rather than `1/x`?

```scala mdoc:passthrough
lesson.prepare("s := exp(t^3 - 7*t^2 + 8*t)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The derivative is `10x(x² + 2)⁴`: the outer power gives `5(x² + 2)⁴`, and the inside
adds `2x`. The difference from Leonardo's answer expands to `0`:

```scala mdoc:passthrough
lesson.show("derive((x^2 + 2)^5, x)", "expand derive((x^2 + 2)^5, x) - 10*x*(x^2 + 2)^4")
```

**2.** At `t = 2/3` and at `t = 4`. The velocity is `e^(t³ - 7t² + 8t)·(3t² - 14t + 8)`, and an
exponential is never `0`, so the velocity vanishes exactly where `3t² - 14t + 8 = 0`. `solve`
binds its answers, `t_1` and `t_2`, so the block unsets them
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)):

```scala mdoc:passthrough
lesson.show("derive(s, t)", "solve(3*t^2 - 14*t + 8 = 0, t)", "unset t_1", "unset t_2")
```

**3.** In Leonardo `log` is the logarithm to base 10, and
`(log₁₀ x)' = 1/(x ln 10)` (Corollary 2.10.6), with `ln 10 = 2.30259`. The natural logarithm,
CLP's `log`, is Leonardo's `ln`, whose derivative is `1/x`.

</details>

## Where the habit fails

Linearity says that the derivative of a sum is the sum of the derivatives. The habit extends it
to products: `(fg)' = f'g'`. CLP-1, section 2.2, exercise 25 tests it on `f = 2x` and `g = x`:

```scala mdoc:passthrough
lesson.show("derive(2*x*x, x)", "derive(2*x, x)*derive(x, x)")
```

`(2x·x)' = (2x²)' = 4x`, but `f'g' = 2·1 = 2`: the habit is wrong at every `x` except `1/2`. The
product rule's two terms, `f'g + fg' = 2x + 2x`, add up to the `4x` that Leonardo prints. The
quotient has the same trap: `(f/g)'` is not `f'/g'`.

## Recall

Close this page and write down, without looking:

1. the product, quotient and chain rules;
2. the derivatives of `eˣ`, `aˣ`, `ln x`, `sin x`, `cos x` and `tan x`;
3. how to check a derivative found by hand against Leonardo's;
4. the names Leonardo uses for `eˣ`, the natural logarithm and the base-10 logarithm.

<details markdown="1">
<summary>Compare with</summary>

1. `(fg)' = f'g + fg'`; `(f/g)' = (f'g - fg')/g²`; `(f(g(x)))' = f'(g(x))·g'(x)`.
2. `eˣ`; `ln(a)·aˣ`; `1/x`; `cos x`; `-sin x`; `sec²x = 1/cos²x`.
3. `expand` the difference when both are polynomials, or the numerator of a quotient; `simplify`
   it when an identity such as `sin²x + cos²x = 1` is involved; otherwise bind `x` to a number or
   two and compare with `==`.
4. `exp(x)`, `ln(x)` and `log(x)`.

</details>

## Mixed practice

1. Differentiate `sin(5x)/(1 + x²)`. (CLP-1, section 2.9, exercise 13.)
2. Differentiate `ln(sec θ)`, and simplify. (CLP-1, section 2.10, exercise 9.)
3. Compute the limit of `(x¹⁰ - 1024)/(x - 2)` as `x → 2` by recognising it as a derivative,
   then check it with `limit`. (Modelled on CLP-1, section 2.6, exercise 19.)
4. For which `x` is `x·eˣ` increasing, that is, where is its derivative positive? (CLP-1,
   section 2.7, exercise 8.)
5. Find the tangent line to `y = ln x` at `x = 1`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `(5cos(5x)(1 + x²) - 2x·sin(5x))/(1 + x²)²`: the quotient rule, with the chain rule giving
`(sin 5x)' = 5 cos 5x`.

```scala mdoc:passthrough
lesson.show("derive(sin(5*x)/(1 + x^2), x)")
```

**2.** `tan θ`. The chain rule gives `(sec θ)'/sec θ = sec θ tan θ/sec θ`, and Leonardo cancels
the common factor itself:

```scala mdoc:passthrough
lesson.show("derive(ln(sec(x)), x)")
```

**3.** `5120`. The quotient is the difference quotient of `x¹⁰` at `a = 2`, in the form
`(f(x) - f(a))/(x - a)`, so the limit is `f'(2) = 10·2⁹ = 5120`:

```scala mdoc:passthrough
lesson.show("limit((x^10 - 1024)/(x - 2), x, 2)", "derive(x^10, x)")
```

**4.** For `x > -1`. The derivative is `eˣ + x·eˣ = (1 + x)eˣ`, and `eˣ > 0`, so its sign is
the sign of `1 + x`:

```scala mdoc:passthrough
lesson.show("derive(x*exp(x), x)", "solve(1 + x > 0, x)")
```

**5.** `y = x - 1`: `ln 1 = 0`, and the slope is `1/1 = 1`.

```scala mdoc:passthrough
lesson.show("ln(1)", "derive(ln(x), x)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 2.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_4.html) (subsection 2.4.2),
[section 2.6](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_6.html) (2.6.2),
[section 2.7](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_exp_func.html) (2.7.3),
[section 2.8](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_diff_trig.html) (2.8.8),
[section 2.9](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_chain_rule.html) (2.9.4) and
[section 2.10](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_diff_logs.html) (2.10.3).

## Next

[CA 02C](../02c/) differentiates curves that are not graphs of a formula, through implicit
differentiation, then the inverse trigonometric functions, the mean value theorem and
derivatives of higher order.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples 2.6.2,
2.6.3, 2.6.11, 2.6.12, 2.7.1, 2.9.7, 2.9.11, 2.9.12, 2.9.13, 2.10.2 and 2.10.4; exercise 25 of
section 2.2; exercises 7, 8 and 13 of section 2.6; exercises 8 and 10 of section 2.7; exercises
5, 15 and 19 of section 2.8; exercises 4, 13 and 16 of section 2.9; and exercise 9 of section
2.10. **Changes:** the derivatives are computed with Leonardo and checked at points or with
`expand`; exercise 19 of section 2.6 is replaced by a smaller power; exercise 8 of section 2.7 is
asked through the sign of the derivative; and the prose is this course's own. No passage of the
book is reproduced. The warm-up, the exercise on `log`, and mixed practice 5 are the course's
own. The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
