---
title: "CA 04A - Antiderivatives and the definite integral"
permalink: /ca/04a/
nav_order: 14
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 04A - Antiderivatives and the definite integral

**Goal:** find antiderivatives and check them by differentiating, and approximate a definite
integral by Riemann sums that close in on the value Leonardo's definite `integral` gives.

**Before you start**

- **Prerequisites:** [CA 02B](../02b/) (the rules of differentiation, which check every
  antiderivative), [CA 03B](../03b/) (growth and decay) and [CA 01B](../01b/) (limits as a
  variable grows without bound).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 4.1, Introduction to antiderivatives](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_antidiff.html);
  *CLP-2 Integral Calculus*,
  [section 1.1, Definition of the integral](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_intdef.html),
  subsections 1.1.1 and 1.1.3 to 1.1.6, and
  [section 1.2, Basic properties of the definite integral](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_def_int.html),
  subsection 1.2.1.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [5.1](https://opentext.uleth.ca/apex-calculus/sec_antider.html) (antiderivatives),
  [5.2](https://opentext.uleth.ca/apex-calculus/sec_def_int.html) (the definite integral) and
  [5.3](https://opentext.uleth.ca/apex-calculus/sec_riemann.html) (Riemann sums).
- **Time:** two sessions of about 25 minutes, five minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`integral(f, x)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration)
for an antiderivative,
[`integral(f, x, a, b)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration)
for a definite integral,
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded)
for a Riemann sum, and
[`consolidate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment) and
[`expand`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands) to check
an answer; [`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms)
lines the sums up as they grow.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Where does `x³ - 3x` have a local minimum, and how do you know it is a minimum?
2. Differentiate `sin(x²)` and `ln(x)`.
3. A quantity decays at a rate proportional to itself, `Q' = -kQ`, from `Q(0) = Q₀`. What is
   `Q(t)`?

<details markdown="1">
<summary>Answers</summary>

1. At `x = 1`: the derivative `3x² - 3` vanishes at `x = ±1`, and the second derivative `6x` is
   positive at `x = 1`.
2. `2x·cos(x²)` by the chain rule, and `1/x`.
3. `Q(t) = Q₀·e^(-kt)`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Differentiation takes a function to its rate of change. This lesson runs in the other direction
twice. An **antiderivative** of `f` is a function whose derivative is `f`: knowing a velocity, it
recovers a position. The **definite integral** of `f` over `[a, b]` is the signed area between the
graph and the axis, defined as the limit of sums of thin rectangles. The two ideas look unrelated
here; [CA 04B](../04b/) shows that they are two faces of one, and that is what makes the
integral computable exactly.

Think of the area under a curve as a wall to be panelled with upright planks of equal width, each
cut flat at the top. Wide planks either poke above the curve or leave gaps below it. Cut them
thinner and they hug it better; the definite integral is the number the panelled area approaches
as the planks get thinner and thinner.

![Two panels. Left: a carpenter has stood four wide planks under a curved line on a wall; their flat tops poke above the curve in places and leave gaps in others, and a friend says the planks stick out. Right: the same wall panelled with many thin planks that follow the curve closely, and the carpenter says that the thinner they are, the less sticks out.](CA%20-%2004A%20-%20Comic.svg)

The lesson has two cycles: **antiderivatives**, then **Riemann sums and the definite integral**.

## Antiderivatives

**Read:** CLP-1,
[section 4.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_antidiff.html). Study it
before going on.

**Key idea.**

- `F` is an **antiderivative** of `f` when `F' = f` (CLP-1, Definition 4.1.1). Then so is
  `F + c` for every constant `c` (Lemma 4.1.2), and on an interval there are no others.
- An antiderivative is checked by differentiating it. Finding one can be hard; checking one never
  is.
- `integral(f, x)` answers one antiderivative, without the `+ c` and unsimplified. For `1/x` it
  answers `ln(x)`, which is the book's `log|x|` only for positive `x`.
- An extra condition, such as a starting position, fixes the constant.
- The usual trap: `derive(integral(f, x), x)` gives back `f` without computing the integral, so
  it checks nothing. Differentiate the answer itself.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-1, Example 4.1.3 antidifferentiates `3x⁵ - 7x² + 2x + 3 + x⁻¹ - x⁻²` term by term. *Predict*
the answer before you open the block.

```scala mdoc:passthrough
lesson.show("integral(3*x^5 - 7*x^2 + 2*x + 3 + 1/x - 1/x^2, x)")
```

Leonardo leaves its answer unsimplified ([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)):
`3x⁶/6` is `x⁶/2`, and `- (-1/x)` is `+ 1/x`. Up to the constant, it is the book's
`x⁶/2 - 7x³/3 + x² + 3x + log|x| + 1/x`, with `ln(x)` in place of `log|x|`.

Now the check, and the trap. Differentiating the call `integral(...)` gives back the integrand
at once, whatever the integral is. `consolidate` freezes the computed answer under a name
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), and differentiating *that* is a
real check. `expand` collects the result:

```scala mdoc:passthrough
lesson.show("derive(integral(3*x^5 - 7*x^2 + 2*x + 3 + 1/x - 1/x^2, x), x)",
            "F := consolidate(integral(3*x^5 - 7*x^2 + 2*x + 3 + 1/x - 1/x^2, x))",
            "expand derive(F, x)")
```

The first and the last answers agree here, but only the last one differentiated anything.

CLP-1, Example 4.1.4 finds antiderivatives of `sin(x) + cos(2x)` and of `1/(1 + 4x²)`. Leonardo's
second answer looks different from the book's `arctan(2x)/2`: `atan(x/(1/2))` is `atan(2x)`, and
`(1/4)/(1/2)` is `1/2`. Two antiderivatives of the same function on an interval differ by a
constant, so if they agree at one point they agree everywhere. Compare them at `x = 7/10`:

```scala mdoc:passthrough
lesson.show("integral(sin(x) + cos(2*x), x)", "integral(1/(1 + 4*x^2), x)",
            "A := consolidate(integral(1/(1 + 4*x^2), x))", "x := 7/10", "A", "atan(2*x)/2",
            "unset x")
```

The last line frees `x` again, so that later formulas stay formulas.

In CLP-1, Example 4.1.5 a car starts at `x = 0` with velocity `50·sin(t)`, and the question is
when it reaches `x = 25`. The antiderivative is `-50·cos(t) + c`, and the start fixes
`c = 50`, so the position is `s(t) = 50 - 50·cos(t)`. The book finds `T = π/3`; *predict* the
position there, then check it, and the start too:

```scala mdoc:passthrough
lesson.show("integral(50*sin(t), t)", "s(t) := 50 - 50*cos(t)", "s(0)", "s(pi/3)")
```

**Your turn.**

1. *By hand, then check.* Find the most general antiderivative of `3x² + 5x⁴ + 10x - 9`, and
   check it by differentiating. (CLP-1, section 4.1, exercise 3.)
2. *With the tool.* Find the function `f` with `f'(x) = 3x² - 9x + 4` and `f(1) = 10`. (CLP-1,
   section 4.1, exercise 13.) The derivative is defined as `g` in the exercise link.
3. *Explain why.* A function `f`, defined for `x ≠ 0`, has `f'(x) = 1/x` and `f(-1) = 0`. Why is
   `f` not determined by these conditions, and why is Leonardo's `ln(x)` no help at `x = -1`?
   (After CLP-1, section 4.1, exercise 28.)

```scala mdoc:passthrough
lesson.prepare("g := 3*x^2 - 9*x + 4")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The antiderivatives are `x³ + x⁵ + 5x² - 9x + c`: each power `xⁿ` goes to `xⁿ⁺¹/(n + 1)`.
Differentiating gives the function back, its terms ordered by degree; Leonardo's own answer is the
same, unsimplified:

```scala mdoc:passthrough
lesson.show("expand derive(x^3 + x^5 + 5*x^2 - 9*x, x)", "integral(3*x^2 + 5*x^4 + 10*x - 9, x)")
```

**2.** `f(x) = x³ - 9x²/2 + 4x + 19/2`. Leonardo's antiderivative `G` is `x³ - 9x²/2 + 4x`,
worth `1 - 9/2 + 4 = 1/2` at `x = 1`, so the constant is `10 - 1/2 = 19/2`. Defined as a
function, `f` passes both checks:

```scala mdoc:passthrough
lesson.show("G := consolidate(integral(g, x))", "f(x) := x^3 - 9/2*x^2 + 4*x + 19/2", "expand derive(f, x)",
            "f(1)")
```

**3.** The domain has two pieces, `x < 0` and `x > 0`, and a constant may differ from one piece
to the other: `f(x) = log|x| + c₁` for `x > 0` and `log|x| + c₂` for `x < 0`. The condition
`f(-1) = 0` gives `c₂ = 0` and says nothing about `c₁`. Leonardo's `ln(x)` is the book's
`log|x|` only for positive `x`; for negative `x` it takes a complex value:

```scala mdoc:passthrough
lesson.show("integral(1/x, x)", "ln(-1)")
```

</details>

## Riemann sums and the definite integral

**Read:** CLP-2,
[section 1.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_intdef.html), subsections
1.1.1 and 1.1.3 to 1.1.6, and
[section 1.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_def_int.html), subsection
1.2.1. Study them before going on.

**Key idea.**

- Cut `[a, b]` into `n` pieces of width `Δx = (b - a)/n`, with ends `xₖ = a + k·Δx`. A
  **Riemann sum** adds `f(x*ₖ)·Δx`, one rectangle per piece: the left sum samples the left end of
  each piece, the right sum the right end, the midpoint sum the middle (CLP-2,
  Definition 1.1.11).
- The **definite integral** is the limit of these sums as `n → ∞` (Definition 1.1.9). It is a
  *signed* area: where `f < 0` the rectangles count negatively.
- Its properties follow from the sums (Theorems 1.2.1, 1.2.3 and 1.2.12): it is linear,
  swapping the limits changes its sign, it splits at any point `c`, and over `[-a, a]` an odd
  function gives 0 and an even one twice the integral over `[0, a]`.
- In Leonardo, `sum(term, k, 1, n)` adds the terms for `k = 1, …, n`. `integral(f, x, a, b)`
  answers the definite integral, exactly when it can: an irrational value, such as `e - 1` or
  `π/4`, comes in decimals, and so can a fraction, such as `∫₋₂³ |x| dx`, whose note gives it. [CA 04B](../04b/) shows where the exact value comes
  from.
- The usual trap: for an increasing function the left sum is too small and the right sum too
  large; for a decreasing one it is the other way round.

**Worked example.** CLP-2, Example 1.1.1 estimates the area under `eˣ` on `[0, 1]` with four
rectangles of width `1/4`. The left ends are `(k - 1)/4` and the right ends `k/4`, for
`k = 1, …, 4`. *Predict* which sum is larger.

```scala mdoc:passthrough
lesson.show("sum(exp((k - 1)/4)/4, k, 1, 4)", "sum(exp(k/4)/4, k, 1, 4)")
```

`eˣ` increases, so the left sum, `1.51244`, is below the area and the right sum, `1.94201`, above
it, so the two bound it (CLP-2, Example 1.1.12). Now double `n` from 2 to 128, one sum per entry, with `n = 2^j`;
CLP-2, Example 1.1.2 shows that the limit is `e - 1`:

```scala mdoc:passthrough
lesson.show("tabulate(sum(exp((k - 1)/2^j)/2^j, k, 1, 2^j), j, 1, 7)",
            "tabulate(sum(exp(k/2^j)/2^j, k, 1, 2^j), j, 1, 7)",
            "integral(exp(x), x, 0, 1)", "integral(exp(x), x, 0, 1) == e - 1")
```

The left sums climb and the right sums fall, both towards `1.71828`, and each doubling of `n`
roughly halves the gap. `integral` answers in decimals, and `==` confirms that its answer is
`e - 1` ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). `sum` declines a sum of more than 1000 terms, with a note, so the
doubling could go on only to `n = 512`.

With a polynomial the sums are exact fractions, and they can go further. APEX, Example 5.3.18
takes right sums for `∫₀⁴ (4x - x²) dx`: `Δx = 4/n` and `xₖ = 4k/n`. Here `n` is 10, 100 and
1000, and then `n` is left free and sent to infinity, as the definition of the integral says:

```scala mdoc:passthrough
lesson.show("tabulate(sum((4*(4*k/10^j) - (4*k/10^j)^2)*4/10^j, k, 1, 10^j), j, 1, 3)",
            "limit(sum((4*(4*k/n) - (4*k/n)^2)*4/n, k, 1, n), n, inf)", "integral(4*x - x^2, x, 0, 4)")
```

The sums are `10.56`, `10.6656` and `10.666656`: APEX's formula `(32/3)·(1 - 1/n²)` at those
`n`, closing in on `32/3`. The limit of the sum is exactly `32/3`, and `integral` agrees.

The properties, on examples from CLP-2: `∫₋₂³ |x| dx = 13/2` (Example 1.2.7), `sin` is odd
(Example 1.1.17), swapping the limits of `∫₀² x² dx = 8/3` changes its sign, and the quarter disc
of Example 1.1.16 has area `π/4`. *Predict* the last two lines before you open the block.

```scala mdoc:passthrough
lesson.show("integral(abs(x), x, -2, 3)", "integral(sin(x), x, -pi, pi)", "integral(x^2, x, 2, 0)",
            "integral((1 - x^2)^(1/2), x, 0, 1)", "integral((1 - x^2)^(1/2), x, 0, 1) == pi/4")
```

The quarter disc comes in decimals, with a note that no exact method answers it here, and `==`
confirms that it is `π/4`.

**Your turn.**

1. *By hand, then check.* Estimate `∫₋₁⁵ x³ dx` with three rectangles and left endpoints.
   (CLP-2, section 1.1, exercise 19.) How far is it from the integral?
2. *With the tool.* Tabulate the midpoint sums for `∫₀¹ eˣ dx` with `n = 2, 4, …, 128`, and
   compare them with the left and right sums of the worked example.
3. *Explain why.* `∫₀⁶ (x - 3)³ dx = 0`, though the integrand is not odd. Why? (CLP-2,
   section 1.2, exercise 15.) The integrand is defined as `g` in the exercise link.

```scala mdoc:passthrough
lesson.prepare("g := (x - 3)^3")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The estimate is 54, far below the integral, 156. `Δx = 2`, and the left ends are `-1`,
`1` and `3`, that is `2k - 3` for `k = 1, 2, 3`; so the sum is `((-1)³ + 1³ + 3³)·2 = 54`.
`x³` increases, so a left sum falls short, and three rectangles are few:

```scala mdoc:passthrough
lesson.show("sum((2*k - 3)^3*2, k, 1, 3)", "integral(x^3, x, -1, 5)")
```

**2.** The midpoint sums run from `1.70051` to `1.71828`, much closer than the left and right
sums at every `n`. The midpoints are `(k - 1/2)/n`:

```scala mdoc:passthrough
lesson.show("tabulate(sum(exp((k - 1/2)/2^j)/2^j, k, 1, 2^j), j, 1, 7)")
```

**3.** The integrand is odd *about the midpoint* `x = 3` of the interval: the substitution
`u = x - 3` turns the integral into `∫₋₃³ u³ du`, which is 0 by Theorem 1.2.12. The area to the
right of 3 cancels the area to the left, which is `-81/4`:

```scala mdoc:passthrough
lesson.show("integral(g, x, 0, 6)", "integral((x - 3)^3, x, 0, 3)")
```

</details>

## Where the habit fails

The habit from geometry is that an integral *is* an area, and an area is never zero for a curve
that is not flat. Over a full period of `sin`, the arch above the axis and the arch below it
cancel. *Predict* both lines:

```scala mdoc:passthrough
lesson.show("integral(sin(x), x, 0, 2*pi)", "integral(abs(sin(x)), x, 0, 2*pi)")
```

The integral is 0; the area between the curve and the axis is 4, the integral of `|sin(x)|`.
When a problem asks for an area, integrate the absolute value, or split the interval where `f`
changes sign.

## Recall

Close this page and write down, without looking:

1. what an antiderivative is, how many a function has, and how to check one;
2. what the left and right Riemann sums are, and what the definite integral is;
3. what Leonardo's `integral(f, x)` and `integral(f, x, a, b)` each answer.

<details markdown="1">
<summary>Compare with</summary>

1. A function `F` with `F' = f`. If `F` is one, every `F + c` is one, and on an interval there
   are no others. Check one by differentiating it, never by differentiating the call
   `integral(...)`.
2. With `n` pieces of width `Δx = (b - a)/n`, the left sum adds `f(left end)·Δx` over the
   pieces and the right sum `f(right end)·Δx`. The definite integral is the limit of such sums as
   `n → ∞`: a signed area.
3. `integral(f, x)` answers one antiderivative, exactly, without the constant and unsimplified.
   `integral(f, x, a, b)` answers the definite integral, exactly when it can; an irrational
   value comes in decimals, and so, sometimes, does a fraction.

</details>

## Mixed practice

1. Find an antiderivative of `e^(5x + 11)`, and check it by differentiating. (CLP-1, section 4.1,
   exercise 7.)
2. Find `f` with `f'(x) = cos(2x)` and `f(π) = π`. (CLP-1, section 4.1, exercise 14.)
3. Which definite integral is the limit of `(π/n)·Σⱼ₌₁ⁿ sin(jπ/n)`? Tabulate the sums for
   `n = 2, 4, …, 128`. (CLP-2, section 1.3, exercise 46.)
4. `∫₂³ f(x) dx = -1` and `∫₂³ g(x) dx = 5`. What is `∫₂³ (6f(x) - 3g(x)) dx`? (CLP-2,
   section 1.2, exercise 5.)
5. For `e⁻ˣ` on `[0, 1]` with four rectangles, which is larger, the left sum or the right sum?
   Answer from the sign of the derivative ([CA 03E](../03e/)), then compute both.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `e^(5x + 11)/5`: the inner function is linear, so dividing by its slope 5 undoes the chain
rule. Leonardo's derivative of it comes back with the factor `5·5/25 = 1`:

```scala mdoc:passthrough
lesson.show("E := consolidate(integral(exp(5*x + 11), x))", "derive(E, x)")
```

**2.** `f(x) = sin(2x)/2 + π`. An antiderivative is `sin(2x)/2`, which is 0 at `x = π`, so the
constant is `π` itself. At `π` Leonardo leaves the sum `0 + pi`, and `simplify` drops the `0`:

```scala mdoc:passthrough
lesson.show("integral(cos(2*x), x)", "h(x) := sin(2*x)/2 + pi", "h(pi)", "simplify h(pi)")
```

**3.** `∫₀^π sin(x) dx = 2`. The sum is a right Riemann sum for `sin` on `[0, π]`: `Δx = π/n`
and `xⱼ = jπ/n`. In exact mode Leonardo keeps every term as it is, with `π` and its surds, side by
side. Already with four slices the sum is a line of symbols:

```scala mdoc:passthrough
lesson.show("sum(sin(k*pi/4)*pi/4, k, 1, 4)")
```

A table of seven rows, up to 128 slices, would be a page of them, and the point of the table is to
see the sums approach a number. So the table runs with exact mode off, which turns each sum into
one decimal, and `exact on` comes back before the exact integral
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The sums rise towards 2:

```scala mdoc:passthrough
lesson.show("exact off", "tabulate(sum(sin(k*pi/2^j)*pi/2^j, k, 1, 2^j), j, 1, 7)", "exact on",
            "integral(sin(x), x, 0, pi)")
```

See the difference yourself: open the link under this block and run the four-slice sum once as it
is, in exact mode, then again after `exact off`. The first gives the line of symbols above, the
second `1.89612`.

**4.** `-21`. By linearity (CLP-2, Theorem 1.2.1) it is `6·(-1) - 3·5`.

**5.** The left sum, `0.71442` against `0.55639`. The derivative `-e⁻ˣ` is negative, so `e⁻ˣ`
decreases: on each piece the left end is the highest point, and the left rectangle sticks out
above the curve. The integral, `1 - e⁻¹`, lies between:

```scala mdoc:passthrough
lesson.show("sum(exp(-(k - 1)/4)/4, k, 1, 4)", "sum(exp(-k/4)/4, k, 1, 4)", "integral(exp(-x), x, 0, 1)")
```

</details>

## More practice

CLP-1, the exercises of
[section 4.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_antidiff.html) (subsection
4.1.2), 3 to 16 and 20 to 26. CLP-2, the exercises of
[section 1.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_intdef.html) (subsection
1.1.8), 9, 16 to 19 and 28 to 33, and of
[section 1.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_def_int.html) (subsection
1.2.3), 5 to 15.

## Next

[CA 04B](../04b/) joins the two halves of this lesson. The fundamental theorem of calculus says
that an antiderivative, read at both ends of the interval, gives the definite integral: that is
how `integral` finds its exact answers.

## Sources and licence

The worked examples and most exercises take their functions and numbers from Feldman, Rechnitzer
and Yeager, *CLP-1 Differential Calculus* and *CLP-2 Integral Calculus* (University of British
Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)):
CLP-1, Examples 4.1.3 to 4.1.5 and exercises 3, 7, 13, 14 and 28 of section 4.1; CLP-2,
Examples 1.1.1, 1.1.2, 1.1.12, 1.1.16, 1.1.17 and 1.2.7, exercise 19 of section 1.1, exercises 5
and 15 of section 1.2, and exercise 46 of section 1.3. The right sums for `4x - x²` follow Hartman
et al., *APEX Calculus*, Example 5.3.18 (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)). **Changes:** the
computations are done with Leonardo; exercise 28 of CLP-1 section 4.1 asks here for an
explanation instead of the functions; the sums are tabulated for `n = 2, 4, …, 128` where the
book quotes `n = 1000`; and the prose is this course's own. No passage of either book is
reproduced. As an adaptation of CLP, this lesson is shared under the same licence,
CC BY-NC-SA 4.0. The warm-up, the example with `|sin(x)|` and mixed practice 5 are the course's
own. The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
