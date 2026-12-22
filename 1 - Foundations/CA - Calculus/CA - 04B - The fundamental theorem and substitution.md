---
title: "CA 04B - The fundamental theorem and substitution"
permalink: /ca/04b/
nav_order: 15
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 04B - The fundamental theorem and substitution

**Goal:** evaluate a definite integral exactly as `F(b) - F(a)` from an antiderivative, tell when
the fundamental theorem does not apply, and find antiderivatives by substitution, by hand where
Leonardo cannot.

**Before you start**

- **Prerequisites:** [CA 04A](../04a/) (antiderivatives and Riemann sums) and
  [CA 02C](../02c/) (the chain rule, which substitution runs backwards).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 1.3, The fundamental theorem of calculus](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_fundamental.html),
  subsection 1.3.1, and
  [section 1.4, Substitution](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_subs.html),
  subsection 1.4.1.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [5.4](https://opentext.uleth.ca/apex-calculus/sec_FTC.html) (the fundamental theorem) and
  [6.1](https://opentext.uleth.ca/apex-calculus/sec_substitution.html) (substitution).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`integral(f, x)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration)
and [`consolidate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment) for
`F(b) - F(a)`, against
[`integral(f, x, a, b)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Give an antiderivative of `x² + cos(x)`.
2. What is `∫₋₁¹ x³ dx`, and why, without computing an antiderivative?
3. Differentiate `e^(x²)`.

<details markdown="1">
<summary>Answers</summary>

1. `x³/3 + sin(x)`, or the same plus any constant.
2. `0`. `x³` is odd and the interval is symmetric about 0, so the signed areas cancel.
3. `2x·e^(x²)`, by the chain rule.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

In [CA 04A](../04a/) you met the definite integral as a limit of Riemann sums. You also met
Leonardo's `integral(f, x, a, b)`, which computes it. Is there a way to get the exact value
without any sum? The fundamental theorem of calculus joins the integral to antiderivatives: if
`F' = f`, then `∫ₐᵇ f(x) dx = F(b) - F(a)`. There is no sum, no limit, and no rounding. When the
antiderivative is exact, so is the integral. This is why the course finds antiderivatives at all.
Substitution, the chain rule run backwards, is the first technique for finding them.

Think of a car trip. You can estimate the distance by reading the speedometer every minute, and
adding up speed times one minute. That is a Riemann sum, and Simpson's rule is a cleverer way of
doing the same. Or you can read the odometer when you leave and when you arrive, and subtract. The
odometer is an antiderivative of the speed, and the subtraction is exact.

![Two panels. Left: in a car, a passenger with a clipboard writes down the speedometer reading every minute and says the distance is about the sum of speed times a minute. Right: the driver taps the odometer and says to read it at the start and at the end and subtract, which is the distance exactly.](CA%20-%2004B%20-%20Comic.svg)

The lesson has two cycles: the fundamental theorem, then substitution. A last section shows a
case where subtracting the two readings gives nonsense.

## The fundamental theorem

**Read:** CLP-2,
[section 1.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_fundamental.html), subsection
1.3.1. Study it before going on.

**Key idea.**

- **Part 1:** let `f` be continuous on `[a, b]`. Then the area function `A(x) = ∫ₐˣ f(t) dt` has
  `A'(x) = f(x)` (CLP-2, Theorem 1.3.1). So every continuous function has an antiderivative, even
  one with no formula, such as `e^(-t²)`.
- **Part 2:** if `F' = f` and `f` is continuous on `[a, b]`, then `∫ₐᵇ f(x) dx = F(b) - F(a)`.
  Any antiderivative will do, because the constant cancels.
- **Two routes in Leonardo.** `integral(f, x, a, b)` answers the definite integral directly.
  `F(b) - F(a)` takes the antiderivative `integral(f, x)` and reads it at each end. You bind `x`,
  freeze each reading with `consolidate`, then `unset x` and subtract. Both routes are exact when
  the value is a fraction.
- An irrational value, such as `ln(2)` or `cos(2)`, is carried to 30 digits and shown as a
  decimal ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). So both routes then
  print decimals, but correct ones.
- The usual trap is the hypothesis. `f` must be continuous on the whole of `[a, b]`.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The second setting is the
display that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-2's Example 1.3.18 computes `∫₀³ (2x³ + 7x - 2) dx`. We define `F` from the antiderivative
and read it at each end. Binding `x` turns the definition into a number
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). `consolidate` keeps that number
when `x` moves on. *Predict* `F(3) - F(0)`.

```scala mdoc:passthrough
lesson.show("F := integral(2*x^3 + 7*x - 2, x)", "F", "x := 3", "Fb := consolidate(F)", "x := 0",
            "Fa := consolidate(F)", "unset x", "Fb - Fa", "integral(2*x^3 + 7*x - 2, x, 0, 3)")
```

Both routes give 66.

Now let's do the same for `∫₀¹ √x dx`. Its integrand has an infinite slope at 0, where a
numerical rule struggles. *Predict* what each route prints.

```scala mdoc:passthrough
lesson.show("S := integral(x^(1/2), x)", "S", "x := 1", "Sb := consolidate(S)", "x := 0",
            "Sa := consolidate(S)", "unset x", "Sb - Sa", "integral(x^(1/2), x, 0, 1)")
```

Both give `2/3` exactly. **This is what the rest of the course relies on: the exact value of a
definite integral comes from an antiderivative read at both ends.** `integral(f, x, a, b)`
answers exactly whenever it has an antiderivative and the value is a fraction.

What if the antiderivative has no formula? Part 1 needs none. CLP-2's Example 1.3.4
differentiates `A(x) = ∫₀ˣ e^(-t²) dt`, and the theorem says `A'(x) = e^(-x²)`. Leonardo has no
exact value for `A`, but it computes `A` at any number. So we define `A` as a function
([CA 02A](../02a/)). The difference quotient at `x = 1`, with `h = 1/1000`, should be close to
`e⁻¹`:

```scala mdoc:passthrough
lesson.show("A(x) := integral(exp(-t^2), t, 0, x)", "A(1)", "(A(1 + 1/1000) - A(1))*1000", "exp(-1)")
```

The quotient, `0.36751`, is within `h` of `e⁻¹ = 0.36788`, as a difference quotient should be
([CA 02A](../02a/)).

**Your turn.**

1. *By hand, then check.* Evaluate `∫₀² (x³ + sin(x)) dx`. (CLP-2, section 1.3, exercise 20.)
2. *With the tool.* Evaluate `∫₁² (x² + 2)/x² dx` both ways. (CLP-2, section 1.3, exercise 21.)
3. *Explain why.* `∫₋₂⁻¹ dx/x = -log 2` (CLP-2, Example 1.3.14). Leonardo's antiderivative is
   `ln(x)`, not `log|x|`, and `ln` of a negative number is complex. Read `ln(x)` at `-1` and
   `-2`. Why does `F(-1) - F(-2)` still come out right?

The integrands of exercises 1 and 2 are defined as `f` and `g` in the exercise link:

```scala mdoc:passthrough
lesson.prepare("f := x^3 + sin(x)", "g := (x^2 + 2)/x^2")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `5 - cos(2) ≈ 5.41615`. An antiderivative is `x⁴/4 - cos(x)`. It is worth `4 - cos(2)` at
2 and `-1` at 0. `cos(2)` is irrational, so every route prints the same decimal:

```scala mdoc:passthrough
lesson.show("P := integral(f, x)", "P", "x := 2", "Pb := consolidate(P)", "x := 0",
            "Pa := consolidate(P)", "unset x", "Pb - Pa", "5 - cos(2)", "integral(f, x, 0, 2)")
```

**2.** Exactly 2. The integrand is `1 + 2/x²`, with antiderivative `x - 2/x`. That is worth 1 at
2 and `-1` at 1. Both routes give 2:

```scala mdoc:passthrough
lesson.show("Q := integral(g, x)", "Q", "x := 2", "Qb := consolidate(Q)", "x := 1",
            "Qa := consolidate(Q)", "unset x", "Qb - Qa", "integral(g, x, 1, 2)")
```

**3.** For negative `x`, `ln(x) = log|x| + πi`. The imaginary part `πi` is the same at both ends,
so it cancels in the difference. What is left is `log 1 - log 2 = -log 2`. So `ln(x)` is an
antiderivative of `1/x` on the negative numbers too, but a complex one. The book's `log|x|` keeps
everything real. The difference would not come out right across 0, where `1/x` is not
continuous. The block shows the definite integral, then the two readings of `ln`:

```scala mdoc:passthrough
lesson.show("integral(1/x, x, -2, -1)", "ln(-1)", "ln(-2)")
```

</details>

## Substitution

**Read:** CLP-2, [section 1.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_subs.html),
subsection 1.4.1. Study it before going on.

**Key idea.**

- Substitution is the chain rule run backwards: `∫ f(u(x))·u'(x) dx = ∫ f(u) du`. You put `u(x)`
  back at the end (CLP-2, Theorem 1.4.2).
- In a definite integral, change the limits too. `x = a` becomes `u = u(a)`, and `x = b` becomes
  `u = u(b)` (Theorem 1.4.6). Then there is nothing to put back.
- A linear inner function only divides by its slope: `∫ f(ax + b) dx = F(ax + b)/a`
  (Theorem 1.4.10).
- Leonardo finds many substitutions itself. It even finds one where a leftover factor must be
  rewritten in `u` (Example 1.4.16 below). When it finds none, the call comes back as itself
  ([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). Then substitute by hand, let
  Leonardo integrate in `u`, put `u(x)` back, and check by differentiating.
- The usual trap: forgetting the factor that `du = u'(x) dx` brings, or keeping the old limits.

**Worked example.** Which substitution fits `∫ 3x²·cos(x³) dx`? CLP-2's Example 1.4.4 takes
`u = x³`. Example 1.4.3 takes `u = sin(x)` for `∫ 9·sin⁸(x)·cos(x) dx`. *Predict* both.

```scala mdoc:passthrough
lesson.show("integral(3*x^2*cos(x^3), x)", "integral(9*sin(x)^8*cos(x), x)")
```

CLP-2's Example 1.4.13 computes `∫₀¹ dx/(2x + 1)³ = 2/9` with `u = 2x + 1`. So `du = 2 dx`, and
the limits become 1 and 3. The integral is `∫₁³ u⁻³/2 du`. Leonardo's antiderivative is written
with `(x + 1/2)²`, which is `(2x + 1)²/4`. The block takes three routes. First, the
antiderivative in `x` is read at both ends. Then `integral` runs in `u` with the new limits, and
in `x` with the old ones.

```scala mdoc:passthrough
lesson.show("H := integral(1/(2*x + 1)^3, x)", "H", "x := 1", "Hb := consolidate(H)", "x := 0",
            "Ha := consolidate(H)", "unset x", "Hb - Ha", "integral(u^(-3)/2, u, 1, 3)",
            "integral(1/(2*x + 1)^3, x, 0, 1)")
```

All three give `2/9`, the first as `-1/36 - (-1/4)`. The new limits give the same value as the
old ones. That is Theorem 1.4.6 at work.

CLP-2's Example 1.4.16, `∫ x³·√(1 + x²) dx`, is worth doing by hand first. This is the step that
needs care, so let's go slowly. With `u = 1 + x²`, we get `du = 2x dx`. The leftover `x²` is
`u - 1`. So the integral is `∫ (u - 1)·u^(1/2)/2 du = ∫ (u^(3/2) - u^(1/2))/2 du`, multiplied out
by hand. Leonardo integrates that in `u`. Putting `u = 1 + x²` back gives
`(1 + x²)^(5/2)/5 - (1 + x²)^(3/2)/3`. The derivative of that comes back unsimplified, and
`simplify` cancels no common factor. So the check compares the derivative and the integrand at
`x = 2`:

```scala mdoc:passthrough
lesson.show("integral(x^3*(1 + x^2)^(1/2), x)", "integral(u^(3/2)/2 - u^(1/2)/2, u)", "x := 2",
            "derive(1/5*(1 + x^2)^(5/2) - 1/3*(1 + x^2)^(3/2), x)", "x^3*(1 + x^2)^(1/2)", "unset x")
```

Leonardo finds this substitution itself. Its answer writes `x²` as `(x^2)^1`, but it is the hand
one: `1/2·u^(5/2)/(5/2)` is `u^(5/2)/5`. The integral in `u`,
`u^(5/2)/(5/2)/2 - u^(3/2)/(3/2)/2`, is the same. Both sides are `8√5` at `x = 2`. Is one point
enough? No: one point is evidence, not proof. A second point, or the hand computation above,
settles any doubt.

**Your turn.**

1. *By hand, then check.* Evaluate `∫₁³ (2x - 1)·e^(x² - x) dx`. Which substitution, and what
   are the new limits? (CLP-2, section 1.4, exercise 13.)
2. *With the tool.* Find `∫ x·√(x + 3) dx` by substitution. Put `u = x + 3`, integrate in `u`,
   and put `x` back. Then compare with Leonardo's own answer, and check at `x = 1`. (APEX, Example
   6.1.7.)
3. *Explain why.* `∫₋₂² x·e^(x²) dx = 0`. Give two reasons, one from substitution and one from
   symmetry. (CLP-2, section 1.4, exercise 16.)

The integrands are defined as `p`, `q` and `r` in the exercise link:

```scala mdoc:passthrough
lesson.prepare("p := (2*x - 1)*exp(x^2 - x)", "q := x*(x + 3)^(1/2)", "r := x*exp(x^2)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `e⁶ - 1 ≈ 402.42879`. With `u = x² - x`, `du = (2x - 1) dx`. The limits become `u(1) = 0`
and `u(3) = 6`. So the integral is `∫₀⁶ eᵘ du = e⁶ - e⁰`. Leonardo finds the same
antiderivative:

```scala mdoc:passthrough
lesson.show("integral(p, x)", "exp(6) - 1", "integral(p, x, 1, 3)")
```

**2.** `(2/5)(x + 3)^(5/2) - 2(x + 3)^(3/2) + c`. With `u = x + 3`, we have `x = u - 3` and
`du = dx`. So the integrand is `(u - 3)·u^(1/2) = u^(3/2) - 3u^(1/2)`. Leonardo's own answer is
the same, with `x + 3` in place of `u`. At `x = 1`, the derivative of the answer and the
integrand are both 2:

```scala mdoc:passthrough
lesson.show("integral(q, x)", "integral(u^(3/2) - 3*u^(1/2), u)", "x := 1",
            "derive(2/5*(x + 3)^(5/2) - 2*(x + 3)^(3/2), x)", "q", "unset x")
```

**3.** By substitution: `u = x²` sends both limits, `-2` and `2`, to `u = 4`. An integral from 4
to 4 is 0. By symmetry: `x·e^(x²)` is odd, and the interval is symmetric about 0. The
antiderivative `e^(x²)/2` takes the same value at both ends:

```scala mdoc:passthrough
lesson.show("integral(r, x, -2, 2)", "integral(r, x)")
```

</details>

## Where the habit fails

The habit this lesson builds is "antiderivative, then subtract". CLP-2's Example 1.3.15 applies
it to `∫₋₁¹ dx/x²`. *Predict* the sign of the answer from the integrand, then from
`F(1) - F(-1)`.

```scala mdoc:passthrough
lesson.show("K := integral(1/x^2, x)", "K", "x := 1", "Kb := consolidate(K)", "x := -1",
            "Ka := consolidate(K)", "unset x", "Kb - Ka", "integral(1/x^2, x, -1, 1)")
```

The subtraction gives `-2`. That is a negative number for the integral of a positive function,
so it is wrong. What went wrong? `1/x²` is undefined at 0, so it is not continuous on `[-1, 1]`.
Part 2 of the theorem does not apply, and the integral is in fact infinite (Remark 1.3.16).
`integral` with limits declines and gives the call back. **Before you subtract, check that the
integrand is continuous on the whole interval.** Integrals across a point where it blows up are
improper, and [CA 06C](../06c/) treats them.

## Recall

Close this page and write down, without looking:

1. the two parts of the fundamental theorem, and its hypothesis;
2. the two routes to a definite integral in Leonardo, and when they are exact;
3. how substitution changes a definite integral;
4. what to do when Leonardo gives an integral back unevaluated.

<details markdown="1">
<summary>Compare with</summary>

1. Let `f` be continuous on `[a, b]`. Then `A(x) = ∫ₐˣ f(t) dt` has `A' = f`. And if `F' = f`,
   then `∫ₐᵇ f(x) dx = F(b) - F(a)`.
2. `integral(f, x, a, b)` directly, and `F(b) - F(a)`, with `F` from `integral(f, x)` read at
   both ends (bind, `consolidate`, `unset`). Both are exact when the value is a fraction.
3. With `u = u(x)`, the integrand `f(u(x))·u'(x) dx` becomes `f(u) du`. The limits `a` and `b`
   become `u(a)` and `u(b)`.
4. Substitute by hand, let Leonardo integrate in `u`, put `u(x)` back, and check by
   differentiating. Check at a point if `simplify` cannot show the identity.

</details>

## Mixed practice

1. Evaluate `∫₀^(π/2) cos(x)/(1 + sin(x)) dx`. Which substitution does Leonardo's antiderivative
   reveal? (CLP-2, section 1.4, exercise 11.)
2. Evaluate `∫ₑ^(e⁴) dx/(x·log x)`. (CLP-2, section 1.4, exercise 10.)
3. A car braking from 30 m/s has velocity `v(t) = 30 - 10t`. How far does it travel before it
   stops? Find the stopping time with `solve` ([CA 03A](../03a/)). (CLP-2, section 1.3,
   exercise 42.)
4. Find `d/dx ∫₀^(x²) e^(-t²) dt` with Part 1 and the chain rule. Check it at `x = 1` with a
   difference quotient. (After CLP-2, Example 1.3.5.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `log 2 ≈ 0.69315`. With `u = 1 + sin(x)`, `du = cos(x) dx`, and the limits become 1 and
2. So the integral is `∫₁² du/u = log 2`. Leonardo's antiderivative, `ln(1 + sin(x))`, is that
substitution with `u` put back:

```scala mdoc:passthrough
lesson.show("integral(cos(x)/(1 + sin(x)), x)", "integral(cos(x)/(1 + sin(x)), x, 0, pi/2)", "ln(2)")
```

**2.** `log 4 ≈ 1.38629`. With `u = log x`, `du = dx/x`, and the limits become 1 and 4. So the
integral is `∫₁⁴ du/u = log 4`.

```scala mdoc:passthrough
lesson.show("integral(1/(x*ln(x)), x)", "integral(1/(x*ln(x)), x, e, e^4)", "ln(4)")
```

**3.** 45 m. The car stops when `v = 0`, at `t = 3`. `solve` binds `t`, so we unset it before
`t` is used as a variable again ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)).
The position `30t - 5t²` is worth 45 at `t = 3` and 0 at `t = 0`:

```scala mdoc:passthrough
lesson.show("solve(30 - 10*t = 0, t)", "unset t", "integral(30 - 10*t, t)", "integral(30 - 10*t, t, 0, 3)")
```

**4.** `2x·e^(-x⁴)`, worth `2e⁻¹ ≈ 0.73576` at `x = 1`. Let `G(y) = ∫₀ʸ e^(-t²) dt`. The
function is `G(x²)`, so its derivative is `G'(x²)·2x = e^(-x⁴)·2x`. The difference quotient
with `h = 1/1000` comes within about `h` of it:

```scala mdoc:passthrough
lesson.show("B(x) := integral(exp(-t^2), t, 0, x^2)", "(B(1 + 1/1000) - B(1))*1000", "2*exp(-1)")
```

</details>

## More practice

CLP-2, the exercises of
[section 1.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_fundamental.html) (subsection
1.3.2), 1, 10, 22 to 26 and 28 to 41, and of
[section 1.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_subs.html) (subsection 1.4.2),
7 to 9, 12, 14, 15 and 18 to 22.

## Next

[CA 05A](../05a/) puts the definite integral to work. It computes areas between curves, whose
crossing points `solve` finds, and volumes of solids. The exact route of this lesson applies to
each of them whenever the antiderivative is known.

## Sources and licence

The worked examples and most exercises take their functions and numbers from Feldman, Rechnitzer
and Yeager, *CLP-2 Integral Calculus* (University of British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)): Examples 1.3.4, 1.3.5, 1.3.14,
1.3.15 and 1.3.18, Remark 1.3.16, Examples 1.4.3, 1.4.4, 1.4.13 and 1.4.16, exercises 20, 21
and 42 of section 1.3, and exercises 10, 11, 13 and 16 of section 1.4. Your-turn exercise 2 of the
substitution cycle is Hartman et al., *APEX Calculus*, Example 6.1.7 (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)). **Changes:** the
computations are done with Leonardo; Example 1.3.4 is checked with a difference quotient where
the book argues from the theorem alone; Example 1.3.14 becomes an exercise on Leonardo's complex
logarithm; Example 1.3.5 becomes an exercise with a numerical check; and the prose is this
course's own. No passage of either book is reproduced. As an adaptation of CLP, this lesson is
shared under the same licence, CC BY-NC-SA 4.0. The warm-up and the example `∫₀¹ √x dx` are the
course's own. The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
