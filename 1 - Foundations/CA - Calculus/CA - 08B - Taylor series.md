---
title: "CA 08B - Taylor series"
permalink: /ca/08b/
nav_order: 26
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 08B - Taylor series

**Goal:** after this lesson you can write the Taylor series of a function and say where it
equals the function. You can also use the series to compute numbers, high derivatives and limits,
with the error under control.

**Before you start**

- **Prerequisites:** [CA 08A](../08a/) (power series and their radius) and [CA 03C](../03c/)
  (Taylor polynomials and the error of the approximation).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 3.6, Taylor Series](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-8.html),
  subsections 3.6.1, 3.6.2 and 3.6.4.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [section 9.8, Taylor Series](https://opentext.uleth.ca/apex-calculus/sec_taylor_series.html), with
  [section 9.7, Taylor Polynomials](https://opentext.uleth.ca/apex-calculus/sec_taylor_poly.html)
  for the remainder.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`maclaurin`, `taylor` and `pade`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#series-expansions),
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded)
and [`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms)
for partial sums and their errors, and
[`erf`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#analytic-tier).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Write the power series of `1/(1 + x)` centred at `0`, and its interval of convergence.
2. What is the radius of convergence of `∑ xⁿ/2ⁿ`?
3. Write the Maclaurin polynomial of degree 3 of `sin x`.

<details markdown="1">
<summary>Answers</summary>

1. `∑ (-1)ⁿ xⁿ = 1 - x + x² - …`, on `(-1, 1)`. It is the geometric series with ratio `-x`
   (CA 08A).
2. The radius is `2`. The ratio of coefficients is `1/2`, and the series is geometric with ratio
   `x/2` (CA 08A).
3. `x - x³/6`. The derivatives of `sin` at `0` cycle through `0, 1, 0, -1` (CA 03C).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What happens to a Taylor polynomial if you never stop adding terms? CA 03C stopped at some degree
and measured the error. A Taylor series never stops. Where the error tends to `0` as the degree
grows, the series *is* the function. Then you can compute, differentiate, integrate and compare
the function as if it were a polynomial. That is how people computed `π` to a hundred digits by
hand. It is also how you can read off a limit such as `(arctan x - x)/(sin x - x)` at a glance.

Think of a tailor who takes all his measurements at a single point `a` of the customer. He
measures the value there, the slope, the curvature, and every higher derivative. From those alone
he cuts the whole suit. For `sin`, `cos` and `eˣ` the suit fits everywhere. For `ln(1 + x)` it fits
only within the radius of convergence. Past the radius, every extra stitch makes the fit worse.
The measurements are the derivatives at `a`, and the suit is the series.

![Two panels. Left: a tailor stretches a measuring tape to a single point a on a customer's shoulder, and says that one point is enough because he takes every derivative there, f(a), f'(a), f''(a) and so on. Right: two customers in their new suits; the one labelled sin x says the suit fits everywhere, while the one labelled ln(1 + x) has a sleeve that is neat up to a dashed line marked radius and flaps wildly beyond it, and says that past the radius each extra stitch makes it worse.](CA%20-%2008B%20-%20Comic.svg)

The lesson has two cycles. The first goes from Taylor polynomials to Taylor series. The second
computes with Taylor series: numbers, derivatives and limits. A last section shows a rational
approximation that works where the series does not.

## From Taylor polynomials to Taylor series

**Read:** CLP-2,
[subsection 3.6.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-8.html). Study it
before going on.

**Key idea.**

- The *Taylor series* of `f` at `a` is `∑ f⁽ⁿ⁾(a)/n! · (x - a)ⁿ`. It is the Taylor polynomial of
  CA 03C, never stopped (CLP-2, Definition 3.6.4). At `a = 0` it is called the *Maclaurin series*.
- It equals `f(x)` exactly where the error `Eₙ(x) = f(x) - Tₙ(x)` tends to `0`. The usual way to
  show it is the Lagrange form `Eₙ(x) = f⁽ⁿ⁺¹⁾(c)/(n + 1)! · (x - a)ⁿ⁺¹`, for some `c` between `a`
  and `x` (Equation 3.6.3).
- Know these series (Theorem 3.6.7). The series of `eˣ`, `sin x` and `cos x` hold for every `x`.
  The series of `1/(1 - x)` holds on `(-1, 1)`, that of `ln(1 + x)` on `(-1, 1]`, and that of
  `arctan x` on `[-1, 1]`.
- A function has only one power series at a given centre. So a series built by the tricks of
  CA 08A, such as substitution or term-by-term calculus, *is* the Taylor series. Its coefficients
  give the derivatives.
- **The usual trap: a series can converge everywhere and still differ from `f`.** Exercise 3
  below shows such a case. Convergence alone is not enough: the error must tend to `0`.

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Where do the series of `eˣ`, `sin x` and `cos x` come from? CLP-2's Examples 3.6.5 and 3.6.6 find
them from the derivatives at `0`. *Predict* the pattern of each before you open the block:

```scala mdoc:passthrough
lesson.show("maclaurin(exp(x), x, 6)", "maclaurin(sin(x), x, 9)", "maclaurin(cos(x), x, 8)")
```

Why does the series of `sin x` equal `sin x` everywhere? Every derivative of `sin` is bounded by
`1`. So the Lagrange form gives `|Eₙ(x)| ≤ |x|ⁿ⁺¹/(n + 1)!`, and this tends to `0` for every `x`
(CLP-2, Example 3.6.10). Let's take `x = 2`. The first row below is the error of the partial sums
that stop at `x¹`, `x³`, …, `x¹³`. The second row is the bound for each. The next term of the sine
series is zero, so the bound for the sum stopping at `x²ᴺ⁺¹` uses the power `2N + 3`:

```scala mdoc:passthrough
lesson.show("tabulate(sin(2) - sum((-1)^k*2^(2*k + 1)/fact(2*k + 1), k, 0, N), N, 0, 6)",
            "tabulate(2^(2*N + 3)/fact(2*N + 3), N, 0, 6)")
```

Each error sits inside its bound (`4/3`, `4/15`, `8/315 ≈ 0.0254`, …). The bounds tend to `0`,
because the factorial grows faster than the power. So the errors go to `0` too. A different centre
works the same way. APEX's Example 9.8.4 expands `ln x` about `a = 1`, and the series converges on
`(0, 2]`:

```scala mdoc:passthrough
lesson.show("taylor(ln(x), x, 1, 5)")
```

**Your turn.**

1. *By hand, then check.* From the definition, find the Taylor series of `1/x` centred at
   `a = 10`, and its interval of convergence. Check the first terms with `taylor`. (CLP-2,
   section 3.6, exercise 7.)
2. *With the tool.* How many terms of the Maclaurin series of `eˣ` give `e` to ten decimal places,
   that is, with an error below `5 × 10⁻¹¹`? Use the Lagrange form with `e < 3`, then check the
   actual error. (CLP-2, section 3.6, exercise 28.)
3. *Explain why.* The function equal to `e^(-1/x²)` for `x ≠ 0` and to `0` at `x = 0` has every
   derivative equal to `0` at `x = 0`. What is its Maclaurin series, where does the series
   converge, and where does it equal the function? (CLP-2, section 3.6, exercise 52.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The series is `∑ (-1)ⁿ (x - 10)ⁿ/10ⁿ⁺¹`, and its interval is `(0, 20)`. The derivatives are
`f⁽ⁿ⁾(x) = (-1)ⁿ n!/xⁿ⁺¹`, so `f⁽ⁿ⁾(10)/n! = (-1)ⁿ/10ⁿ⁺¹`. The series is geometric with ratio
`-(x - 10)/10`, so it converges when `|x - 10| < 10`. At `x = 0` and `x = 20` its terms are
`±1/10`, and they do not tend to `0`:

```scala mdoc:passthrough
lesson.show("taylor(1/x, x, 10, 4)")
```

**2.** You need fourteen terms, up to `x¹³/13!`. At `x = 1` the Lagrange form gives
`Eₙ(1) = eᶜ/(n + 1)!` with `0 < c < 1`, so `0 < Eₙ(1) < 3/(n + 1)!`. The bound first drops below
`5 × 10⁻¹¹` at `n = 13`. The actual errors confirm it. The error is about `1.2 × 10⁻¹¹` with the
term `1/13!`, and about `1.7 × 10⁻¹⁰` without it.

```scala mdoc:passthrough
lesson.show("tabulate(3/fact(n + 1) < 5/10^11, n, 10, 14)", "sum(1/fact(k), k, 0, 13) - exp(1)",
            "sum(1/fact(k), k, 0, 12) - exp(1)")
```

**3.** The Maclaurin series is `0 + 0x + 0x² + …`, the zero series. It converges to `0` for
every `x`. But it equals the function only at `x = 0`, since `e^(-1/x²) > 0` everywhere else. For
every `n`, the error `Eₙ(x)` is the function itself, and it never tends to `0`. Near `0` the
function is so flat that no polynomial sees it. At `x = 1/10` it is about `3.7 × 10⁻⁴⁴`.

```scala mdoc:passthrough
lesson.show("g(x) := exp(-1/x^2)", "g(1/10)")
```

</details>

## Computing with Taylor series

**Read:** CLP-2,
[subsections 3.6.2 and 3.6.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-8.html).
Study them before going on.

**Key idea.**

- **Numbers:** a series evaluated inside its interval gives a number to any accuracy. When the
  series alternates and its terms decrease to `0`, the error is less than the first term left out
  (CA 07C). Otherwise, use the Lagrange form.
- **Speed** depends on the distance from the centre. The arctangent series at `1/√3` gains about
  half a digit per term. At `1`, a thousand terms give three digits.
- **Derivatives:** the coefficient of `(x - a)ⁿ` is `f⁽ⁿ⁾(a)/n!`, so `f⁽ⁿ⁾(a) = n!` times that
  coefficient. A fifteenth derivative costs one substitution.
- **Limits:** expand the numerator and the denominator. The lowest powers decide the limit.
- The usual trap is reading an error off a difference of nearly equal numbers. Leonardo keeps a
  difference such as `2√3·S₉ - π` exact, as written. Compare its size with a bound instead, as in
  `abs(…) < 3/10^6`.

**Worked example.** How can a series give `π`? CLP-2's Example 3.6.15 starts from
`arctan(1/√3) = π/6`. Ten terms of the arctangent series at `x = 1/√3` give
`π = 6 arctan(1/√3) ≈ 6/√3 · ∑ (-1)ᵏ/((2k + 1)3ᵏ) = 2√3 · ∑ (-1)ᵏ/((2k + 1)3ᵏ)`, with an error
below `3 × 10⁻⁶`. *Predict* how many digits a thousand terms at `x = 1` give, through
`arctan 1 = π/4`:

```scala mdoc:passthrough
lesson.show("S9 := sum((-1)^k/(3^k*(2*k + 1)), k, 0, 9)", "2*3^(1/2)*S9 - pi",
            "abs(2*3^(1/2)*S9 - pi) < 3/10^6", "abs(2*3^(1/2)*S9 - pi) < 2/10^6", "2*3^(1/2)*S9 < pi")
```

Leonardo keeps the error exact, as written, so the comparisons read its size. The error is below
the book's bound `3 × 10⁻⁶`, but not below `2 × 10⁻⁶`. It is also negative, since the sum falls
short of `π`. Now let's try the series at `x = 1`:

```scala mdoc:passthrough
lesson.show("4*sum((-1)^k/(2*k + 1), k, 0, 999) - pi",
            "abs(4*sum((-1)^k/(2*k + 1), k, 0, 999) - pi) < 4/2001",
            "abs(4*sum((-1)^k/(2*k + 1), k, 0, 999) - pi) > 1/1001")
```

Ten terms near the centre beat a thousand at the edge of the interval. The error at `x = 1` is
above `1/1001`, about `10⁻³`. It is below the first term left out, `4/2001`, as the alternating
series test promises.

Differentiating fifteen times by hand is long work. CLP-2's Example 3.6.18 finds the fifteenth
derivative of `f(x) = sin(2x³)` at `0` with a series instead. Substituting `2x³` into the sine
series gives `2x³ - (2x³)³/3! + (2x³)⁵/5! - …`. So the coefficient of `x¹⁵` is `2⁵/5! = 4/15`,
and `f⁽¹⁵⁾(0) = 15! · 4/15`. *Predict* the coefficient of `x⁹` too:

```scala mdoc:passthrough
lesson.show("maclaurin(sin(2*x^3), x, 15)", "fact(15)*4/15")
```

Now a limit, from CLP-2's Example 3.6.23: `(arctan x - x)/(sin x - x)` at `0`. Both expansions
start at `x³`, with coefficients `-1/3` and `-1/6`. So the limit is their ratio, `2`:

```scala mdoc:passthrough
lesson.show("maclaurin(atan(x) - x, x, 5)", "maclaurin(sin(x) - x, x, 5)",
            "limit((atan(x) - x)/(sin(x) - x), x, 0)")
```

**Your turn.**

1. *By hand, then check.* Find the sum of `∑ (-1)ⁿ⁻¹/(n·3ⁿ)`, from `n = 1`. (CLP-2,
   Example 3.6.17.)
2. *With the tool.* The error function is `erf(x) = (2/√π) ∫₀ˣ e^(-t²) dt`. Integrate the series of
   `e^(-t²)` term by term, approximate `erf(1/√2)` with five terms, and bound the error. Compare
   with Leonardo's `erf`. (CLP-2, Example 3.6.16.)
3. *Explain why.* `(sin x - x + x³/6)/x⁵` tends to `1/120` at `0`. Why does a series find this at
   once, while l'Hôpital's rule would need five rounds? (CLP-2, section 3.6, exercise 33.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The sum is `ln(4/3)`. The series of `ln(1 + x)` is `∑ (-1)ⁿ⁻¹ xⁿ/n`. At `x = 1/3`, which
is inside its interval `(-1, 1]`, it is exactly this series. Twenty terms already agree with
`ln(4/3)` to about `3.5 × 10⁻¹²`:

```scala mdoc:passthrough
lesson.show("sum((-1)^(n - 1)/(n*3^n), n, 1, 20)", "ln(4/3)", "sum((-1)^(n - 1)/(n*3^n), n, 1, 20) - ln(4/3)")
```

**2.** Five terms come within `2 × 10⁻⁵` of `erf(1/√2) ≈ 0.68269`. Substituting `-t²` into the
series of `eˣ` and integrating gives
`erf(x) = (2/√π) ∑ (-1)ᵏ x²ᵏ⁺¹/((2k + 1)k!)`. At `x = 1/√2`, the power `x²ᵏ⁺¹` is
`1/2^(k + 1/2)`, and that is how the block types it. The series alternates with decreasing terms.
So the error is less than the first term left out, the one with `k = 5`. Leonardo keeps the
partial sum `E5` exact. The comparisons show that it lies within that term of `erf`, and that the
term is below `2 × 10⁻⁵`:

```scala mdoc:passthrough
lesson.show("E5 := 2/pi^(1/2)*sum((-1)^k/((2*k + 1)*fact(k)*2^(k + 1/2)), k, 0, 4)", "E5",
            "erf(1/2^(1/2))", "abs(E5 - erf(1/2^(1/2))) < 2/pi^(1/2)/(11*fact(5)*2^(11/2))",
            "2/pi^(1/2)/(11*fact(5)*2^(11/2)) < 2/10^5")
```

**3.** The series of the numerator starts at `x⁵`, so one division settles it. Since
`sin x = x - x³/6 + x⁵/120 - …`, the numerator is `x⁵/120 - x⁷/5040 + …`. Dividing by `x⁵` leaves
`1/120 - x²/5040 + …`, which tends to `1/120`. L'Hôpital's rule must differentiate until the
denominator `x⁵` stops vanishing at `0`, and that takes five rounds:

```scala mdoc:passthrough
lesson.show("maclaurin(sin(x) - x + x^3/6, x, 7)", "limit((sin(x) - x + x^3/6)/x^5, x, 0)")
```

</details>

## Where the habit fails

The habit says that more terms give a better answer. Outside the interval of convergence, the
opposite holds. At `x = 3` the series of `ln(1 + x)` diverges. Its partial sums swing ever wider
around `ln 4 ≈ 1.386`:

```scala mdoc:passthrough
lesson.show("tabulate(sum((-1)^(k - 1)*3^k/k, k, 1, N), N, 1, 8)")
```

Can the same coefficients do better? A *Padé approximant* uses them differently.
`pade(f, x, m, n)` is the quotient of a polynomial of degree `m` by one of degree `n`, chosen so
that its Maclaurin series agrees with `f`'s up to `xᵐ⁺ⁿ`. The `[2/2]` approximant of `ln(1 + x)`
is built from the same five coefficients as the polynomial of degree 4. At `x = 3` it stays close,
while the polynomial is off by fourteen. Note two details of the display. `pade` writes its
coefficients in decimals even in exact mode. A name bound to `maclaurin` echoes the `taylor` call
it stands for:

```scala mdoc:passthrough
lesson.show("pade(ln(1 + x), x, 2, 2)", "L4 := maclaurin(ln(1 + x), x, 4)",
            "P22 := pade(ln(1 + x), x, 2, 2)", "x := 3", "ln(1 + x)", "L4", "P22", "unset x")
```

At `x = 3` the approximant gives `15/11 ≈ 1.364` against `ln 4 ≈ 1.386`, and the polynomial
gives `-51/4`. Why does the quotient do so much better? Its denominator can do what no polynomial
can: it can vanish. So it can imitate the singularity of `ln(1 + x)` at `x = -1`, the one that
limits the radius of the series. The approximant is still an approximation, and its error has no
formula as simple as Lagrange's. **But when a series stops converging, rearranging the same
coefficients is often worth more than adding terms.**

## Recall

Close this page and write down, without looking:

1. the Taylor series of `f` at `a`, and when it equals `f`;
2. the Maclaurin series of `eˣ`, `sin x`, `cos x`, `ln(1 + x)` and `arctan x`, with their
   intervals;
3. how to read `f⁽ⁿ⁾(a)` off a series;
4. how a series evaluates a limit of the form `0/0`.

<details markdown="1">
<summary>Compare with</summary>

1. `∑ f⁽ⁿ⁾(a)/n! · (x - a)ⁿ`. It equals `f(x)` exactly when the error `f(x) - Tₙ(x)` tends to `0`.
   The Lagrange form `f⁽ⁿ⁺¹⁾(c)/(n + 1)! · (x - a)ⁿ⁺¹` can show it.
2. `eˣ = ∑ xⁿ/n!`, `sin x = ∑ (-1)ⁿ x²ⁿ⁺¹/(2n + 1)!` and `cos x = ∑ (-1)ⁿ x²ⁿ/(2n)!` hold for
   every `x`. `ln(1 + x) = ∑ (-1)ⁿ xⁿ⁺¹/(n + 1)` holds on `(-1, 1]`, and
   `arctan x = ∑ (-1)ⁿ x²ⁿ⁺¹/(2n + 1)` on `[-1, 1]`.
3. Find the coefficient `cₙ` of `(x - a)ⁿ` by any route. Then `f⁽ⁿ⁾(a) = n!·cₙ`.
4. Expand the numerator and the denominator around the point. The lowest powers that do not
   cancel decide the limit: it is the ratio of their coefficients.

</details>

## Mixed practice

1. The first two terms of the Maclaurin series of `x² sin(x³)` are `ax⁵ + bx¹¹`. Find `a` and `b`.
   (CLP-2, section 3.6, exercise 13.)
2. Approximate `∫₀¹ e^(-x²) dx` with five terms of a series, bound the error, and compare with the
   definite integral of [CA 04B](../04b/). (APEX, Example 9.8.16.)
3. Use series to evaluate the limit of `(1 - cos x)/(1 + x - eˣ)` at `0`. (CLP-2, section 3.6,
   exercise 32.)
4. Find the limit of `(1 + x)^(3/x)` at `0`, by taking the logarithm and using the series of
   `ln(1 + x)`. (CLP-2, Example 3.6.33, with `a = 3`.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), and on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `a = 1` and `b = -1/6`. Substituting `x³` into the sine series gives
`x³ - x⁹/6 + …`. Multiplying by `x²` gives `x⁵ - x¹¹/6 + …`:

```scala mdoc:passthrough
lesson.show("maclaurin(x^2*sin(x^3), x, 11)")
```

**2.** Five terms give `5651/7560 ≈ 0.74749`, against the definite integral's `0.74682`, with an error
below `1/1320 ≈ 0.00076`. The series of `e^(-x²)` is `∑ (-1)ᵏ x²ᵏ/k!`. Integrating it from `0` to
`1` gives `∑ (-1)ᵏ/((2k + 1)k!)`. This series alternates with decreasing terms, so the error is
below the first term left out, `1/(11·5!) = 1/1320`:

```scala mdoc:passthrough
lesson.show("maclaurin(exp(-x^2), x, 8)", "sum((-1)^k/((2*k + 1)*fact(k)), k, 0, 4)",
            "integral(exp(-x^2), x, 0, 1)", "1/(11*fact(5))")
```

**3.** The limit is `-1`. The numerator is `x²/2 - x⁴/24 + …`, and the denominator is
`-x²/2 - x³/6 - …`. Both start at `x²`, and the ratio of their coefficients is `-1`:

```scala mdoc:passthrough
lesson.show("maclaurin(1 - cos(x), x, 4)", "maclaurin(1 + x - exp(x), x, 4)",
            "limit((1 - cos(x))/(1 + x - exp(x)), x, 0)")
```

**4.** The limit is `e³ ≈ 20.08554`. The logarithm of `(1 + x)^(3/x)` is
`(3/x) ln(1 + x) = (3/x)(x - x²/2 + …) = 3 - 3x/2 + …`, which tends to `3`:

```scala mdoc:passthrough
lesson.show("limit((1 + x)^(3/x), x, 0)", "exp(3)")
```

</details>

## More practice

Try CLP-2's exercises at the end of
[section 3.6](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-8.html) (subsection
3.6.8): 5 to 16 for series, 17 to 31 for sums and accuracy, 32 to 35 for limits, and 40 to 46
for integrals. Then try APEX's exercises at the end of
[section 9.8](https://opentext.uleth.ca/apex-calculus/sec_taylor_series.html).

## Next

This lesson closes the single-variable part of the course. [CA 09A](../09a/) moves to functions of
several variables. There `derive` differentiates in one variable at a time, and the chain rule
gains a term for each path.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus* (University of
British Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)),
section 3.6: Definition 3.6.4, Equation 3.6.3, Theorem 3.6.7, Examples 3.6.5, 3.6.6, 3.6.10,
3.6.15, 3.6.16, 3.6.17, 3.6.18, 3.6.23 and 3.6.33, and exercises 7, 13, 28, 32, 33 and 52 of
section 3.6. Examples 9.8.4 and 9.8.16 come from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)). **Changes:** the
series, partial sums, errors and limits are computed with Leonardo, the remainder of the sine
series is tabulated against its bound at `x = 2`, exercise 28 is checked by the actual error,
Example 3.6.33 is taken with `a = 3`, and the prose is this course's own; no passage of either
book is reproduced. The warm-up, the comparison of the arctangent series at `1/√3` and at `1`,
and "Where the habit fails" are the course's own. The picture is the course's own, set in Comic
Neue (SIL Open Font License 1.1). This lesson is shared under CC BY-NC-SA 4.0.

*Checked against Leonardo 3.9.0.*
