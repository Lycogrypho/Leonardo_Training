---
title: "CA 05C - Separable equations"
permalink: /ca/05c/
nav_order: 18
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 05C - Separable equations

**Goal:** after this lesson you can solve a separable differential equation by hand, fix its
constant from a starting value, and check the solution with `ode`.

**Before you start**

- **Prerequisites:** [CA 05B](../05b/) for the average of a function, [CA 04B](../04b/) for
  antiderivatives by substitution, and [CA 03B](../03b/) for `ode` in growth and decay.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 2.4, Separable differential equations](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_sep_de.html).
  Read subsection 2.4.1 and the optional subsections 2.4.3 (Newton's law of cooling) and 2.4.4
  (population growth).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [8.2 Separable differential equations](https://opentext.uleth.ca/apex-calculus/sec_Separable.html).
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`ode`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#ordinary-differential-equations),
met in [CA 03B](../03b/), to check a solution found by hand.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. A spring has `k = 100` N/m. How much work stretches it from its natural length to 0.2 m
   beyond it? ([CA 05B](../05b/))
2. Find the average of `x³` on `[0, 2]`. ([CA 05B](../05b/))
3. Find `∫ 2x/(x² + 2) dx`. ([CA 04B](../04b/))

<details markdown="1">
<summary>Answers</summary>

1. The work is `2` J, because `∫₀^0.2 100x dx = 50·0.2²`.
2. The average is `2`. The integral `∫₀² x³ dx = 4` is divided by the length `2`.
3. The answer is `ln(x² + 2) + C`, with `u = x² + 2`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What if the unknown is not a number but a whole function? [CA 05B](../05b/) priced each slice of a
region and added the prices up. This lesson integrates for another reason: to solve an equation
whose unknown is a function. A *differential equation* links `y` to its own derivative. Sometimes
the right-hand side is a factor in `x` times a factor in `y`. Then the equation is *separable*, and
two integrals solve it. Growth and decay, Newton's law of cooling and the logistic growth of a
population are all of this kind.

Think of a mixed pile of post, sorted into two trays before anyone opens a letter. Everything that
carries a `y`, `dy` included, goes into the left tray. Everything that carries an `x`, `dx`
included, goes into the right one. Only then do you deal with each tray, each by its own integral.
One constant joins the two sides, and the starting value fixes it. The trays are the two sides of
the equation, and the sorting is the separation.

![Two panels. Left: a stick figure sorts cards from a pile labelled dy/dx = x e^(-y) into two trays, one marked y and one marked x, and says: every y to the left, every x to the right. The y tray holds e^y dy, the x tray holds x dx. Right: the figure points at the integral of e^y dy set equal to the integral of x dx, and below it e^y = x²/2 + C, and says: now integrate each side, and one constant is enough. The caption says that a separable equation is sorted before it is solved: the y's go to one side with dy, the x's to the other with dx; each side is integrated on its own, and the starting value fixes the single constant.](CA%20-%2005C%20-%20Comic.svg)

The lesson has one cycle, separable equations. Then "Where the habit fails" shows a separable
equation whose formula outlives its solution.

## Separable equations

**Read:** CLP-2,
[section 2.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_sep_de.html), subsection 2.4.1,
with the optional subsections 2.4.3 and 2.4.4. Study them before going on.

**Key idea.**

- An equation `dy/dx = f(x)·g(y)` is *separable* (CLP-2, Definition 2.4.1). Divide by `g(y)` and
  integrate both sides, `∫ dy/g(y) = ∫ f(x) dx`. Then solve for `y`. The initial condition fixes
  the constant.
- `dy/dx = a(y - b)` has the solution `y = (y(0) - b)e^(ax) + b` (Theorem 2.4.4). Growth, decay
  and Newton's law of cooling are all this equation.
- To check a solution, compare it with
  [`ode(f, y, x, x0, y0, x1)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#ordinary-differential-equations).
  It answers `y(x1)` for `y' = f`, `y(x0) = y0`. It solves some linear equations in closed form,
  and others numerically, by a Runge-Kutta method.
- CLP writes `log` for the natural logarithm. In Leonardo that is `ln`, and `log` is base 10.
- The usual trap: the constant goes in when you integrate, before you solve for `y`. So
  `ln y = x + C` gives `y = A·eˣ`, not `eˣ + C`.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes
answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's solve CLP-2, Example 2.4.2: `dy/dx = x·e⁻ʸ` with `y(0) = 1`. Separating gives
`eʸ dy = x dx`, so `eʸ = x²/2 + C`. At `x = 0` this gives `C = e`, so `y = ln(x²/2 + e)`.
*Predict* `y(2)` from the formula. Then let `ode` solve the equation on its own, at `x = 2` and
`x = 5`:

```scala mdoc:passthrough
lesson.show("ode(x*exp(-y), y, x, 0, 1, 2)", "ln(2 + e)", "ode(x*exp(-y), y, x, 0, 1, 5)",
            "ln(25/2 + e)")
```

The solver never saw the formula, and the two agree at both points.

How fast does a cold drink warm up? CLP-2, Example 2.4.14 takes iced tea at 5° in a room at 30°.
It warms to 10° in 5 minutes. Newton's law of cooling is `dT/dt = K(T - 30)`, so by Theorem
2.4.4 `T = 30 - 25e^(Kt)`. The reading at 5 minutes fixes `K`. `solve` binds `K`, and the next
lines use it ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). *Predict* the
temperature at 10 minutes.

```scala mdoc:passthrough
lesson.show("solve(30 - 25*exp(5*K) = 10, K)", "ln(4/5)/5", "ode(K*(T - 30), T, t, 0, 5, 10)",
            "solve(30 - 25*exp(K*t) = 20, t)", "unset t", "unset K")
```

The constant is `K = (1/5)·ln(4/5) ≈ -0.04463`. The tea is at 14° after 10 minutes, and it
reaches 20° after about 20.5 minutes, as in CLP.

Now a population. CLP-2, Example 2.4.20 models the world population, in billions, `t` years after
1986. It uses the logistic equation `dy/dt = (2/9500)·y·(100 - y)` with `y(0) = 5`. Separating,
with partial fractions on the left, gives `y = 100/(1 + 19e^(-2t/95))`. *Predict* the population
in 2000:

```scala mdoc:passthrough
lesson.show("ode(2/9500*y*(100 - y), y, t, 0, 5, 14)", "100/(1 + 19*exp(-2*14/95))",
            "ode(2/9500*y*(100 - y), y, t, 0, 5, 114)", "100/(1 + 19*exp(-2*114/95))")
```

The population is about 6.6 billion in 2000 and 36.7 billion in 2100. The solver and the formula
give the same values.

**Your turn.**

1. *By hand, then check.* Solve `dy/dx = 2x/eʸ` with `y(0) = ln 2`. (CLP-2, section 2.4,
   exercise 10.)
2. *With the tool.* `P(t)` satisfies `dP/dt = 4P - P²` with `P(0) = 2`. Find `P(t)`, its value at
   `t = 0.5`, and its limit as `t` grows. (CLP-2, section 2.4, exercise 27.)
3. *Explain why.* `y = f(x)` solves `dy/dx = xy`. Is `f(x) + C` a solution too, for every
   constant `C`? (CLP-2, section 2.4, exercise 4.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The solution is `y = ln(x² + 2)`. Separating gives `eʸ dy = 2x dx`, so `eʸ = x² + C`.
Then `y(0) = ln 2` gives `C = 2`. At `x = 1` the solver and the formula agree:

```scala mdoc:passthrough
lesson.show("ode(2*x/exp(y), y, x, 0, ln(2), 1)", "ln(3)")
```

**2.** The solution is `P = 4/(1 + e⁻⁴ᵗ)`, with `P(0.5) ≈ 3.523`, and the limit is 4. Separating
gives `dP/(P(4 - P)) = dt`. The left side splits as `1/(P(4 - P)) = (1/4)(1/P + 1/(4 - P))`.
Adding the two fractions confirms it. Integrating gives `(1/4)·ln(P/(4 - P)) = t + C`. At `t = 0`,
`P/(4 - P) = 1`, so `P/(4 - P) = e⁴ᵗ`. Solving for `P` gives the formula. `ode` at `t = 0.5`
agrees with it:

```scala mdoc:passthrough
lesson.show("ode(4*P - P^2, P, t, 0, 2, 0.5)", "4/(1 + exp(-2))", "limit(4/(1 + exp(-4*t)), t, inf)")
```

**3.** No. Only `C = 0` works. If `f' = xf`, then `(f + C)' = f' = xf`, but the equation asks for
`x(f + C)`. Multiples of `f` are solutions instead, `y = A·e^(x²/2)`. Why a factor and not a sum?
The constant enters as `ln|y| = x²/2 + C` and leaves as a factor. So starting from `y(0) = 2`
instead of 1 doubles the value at `x = 1`. It does not add 1:

```scala mdoc:passthrough
lesson.show("ode(x*y, y, x, 0, 1, 1)", "ode(x*y, y, x, 0, 2, 1)", "1 + exp(1/2)", "2*exp(1/2)")
```

</details>

## Where the habit fails

The habit is to separate, integrate, solve for `y`, and trust the formula wherever it is defined.
Is that safe? CLP-2, Example 2.4.5 separates `dy/dx = y²` and gets `-1/y = x + C`. With
`y(0) = 1` this gives `y = 1/(1 - x)`. The formula is defined at `x = 2`, where it gives `-1`.
*Predict* what `ode` answers there.

```scala mdoc:passthrough
lesson.show("ode(y^2, y, x, 0, 1, 0.9)", "yf(x) := 1/(1 - x)", "yf(0.9)", "ode(y^2, y, x, 0, 1, 2)",
            "yf(2)", "ode(y^2, y, x, 0, 0, 5)")
```

At `x = 0.9` the solver and the formula agree on 10. At `x = 2` the solver declines, and the call
comes back as itself ([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). The solver is
right. **The solution through `(0, 1)` grows without bound as `x` approaches 1, and it does not
exist beyond it.** The `-1` at `x = 2` belongs to another branch of the hyperbola. No solution
that starts at `(0, 1)` reaches it.

The last line shows a second loss. Dividing by `y²` assumed `y ≠ 0`. So the constant solution
`y = 0` is missing from the formula, while `ode` finds it from `y(0) = 0`.

## Recall

Close this page and write down, without looking:

1. the steps that solve a separable equation, and two ways to check the answer;
2. the solution of `dy/dx = a(y - b)`, and three things it models;
3. what separating can lose.

<details markdown="1">
<summary>Compare with</summary>

1. Separate as `dy/g(y) = f(x) dx`. Integrate both sides, with one constant. Use the initial
   condition, and solve for `y`. To check, substitute into the equation, or compare with `ode` at
   a few points.
2. The solution is `y = (y(0) - b)e^(ax) + b`. It models growth, decay and Newton's law of
   cooling.
3. Separating can lose the constant solutions where `g(y) = 0`. It can also lose the interval: a
   formula can stay defined past the point where the solution stops existing.

</details>

## Mixed practice

1. Solve `dy/dx = x³y` with `y(0) = 1`, and check `y(1)`. (CLP-2, section 2.4, exercise 18.)
2. Solve `dy/dx = y·cos x` with `y(0) = 2`, and check `y(π/2)`.
3. From [CA 05B](../05b/): the iced tea of the second worked example follows
   `T = 30 - 25e^(Kt)`, with `K = (1/5)·ln(4/5)`. Find its average temperature over the first 10
   minutes.
4. From [CA 03B](../03b/): 50 g of a substance decay by `dQ/dt = -Q/10`, with `t` in years. When
   is half of it left?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, work them on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** The solution is `y = e^(x⁴/4)`, so `y(1) = e^(1/4)`. Separating gives `dy/y = x³ dx`, so
`ln|y| = x⁴/4 + C`. Then `y(0) = 1` gives `C = 0`:

```scala mdoc:passthrough
lesson.show("ode(x^3*y, y, x, 0, 1, 1)", "exp(1/4)")
```

**2.** The solution is `y = 2e^(sin x)`, so `y(π/2) = 2e`. Separating gives `dy/y = cos x dx`, so
`ln|y| = sin x + C`. Then `y(0) = 2` gives `e^C = 2`. The solver and the formula agree:

```scala mdoc:passthrough
lesson.show("ode(y*cos(x), y, x, 0, 2, pi/2)", "2*exp(1)")
```

**3.** The average is about 9.83°. It is
`(1/10)∫₀¹⁰ (30 - 25e^(Kt)) dt = 30 - (5/(2K))(e^(10K) - 1)`. Since `e^(10K) = (4/5)² = 16/25`,
the average is `30 + 9/(10K)`. The integral and the formula agree:

```scala mdoc:passthrough
lesson.show("integral(30 - 25*exp(ln(4/5)/5*t), t, 0, 10)/10", "30 + 9/(10*(ln(4/5)/5))")
```

The tea goes from 5° to 14°. Its average is above 9.5°, the value halfway between. Why? The tea
warms fastest at the start, so it spends more of the 10 minutes on the warmer side.

**4.** Half is left after `10·ln 2 ≈ 6.93` years. By Theorem 2.4.4, `Q = 50e^(-t/10)`, and
`Q = 25` when `e^(-t/10) = 1/2`. `solve` finds the time in decimals. `ode`, run up to `10·ln 2`,
finds 25 g left:

```scala mdoc:passthrough
lesson.show("solve(50*exp(-t/10) = 25, t)", "unset t", "10*ln(2)", "ode(-y/10, y, t, 0, 50, 10*ln(2))")
```

</details>

## More practice

Try CLP-2's exercises at the end of
[section 2.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_sep_de.html), numbers 10 to 28.
The answers are in the book's appendix.

## Next

[CA 06A](../06a/) returns to finding antiderivatives. It covers integration by parts, which undoes
the product rule, and the integrals of powers of sines and cosines. Some of CLP's exercises on
[CA 05B](../05b/)'s topics need it. One example is the average of `x²·log x` on `[1, e]`
(section 2.2, exercise 8).

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus* (University of
British Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)),
and is shared under the same licence. The worked examples and most exercises take their numbers
from CLP-2: Examples 2.4.2, 2.4.5, 2.4.14 and 2.4.20, and exercises 4, 10, 18 and 27 of section
2.4. Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)) is cited as an
alternative reading. **Changes:** the computations are done with Leonardo, and the prose is this
course's own; no passage of either book is reproduced. The warm-up, mixed practice 2 to 4 and the
solutions are the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font
License 1.1).

*Checked against Leonardo 3.9.0.*
