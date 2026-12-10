---
title: "CA 08A - Power series"
permalink: /ca/08a/
nav_order: 25
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 08A - Power series

**Goal:** find the radius and the interval of convergence of a power series, and build new power
series from the geometric series by substitution, differentiation and integration.

**Before you start**

- **Prerequisites:** [CA 07C](../07c/) (the ratio test and the alternating series test),
  [CA 07A](../07a/) (the geometric series) and [CA 03C](../03c/) (Taylor polynomials with
  `maclaurin` and `taylor`).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 3.5, Power Series](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-7.html),
  subsections 3.5.1 and 3.5.2.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [section 9.6, Power Series](https://opentext.uleth.ca/apex-calculus/sec_power_series.html).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:** [`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits) at
`inf` for the ratio of coefficients,
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded)
and [`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms)
for partial sums, [`fact`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#special-functions)
for factorials, and
[`maclaurin` and `taylor`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#series-expansions)
to check a series built by hand.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Does `∑ n/2ⁿ` (from `n = 1`) converge?
2. What is the sum of the geometric series `∑ (2/3)ⁿ`, from `n = 0`?
3. Write the Maclaurin polynomial of degree 3 of `1/(1 - x)`.

<details markdown="1">
<summary>Answers</summary>

1. Yes, by the ratio test: the ratio of consecutive terms is `(n + 1)/(2n)`, which tends to
   `1/2 < 1` (CA 07C).
2. `3`: a geometric series with ratio `r = 2/3` sums to `1/(1 - r)` (CA 07A).
3. `1 + x + x² + x³`: every derivative of `1/(1 - x)` at `0` is `n!`, so every coefficient is `1`
   (CA 03C).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

A power series is a polynomial that never stops: `A₀ + A₁(x - c) + A₂(x - c)² + …`. For each
number you put in for `x` it becomes an ordinary series of numbers, which converges or not. The
question of this lesson is *for which `x`*. The answer always has the same shape, and it is the
reason power series are the working tool of the next lesson: they let a computer turn `eˣ`,
`ln(1 + x)` or `arctan x` into sums it can add.

Think of the series as a dog tied to a post at its centre `c` by a leash of length `R`. The dog
fetches anything closer to the post than `R` (the series converges) and nothing farther away (it
diverges). At the very end of the leash, at `c - R` and at `c + R`, it depends on the dog: each
end has to be checked on its own.

![Two panels. Left: a dog is tied to a post labelled c, with a dashed arc on the ground showing how far the leash reaches, from c minus R to c plus R; the dog holds a ball inside the arc, another ball lies out of reach, and the owner says that the dog fetches anything closer to c than R and never anything farther. Right: a second ball lies exactly at c plus R; the dog strains at the end of its leash, nose touching the ball, and the owner says that right at the end of the leash it depends on the dog, so each end is checked by hand.](CA%20-%2008A%20-%20Comic.svg)

The lesson has two cycles: **the radius and the interval of convergence**, then **working with
power series**, which builds new series from the geometric one.

## The radius and the interval of convergence

**Read:** CLP-2,
[subsection 3.5.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-7.html).
Study it before going on.

**Key idea.**

- A power series `∑ Aₙ(x - c)ⁿ` has a **radius of convergence** `R`, which may be `0`, a positive
  number or `∞`: it converges for `|x - c| < R` and diverges for `|x - c| > R` (CLP-2,
  Theorem 3.5.9).
- When `L = lim |Aₙ₊₁/Aₙ|` exists, `R = 1/L`, read as `R = ∞` when `L = 0` and `R = 0` when
  `L = ∞` (Equation 3.5.2). This is the ratio test applied to the series.
- The **interval of convergence** is the set of `x` where the series converges: the open
  interval `(c - R, c + R)` plus whichever endpoints converge. The ratio test says nothing at
  `|x - c| = R`; the endpoints need the tests of CA 07B and 07C.
- In Leonardo, `limit` takes a ratio of powers such as `2ⁿ⁺¹/2ⁿ` as typed, but leaves
  `(n + 1)!/n!` unevaluated: cancel the factorials by hand, then let `limit` find what is left.
- The usual trap: the ratio is `Aₙ₊₁/Aₙ`, of the coefficients, and its limit is `1/R`, not `R`.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-2's Examples 3.5.5 and 3.5.6 are the two extremes. For `∑ xⁿ/n!` the ratio of coefficients
is `n!/(n + 1)! = 1/(n + 1)`; for `∑ n! xⁿ` it is `(n + 1)!/n! = n + 1`. *Predict* both radii
before you open the block.

```scala mdoc:passthrough
lesson.show("limit(1/(n + 1), n, inf)", "limit(n + 1, n, inf)")
```

The first limit is `0`, so `∑ xⁿ/n!` has `R = ∞` and converges for every `x`; the second is
`∞`, so `∑ n! xⁿ` has `R = 0` and converges only at `x = 0`. The partial sums show both. At
`x = 1` the partial sums of the first series settle on `e`. A definition with a parameter list,
`E(x, N)`, names the partial sum, and `E(1, N)` reads it at `x = 1`:

```scala mdoc:passthrough
lesson.show("E(x, N) := sum(x^k/fact(k), k, 0, N)", "tabulate(E(1, N), N, 0, 8)", "exp(1)")
```

The second series diverges even at `x = 1/10`, close to its centre. Its terms `n!/10ⁿ`, at
`n = 10, 20, 30, 40`, start tiny and then grow without bound, so they cannot tend to `0`:

```scala mdoc:passthrough
lesson.show("tabulate(fact(10*j)/10^(10*j), j, 1, 4)")
```

The endpoints, from CLP-2's Example 3.5.11: `∑ xⁿ/n` and `∑ xⁿ/n²` both have `R = 1`, since
`n/(n + 1)` and `n²/(n + 1)²` tend to `1`. At `x = 1` the first is the harmonic series, which
diverges; at `x = -1` it is the alternating harmonic series, which converges to `-ln 2`. The
second converges at both ends, because `∑ 1/n²` does. *Predict* which rows below settle. Each row
adds `10`, `100` and `1000` terms (`sum` adds at most 1000):

```scala mdoc:passthrough
lesson.show("tabulate(sum(1/k, k, 1, 10^j), j, 1, 3)", "tabulate(sum((-1)^k/k, k, 1, 10^j), j, 1, 3)",
            "ln(2)", "tabulate(sum(1/k^2, k, 1, 10^j), j, 1, 3)")
```

The alternating row closes in on `-0.69315` and the last row on `π²/6 ≈ 1.64493`. The harmonic
row keeps growing, but only by about `2.3` for each tenfold increase in terms: a table of partial
sums suggests divergence, and the integral test of CA 07B proves it. So the interval of
convergence is `[-1, 1)` for `∑ xⁿ/n`, and `[-1, 1]` for `∑ xⁿ/n²`.

**Your turn.**

1. *By hand, then check.* Find the radius of convergence of `∑ (-1)ᵏ 2ᵏ⁺¹ xᵏ`, from `k = 0`, and
   the function it sums to. Check the function with `maclaurin`. (CLP-2, section 3.5,
   exercise 5.)
2. *With the tool.* Find the radius and the interval of convergence of
   `∑ (-1)ⁿ/(n + 1) · ((x + 1)/3)ⁿ`, from `n = 0`. (CLP-2, section 3.5, exercise 9.) The link
   below opens the REPL with the general term defined as `T(x, k)`, in the summation index `k`;
   add the terms at an endpoint with `sum(T(2, k), k, 0, …)`.
3. *Explain why.* A power series centred at `c = 5` converges at `x = -1` and diverges at
   `x = 11`. What is its radius of convergence? (CLP-2, section 3.5, exercise 4.)

```scala mdoc:passthrough
lesson.prepare("T(x, k) := (-1)^k/(k + 1)*((x + 1)/3)^k")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The radius is `1/2`, and the series sums to `2/(1 + 2x)`. The ratio of coefficients is
`2ᵏ⁺²/2ᵏ⁺¹ = 2` in absolute value, so `L = 2` and `R = 1/2`. Writing the series as
`2 ∑ (-2x)ᵏ` shows a geometric series with ratio `-2x`, which sums to `2/(1 + 2x)` when
`|2x| < 1`, the same condition. Its Maclaurin polynomial gives back the coefficients `2, -4, 8, …`:

```scala mdoc:passthrough
lesson.show("maclaurin(2/(1 + 2*x), x, 5)")
```

**2.** The radius is `3`, and the interval of convergence is `(-4, 2]`. The coefficient of
`(x + 1)ⁿ` is `(-1)ⁿ/((n + 1)3ⁿ)`; cancelling the powers of `3` by hand leaves the ratio
`(n + 1)/(3(n + 2))`, whose limit is `1/3`. The centre is `-1`, so the endpoints are `-4` and
`2`. At `x = 2` the series is the alternating harmonic series, `∑ (-1)ⁿ/(n + 1)`, which
converges (to `ln 2`); at `x = -4` it is the harmonic series `∑ 1/(n + 1)`, which diverges:

```scala mdoc:passthrough
lesson.show("limit((n + 1)/(3*(n + 2)), n, inf)", "tabulate(sum(T(2, k), k, 0, 10^j), j, 1, 2)",
            "ln(2)", "tabulate(sum(T(-4, k), k, 0, 10^j), j, 1, 2)")
```

**3.** `R = 6`. The series converges at `x = -1`, at distance `6` from the centre, so `R ≥ 6`:
at a distance greater than `R` it would diverge. It diverges at `x = 11`, also at distance `6`,
so `R ≤ 6`: at a distance less than `R` it would converge. Both endpoints of the interval are
then known: it is `[-1, 11)`.

</details>

## Working with power series

**Read:** CLP-2,
[subsection 3.5.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-7.html).
Study it before going on.

**Key idea.**

- Inside the radius, power series can be added, multiplied by constants and by powers of
  `(x - c)`, **differentiated and integrated term by term** (CLP-2, Theorem 3.5.13).
  Differentiating and integrating keep the radius, but may change what happens at the
  endpoints.
- **Substitution:** replacing `x` by `K·xᵏ` in a known series gives the series of the new function,
  with radius `(R/|K|)^(1/k)` (Theorem 3.5.18).
- Almost everything starts from the geometric series, `1/(1 - x) = ∑ xⁿ` for `|x| < 1`:
  `ln(1 + x)` and `arctan x` come from it by integrating.
- `maclaurin` and `taylor` give the polynomial of degree `n` of a function's series, so they
  check a series built by hand. `derive` and `integral` of a `maclaurin` call work on its
  polynomial.
- The usual trap: an integrated series has a constant of integration. Fix it by evaluating both
  sides at the centre.

**Worked example.** CLP-2's Example 3.5.16: `x/(2 + x²) = (x/2) · 1/(1 + x²/2)`. Substituting
`-x²/2` into the geometric series gives `∑ (-1)ⁿ x²ⁿ⁺¹/2ⁿ⁺¹`, valid for `x²/2 < 1`, that is
`|x| < √2`. *Predict* the first three nonzero terms, then compare:

```scala mdoc:passthrough
lesson.show("maclaurin(x/(2 + x^2), x, 9)")
```

Inside the radius the partial sums approach the function; outside they run away from it. With 31
terms, `S(x)`, against the function `f(x)`, at `x = 1` and at `x = 2`:

```scala mdoc:passthrough
lesson.show("S(x) := sum((-1)^k*x^(2*k + 1)/2^(k + 1), k, 0, 30)", "f(x) := x/(2 + x^2)",
            "S(1)", "f(1)", "S(2)", "f(2)")
```

At `x = 1` the sum is `1/3` to nine decimal places; at `x = 2` it is over seven hundred million,
for a function whose value is still `1/3`.

Term by term, CLP-2's Examples 3.5.19 and 3.5.21. Differentiating the geometric series gives
the series of `1/(1 - x)²`; integrating the series of `1/(1 + x²)` gives that of `arctan x`, with
constant `0` because `arctan 0 = 0`. `derive` and `integral` compute the polynomial of the
`maclaurin` call first, then work on it. *Predict* the coefficients of `1/(1 - x)²` first:

```scala mdoc:passthrough
lesson.show("derive(maclaurin(1/(1 - x), x, 6), x)", "maclaurin(1/(1 - x)^2, x, 5)")
```

```scala mdoc:passthrough
lesson.show("simplify integral(maclaurin(1/(1 + x^2), x, 8), x)", "maclaurin(atan(x), x, 9)")
```

The two sides agree term by term. The radius stays `1` in both, but the endpoints change: the
series of `1/(1 + x²)` diverges at `x = ±1`, while that of `arctan x` converges at both, and at
`x = 1` it gives `π/4` (CLP-2, Example 3.5.21).

**Your turn.**

1. *By hand, then check.* Find the power series of `1/(5 - x)` centred at `c = 3`, with its
   radius and interval of convergence. Check the first terms with `taylor`, and the partial sums
   at `x = 4`. (CLP-2, Example 3.5.17.)
2. *With the tool.* Integrate the series of `1/(1 + x)` term by term to get the series of
   `ln(1 + x)`, check it with `maclaurin`, and add 31 terms of it at `x = 1/2`. (CLP-2,
   Example 3.5.20.) The link below opens the REPL with the polynomial of degree 6 of `1/(1 + x)`
   stored as `F`.
3. *Explain why.* Differentiating `∑ xⁿ/n` (interval `[-1, 1)`) gives `∑ xⁿ⁻¹`, whose interval is
   `(-1, 1)`. The radius did not change; why did the endpoint `x = -1` drop out?

```scala mdoc:passthrough
lesson.prepare("F := maclaurin(1/(1 + x), x, 6)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The series is `∑ (x - 3)ⁿ/2ⁿ⁺¹`, with radius `2` and interval `(1, 5)`. Write
`5 - x = 2 - (x - 3)`, so that `1/(5 - x) = (1/2) · 1/(1 - (x - 3)/2)`, a geometric series with
ratio `(x - 3)/2`. It converges when `|x - 3| < 2`; at both endpoints the ratio is `±1` and the
terms do not tend to `0`. At `x = 4` the partial sums approach `1/(5 - 4) = 1`:

```scala mdoc:passthrough
lesson.show("taylor(1/(5 - x), x, 3, 4)", "g(x, N) := sum((x - 3)^k/2^(k + 1), k, 0, N)",
            "tabulate(g(4, N), N, 0, 6)")
```

**2.** The series is `ln(1 + x) = x - x²/2 + x³/3 - … = ∑ (-1)ⁿ xⁿ⁺¹/(n + 1)`. The constant of
integration is `0`, since both sides vanish at `x = 0`. Thirty-one terms at `x = 1/2` agree with
`ln(3/2)` to every digit shown:

```scala mdoc:passthrough
lesson.show("simplify integral(F, x)", "maclaurin(ln(1 + x), x, 7)",
            "L(x) := sum((-1)^k*x^(k + 1)/(k + 1), k, 0, 30)", "L(1/2)", "ln(3/2)")
```

**3.** Because a radius is a statement about the open interval only. At `x = -1`, `∑ xⁿ/n` is
the alternating harmonic series, which converges; its derivative there is `∑ (-1)ⁿ⁻¹`, whose
terms are `±1` and never tend to `0`. Its partial sums just alternate between `1` and `0`:

```scala mdoc:passthrough
lesson.show("tabulate(sum((-1)^(k - 1), k, 1, N), N, 1, 8)")
```

</details>

## Where the habit fails

The habit: a function defined and smooth on the whole real line has a series that converges on
the whole real line. `1/(1 + x²)` is as smooth as a function can be, yet its series
`1 - x² + x⁴ - …` has radius `1`, the same as the geometric series it comes from. At `x = 1/2`
the polynomials close in on `4/5`; at `x = 2`, where the function is `1/5`, the polynomial of
degree 8 gives `205` and that of degree 16 much more:

```scala mdoc:passthrough
lesson.show("x := 1/2", "maclaurin(1/(1 + x^2), x, 16)", "1/(1 + x^2)", "unset x", "x := 2",
            "maclaurin(1/(1 + x^2), x, 8)", "maclaurin(1/(1 + x^2), x, 16)", "1/(1 + x^2)", "unset x")
```

Nothing on the real line explains the radius. The obstruction sits off it: `1 + x²` vanishes at
the complex numbers `x = ±i`, at distance `1` from the centre, and the leash of a power series
reaches only as far as the nearest such point.

## Recall

Close this page and write down, without looking:

1. what the radius of convergence is, and how the coefficients give it;
2. what the interval of convergence adds to the radius, and how it is found;
3. which operations on a power series keep its radius, and what they may change.

<details markdown="1">
<summary>Compare with</summary>

1. The `R` such that the series converges for `|x - c| < R` and diverges for `|x - c| > R`. When
   `lim |Aₙ₊₁/Aₙ| = L` exists, `R = 1/L`, with `R = ∞` for `L = 0` and `R = 0` for `L = ∞`.
2. The behaviour at the two endpoints `c ± R`, where the ratio test is silent. Each endpoint
   gives a series of numbers, tested on its own: divergence test, comparison, alternating series
   or integral test.
3. Adding, multiplying by constants or powers of `(x - c)`, differentiating and integrating term by
   term all keep the radius. Differentiation and integration may change the endpoints, and
   substituting `K·xᵏ` changes the radius to `(R/|K|)^(1/k)`.

</details>

## Mixed practice

1. Find the radius and the interval of convergence of `∑ n xⁿ/3ⁿ`. (APEX, section 9.6,
   exercise 18.)
2. Find a power series for `x³/(1 - x)`, and its radius. (CLP-2, section 3.5, exercise 16.)
3. Find the Maclaurin series of `1/(1 + x³)`, integrate it from `0` to `1/2` term by term with four
   terms, and compare with the definite integral of [CA 04B](../04b/). How large can the error be?
4. Find the radius and the interval of convergence of `∑ 2ⁿ(x - 3)ⁿ`, and the function it sums to.
   (APEX, Example 9.6.6.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The radius is `3` and the interval is `(-3, 3)`. The ratio of coefficients is
`(n + 1)3ⁿ/(n·3ⁿ⁺¹) = (n + 1)/(3n)`, whose limit is `1/3`. At `x = ±3` the terms are `n·(±1)ⁿ`,
which do not tend to `0`, so both endpoints diverge:

```scala mdoc:passthrough
lesson.show("limit((n + 1)/(3*n), n, inf)")
```

**2.** `x³/(1 - x) = x³ ∑ xⁿ = ∑ xⁿ⁺³`, with radius `1`: multiplying by `x³` keeps the radius of
the geometric series.

```scala mdoc:passthrough
lesson.show("maclaurin(x^3/(1 - x), x, 8)")
```

**3.** The series is `∑ (-1)ⁿ x³ⁿ`, for `|x| < 1`, and its integral from `0` to `1/2` is
`∑ (-1)ⁿ (1/2)³ⁿ⁺¹/(3n + 1)`. Four terms give `34793/71680 ≈ 0.48539`, and the definite integral
gives `0.4854`. The series is alternating with decreasing terms, so the error is less than the first
term left out, `(1/2)¹³/13 ≈ 9.4 × 10⁻⁶`:

```scala mdoc:passthrough
lesson.show("maclaurin(1/(1 + x^3), x, 9)", "sum((-1)^k*(1/2)^(3*k + 1)/(3*k + 1), k, 0, 3)",
            "integral(1/(1 + x^3), x, 0, 1/2)")
```

**4.** The radius is `1/2`, the interval is `(5/2, 7/2)`, and the sum is `1/(1 - 2(x - 3)) =
1/(7 - 2x)`. The series is geometric with ratio `2(x - 3)`, so it converges exactly when
`|x - 3| < 1/2`; at both endpoints the terms are `(±1)ⁿ` and do not tend to `0`. At `x = 13/4`
the ratio is `1/2` and the sum is `2`:

```scala mdoc:passthrough
lesson.show("M(x) := sum(2^k*(x - 3)^k, k, 0, 30)", "M(13/4)", "1/(7 - 2*(13/4))")
```

</details>

## More practice

CLP-2's exercises at the end of
[section 3.5](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-7.html) (subsection
3.5.3): the Stage 2 exercises, 5 to 17, and then Stage 3, 18 to 27. APEX's exercises 9 to 30 at
the end of
[section 9.6](https://opentext.uleth.ca/apex-calculus/sec_power_series.html).

## Next

[CA 08B](../08b/) turns the question around: given a function, which power series is its own? The
answer is the Taylor series, the Taylor polynomials of CA 03C continued forever.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus* (University of
British Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)),
section 3.5: Equation 3.5.2, Theorems 3.5.9, 3.5.13 and 3.5.18, Examples 3.5.5, 3.5.6, 3.5.11,
3.5.16, 3.5.17, 3.5.19, 3.5.20 and 3.5.21, and exercises 4, 5, 9 and 16 of section 3.5. Mixed
practice 1 and 4 take their series from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)), section 9.6.
**Changes:** the radii are found by `limit` after cancelling the ratio by hand, the partial sums
and the series are computed with Leonardo, exercise 5 is checked with `maclaurin`, and the prose
is this course's own; no passage of either book is reproduced. The warm-up, the explanation of
exercise 3 of the second cycle, "Where the habit fails" and mixed practice 3 are the course's own.
The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1). This lesson is
shared under CC BY-NC-SA 4.0.

*Checked against Leonardo 3.9.0.*
