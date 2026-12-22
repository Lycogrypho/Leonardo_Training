---
title: "CA 02C - The chain rule and the logarithm"
permalink: /ca/02c/
nav_order: 5
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 02C - The chain rule and the logarithm

**Goal:** after this lesson you can differentiate compositions by the chain rule, differentiate
logarithms and functions with a variable exponent, and check a derivative found by hand against
Leonardo's.

**Before you start**

- **Prerequisites:** [CA 02B](../02b/), for sums, products, quotients, exponentials and
  trigonometric functions, and [CA 02A](../02a/), for tangent lines and where a derivative exists.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 2.9, the Chain Rule](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_chain_rule.html),
  and [section 2.10, The Natural Logarithm](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_diff_logs.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [2.5, The Chain Rule](https://opentext.uleth.ca/apex-calculus/sec_chainrule.html), and the
  subsection on logarithmic differentiation of
  [2.6, Implicit Differentiation](https://opentext.uleth.ca/apex-calculus/sec_imp_deriv.html).
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and
  twenty minutes for the warm-up, the recall and the mixed practice.

**You will use:** [`log`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#mathematical-functions),
the logarithm to base 10, new in this lesson, beside `ln` from CA 02B, and
[`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) throughout.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Differentiate `x²·eˣ`. ([CA 02B](../02b/))
2. Differentiate `sin x/x`. ([CA 02B](../02b/))
3. Where does `√x` have a derivative? ([CA 02A](../02a/))

<details markdown="1">
<summary>Answers</summary>

1. `2x·eˣ + x²·eˣ = (2x + x²)eˣ`, by the product rule.
2. `(x cos x - sin x)/x²`, by the quotient rule, wherever `x ≠ 0`.
3. For `x > 0` only. Its derivative `1/(2√x)` has no value at `0`, even though `√x` itself is
   defined there.

</details>

To check your answers in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[CA 02B](../02b/) differentiated sums, products and quotients of a few known functions. But how
do you differentiate `sin(x²)`, `(1 + 3x)⁷⁵` or `e^(t³ - 7t² + 8t)`? Each of these puts one
function inside another, and most formulas do. The chain rule differentiates such a composition.
With it, the logarithm, the inverse of the exponential, joins the known derivatives. That
completes the kit. You can now take apart every formula built from powers, exponentials,
logarithms and trigonometric functions, joint by joint, as CA 02B took apart a machine.

Think of a composition as a train of gears. Turn the first gear, `x`, once, and the middle gear,
`u`, turns twice. Each turn of `u` turns the last gear, `y`, three times. So `y` turns
`2 × 3 = 6` times for each turn of `x`. The rates multiply: `dy/dx = dy/du · du/dx`. If you count
only the last pair of gears, you get `3`, the wrong answer. Forgetting the inner factor is the
chain rule's usual trap.

![Two panels. Left: a stick figure turns a crank on a large gear labelled x, which drives a middle gear labelled u, which drives a small gear labelled y; labels read: u turns 2 times per turn of x, and y turns 3 times per turn of u. Right: the figure points at the small gear and says: so y turns 2 × 3 = 6 times per turn of x. The caption says that gears in a train multiply their rates, as the chain rule multiplies derivatives, dy/dx = dy/du · du/dx, and that counting only the outer pair, forgetting the inner factor, is the usual mistake.](CA%20-%2002C%20-%20Comic.svg)

The lesson has one cycle, on the chain rule and the logarithm. Then "Where the habit fails" shows
the factor that the habit forgets.

## The chain rule and the logarithm

**Read:** CLP-1, [section 2.9](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_chain_rule.html)
and [section 2.10](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_diff_logs.html). Study
them before going on.

**Key idea.**

- The *chain rule* is `(f(g(x)))' = f'(g(x))·g'(x)` (Theorem 2.9.3). In Leibniz's notation it is
  `dy/dx = dy/du · du/dx`. Differentiate the outside, keep the inside, and multiply by the
  derivative of the inside.
- `(ln x)' = 1/x` for `x > 0` (Theorem 2.10.1), and `(ln|x|)' = 1/x` for every `x ≠ 0` (Example
  2.10.4). From these, `(aˣ)' = ln(a)·aˣ` (Corollary 2.10.6).
- CLP writes `log` for the natural logarithm. In Leonardo the natural logarithm is `ln`, and
  `log` is the logarithm to base 10.
- *Logarithmic differentiation* handles a variable exponent. Since `ln(xˣ) = x ln x`, you get
  `(xˣ)' = xˣ(ln x + 1)`.
- **The usual trap: forgetting the factor `g'(x)`.**

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start with three compositions, from CLP-1's Examples 2.9.7, 2.9.11 and 2.9.12. In each one
the chain rule adds a factor. *Predict* each factor, then compare:

```scala mdoc:passthrough
lesson.show("derive(cos(3*x - 2), x)", "derive((1 + 3*x)^75, x)", "derive(sin(x^2), x)")
```

The added factors are `3`, `3` and `2x`. In the second, `75·3 = 225` gives the book's
`225(1 + 3x)⁷⁴`. What if there are three functions, one inside the next? Example 2.9.13 composes
three, in `∛(sin(x²))`:

```scala mdoc:passthrough
lesson.show("derive(sin(x^2)^(1/3), x)")
```

Leonardo writes the power rule as `(1/3)·u^(-2/3)·u'`, with `u = sin(x²)` and
`u' = cos(x²)·2x`. This is the book's `(2x/3)·cos(x²)/sin(x²)^(2/3)`.

Now the logarithm, from Examples 2.10.2 and 2.10.4. After it come the base-10 `log` and `xˣ`:

```scala mdoc:passthrough
lesson.show("derive(ln(x), x)", "derive(ln(3*x), x)", "derive(ln(abs(x)), x)", "derive(log(x), x)",
            "derive(x^x, x)")
```

Why does the `3` in `ln 3x` change nothing? The answer is `3/(3x) = 1/x`. Since
`ln 3x = ln 3 + ln x`, the constant `3` only adds a constant. Next, `x/|x|/|x|` is `1/x` for
every `x ≠ 0`, on both sides of `0`. The base-10 logarithm brings the factor `1/ln 10`. Finally,
`xˣ(ln x + 1.0)` is `xˣ(ln x + 1)`, as its note says.

**Your turn.**

1. *By hand, then check.* Differentiate `(x² + 2)⁵`. (CLP-1, section 2.9, exercise 4.)
2. *With the tool.* A particle has position `s(t) = e^(t³ - 7t² + 8t)`. When is its velocity zero?
   (CLP-1, section 2.9, exercise 16.) The link below opens the REPL with `s` defined.
3. *Explain why.* Why does `derive(log(x), x)` print `1/(x·2.30259)` rather than `1/x`?

```scala mdoc:passthrough
lesson.prepare("s := exp(t^3 - 7*t^2 + 8*t)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The derivative is `10x(x² + 2)⁴`. The outer power gives `5(x² + 2)⁴`, and the inside adds
the factor `2x`. The difference from Leonardo's answer expands to `0`:

```scala mdoc:passthrough
lesson.show("derive((x^2 + 2)^5, x)", "expand derive((x^2 + 2)^5, x) - 10*x*(x^2 + 2)^4")
```

**2.** At `t = 2/3` and at `t = 4`. The velocity is `e^(t³ - 7t² + 8t)·(3t² - 14t + 8)`. An
exponential is never `0`, so the velocity vanishes exactly where `3t² - 14t + 8 = 0`. `solve`
binds its answers, `t_1` and `t_2`, so the block unsets them
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)):

```scala mdoc:passthrough
lesson.show("derive(s, t)", "solve(3*t^2 - 14*t + 8 = 0, t)", "unset t_1", "unset t_2")
```

**3.** In Leonardo, `log` is the logarithm to base 10. Its derivative is
`(log₁₀ x)' = 1/(x ln 10)` (Corollary 2.10.6), and `ln 10 = 2.30259`. The natural logarithm,
which CLP writes `log`, is Leonardo's `ln`, and its derivative is `1/x`.

</details>

## Where the habit fails

The habit differentiates the outside function and stops there, as if the inside were `x`. Then
`(ln(x²))'` would be `1/x²`. Is it? The block shows Leonardo's derivative as a formula and at
`x = 1`, beside the habit's answer there:

```scala mdoc:passthrough
lesson.show("derive(ln(x^2), x)", "x := 1", "derive(ln(x^2), x)", "1/x^2", "unset x")
```

The derivative is `2/x`, which is `2` at `x = 1`. The habit gives `1` there. The chain rule's
`(1/u)·u'`, with `u = x²` and `u' = 2x`, gives `2x/x² = 2/x`. **The habit dropped the factor
`2x`.** A second route agrees: `ln(x²) = 2 ln|x|`, whose derivative is `2/x` by Example 2.10.4.

## Recall

Close this page and write down, without looking:

1. the chain rule, in both notations;
2. the derivatives of `ln x`, `ln|x|` and `aˣ`;
3. how to differentiate `xˣ`;
4. the names Leonardo uses for the natural and the base-10 logarithm.

<details markdown="1">
<summary>Compare with</summary>

1. `(f(g(x)))' = f'(g(x))·g'(x)`, or `dy/dx = dy/du · du/dx`.
2. The derivative of `ln x` is `1/x` for `x > 0`. The derivative of `ln|x|` is `1/x` for every
   `x ≠ 0`. The derivative of `aˣ` is `ln(a)·aˣ`.
3. Take logarithms first: `ln(xˣ) = x ln x`, whose derivative is `ln x + 1`. So
   `(xˣ)' = xˣ(ln x + 1)`.
4. `ln(x)` and `log(x)`. CLP's `log` is Leonardo's `ln`.

</details>

## Mixed practice

1. Differentiate `sin(5x)/(1 + x²)`. (CLP-1, section 2.9, exercise 13.)
2. Differentiate `ln(sec θ)`, and simplify. (CLP-1, section 2.10, exercise 9.)
3. Find the tangent line to `y = ln x` at `x = 1`.
4. Differentiate `(x + 1)/(x - 1)`. Where does the derivative exist? ([CA 02B](../02b/))

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers are
small, work them on paper first.

<details markdown="1">
<summary>Solutions</summary>

**1.** `(5cos(5x)(1 + x²) - 2x·sin(5x))/(1 + x²)²`. This is the quotient rule, with the chain
rule giving `(sin 5x)' = 5 cos 5x`.

```scala mdoc:passthrough
lesson.show("derive(sin(5*x)/(1 + x^2), x)")
```

**2.** `tan θ`. The chain rule gives `(sec θ)'/sec θ = sec θ tan θ/sec θ`. Leonardo cancels the
common factor itself:

```scala mdoc:passthrough
lesson.show("derive(ln(sec(x)), x)")
```

**3.** `y = x - 1`. The point is `(1, 0)`, because `ln 1 = 0`, and the slope is `1/1 = 1`.

```scala mdoc:passthrough
lesson.show("ln(1)", "derive(ln(x), x)")
```

**4.** `-2/(x - 1)²`, for every `x ≠ 1`. The quotient rule gives the numerator
`1·(x - 1) - (x + 1)·1 = -2` over `(x - 1)²`. Leonardo prints that numerator before collecting
it, and it prints the square as a product. At `x = 1` the function itself is undefined.

```scala mdoc:passthrough
lesson.show("derive((x + 1)/(x - 1), x)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 2.9](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_chain_rule.html) (subsection 2.9.4)
and [section 2.10](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_diff_logs.html) (2.10.3).

## Next

The rules so far need `y` written as a formula in `x`. [CA 02D](../02d/) differentiates curves
that are not graphs of a formula, through implicit differentiation. Then it turns to the inverse
trigonometric functions and the mean value theorem.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples 2.9.7,
2.9.11, 2.9.12, 2.9.13, 2.10.2 and 2.10.4; exercises 4, 13 and 16 of section 2.9; and exercise 9
of section 2.10. **Changes:** the derivatives are computed with Leonardo and checked with
`expand`, and the prose is this course's own. No passage of the book is reproduced. The warm-up,
the exercise on `log`, "Where the habit fails", and mixed practice 3 and 4 are the course's own.
The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
