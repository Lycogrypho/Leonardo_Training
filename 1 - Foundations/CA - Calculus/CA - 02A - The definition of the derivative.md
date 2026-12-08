---
title: "CA 02A - The definition of the derivative"
permalink: /ca/02a/
nav_order: 3
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 02A - The definition of the derivative

**Goal:** compute the derivative of a function at a point as the limit of its difference
quotient, recognise the points where that limit does not exist, and write the tangent line.

**Before you start**

- **Prerequisites:** [CA 01A](../01a/) (limits, one-sided limits) and [CA 01B](../01b/)
  (continuity).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 2.1, Revisiting Tangent Lines](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_1.html),
  [section 2.2, Definition of the Derivative](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_def_deriv.html),
  and [section 2.3, Interpretations of the Derivative](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_3.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [2.1, Instantaneous Rates of Change: The Derivative](https://opentext.uleth.ca/apex-calculus/sec_derivative.html),
  and [2.2, Interpretations of the Derivative](https://opentext.uleth.ca/apex-calculus/sec_interp_deriv.html).
- **Time:** three sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall
  and the mixed practice.

**You will use:**
[`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) and
[`differentiable`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#domain-analysis), new
in this lesson, with [`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits) and
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms)
from CA 01A.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Compute the limit of `(x² - 9)/(x - 3)` as `x → 3`.
2. Compute the limit of `(3x² + 1)/(x² - 5)` as `x → ∞`.
3. `g(x) = (x² - 1)/(x - 1)` for `x ≠ 1`, and `g(1) = 2`. Is `g` continuous at `1`?

<details markdown="1">
<summary>Answers</summary>

1. `6`: the quotient is `x + 3` for `x ≠ 3`.
2. `3`: numerator and denominator have the same degree, so the limit is the ratio of the leading
   coefficients.
3. Yes: for `x ≠ 1`, `g(x) = x + 1`, whose limit at `1` is `2 = g(1)`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

The derivative is the idea that the rest of the course is built on. It measures how fast a
function changes at one instant: the speed of a falling ball at one second, the slope of a graph
at one point. Every rate, every optimisation, every Taylor polynomial in the lessons ahead starts
from the limit that defines it, and this lesson computes that limit by hand and with Leonardo.

Think of a magnifying glass held over a graph. Zoom in on a point of a smooth curve, and the
piece of curve under the lens looks straighter and straighter, until it is a line: the slope of
that line is the derivative. Each zoom is a secant through two nearer points, and the limit of
their slopes is the tangent's slope. At a corner, as in the graph of `|x|`, zooming never helps:
the corner stays a corner at every magnification, and there is no derivative there.

![Two panels. Left: a stick figure holds a magnifying glass over a smooth curve; inside the lens the curve looks like a straight line, and the figure says that close enough, the curve is a line, and its slope is the derivative. Right: the same figure peers through the lens at the corner of the graph of the absolute value; inside the lens the corner is still sharp, and the figure says it still has a corner, however close it looks.](CA%20-%2002A%20-%20Comic.svg)

The lesson has three cycles: **from secants to the derivative at a point**, **the derivative
as a function, and where it does not exist**, then **rates of change and tangent lines**.

## From secants to the derivative at a point

**Read:** CLP-1, [section 2.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_1.html), and
[section 2.2](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_def_deriv.html) from Definition
2.2.1 to Example 2.2.5. Study them before going on.

**Key idea.**

- The secant through `(a, f(a))` and `(a + h, f(a + h))` has slope
  `(f(a + h) - f(a))/h`, the **difference quotient**.
- The **derivative** of `f` at `a` is its limit as `h → 0`, `f'(a)`, when the limit exists; `f`
  is then **differentiable** at `a` (CLP-1, Definition 2.2.1). Writing `x = a + h` gives the
  equivalent form `(f(x) - f(a))/(x - a)`, `x → a`.
- The quotient is not defined at `h = 0`: putting `h = 0` gives `0/0` for every continuous `f`.
  The limit asks only what the quotient does near `0`.
- In Leonardo `limit` takes the limit of a difference quotient at a number `a`, and also with
  `x` left free, which gives the derivative as a formula. This cycle computes derivatives at
  points; the next one turns to the formula.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-1's Example 2.1.2 draws secants of `y = x²` from the point `(2, 4)`. With `h = 1/10ᵏ`, the
first row below holds the slopes of secants to points just right of `2`, and the second those to
points just left of it. *Predict* where both rows are heading.

```scala mdoc:passthrough
lesson.show("tabulate(((2 + 1/10^k)^2 - 4)/(1/10^k), k, 1, 6)",
            "tabulate(((2 - 1/10^k)^2 - 4)/(-1/10^k), k, 1, 6)")
```

The slopes are `4 + h` exactly: Example 2.1.5 shows that the secant from `(a, a²)` to `(b, b²)`
has slope `a + b`. Both rows close in on `4`, from above and from below. `limit` takes the step
the table only suggests. At `2` it answers in decimals, and its note gives the exact value
(CA 01A). The second line is Example 2.2.5, with the point left free as `x`:

```scala mdoc:passthrough
lesson.show("limit(((2 + h)^2 - 4)/h, h, 0)", "limit(((x + h)^2 - x^2)/h, h, 0)")
```

The derivative of `x²` is `4` at `2`, and `2x` at every `x`: twice the point, as Example 2.2.5
proves.

**Your turn.**

1. *By hand, then check.* Use the definition to find the derivative of `f(x) = x³ + 5` at `a = 1`.
   (CLP-1, section 2.2, exercise 9, which goes on to the tangent line: that waits for the third
   cycle.)
2. *With the tool.* For `f(x) = 2/(x + 1)` (CLP-1, section 2.2, exercise 12), tabulate the
   difference quotient at `a = 2` for `h = 1/10ᵏ`, then compute `f'(2)` as a limit.
3. *Explain why.* Both one-sided limits of `(f(a + h) - f(a))/h` exist and equal `1`. Is
   `f'(a) = 1`? (CLP-1, section 2.2, exercise 6.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/): the data are short
enough to type.

<details markdown="1">
<summary>Solutions</summary>

**1.** `f'(1) = 3`. With `f(1) = 6`, the quotient is `((1 + h)³ + 5 - 6)/h`. Expanding
`(1 + h)³ = 1 + 3h + 3h² + h³` makes it `3 + 3h + h²`, which tends to `3`:

```scala mdoc:passthrough
lesson.show("limit(((1 + h)^3 + 5 - 6)/h, h, 0)")
```

**2.** `f'(2) = -2/9`. `f(2) = 2/3`, so the quotient is `(2/(3 + h) - 2/3)/h`. Over a common
denominator it is `-2/(3(3 + h))`, which tends to `-2/9 ≈ -0.22222`. The table creeps towards
it:

```scala mdoc:passthrough
lesson.show("tabulate((2/(3 + 1/10^k) - 2/3)/(1/10^k), k, 1, 5)", "limit((2/(3 + h) - 2/3)/h, h, 0)")
```

**3.** Yes. A two-sided limit exists exactly when both one-sided limits exist and agree (CA 01A),
and `f'(a)` is that two-sided limit of the quotient.

</details>

## The derivative as a function, and where it does not exist

**Read:** CLP-1, [section 2.2](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_def_deriv.html)
from Definition 2.2.6 to the end. Study it before going on.

**Key idea.**

- Letting the point vary turns the derivative into a function, `f'(x)`, also written `df/dx`
  (Definitions 2.2.6 and 2.2.8).
- `derive(f, x)` gives that function. Leonardo finds it by the rules of [CA 02B](../02b/), not
  from the limit, so the two are independent checks of each other: the limit at a number must
  agree with the formula there.
- `f'(a)` fails to exist when the one-sided limits of the quotient differ (a corner, `|x|` at
  `0`), when the quotient grows without bound (a vertical tangent, `x^(1/3)` at `0`), or when `f`
  is not continuous at `a`.
- Differentiable at `a` implies continuous at `a` (Theorem 2.2.14). The converse fails: `|x|` is
  continuous at `0`.
- `differentiable(f, x)` answers where the derivative exists, as a condition on `x`.

**Worked example.** CLP-1's Example 2.2.7 finds the derivative of `1/x`. *Predict* its value at
`x = 2`, then compare the formula with the limit of the quotient there:

```scala mdoc:passthrough
lesson.show("derive(1/x, x)", "limit((1/(2 + h) - 1/2)/h, h, 0)", "limit((1/(x + h) - 1/x)/h, h, 0)")
```

`-1/(x·x)` at `x = 2` is `-1/4`, the value the limit gives. With `x` left free, the limit is the
formula itself, `-1/x/x`, and its note records that it holds for `x ≠ 0`. Example 2.2.9 does the
same for
`√x`, which Leonardo writes as `x^(1/2)`, because `sqrt(...)` would be read as a product with a
name `sqrt`:

```scala mdoc:passthrough
lesson.show("derive(x^(1/2), x)", "limit(((4 + h)^(1/2) - 2)/h, h, 0)", "differentiable(x^(1/2), x)")
```

Leonardo writes the formula as `(1/2)·x^(-1/2)`, which is `1/(2√x)`: at `x = 4` it gives `1/4`,
again the limit. The formula has no value at `0`, and `differentiable`
agrees: the derivative exists for `x > 0` only, though `√x` itself is defined at `0`.

Now the corner, Example 2.2.10. *Predict* the two one-sided limits of the quotient
`(|0 + h| - |0|)/h = |h|/h` at `0`.

```scala mdoc:passthrough
lesson.show("limit(abs(h)/h, h, 0, +)", "limit(abs(h)/h, h, 0, -)", "limit(abs(h)/h, h, 0)",
            "derive(abs(x), x)", "differentiable(abs(x), x)")
```

The secants on the right all have slope `1`, those on the left `-1`, so the two-sided limit does
not exist, and Leonardo returns it unevaluated with a note
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). The derivative `x/|x|` is `±1`,
and `differentiable` excludes exactly `x = 0`.

A vertical tangent, Example 2.2.12: at `0`, the quotient of `x^(1/3)` is
`h^(1/3)/h = 1/h^(2/3)`. The table takes `h = 1/1000ᵏ`, so that each cube root is exact:

```scala mdoc:passthrough
lesson.show("tabulate((1/1000^k)^(1/3)/(1/1000^k), k, 1, 4)", "limit(h^(1/3)/h, h, 0, +)")
```

The secant slopes grow without bound, so `x^(1/3)` has no derivative at `0`: its graph is
continuous there but stands vertical.

**Your turn.**

1. *By hand, then check.* Find the derivative of `f(x) = 1/x²` from the definition, and its value
   at `x = 1`. (CLP-1, section 2.2, exercise 15.)
2. *With the tool.* For `f(x) = √(1 + x)`, find `f'(x)` and where it exists. What happens to the
   difference quotient at `a = -1`? (CLP-1, section 2.2, exercise 17.)
3. *Explain why.* `f'(x) → 1` as `x → a` from both sides. Must `f'(a)` be `1`? (CLP-1, section
   2.2, exercise 7.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** `f'(x) = -2/x³`, and `f'(1) = -2`. Over a common denominator the quotient is
`(x² - (x + h)²)/(h·x²(x + h)²) = -(2x + h)/(x²(x + h)²)`, which tends to `-2x/x⁴`. Leonardo writes
it simplified, `-2/x³`, and the limit at `1` agrees:

```scala mdoc:passthrough
lesson.show("derive(1/x^2, x)", "limit((1/(1 + h)^2 - 1)/h, h, 0)")
```

**2.** `f'(x) = 1/(2√(1 + x))`, for `x > -1` only. Leonardo prints it as `(1/2)·(1 + x)^(-1/2)`.
At `a = -1` the function is defined, `f(-1) = 0`, but the quotient is `√h/h = 1/√h`, which grows
without bound as `h → 0⁺`: a vertical tangent, as for `x^(1/3)`.

```scala mdoc:passthrough
lesson.show("derive((1 + x)^(1/2), x)", "differentiable((1 + x)^(1/2), x)", "limit(1/h^(1/2), h, 0, +)")
```

**3.** No. Take `f(x) = x` for `x < 0` and `f(x) = x + 1` for `x ≥ 0`, with `a = 0`. Its
derivative is `1` on both sides of `0`, but `f` jumps at `0`, so it is not continuous there, and by
Theorem 2.2.15 it is not differentiable there. The limits of `f'` describe nearby slopes; `f'(a)`
is about the quotient at `a` itself.

</details>

## Rates of change and tangent lines

**Read:** CLP-1, [section 2.3](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_3.html).
Study it before going on.

**Key idea.**

- `f'(a)` is the **instantaneous rate of change** of `f` at `a`: the limit of the average rates
  of change over `[a, a + h]`. Its units are those of `f` per unit of the variable (Example
  2.3.1).
- The **tangent line** at `x = a` is `y = f(a) + f'(a)(x - a)` (Theorem 2.3.4).
- A definition with a parameter list, `f(x) := …`, is a function: `f(4)` is its value at `4`
  ([`:=`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment); without the list,
  `f(4)` multiplies `f` by `4`). `derive(f, x)` differentiates its formula. To read `f'` at a
  point, bind `x`, type `derive(f, x)`, then `unset x`
  ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)).
- Near `a` the tangent line is the best straight-line stand-in for `f`; further away the two
  drift apart.

**Worked example.** CLP-1's Example 2.3.1 drops a ball, which falls `s(t) = 4.9t²` metres in `t`
seconds. The row holds its average velocities `(s(1 + h) - s(1))/h` over `[1, 1 + h]` for
`h = 1/10ᵏ`. *Predict* the velocity at `t = 1`.

```scala mdoc:passthrough
lesson.show("s(t) := 4.9*t^2", "tabulate((s(1 + 1/10^k) - s(1))/(1/10^k), k, 1, 5)", "derive(s, t)")
```

In exact mode `4.9` is read as `49/10` (R8). The average velocities close in on `49/5 = 9.8`
metres per second, the value of `s'(t) = (49/10)·2t = 9.8t` at `t = 1`.

Example 2.3.5 finds the tangent line to `y = √x` at `x = 4`. The block reads `f(4)` and `f'(4)`,
then writes the line `T` with the two numbers:

```scala mdoc:passthrough
lesson.show("f(x) := x^(1/2)", "f(4)", "x := 4", "derive(f, x)", "unset x",
            "T(x) := 2 + 1/4*(x - 4)", "expand T(x)")
```

The tangent line is `y = x/4 + 1`. *Predict* how close it stays to `√x` at `x = 4.41`, where
`√x = 2.1` exactly:

```scala mdoc:passthrough
lesson.show("f(4.41)", "T(4.41)")
```

The line gives `841/400 = 2.1025` for `2.1`: off by `1/400` at a distance `0.41` from the point of
tangency.

**Your turn.**

1. *By hand, then check.* Find the tangent line to `y = x³ + 5` at `(1, 6)`. (CLP-1, section
   2.2, exercise 9.)
2. *With the tool.* Find the tangent lines to `f(x) = 3x² + 5x - 7` at `x = 1` and at `x = 3`.
   (APEX, Example 2.1.8.) The link below opens the REPL with `p` defined as this
   `f`.
3. *Explain why.* `C(w)` gives the calories in `w` grams of a dish. What does `C'(w)` describe,
   and in which units? (CLP-1, section 2.3, exercise 4.)

```scala mdoc:passthrough
lesson.prepare("p(x) := 3*x^2 + 5*x - 7")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `y = 3x + 3`. The derivative of `x³ + 5` is `3x²`, which is `3` at `x = 1`, so the line is
`y = 6 + 3(x - 1)`:

```scala mdoc:passthrough
lesson.show("derive(x^3 + 5, x)", "expand 6 + 3*(x - 1)")
```

**2.** `y = 11x - 10` at `x = 1`, and `y = 23x - 34` at `x = 3`. The derivative `3·2x + 5 = 6x + 5`
is `11` at `1` and `23` at `3`; the block reads `p` at each point, then writes each line:

```scala mdoc:passthrough
lesson.show("derive(p, x)", "p(1)", "p(3)", "expand 1 + 11*(x - 1)", "expand 35 + 23*(x - 3)")
```

**3.** `C'(w)` is the rate at which calories grow with the weight of the dish: approximately the
calories in one more gram, at a portion of `w` grams. Its units are calories per gram.

</details>

## Where the habit fails

The habit: find the formula for `f'`, and declare `f` not differentiable wherever the formula
breaks down. CLP-1, section 2.2, exercise 11 takes `f(x) = x|x|`:

```scala mdoc:passthrough
lesson.show("derive(x*abs(x), x)", "differentiable(x*abs(x), x)", "limit(h*abs(h)/h, h, 0)")
```

The rules give `|x| + x·x/|x|`, which divides by `0` at `x = 0`, and the habit would exclude `0`.
`differentiable` answers `true`, everywhere, and the definition agrees: the quotient at `0` is
`h|h|/h = |h|`, whose limit is `0`, so `f'(0) = 0`. The formula is `2|x|` everywhere else, and
`2|0| = 0` agrees. A formula that breaks at a point says only that the rules could not decide
there; the definition decides.

## Recall

Close this page and write down, without looking:

1. the definition of `f'(a)`;
2. three ways in which `f'(a)` can fail to exist;
3. the equation of the tangent line at `x = a`;
4. how to read `f` and `f'` at a point in Leonardo.

<details markdown="1">
<summary>Compare with</summary>

1. `f'(a)` is the limit of `(f(a + h) - f(a))/h` as `h → 0`, when it exists: the limit of the
   slopes of the secants through `(a, f(a))`.
2. The one-sided limits of the quotient differ (a corner); the quotient grows without bound (a
   vertical tangent); `f` is not continuous at `a`.
3. `y = f(a) + f'(a)(x - a)`.
4. Define `f(x) := …`, and `f(a)` is the value. For `f'(a)`, bind `x` to `a`, type
   `derive(f, x)`, then `unset x`.

</details>

## Mixed practice

1. Use the definition to find `f'(1)` for `f(x) = x² - 3x`, and check it with `derive`.
2. Find `a` and `b` so that `f(x) = x²` for `x ≤ 2` and `f(x) = ax + b` for `x > 2` is
   differentiable everywhere. (CLP-1, section 2.2, exercise 16.)
3. An object has position `s(t) = t⁴ - t²`. Find its velocity. (CLP-1, section 2.2, exercise 18.)
4. Where is `|x - 1|` not differentiable, and what are the one-sided slopes there?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `f'(1) = -1`. `f(1) = -2`, and the quotient `((1 + h)² - 3(1 + h) + 2)/h` simplifies to
`h - 1`. The rules give `2x - 3`, which is `-1` at `1` too.

```scala mdoc:passthrough
lesson.show("limit(((1 + h)^2 - 3*(1 + h) - (-2))/h, h, 0)", "derive(x^2 - 3*x, x)")
```

**2.** `a = 4` and `b = -4`. Differentiable implies continuous, so the two pieces meet at `2`:
`2a + b = 4`. The slopes must match too: `x²` has slope `4` at `2`, so `a = 4`, and then
`b = -4`. With those values the quotients from the left and from the right both tend to `4`:

```scala mdoc:passthrough
lesson.show("limit(((2 + h)^2 - 4)/h, h, 0, -)", "limit((4*(2 + h) - 4 - 4)/h, h, 0, +)")
```

**3.** `v(t) = 4t³ - 2t`, the derivative of the position:

```scala mdoc:passthrough
lesson.show("derive(t^4 - t^2, t)")
```

**4.** At `x = 1` only, where the slope is `-1` from the left and `1` from the right: the graph
is that of `|x|` moved one unit to the right.

```scala mdoc:passthrough
lesson.show("derive(abs(x - 1), x)", "differentiable(abs(x - 1), x)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 2.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_1.html) (subsection 2.1.2),
[section 2.2](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_def_deriv.html) (subsection
2.2.4), and [section 2.3](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_2_3.html)
(subsection 2.3.3).

## Next

[CA 02B](../02b/) replaces the limit by rules: sums, products, quotients, exponentials,
trigonometric functions and compositions, each differentiated without a difference quotient.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples
2.1.2, 2.1.5, 2.2.5, 2.2.7, 2.2.9, 2.2.10, 2.2.12, 2.3.1 and 2.3.5, and exercises 6, 7, 9, 11, 12,
15, 16, 17 and 18 of section 2.2 and exercise 4 of section 2.3. One exercise takes its function
from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)), Example 2.1.8.
**Changes:** the limits and derivatives are computed with Leonardo; exercise 9 of section 2.2 is split between the first and third cycles; exercise 17
adds the quotient at `-1`; and the prose is this course's own. No passage of either book is
reproduced. The warm-up and mixed practice 1 and 4 are the course's own. The picture is the
course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
