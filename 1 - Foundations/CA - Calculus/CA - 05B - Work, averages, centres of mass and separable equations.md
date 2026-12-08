---
title: "CA 05B - Work, averages, centres of mass and separable equations"
permalink: /ca/05b/
nav_order: 12
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 05B - Work, averages, centres of mass and separable equations

**Goal:** compute the work done by a varying force, the average of a function and the centre of
mass of a rod or a flat region, and solve a separable differential equation by hand and check it
with `ode`.

**Before you start**

- **Prerequisites:** [CA 05A](../05a/) (setting up an integral by slicing), [CA 04B](../04b/)
  (the exact value from the antiderivative at both ends) and [CA 03A](../03a/) (`ode` for growth
  and decay).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 2.1, Work](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_work.html),
  [section 2.2, Averages](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_avg.html),
  [section 2.3, Centre of mass and torque](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_com.html),
  subsection 2.3.1, and
  [section 2.4, Separable differential equations](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_sep_de.html),
  subsection 2.4.1 and the optional subsections 2.4.3 (Newton's law of cooling) and 2.4.4
  (population growth).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [7.5 Work](https://opentext.uleth.ca/apex-calculus/sec_work.html),
  [5.4.5 The mean value theorem and average value](https://opentext.uleth.ca/apex-calculus/sec_FTC.html#sec_FTC-7)
  and [8.2 Separable differential equations](https://opentext.uleth.ca/apex-calculus/sec_Separable.html).
  APEX treats the centre of mass only with double integrals, in
  [14.4](https://opentext.uleth.ca/apex-calculus/sec_center_of_mass.html).
- **Time:** three sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`ode`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#ordinary-differential-equations)
to check a solution, and
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms) for
a parameter sweep, beside the definite and indefinite `integral` of [CA 05A](../05a/).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Find the area between `y = x` and `y = x²` for `0 ≤ x ≤ 1`.
2. Find `∫ x/(1 + x²) dx`.
3. Differentiate `ln(x² + 2)`.

<details markdown="1">
<summary>Answers</summary>

1. `1/6`: the line is on top, and `∫₀¹ (x - x²) dx = 1/2 - 1/3` ([CA 05A](../05a/)).
2. `(1/2)·ln(1 + x²) + C`, with `u = 1 + x²` ([CA 04B](../04b/)).
3. `2x/(x² + 2)`, by the chain rule ([CA 02B](../02b/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[CA 05A](../05a/) sliced regions and solids and added up the slices. This lesson keeps the
slicing and gives each slice a physical meaning. Pumping a tank, the slice is a layer of water,
and what it costs is
its weight times the height it is lifted. Balancing a rod, the slice is a short piece, and what it
contributes is its mass times its position. An average is the total divided by the length. The
last cycle turns to equations: a separable differential equation is solved by moving everything
in `y` to one side and everything in `x` to the other, then integrating each side.

Think of each slice as carrying its own price tag. Every layer of water pays for its own trip to
the top, and the bottom layer travels furthest, so it pays the most; the work is the total bill.
On a rod, every piece pays its mass times its distance from the balance point, and the rod
balances where the bills on the two sides are equal.

![Two panels. Left: a worker pumps water out of a tank whose water is drawn as stacked layers; the top layer carries a tag saying lift 1 m, the bottom one a tag saying lift 3 m, and the worker says that each layer pays for its own trip. Right: a plank with blocks of different sizes balances on a fulcrum, and a stick figure says that the balance point is where mass times distance adds up the same on both sides.](CA%20-%2005B%20-%20Comic.svg)

The lesson has three cycles: **work**, **averages and centres of mass**, and **separable
equations**. A last section shows a separable equation whose formula outlives its solution.

## Work

**Read:** CLP-2, [section 2.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_work.html).
Study it before going on.

**Key idea.**

- A force `F(x)` moving an object from `x = a` to `x = b` does work `W = ∫ₐᵇ F(x) dx` (CLP-2,
  Definition 2.1.1). In newtons and metres, the work is in joules.
- **Hooke's law:** a spring stretched `x` beyond its natural length pulls back with force `kx`.
  Stretching it from `x = a` to `x = b` takes `∫ₐᵇ kx dx = k(b² - a²)/2`.
- **Lifting and pumping:** slice what is moved so that each slice travels one distance. Each slice
  costs its weight, mass times `g = 9.8 m/s²`, times that distance, and the work is the sum.
- In exact mode a decimal you type is read as the fraction it is
  ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), so `0.05` is `1/20` and
  the answers stay exact.
- The usual trap: Hooke's `x` is the stretch beyond the natural length, not the spring's length.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that writes
answers with the fewest brackets ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-2, Example 2.1.3: a spring's natural length is 0.1 m, and a force of 12 N holds it at
0.12 m. How much work stretches it from 0.12 m to 0.15 m? The stretches are 0.02 m and 0.05 m.
*Predict* `k`. `solve` binds `k` ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)),
and the integral uses it:

```scala mdoc:passthrough
lesson.show("solve(12 = k*(0.12 - 0.1), k)", "integral(k*x, x)", "integral(k*x, x, 0.02, 0.05)", "unset k")
```

With `k = 600` N/m the antiderivative is `300x²`, and the work is `63/100` J, CLP's 0.63 J.

CLP-2, Example 2.1.6: a bucket of water of 8 kg hangs from a 10 m cable of 5 kg, and is hauled up
10 m. When the bucket has risen `y` metres, `10 - y` metres of cable still hang, at 0.5 kg/m, so
the load is `13 - y/2` kg. *Predict* whether the work is more or less than lifting 13 kg the
whole 10 m.

```scala mdoc:passthrough
lesson.show("integral(13 - y/2, y, 0, 10)", "105*9.8", "integral((13 - y/2)*9.8, y, 0, 10)")
```

The integral of the load is 105 kg·m, and the work is
`105g = 1029` J, less than the `130g` of lifting the full load all the way: the cable gets
lighter as it is wound in.

CLP-2, Example 2.1.4 pumps the water out over the top of a full cylindrical tank, and finds
`(π/2)ρg·r²h²`. A general formula is worth checking on numbers: a tank of radius 1 m and height
2 m, with water at 1000 kg/m³. The layer at height `x` weighs `1000·9.8·π·1² dx` newtons and
rises `2 - x` metres. With `π` outside the integral the work stays exact; `expand` multiplies out
CLP's formula, which Leonardo otherwise leaves as typed:

```scala mdoc:passthrough
lesson.show("pi*integral(1000*9.8*(2 - x), x, 0, 2)", "pi/2*1000*9.8*2^2", "expand pi/2*1000*9.8*2^2")
```

**Your turn.**

1. *By hand, then check.* A force of 10 N holds a spring stretched 5 cm beyond its natural
   length. How much work stretches it from its natural length to 50 cm beyond it? (CLP-2,
   section 2.1, exercise 10.)
2. *With the tool.* A paper cup shaped like a cone, of radius 5 cm at the top and 15 cm deep, is
   full of water. How much work does it take to suck all the water up to the top of the cup
   through a straw? (CLP-2, section 2.1, exercise 20.)
3. *Explain why.* Is lifting a uniform dangling cable of length `ℓ` and mass `m` up to its top end
   the same work as lifting a ball of mass `m` by `ℓ/2`? (CLP-2, section 2.1, exercise 26.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The work is 25 J. From `10 = k·0.05`, `k = 200` N/m, and
`∫₀^0.5 200x dx = 100·0.5² = 25`:

```scala mdoc:passthrough
lesson.show("integral(200*x, x, 0, 0.5)")
```

**2.** About 0.144 J. Measure `y` in metres up from the tip of the cone. The cup's radius grows
from 0 to 0.05 m over 0.15 m, so the layer at height `y` has radius `y/3`, weighs
`1000·9.8·π(y/3)² dy` newtons, and rises `0.15 - y` metres to the top:

```scala mdoc:passthrough
lesson.show("integral(1000*9.8*pi*(y/3)^2*(0.15 - y), y, 0, 0.15)")
```

**3.** True. The piece of cable at distance `x` below the top has mass `(m/ℓ) dx` and rises `x`,
so the work is `∫₀^ℓ (m/ℓ)g·x dx = mgℓ/2`: the cable costs what its mass would cost lifted from its
middle, which is its centre of mass, the subject of the next cycle. On numbers, with `ℓ = 4` m
and `m = 3` kg (the integral below measures `x` up from the bottom end, which rises `ℓ - x`):

```scala mdoc:passthrough
lesson.show("l := 4", "m := 3", "integral(9.8*m/l*(l - x), x, 0, l)", "m*9.8*l/2", "unset l",
            "unset m")
```

</details>

## Averages and centres of mass

**Read:** CLP-2, [section 2.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_avg.html) and
[subsection 2.3.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_com.html). Study them before
going on.

**Key idea.**

- The **average** of `f` on `[a, b]` is `(1/(b - a))·∫ₐᵇ f(x) dx` (CLP-2, Definition 2.2.2): the
  height of the rectangle on `[a, b]` with the same area as the region under `f`.
- A **weighted average** with weight `w(x) ≥ 0` is `∫ f·w dx / ∫ w dx` (Definition 2.2.9).
- The **centre of mass** of a rod with density `ρ(x)` is `x̄ = ∫ x·ρ(x) dx / ∫ ρ(x) dx`
  (Equation 2.3.4): the average position, weighted by mass.
- The **centroid** of a flat region of constant density between `T(x)` above and `B(x)` below,
  with area `A`, is `x̄ = ∫ x(T - B) dx / A` and `ȳ = ∫ (T² - B²) dx / (2A)` (Equation 2.3.5).
- The usual trap: an average divides by the length `b - a`; a centre of mass divides by the
  mass, or by the area.

**Worked example.** CLP-2, Examples 2.2.3 and 2.2.4: the average of `x²` on `[1, 5]` and of
`sin x` on `[0, π/2]`. *Predict* whether the first is above or below `3² = 9`.

```scala mdoc:passthrough
lesson.show("integral(x^2, x, 1, 5)/(5 - 1)", "integral(sin(x), x, 0, pi/2)/(pi/2)",
            "integral(sin(x), x, 0, pi/2)/(pi/2) == 2/pi")
```

The average of `x²` is `31/3`, above 9: the parabola bends upward, so its values above the
middle outweigh those below. The average of the sine is `2/π`, which Leonardo writes as
`1/(pi/2)`.

CLP-2, Example 2.2.11 weights the average of `x` on `[1, 2]` by `w(x) = xᴺ`. *Predict* what
happens as `N` grows. The sweep below computes the weighted average from its two integrals for
`N = 1, …, 4`, then CLP's closed formula for the same `N`, then the formula, as a function, at
`N = 256`:

```scala mdoc:passthrough
lesson.show("tabulate(integral(x*x^N, x, 1, 2)/integral(x^N, x, 1, 2), N, 1, 4)",
            "wavg(N) := (N + 1)/(N + 2)*(2^(N + 2) - 1)/(2^(N + 1) - 1)", "tabulate(wavg(N), N, 1, 4)",
            "wavg(256)")
```

The two rows agree, `14/9` and so on, and the average creeps towards 2: a heavier weight near
`x = 2` drags the average there.

CLP-2, Example 2.3.8: the centroid of the quarter disc `x² + y² ≤ 1`, `x, y ≥ 0`, of area
`π/4`. Here `T(x) = √(1 - x²)` and `B(x) = 0`, so `T² - B² = 1 - x²`:

```scala mdoc:passthrough
lesson.show("integral(x*(1 - x^2)^(1/2), x, 0, 1)/(pi/4)", "integral((1 - x^2)/2, x, 0, 1)/(pi/4)",
            "integral(x*(1 - x^2)^(1/2), x, 0, 1)/(pi/4) == 4/(3*pi)")
```

Both coordinates are `(1/3)/(π/4) = 4/(3π) ≈ 0.42`, as the symmetry of the quarter disc
demands.

**Your turn.**

1. *By hand, then check.* A rod lies on `[0, 7]` with density `ρ(x) = x` kg/m. Find its centre of
   mass. (CLP-2, section 2.3, exercise 12.)
2. *With the tool.* A rod lies on `[-3, 10]` with density `ρ(x) = 1/(1 + x²)` kg/m. Find its
   centre of mass, numerically and in closed form. (CLP-2, section 2.3, exercise 13.) The link
   below opens the REPL with the density defined as `rho`.
3. *Explain why.* A rod balances at `x̄`. Is the mass to the left of `x̄` equal to the mass to the
   right? (CLP-2, section 2.3, exercise 3.)

```scala mdoc:passthrough
lesson.prepare("rho := 1/(1 + x^2)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `x̄ = 14/3`. The moment is `∫₀⁷ x² dx = 343/3` and the mass `∫₀⁷ x dx = 49/2`; their ratio
is `14/3`, right of the middle because the rod is heavier at that end:

```scala mdoc:passthrough
lesson.show("integral(x*x, x, 0, 7)/integral(x, x, 0, 7)")
```

**2.** `x̄ = ln(10.1)/(2(arctan 10 + arctan 3)) ≈ 0.43`. The moment `∫ x/(1 + x²) dx` is
`(1/2)·ln(1 + x²)` between the ends, `(ln 101 - ln 10)/2`, and the mass is
`arctan 10 - arctan(-3) = arctan 10 + arctan 3`. The numeric ratio and the closed form agree:

```scala mdoc:passthrough
lesson.show("integral(x*rho, x, -3, 10)/integral(rho, x, -3, 10)",
            "(ln(101) - ln(10))/2/(atan(10) + atan(3))")
```

**3.** In general, no. A rod balances where the **moments** cancel, mass times distance, not
where the masses do. Put 2 kg at `x = 1` and 1 kg at `x = 4`: the centre of mass is at 2, with
2 kg to its left and 1 kg to its right. The 2 kg sit 1 m from it, the 1 kg sits 2 m away, and
`2·1 = 1·2`:

```scala mdoc:passthrough
lesson.show("(2*1 + 1*4)/(2 + 1)")
```

</details>

## Separable equations

**Read:** CLP-2,
[section 2.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_sep_de.html), subsection 2.4.1,
with the optional subsections 2.4.3 and 2.4.4. Study them before going on.

**Key idea.**

- An equation `dy/dx = f(x)·g(y)` is **separable** (CLP-2, Definition 2.4.1). Divide by `g(y)`
  and integrate both sides, `∫ dy/g(y) = ∫ f(x) dx`, then solve for `y`. The initial condition
  fixes the constant.
- `dy/dx = a(y - b)` has the solution `y = (y(0) - b)e^(ax) + b` (Theorem 2.4.4): growth, decay
  and Newton's law of cooling are all this equation.
- To check a solution, compare it with
  [`ode(f, y, x, x0, y0, x1)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#ordinary-differential-equations),
  which answers `y(x1)` for `y' = f`, `y(x0) = y0`. It solves some linear equations in closed
  form and others numerically, by a Runge-Kutta method.
- CLP writes `log` for the natural logarithm. In Leonardo that is `ln`, and `log` is base 10.
- The usual trap: the constant goes in when you integrate, before you solve for `y`.
  `ln y = x + C` gives `y = A·eˣ`, not `eˣ + C`.

**Worked example.** CLP-2, Example 2.4.2: `dy/dx = x·e⁻ʸ` with `y(0) = 1`. Separating gives
`eʸ dy = x dx`, so `eʸ = x²/2 + C`; at `x = 0`, `C = e`, and `y = ln(x²/2 + e)`. *Predict* `y(2)`
from the formula, then let `ode` solve the equation itself, at `x = 2` and `x = 5`:

```scala mdoc:passthrough
lesson.show("ode(x*exp(-y), y, x, 0, 1, 2)", "ln(2 + e)", "ode(x*exp(-y), y, x, 0, 1, 5)",
            "ln(25/2 + e)")
```

The solver never saw the formula, and the two agree at both points.

CLP-2, Example 2.4.14: iced tea at 5° in a room at 30° warms to 10° in 5 minutes. Newton's law of
cooling is `dT/dt = K(T - 30)`, so by Theorem 2.4.4 `T = 30 - 25e^(Kt)`. The reading at 5 minutes
fixes `K`; `solve` binds it, and the next lines use it. *Predict* the temperature at 10 minutes.

```scala mdoc:passthrough
lesson.show("solve(30 - 25*exp(5*K) = 10, K)", "ln(4/5)/5", "ode(K*(T - 30), T, t, 0, 5, 10)",
            "solve(30 - 25*exp(K*t) = 20, t)", "unset t", "unset K")
```

`K = (1/5)·ln(4/5) ≈ -0.04463`, the tea is at 14° after 10 minutes, and it reaches 20° after
about 20.5 minutes, as in CLP.

CLP-2, Example 2.4.20 models the world population, in billions, `t` years after 1986, by the
logistic equation `dy/dt = (2/9500)·y·(100 - y)` with `y(0) = 5`. Separating, with partial
fractions on the left, gives `y = 100/(1 + 19e^(-2t/95))`. *Predict* the population in 2000:

```scala mdoc:passthrough
lesson.show("ode(2/9500*y*(100 - y), y, t, 0, 5, 14)", "100/(1 + 19*exp(-2*14/95))",
            "ode(2/9500*y*(100 - y), y, t, 0, 5, 114)", "100/(1 + 19*exp(-2*114/95))")
```

About 6.6 billion in 2000 and 36.7 billion in 2100, from the solver and from the formula.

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

**1.** `y = ln(x² + 2)`. Separating gives `eʸ dy = 2x dx`, so `eʸ = x² + C`, and `y(0) = ln 2`
gives `C = 2`. At `x = 1` the solver and the formula agree:

```scala mdoc:passthrough
lesson.show("ode(2*x/exp(y), y, x, 0, ln(2), 1)", "ln(3)")
```

**2.** `P = 4/(1 + e⁻⁴ᵗ)`, `P(0.5) ≈ 3.523`, and the limit is 4. Separating gives
`dP/(P(4 - P)) = dt`. Since `1/(P(4 - P)) = (1/4)(1/P + 1/(4 - P))`, which adding the two
fractions confirms, integrating gives `(1/4)·ln(P/(4 - P)) = t + C`. At `t = 0`, `P/(4 - P) = 1`,
so `P/(4 - P) = e⁴ᵗ`, and solving for `P` gives the formula. `ode` at `t = 0.5` agrees with it:

```scala mdoc:passthrough
lesson.show("ode(4*P - P^2, P, t, 0, 2, 0.5)", "4/(1 + exp(-2))", "limit(4/(1 + exp(-4*t)), t, inf)")
```

**3.** No: only `C = 0` works. If `f' = xf`, then `(f + C)' = f' = xf`, but the equation asks for
`x(f + C)`. Multiples of `f` are solutions instead, `y = A·e^(x²/2)`, because the constant enters
as `ln|y| = x²/2 + C` and leaves as a factor. Starting from `y(0) = 2` instead of 1 doubles the
value at `x = 1`; it does not add 1:

```scala mdoc:passthrough
lesson.show("ode(x*y, y, x, 0, 1, 1)", "ode(x*y, y, x, 0, 2, 1)", "1 + exp(1/2)", "2*exp(1/2)")
```

</details>

## Where the habit fails

The habit is to separate, integrate, solve for `y`, and trust the formula wherever it is defined.
CLP-2, Example 2.4.5 separates `dy/dx = y²`: `-1/y = x + C`. With `y(0) = 1` this gives
`y = 1/(1 - x)`. The formula is defined at `x = 2`, where it gives `-1`. *Predict* what `ode`
answers there.

```scala mdoc:passthrough
lesson.show("ode(y^2, y, x, 0, 1, 0.9)", "yf(x) := 1/(1 - x)", "yf(0.9)", "ode(y^2, y, x, 0, 1, 2)",
            "yf(2)", "ode(y^2, y, x, 0, 0, 5)")
```

At `x = 0.9` the solver and the formula agree on 10. At `x = 2` the solver declines, and the call
comes back as itself ([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). It is right
to: the solution through `(0, 1)` grows without bound as `x` approaches 1 and does not exist
beyond it. The `-1` at `x = 2` belongs to another branch of the hyperbola, which no solution
starting at `(0, 1)` reaches. The last line shows the other loss: dividing by `y²` assumed
`y ≠ 0`, and the constant solution `y = 0`, which `ode` finds from `y(0) = 0`, is missing from the
formula.

## Recall

Close this page and write down, without looking:

1. the integral for the work done by a varying force, and how to set up a pumping problem;
2. the average of a function on an interval, and the centre of mass of a rod;
3. the steps that solve a separable equation, and two ways to check the answer;
4. what separating can lose.

<details markdown="1">
<summary>Compare with</summary>

1. `W = ∫ₐᵇ F(x) dx`. For pumping, slice the fluid into layers that each travel one distance; a
   layer costs its weight, density times volume times `g`, times that distance.
2. The average is `(1/(b - a))∫ₐᵇ f dx`. The centre of mass is `∫ xρ dx / ∫ ρ dx`, moment over
   mass.
3. Separate as `dy/g(y) = f(x) dx`, integrate both sides with one constant, use the initial
   condition, solve for `y`. Check by substituting into the equation, or against `ode` at a few
   points.
4. The constant solutions where `g(y) = 0`, and the interval: a formula can stay defined past the
   point where the solution stops existing.

</details>

## Mixed practice

1. A 3 m rod has temperature `T(x) = 80/(16 - x²)` degrees at `x` metres from one end. Find its
   average temperature. (CLP-2, section 2.2, exercise 11.)
2. Find the average of `cos² x` on `[0, 2π]`. (CLP-2, section 2.2, exercise 13.)
3. Find the centroid of the region between `y = x` and `y = x²`.
4. Solve `dy/dx = x³y` with `y(0) = 1`, and check `y(1)`. (CLP-2, section 2.4, exercise 18.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `(10/3)·ln 7 ≈ 6.49` degrees. By partial fractions,
`80/(16 - x²) = 10/(4 + x) + 10/(4 - x)`, whose antiderivative is `10·ln((4 + x)/(4 - x))` on
`[0, 3]`; it is `10·ln 7` at 3 and 0 at 0, and the average divides by 3:

```scala mdoc:passthrough
lesson.show("integral(80/(16 - x^2), x, 0, 3)/3", "10/3*ln(7)", "G := integral(80/(16 - x^2), x)",
            "G", "x := 3", "G", "x := 0", "G", "unset x")
```

Leonardo's antiderivative takes `ln(x - 4)`, not `ln|x - 4|`, and `x - 4` is negative on
`[0, 3]`, so at each end it answers a complex number. The imaginary parts are equal and cancel in
the difference, which is `10·ln 7 ≈ 19.4591`; with `ln|x - 4|` they never appear.

**2.** `1/2`. Since `cos² x = (1 + cos 2x)/2` and `cos 2x` averages to 0 over whole periods.
The integral over `[0, 2π]` comes in decimals, and `==` confirms, to the working precision, that it is `π`, so the average
is `π/(2π)`:

```scala mdoc:passthrough
lesson.show("integral(cos(x)^2, x)", "integral(cos(x)^2, x, 0, 2*pi)", "integral(cos(x)^2, x, 0, 2*pi) == pi")
```

**3.** `(x̄, ȳ) = (1/2, 2/5)`. The area is `1/6`, from the warm-up. Then
`x̄ = 6∫₀¹ x(x - x²) dx = 6(1/3 - 1/4)` and `ȳ = 3∫₀¹ (x² - x⁴) dx = 3(1/3 - 1/5)`:

```scala mdoc:passthrough
lesson.show("integral(x*(x - x^2), x, 0, 1)/(1/6)", "integral((x^2 - x^4)/2, x, 0, 1)/(1/6)")
```

**4.** `y = e^(x⁴/4)`, so `y(1) = e^(1/4)`. Separating gives `dy/y = x³ dx`, so
`ln|y| = x⁴/4 + C`, and `y(0) = 1` gives `C = 0`:

```scala mdoc:passthrough
lesson.show("ode(x^3*y, y, x, 0, 1, 1)", "exp(1/4)")
```

</details>

## More practice

CLP-2's exercises at the end of
[section 2.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_work.html), numbers 9 to 16,
[section 2.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_avg.html), numbers 7 to 18,
[section 2.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_com.html), numbers 12 to 21, and
[section 2.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_sep_de.html), numbers 10 to 28.
The answers are in the book's appendix.

## Next

[CA 06A](../06a/) returns to finding antiderivatives: integration by parts, which undoes the
product rule, and the integrals of powers of sines and cosines. Some of CLP's exercises on this
lesson's topics need it, such as the average of `x²·log x` on `[1, e]` (section 2.2, exercise 8).

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus* (University of
British Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)),
and is shared under the same licence. The worked examples and most exercises take their numbers
from CLP-2: Examples 2.1.3, 2.1.4, 2.1.6, 2.2.3, 2.2.4, 2.2.11, 2.3.8, 2.4.2, 2.4.5, 2.4.14 and
2.4.20; exercises 10, 20 and 26 of section 2.1, 11 and 13 of section 2.2, 3, 12 and 13 of section
2.3, and 4, 10, 18 and 27 of section 2.4. Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)) is cited as an
alternative reading. **Changes:** the computations are done with Leonardo, the numeric check of
Example 2.1.4 and the parameter sweep of Example 2.2.11 are added, and the prose is this course's
own; no passage of either book is reproduced. The warm-up, mixed-practice exercise 3 and the
solutions are the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.8.3.*
