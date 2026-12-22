---
title: "CA 03B - Growth, decay and cooling"
permalink: /ca/03b/
nav_order: 9
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 03B - Growth, decay and cooling

**Goal:** after this lesson you can solve the equations of decay, cooling and growth, fix their
constant from a measurement, and check the answer from the differential equation itself.

**Before you start**

- **Prerequisites:** [CA 03A](../03a/) (velocity and related rates) and [CA 02C](../02c/)
  (the chain rule and the logarithm).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 3.3, Exponential Growth and Decay](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_ExpGthDecay.html),
  subsections 3.3.1 to 3.3.3.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [8.4, Modeling with Differential Equations](https://opentext.uleth.ca/apex-calculus/sec_Modeling.html),
  subsection 8.4.1.
- **Time:** one session of about 25 minutes, and twenty minutes for the warm-up, the recall and
  the mixed practice.

**You will use:**
[`ode`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#ordinary-differential-equations),
new in this lesson, with
[`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. A body moves along a line with `x(t) = t² - 4t`. When does it halt, and where is it then?
   ([CA 03A](../03a/))
2. The side of a square grows at 2 cm/s. How fast does its area grow when the side is 5 cm?
   ([CA 03A](../03a/))
3. Differentiate `e^(3t)` and `ln(5t)`. ([CA 02C](../02c/))

<details markdown="1">
<summary>Answers</summary>

1. At `t = 2`, at `x = -4`. The velocity `2t - 4` is zero only there, and `x(2) = 4 - 8`.
2. At 20 cm²/s. The area is `A = s²`, so `A' = 2s·s' = 2·5·2`.
3. `3e^(3t)` and `1/t`, by the chain rule. For the logarithm it gives `5/(5t)`, and the `5`
   cancels.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[CA 03A](../03a/) read rates from formulas. From a position it read the velocity. From an equation
that ties two quantities it read how their rates are tied. This lesson turns the question round.
A radioactive sample, a cooling cup and a growing population each change at a rate set by the
quantity itself. From that rule alone, what is the formula?

Think of a quantity that sets its own pace: the more there is, the faster it changes. A large
mass of ¹⁴C loses a lot each year, and a small one loses little. But the fraction lost stays the
same. Every 5730 years, half of what is left goes, whatever was there to start. So equal times
multiply the quantity by equal factors. **A quantity that does that is an exponential.** A glass
of iced tea does the same with its gap to the room. Every 5 minutes the gap shrinks to 4/5 of
what it was.

![Two panels. Left: a stick figure stands beside three piles of blocks, eight, four and two blocks high, with an arrow marked 5730 years from each pile to the next, and says: every 5730 years, half of what's left goes. Right: a glass of iced tea in a room at 30 degrees, beside three bars that show its gap to the room, 25, 20 and 16 degrees, with an arrow marked 5 minutes from each bar to the next; a stick figure says: every 5 minutes, the gap to the room shrinks to 4/5. The caption says that when a quantity sets its own rate, the more there is the faster it changes; that equal times then multiply it by equal factors, a half every 5730 years, 4/5 every 5 minutes; and that a quantity that does that is an exponential.](CA%20-%2003B%20-%20Comic.svg)

The lesson has one cycle, on growth, decay and cooling. It covers three models. We solve each one
by its formula, and then `ode` checks it from its differential equation.

## Growth, decay and cooling

**Read:** CLP-1,
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_ExpGthDecay.html), subsections
3.3.1 to 3.3.3. Study them before going on.

**Key idea.**

- *Decay:* `Q' = -kQ` exactly when `Q(t) = Q(0)·e^(-kt)` (CLP-1, Theorem 3.3.2 and Corollary
  3.3.4). The *half-life* is `ln 2/k`. CLP writes `log` for the natural logarithm, and Leonardo
  writes `ln`.
- *Newton's law of cooling:* `T' = K(T - A)`, with `A` the temperature around. It holds exactly
  when `T(t) = (T(0) - A)·e^(Kt) + A` (Corollary 3.3.8).
- *Malthusian growth:* `P' = bP`, so `P(t) = P(0)·e^(bt)`.
- Each model has one constant, and a second measurement fixes it. Take logarithms and solve for
  the constant.
- `ode(f, y, t, t0, y0, t1)` integrates `y' = f` from `y(t0) = y0` and answers `y(t1)`. It is a
  check from a second direction, because it never uses the formula.
- In exact mode a logarithm enters as a decimal, so these answers come in decimals
  ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

How old is a parchment? CLP-1's Examples 3.3.3 and 3.3.5 answer by carbon dating. ¹⁴C has a
half-life of 5730 years, and a parchment holds 64% of the ¹⁴C of living plants. *Predict* its
age to the nearest thousand years.

```scala mdoc:passthrough
lesson.show("k := ln(2)/5730", "ln(2)/k", "solve(exp(-k*t) = 64/100, t)", "unset t",
            "ode(-k*Y, Y, t, 0, 1, 3689)")
```

Is `k` really `1.2E-4`? No: the echo only shows `k` rounded. The stored value keeps all its
digits, as `ln(2)/k` confirms. `solve` takes the logarithm of `e^(-kt) = 0.64` itself. The
parchment is about 3700 years old. `ode` integrates `Y' = -kY` from `Y(0) = 1`, and it lands on
`0.64` at that age.

Now the iced tea of CLP-1's Example 3.3.9. A glass of iced tea at 5° stands in a room at 30°,
and after 5 minutes it is at 10°. Then `25·e^(5K) = 20`, so `K = ln(4/5)/5`. *Predict* the tea's
temperature at 10 minutes, and then find when it reaches 20°:

```scala mdoc:passthrough
lesson.show("K := ln(4/5)/5", "T(t) := 30 - 25*exp(K*t)", "T(10)", "solve(T(t) = 20, t)", "unset t",
            "ode(K*(Y - 30), Y, t, 0, 5, 10)")
```

After 10 minutes the tea is at 14°. Each step of 5 minutes multiplies its gap to the room by `4/5`, and
`25·(4/5)² = 16`. It reaches 20° after about 20.5 minutes. `ode` integrates Newton's law itself,
and it agrees.

**Your turn.**

1. *By hand, then check.* 6 g of polonium-210 decay to 1 g in one year. What is the half-life?
   (CLP-1, exercises for § 3.3.1, exercise 8.)
2. *With the tool.* A stone heated to 500 °C is left outside at 0 °C. After 10 minutes it is at
   100 °C, and now it is at 50 °C. How long ago was it taken from the fire? (CLP-1, exercises for
   § 3.3.2, exercise 6.) Work it in the
   [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
3. *Explain why.* CLP-1's Example 3.3.13 fits world population with 2 billion in 1927 and 4
   billion in 1974, and predicts about 25.4 billion for 2100. Leonardo predicts more. Why?

<details markdown="1">
<summary>Solutions</summary>

**1.** The half-life is `ln 2/ln 6` years, which is about 0.387 years or 141 days. One year
multiplies the mass by `1/6`, so `e^(-k) = 1/6` and `k = ln 6`:

```scala mdoc:passthrough
lesson.show("ln(2)/ln(6)", "365*ln(2)/ln(6)")
```

**2.** About 14.3 minutes ago. The air is at 0 °C, so `T = 500·e^(Kt)`, and 10 minutes give
`e^(10K) = 1/5`. The stone is at 50 °C when `e^(Kt) = 1/10`, that is, when `Kt = ln(1/10)`. `ode`
checks it from the other end. Integrating Newton's law for 14.31 minutes brings 500 °C down to
50 °C.

```scala mdoc:passthrough
lesson.show("K2 := ln(1/5)/10", "solve(500*exp(K2*t) = 50, t)", "unset t",
            "ode(K2*Y, Y, t, 0, 500, 14.30677)")
```

**3.** CLP rounds the growth rate before using it. The doubling time of 47 years gives
`b = ln 2/47 = 0.014748...`, and 2100 is `t = 173`. With all its digits, `2·e^(173b)` is about
25.6 billion. With `b` rounded to `0.0147`, it is 25.4 billion. Why does such a small rounding
matter? The exponent multiplies the rounding error of `b` by 173:

```scala mdoc:passthrough
lesson.show("b := ln(2)/47", "2*exp(173*b)", "2*exp(0.0147*173)")
```

</details>

## Recall

Close this page and write down, without looking:

1. the solution of `Q' = -kQ`, and the half-life;
2. the solution of Newton's law of cooling `T' = K(T - A)`;
3. how a model's constant is fixed from a measurement;
4. what `ode` answers.

<details markdown="1">
<summary>Compare with</summary>

1. `Q = Q(0)·e^(-kt)`, with half-life `ln 2/k`. Growth `P' = bP` gives `P = P(0)·e^(bt)`.
2. `T = (T(0) - A)·e^(Kt) + A`. The gap to the surroundings decays exponentially.
3. Put a second measurement into the formula and take logarithms. For example, `e^(5K) = 4/5`
   gives `K = ln(4/5)/5`.
4. `ode(f, y, t, t0, y0, t1)` gives the value at `t1` of the solution of `y' = f` with
   `y(t0) = y0`. It finds that value without the formula.

</details>

## Mixed practice

1. Bacteria triple every 9 hours. How long do they take to double? (CLP-1, further problems for
   § 3.3, exercise 7.)
2. From [CA 03A](../03a/). A body moves along a line with `x(t) = 10·e^(-t/2)`. Show that its
   velocity is proportional to its position, and find its acceleration at `t = 0`.
3. Coffee at 200 °F cools in a room at 72 °F, and after 3 minutes it is at 190 °F. When is it at
   165 °F? (APEX, Example 8.4.3.)
4. From [CA 02C](../02c/): check with `derive` that `u(t) = (u₀ - a)·e^(ct) + a` satisfies
   Newton's law `u' = c(u - a)`, whatever the constants `u₀`, `a` and `c`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** About 5.68 hours. The count is `P(0)·3^(t/9)`, so it doubles when `3^(t/9) = 2`, that is,
at `t = 9·ln 2/ln 3`:

```scala mdoc:passthrough
lesson.show("9*ln(2)/ln(3)", "solve(3^(t/9) = 2, t)", "unset t")
```

**2.** The velocity is `-x/2`, and the acceleration at `t = 0` is `5/2`. The velocity
`-5·e^(-t/2)` is `-1/2` times the position. So the body moves like a decaying quantity with
`k = 1/2`. It moves ever more slowly toward the origin and never reaches it. `simplify` reduces
the ratio of velocity to position to a constant:

```scala mdoc:passthrough
lesson.show("xb := 10*exp(-t/2)", "derive(xb, t)", "simplify derive(xb, t)/xb", "derive(derive(xb, t), t)",
            "t := 0", "derive(derive(xb, t), t)", "unset t")
```

**3.** After about 11.8 minutes. The gap to the room starts at 128 °F and is 118 °F after 3
minutes, so `e^(-3k) = 118/128`. The coffee is at 165 °F when the gap is 93 °F:

```scala mdoc:passthrough
lesson.show("kc := ln(128/118)/3", "solve(72 + 128*exp(-kc*t) = 165, t)", "unset t")
```

**4.** It does: `u' - c(u - a)` simplifies to `0` whatever the constants. By the chain rule,
`u' = c·(u₀ - a)·e^(ct)`, and `u - a` is `(u₀ - a)·e^(ct)`. At `t = 0`, `u` is `u₀`. In the REPL
the constant is written `u0`:

```scala mdoc:passthrough
lesson.show("u := (u0 - a)*exp(c*t) + a", "derive(u, t)", "simplify derive(u, t) - c*(u - a)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_ExpGthDecay.html) (subsection
3.3.4).

## Next

[CA 03C](../03c/) turns the tangent line into a family of better and better approximations,
called the Taylor polynomials. It also bounds the error they make. The exponentials of this
lesson are among the functions it approximates.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their data from CLP-1: Examples 3.3.3,
3.3.5, 3.3.9 and 3.3.13; exercise 8 for § 3.3.1, exercise 6 for § 3.3.2, and further problem 7
of section 3.3. Mixed practice 3 takes its data from Hartman et al., *APEX Calculus* (CC BY-NC
4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)), Example
8.4.3. **Changes:** the computations are done with Leonardo, and `ode` checks each model from its
differential equation; and the prose is this course's own. No passage of either book is
reproduced. The warm-up and mixed practice 2 and 4 are the course's own. The comic is the
course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
