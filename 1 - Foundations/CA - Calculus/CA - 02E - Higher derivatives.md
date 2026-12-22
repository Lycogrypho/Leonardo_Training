---
title: "CA 02E - Higher derivatives"
permalink: /ca/02e/
nav_order: 7
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 02E - Higher derivatives

**Goal:** after this lesson you can compute derivatives of higher order, read from velocity and
acceleration whether a moving object speeds up or slows down, and find the second derivative of
a curve given by an equation.

**Before you start**

- **Prerequisites:** [CA 02D](../02d/) (the slope `-Fₓ/Fᵧ` of a curve given by an equation, the
  mean value theorem) and [CA 02C](../02c/) (the chain rule).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 2.14, Higher Order Derivatives](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_higher_diff.html).
- **Alternatives:** Hartman et al., *APEX Calculus*, the subsections on higher order derivatives
  of [2.3, Basic Differentiation Rules](https://opentext.uleth.ca/apex-calculus/sec_basic_diff_rules.html),
  and the subsection on the second derivative of
  [2.6, Implicit Differentiation](https://opentext.uleth.ca/apex-calculus/sec_imp_deriv.html).
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and
  twenty for the warm-up, the recall and the mixed practice.

**You will use:** [`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation),
nested for higher derivatives, and [`:=`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment)
to keep a derivative as a formula and read it at a point.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Find the slope of the curve `xy = 6` at `(2, 3)`. ([CA 02D](../02d/))
2. Which point `c` does the mean value theorem promise for `x²` on `[0, 2]`? ([CA 02D](../02d/))
3. Differentiate `cos(x³)`. ([CA 02C](../02c/))

<details markdown="1">
<summary>Answers</summary>

1. `-3/2`. With `F = xy - 6`, the slope `-Fₓ/Fᵧ` is `-y/x`, which is `-3/2` at `(2, 3)`.
2. `c = 1`. The secant slope is `(4 - 0)/2 = 2`, and `2c = 2`.
3. `-3x²·sin(x³)`, by the chain rule. The outside gives `-sin(x³)`, and the inside adds the
   factor `3x²`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Is a car that is moving forward also speeding up? The velocity alone cannot tell you.
[CA 02C](../02c/) completed the rules that differentiate a formula, and [CA 02D](../02d/) found the
slope of a curve given by an equation. Now notice that a derivative is itself a function, so it
has a derivative of its own. That is the second derivative, then comes the third, and so on. The
second matters most. For a moving object it is the acceleration, which says whether the object
speeds up or slows down. For a graph it measures the bending that [CA 03F](../03f/) uses to
sketch it.

Think of a car's dashboard. The odometer says how far the car has gone, which is the position
`s`. The speedometer says how fast the odometer turns, which is the velocity `s'`. How fast the
speedometer's needle moves is what presses you into the seat. That is the acceleration `s''`.
Each instrument reads the rate of change of the one before. A higher derivative is exactly that,
and nothing more.

![Two panels. Left: a stick-figure driver points at a dashboard and says: the odometer is where we are, s; how fast it turns is the speedometer, s'. Right: the speedometer's needle swings up, and the driver, pressed back into the seat, says: and how fast the needle moves is what pushes me into the seat, s''. The caption says that each derivative is the rate of change of the one before, position s, velocity s', acceleration s'', and that when velocity and acceleration have the same sign the speed grows, and when they differ it falls.](CA%20-%2002E%20-%20Comic.svg)

The lesson has one cycle, on higher derivatives. Then "Where the habit fails" shows a term that
the second derivative of a curve given by an equation needs, and that is easy to forget.

## Higher derivatives

**Read:** CLP-1, [section 2.14](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_higher_diff.html).
Study it before going on.

**Key idea.**

- The *second derivative* is the derivative of the derivative, `f'' = (f')'`, and so on
  (Definition 2.14.1). At the prompt, `derive` takes one variable, so `f''` is
  `derive(derive(f, x), x)`.
- For a position `s(t)`, `s'` is the velocity and `s''` is the acceleration. **The speed `|s'|`
  increases when velocity and acceleration have the same sign, and decreases when they differ.**
- For an implicit curve, `y'` is a formula in `x` and `y`. Differentiate it again, with `y` still
  depending on `x`. This gives `y'' = ∂(y')/∂x + ∂(y')/∂y · y'`, which in Leonardo is
  `derive(yp, x) + derive(yp, y)*yp`. Then substitute `y'` at the point.
- The usual trap is to differentiate `y'` in `x` alone, as if `y` were a constant ("Where the
  habit fails").

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What happens to a power if you keep differentiating it? CLP-1's Example 2.14.2 differentiates
`xⁿ` repeatedly. For `x⁵`, *predict* the second, the fifth and the sixth derivatives:

```scala mdoc:passthrough
lesson.show("derive(derive(x^5, x), x)",
            "derive(derive(derive(derive(derive(x^5, x), x), x), x), x)",
            "derive(derive(derive(derive(derive(derive(x^5, x), x), x), x), x), x)")
```

The answers are `5·4·x³ = 20x³`, then `5! = 120`, then `0`. Each derivative lowers the power by
one. After `n` steps only the constant `n!` is left, and the next derivative removes it.

Example 2.14.4 returns to the curve of Example 2.11.1, `y = y³ + xy + x³`. The book's
`y' = (y + 3x²)/(1 - x - 3y²)` is the `slope` found in [CA 02D](../02d/). It is only written with
the opposite sign above and below. *Predict* `y''` at `(1, -1)` from the book, and then compare:

```scala mdoc:passthrough
lesson.show("yp := (y + 3*x^2)/(1 - x - 3*y^2)", "ypp := derive(yp, x) + derive(yp, y)*yp",
            "x := 1", "y := -1", "yp", "ypp", "unset x", "unset y")
```

Both are `-2/3` at `(1, -1)`, as in the book. Did we have to substitute `y'` into `ypp` by hand?
No. `ypp` holds `yp` inside it, so the substitution happens by itself when `x` and `y` are bound.

**Your turn.**

1. *By hand, then check.* Find `f''(x)` for `f(x) = (ln x - 1)x`. (CLP-1, section 2.14, exercise
   5.)
2. *With the tool.* A particle has height `h(t) = t³ - t² - 5t + 10`. Is it getting faster or
   slower at `t = 1`? (CLP-1, section 2.14, exercise 11.) The link below opens the
   REPL with `h` defined.
3. *Explain why.* Is the fourth derivative of `sin x` equal to `sin x`? Of `cos x`? Of `tan x`?
   (CLP-1, section 2.14, exercise 13.)

```scala mdoc:passthrough
lesson.prepare("h := t^3 - t^2 - 5*t + 10")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `f''(x) = 1/x`. The product rule gives `f'(x) = (1/x)·x + (ln x - 1) = ln x`, and then
`f'' = 1/x`. Leonardo collects the terms `-1/x²·x + 1/x + 1/x = -1/x + 2/x`, and it prints the
result as `x^(-1)`:

```scala mdoc:passthrough
lesson.show("derive(derive((ln(x) - 1)*x, x), x)")
```

**2.** It is getting slower. At `t = 1` the velocity is `-4` and the acceleration is `4`. So the
particle moves down, and the acceleration acts against the motion. The speed `|v|` decreases.

```scala mdoc:passthrough
lesson.show("v := derive(h, t)", "a := derive(v, t)", "t := 1", "v", "a", "unset t")
```

**3.** Yes for `sin x` and `cos x`, no for `tan x`. Each derivative of `sin` or `cos` moves one
step around `sin → cos → -sin → -cos → sin`, so four steps return to the start. Leonardo writes
`-(-sin(x))` for `sin x`. For `tan`, one point settles it. At `x = π/4`, `tan x = 1`, but the
fourth derivative is `80`. Its formula is too long to read, and the value at a point is enough.
The value comes as the decimal `80.0`, with the exact `80` in its note.

```scala mdoc:passthrough
lesson.show("derive(derive(derive(derive(sin(x), x), x), x), x)",
            "expand derive(derive(derive(derive(cos(x), x), x), x), x)",
            "x := pi/4", "tan(x)", "derive(derive(derive(derive(tan(x), x), x), x), x)", "unset x")
```

</details>

## Where the habit fails

Here is the habit: `y'` is a formula in `x` and `y`, so you differentiate it in `x`. What goes
wrong? On the curve of Example 2.14.4, this habit ignores that `y` moves with `x`:

```scala mdoc:passthrough
lesson.show("x := 1", "y := -1", "derive(yp, x)", "ypp", "unset x", "unset y")
```

`derive(yp, x)` holds `y` fixed and gives `-16/9`, but the true `y''` is `-2/3`. The missing term
is `∂(y')/∂y · y'`. It is the chain rule applied to the `y` inside `y'`. **The same chain rule that
put `y'` into the first derivative puts this term into the second.** CLP-1 warns of it in section
2.14: `y` is a function of `x`, not a constant.

## Recall

Close this page and write down, without looking:

1. the second derivative, and how to compute it at the prompt;
2. what the signs of velocity and acceleration say about the speed;
3. how to compute `y''` on an implicit curve;
4. what is left of `xⁿ` after `n` derivatives, and after `n + 1`.

<details markdown="1">
<summary>Compare with</summary>

1. `f'' = (f')'`, the derivative of the derivative. At the prompt it is
   `derive(derive(f, x), x)`.
2. The speed `|s'|` increases when `s'` and `s''` have the same sign, and decreases when they
   differ.
3. Differentiate `y'` in `x` and in `y`, and add the second times `y'`. In Leonardo this is
   `derive(yp, x) + derive(yp, y)*yp`.
4. The constant `n!`, then `0`.

</details>

## Mixed practice

1. On the unit circle `x² + y² = 1`, express `y''` in terms of `y`, and check it at
   `(3/5, 4/5)`. (CLP-1, section 2.14, exercise 7.)
2. Compute the second derivative of `arctan x`. (CLP-1, section 2.14, exercise 6.)
3. Find the point that the mean value theorem promises for `1/x` on `[1, 4]`.
   ([CA 02D](../02d/))
4. Differentiate `e^(sin x)`. ([CA 02C](../02c/))

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `y'' = -1/y³`. We start from `y' = -x/y`. The formula for `y''` gives
`-1/y - (x/y²)(x/y) = -(x² + y²)/y³`, which is `-1/y³` on the circle. At `(3/5, 4/5)` both sides
are `-125/64`:

```scala mdoc:passthrough
lesson.show("yc := -x/y", "ycc := derive(yc, x) + derive(yc, y)*yc", "x := 3/5", "y := 4/5", "ycc",
            "-1/y^3", "unset x", "unset y")
```

**2.** `-2x/(1 + x²)²`, by the chain rule on `(1 + x²)⁻¹`. Leonardo writes the square as a
product:

```scala mdoc:passthrough
lesson.show("derive(derive(atan(x), x), x)")
```

**3.** `c = 2`. The secant slope is `(1/4 - 1)/3 = -1/4`, and `-1/c² = -1/4` gives `c = ±2`.
Only `2` lies in `(1, 4)`. `solve` binds both roots, and the block unsets them:

```scala mdoc:passthrough
lesson.show("solve(derive(1/x, x) = -1/4, x)", "unset x_1", "unset x_2")
```

**4.** `cos x·e^(sin x)`, by the chain rule. The outside, `eᵘ`, is its own derivative, and the
inside adds the factor `cos x`:

```scala mdoc:passthrough
lesson.show("derive(exp(sin(x)), x)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 2.14](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_higher_diff.html) (subsection
2.14.2).

## Next

[CA 03A](../03a/) puts derivatives to work on quantities that change in time. It covers velocity
and acceleration, related rates, and exponential growth and decay. The velocity and acceleration
of this lesson are where it starts.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples
2.14.2 and 2.14.4, and exercises 5, 6, 7, 11 and 13 of section 2.14. **Changes:** the second
derivative of an implicit curve is computed by the chain rule on `y'`, and the prose is this
course's own. No passage of the book is reproduced. The warm-up and mixed practice 3 and 4 are
the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
