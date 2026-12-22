---
title: "CA 05B - Work, averages and centres of mass"
permalink: /ca/05b/
nav_order: 17
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 05B - Work, averages and centres of mass

**Goal:** after this lesson you can compute the work done by a varying force, the average of a
function, and the centre of mass of a rod or a flat region.

**Before you start**

- **Prerequisites:** [CA 05A](../05a/), which sets up an integral by slicing, and
  [CA 04B](../04b/), which gives the exact value from the antiderivative at both ends.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 2.1, Work](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_work.html),
  [section 2.2, Averages](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_avg.html), and
  [section 2.3, Centre of mass and torque](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_com.html).
  In section 2.3, read subsection 2.3.1.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [7.5 Work](https://opentext.uleth.ca/apex-calculus/sec_work.html)
  and [5.4.5 The mean value theorem and average value](https://opentext.uleth.ca/apex-calculus/sec_FTC.html#sec_FTC-7).
  APEX treats the centre of mass only with double integrals, in
  [14.4](https://opentext.uleth.ca/apex-calculus/sec_center_of_mass.html).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:**
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms) for
a parameter sweep, beside the definite and indefinite `integral` of [CA 05A](../05a/).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Find the area between `y = x` and `y = x²` for `0 ≤ x ≤ 1`.
2. Find `∫ x/(1 + x²) dx`.
3. Differentiate `ln(x² + 2)`.

<details markdown="1">
<summary>Answers</summary>

1. The area is `1/6`. The line is on top, and `∫₀¹ (x - x²) dx = 1/2 - 1/3` ([CA 05A](../05a/)).
2. The answer is `(1/2)·ln(1 + x²) + C`, with `u = 1 + x²` ([CA 04B](../04b/)).
3. The answer is `2x/(x² + 2)`, by the chain rule ([CA 02C](../02c/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How much effort does it take to empty a tank? Where does a rod balance? [CA 05A](../05a/) sliced
regions and solids and added up the slices. This lesson keeps the slicing and gives each slice a
physical meaning. When you pump a tank, the slice is a layer of water. What it costs is its weight
times the height it is lifted. When you balance a rod, the slice is a short piece. What it
contributes is its mass times its position. An average is the total divided by the length.

Think of each slice as carrying its own price tag. Every layer of water pays for its own trip to
the top. The bottom layer travels furthest, so it pays the most. The work is the total bill. On a
rod, every piece pays its mass times its distance from the balance point. The rod balances where
the bills on the two sides are equal. In both cases the price of one slice is the integrand, and
the integral adds up the bill.

![Two panels. Left: a worker pumps water out of a tank whose water is drawn as stacked layers; the top layer carries a tag saying lift 1 m, the bottom one a tag saying lift 3 m, and the worker says that each layer pays for its own trip. Right: a plank with blocks of different sizes balances on a fulcrum, and a stick figure says that the balance point is where mass times distance adds up the same on both sides.](CA%20-%2005B%20-%20Comic.svg)

The lesson has two cycles. The first is work. The second is averages and centres of mass.

## Work

**Read:** CLP-2, [section 2.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_work.html).
Study it before going on.

**Key idea.**

- A force `F(x)` that moves an object from `x = a` to `x = b` does work `W = ∫ₐᵇ F(x) dx`
  (CLP-2, Definition 2.1.1). In newtons and metres, the work is in joules.
- *Hooke's law:* a spring stretched `x` beyond its natural length pulls back with force `kx`.
  Stretching it from `x = a` to `x = b` takes `∫ₐᵇ kx dx = k(b² - a²)/2`.
- *Lifting and pumping:* slice what is moved so that each slice travels one distance. Each slice
  costs its weight times that distance. Its weight is its mass times `g = 9.8 m/s²`. The work is
  the sum of these costs.
- In exact mode Leonardo reads a decimal you type as the fraction it is
  ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). So `0.05` is `1/20`,
  and the answers stay exact.
- The usual trap: Hooke's `x` is the stretch beyond the natural length, not the spring's length.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes answers
with the fewest brackets ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start with a spring, from CLP-2, Example 2.1.3. Its natural length is 0.1 m, and a force of
12 N holds it at 0.12 m. How much work stretches it from 0.12 m to 0.15 m? The stretches are
0.02 m and 0.05 m. *Predict* `k`. `solve` binds `k`
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)), and the integral uses it:

```scala mdoc:passthrough
lesson.show("solve(12 = k*(0.12 - 0.1), k)", "integral(k*x, x)", "integral(k*x, x, 0.02, 0.05)", "unset k")
```

With `k = 600` N/m the antiderivative is `300x²`. The work is `63/100` J, which is CLP's 0.63 J.

What if the load changes as we lift it? CLP-2, Example 2.1.6 hangs a bucket of water of 8 kg from
a 10 m cable of 5 kg, and hauls it up 10 m. When the bucket has risen `y` metres, `10 - y` metres
of cable still hang, at 0.5 kg/m. So the load is `13 - y/2` kg. Is the work more or less than
lifting 13 kg the whole 10 m? *Predict* it.

```scala mdoc:passthrough
lesson.show("integral(13 - y/2, y, 0, 10)", "105*9.8", "integral((13 - y/2)*9.8, y, 0, 10)")
```

The integral of the load is 105 kg·m, and the work is `105g = 1029` J. That is less than the
`130g` of lifting the full load all the way, because the cable gets lighter as it is wound in.

CLP-2, Example 2.1.4 pumps the water out over the top of a full cylindrical tank. It finds
`(π/2)ρg·r²h²`. A general formula is worth checking on numbers. Take a tank of radius 1 m and
height 2 m, with water at 1000 kg/m³. The layer at height `x` weighs `1000·9.8·π·1² dx` newtons
and rises `2 - x` metres. With `π` outside the integral, the work stays exact. Leonardo leaves
CLP's formula as typed, so `expand` multiplies it out:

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

**1.** The work is 25 J. From `10 = k·0.05` we get `k = 200` N/m. Then
`∫₀^0.5 200x dx = 100·0.5² = 25`:

```scala mdoc:passthrough
lesson.show("integral(200*x, x, 0, 0.5)")
```

**2.** The work is about 0.144 J. Measure `y` in metres up from the tip of the cone. The cup's
radius grows from 0 to 0.05 m over 0.15 m, so the layer at height `y` has radius `y/3`. It weighs
`1000·9.8·π(y/3)² dy` newtons, and it rises `0.15 - y` metres to the top:

```scala mdoc:passthrough
lesson.show("integral(1000*9.8*pi*(y/3)^2*(0.15 - y), y, 0, 0.15)")
```

**3.** Yes, the two are the same work. The piece of cable at distance `x` below the top has mass
`(m/ℓ) dx`, and it rises `x`. So the work is `∫₀^ℓ (m/ℓ)g·x dx = mgℓ/2`. The cable costs what
its mass would cost lifted from its middle. That middle is its centre of mass, the subject of the
next cycle. Let's check on numbers, with `ℓ = 4` m and `m = 3` kg. The integral below measures `x`
up from the bottom end, which rises `ℓ - x`:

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

- The *average* of `f` on `[a, b]` is `(1/(b - a))·∫ₐᵇ f(x) dx` (CLP-2, Definition 2.2.2). It is
  the height of the rectangle on `[a, b]` with the same area as the region under `f`.
- A *weighted average* with weight `w(x) ≥ 0` is `∫ f·w dx / ∫ w dx` (Definition 2.2.9).
- The *centre of mass* of a rod with density `ρ(x)` is `x̄ = ∫ x·ρ(x) dx / ∫ ρ(x) dx`
  (Equation 2.3.4). It is the average position, weighted by mass.
- Take a flat region of constant density between `T(x)` above and `B(x)` below, with area `A`.
  Its *centroid* is `x̄ = ∫ x(T - B) dx / A` and `ȳ = ∫ (T² - B²) dx / (2A)` (Equation 2.3.5).
- The usual trap: an average divides by the length `b - a`. A centre of mass divides by the mass,
  or by the area.

**Worked example.** What is the typical value of a function over an interval? CLP-2, Examples
2.2.3 and 2.2.4 take the average of `x²` on `[1, 5]` and of `sin x` on `[0, π/2]`. Is the first
above or below `3² = 9`? *Predict* it.

```scala mdoc:passthrough
lesson.show("integral(x^2, x, 1, 5)/(5 - 1)", "integral(sin(x), x, 0, pi/2)/(pi/2)",
            "integral(sin(x), x, 0, pi/2)/(pi/2) == 2/pi")
```

The average of `x²` is `31/3`, above 9. The parabola bends upward, so its values above the
middle outweigh those below. The average of the sine is `2/π`, which Leonardo writes as
`1/(pi/2)`.

Now a weighted average. CLP-2, Example 2.2.11 weights the average of `x` on `[1, 2]` by
`w(x) = xᴺ`. What happens as `N` grows? *Predict* it. The sweep below has three steps. First it
computes the weighted average from its two integrals for `N = 1, …, 4`. Then it computes CLP's
closed formula for the same `N`. Last, it evaluates the formula, as a function, at `N = 256`:

```scala mdoc:passthrough
lesson.show("tabulate(integral(x*x^N, x, 1, 2)/integral(x^N, x, 1, 2), N, 1, 4)",
            "wavg(N) := (N + 1)/(N + 2)*(2^(N + 2) - 1)/(2^(N + 1) - 1)", "tabulate(wavg(N), N, 1, 4)",
            "wavg(256)")
```

The two rows agree, and both start with `14/9`. The average creeps towards 2, because a heavier weight near
`x = 2` drags the average there.

Where is the balance point of a flat shape? CLP-2, Example 2.3.8 finds the centroid of the quarter
disc `x² + y² ≤ 1`, `x, y ≥ 0`, of area `π/4`. Here `T(x) = √(1 - x²)` and `B(x) = 0`, so
`T² - B² = 1 - x²`:

```scala mdoc:passthrough
lesson.show("integral(x*(1 - x^2)^(1/2), x, 0, 1)/(pi/4)", "integral((1 - x^2)/2, x, 0, 1)/(pi/4)",
            "integral(x*(1 - x^2)^(1/2), x, 0, 1)/(pi/4) == 4/(3*pi)")
```

Both coordinates are `(1/3)/(π/4) = 4/(3π) ≈ 0.42`. They must be equal, because the quarter disc
is symmetric.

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

**1.** The centre of mass is `x̄ = 14/3`. The moment is `∫₀⁷ x² dx = 343/3`, and the mass is
`∫₀⁷ x dx = 49/2`. Their ratio is `14/3`. It lies right of the middle, because the rod is heavier
at that end:

```scala mdoc:passthrough
lesson.show("integral(x*x, x, 0, 7)/integral(x, x, 0, 7)")
```

**2.** The centre of mass is `x̄ = ln(10.1)/(2(arctan 10 + arctan 3)) ≈ 0.43`. The moment
`∫ x/(1 + x²) dx` is `(1/2)·ln(1 + x²)` between the ends, which is `(ln 101 - ln 10)/2`. The
mass is `arctan 10 - arctan(-3) = arctan 10 + arctan 3`. The numeric ratio and the closed form
agree:

```scala mdoc:passthrough
lesson.show("integral(x*rho, x, -3, 10)/integral(rho, x, -3, 10)",
            "(ln(101) - ln(10))/2/(atan(10) + atan(3))")
```

**3.** In general, no. **A rod balances where the moments cancel, not where the masses do.** A
moment is mass times distance. Put 2 kg at `x = 1` and 1 kg at `x = 4`. The centre of mass is at
2, with 2 kg to its left and 1 kg to its right. The 2 kg sit 1 m from it, and the 1 kg sits 2 m
away. So the moments are equal: `2·1 = 1·2`.

```scala mdoc:passthrough
lesson.show("(2*1 + 1*4)/(2 + 1)")
```

</details>

## Recall

Close this page and write down, without looking:

1. the integral for the work done by a varying force, and how to set up a pumping problem;
2. the average of a function on an interval, and the centre of mass of a rod;
3. the centroid of a flat region between two curves.

<details markdown="1">
<summary>Compare with</summary>

1. The work is `W = ∫ₐᵇ F(x) dx`. For pumping, slice the fluid into layers that each travel one
   distance. A layer costs its weight times that distance. Its weight is density times volume
   times `g`.
2. The average is `(1/(b - a))∫ₐᵇ f dx`. The centre of mass is `∫ xρ dx / ∫ ρ dx`, moment over
   mass.
3. Take `T(x)` above, `B(x)` below and area `A`. Then `x̄ = ∫ x(T - B) dx / A` and
   `ȳ = ∫ (T² - B²) dx / (2A)`.

</details>

## Mixed practice

1. A 3 m rod has temperature `T(x) = 80/(16 - x²)` degrees at `x` metres from one end. Find its
   average temperature. (CLP-2, section 2.2, exercise 11.)
2. Find the average of `cos² x` on `[0, 2π]`. (CLP-2, section 2.2, exercise 13.)
3. Find the centroid of the region between `y = x` and `y = x²`.
4. Stretching a spring from its natural length to 0.1 m beyond it takes 2 J. How much work
   stretches it on from 0.1 m to 0.2 m?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, work them on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** The average is `(10/3)·ln 7 ≈ 6.49` degrees. By partial fractions,
`80/(16 - x²) = 10/(4 + x) + 10/(4 - x)`. On `[0, 3]` its antiderivative is
`10·ln((4 + x)/(4 - x))`. That is `10·ln 7` at 3 and 0 at 0, and the average divides by 3:

```scala mdoc:passthrough
lesson.show("integral(80/(16 - x^2), x, 0, 3)/3", "10/3*ln(7)", "G := integral(80/(16 - x^2), x)",
            "G", "x := 3", "G", "x := 0", "G", "unset x")
```

Why do complex numbers appear? Leonardo's antiderivative takes `ln(x - 4)`, not `ln|x - 4|`. On
`[0, 3]` the number `x - 4` is negative, so at each end Leonardo answers a complex number. The
imaginary parts are equal, so they cancel in the difference, which is `10·ln 7 ≈ 19.4591`. With
`ln|x - 4|` they never appear.

**2.** The average is `1/2`. The reason is that `cos² x = (1 + cos 2x)/2`, and `cos 2x` averages
to 0 over whole periods. The integral over `[0, 2π]` comes in decimals. `==` confirms, to the
working precision, that it is `π`, so the average is `π/(2π)`:

```scala mdoc:passthrough
lesson.show("integral(cos(x)^2, x)", "integral(cos(x)^2, x, 0, 2*pi)", "integral(cos(x)^2, x, 0, 2*pi) == pi")
```

**3.** The centroid is `(x̄, ȳ) = (1/2, 2/5)`. The area is `1/6`, from the warm-up. Then
`x̄ = 6∫₀¹ x(x - x²) dx = 6(1/3 - 1/4)` and `ȳ = 3∫₀¹ (x² - x⁴) dx = 3(1/3 - 1/5)`:

```scala mdoc:passthrough
lesson.show("integral(x*(x - x^2), x, 0, 1)/(1/6)", "integral((x^2 - x^4)/2, x, 0, 1)/(1/6)")
```

**4.** The work is 6 J, three times as much. The first stretch gives `k·0.1²/2 = 2`, so
`k = 400` N/m. Then `∫_0.1^0.2 400x dx = 200(0.2² - 0.1²)`. Why does the second 0.1 m cost more
than the first? Hooke's force grows with the stretch:

```scala mdoc:passthrough
lesson.show("solve(k*0.1^2/2 = 2, k)", "integral(k*x, x, 0.1, 0.2)", "unset k")
```

</details>

## More practice

Try CLP-2's exercises at the end of
[section 2.1](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_work.html), numbers 9 to 16,
[section 2.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_avg.html), numbers 7 to 18,
and [section 2.3](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_com.html), numbers 12 to 21.
The answers are in the book's appendix.

## Next

[CA 05C](../05c/) integrates for another reason. There the unknown is a function, and you find it
by solving a separable differential equation. Then you check the solution with `ode`.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus* (University of
British Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)),
and is shared under the same licence. The worked examples and most exercises take their numbers
from CLP-2: Examples 2.1.3, 2.1.4, 2.1.6, 2.2.3, 2.2.4, 2.2.11 and 2.3.8; exercises 10, 20 and 26
of section 2.1, 11 and 13 of section 2.2, and 3, 12 and 13 of section 2.3. Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)) is cited as an
alternative reading. **Changes:** the computations are done with Leonardo, the numeric check of
Example 2.1.4 and the parameter sweep of Example 2.2.11 are added, and the prose is this course's
own; no passage of either book is reproduced. The warm-up, mixed-practice exercises 3 and 4 and
the solutions are the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
