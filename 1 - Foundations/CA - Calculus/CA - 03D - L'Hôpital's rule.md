---
title: "CA 03D - L'Hôpital's rule"
permalink: /ca/03d/
nav_order: 11
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 03D - L'Hôpital's rule

**Goal:** compute limits of indeterminate forms with l'Hôpital's rule, and check each one from a
second direction, by Taylor polynomials or by `limit`.

**Before you start**

- **Prerequisites:** [CA 03C](../03c/) (Taylor polynomials, for the second route) and
  [CA 01A](../01a/) (limits).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 3.7, L'Hôpital's Rule, Indeterminate Forms](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_4_7.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [6.7, L'Hospital's Rule](https://opentext.uleth.ca/apex-calculus/sec_lhopitals_rule.html).
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and twenty
  for the warm-up, the recall and the mixed practice.

**You will use:** no new command. Three commands you know do the work:
[`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits),
[`maclaurin`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#series-expansions) and
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Write the Maclaurin polynomial of order 3 of `sin x`. ([CA 03C](../03c/))
2. The error of the Maclaurin polynomial of order `n` of `eˣ` at `x = 1` is at most `3/(n + 1)!`.
   What does that bound give for `n = 4`? ([CA 03C](../03c/))
3. Compute the limit of `(x² - 1)/(x - 1)` as `x → 1`. ([CA 01A](../01a/))

<details markdown="1">
<summary>Answers</summary>

1. `x - x³/6`. The derivatives of `sin x` at `0` run `0, 1, 0, -1`, and `-1/3!` is `-1/6`.
2. `3/5! = 1/40 = 0.025`. So the polynomial of order 4 gives `e` to within `0.025`.
3. `2`. The top factors as `(x - 1)(x + 1)`, so for `x ≠ 1` the ratio is `x + 1`. That tends to
   `2`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What does a ratio do when its top and its bottom both vanish? That is the question a limit of the
form `0/0` asks. In [CA 01A](../01a/) factoring settled `(x² - 1)/(x - 1)`. But `sin x/sin 2x`
cannot be factored. L'Hôpital's rule settles such limits with derivatives. The Taylor polynomials
of [CA 03C](../03c/) then check them from a second direction.

Think of two runners who cross the finish line at the same instant. At that instant both have
zero metres to go. The ratio of their distances to the line is `0/0`, and that says nothing. A
moment before, the ratio is not empty. Both reach the line together, so the runner who is twice as
fast is twice as far from it. The ratio of what is left therefore tends to the ratio of their
speeds. That is l'Hôpital's rule. The distances are `f` and `g`, and the speeds are `f'` and `g'`:
when `f` and `g` both reach `0` at `a`, the ratio `f/g` near `a` is the ratio `f'/g'`.

![Two panels. Left: two stick figures cross a finish line side by side, and one says: both 0 m to go, so 0/0? Right: the same runners one second earlier, the fast one 2 m from the line at 2 m/s and the slow one 1 m from it at 1 m/s; a referee says: just before the line the gaps are 2 m and 1 m, in the ratio of the speeds, 2. The caption says that when two quantities reach 0 together, the ratio of what is left tends to the ratio of their speeds, and that this is l'Hôpital's rule, lim f/g = f'(a)/g'(a).](CA%20-%2003D%20-%20Comic.svg)

The lesson has one cycle, l'Hôpital's rule. It covers the `0/0` and `∞/∞` forms, and then the
forms that we rewrite into them. "Where the habit fails" then shows a table of values that misleads on a
limit at infinity.

## L'Hôpital's rule

**Read:** CLP-1, [section 3.7](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_4_7.html).
Study it before going on.

**Key idea.**

- Suppose `f(x) → 0` and `g(x) → 0` as `x → a`. Then the limit of `f/g` is a `0/0`
  *indeterminate form* (CLP-1, Definition 3.7.1). When `g'(a) ≠ 0`, `lim f/g = f'(a)/g'(a)`. More
  generally, `lim f/g = lim f'/g'` when the second limit exists (Theorem 3.7.2). The same holds
  for `∞/∞`, and at `±∞`.
- The other forms are rewritten first. `0·∞` and `∞ - ∞` become a quotient. For `1^∞`, `0⁰` and
  `∞⁰`, take the logarithm, since `f^g = e^(g·ln f)`.
- There is a second route. Replace `f` and `g` by their Taylor polynomials about `a`, and compare
  the lowest powers. It is the tailor's view of the rule, from [CA 03C](../03c/).
- `limit` answers some forms exactly, some in decimals, and leaves others as written
  ([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). The rule and the Taylor route
  check it from a second direction.
- The usual trap: the rule applies only to an indeterminate form. Check the form before you
  differentiate. Then differentiate the top and the bottom separately, not the quotient.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The second setting is the
display that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What is the limit of `sin x/sin 2x` as `x → 0`? It is a `0/0` form (CLP-1's Example 3.7.4).
*Predict* the limit from the slopes at `0`, then compare the rule with `limit`:

```scala mdoc:passthrough
lesson.show("derive(sin(x), x)/derive(sin(2*x), x)", "x := 0", "derive(sin(x), x)/derive(sin(2*x), x)",
            "unset x", "limit(sin(x)/sin(2*x), x, 0)")
```

CLP-1's Example 3.7.6, `sin(x²)/(1 - cos x)`, needs the rule twice. The Taylor route sees the
answer at once. The top starts with `x²` and the bottom with `x²/2`, so the limit is `2`.

```scala mdoc:passthrough
lesson.show("limit(sin(x^2)/(1 - cos(x)), x, 0)", "maclaurin(sin(x^2), x, 4)",
            "maclaurin(1 - cos(x), x, 4)")
```

Now a `0⁰` form, CLP-1's Example 3.7.22. We write `xˣ = e^(x·ln x)`. Here `x·ln x` is a `0·∞`
form, and its limit at `0⁺` is `0` (Example 3.7.15). So `xˣ → e⁰ = 1`:

```scala mdoc:passthrough
lesson.show("limit(x*ln(x), x, 0, +)", "limit(x^x, x, 0, +)")
```

**Your turn.**

1. *By hand, then check.* Compute the limit of `(1 - cos x)/sin²x` as `x → 0`. (CLP-1, section
   3.7, exercise 11.)
2. *With the tool.* Compute the limit of `(x - x·cos x)/(x - sin x)` as `x → 0` by the Taylor
   route, and check it with `limit`. (CLP-1, section 3.7, exercise 8.)
3. *Explain why.* `limit(ln(x)/x, x, inf)` answers `0`. Why may the rule be applied here? How
   does it reach the same answer? (CLP-1, Example 3.7.11.)

<details markdown="1">
<summary>Solutions</summary>

**1.** The limit is `1/2`. The form is `0/0`. The rule gives `sin x/(2·sin x·cos x)`. For
`x ≠ 0` that is `1/(2·cos x)`, which tends to `1/2`:

```scala mdoc:passthrough
lesson.show("limit((1 - cos(x))/sin(x)^2, x, 0)")
```

**2.** The limit is `3`. The top starts with `x³/2` and the bottom with `x³/6`, and their ratio
is `3`. The rule needs three rounds of differentiation to get there:

```scala mdoc:passthrough
lesson.show("maclaurin(x - x*cos(x), x, 5)", "maclaurin(x - sin(x), x, 5)",
            "limit((x - x*cos(x))/(x - sin(x)), x, 0)")
```

**3.** The rule applies because both `ln x` and `x` tend to `∞`. That is an `∞/∞` form. The ratio
of the derivatives is `(1/x)/1 = 1/x`, which tends to `0`. So `ln x` grows more slowly than `x`.
Leonardo writes that ratio unsimplified, as `1/x/1`:

```scala mdoc:passthrough
lesson.show("limit(ln(x)/x, x, inf)", "derive(ln(x), x)/derive(x, x)", "limit(1/x, x, inf)")
```

</details>

## Where the habit fails

A table of values is a good way to guess a limit, and CA 01A used it often. But it fails when the
interesting behaviour starts late. CLP-1's Example 3.7.16 says that `xⁿ·e^(-x) → 0` as `x → ∞`,
for every `n`. *Predict* what a table of `n¹⁰/eⁿ` for `n = 1, …, 10` suggests.

```scala mdoc:passthrough
lesson.show("tabulate(n^10/exp(n), n, 1, 10)")
```

The values climb to almost half a million. The table seems to say "to infinity". Let's look
further out, in steps of ten. There the exponential takes over:

```scala mdoc:passthrough
lesson.show("tabulate((10*j)^10/exp(10*j), j, 1, 6)", "limit(x^10/exp(x), x, inf)")
```

The rule, applied ten times, settles it. Each round lowers the power of `x` by one and leaves
`eˣ`, until `10!/eˣ → 0`. **A table shows where the values are; only an argument, or a limit,
says where they are going.**

## Recall

Close this page and write down, without looking:

1. l'Hôpital's rule, and when it applies;
2. how to handle `0·∞`, `∞ - ∞`, `1^∞`, `0⁰` and `∞⁰`;
3. the Taylor route to a `0/0` limit;
4. why a table of values can mislead about a limit.

<details markdown="1">
<summary>Compare with</summary>

1. For a `0/0` or `∞/∞` form, `lim f/g = lim f'/g'` when the second limit exists. Check the form
   first.
2. Rewrite `0·∞` and `∞ - ∞` as a quotient. For the powers, take the logarithm, find the limit
   of `g·ln f`, and exponentiate.
3. Replace the top and the bottom by their Taylor polynomials about `a`. The ratio of their
   lowest terms gives the limit.
4. A table shows only the values it computes. The behaviour that decides the limit may start
   further out: `n¹⁰/eⁿ` climbs for ten steps before the exponential wins.

</details>

## Mixed practice

1. Compute the limit of `(3ˣ - 1)/x` as `x → 0`. (After CLP-1, Example 3.7.5.)
2. Compute the limit of `(eˣ - 1 - x)/x²` as `x → 0` by the Taylor route.
3. Compute the limit of `x^(1/x)` as `x → ∞`, an `∞⁰` form.
4. From [CA 02C](../02c/): compute the limit of `ln(cos x)/x²` as `x → 0`, by the rule and by the
   Taylor route.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The limit is `ln 3 ≈ 1.0986`. The rule gives `3ˣ·ln 3/1` at `0`:

```scala mdoc:passthrough
lesson.show("limit((3^x - 1)/x, x, 0)", "ln(3)")
```

**2.** The limit is `1/2`, because the top starts with `x²/2`.

```scala mdoc:passthrough
lesson.show("maclaurin(exp(x) - 1 - x, x, 3)", "limit((exp(x) - 1 - x)/x^2, x, 0)")
```

**3.** The limit is `1`. We write `x^(1/x) = e^(ln(x)/x)`. By Your turn 3, `ln(x)/x → 0`, so the
limit is `e⁰`:

```scala mdoc:passthrough
lesson.show("limit(x^(1/x), x, inf)")
```

**4.** The limit is `-1/2`. By the rule, the chain rule gives `-tan x/(2x)`. That is again `0/0`,
and one more round gives `-sec²x/2 → -1/2`. By Taylor, `ln(cos x)` starts with `-x²/2`:

```scala mdoc:passthrough
lesson.show("maclaurin(ln(cos(x)), x, 4)", "limit(ln(cos(x))/x^2, x, 0)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 3.7](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_4_7.html) (subsection 3.7.4).

## Next

This lesson used derivatives to settle limits. [CA 03E](../03e/) uses the first and second
derivatives to find where a function is largest and smallest. [CA 03F](../03f/) uses them to
sketch its graph.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples 3.7.4,
3.7.5, 3.7.6, 3.7.11, 3.7.15, 3.7.16 and 3.7.22, and exercises 8 and 11 of section 3.7.
**Changes:** the computations are done with Leonardo, and each limit is checked by a second
route; Example 3.7.5 is taken with `q = 3`; and the prose is this course's own. No passage of the
book is reproduced. The warm-up and mixed practice 3 and 4 are the course's own. The comic is the
course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
