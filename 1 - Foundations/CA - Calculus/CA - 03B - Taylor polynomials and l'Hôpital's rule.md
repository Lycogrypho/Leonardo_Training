---
title: "CA 03B - Taylor polynomials and l'Hôpital's rule"
permalink: /ca/03b/
nav_order: 7
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 03B - Taylor polynomials and l'Hôpital's rule

**Goal:** approximate a function near a point by its Taylor polynomials, bound the error of the
approximation, and compute limits of indeterminate forms with l'Hôpital's rule.

**Before you start**

- **Prerequisites:** [CA 03A](../03a/) (rates and the tangent line at work),
  [CA 02C](../02c/) (higher derivatives and the mean value theorem), and [CA 01A](../01a/)
  (limits).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 3.4, Taylor Polynomials](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_DIFFTaylor.html),
  subsections 3.4.1 to 3.4.9, and
  [section 3.7, L'Hôpital's Rule, Indeterminate Forms](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_4_7.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [9.7, Taylor Polynomials](https://opentext.uleth.ca/apex-calculus/sec_taylor_poly.html),
  [4.4, Differentials](https://opentext.uleth.ca/apex-calculus/sec_differentials.html), and
  [6.7, L'Hospital's Rule](https://opentext.uleth.ca/apex-calculus/sec_lhopitals_rule.html).
- **Time:** three sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`taylor` and `maclaurin`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#series-expansions)
and [`fact`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#special-functions), new in
this lesson, with [`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits) and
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

1. `ln 2/0.1 ≈ 6.93` years: the half-life of `Q' = -kQ` is `ln 2/k`.
2. `-cos x`: the derivatives of `sin x` run `cos x`, `-sin x`, `-cos x`, `sin x` and repeat.
3. `2`: numerator and denominator have the same degree, so the limit is the ratio of the leading
   coefficients.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

A calculator, or Leonardo, computes `e^0.1` or `sin 46°` from additions and multiplications
alone. The Taylor polynomial is how: a polynomial that agrees with the function at one point in
value, slope, curvature and as many further derivatives as you wish. It turns hard functions into
easy ones near a point, it says how large the error is, and it explains why a limit of the form
`0/0` is often just a ratio of derivatives, which is l'Hôpital's rule.

Think of a tailor fitting a suit. The tailor measures the customer at one point, the shoulders:
first the height, then the slope, then the curve, and each extra measurement makes the suit fit
better around that point. At the shoulders the fit is perfect; down at the ankles it is loose,
and more measurements push the good fit further down. A Taylor polynomial is that suit: each
derivative matched at `a` is one more measurement, and the error grows with the distance from
`a`. L'Hôpital's rule is the tailor's view of a `0/0` limit: near `a`, the top and the bottom
both wear their linear suits, and the ratio of the suits is the ratio of the slopes.

![Two panels. Left: an arch-shaped curve f, with a dashed parabola T2 hugging it at its top, the point a; a tailor under the arch holds a tape measure up to a and says that value, slope and curve all match at a, a perfect fit. Right: the same curve and parabola, which has pulled away from the curve at both ends, marked loose; the tailor says that far from a it is loose, and asks for more measurements.](CA%20-%2003B%20-%20Comic.svg)

The lesson has three cycles: **Taylor polynomials**, **the error of an approximation**, then
**l'Hôpital's rule**.

## Taylor polynomials

**Read:** CLP-1,
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_DIFFTaylor.html), subsections
3.4.1 to 3.4.6. Study them before going on.

**Key idea.**

- The **Taylor polynomial** of order `n` of `f` about `a` is
  `Tₙ(x) = f(a) + f'(a)(x - a) + f''(a)(x - a)²/2! + … + f⁽ⁿ⁾(a)(x - a)ⁿ/n!` (CLP-1, Definition
  3.4.11). It has the same value and the same first `n` derivatives as `f` at `a`. About `a = 0` it
  is a **Maclaurin** polynomial.
- `T₀` is the constant approximation, `T₁` the tangent line, `T₂` adds the curvature.
- The polynomials of `eˣ`, `sin x`, `cos x` and `ln x` (about 1) follow patterns worth knowing by
  heart (CLP-1, Examples 3.4.12 to 3.4.16). The trigonometric ones hold in radians only.
- `taylor(f, x, a, n)` answers `Tₙ` with `x` left free; `maclaurin(f, x, n)` is the same about
  `0`. You evaluate the polynomial by binding `x` to the point and unsetting it afterwards.
- The usual trap: `Tₙ` is good **near** `a`. Far from it, a higher order need not help.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-1's Examples 3.4.2, 3.4.4 and 3.4.7 estimate `e^0.1` by the constant, linear and quadratic
approximations about `0`. The constant one is just `e⁰ = 1`. A definition with names on the
right stores the formula ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), so `T1`
and `T2` follow `x` when it is bound. *Predict* the two estimates as fractions.

```scala mdoc:passthrough
lesson.show("T1 := taylor(exp(x), x, 0, 1)", "T2 := taylor(exp(x), x, 0, 2)", "T1", "T2", "x := 1/10",
            "T1", "T2", "exp(x)", "exp(x) - T2", "unset x")
```

The estimates are `1.1` and `1.105`, and the quadratic one is off by less than two ten-thousandths.
`exp(1/10)` has no exact form, so it comes back in decimals.

More terms, further out: CLP-1's Example 3.4.12 evaluates the Maclaurin polynomial of order 7 of
`eˣ` at `x = 1`, an estimate of `e`. `maclaurin` is written back as the `taylor` call it stands
for:

```scala mdoc:passthrough
lesson.show("E7 := maclaurin(exp(x), x, 7)", "x := 1", "E7", "exp(x) - E7", "unset x")
```

Each coefficient is a derivative at `a` divided by a factorial. CLP-1's Example 3.4.13 expands
`ln x` about `1`; *predict* the coefficient of `(x - 1)³`, then check it as `f'''(1)/3!`:

```scala mdoc:passthrough
lesson.show("taylor(ln(x), x, 1, 5)", "x := 1", "derive(derive(derive(ln(x), x), x), x)/fact(3)",
            "unset x")
```

**Your turn.**

1. *By hand, then check.* Write the Taylor polynomial of order 2 of `1/x` about `1`, use it to
   estimate `1/1.1`, and find the exact error.
2. *With the tool.* Estimate `cos 1` with the Maclaurin polynomials of order 2, 4 and 6 of
   `cos x`. About how many decimals does each step of two orders gain? (After CLP-1, Example
   3.4.14.) Work it in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
3. *Explain why.* `maclaurin(cos(x), x, 3)` and `maclaurin(cos(x), x, 2)` are the same
   polynomial, and so are the orders 5 and 6 of `sin x`. Why?

<details markdown="1">
<summary>Solutions</summary>

**1.** `T₂(x) = 1 - (x - 1) + (x - 1)²`, the estimate is `0.91`, and the error is `-1/1100`. The
derivatives of `1/x` at `1` are `1`, `-1` and `2`, and `2/2! = 1`. At `x = 1.1`,
`T₂ = 1 - 0.1 + 0.01`, while `1/1.1 = 10/11`:

```scala mdoc:passthrough
lesson.show("R := taylor(1/x, x, 1, 2)", "R", "x := 11/10", "R", "1/x - R", "unset x")
```

**2.** The errors are about `0.04`, `0.0014` and `0.00002`: each step of two orders gains one to
two decimals at `x = 1`, because the next term's factorial grows faster than `1ⁿ`:

```scala mdoc:passthrough
lesson.show("C2 := maclaurin(cos(x), x, 2)", "C4 := maclaurin(cos(x), x, 4)",
            "C6 := maclaurin(cos(x), x, 6)", "x := 1", "cos(x) - C2", "cos(x) - C4", "cos(x) - C6",
            "unset x")
```

**3.** Because the odd derivatives of `cos x` are `±sin x`, which vanish at `0`: the term of
order 3 has coefficient `0`, so adding it changes nothing. In the same way the even derivatives of
`sin x` vanish at `0`. An even function has only even powers in its Maclaurin polynomial, and an
odd function only odd ones:

```scala mdoc:passthrough
lesson.show("maclaurin(cos(x), x, 3)", "maclaurin(cos(x), x, 2)", "maclaurin(sin(x), x, 6)")
```

</details>

## The error of an approximation

**Read:** CLP-1,
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_DIFFTaylor.html), subsections
3.4.7 to 3.4.9. Study them before going on.

**Key idea.**

- **Estimating change:** `Δy ≈ f'(a)Δx`, and `Δy ≈ f'(a)Δx + f''(a)Δx²/2` one order better
  (CLP-1, Equations 3.4.20 and 3.4.21).
- **The error:** for some `c` strictly between `a` and `x`,
  `f(x) - Tₙ(x) = f⁽ⁿ⁺¹⁾(c)(x - a)ⁿ⁺¹/(n + 1)!` (CLP-1, Equation 3.4.33). `c` is unknown, so you
  bound `|f⁽ⁿ⁺¹⁾|` on the interval between `a` and `x`.
- When `f` is known, Leonardo computes the actual error directly. The bound still matters: it
  holds before you compute, and it says which `n` is enough.
- Angles go in radians: `46°` is `46π/180` (CLP-1, Warning 3.4.23).
- In exact mode `pi` stays a symbol, so the expansion about `π/4` keeps `√2/2` and `pi/4`
  exact, while its values at a point come in decimals.

**Worked example.** CLP-1's Example 3.4.34 estimates `sin 46°` by the quadratic approximation
about `45° = π/4`. The third derivative of `sin` is at most `1` in size, so the error is at most
`(π/180)³/3!`. *Predict* how many decimals of the estimate that bound guarantees.

```scala mdoc:passthrough
lesson.show("U := taylor(sin(x), x, pi/4, 2)", "U", "x := 46*pi/180", "U", "sin(x)", "unset x",
            "(pi/180)^3/6", "(pi/180)^3/6 < 10^(-6)")
```

The estimate `0.71934` agrees with `sin 46°` in every decimal shown, and the bound, below
`10⁻⁶`, guarantees six.

The bound also chooses `n`. CLP-1's Example 3.4.36 bounds the error of the Maclaurin polynomial
of `eˣ` at `x = 1` by `3/(n + 1)!`, since `eᶜ < 3` there. *Predict* the first order whose bound
is below `10⁻⁶`:

```scala mdoc:passthrough
lesson.show("tabulate(3/fact(n + 1), n, 1, 10)", "E9 := maclaurin(exp(x), x, 9)", "x := 1", "E9",
            "exp(x) - E9", "unset x")
```

The ninth entry, `1/1209600`, is the first below `10⁻⁶`, so `T₉(1) = 98641/36288` gives `e` to
six decimals, and the actual error, `3.0 · 10⁻⁷`, agrees.

**Your turn.**

1. *By hand, then check.* Estimate `∛8.1` by the linear approximation about `8`, and bound the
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
`1/28800 ≈ 3.5 · 10⁻⁵`. The second derivative of `x^(1/3)` is `-(2/9)x^(-5/3)`, at most
`(2/9)·8^(-5/3) = 1/144` in size between 8 and 8.1, so the error is at most
`(1/144)·0.1²/2`. The actual error, `-3.0 · 10⁻⁵`, is inside the bound. Unlike a square root, a
cube root has no exact form here, so it comes back in decimals:

```scala mdoc:passthrough
lesson.show("Q1 := taylor(x^(1/3), x, 8, 1)", "Q1", "x := 81/10", "Q1", "x^(1/3)", "x^(1/3) - Q1",
            "unset x", "1/28800")
```

**2.** Order 9, which for `cos x` is the order 8 polynomial: `T₈(2) = -131/315`, with an actual
error of about `-2.7 · 10⁻⁴`. Every derivative of `cos` is at most `1` in size, so the error at
`x = 2` is at most `2ⁿ⁺¹/(n + 1)!`. The eighth entry of the table, `4/2835 ≈ 0.0014`, is too big;
the ninth, `4/14175 ≈ 0.00028`, is enough. The term of order 9 is zero, so `T₉ = T₈`:

```scala mdoc:passthrough
lesson.show("tabulate(2^(n + 1)/fact(n + 1), n, 1, 10)", "C8 := maclaurin(cos(x), x, 8)", "x := 2",
            "C8", "cos(x) - C8", "unset x")
```

**3.** The derivatives of `ln x` grow like factorials, and those of `cos x` do not. The seventh
derivative of `ln x` is `6!/x⁷`, so the error at `x = 2` is `(6!/c⁷)·1⁷/7! = 1/(7c⁷)` for some
`c` between 1 and 2: the factorials cancel, and the bound `1/7` shrinks only like `1/(n + 1)` as
the order grows. For `cos x` the derivatives stay at most 1, and the `(n + 1)!` wins. The actual
error of `ln` is `0.076`:

```scala mdoc:passthrough
lesson.show("L6 := taylor(ln(x), x, 1, 6)", "x := 2", "L6", "ln(x)", "ln(x) - L6", "unset x")
```

</details>

## L'Hôpital's rule

**Read:** CLP-1, [section 3.7](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_4_7.html).
Study it before going on.

**Key idea.**

- If `f(x) → 0` and `g(x) → 0` as `x → a`, the limit of `f/g` is a `0/0` **indeterminate form**
  (CLP-1, Definition 3.7.1). Then `lim f/g = f'(a)/g'(a)` when `g'(a) ≠ 0`, and more generally
  `lim f/g = lim f'/g'` when the second limit exists (Theorem 3.7.2). The same holds for `∞/∞`
  and at `±∞`.
- The other forms are rewritten first: `0·∞` and `∞ - ∞` as a quotient; `1^∞`, `0⁰` and `∞⁰`
  by taking the logarithm, since `f^g = e^(g·ln f)`.
- A second route: replace `f` and `g` by their Taylor polynomials about `a`, and compare the
  lowest powers. It is the tailor's view of the rule.
- `limit` answers some forms exactly and some in decimals, and leaves others as written
  ([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)); the rule and the Taylor route
  check it from a second direction.
- The usual trap: the rule applies only to an indeterminate form. Check the form before
  differentiating, and differentiate the top and the bottom separately, not the quotient.

**Worked example.** CLP-1's Example 3.7.4: `sin x/sin 2x` as `x → 0` is `0/0`. *Predict* the
limit from the slopes at `0`, then compare the rule with `limit`:

```scala mdoc:passthrough
lesson.show("derive(sin(x), x)/derive(sin(2*x), x)", "x := 0", "derive(sin(x), x)/derive(sin(2*x), x)",
            "unset x", "limit(sin(x)/sin(2*x), x, 0)")
```

CLP-1's Example 3.7.6, `sin(x²)/(1 - cos x)`, needs the rule twice. The Taylor route sees it at
once: the top starts with `x²`, the bottom with `x²/2`, so the limit is `2`.

```scala mdoc:passthrough
lesson.show("limit(sin(x^2)/(1 - cos(x)), x, 0)", "maclaurin(sin(x^2), x, 4)",
            "maclaurin(1 - cos(x), x, 4)")
```

A `0⁰` form, CLP-1's Example 3.7.22: `xˣ = e^(x·ln x)`, and `x·ln x` is a `0·∞` form whose
limit at `0⁺` is `0` (Example 3.7.15). So `xˣ → e⁰ = 1`:

```scala mdoc:passthrough
lesson.show("limit(x*ln(x), x, 0, +)", "limit(x^x, x, 0, +)")
```

**Your turn.**

1. *By hand, then check.* Compute the limit of `(1 - cos x)/sin²x` as `x → 0`. (CLP-1, section
   3.7, exercise 11.)
2. *With the tool.* Compute the limit of `(x - x·cos x)/(x - sin x)` as `x → 0` by the Taylor
   route, and check it with `limit`. (CLP-1, section 3.7, exercise 8.)
3. *Explain why.* `limit(ln(x)/x, x, inf)` answers `0`. Why may the rule be applied, and how
   does it reach the same answer? (CLP-1, Example 3.7.11.)

<details markdown="1">
<summary>Solutions</summary>

**1.** The limit is `1/2`. The form is `0/0`; the rule gives `sin x/(2·sin x·cos x)`, which is
`1/(2·cos x)` for `x ≠ 0` and tends to `1/2`:

```scala mdoc:passthrough
lesson.show("limit((1 - cos(x))/sin(x)^2, x, 0)")
```

**2.** The limit is `3`. The top starts with `x³/2` and the bottom with `x³/6`, and their ratio
is `3`. By the rule it takes three rounds of differentiation:

```scala mdoc:passthrough
lesson.show("maclaurin(x - x*cos(x), x, 5)", "maclaurin(x - sin(x), x, 5)",
            "limit((x - x*cos(x))/(x - sin(x)), x, 0)")
```

**3.** The rule applies because both `ln x` and `x` tend to `∞`, an `∞/∞` form. The ratio of the
derivatives is `(1/x)/1 = 1/x`, which tends to `0`, so `ln x` grows more slowly than `x`.
Leonardo writes that ratio unsimplified, `1/x/1`:

```scala mdoc:passthrough
lesson.show("limit(ln(x)/x, x, inf)", "derive(ln(x), x)/derive(x, x)", "limit(1/x, x, inf)")
```

</details>

## Where the habit fails

A table of values is a good way to guess a limit, and CA 01A used it often. It fails when the
interesting behaviour starts late. CLP-1's Example 3.7.16 says that `xⁿ·e^(-x) → 0` as `x → ∞`
for every `n`. *Predict* what a table of `n¹⁰/eⁿ` for `n = 1, …, 10` suggests.

```scala mdoc:passthrough
lesson.show("tabulate(n^10/exp(n), n, 1, 10)")
```

The values climb to almost half a million: the table says "to infinity". Further out, in steps of
ten, the exponential takes over:

```scala mdoc:passthrough
lesson.show("tabulate((10*j)^10/exp(10*j), j, 1, 6)", "limit(x^10/exp(x), x, inf)")
```

The rule, applied ten times, settles it: each round lowers the power of `x` by one and leaves
`eˣ`, until `10!/eˣ → 0`. A table shows where the values are; only an argument, or a limit,
says where they are going.

## Recall

Close this page and write down, without looking:

1. the Taylor polynomial of order `n` of `f` about `a`, and what it shares with `f`;
2. the formula for the error, and how it is used;
3. l'Hôpital's rule, and when it applies;
4. how to handle `0·∞`, `∞ - ∞`, `1^∞`, `0⁰` and `∞⁰`.

<details markdown="1">
<summary>Compare with</summary>

1. `Tₙ(x) = Σ f⁽ᵏ⁾(a)(x - a)ᵏ/k!` for `k = 0, …, n`; it has the same value and the same first `n`
   derivatives as `f` at `a`.
2. `f(x) - Tₙ(x) = f⁽ⁿ⁺¹⁾(c)(x - a)ⁿ⁺¹/(n + 1)!` for some `c` between `a` and `x`. Bound the
   derivative on that interval to bound the error, or to choose `n`.
3. For a `0/0` or `∞/∞` form, `lim f/g = lim f'/g'` when the second limit exists. Check the form
   first.
4. Rewrite `0·∞` and `∞ - ∞` as a quotient; for the powers, take the logarithm, find the limit
   of `g·ln f`, and exponentiate.

</details>

## Mixed practice

1. Compute the limit of `(3ˣ - 1)/x` as `x → 0`. (After CLP-1, Example 3.7.5.)
2. Compute the limit of `(eˣ - 1 - x)/x²` as `x → 0` by the Taylor route.
3. The radius of a sphere is measured with an error of at most 1%. About how large can the
   percentage error of its volume be? (After CLP-1, Example 3.4.26.)
4. Compute the limit of `x^(1/x)` as `x → ∞`, an `∞⁰` form.
5. From [CA 02B](../02b/): compute the limit of `ln(cos x)/x²` as `x → 0`, by the rule and by the
   Taylor route.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The limit is `ln 3 ≈ 1.0986`. The rule gives `3ˣ·ln 3/1` at `0`:

```scala mdoc:passthrough
lesson.show("limit((3^x - 1)/x, x, 0)", "ln(3)")
```

**2.** The limit is `1/2`: the top starts with `x²/2`.

```scala mdoc:passthrough
lesson.show("maclaurin(exp(x) - 1 - x, x, 3)", "limit((exp(x) - 1 - x)/x^2, x, 0)")
```

**3.** About 3%. `ΔV ≈ V'(r)Δr = 4πr²Δr`, so `ΔV/V ≈ 3·Δr/r`. The factor `r·V'/V` is `3`
at every radius, as `simplify` shows with `r` left free:

```scala mdoc:passthrough
lesson.show("V(r) := 4/3*pi*r^3", "derive(V, r)*r/V", "simplify derive(V, r)*r/V")
```

**4.** The limit is `1`. `x^(1/x) = e^(ln(x)/x)`, and `ln(x)/x → 0` by Your turn 3 of the last
cycle, so the limit is `e⁰`:

```scala mdoc:passthrough
lesson.show("limit(x^(1/x), x, inf)")
```

**5.** The limit is `-1/2`. By the rule, the chain rule gives `-tan x/(2x)`, again `0/0`, and
once more `-sec²x/2 → -1/2`. By Taylor, `ln(cos x)` starts with `-x²/2`:

```scala mdoc:passthrough
lesson.show("maclaurin(ln(cos(x)), x, 4)", "limit(ln(cos(x))/x^2, x, 0)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_DIFFTaylor.html) (subsection
3.4.11) and of [section 3.7](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_4_7.html)
(subsection 3.7.4). APEX's exercises 5 to 20 of
[section 9.7](https://opentext.uleth.ca/apex-calculus/sec_taylor_poly.html) give more Taylor
polynomials to check.

## Next

[CA 03C](../03c/) uses the first and second derivatives to find where a function is largest and
smallest, and to sketch its graph.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples 3.4.2,
3.4.4, 3.4.7, 3.4.12, 3.4.13, 3.4.14, 3.4.26, 3.4.34, 3.4.36, 3.7.4, 3.7.5, 3.7.6, 3.7.11, 3.7.15,
3.7.16 and 3.7.22, and exercises 8 and 11 of section 3.7. Two exercises take their data from
Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)), Examples 9.7.9 and
9.7.15. **Changes:** the computations are done with Leonardo, and each limit is checked by a
second route; Example 3.7.5 is taken with `q = 3`; Example 3.4.26 is asked with a 1% error; and
the prose is this course's own. No passage of either book is reproduced. The warm-up, "Your
turn" 1 of the first two cycles, and mixed practice 4 and 5 are the course's own. The picture is
the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
