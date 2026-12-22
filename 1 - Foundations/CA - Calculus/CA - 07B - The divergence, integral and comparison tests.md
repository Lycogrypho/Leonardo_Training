---
title: "CA 07B - The divergence, integral and comparison tests"
permalink: /ca/07b/
nav_order: 23
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 07B - The divergence, integral and comparison tests

**Goal:** after this lesson you can decide whether a series of positive terms converges, with the
divergence, integral and comparison tests. You can compute the limit each test needs, and bound
how far a partial sum is from the sum.

**Before you start**

- **Prerequisites:** [CA 07A](../07a/), for partial sums and geometric series, and
  [CA 06C](../06c/), for the improper integrals of the integral test.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 3.3, Convergence Tests](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html).
  Read subsections 3.3.1 to 3.3.3.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [9.3, Integral and Comparison Tests](https://opentext.uleth.ca/apex-calculus/sec_int_comp_tests.html).
  The divergence test is APEX's nth-term test, at the end of
  [9.2](https://opentext.uleth.ca/apex-calculus/sec_series.html).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:** [`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits) at
`inf` for the limit each test needs,
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded)
for a partial sum to compare with the sum,
and [`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration)
for the integral test.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Find `Σₙ₌₀^∞ (2/3)ⁿ`.
2. Write the partial sum `S_N` of `Σₙ₌₁^∞ 1/(n(n + 1))`.
3. Does `∫₁^∞ dx/x³` converge? If so, to what?

<details markdown="1">
<summary>Answers</summary>

1. `3`. The first term is `1` and the ratio is `2/3`, so the sum is `1/(1 - 2/3)` (CA 07A).
2. `S_N = 1 - 1/(N + 1)`. Each term is `1/n - 1/(n + 1)`, and the sum telescopes (CA 07A).
3. Yes, to `1/2`. An antiderivative is `-1/(2x²)`. It tends to `0` at infinity and is `-1/2` at
   `x = 1` (CA 06C).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What can we say about a series whose partial sums have no formula? That is the usual case, so the
method of [CA 07A](../07a/), finding `S_N` and its limit, rarely applies. The convergence tests
answer a smaller question: does the series converge at all? Each test compares the series with
something we already understand: an integral, a geometric series or a `p`-series. When the answer
is yes, a partial sum computed numerically approximates the sum. The integral test also says how
close it is. This division of labour suits Leonardo. It computes partial sums and the limits the
tests need, not the sum of an infinite series.

The walk of CA 07A goes on. A convergence test tells you that a walker stops somewhere, without
following him to the spot. Suppose every step he takes is shorter than the matching step of a
walker who is known to stop at a wall. Then he cannot get past the wall either. That is the
comparison test. In the picture, the dog takes the shorter steps of our series, and the man takes
the steps of the series known to converge. Shrinking steps are needed, but they are not enough. A
walker whose steps never shrink to nothing never stops: that is the divergence test. But a walker
whose steps are `1`, `1/2`, `1/3`, ... shrinks them to nothing and still walks on for ever.

![Seen from behind, a smiling man in a long coat walks a dachshund on a leash along a park path that ends at a brick wall; the dog looks up at him with its mouth open, and their footprints trail behind them. The caption reads: If he stops at the wall, so does the dog.](CA%20-%2007B%20-%20Comic.png)

<!-- Alternative picture: CA - 07B - Comic.svg, the stick-figure version of both pictures' metaphors. -->

The lesson has two cycles. The first covers the divergence and integral tests, and the second
covers comparison and limit comparison.

## The divergence and integral tests

**Read:** CLP-2,
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html),
subsections 3.3.1 and 3.3.2. Study them before going on.

**Key idea.**

- *Divergence test:* if the terms `aₙ` do not tend to `0`, the series diverges (CLP-2,
  Theorem 3.3.1). This test can never prove convergence (Warning 3.3.3).
- *Integral test:* let `f` be positive and decreasing, with `f(n) = aₙ`. Then `Σ aₙ` and
  `∫₁^∞ f(x) dx` converge or diverge together (Theorem 3.3.5). When they converge, the error of
  the partial sum is bounded: `0 ≤ S - S_N ≤ ∫_N^∞ f(x) dx`.
- *The `p`-test:* `Σ 1/nᵖ` converges exactly when `p > 1` (Example 3.3.6).
- In Leonardo, `integral` accepts an `inf` bound, as in [CA 06C](../06c/). Where it leaves the
  integral unevaluated, take the antiderivative and its `limit` at the infinite end.
- The usual trap: the integral's value is not the sum of the series. The test only says that
  both are finite.

![A smiling woman in a tracksuit walks along a straight country road that runs to the horizon; chalk marks on the road show her steps, closer and closer together into the distance, and an old man on a bench with a thermos watches her, amused. The caption reads: Her steps shrink to nothing, and she never stops.](CA%20-%2007B_2%20-%20Comic.png)

Her steps behave like the terms `1/n`: they shrink to nothing, and the walk still goes on for
ever.

**Worked example.** First switch on two settings. Exact arithmetic keeps a fraction you type as a
fraction ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty
display writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Does `Σ n/(n + 1)` converge? CLP-2, Example 3.3.2, takes this series. *Predict* what the
divergence test says.

```scala mdoc:passthrough
lesson.show("limit(n/(n + 1), n, inf)", "sum(n/(n + 1), n, 1, 100)")
```

The terms tend to `1`, not `0`, so the series diverges. After 100 terms the walk has gone about
96 steps of nearly unit length. The harmonic series is the case the divergence test cannot
settle (Warning 3.3.3). Its terms `1/n` do tend to `0`. The integral test decides it instead,
because the antiderivative of `1/x` grows without bound:

```scala mdoc:passthrough
lesson.show("integral(1/x, x)", "limit(ln(x), x, inf)", "integral(1/x, x, 1, inf)")
```

So `∫₁^∞ dx/x` diverges, and `Σ 1/n` diverges with it. The slow growth of `harmonic(N)` in CA 07A
was divergence after all. For `p = 2` the integral is finite. *Predict* the bound that
Theorem 3.3.5 gives for the error of `S_10`. Then compare it with the true error, which needs the
sum `π²/6`. CLP-2's optional subsection 3.3.9 tells the story of that sum.

```scala mdoc:passthrough
lesson.show("integral(1/x^2, x, 1, inf)", "integral(1/x^2, x, 10, inf)", "sum(1/k^2, k, 1, 10)",
            "pi^2/6 - sum(1/k^2, k, 1, 10)", "pi^2/6 - sum(1/k^2, k, 1, 10) < 1/10",
            "pi^2/6 - sum(1/k^2, k, 1, 10) > 1/11")
```

`∫₁^∞ dx/x² = 1` is finite, so `Σ 1/n²` converges. Its error after ten terms is at most
`∫₁₀^∞ dx/x² = 1/10`. Leonardo keeps the true error exact, as `π²/6` minus a fraction. The two
comparisons place it between `1/11` and `1/10`, so the bound is close.

**Your turn.**

1. *By hand, then check.* Does `Σₙ₌₂^∞ n²/(3n² + √n)` converge? (CLP-2, section 3.3,
   exercise 16.)
2. *With the tool.* For `p = 1` and `p = 2`, does `Σₙ₌₂^∞ 1/(n·(ln n)ᵖ)` converge? (CLP-2,
   Example 3.3.7.)
3. *Explain why.* How many terms of `Σ 1/n²` does the integral test's bound ask for, to get the
   sum within `10⁻³`? Is the bound wasteful?

```scala mdoc:passthrough
lesson.prepare("a := n^2/(3*n^2 + n^(1/2))")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** No. It diverges by the divergence test. Divide by `n²`, and the terms tend to `1/3`, not
`0`:

```scala mdoc:passthrough
lesson.show("limit(a, n, inf)")
```

**2.** It diverges for `p = 1` and converges for `p = 2`. For `p = 1`, Leonardo finds the
antiderivative `ln(ln(x))`, which grows without bound. For `p = 2` it finds `-1/ln(x)`. That is
the substitution `u = ln(x)`, `du = dx/x`, done for you: `∫ du/u² = -1/u`. Differentiating checks
it. The derivative comes back in an unsimplified form that is `1/(x·ln(x)²)`. The limit of
`-1/ln(x)` at infinity is `0`, so `∫₂^∞ dx/(x·ln(x)²) = 1/ln(2)` is finite:

```scala mdoc:passthrough
lesson.show("integral(1/(x*ln(x)), x)", "limit(ln(ln(x)), x, inf)", "integral(1/(x*ln(x)^2), x)",
            "derive(-1/ln(x), x)", "limit(-1/ln(x), x, inf)")
```

**3.** A thousand terms. The bound `∫_N^∞ dx/x² = 1/N` is below `10⁻³` from `N = 1000` on. Is
that wasteful? No. Comparing the same areas from the other side gives
`S - S_N ≥ ∫_{N+1}^∞ dx/x² = 1/(N + 1)`. So the true error is squeezed between `1/1001` and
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

- *Comparison test:* if `0 ≤ aₙ ≤ cₙ` and `Σ cₙ` converges, then `Σ aₙ` converges too. If
  `aₙ ≥ dₙ ≥ 0` and `Σ dₙ` diverges, then `Σ aₙ` diverges too (CLP-2, Theorem 3.3.8).
- *Limit comparison:* let `aₙ, bₙ > 0`, with `aₙ/bₙ → L` and `0 < L < ∞`. Then the two series
  converge or diverge together (Theorem 3.3.11).
- To choose `bₙ`, keep the dominant power of `n` in the numerator and in the denominator. That
  usually gives a `p`-series or a geometric series.
- The usual trap: a bound in the wrong direction proves nothing. Being smaller than a divergent
  series settles nothing, and neither does being larger than a convergent one.

**Worked example.** How do you show that `Σ 1/(n² + 2n + 3)` converges? CLP-2, Example 3.3.9,
compares it with `Σ 1/n²`. The denominator is larger, so each term is smaller, and the series
converges. *Predict* how its partial sum of 1000 terms compares with `π²/6 ≈ 1.645`. Predict also
the limit of the quotient of the terms.

```scala mdoc:passthrough
lesson.show("sum(1/(n^2 + 2*n + 3), n, 1, 1000)", "limit((1/(n^2 + 2*n + 3))/(1/n^2), n, inf)")
```

The partial sum stays well below the bound. The quotient tends to `1`, so limit comparison
agrees. Limit comparison is most useful when a direct bound is awkward. Example 3.3.12 takes
`Σ √(n + 1)/(n² - 2n + 3)`. The dominant powers give `√n/n² = 1/n^(3/2)`. *Predict* the limit
of the quotient.

```scala mdoc:passthrough
lesson.show("limit(((n + 1)^(1/2)/(n^2 - 2*n + 3))/(1/n^(3/2)), n, inf)")
```

The limit is `1`, and `Σ 1/n^(3/2)` converges by the `p`-test, so the series converges.
Example 3.3.13 reaches the same answer with a direct bound. That bound is valid only from
`n = 4`, and it takes more work.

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

**1.** Yes. `3ⁿ + n² > 3ⁿ`, so each term is below `(1/3)ⁿ`. And `Σₙ₌₁ (1/3)ⁿ` is geometric, with
sum `(1/3)/(1 - 1/3) = 1/2`. The partial sum of 30 terms stays below that bound:

```scala mdoc:passthrough
lesson.show("sum(1/(3^k + k^2), k, 1, 30)")
```

**2.** Yes. The dominant powers give `n²/(2n⁴)`, so compare with `1/n²`. The quotient tends to
`1/2`, which is neither `0` nor infinite. And `Σ 1/n²` converges:

```scala mdoc:passthrough
lesson.show("limit(a/(1/n^2), n, inf)")
```

**3.** Being smaller than a divergent series proves nothing, because the bound is in the wrong
direction. Limit comparison with `1/n` settles it. The quotient `n/(n + ln n)` tends to `1`,
because `ln n` grows more slowly than `n`. So `Σ 1/(n + ln n)` diverges, like the harmonic
series. For `Σ 1/(n - ln n)`, APEX's Example 9.3.8, the direct bound does work, because its terms
are larger than `1/n`.

```scala mdoc:passthrough
lesson.show("limit(b/(1/n), n, inf)")
```

</details>

## Recall

Close this page and write down, without looking:

1. the divergence test, and what it cannot do;
2. the integral test, with its bound on the error;
3. the comparison and limit comparison tests, and how to choose the series to compare with;
4. what Leonardo computes for a test, and what it does not.

<details markdown="1">
<summary>Compare with</summary>

1. If `aₙ` does not tend to `0`, `Σ aₙ` diverges. Terms that tend to `0` prove nothing.
2. Take `f` positive and decreasing, with `f(n) = aₙ`. The series and `∫₁^∞ f` converge
   together, and `0 ≤ S - S_N ≤ ∫_N^∞ f`.
3. A series smaller than a convergent series converges. A series larger than a divergent one
   diverges. If `aₙ/bₙ` tends to a finite nonzero limit, the two series behave alike. Choose `bₙ`
   from the dominant powers. It is usually a `p`-series or a geometric series.
4. Leonardo computes the limits the tests need (`limit` at `inf`), the integrals of the integral
   test, and partial sums with `sum`, to compare with a bound. It does not compute the sum of an
   infinite series: a test says only whether that sum is finite.

</details>

## Mixed practice

1. Does `Σₖ₌₁^∞ 5ᵏ/(4ᵏ + 3ᵏ)` converge? (CLP-2, section 3.3, exercise 17.)
2. Does `Σₙ₌₂^∞ ln(n)/n` converge? Settle it twice: with the integral test, and by comparison.
3. Does `Σₖ₌₁^∞ (k⁴ - 2k³ + 2)/(k⁵ + k² + k)` converge? (CLP-2, section 3.3, exercise 35.)
4. Find `Σₙ₌₃^∞ (-1/5)ⁿ`. (CLP-2, section 3.3, exercise 21.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers are
small, work on paper first.

<details markdown="1">
<summary>Solutions</summary>

**1.** No, by the divergence test. Divide by `4ᵏ`: the term is `(5/4)ᵏ/(1 + (3/4)ᵏ)`, and it
grows without bound. `limit` answers `inf`, and the terms show the growth:

```scala mdoc:passthrough
lesson.show("limit(5^n/(4^n + 3^n), n, inf)", "tabulate(5^k/(4^k + 3^k), k, 1, 6)")
```

**2.** No, it diverges. *Integral test:* `ln(x)/x` is positive. It is decreasing from `x = 3` on,
because there `ln x > 1` makes its derivative `(1 - ln x)/x²` negative. Leaving out the first
term does not change convergence. The antiderivative `ln(x)²/2` grows without bound, so the
integral diverges, and the series diverges with it. *Comparison:* from `n = 3` on, `ln n > 1`, so
each term is larger than `1/n`. And the harmonic series diverges:

```scala mdoc:passthrough
lesson.show("integral(ln(x)/x, x)", "limit(ln(x)^2/2, x, inf)")
```

**3.** No. The dominant powers give `k⁴/k⁵ = 1/k`. The quotient with `1/k` tends to `1`, so the
series diverges, like the harmonic series:

```scala mdoc:passthrough
lesson.show("limit(n*(n^4 - 2*n^3 + 2)/(n^5 + n^2 + n), n, inf)")
```

**4.** `-1/150`. The series is geometric, with first term `(-1/5)³ = -1/125` and ratio `-1/5`.
So the sum is `(-1/125)/(1 + 1/5)`. The index starts at 3, so the first term is not `1`:

```scala mdoc:passthrough
lesson.show("(-1/125)/(1 + 1/5)", "sum((-1/5)^k, k, 3, 40)")
```

</details>

## More practice

Try CLP-2's exercises at the end of
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-5.html) (3.3.11). Do
Stage 1, exercises 1 to 15, and those of Stage 2, exercises 16 to 44, that call for the
divergence, integral or comparison tests.

## Next

[CA 07C](../07c/) turns to series whose terms change sign. Cancellation can make such a series
converge even when the sizes of its terms do not. The alternating series test bounds its error,
as the integral test does here. The ratio test then compares a series with a geometric one.

## Sources and licence

This lesson adapts Joel Feldman, Andrew Rechnitzer and Elyse Yeager, *CLP-2 Integral Calculus*
(University of British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), section 3.3, and is shared
under the same licence, CC BY-NC-SA 4.0. The worked examples and some exercises take their
numbers from CLP-2: Examples 3.3.2, 3.3.6, 3.3.7, 3.3.9 and 3.3.12, and exercises 16, 17, 21, 27
and 35 of section 3.3. Other exercises take theirs from Gregory Hartman et al., *APEX Calculus*
(CC BY-NC 4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)):
Examples 9.3.7, 9.3.8 and 9.3.10. **Changes:** the computations are done with Leonardo; the
error bound of the integral test is checked against partial sums; and the prose is this
course's own. No passage of either book is reproduced. The warm-up, the third "explain why"
exercise of the first cycle, the second mixed exercise and the walk metaphor are the course's
own. The picture is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
