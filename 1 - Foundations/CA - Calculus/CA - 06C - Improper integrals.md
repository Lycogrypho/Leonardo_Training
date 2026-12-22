---
title: "CA 06C - Improper integrals"
permalink: /ca/06c/
nav_order: 21
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 06C - Improper integrals

**Goal:** after this lesson you can compute an integral over an infinite interval, or of a
function that blows up at an end, as a limit of ordinary integrals. You can tell when such an
integral diverges, and you can decide convergence by comparison when no antiderivative is at hand.

**Before you start**

- **Prerequisites:** [CA 06B](../06b/) and [CA 06A](../06a/), for the antiderivatives, and
  [CA 01B](../01b/), for limits at infinity.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 1.12, Improper Integrals](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_improp_int.html).
  Read subsections 1.12.1 to 1.12.3.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [6.8, Improper Integration](https://opentext.uleth.ca/apex-calculus/sec_improper_integration.html).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits) at `inf` and from one
side, [`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms)
for an approach table, and
[`Gamma`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#special-functions), which is new
in this lesson, together with
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Compute the limit of `(2x² + 1)/(x² + 3)` as `x → ∞`.
2. Compute `∫ dx/(x² + x)`.
3. Compute `∫ x·e^(-x) dx`.

<details markdown="1">
<summary>Answers</summary>

1. `2`. The numerator and the denominator have the same degree, so the limit is the ratio of the
   leading coefficients (CA 01B).
2. `ln|x| - ln|x + 1| + C`. It comes from `1/(x(x + 1)) = 1/x - 1/(x + 1)` (CA 06B).
3. `-x·e^(-x) - e^(-x) + C`. Integrate by parts with `u = x` (CA 06A).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

So far every definite integral had a finite interval and a bounded integrand. What about the
integrals that do not? Many of them matter: the total probability under a bell curve, the work to
send a rocket out of the Earth's gravity, the Laplace transform, and the Gamma function that
extends the factorial. An *improper integral* is the limit of ordinary integrals as one end runs
to infinity, or towards the point where the integrand blows up. It *converges* when that limit is
a finite number.

Think of painting the region under a curve, all the way to the horizon. You paint up to a fence
at `R` and note the paint you used. Then you move the fence further out. Under `1/x²` the paint
used gets closer and closer to one can, and never passes it. Under `1/x` it grows without bound,
even though that curve falls to zero too. Both curves vanish at infinity, and whether the area is
finite depends on how fast they vanish. The fence is the upper limit `R`, and the paint is the
integral up to it.

![Two panels. Left: a painter rolls paint under the curve 1 over x squared towards the horizon, with a single paint can beside him, and says that one can is enough however far he goes. Right: a second painter under the curve 1 over x stands among a growing pile of empty cans and says that he keeps running out of paint.](CA%20-%2006C%20-%20Comic.svg)

The lesson has two cycles. The first treats improper integrals as limits. The second decides
convergence by comparison. A last section shows how the antiderivative at both ends can give a
finite number for an integral that diverges.

## Improper integrals as limits

**Read:** CLP-2,
[section 1.12](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_improp_int.html), subsections
1.12.1 and 1.12.2. Study them before going on.

**Key idea.**

- `∫ₐ^∞ f dx` is the limit of `∫ₐ^R f dx` as `R → ∞`. When `f` blows up at `a`, `∫ₐ^b f dx` is
  the limit of `∫ₜ^b f dx` as `t → a⁺` (CLP-2, Definitions 1.12.4 and 1.12.6). The integral
  converges when the limit exists and is finite, and diverges otherwise.
- When both ends are infinite, or there is a singularity inside the interval, split the interval.
  Every piece must converge on its own.
- The *p-integrals* are the yardsticks. `∫₁^∞ dx/xᵖ` converges exactly when `p > 1`, and its value
  is `1/(p - 1)`. `∫₀¹ dx/xᵖ` converges exactly when `p < 1`, and its value is `1/(1 - p)`
  (Examples 1.12.8 and 1.12.9). With `p = 1` both diverge.
- In Leonardo, `integral` accepts an `inf` bound or a singular end, and answers the limit. It gives
  a value when the integral converges, and `inf` when it diverges to infinity. Where it leaves the
  integral unevaluated, take the antiderivative and its `limit`, as the definition does.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes
answers with the fewest brackets ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What is the area under `1/(1 + x²)` from `0` all the way to infinity? CLP-2's Example 1.12.3
integrates this function from `a` to infinity, and we take `a = 0`. `integral` accepts the `inf`
bound directly. The definition is a limit, so the block also follows the definition step by step.
It finds the antiderivative `F`, its limit at infinity and its value at `0`. Then it tabulates
`∫₀^R = arctan R` for `R = 10, 100, …, 10⁵`. *Predict* the value:

```scala mdoc:passthrough
lesson.show("integral(1/(1 + x^2), x, 0, inf)", "integral(1/(1 + x^2), x)",
            "F(x) := atan(x)", "limit(F(x), x, inf)", "F(0)", "tabulate(atan(10^k), k, 1, 5)")
```

The integral is `π/2 - 0 = π/2 ≈ 1.5708`. Leonardo prints it as a decimal, with a note, and the
values in the table climb towards it. Over the whole line, Example 1.12.13 splits the integral at
`0`. Both halves converge, and the total is `π`:

```scala mdoc:passthrough
lesson.show("limit(F(x), x, inf) - limit(F(x), x, -inf)", "integral(1/(1 + x^2), x, -inf, inf)")
```

What happens when the integrand blows up instead? Example 1.12.5 integrates `1/x` from `0` to
`1`, and `1/x` blows up at `0`. From `t` to `1` the integral is `-ln t`. Its one-sided limit at
`0` is the integral:

```scala mdoc:passthrough
lesson.show("integral(1/x, x, 0, 1)", "limit(-ln(t), t, 0, +)")
```

Both answers are `inf`, so the integral diverges. The p-integrals of Example 1.12.8 all come from
one antiderivative, `x^(1-p)/(1 - p)` for `p ≠ 1`. So `∫₁^R dx/xᵖ = (R^(1-p) - 1)/(1 - p)`.
*Predict* its limit for `p = 2`, `p = 3` and `p = 1/2`:

```scala mdoc:passthrough
lesson.show("integral(x^(-p), x)", "integral(1/x^2, x, 1, inf)", "integral(1/x^3, x, 1, inf)",
            "integral(1/x^(1/2), x, 1, inf)")
```

For `p = 2` and `p = 3`, the formula `1/(p - 1)` gives `1` and `1/2`. For `p = 1/2` the integral
up to `R` is `2√R - 2`, which grows without bound. Near `0` the roles swap (Example 1.12.9). For
`p = 1/2`, `∫ₜ¹ dx/√x` is `2 - 2√t`, which tends to `2`:

```scala mdoc:passthrough
lesson.show("limit(2 - 2*t^(1/2), t, 0, +)", "integral(1/x^(1/2), x, 0, 1)")
```

**Your turn.**

1. *By hand, then check.* Compute `∫₀^∞ x·e^(-x) dx`.
2. *With the tool.* The *Gamma function* of Example 1.12.15 is `Γ(t) = ∫₀^∞ x^(t-1) e^(-x) dx`.
   Compute `Γ(5) = ∫₀^∞ x⁴e^(-x) dx`, and compare it with `4!` and with Leonardo's `Gamma(5)`.
   The link below opens the REPL with the integrand defined as `f`.
3. *Explain why.* For every `R`, `∫₋ᵣ^R x/(x² + 1) dx = 0`. Yet CLP-2 says that
   `∫₋∞^∞ x/(x² + 1) dx` diverges. Why? (CLP-2, section 1.12, exercise 14.)

```scala mdoc:passthrough
lesson.prepare("f := x^4*exp(-x)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `1`. Integrating by parts gives the antiderivative `-x·e^(-x) - e^(-x)`. It tends to `0` as
`x → ∞`, because `eˣ` grows faster than `x`, and at `0` it is `-1`. Leonardo finds the limit, and
the improper integral directly:

```scala mdoc:passthrough
lesson.show("integral(x*exp(-x), x)", "limit(-x*exp(-x) - exp(-x), x, inf)",
            "integral(x*exp(-x), x, 0, inf)")
```

**2.** `Γ(5) = 24 = 4!`. Four integrations by parts give the antiderivative. It tends to `0` at
infinity and is `-24` at `0`:

```scala mdoc:passthrough
lesson.show("integral(f, x)", "integral(f, x, 0, inf)", "Gamma(5)")
```

Each step up needs one more integration by parts, and that gives `Γ(n + 1) = n·Γ(n)`. So
`Γ(n) = (n - 1)!`, and the Gamma function extends the factorial.

**3.** By definition, `∫₋∞^∞` splits at a point, and each half must converge on its own. Here
`∫₀^R x/(x² + 1) dx = ln(R² + 1)/2`, which grows without bound, so the integral diverges. The
symmetric limits cancel two infinite areas against each other. Take the upper limit to `2R`
instead, and the same procedure gives `ln 2`, not `0`. A limit that depends on how the ends move
is not a value. Leonardo agrees. The half from `0` is `inf`, and Leonardo leaves the whole line
unevaluated rather than answer `0`:

```scala mdoc:passthrough
lesson.show("integral(x/(x^2 + 1), x, -10, 10)", "integral(x/(x^2 + 1), x, 0, inf)",
            "integral(x/(x^2 + 1), x, -inf, inf)")
```

</details>

## Convergence by comparison

**Read:** CLP-2,
[section 1.12](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_improp_int.html), subsection
1.12.3. Study it before going on.

**Key idea.**

- *Comparison* (CLP-2, Theorem 1.12.17): if `|f| ≤ g` and `∫ₐ^∞ g` converges, then `∫ₐ^∞ f`
  converges too. If `f ≥ g ≥ 0` and `∫ₐ^∞ g` diverges, then `∫ₐ^∞ f` diverges too.
- *Limiting comparison* (Theorem 1.12.22): take positive `f` and `g`. If `f/g` tends to a finite
  nonzero limit, the two integrals converge or diverge together. For `g`, take the power of `x`
  that dominates `f`, and compare with a p-integral.
- Only the tail decides (Theorem 1.12.20). Where the integral starts does not change whether it
  converges.
- A comparison decides convergence, not the value. The value then comes from an ordinary integral
  over a long enough interval, with the tail bounded by the comparison. It can also come from
  `integral` with an `inf` bound, when Leonardo answers it.
- `limit(f/g, x, inf)` computes the limit that the limiting comparison needs.

**Worked example.** What can we do when there is no antiderivative to evaluate? CLP-2's Example
1.12.18, `∫₁^∞ e^(-x²) dx`, has no elementary antiderivative. For `x ≥ 1` we have `x² ≥ x`, so
`e^(-x²) ≤ e^(-x)`. And `∫₁^∞ e^(-x) dx = 1/e` converges. *Predict* how much the tail beyond `10`
can add, then compute the integral up to `10`:

```scala mdoc:passthrough
lesson.show("integral(exp(-x), x, 1, inf)", "integral(exp(-x^2), x, 1, 10)", "exp(-10)",
            "integral(exp(-x^2), x, 1, inf)")
```

The comparison integral is `0 - (-1/e) = 1/e ≈ 0.36788`. So `∫₁^∞ e^(-x²) dx` converges, and it
is at most that. The same comparison bounds the tail beyond `10` by `∫₁₀^∞ e^(-x) dx = e^(-10)`,
which is about `5·10⁻⁵`. So the value is `0.1394` to four decimals, as in the book. The improper
integral on the last line agrees.

Next come two integrals that a limiting comparison settles. In Example 1.12.21,
`∫₁^∞ √x/(x² + x) dx`, the integrand behaves like `√x/x² = 1/x^(3/2)` for large `x`. In Example
1.12.23, `∫₁^∞ (x + sin x)/(e^(-x) + x²) dx`, it behaves like `x/x² = 1/x`. *Predict* the
verdicts, then compute the two limits:

```scala mdoc:passthrough
lesson.show("limit(x^(1/2)/(x^2 + x)/(1/x^(3/2)), x, inf)",
            "limit((x + sin(x))/(exp(-x) + x^2)/(1/x), x, inf)")
```

Both limits are `1`, printed as the decimal `1.0`. The first integral converges, like the
p-integral with `p = 3/2 > 1`. The second diverges, like the one with `p = 1`, even though its
integrand tends to `0`.

**Your turn.**

1. *By hand, then check.* Does `∫₁^∞ dx/√(4x² - x)` converge? (CLP-2, section 1.12, exercise 8.)
2. *With the tool.* Show that `∫₂^∞ dt/(t⁴ - 1)` converges. Then compute it from its
   antiderivative, which you find by partial fractions as in CA 06B. (CLP-2, section 1.12,
   exercise 20.) The link below opens the REPL with the integrand defined as `f`.
3. *Explain why.* For `x > 0`, `1/(x² + √x) ≤ 1/x²`. Why does that not settle
   `∫₀^∞ dx/(x² + √x)`, and what does? (CLP-2, section 1.12, exercise 9.)

```scala mdoc:passthrough
lesson.prepare("f := 1/(t^4 - 1)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** No. For large `x`, `√(4x² - x)` behaves like `2x`, so the integrand behaves like
`1/(2x)`. The limit of its ratio to `1/x` is `1/2`, which is finite and nonzero. And `∫₁^∞ dx/x`
diverges.

```scala mdoc:passthrough
lesson.show("limit((1/(4*x^2 - x)^(1/2))/(1/x), x, inf)")
```

**2.** It converges, to `-π/4 + ½ arctan 2 + ¼ ln 3 ≈ 0.04283`. The ratio to `1/t⁴` tends to
`1`, and `∫₂^∞ dt/t⁴` converges (`p = 4`). Leonardo leaves the improper integral unevaluated
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). The antiderivative is
`¼ ln(t - 1) - ¼ ln(t + 1) - ½ arctan t`. As written, its limit at infinity is `∞ - ∞`. So join
the logarithms into `¼ ln((t - 1)/(t + 1))`, which tends to `¼ ln 1 = 0`. Meanwhile
`-½ arctan t → -π/4`. Subtract the antiderivative's value at `2`. Then compare with the integral
on `[2, 50]`, whose tail is below `∫₅₀^∞ dt/(t⁴ - t⁴/2) < 10⁻⁵`:

```scala mdoc:passthrough
lesson.show("limit(f/(1/t^4), t, inf)", "integral(f, t, 2, inf)", "integral(f, t)",
            "J(t) := 1/4*ln((t - 1)/(t + 1)) - 1/2*atan(t)", "limit(J(t), t, inf) - J(2)",
            "integral(f, t, 2, 50)")
```

**3.** The bound `1/x²` is no help near `0`, where `∫₀¹ dx/x²` diverges. A comparison needs a
convergent `g` on the whole interval. So split at `1`. Near `0` the integrand behaves like `1/√x`,
and `∫₀¹ dx/√x` converges (`p = 1/2 < 1`). Near infinity it behaves like `1/x²`, which converges
(`p = 2 > 1`). Both pieces converge, so the integral does:

```scala mdoc:passthrough
lesson.show("limit(1/(x^2 + x^(1/2))/(1/x^(1/2)), x, 0, +)",
            "limit(1/(x^2 + x^(1/2))/(1/x^2), x, inf)")
```

</details>

## Where the habit fails

The habit is to evaluate the antiderivative at both ends. CLP-2's Example 1.12.2 integrates `1/x²`
over `[-1, 1]`. The antiderivative `-1/x` at both ends gives `-1 - 1 = -2`. That is a negative
area under a positive function. *Predict* what Leonardo does with the integral, and with the same
function over `[-1, 2]`:

```scala mdoc:passthrough
lesson.show("G(x) := -1/x", "G(1) - G(-1)", "integral(1/x^2, x, -1, 1)",
            "integral(1/x^2, x, -1, 2)", "integral(1/x^2, x, 0, 1)")
```

Leonardo returns both integrals unevaluated. The reason is that `1/x²` blows up at `0`, inside
both intervals, and the fundamental theorem needs an integrand that is continuous on the whole
interval. So split at `0`. `∫₀¹ dx/x²` is a p-integral with `p = 2 ≥ 1`, and Leonardo answers
`inf`. One divergent piece is enough, so both integrals diverge. Find the singularities first,
split there, and let every piece converge on its own.

## Recall

Close this page and write down, without looking:

1. the definition of `∫ₐ^∞ f dx` and of an integral whose integrand blows up at an end;
2. for which `p` the integrals `∫₁^∞ dx/xᵖ` and `∫₀¹ dx/xᵖ` converge;
3. the two comparison tests, and how to choose the comparison function.

<details markdown="1">
<summary>Compare with</summary>

1. `∫ₐ^∞ f dx` is the limit of `∫ₐ^R f dx` as `R → ∞`. At a bad end, the integral is the limit of
   `∫ₜ^b f dx` as `t` tends to that end from inside. When both ends are bad, or a bad point is
   inside, split the interval: every piece must converge.
2. `∫₁^∞` converges for `p > 1`, to `1/(p - 1)`. `∫₀¹` converges for `p < 1`, to `1/(1 - p)`.
   With `p = 1`, neither converges.
3. The direct test: an integrand smaller than a convergent one converges, and an integrand larger
   than a divergent one diverges. The limiting test: if `f/g` has a finite nonzero limit, `∫f` and
   `∫g` behave alike. For `g`, take the dominant power of `x` at the bad end, which gives a
   p-integral.

</details>

## Mixed practice

1. Compute `∫₁^∞ dx/x³`.
2. Compute `∫₀¹ ln x dx`.
3. Compute `∫₁^∞ ln x/x² dx`. (APEX, Example 6.8.8.)
4. Does `∫₋₂² dx/(x + 1)^(4/3)` converge? (CLP-2, section 1.12, exercise 7.)
5. Compute `∫₁^∞ dx/(x² + x)`.

Work them on paper first, then in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** `1/2`. This is the p-integral with `p = 3`: `∫₁^R dx/x³ = 1/2 - 1/(2R²)`.

```scala mdoc:passthrough
lesson.show("limit(1/2 - 1/(2*R^2), R, inf)", "integral(1/x^3, x, 1, inf)")
```

**2.** `-1`. The integrand blows up at `0`. The antiderivative is `x ln x - x` (CA 06A). It is `-1`
at `1`, and it tends to `0` as `x → 0⁺`:

```scala mdoc:passthrough
lesson.show("integral(ln(x), x)", "limit(t*ln(t) - t, t, 0, +)", "integral(ln(x), x, 0, 1)")
```

**3.** `1`. Integrate by parts with `u = ln x` and `dv = dx/x²`. The antiderivative is
`-ln x/x - 1/x`. It is `-1` at `1`, and it tends to `0` at infinity, since `ln x/x → 0` by
l'Hôpital's rule (CA 03D). Leonardo finds that limit, and the integral:

```scala mdoc:passthrough
lesson.show("limit(ln(x)/x, x, inf)", "integral(ln(x)/x^2, x, 1, inf)")
```

**4.** No. The integrand blows up at `-1`, inside the interval, so split there. On `[-1, 2]` the
antiderivative `-3(x + 1)^(-1/3)` gives `∫ₜ² = 3(t + 1)^(-1/3) - 3·∛(1/3)`. The first term grows
without bound as `t → -1⁺`. One divergent piece is enough:

```scala mdoc:passthrough
lesson.show("integral((x + 1)^(-4/3), x)", "limit(3/(x + 1)^(1/3), x, -1, +)",
            "integral((x + 1)^(-4/3), x, -1, 2)")
```

**5.** `ln 2`. Leonardo leaves this improper integral unevaluated. The antiderivative
`ln(x/(x + 1))` comes from warm-up 2. It tends to `ln 1 = 0`, since `x/(x + 1) → 1`, and at `1`
it is `ln(1/2)`:

```scala mdoc:passthrough
lesson.show("integral(1/(x^2 + x), x, 1, inf)", "limit(x/(x + 1), x, inf)",
            "L(x) := ln(x/(x + 1))", "limit(L(x), x, inf) - L(1)", "ln(2)")
```

</details>

## More practice

Try CLP-2's exercises in
[subsection 1.12.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_improp_int.html) (stage
2, exercises 6 to 16), and APEX's exercises at the end of
[6.8](https://opentext.uleth.ca/apex-calculus/sec_improper_integration.html).

## Next

[CA 07A](../07a/) turns from integrals to sequences and series, which are sums of infinitely many
terms. The question of this lesson returns there. Like an improper integral, a series can have
terms that tend to `0` and still diverge. In [CA 07B](../07b/) the p-integrals become the
yardstick of the integral test.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their integrals from CLP-2: Examples
1.12.2, 1.12.3, 1.12.5, 1.12.8, 1.12.9, 1.12.13, 1.12.15, 1.12.18, 1.12.21 and 1.12.23, and
exercises 7, 8, 9, 14 and 20 of section 1.12. One exercise takes its integral from Hartman et
al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)), Example 6.8.8.
**Changes:** the limits and integrals are computed with Leonardo; Example 1.12.3 is taken with
`a = 0`; the p-integrals are evaluated for particular `p`; Example 1.12.15 is computed for
`t = 5`; Example 1.12.2 is also taken over `[-1, 2]`; and the prose is this course's own. No
passage of either book is reproduced. The warm-up, exercise 1 of the first cycle and mixed
practice 1, 2 and 5 are the course's own. The comic is the course's own, set in Comic Neue
(SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
