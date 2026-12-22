---
title: "CA 07C - Alternating series, absolute convergence and the ratio test"
permalink: /ca/07c/
nav_order: 24
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 07C - Alternating series, absolute convergence and the ratio test

**Goal:** after this lesson you can decide whether a series with terms of both signs converges
absolutely, conditionally or not at all. You can bound how far an alternating partial sum is from
the sum, and apply the ratio test to terms built from factorials and powers.

**Before you start**

- **Prerequisites:** [CA 07B](../07b/), for the divergence, integral and comparison tests, and
  [CA 07A](../07a/), for partial sums and geometric series.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 3.3, Convergence Tests](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html),
  subsections 3.3.4 to 3.3.6, and
  [section 3.4, Absolute and Conditional Convergence](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-6.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [9.4, Ratio and Root Tests](https://opentext.uleth.ca/apex-calculus/sec_ratio_root_tests.html)
  and [9.5, Alternating Series and Absolute Convergence](https://opentext.uleth.ca/apex-calculus/sec_alt_series.html).
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and fifteen
  minutes for the warm-up, the recall and the mixed practice.

**You will use:** [`fact`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#special-functions),
the factorial `n!`, which is new in this lesson. As in CA 07B, you will also use
[`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits) at `inf` for the limit a
test needs, and
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded)
for a partial sum to compare with the sum.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Does `Σₙ₌₁^∞ 1/(n² + 1)` converge? Which test settles it? ([CA 07B](../07b/))
2. The integral test bounds the error of the partial sum `S_10` of `Σ 1/n³`. By how much?
   ([CA 07B](../07b/))
3. Do the partial sums of `Σₙ₌₀^∞ (-1)ⁿ` converge? ([CA 07A](../07a/))

<details markdown="1">
<summary>Answers</summary>

1. Yes, by comparison with `Σ 1/n²`. Since `n² + 1 > n²`, each term is below `1/n²`, and
   `Σ 1/n²` converges by the `p`-test. Limit comparison agrees: the quotient with `1/n²` tends
   to `1`.
2. By at most `1/200`. The bound is `∫₁₀^∞ dx/x³`. The antiderivative `-1/(2x²)` tends to `0` at
   infinity and is `-1/200` at `x = 10`.
3. No. They are `1, 0, 1, 0, …` and never settle. The terms do not tend to `0`, so the
   divergence test says the same.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

The tests of [CA 07B](../07b/) are made for series of positive terms. What changes when the terms
have both signs? They can cancel. A series may then converge even though the sizes of its terms
add up to infinity. This lesson tells the two cases apart. The alternating series test handles the
most common series of mixed signs, and it bounds the error. Absolute convergence reduces the other
series to a series of positive terms. The ratio test compares a series with a geometric one. It
settles the terms built from factorials and powers, which the earlier tests handle badly.

The walk of CA 07A and CA 07B goes on. A walker steps forward, then back, and each step is shorter
than the last. She ends at a point, so the walk converges. But she wears a pedometer, which counts
every step in whatever direction. If the pedometer also stops at a finite count, the walk
converges *absolutely*. Her position may settle while the pedometer runs on for ever. Then the
walk converges only *conditionally*, and the order of her steps matters: the same steps, taken in
another order, can end somewhere else. Her position is the partial sum of `Σ aₙ`, and the
pedometer's count is the partial sum of `Σ |aₙ|`.

![Two panels. Left: a walker stands by a flag at the end of a zigzag path, and a long paper tape spills from the pedometer on her belt and piles up on the ground; she says that she has stopped by the flag, but her pedometer never stops. Right: a coach holds a fan of cards, each card one of her steps, and shuffles them; he says that the same steps in another order end somewhere else. Caption: conditional convergence: the walk ends, the pedometer does not, and a new order of the same steps can change where the walk ends.](CA%20-%2007C%20-%20Comic.svg)

The lesson has one cycle: alternating series, absolute convergence and the ratio test. "Where the
habit fails" then adds up the same numbers in a different order, and gets a different sum.

## Alternating series, absolute convergence and the ratio test

**Read:** CLP-2,
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html), subsections
3.3.4 to 3.3.6, and
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-6.html), subsection
3.4.1. Study them before going on.

**Key idea.**

- *Alternating series test:* if `Aₙ ≥ 0` decreases to `0`, then `Σ (-1)ⁿ⁻¹Aₙ` converges. The
  error `S - S_N` lies between `0` and the first term left out (CLP-2, Theorem 3.3.14).
- *Absolute convergence:* if `Σ |aₙ|` converges, so does `Σ aₙ` (Theorem 3.4.2). A series that
  converges while `Σ |aₙ|` diverges converges *conditionally* (Definition 3.4.1).
- *Ratio test:* if `|aₙ₊₁/aₙ| → L`, the series converges for `L < 1` and diverges for `L > 1`
  (Theorem 3.3.18). For `L = 1` it says nothing (Warning 3.3.19).
- In Leonardo, `limit` leaves a quotient of factorials unevaluated. Cancel by hand first, then
  take the limit of what remains.
- The usual trap: reading `L = 1` as convergence, or as divergence.

**Worked example.** First switch on two settings. Exact arithmetic keeps a fraction you type as a
fraction ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty
display writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What happens when the signs alternate? Take the alternating harmonic series `1 - 1/2 + 1/3 - …`
(CLP-2, Example 3.3.15). Its partial sums go up and down. Its sum is `ln 2`, which CLP-2 proves in
Example 3.5.20. *Predict* how far `S_1000` can be from `ln 2`.

```scala mdoc:passthrough
lesson.show("tabulate(sum((-1)^(k - 1)/k, k, 1, N), N, 1, 8)", "sum((-1)^(k - 1)/k, k, 1, 1000)",
            "ln(2)")
```

Each partial sum overshoots or undershoots the last. The error after 1000 terms is at most the
first term left out, `1/1001`. In fact it is about half of that. Example 3.3.16 sums
`Σₙ₌₀^∞ (-1)ⁿ/n! = 1/e`, and there the bound is far smaller. The partial sum up to `n = 9` misses
by at most `1/10!`:

```scala mdoc:passthrough
lesson.show("sum((-1)^k/fact(k), k, 0, 9)", "exp(-1)", "sum((-1)^k/fact(k), k, 0, 9) - exp(-1)",
            "1/fact(10)")
```

The error is about `2.5·10⁻⁷`, below `1/10! ≈ 2.8·10⁻⁷`. Its sign is right too. The first term
left out is positive, so the sum lies above `S₉`.

Which test suits terms built from factorials and powers? The ratio test does. APEX, Example
9.4.3, takes `Σₙ₌₁^∞ n!·n!/(2n)!`. *Predict* what `limit` does with the ratio as typed.

```scala mdoc:passthrough
lesson.show("limit((fact(n + 1)^2/fact(2*n + 2))/(fact(n)^2/fact(2*n)), n, inf)",
            "limit((n + 1)^2/((2*n + 1)*(2*n + 2)), n, inf)", "sum(fact(k)^2/fact(2*k), k, 1, 30)")
```

`limit` declines the quotient of factorials, so we cancel by hand. We use
`(n + 1)! = (n + 1)·n!` and `(2n + 2)! = (2n + 2)(2n + 1)·(2n)!`. What remains is
`(n + 1)²/((2n + 1)(2n + 2))`, whose limit is `1/4 < 1`. The series converges. Its terms shrink so
fast that 30 of them are enough to settle the sum.

**Your turn.**

1. *By hand, then check.* What is the smallest `N` for which the partial sum `S_N` of
   `Σₙ₌₁^∞ (-1)ⁿ/(n·10ⁿ)` is guaranteed within `10⁻⁶` of the sum? The sum is `-ln(11/10)`.
   (CLP-2, section 3.3, exercise 42.)
2. *With the tool.* Apply the ratio test to `Σ 2ⁿ/n!` and to `Σ 3ⁿ/n³`. (APEX, Example
   9.4.2.)
3. *Explain why.* The ratio test gives `L = 1` for both `Σ 1/n` and `Σ 1/n²`. Why can it not
   tell them apart? And which of `Σ (-1)ⁿ⁻¹/n` and `Σ (-1)ⁿ⁻¹/n²` converges absolutely? (CLP-2,
   Examples 3.3.22, 3.4.3 and 3.4.4.)

These exercises need no data. Work them in the
[browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** `N = 5`. The terms `1/(n·10ⁿ)` decrease to `0`, so the error is at most the first term
left out, `1/((N + 1)·10ᴺ⁺¹)`. For `N = 4` that is `1/500000 = 2·10⁻⁶`, which is too large. For
`N = 5` it is `1/6000000 ≈ 1.7·10⁻⁷`. The sum is the series of `ln(1 + x)` at `x = 1/10`, with
the sign changed (CLP-2, Example 3.3.17). The true error of `S₅` is about `1.5·10⁻⁷`:

```scala mdoc:passthrough
lesson.show("tabulate(1/(k*10^k), k, 4, 6)", "sum((-1)^k/(k*10^k), k, 1, 5) + ln(11/10)")
```

**2.** `Σ 2ⁿ/n!` converges and `Σ 3ⁿ/n³` diverges. Cancelled by hand, the first ratio is
`2ⁿ⁺¹n!/(2ⁿ(n + 1)!) = 2/(n + 1)`, with limit `0`. The second has no factorial, so `limit` takes
it as typed: `3n³/(n + 1)³ → 3`. The first series sums to `e² - 1`, as CA 08B will show. Thirty
terms already agree with it:

```scala mdoc:passthrough
lesson.show("limit(2/(n + 1), n, inf)", "limit((3^(n + 1)/(n + 1)^3)/(3^n/n^3), n, inf)",
            "sum(2^k/fact(k), k, 1, 30)", "exp(2) - 1")
```

**3.** The ratios `n/(n + 1)` and `n²/(n + 1)²` both tend to `1`. Why can the ratio test not tell
the series apart? It compares a series with a geometric one. `L = 1` is the borderline ratio:
there the geometric series itself diverges, but slower terms may converge. So the ratio test
cannot see the difference between `1/n` and `1/n²`, while the `p`-test can. `Σ (-1)ⁿ⁻¹/n²`
converges absolutely, since `Σ 1/n²` converges. `Σ (-1)ⁿ⁻¹/n` converges only conditionally. It
converges by the alternating series test, while `Σ 1/n` diverges.

```scala mdoc:passthrough
lesson.show("limit(n/(n + 1), n, inf)", "limit(n^2/(n + 1)^2, n, inf)")
```

</details>

## Where the habit fails

The habit says that the order of the terms does not change a sum. For a finite sum it does not.
But what about an infinite one? CLP-2, Example 3.4.6, takes the terms of the alternating harmonic
series and writes them in another order: one positive term, then two negative ones:

`1 - 1/2 - 1/4 + 1/3 - 1/6 - 1/8 + 1/5 - 1/10 - 1/12 + …`

Every term of the original appears exactly once. In each group of three, the first term is twice
the second. So `1/(2k - 1) - 1/(4k - 2) - 1/(4k)` is `1/(4k - 2) - 1/(4k)`. Let's add 1000
groups:

```scala mdoc:passthrough
lesson.show("sum(1/(4*k - 2) - 1/(4*k), k, 1, 1000)", "ln(2)/2")
```

The rearranged series sums to `ln(2)/2`, half of `ln 2`. Each group is half of a pair
`1/(2k - 1) - 1/(2k)` of the original series. This can happen only because the series converges
conditionally. Its positive terms alone add up to infinity, and so do its negative terms. So an
ordering that takes more of one kind can steer the partial sums anywhere (CLP-2, Example 3.4.7).
**An absolutely convergent series has the same sum in every order.**

## Recall

Close this page and write down, without looking:

1. the alternating series test, with its bound on the error;
2. the difference between absolute and conditional convergence, and what a rearrangement does to
   each;
3. the ratio test, and the case it leaves open;
4. how to take the ratio test's limit in Leonardo when the terms hold factorials.

<details markdown="1">
<summary>Compare with</summary>

1. If `Aₙ ≥ 0` decreases to `0`, `Σ (-1)ⁿ⁻¹Aₙ` converges. The error of `S_N` is at most the first
   term left out, and it has that term's sign.
2. Absolute convergence: `Σ |aₙ|` converges, and every rearrangement has the same sum.
   Conditional convergence: `Σ aₙ` converges but `Σ |aₙ|` does not, and a rearrangement can
   change the sum.
3. If `|aₙ₊₁/aₙ| → L`, the series converges for `L < 1` and diverges for `L > 1`. For `L = 1`
   there is no conclusion.
4. `limit` leaves a quotient of factorials unevaluated. Cancel by hand first, with
   `(n + 1)! = (n + 1)·n!`, then take the limit of what remains.

</details>

## Mixed practice

1. Does `Σₙ₌₁^∞ (-1)ⁿ/(9n + 5)` converge absolutely, conditionally, or not at all? (CLP-2,
   section 3.4, exercise 3.)
2. Does `Σₙ₌₁^∞ n/(n³ + 1)` converge?
3. Find `Σₙ₌₀^∞ (-1/2)ⁿ`. Then check that `S₅` is as close to it as the alternating series test
   promises, and on the side it predicts.
4. Does `Σₙ₌₁^∞ ((3n + 1)/(5n - 2))ⁿ` converge? (APEX, Example 9.4.5.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers are
small, work on paper first.

<details markdown="1">
<summary>Solutions</summary>

**1.** Conditionally. The terms `1/(9n + 5)` decrease to `0`, so the alternating series test
gives convergence. Compare their sizes with `1/n`: the limit of the quotient is `1/9`. So
`Σ 1/(9n + 5)` diverges, like the harmonic series:

```scala mdoc:passthrough
lesson.show("limit(n/(9*n + 5), n, inf)", "sum((-1)^k/(9*k + 5), k, 1, 1000)")
```

**2.** Yes, by limit comparison with `Σ 1/n²` ([CA 07B](../07b/)). The dominant powers give
`n/n³ = 1/n²`. The quotient of the terms tends to `1`, so the series converges, like `Σ 1/n²`.
The terms are positive, so it converges absolutely. A thousand of them add up to about `1.11`:

```scala mdoc:passthrough
lesson.show("limit((n/(n^3 + 1))/(1/n^2), n, inf)", "sum(k/(k^3 + 1), k, 1, 1000)")
```

**3.** The sum is `2/3`. The series is geometric with first term `1` and ratio `-1/2`, so the
sum is `1/(1 + 1/2)` ([CA 07A](../07a/)). It is also alternating, with sizes `(1/2)ⁿ` that
decrease to `0`. The first term left out after `S₅` is `(-1/2)⁶ = 1/64`, which is positive. So
the sum lies above `S₅ = 21/32`, by at most `1/64`. In fact it lies above by `1/96`:

```scala mdoc:passthrough
lesson.show("1/(1 + 1/2)", "sum((-1/2)^k, k, 0, 5)", "1/(1 + 1/2) - sum((-1/2)^k, k, 0, 5)",
            "(1/2)^6")
```

**4.** Yes. The `n`-th root of the term is `(3n + 1)/(5n - 2)`, which tends to `3/5`. So from
some `n` on, the root is below `2/3`, and the term is below `(2/3)ⁿ`. The series then converges
by comparison with a geometric series. This is the root test, an optional subsection of CLP-2
(3.3.8):

```scala mdoc:passthrough
lesson.show("limit((3*n + 1)/(5*n - 2), n, inf)")
```

</details>

## More practice

Try CLP-2's exercises at the end of
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html) (3.3.11) that
call for the alternating series test or the ratio test. They are among Stage 2's exercises 16 to
44. Then try those at the end of
[section 3.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-6.html) (3.4.3:
exercises 3 to 12).

## Next

[CA 08A](../08a/) applies the ratio test to series whose terms carry a power `xⁿ`. The test then
says for which `x` the series converges, and gives the radius of convergence.

## Sources and licence

This lesson adapts Joel Feldman, Andrew Rechnitzer and Elyse Yeager, *CLP-2 Integral Calculus*
(University of British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), sections 3.3 and 3.4, and is
shared under the same licence, CC BY-NC-SA 4.0. The worked examples and some exercises take
their numbers from CLP-2: Examples 3.3.15, 3.3.16, 3.3.17, 3.3.22, 3.4.3, 3.4.4 and 3.4.6, and
exercise 42 of section 3.3 and exercise 3 of section 3.4. Other exercises take theirs from
Gregory Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)): Examples 9.4.2,
9.4.3 and 9.4.5. **Changes:** the computations are done with Leonardo; the error bound of the
alternating series test is checked against partial sums; the ratio test of APEX's Example 9.4.3
is carried out as a worked example; and the prose is this course's own. No passage of either
book is reproduced. The warm-up, the second and third mixed exercises and the pedometer metaphor
are the course's own. The picture is the course's own, set in Comic Neue (SIL Open Font License
1.1).

*Checked against Leonardo 3.9.0.*
