---
title: "CA 03C - Taylor polynomials"
permalink: /ca/03c/
nav_order: 10
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 03C - Taylor polynomials

**Goal:** after this lesson you can approximate a function near a point by its Taylor
polynomials, and bound the error of the approximation.

**Before you start**

- **Prerequisites:** [CA 03B](../03b/) (growth and decay) and [CA 02E](../02e/) (higher
  derivatives and the mean value theorem).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 3.4, Taylor Polynomials](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_DIFFTaylor.html),
  subsections 3.4.1 to 3.4.9.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [9.7, Taylor Polynomials](https://opentext.uleth.ca/apex-calculus/sec_taylor_poly.html) and
  [4.4, Differentials](https://opentext.uleth.ca/apex-calculus/sec_differentials.html).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:**
[`taylor` and `maclaurin`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#series-expansions)
and [`fact`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#special-functions), new in
this lesson, with
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. A sample decays with `k = 0.1` per year. What is its half-life?
2. What is the third derivative of `sin x`?
3. Compute the limit of `(2x² + 1)/(x² + 3)` as `x → ∞`.

<details markdown="1">
<summary>Answers</summary>

1. `ln 2/0.1 ≈ 6.93` years. The half-life of `Q' = -kQ` is `ln 2/k`.
2. `-cos x`. The derivatives of `sin x` run `cos x`, `-sin x`, `-cos x`, `sin x`, and then
   repeat.
3. `2`. The numerator and the denominator have the same degree, so the limit is the ratio of the
   leading coefficients.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How does a calculator, or Leonardo, compute `e^0.1` or `sin 46°` from additions and
multiplications alone? The answer is the Taylor polynomial. It is a polynomial that agrees with
the function at one point in value, slope, curvature, and as many further derivatives as you
wish. It turns hard functions into easy ones near a point, and it says how large the error is.
The next part, [CA 03D](../03d/), uses it to explain why a limit of the form `0/0` is often a
ratio of derivatives.

Think of a tailor fitting a suit. The tailor measures the customer at one point, the shoulders.
First comes the height, then the slope, then the curve. Each extra measurement makes the suit fit
better around that point. At the shoulders the fit is perfect, but down at the ankles it is
loose. More measurements push the good fit further down. A Taylor polynomial is that suit. Each
derivative matched at `a` is one more measurement, and the error grows with the distance from
`a`.

![Two panels. Left: an arch-shaped curve f, with a dashed parabola T2 hugging it at its top, the point a; a tailor under the arch holds a tape measure up to a and says that value, slope and curve all match at a, a perfect fit. Right: the same curve and parabola, which has pulled away from the curve at both ends, marked loose; the tailor says that far from a it is loose, and asks for more measurements.](CA%20-%2003C%20-%20Comic.svg)

The lesson has two cycles. The first covers Taylor polynomials, and the second covers the error
of an approximation.

## Taylor polynomials

**Read:** CLP-1,
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_DIFFTaylor.html), subsections
3.4.1 to 3.4.6. Study them before going on.

**Key idea.**

- The *Taylor polynomial* of order `n` of `f` about `a` is
  `Tₙ(x) = f(a) + f'(a)(x - a) + f''(a)(x - a)²/2! + … + f⁽ⁿ⁾(a)(x - a)ⁿ/n!` (CLP-1, Definition
  3.4.11). It has the same value and the same first `n` derivatives as `f` at `a`. About `a = 0` it
  is called a *Maclaurin* polynomial.
- `T₀` is the constant approximation, and `T₁` is the tangent line. `T₂` adds the curvature.
- The polynomials of `eˣ`, `sin x`, `cos x` and `ln x` (about 1) follow patterns worth knowing by
  heart (CLP-1, Examples 3.4.12 to 3.4.16). The trigonometric ones hold in radians only.
- `taylor(f, x, a, n)` answers `Tₙ` with `x` left free. `maclaurin(f, x, n)` does the same about
  `0`. You evaluate the polynomial by binding `x` to the point, and you unset `x` afterwards.
- The usual trap: **`Tₙ` is good near `a`. Far from it, a higher order need not help.**

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's estimate `e^0.1`. CLP-1's Examples 3.4.2, 3.4.4 and 3.4.7 do it with the constant, linear
and quadratic approximations about `0`. The constant one is `e⁰ = 1`. A definition with names on
the right stores the formula ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), so
`T1` and `T2` follow `x` when it is bound. *Predict* the two estimates as fractions.

```scala mdoc:passthrough
lesson.show("T1 := taylor(exp(x), x, 0, 1)", "T2 := taylor(exp(x), x, 0, 2)", "T1", "T2", "x := 1/10",
            "T1", "T2", "exp(x)", "exp(x) - T2", "unset x")
```

The estimates are `1.1` and `1.105`. The quadratic one is off by less than two ten-thousandths.
Why does `exp(1/10)` come back in decimals? It has no exact form.

What happens with more terms, further out? CLP-1's Example 3.4.12 evaluates the Maclaurin
polynomial of order 7 of `eˣ` at `x = 1`, which gives an estimate of `e`. Leonardo writes
`maclaurin` back as the `taylor` call it stands for:

```scala mdoc:passthrough
lesson.show("E7 := maclaurin(exp(x), x, 7)", "x := 1", "E7", "exp(x) - E7", "unset x")
```

Where do the coefficients come from? Each one is a derivative at `a` divided by a factorial.
CLP-1's Example 3.4.13 expands `ln x` about `1`. *Predict* the coefficient of `(x - 1)³`, and
then check it as `f'''(1)/3!`:

```scala mdoc:passthrough
lesson.show("taylor(ln(x), x, 1, 5)", "x := 1", "derive(derive(derive(ln(x), x), x), x)/fact(3)",
            "unset x")
```

**Your turn.**

1. *By hand, then check.* Write the Taylor polynomial of order 2 of `1/x` about `1`. Use it to
   estimate `1/1.1`, and find the exact error.
2. *With the tool.* Estimate `cos 1` with the Maclaurin polynomials of order 2, 4 and 6 of
   `cos x`. About how many decimals does each step of two orders gain? (After CLP-1, Example
   3.4.14.) Work it in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
3. *Explain why.* `maclaurin(cos(x), x, 3)` and `maclaurin(cos(x), x, 2)` are the same
   polynomial, and so are the orders 5 and 6 of `sin x`. Why?

<details markdown="1">
<summary>Solutions</summary>

**1.** `T₂(x) = 1 - (x - 1) + (x - 1)²`. The estimate is `0.91`, and the error is `-1/1100`. The
value and the first two derivatives of `1/x` at `1` are `1`, `-1` and `2`, and `2/2! = 1`. At
`x = 1.1`, `T₂ = 1 - 0.1 + 0.01`, while `1/1.1 = 10/11`:

```scala mdoc:passthrough
lesson.show("R := taylor(1/x, x, 1, 2)", "R", "x := 11/10", "R", "1/x - R", "unset x")
```

**2.** The errors are about `0.04`, `0.0014` and `0.00002`. So each step of two orders gains one
to two decimals at `x = 1`. The reason is that the next term's factorial grows faster than `1ⁿ`:

```scala mdoc:passthrough
lesson.show("C2 := maclaurin(cos(x), x, 2)", "C4 := maclaurin(cos(x), x, 4)",
            "C6 := maclaurin(cos(x), x, 6)", "x := 1", "cos(x) - C2", "cos(x) - C4", "cos(x) - C6",
            "unset x")
```

**3.** The odd derivatives of `cos x` are `±sin x`, and they vanish at `0`. So the term of order
3 has coefficient `0`, and adding it changes nothing. In the same way, the even derivatives of
`sin x` vanish at `0`. An even function has only even powers in its Maclaurin polynomial, and an
odd function has only odd ones:

```scala mdoc:passthrough
lesson.show("maclaurin(cos(x), x, 3)", "maclaurin(cos(x), x, 2)", "maclaurin(sin(x), x, 6)")
```

</details>

## The error of an approximation

**Read:** CLP-1,
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_DIFFTaylor.html), subsections
3.4.7 to 3.4.9. Study them before going on.

**Key idea.**

- *Estimating change:* `Δy ≈ f'(a)Δx`. One order better, `Δy ≈ f'(a)Δx + f''(a)Δx²/2`
  (CLP-1, Equations 3.4.20 and 3.4.21).
- *The error:* for some `c` strictly between `a` and `x`,
  `f(x) - Tₙ(x) = f⁽ⁿ⁺¹⁾(c)(x - a)ⁿ⁺¹/(n + 1)!` (CLP-1, Equation 3.4.33). `c` is unknown, so you
  bound `|f⁽ⁿ⁺¹⁾|` on the interval between `a` and `x`.
- When `f` is known, Leonardo computes the actual error directly. Does the bound still matter?
  Yes. **The bound holds before you compute, and it says which `n` is enough.**
- Angles go in radians: `46°` is `46π/180` (CLP-1, Warning 3.4.23).
- In exact mode `pi` stays a symbol. So the expansion about `π/4` keeps `√2/2` and `pi/4`
  exact, while its values at a point come in decimals.

**Worked example.** How good is an estimate of `sin 46°`? CLP-1's Example 3.4.34 estimates it by
the quadratic approximation about `45° = π/4`. The third derivative of `sin` is at most `1` in
size, so the error is at most `(π/180)³/3!`. *Predict* how many decimals of the estimate that
bound guarantees.

```scala mdoc:passthrough
lesson.show("U := taylor(sin(x), x, pi/4, 2)", "U", "x := 46*pi/180", "U", "sin(x)", "unset x",
            "(pi/180)^3/6", "(pi/180)^3/6 < 10^(-6)")
```

The estimate `0.71934` agrees with `sin 46°` in every decimal shown. The bound is below `10⁻⁶`,
so it guarantees six decimals.

How many terms do we need? The bound also chooses `n`. CLP-1's Example 3.4.36 bounds the error of
the Maclaurin polynomial of `eˣ` at `x = 1` by `3/(n + 1)!`, since `eᶜ < 3` there. *Predict* the
first order whose bound is below `10⁻⁶`:

```scala mdoc:passthrough
lesson.show("tabulate(3/fact(n + 1), n, 1, 10)", "E9 := maclaurin(exp(x), x, 9)", "x := 1", "E9",
            "exp(x) - E9", "unset x")
```

The ninth entry, `1/1209600`, is the first below `10⁻⁶`. So `T₉(1) = 98641/36288` gives `e` to
six decimals. The actual error, `3.0 · 10⁻⁷`, agrees.

**Your turn.**

1. *By hand, then check.* Estimate `∛8.1` by the linear approximation about `8`. Then bound the
   error with CLP-1's Equation 3.4.32.
2. *With the tool.* Which order of the Maclaurin polynomial of `cos x` is sure to give `cos 2`
   within `0.001`? Compute it and its actual error. (APEX, Example 9.7.15.) Work it in the
   [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
3. *Explain why.* The Taylor polynomial of order 6 of `ln x` about `1` gives `ln 2` with an error
   of about `0.08`, while the order 6 of `cos x` at the same distance from its centre does much
   better. What does the error formula say? (After APEX, Example 9.7.9.)

<details markdown="1">
<summary>Solutions</summary>

**1.** The estimate is `2 + 0.1/12 = 241/120 ≈ 2.00833`, and the error is at most
`1/28800 ≈ 3.5 · 10⁻⁵`. The second derivative of `x^(1/3)` is `-(2/9)x^(-5/3)`. Between 8 and
8.1 it is at most `(2/9)·8^(-5/3) = 1/144` in size, so the error is at most `(1/144)·0.1²/2`.
The actual error, `-3.0 · 10⁻⁵`, is inside the bound. Why does the cube root come back in
decimals? Unlike a square root, a cube root has no exact form here:

```scala mdoc:passthrough
lesson.show("Q1 := taylor(x^(1/3), x, 8, 1)", "Q1", "x := 81/10", "Q1", "x^(1/3)", "x^(1/3) - Q1",
            "unset x", "1/28800")
```

**2.** Order 9, which for `cos x` is the order 8 polynomial. `T₈(2) = -131/315`, with an actual
error of about `-2.7 · 10⁻⁴`. Every derivative of `cos` is at most `1` in size, so the error at
`x = 2` is at most `2ⁿ⁺¹/(n + 1)!`. The eighth entry of the table, `4/2835 ≈ 0.0014`, is too big.
The ninth, `4/14175 ≈ 0.00028`, is enough. Why is order 9 the order 8 polynomial? The term of
order 9 is zero, so `T₉ = T₈`:

```scala mdoc:passthrough
lesson.show("tabulate(2^(n + 1)/fact(n + 1), n, 1, 10)", "C8 := maclaurin(cos(x), x, 8)", "x := 2",
            "C8", "cos(x) - C8", "unset x")
```

**3.** The derivatives of `ln x` grow like factorials, and those of `cos x` do not. The seventh
derivative of `ln x` is `6!/x⁷`. So the error at `x = 2` is `(6!/c⁷)·1⁷/7! = 1/(7c⁷)` for some
`c` between 1 and 2. The factorials cancel, and the bound `1/7` shrinks only like `1/(n + 1)` as
the order grows. For `cos x` the derivatives stay at most 1, and the `(n + 1)!` wins. The actual
error of `ln` is `0.076`:

```scala mdoc:passthrough
lesson.show("L6 := taylor(ln(x), x, 1, 6)", "x := 2", "L6", "ln(x)", "ln(x) - L6", "unset x")
```

</details>

## Recall

Close this page and write down, without looking:

1. the Taylor polynomial of order `n` of `f` about `a`, and what it shares with `f`;
2. the formula for the error, and how it is used;
3. how a small change in `x` changes `y`, to first and to second order.

<details markdown="1">
<summary>Compare with</summary>

1. `Tₙ(x) = Σ f⁽ᵏ⁾(a)(x - a)ᵏ/k!` for `k = 0, …, n`. It has the same value and the same first `n`
   derivatives as `f` at `a`.
2. `f(x) - Tₙ(x) = f⁽ⁿ⁺¹⁾(c)(x - a)ⁿ⁺¹/(n + 1)!` for some `c` between `a` and `x`. Bound the
   derivative on that interval to bound the error, or to choose `n`.
3. `Δy ≈ f'(a)Δx`, and `Δy ≈ f'(a)Δx + f''(a)Δx²/2` one order better. These are the Taylor
   polynomials of orders 1 and 2, read as changes.

</details>

## Mixed practice

1. The radius of a sphere is measured with an error of at most 1%. About how large can the
   percentage error of its volume be? (After CLP-1, Example 3.4.26.)
2. From [CA 03B](../03b/). What fraction of its ¹⁴C does a sample keep after 100 years? Estimate
   it with the linear approximation of `e^(-kt)` about `t = 0`, with `k = ln 2/5730`, and compare
   with the exact fraction.
3. From [CA 03A](../03a/). The body at `x(t) = t³ - 3t + 2` halts at `t = 1`. Write the Taylor
   polynomial of order 2 of its position about `t = 1`. What does it say about the body near that
   instant?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** About 3%. `ΔV ≈ V'(r)Δr = 4πr²Δr`, so `ΔV/V ≈ 3·Δr/r`. The factor `r·V'/V` is `3`
at every radius. `simplify` shows it with `r` left free:

```scala mdoc:passthrough
lesson.show("V(r) := 4/3*pi*r^3", "derive(V, r)*r/V", "simplify derive(V, r)*r/V")
```

**2.** About `0.9879` by the linear approximation `1 - 100k`, against an exact `0.98798`. The
error is `7.0 · 10⁻⁵`. The derivative of `e^(-kt)` at `0` is `-k`, so `T₁(t) = 1 - kt`. As in
CA 03B, the echo shows `k` rounded, and so does `D1`. The stored value keeps all its digits:

```scala mdoc:passthrough
lesson.show("k := ln(2)/5730", "D1 := taylor(exp(-k*t), t, 0, 1)", "D1", "t := 100", "D1", "exp(-k*t)",
            "exp(-k*t) - D1", "unset t")
```

**3.** `T₂(t) = 3(t - 1)²`. Near `t = 1` the body is at about `3(t - 1)²`. So it comes to the
origin, rests there for an instant, and turns back to the right. At `t = 1` the position and the
velocity are `0`, and the acceleration is `6`. So the coefficient is `6/2! = 3`:

```scala mdoc:passthrough
lesson.show("taylor(t^3 - 3*t + 2, t, 1, 2)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_DIFFTaylor.html) (subsection
3.4.11). APEX's exercises 5 to 20 of
[section 9.7](https://opentext.uleth.ca/apex-calculus/sec_taylor_poly.html) give more Taylor
polynomials to check.

## Next

[CA 03D](../03d/) uses derivatives, and the Taylor polynomials of this lesson, to compute limits
of the form `0/0`. The method is called l'Hôpital's rule.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples 3.4.2,
3.4.4, 3.4.7, 3.4.12, 3.4.13, 3.4.14, 3.4.26, 3.4.34 and 3.4.36. Two exercises take their data
from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)), Examples 9.7.9 and
9.7.15. **Changes:** the computations are done with Leonardo, and each estimate is compared with
the actual error; Example 3.4.26 is asked with a 1% error; and the prose is this course's own. No
passage of either book is reproduced. The warm-up, "Your turn" 1 of both cycles, and mixed
practice 2 and 3 are the course's own. The picture is the course's own, set in Comic Neue (SIL
Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
