---
title: "CA 07B - Convergence tests"
permalink: /ca/07b/
nav_order: 17
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 07B - Convergence tests

**Goal:** decide whether a series converges with the divergence, integral, comparison,
alternating-series and ratio tests, compute the limit each test needs, and bound how far a
partial sum is from the sum.

**Before you start**

- **Prerequisites:** [CA 07A](../07a/) (partial sums, geometric series) and [CA 06C](../06c/)
  (improper integrals, for the integral test).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 3.3, Convergence Tests](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html),
  subsections 3.3.1 to 3.3.6, and
  [section 3.4, Absolute and Conditional Convergence](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-6.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [9.3, Integral and Comparison Tests](https://opentext.uleth.ca/apex-calculus/sec_int_comp_tests.html),
  [9.4, Ratio and Root Tests](https://opentext.uleth.ca/apex-calculus/sec_ratio_root_tests.html),
  and [9.5, Alternating Series and Absolute Convergence](https://opentext.uleth.ca/apex-calculus/sec_alt_series.html);
  the divergence test is APEX's nth-term test, at the end of
  [9.2](https://opentext.uleth.ca/apex-calculus/sec_series.html).
- **Time:** three sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:** [`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits) at
`inf` for the limit each test needs;
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded)
for a partial sum to hold against the sum;
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration) for
the integral test; and
[`fact`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#special-functions), the
factorial `n!`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Find `Σₙ₌₀^∞ (2/3)ⁿ`.
2. Write the partial sum `S_N` of `Σₙ₌₁^∞ 1/(n(n + 1))`.
3. Does `∫₁^∞ dx/x³` converge? If so, to what?

<details markdown="1">
<summary>Answers</summary>

1. `3`: the first term is `1` and the ratio `2/3`, so the sum is `1/(1 - 2/3)` (CA 07A).
2. `S_N = 1 - 1/(N + 1)`: each term is `1/n - 1/(n + 1)`, and the sum telescopes (CA 07A).
3. Yes, to `1/2`: an antiderivative is `-1/(2x²)`, which tends to `0` at infinity and is `-1/2`
   at `x = 1` (CA 06C).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Most series have no formula for their partial sums, so the method of [CA 07A](../07a/), finding
`S_N` and its limit, rarely applies. The convergence tests answer a smaller question: does the
series converge at all? Each test compares the series with something already understood: an
integral, a geometric series, a `p`-series. When the answer is yes, a partial sum computed
numerically approximates the sum, and two of the tests also say how close it is. Leonardo fits
this division of labour: it computes partial sums and the limits the tests need, not the sum of
an infinite series.

The walk of CA 07A goes on. A convergence test is a way to know that a walker stops somewhere
without following him to the spot. If every step he takes is shorter than the matching step of a
walker known to stop at a wall, he cannot get past the wall either: that is the comparison test.
And a walker who steps forward, then back, then forward, each step shorter than the last, keeps
overshooting and undershooting one point, ever more closely: that is the alternating series test.

![Two panels. Left: a man walks towards a wall with a small dog on a leash; the dog says that every step of his is shorter than the man's, and the man says that he stops at the wall, so the dog will too. Right: a walker steps forward and back around a flag, each step shorter than the last, and says that she keeps overshooting, but by less every time. Caption: a test knows that the walk ends without following it to the end.](CA%20-%2007B%20-%20Comic.svg)

The lesson has three cycles: **the divergence and integral tests**, **comparison and limit
comparison**, and **alternating series, absolute convergence and the ratio test**. A last
section adds up the same numbers in a different order, and gets a different sum.

## The divergence and integral tests

**Read:** CLP-2,
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html),
subsections 3.3.1 and 3.3.2. Study them before going on.

**Key idea.**

- **Divergence test:** if the terms `aₙ` do not tend to `0`, the series diverges (CLP-2,
  Theorem 3.3.1). It can never prove convergence (Warning 3.3.3).
- **Integral test:** if `f` is positive and decreasing, and `f(n) = aₙ`, then `Σ aₙ` and
  `∫₁^∞ f(x) dx` converge or diverge together (Theorem 3.3.5). When they converge, the error of
  the partial sum is bounded: `0 ≤ S - S_N ≤ ∫_N^∞ f(x) dx`.
- **The `p`-test:** `Σ 1/nᵖ` converges exactly when `p > 1` (Example 3.3.6).
- In Leonardo, `integral` takes an `inf` bound, as in [CA 06C](../06c/); where it stays
  unevaluated, take the antiderivative and its `limit` at the infinite end.
- The usual trap: the integral's value is not the sum of the series; the test only says that
  both are finite.

**Worked example.** First switch on exact arithmetic, so that a fraction you type stays a
fraction ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the
display that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-2, Example 3.3.2, takes `Σ n/(n + 1)`. *Predict* what the divergence test says.

```scala mdoc:passthrough
lesson.show("limit(n/(n + 1), n, inf)", "sum(n/(n + 1), n, 1, 100)")
```

The terms tend to `1`, not `0`, so the series diverges: after 100 terms the walk has gone about
96 steps of nearly unit length. The harmonic series is the case the divergence test cannot
settle (Warning 3.3.3). Its terms `1/n` do tend to `0`, and the integral test decides it, because
the antiderivative of `1/x` grows without bound:

```scala mdoc:passthrough
lesson.show("integral(1/x, x)", "limit(ln(x), x, inf)", "integral(1/x, x, 1, inf)")
```

So `∫₁^∞ dx/x` diverges, and with it `Σ 1/n`: the slow growth of `harmonic(N)` in CA 07A was
divergence after all. For `p = 2` the integral is finite. *Predict* the bound that
Theorem 3.3.5 gives for the error of `S_10`, then compare it with the true error, which needs
the sum `π²/6` (CLP-2's optional subsection 3.3.9 tells its story):

```scala mdoc:passthrough
lesson.show("integral(1/x^2, x, 1, inf)", "integral(1/x^2, x, 10, inf)", "sum(1/k^2, k, 1, 10)",
            "pi^2/6 - sum(1/k^2, k, 1, 10)", "pi^2/6 - sum(1/k^2, k, 1, 10) < 1/10",
            "pi^2/6 - sum(1/k^2, k, 1, 10) > 1/11")
```

`∫₁^∞ dx/x² = 1` is finite, so `Σ 1/n²` converges. Its error after ten terms is at most
`∫₁₀^∞ dx/x² = 1/10`. Leonardo keeps the true error exact, `π²/6` minus a fraction, and the two
comparisons place it between `1/11` and `1/10`: the bound is close.

**Your turn.**

1. *By hand, then check.* Does `Σₙ₌₂^∞ n²/(3n² + √n)` converge? (CLP-2, section 3.3,
   exercise 16.)
2. *With the tool.* For `p = 1` and `p = 2`, does `Σₙ₌₂^∞ 1/(n·(ln n)ᵖ)` converge? (CLP-2,
   Example 3.3.7.)
3. *Explain why.* How many terms of `Σ 1/n²` does the integral test's bound ask for to get the
   sum within `10⁻³`? Is the bound wasteful?

```scala mdoc:passthrough
lesson.prepare("a := n^2/(3*n^2 + n^(1/2))")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** No, it diverges by the divergence test: dividing by `n²`, the terms tend to `1/3`, not
`0`:

```scala mdoc:passthrough
lesson.show("limit(a, n, inf)")
```

**2.** It diverges for `p = 1` and converges for `p = 2`. For `p = 1`, Leonardo finds the
antiderivative `ln(ln(x))`, which grows without bound. For `p = 2` it finds `-1/ln(x)`, the
substitution `u = ln(x)`, `du = dx/x` done for you: `∫ du/u² = -1/u`. Differentiating checks it,
in an unsimplified form that is `1/(x·ln(x)²)`, and its limit at infinity is `0`, so
`∫₂^∞ dx/(x·ln(x)²) = 1/ln(2)` is finite:

```scala mdoc:passthrough
lesson.show("integral(1/(x*ln(x)), x)", "limit(ln(ln(x)), x, inf)", "integral(1/(x*ln(x)^2), x)",
            "derive(-1/ln(x), x)", "limit(-1/ln(x), x, inf)")
```

**3.** A thousand terms: the bound `∫_N^∞ dx/x² = 1/N` is below `10⁻³` from `N = 1000` on. The
bound is not wasteful. Comparing the same areas from the other side gives
`S - S_N ≥ ∫_{N+1}^∞ dx/x² = 1/(N + 1)`, so the true error is squeezed between `1/1001` and
`1/1000`, as Leonardo confirms. `Σ 1/n²` converges, but slowly:

```scala mdoc:passthrough
lesson.show("pi^2/6 - sum(1/k^2, k, 1, 1000) > 1/1001", "pi^2/6 - sum(1/k^2, k, 1, 1000) < 1/1000")
```

</details>

## Comparison and limit comparison

**Read:** CLP-2,
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html), subsection
3.3.3. Study it before going on.

**Key idea.**

- **Comparison test:** if `0 ≤ aₙ ≤ cₙ` and `Σ cₙ` converges, so does `Σ aₙ`; if `aₙ ≥ dₙ ≥ 0`
  and `Σ dₙ` diverges, so does `Σ aₙ` (CLP-2, Theorem 3.3.8).
- **Limit comparison:** if `aₙ, bₙ > 0` and `aₙ/bₙ → L` with `0 < L < ∞`, the two series converge
  or diverge together (Theorem 3.3.11).
- To choose `bₙ`, keep the dominant power of `n` in the numerator and in the denominator. That
  usually gives a `p`-series or a geometric series.
- The usual trap: a bound in the wrong direction proves nothing. Being smaller than a divergent
  series, or larger than a convergent one, settles nothing.

**Worked example.** CLP-2, Example 3.3.9, compares `Σ 1/(n² + 2n + 3)` with `Σ 1/n²`: the
denominator is larger, so each term is smaller, and the series converges. *Predict* how its
partial sum of 1000 terms compares with `π²/6 ≈ 1.645`, and the limit of the quotient of the
terms.

```scala mdoc:passthrough
lesson.show("sum(1/(n^2 + 2*n + 3), n, 1, 1000)", "limit((1/(n^2 + 2*n + 3))/(1/n^2), n, inf)")
```

The partial sum stays well below the bound, and the quotient tends to `1`, so limit comparison
agrees. Limit comparison earns its keep when a direct bound is awkward. Example 3.3.12 takes
`Σ √(n + 1)/(n² - 2n + 3)`. The dominant powers give `√n/n² = 1/n^(3/2)`. *Predict* the limit
of the quotient.

```scala mdoc:passthrough
lesson.show("limit(((n + 1)^(1/2)/(n^2 - 2*n + 3))/(1/n^(3/2)), n, inf)")
```

The limit is `1`, and `Σ 1/n^(3/2)` converges by the `p`-test, so the series converges.
Example 3.3.13 reaches the same answer with a direct bound, valid only from `n = 4`, and more
work.

**Your turn.**

1. *By hand, then check.* Does `Σₙ₌₁^∞ 1/(3ⁿ + n²)` converge? (APEX, Example 9.3.7.)
2. *With the tool.* Does `Σₙ₌₁^∞ (n² + 1)/(2n⁴ + n)` converge? (CLP-2, section 3.3, exercise
   27.)
3. *Explain why.* `1/(n + ln n) ≤ 1/n`, and `Σ 1/n` diverges. Why does that settle nothing, and
   what does settle `Σ 1/(n + ln n)`? (APEX, Example 9.3.10.)

```scala mdoc:passthrough
lesson.prepare("a := (n^2 + 1)/(2*n^4 + n)", "b := 1/(n + ln(n))")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** Yes. `3ⁿ + n² > 3ⁿ`, so each term is below `(1/3)ⁿ`, and `Σₙ₌₁ (1/3)ⁿ` is geometric with
sum `(1/3)/(1 - 1/3) = 1/2`. The partial sum of 30 terms stays below that bound:

```scala mdoc:passthrough
lesson.show("sum(1/(3^k + k^2), k, 1, 30)")
```

**2.** Yes. The dominant powers give `n²/(2n⁴)`, so compare with `1/n²`. The quotient tends to
`1/2`, which is neither `0` nor infinite, and `Σ 1/n²` converges:

```scala mdoc:passthrough
lesson.show("limit(a/(1/n^2), n, inf)")
```

**3.** Being smaller than a divergent series proves nothing: the bound is in the wrong
direction. Limit comparison with `1/n` settles it. The quotient `n/(n + ln n)` tends to `1`,
because `ln n` grows more slowly than `n`, so `Σ 1/(n + ln n)` diverges with the harmonic
series. (For `Σ 1/(n - ln n)`, APEX's Example 9.3.8, the direct bound works: its terms are
larger than `1/n`.)

```scala mdoc:passthrough
lesson.show("limit(b/(1/n), n, inf)")
```

</details>

## Alternating series, absolute convergence and the ratio test

**Read:** CLP-2,
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html), subsections
3.3.4 to 3.3.6, and
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-6.html), subsection
3.4.1. Study them before going on.

**Key idea.**

- **Alternating series test:** if `Aₙ ≥ 0` decreases to `0`, then `Σ (-1)ⁿ⁻¹Aₙ` converges, and
  `S - S_N` lies between `0` and the first term left out (CLP-2, Theorem 3.3.14).
- **Absolute convergence:** if `Σ |aₙ|` converges, so does `Σ aₙ` (Theorem 3.4.2). A series that
  converges while `Σ |aₙ|` diverges converges **conditionally** (Definition 3.4.1).
- **Ratio test:** if `|aₙ₊₁/aₙ| → L`, the series converges for `L < 1` and diverges for `L > 1`
  (Theorem 3.3.18). For `L = 1` it says nothing (Warning 3.3.19).
- In Leonardo, `limit` leaves a quotient of factorials unevaluated: cancel by hand first, then
  take the limit of what remains.
- The usual trap: reading `L = 1` as convergence, or as divergence.

**Worked example.** The alternating harmonic series `1 - 1/2 + 1/3 - …` (CLP-2, Example
3.3.15) has partial sums that go up and down. Its sum is `ln 2`, which CLP-2 proves in Example
3.5.20. *Predict* how far `S_1000` can be from `ln 2`.

```scala mdoc:passthrough
lesson.show("tabulate(sum((-1)^(k - 1)/k, k, 1, N), N, 1, 8)", "sum((-1)^(k - 1)/k, k, 1, 1000)",
            "ln(2)")
```

Each partial sum overshoots or undershoots the last. The error after 1000 terms is at most the
first term left out, `1/1001`; in fact it is about half of that. Example 3.3.16 sums
`Σₙ₌₀^∞ (-1)ⁿ/n! = 1/e`, and the bound is far smaller there. The partial sum up to `n = 9` misses
by at most `1/10!`:

```scala mdoc:passthrough
lesson.show("sum((-1)^k/fact(k), k, 0, 9)", "exp(-1)", "sum((-1)^k/fact(k), k, 0, 9) - exp(-1)",
            "1/fact(10)")
```

The error is about `2.5·10⁻⁷`, below `1/10! ≈ 2.8·10⁻⁷`, and its sign is right: the first term
left out is positive, so the sum lies above `S₉`.

The ratio test suits terms built from factorials and powers. APEX, Example 9.4.3, takes
`Σₙ₌₁^∞ n!·n!/(2n)!`. *Predict* what `limit` does with the ratio as typed.

```scala mdoc:passthrough
lesson.show("limit((fact(n + 1)^2/fact(2*n + 2))/(fact(n)^2/fact(2*n)), n, inf)",
            "limit((n + 1)^2/((2*n + 1)*(2*n + 2)), n, inf)", "sum(fact(k)^2/fact(2*k), k, 1, 30)")
```

`limit` declines the quotient of factorials. Cancelled by hand, `(n + 1)! = (n + 1)·n!` and
`(2n + 2)! = (2n + 2)(2n + 1)·(2n)!` leave `(n + 1)²/((2n + 1)(2n + 2))`, whose limit is
`1/4 < 1`. The series converges, and its terms shrink so fast that 30 of them pin the sum down.

**Your turn.**

1. *By hand, then check.* What is the smallest `N` for which the partial sum `S_N` of
   `Σₙ₌₁^∞ (-1)ⁿ/(n·10ⁿ)` is guaranteed within `10⁻⁶` of the sum? The sum is `-ln(11/10)`.
   (CLP-2, section 3.3, exercise 42.)
2. *With the tool.* Apply the ratio test to `Σ 2ⁿ/n!` and to `Σ 3ⁿ/n³`. (APEX, Example
   9.4.2.)
3. *Explain why.* The ratio test gives `L = 1` for both `Σ 1/n` and `Σ 1/n²`. Why can it not
   tell them apart? And which of `Σ (-1)ⁿ⁻¹/n` and `Σ (-1)ⁿ⁻¹/n²` converges absolutely? (CLP-2,
   Examples 3.3.22, 3.4.3 and 3.4.4.)

These exercises need no data: work them in the
[browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** `N = 5`. The terms `1/(n·10ⁿ)` decrease to `0`, so the error is at most the first term
left out, `1/((N + 1)·10ᴺ⁺¹)`. For `N = 4` that is `1/500000 = 2·10⁻⁶`, too large; for `N = 5`
it is `1/6000000 ≈ 1.7·10⁻⁷`. The sum is the series of `ln(1 + x)` at `x = 1/10`, with the sign
changed (CLP-2, Example 3.3.17), and the true error of `S₅` is about `1.5·10⁻⁷`:

```scala mdoc:passthrough
lesson.show("tabulate(1/(k*10^k), k, 4, 6)", "sum((-1)^k/(k*10^k), k, 1, 5) + ln(11/10)")
```

**2.** `Σ 2ⁿ/n!` converges and `Σ 3ⁿ/n³` diverges. Cancelled by hand, the first ratio is
`2ⁿ⁺¹n!/(2ⁿ(n + 1)!) = 2/(n + 1)`, with limit `0`. The second has no factorial, and `limit`
takes it as typed: `3n³/(n + 1)³ → 3`. The first series sums to `e² - 1`, as CA 08B will show;
thirty terms already agree with it:

```scala mdoc:passthrough
lesson.show("limit(2/(n + 1), n, inf)", "limit((3^(n + 1)/(n + 1)^3)/(3^n/n^3), n, inf)",
            "sum(2^k/fact(k), k, 1, 30)", "exp(2) - 1")
```

**3.** The ratios `n/(n + 1)` and `n²/(n + 1)²` both tend to `1`. The ratio test compares the
series with a geometric one, and `L = 1` is the borderline ratio, where the geometric series
itself diverges but slower terms may converge. It cannot see the difference between `1/n` and
`1/n²`; the `p`-test can. `Σ (-1)ⁿ⁻¹/n²` converges absolutely, since `Σ 1/n²` converges.
`Σ (-1)ⁿ⁻¹/n` converges only conditionally: by the alternating series test, while `Σ 1/n`
diverges.

```scala mdoc:passthrough
lesson.show("limit(n/(n + 1), n, inf)", "limit(n^2/(n + 1)^2, n, inf)")
```

</details>

## Where the habit fails

The habit: the order of the terms does not change a sum. For a finite sum it does not. CLP-2,
Example 3.4.6, takes the terms of the alternating harmonic series and writes them in another
order, one positive term and then two negative ones:

`1 - 1/2 - 1/4 + 1/3 - 1/6 - 1/8 + 1/5 - 1/10 - 1/12 + …`

Every term of the original appears exactly once. In each group of three, the first term is
twice the second, so `1/(2k - 1) - 1/(4k - 2) - 1/(4k)` is `1/(4k - 2) - 1/(4k)`. Adding 1000
groups:

```scala mdoc:passthrough
lesson.show("sum(1/(4*k - 2) - 1/(4*k), k, 1, 1000)", "ln(2)/2")
```

The rearranged series sums to `ln(2)/2`, half of `ln 2`. Each group is half of a pair
`1/(2k - 1) - 1/(2k)` of the original series. This can happen only because the series converges
conditionally. Its positive terms alone add up to infinity, and so do its negative terms, so
an ordering that takes more of one kind can steer the partial sums anywhere (CLP-2, Example
3.4.7). An absolutely convergent series has the same sum in every order.

## Recall

Close this page and write down, without looking:

1. the divergence test, and what it cannot do;
2. the integral test, with its bound on the error;
3. the comparison and limit comparison tests, and how to choose the series to compare with;
4. the alternating series test, with its bound on the error;
5. the ratio test, and the case it leaves open;
6. the difference between absolute and conditional convergence.

<details markdown="1">
<summary>Compare with</summary>

1. If `aₙ` does not tend to `0`, `Σ aₙ` diverges. Terms that tend to `0` prove nothing.
2. For positive, decreasing `f` with `f(n) = aₙ`, the series and `∫₁^∞ f` converge together,
   and `0 ≤ S - S_N ≤ ∫_N^∞ f`.
3. Smaller than a convergent series converges; larger than a divergent one diverges. If
   `aₙ/bₙ` tends to a finite nonzero limit, the two behave alike. Choose `bₙ` from the dominant
   powers, usually a `p`-series or a geometric series.
4. If `Aₙ ≥ 0` decreases to `0`, `Σ (-1)ⁿ⁻¹Aₙ` converges, and the error of `S_N` is at most the
   first term left out, with that term's sign.
5. `|aₙ₊₁/aₙ| → L`: convergence for `L < 1`, divergence for `L > 1`, no conclusion for `L = 1`.
6. Absolute: `Σ |aₙ|` converges, and every rearrangement has the same sum. Conditional: `Σ aₙ`
   converges but `Σ |aₙ|` does not, and a rearrangement can change the sum.

</details>

## Mixed practice

1. Does `Σₖ₌₁^∞ 5ᵏ/(4ᵏ + 3ᵏ)` converge? (CLP-2, section 3.3, exercise 17.)
2. Does `Σₙ₌₁^∞ (-1)ⁿ/(9n + 5)` converge absolutely, conditionally, or not at all? (CLP-2,
   section 3.4, exercise 3.)
3. Does `Σₖ₌₁^∞ (k⁴ - 2k³ + 2)/(k⁵ + k² + k)` converge? (CLP-2, section 3.3, exercise 35.)
4. Find `Σₙ₌₃^∞ (-1/5)ⁿ`. (CLP-2, section 3.3, exercise 21.)
5. Does `Σₙ₌₁^∞ ((3n + 1)/(5n - 2))ⁿ` converge? (APEX, Example 9.4.5.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** No, by the divergence test: dividing by `4ᵏ`, the term is `(5/4)ᵏ/(1 + (3/4)ᵏ)`, and it
grows without bound. `limit` answers `inf`, and the terms show the growth:

```scala mdoc:passthrough
lesson.show("limit(5^n/(4^n + 3^n), n, inf)", "tabulate(5^k/(4^k + 3^k), k, 1, 6)")
```

**2.** Conditionally. The terms `1/(9n + 5)` decrease to `0`, so the alternating series test
gives convergence. Their sizes, compared with `1/n`, give the limit `1/9`, so `Σ 1/(9n + 5)`
diverges with the harmonic series:

```scala mdoc:passthrough
lesson.show("limit(n/(9*n + 5), n, inf)", "sum((-1)^k/(9*k + 5), k, 1, 1000)")
```

**3.** No. The dominant powers give `k⁴/k⁵ = 1/k`, and the quotient with `1/k` tends to `1`, so
the series diverges with the harmonic series:

```scala mdoc:passthrough
lesson.show("limit(n*(n^4 - 2*n^3 + 2)/(n^5 + n^2 + n), n, inf)")
```

**4.** `-1/150`. It is geometric with first term `(-1/5)³ = -1/125` and ratio `-1/5`, so the sum
is `(-1/125)/(1 + 1/5)`. The index starts at 3, so the first term is not `1`:

```scala mdoc:passthrough
lesson.show("(-1/125)/(1 + 1/5)", "sum((-1/5)^k, k, 3, 40)")
```

**5.** Yes. The `n`-th root of the term is `(3n + 1)/(5n - 2)`, which tends to `3/5`. So from
some `n` on it is below `2/3`, the term is below `(2/3)ⁿ`, and the series converges by
comparison with a geometric series. That is the root test, an optional subsection of CLP-2
(3.3.8):

```scala mdoc:passthrough
lesson.show("limit((3*n + 1)/(5*n - 2), n, inf)")
```

</details>

## More practice

CLP-2's exercises at the end of
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html) (3.3.11:
Stage 1, exercises 1 to 15, and Stage 2, exercises 16 to 44) and of
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-6.html) (3.4.3:
exercises 3 to 12).

## Next

[CA 08A](../08a/) applies the ratio test to series whose terms carry a power `xⁿ`: the test then
says for which `x` the series converges, and gives the radius of convergence.

## Sources and licence

This lesson adapts Joel Feldman, Andrew Rechnitzer and Elyse Yeager, *CLP-2 Integral Calculus*
(University of British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), sections 3.3 and 3.4, and is
shared under the same licence, CC BY-NC-SA 4.0. The worked examples and some exercises take
their numbers from CLP-2: Examples 3.3.2, 3.3.6, 3.3.7, 3.3.9, 3.3.12, 3.3.15, 3.3.16, 3.3.17,
3.3.22, 3.4.3, 3.4.4 and 3.4.6, and exercises 16, 17, 21, 27, 35 and 42 of section 3.3 and 3 of
section 3.4. Other exercises take theirs from Gregory Hartman et al., *APEX Calculus*
(CC BY-NC 4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)):
Examples 9.3.7, 9.3.8, 9.3.10, 9.4.2, 9.4.3 and 9.4.5. **Changes:** the computations are done with
Leonardo; the error bounds of the integral and alternating series tests are checked against
partial sums; the ratio test of APEX's Example 9.4.3 is carried out as a worked example; and the
prose is this course's own. No passage of either book is reproduced. The warm-up, the third
"explain why" exercise of the first cycle and the walk metaphor are the course's own. The
picture is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
