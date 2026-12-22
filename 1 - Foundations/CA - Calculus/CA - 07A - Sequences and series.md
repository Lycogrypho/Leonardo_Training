---
title: "CA 07A - Sequences and series"
permalink: /ca/07a/
nav_order: 22
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 07A - Sequences and series

**Goal:** after this lesson you can find the limit of a sequence from a function of a real
variable, compute the partial sums of a series, and sum the geometric and telescoping series
exactly.

**Before you start**

- **Prerequisites:** [CA 01B](../01b/), for limits at infinity, and [CA 04A](../04a/), for `sum`
  and `tabulate` in Riemann sums.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 3.1, Sequences](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-3.html),
  and [section 3.2, Series](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-4.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [9.1, Sequences](https://opentext.uleth.ca/apex-calculus/sec_sequences.html), and
  [9.2, Infinite Series](https://opentext.uleth.ca/apex-calculus/sec_series.html). The
  nth-term test of 9.2 belongs to CA 07B.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms)
to list the terms of a sequence, and around a `sum` to list its partial sums. You will also use
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded)
for one partial sum, [`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits) at
`inf`, and
[`harmonic`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#numeric-sequences), which
gives the partial sums of `1 + 1/2 + 1/3 + …`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Does `∫₁^∞ dx/x²` converge? If so, to what?
2. Find `lim (3x² - x)/(1 - 2x²)` as `x → ∞`.
3. Compute `1² + 2² + 3² + 4²`.

<details markdown="1">
<summary>Answers</summary>

1. Yes, to `1`. An antiderivative is `-1/x`. It tends to `0` at infinity and is `-1` at `x = 1`
   (CA 06C).
2. `-3/2`. The numerator and the denominator have the same degree, so the limit is the ratio of
   the leading coefficients, `3/(-2)` (CA 01B).
3. `30`. This is a finite sum of the kind `sum` adds (CA 04A).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How do you add infinitely many numbers? You cannot add them term by term, because there is always
another term. Calculus gives such a sum a meaning through a limit. Add the first `N` terms, which
is an ordinary finite sum. Then ask what those partial sums do as `N` grows. So a series is really
a sequence: the sequence of its partial sums. The first job is therefore to say when a sequence
has a limit. Everything after this lesson rests on these two ideas: the convergence tests, power
series and Taylor series.

Think of a series as a walk. The terms are the steps, and the partial sum `S_N` is where you
stand after `N` steps. A series converges when the walker gets closer and closer to one spot.
Steps that halve each time, `1/2 + 1/4 + 1/8 + …`, bring you ever closer to a wall one unit
away, and never past it. But shrinking steps are not enough. Steps of `ln(1 + 1/n)` also shrink to
nothing. Yet after `N` of them you have walked `ln(N + 1)`, and that grows without bound.

![Two panels. Left: a walker takes steps labelled 1/2, 1/4, 1/8 towards a wall marked 1 and says that each step covers half of what is left, so she will never pass the wall. Right: a second walker, whose steps labelled ln(1 + 1/n) shrink too, has walked past a sign marking the county line, and asks why he is in the next county. Caption: the terms are the steps, the partial sums are where you stand, and shrinking steps are not enough.](CA%20-%2007A%20-%20Comic.svg)

The lesson has two cycles. The first is about sequences and their limits, and the second about
series and partial sums. A last section shows a walk whose steps shrink to zero and that still
goes on for ever.

## Sequences and their limits

**Read:** CLP-2,
[section 3.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-3.html). Study it
before going on.

**Key idea.**

- A sequence `a₁, a₂, a₃, …` *converges* to `A` when its terms get as close to `A` as you like,
  and stay there (CLP-2, Definition 3.1.3). Otherwise it *diverges*: it grows without bound, or it
  never settles.
- If `aₙ = f(n)` and `f(x) → L` as `x → ∞`, then `aₙ → L` (Theorem 3.1.6). So a limit at
  infinity in a real variable gives the limit of the sequence. The converse fails: a sequence
  can converge while the function of a real variable has no limit.
- The limit laws, the squeeze theorem and continuous functions all carry over to sequences
  (Theorems 3.1.8, 3.1.10 and 3.1.12).
- The usual trap: a table of the first terms suggests a limit, but it proves nothing. The early
  terms can even mislead.

**Worked example.** First switch on two settings. Exact arithmetic keeps a fraction you type as a
fraction ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty
display writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Where does `n/(2n + 1)` go as `n` grows? CLP-2, Example 3.1.5, asks for this limit. `tabulate`
lists the first terms as a row. `limit` at `inf` treats `n` as a real variable, which
Theorem 3.1.6 allows. *Predict* the limit from the leading terms before you open the block.

```scala mdoc:passthrough
lesson.show("tabulate(n/(2*n + 1), n, 1, 6)", "limit(n/(2*n + 1), n, inf)")
```

The terms climb slowly towards `1/2`. `limit` answers `0.5` in decimals, even in exact mode, and
its note names the fraction. Example 3.1.9 adds `7e⁻ⁿ`, which shrinks to zero. So the limit law
for sums leaves `1/2`:

```scala mdoc:passthrough
lesson.show("tabulate(exp(-n), n, 1, 4)", "limit(n/(2*n + 1) + 7*exp(-n), n, inf)")
```

Example 3.1.13 puts the same fraction inside a sine. *Predict* the limit of
`sin(πn/(2n + 1))`.

```scala mdoc:passthrough
lesson.show("limit(sin(pi*n/(2*n + 1)), n, inf)", "sin(pi/2)",
            "tabulate(sin(pi*n/(2*n + 1)), n, 1, 5)")
```

`limit` answers `1`, and Theorem 3.1.12 says why. The sine is continuous and its argument tends
to `π/2`, so the terms tend to `sin(π/2) = 1`. The table agrees.

**Your turn.**

1. *By hand, then check.* Find the limit of `aₙ = (3n² - 2n + 1)/(n² - 1000)`. Then look at
   the terms for `n = 30` to `34`. Why do they say so little about the limit? (APEX, Example
   9.1.11.)
2. *With the tool.* Find the limit of `bₙ = n·sin(5/n)`. (APEX, Example 9.1.19.)
3. *Explain why.* `cₙ = (-1)ⁿ/n` converges, but `dₙ = (-1)ⁿ(n + 1)/n` does not. Why? (APEX,
   Example 9.1.16.)

```scala mdoc:passthrough
lesson.prepare("a := (3*n^2 - 2*n + 1)/(n^2 - 1000)", "b := n*sin(5/n)", "c := (-1)^n/n",
               "d := (-1)^n*(n + 1)/n")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The limit is `3`. Divide the numerator and the denominator by `n²`: every term but the two
leading coefficients tends to `0`. Why do the early terms mislead? The denominator `n² - 1000` is
negative up to `n = 31`, and close to zero around `n ≈ 31.6`. The terms jump from about `-72` at
`n = 31` to `125.4` at `n = 32`. Only from there do they come down towards `3`:

```scala mdoc:passthrough
lesson.show("limit(a, n, inf)", "tabulate(a, n, 30, 34)")
```

**2.** The limit is `5`, and `limit` finds it. Two other routes confirm it. The table at
`n = 10, 100, …, 10⁶` approaches `5`. And with `x = 5/n`, which tends to `0` as `n` grows,
`n·sin(5/n) = 5·sin(x)/x`. Here `sin(x)/x → 1` is the standard limit:

```scala mdoc:passthrough
lesson.show("limit(b, n, inf)", "tabulate(10^k*sin(5/10^k), k, 1, 6)", "limit(5*sin(x)/x, x, 0)")
```

**3.** `|cₙ| = 1/n` tends to `0`, and `-1/n ≤ cₙ ≤ 1/n`, so the squeeze theorem gives `cₙ → 0`.
The size of `dₙ` is `(n + 1)/n`, and it tends to `1` instead. Meanwhile the sign keeps flipping.
The odd terms approach `-1` and the even ones approach `+1`, so there is no single limit. Keep the
sign out of `limit`. `(-1)ˣ` is not a real function of a real `x`, so Theorem 3.1.6 has nothing
to work on. Work with the size instead, and tabulate the terms:

```scala mdoc:passthrough
lesson.show("tabulate(c, n, 1, 6)", "tabulate(d, n, 1, 6)", "limit(1/n, n, inf)",
            "limit((n + 1)/n, n, inf)")
```

</details>

## Series and partial sums

**Read:** CLP-2,
[section 3.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-4.html). Study it
before going on.

**Key idea.**

- The `N`-th *partial sum* of `Σ aₙ` is `S_N = a₁ + … + a_N`. The series *converges* to `S`
  when `S_N → S`, and diverges otherwise (CLP-2, Definition 3.2.3).
- *Geometric series:* for `r ≠ 1`, `a + ar + … + arᴺ = a(1 - rᴺ⁺¹)/(1 - r)`. The series
  `Σₙ₌₀ arⁿ` converges to `a/(1 - r)` when `|r| < 1`, and diverges when `|r| ≥ 1` (Lemma 3.2.5).
- *Telescoping series:* when each term is a difference `bₙ - bₙ₊₁`, the partial sum collapses
  to `b₁ - b_{N+1}` (Example 3.2.7).
- Convergent series add and scale term by term (Theorem 3.2.9).
- In Leonardo, `sum` with number bounds gives one partial sum, of at most 1000 terms. `tabulate`
  around a `sum` lists the partial sums. With a free upper bound `N`, `sum` gives a closed form
  for a polynomial term or a power such as `(1/2)^k`. Otherwise it stays unevaluated.
- The usual trap: mind where the index starts. `Σₙ₌₀ arⁿ` and `Σₙ₌₁ arⁿ` differ by the first
  term, `a`.

**Worked example.** Can infinitely many positive terms add up to a finite number? CLP-2, Example
3.2.1, adds `3/10 + 3/100 + 3/1000 + …`. *Predict* the partial sums, and the sum.

```scala mdoc:passthrough
lesson.show("tabulate(sum(3/10^k, k, 1, N), N, 1, 6)", "sum(3/10^k, k, 1, 20)",
            "sum(3/10^k, k, 1, N)")
```

The partial sums are `3/10`, `33/100`, `333/1000`, …, so the sum is `1/3`. Twenty terms come back
in decimals. With a free `N` the call stays unevaluated, because Leonardo computes partial sums,
not the sum of an infinite series. The sum comes from Lemma 3.2.5, here with first term `3/10` and
ratio `1/10`: `(3/10)/(1 - 1/10) = 1/3`. The lemma's finite formula is exact. We can check it
against `sum`, with `a = 1`, `r = 1/2` and `N = 10`:

```scala mdoc:passthrough
lesson.show("sum((1/2)^k, k, 0, 10)", "(1 - (1/2)^11)/(1 - 1/2)")
```

Example 3.2.7 telescopes. Since `1/(n(n + 1)) = 1/n - 1/(n + 1)`, the partial sum is
`S_N = 1 - 1/(N + 1)`. *Predict* `S_1000` before you open the block.

```scala mdoc:passthrough
lesson.show("tabulate(sum(1/(k*(k + 1)), k, 1, N), N, 1, 6)", "sum(1/(k*(k + 1)), k, 1, 1000)",
            "limit(1 - 1/(N + 1), N, inf)")
```

The partial sums are `N/(N + 1)`, which is exactly `1 - 1/(N + 1)`. They tend to `1`, so the
series converges to `1`.

**Your turn.**

1. *By hand, then check.* Find `Σₙ₌₁^∞ [1/7ⁿ + 2/(n(n + 1))]`. How far from the sum is the
   partial sum of 1000 terms? (CLP-2, Example 3.2.10.)
2. *With the tool.* Write `0.161616…` as a fraction. (CLP-2, Example 3.2.6.)
3. *Explain why.* The partial sums of `Σₙ₌₁^∞ 2/(n² + 2n)` are
   `S_N = 1 + 1/2 - 1/(N + 1) - 1/(N + 2)`. Why do two terms survive at each end, when
   Example 3.2.7 kept one? What is the sum? (APEX, Example 9.2.15.)

These exercises need no data. Work them in the
[browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The sum is `13/6`. The geometric part has first term `1/7` and ratio `1/7`, so it adds up
to `(1/7)/(1 - 1/7) = 1/6`. The telescoping part is twice Example 3.2.7's, so it is `2`. Theorem
3.2.9 adds the two. The partial sum of 1000 terms falls short by about `0.002`. Nearly all of that
is the telescoping tail, `2/1001 ≈ 0.002`, since the geometric tail is far below `10⁻⁵`:

```scala mdoc:passthrough
lesson.show("sum(1/7^k + 2/(k*(k + 1)), k, 1, 1000)", "13/6",
            "13/6 - sum(1/7^k + 2/(k*(k + 1)), k, 1, 1000)")
```

**2.** `0.161616… = 16/99`. The decimal is `16/100 + 16/100² + …`. That is a geometric series
with first term `16/100` and ratio `1/100`:

```scala mdoc:passthrough
lesson.show("(16/100)/(1 - 1/100)", "sum(16/100^k, k, 1, 10)")
```

**3.** The sum is `3/2`. Partial fractions give `2/(n(n + 2)) = 1/n - 1/(n + 2)`. Each term
cancels against the one two places further on, not against the next one. So the first two
positive parts, `1` and `1/2`, find no partner. Neither do the last two negative parts. Those two
negative parts tend to `0`, which leaves `3/2`. We define the formula as `S(N)`. It agrees with
`sum` at `N = 100`, and its limit is the sum:

```scala mdoc:passthrough
lesson.show("S(N) := 1 + 1/2 - 1/(N + 1) - 1/(N + 2)", "S(100)", "sum(2/(k^2 + 2*k), k, 1, 100)",
            "limit(S(N), N, inf)")
```

</details>

## Where the habit fails

The habit says that steps which shrink to nothing add up to something finite. CLP-2, Example
3.2.8, is a walk whose steps `ln(1 + 1/n)` shrink to zero:

```scala mdoc:passthrough
lesson.show("tabulate(ln(1 + 1/k), k, 1, 6)", "sum(ln(1 + 1/k), k, 1, 150)", "ln(151)")
```

The partial sum of 150 steps is `ln(151)`, and that is no accident. Each step is
`ln(1 + 1/n) = ln(n + 1) - ln(n)`, so the series telescopes to `S_N = ln(N + 1)`. That grows
without bound. **The series diverges, however small its terms become.** In exact mode Leonardo
adds these logarithms symbolically. It still answers for 512 of them, but it declines 999, with a
note that the symbolic sum would be too deep. With `exact off` the 999 terms add up as decimals.

Does the harmonic series `1 + 1/2 + 1/3 + …` do better? It behaves the same way. Its partial
sums `harmonic(N)` for `N = 10, 100, 1000` grow by about `ln(10) ≈ 2.3` each time, like `ln(N)`:

```scala mdoc:passthrough
lesson.show("tabulate(harmonic(10^k), k, 1, 3)", "ln(1000)")
```

The slow growth looks like settling down. A table of partial sums alone cannot tell slow
divergence from convergence. [CA 07B](../07b/) proves that the harmonic series diverges.

## Recall

Close this page and write down, without looking:

1. how to find the limit of a sequence `aₙ = f(n)`, and when that method says nothing;
2. what a partial sum is, and what it means for a series to converge;
3. the sum of a geometric series, and when it exists;
4. why terms that tend to zero do not make a series converge.

<details markdown="1">
<summary>Compare with</summary>

1. Take the limit of `f(x)` as the real variable `x → ∞`. If it is `L`, the sequence tends to
   `L`. If `f` has no limit, the sequence may still converge. Then look at the terms themselves:
   use a squeeze, or the size of the terms.
2. `S_N` is the sum of the first `N` terms. The series converges to `S` when the sequence `S_N`
   tends to `S`.
3. `Σₙ₌₀ arⁿ = a/(1 - r)`, the first term over one minus the ratio, when `|r| < 1`. For
   `|r| ≥ 1` the series diverges.
4. The partial sums can still grow without bound. They grow like `ln(N + 1)` for
   `Σ ln(1 + 1/n)`, and roughly like `ln(N)` for the harmonic series.

</details>

## Mixed practice

1. Find the limit of `n^(1/n)`. (Hint: take logarithms, and use l'Hôpital's rule from
   [CA 03D](../03d/).)
2. Find `Σₙ₌₂^∞ (3/4)ⁿ`. (APEX, Example 9.2.6.)
3. Find `Σₙ₌₀^∞ (-1/2)ⁿ`. (APEX, Example 9.2.6.)
4. Check `1² + 2² + … + N² = N(N + 1)(2N + 1)/6` at `N = 10`. (CLP-2, Example 3.2.12.)
5. Does `Σₙ₌₁^∞ (-1)ⁿ` converge? Look at its partial sums. (CLP-2, Example 3.2.2.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers are
small, work on paper first.

<details markdown="1">
<summary>Solutions</summary>

**1.** The limit is `1`. The logarithm of `n^(1/n)` is `ln(n)/n`. It tends to `0` by l'Hôpital's
rule, because the quotient of the derivatives is `1/n`. And `e⁰ = 1`:

```scala mdoc:passthrough
lesson.show("limit(n^(1/n), n, inf)")
```

**2.** The sum is `9/4`. The first term is `(3/4)² = 9/16` and the ratio is `3/4`, so the sum is
`(9/16)/(1/4) = 9/4`. The index starts at 2, so the first term is not `1`. Sixty terms come
close:

```scala mdoc:passthrough
lesson.show("(3/4)^2/(1 - 3/4)", "sum((3/4)^k, k, 2, 60)")
```

**3.** The sum is `2/3`. The first term is `1` and the ratio is `-1/2`, so the sum is
`1/(1 + 1/2) = 2/3`. The partial sum of 31 terms is exact, and close to `0.6667`:

```scala mdoc:passthrough
lesson.show("1/(1 + 1/2)", "sum((-1/2)^k, k, 0, 30)")
```

**4.** Both sides are `385`. With a free `N`, `sum` gives the formula itself, multiplied out:

```scala mdoc:passthrough
lesson.show("sum(k^2, k, 1, 10)", "P(N) := N*(N + 1)*(2*N + 1)/6", "P(10)", "sum(k^2, k, 1, N)")
```

**5.** No. The partial sums alternate between `-1` and `0` and never settle. So the series
diverges, even though its partial sums stay bounded:

```scala mdoc:passthrough
lesson.show("tabulate(sum((-1)^k, k, 1, N), N, 1, 6)")
```

</details>

## More practice

Try CLP-2's exercises at the end of
[section 3.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-3.html) (3.1.2:
Stage 2, exercises 10 to 20) and of
[section 3.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/chap_seq_ser-4.html) (3.2.2:
exercises 9 to 14, and Stage 2, exercises 15 to 28, among them the repeating decimals of
exercises 21 to 23).

## Next

[CA 07B](../07b/) decides whether a series converges without finding its sum. It compares the
terms with an integral, with a known series, or with the next term. The question stays the one of
this lesson, whether the partial sums settle, but the answer no longer needs them computed.

## Sources and licence

This lesson adapts Joel Feldman, Andrew Rechnitzer and Elyse Yeager, *CLP-2 Integral Calculus*
(University of British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), sections 3.1 and 3.2, and is
shared under the same licence, CC BY-NC-SA 4.0. The worked examples and some exercises take
their numbers from CLP-2: Examples 3.1.5, 3.1.9, 3.1.13, 3.2.1, 3.2.2, 3.2.6, 3.2.7, 3.2.8,
3.2.10 and 3.2.12. Other exercises take theirs from Gregory Hartman et al., *APEX Calculus*
(CC BY-NC 4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)):
Examples 9.1.11, 9.1.16, 9.1.19, 9.2.6 and 9.2.15. **Changes:** the computations are done with
Leonardo; the partial sums of the examples are tabulated, and their sums are checked against
long partial sums; and the prose is this course's own. No passage of either book is reproduced.
The warm-up, the first mixed-practice exercise and the walk metaphor are the course's own. The
picture is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
