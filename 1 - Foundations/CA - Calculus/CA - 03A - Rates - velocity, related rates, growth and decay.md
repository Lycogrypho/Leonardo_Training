---
title: "CA 03A - Rates: velocity, related rates, growth and decay"
permalink: /ca/03a/
nav_order: 6
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 03A - Rates: velocity, related rates, growth and decay

**Goal:** read velocity and acceleration from a position, find the rate of one quantity from the
rate of another tied to it, and solve the equations of decay, cooling and growth.

**Before you start**

- **Prerequisites:** [CA 02B](../02b/) (the chain rule, exponentials and logarithms) and
  [CA 02C](../02c/) (implicit and higher derivatives); [CA 01B](../01b/) for `solve` on an
  inequality.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 3.1, Velocity and Acceleration](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_vel_acc.html),
  [section 3.2, Related Rates](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_rrates.html),
  and [section 3.3, Exponential Growth and Decay](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_ExpGthDecay.html),
  subsections 3.3.1 to 3.3.3.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [2.2, Interpretations of the Derivative](https://opentext.uleth.ca/apex-calculus/sec_interp_deriv.html#subsec-derivative-motion)
  (the derivative and motion),
  [4.2, Related Rates](https://opentext.uleth.ca/apex-calculus/sec_related_rates.html), and
  [8.4, Modeling with Differential Equations](https://opentext.uleth.ca/apex-calculus/sec_Modeling.html),
  subsection 8.4.1.
- **Time:** three sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`ode`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#ordinary-differential-equations),
new in this lesson, with
[`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) and
[`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation), on
equations and on [inequalities](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--inequalities).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. On the circle `x² + y² = 25`, find `dy/dx` at the point `(3, 4)`.
2. Find the second derivative of `x·eˣ`.
3. Write the tangent line to `y = eˣ` at `x = 0`.

<details markdown="1">
<summary>Answers</summary>

1. `-3/4`: differentiating implicitly, `2x + 2y·y' = 0`, so `y' = -x/y`.
2. `(x + 2)·eˣ`: the first derivative is `(x + 1)·eˣ`, by the product rule, and the product rule
   again adds one more `eˣ`.
3. `y = 1 + x`: the value and the slope at `0` are both `e⁰ = 1`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

CA 02A to 02C built the derivative as a rate of change. This lesson puts it to work on three kinds of
question that every science asks. How fast is a body moving, and is it speeding up? When two
quantities are tied by an equation, how fast does one change when the other does? And when a
quantity changes at a rate set by the quantity itself, as a radioactive sample, a cooling cup or
a growing population does, what is its formula?

Think of a derivative as a speedometer fitted to a changing quantity: it reads how fast the
quantity moves at this instant, not how far it has gone. Tie two quantities together, as a
ladder ties its foot to its top, and their speedometers are tied too: the reading of one fixes
the reading of the other. Make the speedometer's reading depend on the quantity itself, as a cup
of tea warms faster the colder it is than the room, and the equation that results has an
exponential for its answer.

![Two panels. Left: a stick figure pulls the foot of a ladder away from a wall, holding a speedometer that reads 1 m/s; a second figure riding the top of the ladder holds a speedometer that reads 3/4 m/s down, and says that their speedometers are tied by the ladder. Right: a glass of iced tea with a speedometer on a stand beside it, next to a thermometer showing the room at 30 degrees; a stick figure says the tea warms fast while it is cold, and slower as it nears the room.](CA%20-%2003A%20-%20Comic.svg)

The lesson has three cycles: **velocity and acceleration**, **related rates**, then **growth,
decay and cooling**.

## Velocity and acceleration

**Read:** CLP-1, [section 3.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_vel_acc.html).
Study it before going on.

**Key idea.**

- For a body at position `x(t)` on a line, the **velocity** is `v = x'(t)` and the
  **acceleration** is `a = v'(t) = x''(t)`. The sign of `v` says which way the body moves; the
  **speed** is `|v|`.
- The body halts where `v = 0`, and it moves right on the intervals where `v > 0`.
- Going back, from acceleration to velocity to position, needs one starting value at each step:
  a body falling from rest has `v = g·t` and has fallen `g·t²/2`.
- The usual trap: a positive acceleration does not mean speeding up. The speed grows only when `v`
  and `a` have the same sign.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the display that
writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-1's Example 3.1.1 follows a body at `x(t) = t³ - 3t + 2`. The name `pos` keeps `x` free for
the next cycle; it is a function, so `pos(-1)` is the position at `t = -1`
([CA 02A](../02a/)). A definition with names on the right stores the formula, so the block asks
for `vel` and `acc` to see them ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)).
*Predict* when the body halts, and where.

```scala mdoc:passthrough
lesson.show("pos(t) := t^3 - 3*t + 2", "vel := derive(pos, t)", "acc := derive(vel, t)", "vel", "acc",
            "solve(vel = 0, t)", "unset t_1", "unset t_2", "solve(3*t^2 - 3 > 0, t)", "pos(-1)", "pos(1)")
```

The acceleration `3*2*t` is `6t`, left unmultiplied
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). `solve` binds the two instants
where the velocity is zero to `t_1` and `t_2`, so they are unset before `t` is used again
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). For the inequality the derivative
is written out: given `vel > 0`, `solve` leaves the call as it is. The body moves right before
`t = -1`, halts at `x = 4`, moves left until `t = 1`, halts at `x = 0`, then moves right for
ever.

CLP-1's Example 3.1.3 asks how fast a car may go if it must stop within 50 m, braking at
64000 km/h². From speed `q` its velocity is `q - 64000t`, so it stops at `t = q/64000`, having
travelled `q·t - 32000t²` km. `xs(q/64000)` reads that distance at the stopping time, and
`expand` collects it:

```scala mdoc:passthrough
lesson.show("xs(t) := q*t - 32000*t^2", "xs(q/64000)", "expand xs(q/64000)",
            "solve(q^2/128000 <= 1/20, q)")
```

The stopping distance is `q²/128000` km, and it stays under `0.05` km for speeds up to
80 km/h. The negative half of the answer is a car reversing, outside the question.

**Your turn.**

1. *By hand, then check.* A ball thrown up has height `h(t) = -4.9t² + 19.6t` for `0 ≤ t ≤ 4`.
   Is its acceleration zero at the top, `t = 2`? (CLP-1, section 3.1, exercise 1.)
2. *With the tool.* A flower pot falls from rest from a window 10 m above the ground, with
   `g = 9.8` m/s². How fast is it moving when it lands? (CLP-1, section 3.1, exercise 5.) The
   link below opens the REPL with the distance fallen, `drop`, defined.
3. *Explain why.* For the body of the worked example, the acceleration at `t = 1/2` is positive.
   Is the body speeding up then?

```scala mdoc:passthrough
lesson.prepare("drop := 49/10*t^2")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** No: the acceleration is `-9.8` m/s² at every instant, the top included. The velocity
`-9.8t + 19.6` is zero at `t = 2`, but it is still decreasing there:

```scala mdoc:passthrough
lesson.show("ball := -49/10*t^2 + 98/5*t", "derive(derive(ball, t), t)")
```

**2.** It lands at 14 m/s. Falling from rest, it has dropped `4.9t²` metres after `t` seconds,
so it lands when `4.9t² = 10`, at `t = 10/7` s; its speed then is `9.8·10/7`. The positive root
is `t_2`:

```scala mdoc:passthrough
lesson.show("solve(drop = 10, t)", "98/10*t_2", "unset t_1", "unset t_2")
```

**3.** No, it is slowing down. At `t = 1/2` the velocity is `-9/4` and the acceleration `3`: the
body moves left while the acceleration pushes right, so the speed `|v|` shrinks, until the body
halts at `t = 1`.

```scala mdoc:passthrough
lesson.show("t := 1/2", "vel", "acc", "unset t")
```

</details>

## Related rates

**Read:** CLP-1, [section 3.2](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_rrates.html).
Study it before going on.

**Key idea.**

- When quantities are tied by an equation at every instant, differentiating that equation in `t`
  ties their rates. The chain rule does the work: `d(y²)/dt = 2y·y'`.
- The recipe: name the quantities, write the equation that holds at **every** instant,
  differentiate it in `t`, and only then put in the values of the instant asked about.
- For an equation `F(x, y) = 0`, differentiating in `t` gives `F_x·x' + F_y·y' = 0`, so
  `y' = -F_x·x'/F_y`: CA 02C's implicit derivative, times the known rate.
- Leonardo has no unknown functions such as `x(t)`, so there are two routes: write each quantity
  as a formula in `t` and `derive` it, or use the partial derivatives above, with the known rate
  as a name.
- The usual trap: putting in the instant's values before differentiating. Those values hold at
  one instant only, and their derivative is zero.

**Worked example.** CLP-1's Example 3.2.2: a 5 m ladder leans on a wall, and its foot slides
away at 1 m/s. With the foot at `x` and the top at height `y`, `x² + y² = 25`. *Predict* the
speed of the top when the foot is 3 m from the wall, then compare with both routes. First the
partial derivatives, with the foot's rate named `dx`:

```scala mdoc:passthrough
lesson.show("F := x^2 + y^2 - 25", "-derive(F, x)*dx/derive(F, y)", "x := 3", "y := 4", "dx := 1",
            "-derive(F, x)*dx/derive(F, y)", "unset x", "unset y", "unset dx")
```

Then as a formula in time: the foot is at `3 + t` metres, `t` seconds after the instant asked
about, so the top is at `√(25 - (3 + t)²)`:

```scala mdoc:passthrough
lesson.show("top := (25 - (3 + t)^2)^(1/2)", "derive(top, t)", "t := 0", "top", "derive(top, t)",
            "unset t")
```

Both routes give `-3/4`: the top slides down at 3/4 m/s while the foot moves out at 1 m/s.

CLP-1's Example 3.2.5: at noon boat A is 15 km west of boat B. A sails east at 3 km/h, B north
at 4 km/h. How fast is the distance between them changing at 3 pm? After `t` hours they are
`15 - 3t` km apart east-west and `4t` km apart north-south:

```scala mdoc:passthrough
lesson.show("z := ((15 - 3*t)^2 + (4*t)^2)^(1/2)", "t := 3", "z", "derive(z, t)", "unset t")
```

At 3 pm the boats are `6√5` km apart, and the distance grows at `√5` km/h, about 2.24 km/h. In
exact mode the square roots stay exact surds.

**Your turn.**

1. *By hand, then check.* A point moves on the circle `x² + y² = 1`. At the point
   `(2/√5, 1/√5)`, `dy/dt = 3`. Find `dx/dt`. (CLP-1, section 3.2, exercise 2.)
2. *With the tool.* Particle A starts at `(10, 0)` and moves toward the origin at 2 units/s;
   particle B starts at `(0, 12)` and moves toward the origin at 3 units/s. How fast is the
   distance between them changing when A is at `(4, 0)`? (CLP-1, section 3.2, exercise 5.) Work
   it in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
3. *Explain why.* `P` grows at 10% a year and `Q` shrinks at 5% a year. Why does `P·Q` grow at
   5% a year and `P/Q` at 15%? Check it on `P = e^(t/10)` and `Q = e^(-t/20)` at some instant.
   (After CLP-1, Example 3.2.3 and section 3.2, exercise 4.)

<details markdown="1">
<summary>Solutions</summary>

**1.** `dx/dt = -3/2`. Differentiating `x² + y² = 1` gives `2x·x' + 2y·y' = 0`, so
`x' = -y·y'/x = -(1/√5)·3/(2/√5) = -3/2`. Here the unknown rate is `x'`, so the roles of `x` and
`y` swap in the formula, and the given rate is named `dy`:

```scala mdoc:passthrough
lesson.show("C := x^2 + y^2 - 1", "-derive(C, y)*dy/derive(C, x)", "x := 2/5^(1/2)", "y := 1/5^(1/2)",
            "dy := 3", "-derive(C, y)*dy/derive(C, x)", "unset x", "unset y", "unset dy")
```

**2.** The distance shrinks at `17/5 = 3.4` units/s. After `t` seconds A is at `(10 - 2t, 0)` and
B at `(0, 12 - 3t)`, so their distance is `√((10 - 2t)² + (12 - 3t)²)`. A reaches `(4, 0)` at
`t = 3`, which `solve` binds to `t`; B is then at `(0, 3)`, 5 units from A:

```scala mdoc:passthrough
lesson.show("d := ((10 - 2*t)^2 + (12 - 3*t)^2)^(1/2)", "solve(10 - 2*t = 4, t)", "d", "derive(d, t)",
            "unset t")
```

**3.** Because the logarithm turns products into sums: `ln(PQ) = ln P + ln Q`, and the
derivative of a logarithm is the percentage rate divided by 100, `(ln P)' = P'/P`. So the rates
of `P` and `Q` add in `PQ`, `10% + (-5%) = 5%`, and subtract in `P/Q`, `10% - (-5%) = 15%`. On
the sample functions, at `t = 2` (any instant gives the same):

```scala mdoc:passthrough
lesson.show("P := exp(t/10)", "Q := exp(-t/20)", "t := 2", "derive(P/Q, t)/(P/Q)",
            "derive(P*Q, t)/(P*Q)", "unset t")
```

</details>

## Growth, decay and cooling

**Read:** CLP-1,
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_ExpGthDecay.html), subsections
3.3.1 to 3.3.3. Study them before going on.

**Key idea.**

- **Decay:** `Q' = -kQ` exactly when `Q(t) = Q(0)·e^(-kt)` (CLP-1, Theorem 3.3.2 and Corollary
  3.3.4). The **half-life** is `ln 2/k`. CLP writes `log` for the natural logarithm; Leonardo
  writes `ln`.
- **Newton's law of cooling:** `T' = K(T - A)`, with `A` the temperature around, exactly when
  `T(t) = (T(0) - A)·e^(Kt) + A` (Corollary 3.3.8).
- **Malthusian growth:** `P' = bP`, so `P(t) = P(0)·e^(bt)`.
- Each model has one constant, fixed by a second measurement: take logarithms and solve for it.
- `ode(f, y, t, t0, y0, t1)` integrates `y' = f` from `y(t0) = y0` and answers `y(t1)`: a
  check from a second direction, which never uses the formula.
- In exact mode a logarithm enters as a decimal, so these answers come in decimals
  ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).

**Worked example.** Carbon dating, CLP-1's Examples 3.3.3 and 3.3.5. ¹⁴C has a half-life of
5730 years, and a parchment holds 64% of the ¹⁴C of living plants. *Predict* its age to the
nearest thousand years.

```scala mdoc:passthrough
lesson.show("k := ln(2)/5730", "ln(2)/k", "solve(exp(-k*t) = 64/100, t)", "unset t",
            "ode(-k*Y, Y, t, 0, 1, 3689)")
```

The echo shows `k` rounded, as `1.2E-4`; the stored value keeps all its digits, as `ln(2)/k`
confirms. `solve` takes the logarithm of `e^(-kt) = 0.64` itself. The parchment is about 3700
years old, and `ode`, integrating
`Y' = -kY` from `Y(0) = 1`, lands on `0.64` at that age.

CLP-1's Example 3.3.9: a glass of iced tea at 5° stands in a room at 30°, and after 5 minutes it
is at 10°. Then `25·e^(5K) = 20`, so `K = ln(4/5)/5`. *Predict* the tea's temperature at 10
minutes, then find when it reaches 20°:

```scala mdoc:passthrough
lesson.show("K := ln(4/5)/5", "T(t) := 30 - 25*exp(K*t)", "T(10)", "solve(T(t) = 20, t)", "unset t",
            "ode(K*(Y - 30), Y, t, 0, 5, 10)")
```

After 10 minutes the tea is at 14°: each 5 minutes multiplies its gap to the room by `4/5`, and
`25·(4/5)² = 16`. It reaches 20° after about 20.5 minutes. `ode` integrates Newton's law itself
and agrees.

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

**1.** The half-life is `ln 2/ln 6` years, about 0.387 years or 141 days. One year multiplies
the mass by `1/6`, so `e^(-k) = 1/6` and `k = ln 6`:

```scala mdoc:passthrough
lesson.show("ln(2)/ln(6)", "365*ln(2)/ln(6)")
```

**2.** About 14.3 minutes ago. The air is at 0 °C, so `T = 500·e^(Kt)`, and 10 minutes give
`e^(10K) = 1/5`. The stone is at 50 °C when `e^(Kt) = 1/10`, that is `Kt = ln(1/10)`. `ode`
checks it from the other end: integrating Newton's law for 14.31 minutes brings 500 °C down to
50 °C.

```scala mdoc:passthrough
lesson.show("K2 := ln(1/5)/10", "solve(500*exp(K2*t) = 50, t)", "unset t",
            "ode(K2*Y, Y, t, 0, 500, 14.30677)")
```

**3.** Because CLP rounds the growth rate before using it. The doubling time of 47 years gives
`b = ln 2/47 = 0.014748...`, and 2100 is `t = 173`. With all its digits, `2·e^(173b)` is about
25.6 billion; with `b` rounded to `0.0147`, it is 25.4 billion. The exponent multiplies the
rounding error of `b` by 173:

```scala mdoc:passthrough
lesson.show("b := ln(2)/47", "2*exp(173*b)", "2*exp(0.0147*173)")
```

</details>

## Where the habit fails

With numbers, putting the data in early is a good habit: fewer letters, fewer slips. In a
related-rates problem it destroys the answer. Put the ladder's `x = 3` in before
differentiating, and the height of the top becomes the number `√(25 - 3²) = 4`, whose rate is
zero. *Predict* what `derive` answers:

```scala mdoc:passthrough
lesson.show("derive((25 - 3^2)^(1/2), t)")
```

A number has derivative zero, so the top seems to stand still, while the related-rates cycle
found it sliding down at 3/4 m/s. The equation `x² + y² = 25` holds at every instant; `x = 3`
holds at one. Differentiate what holds at every instant, and only then put in the instant.

## Recall

Close this page and write down, without looking:

1. how velocity and acceleration follow from position, and when a body speeds up;
2. the steps of a related-rates problem;
3. the solutions of `Q' = -kQ` and `T' = K(T - A)`, and the half-life;
4. what `ode` answers.

<details markdown="1">
<summary>Compare with</summary>

1. `v = x'` and `a = v' = x''`; the body speeds up when `v` and `a` have the same sign.
2. Name the quantities, write the equation that holds at every instant, differentiate it in
   `t`, then put in the values of the instant and solve for the unknown rate.
3. `Q = Q(0)·e^(-kt)`, with half-life `ln 2/k`; `T = (T(0) - A)·e^(Kt) + A`.
4. `ode(f, y, t, t0, y0, t1)` gives the value at `t1` of the solution of `y' = f` with
   `y(t0) = y0`, found without the formula.

</details>

## Mixed practice

1. A body moves along a line with `x(t) = t·e^(-t)`, `t ≥ 0`. When does it halt, and how far
   from the origin is it then?
2. Bacteria triple every 9 hours. How long do they take to double? (CLP-1, further problems for
   § 3.3, exercise 7.)
3. A spherical balloon is inflated at 10 cm³/s. How fast is its radius growing when the radius is
   5 cm?
4. Coffee at 200 °F cools in a room at 72 °F, and after 3 minutes it is at 190 °F. When is it at
   165 °F? (APEX, Example 8.4.3.)
5. From [CA 02A](../02a/): compute the velocity of the worked example's body at `t = 1` as the
   limit of average velocities over `[1, 1 + h]`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** It halts at `t = 1`, at `1/e ≈ 0.368` from the origin. The velocity is
`(1 - t)·e^(-t)`, zero only at `t = 1`. `solve` answers this one by a numerical search, so the
root comes back as the decimal `1.0`:

```scala mdoc:passthrough
lesson.show("w(t) := t*exp(-t)", "derive(w, t)", "solve(derive(w, t) = 0, t)", "unset t", "w(1)")
```

**2.** About 5.68 hours. The count is `P(0)·3^(t/9)`, so it doubles when `3^(t/9) = 2`, that is
`t = 9·ln 2/ln 3`:

```scala mdoc:passthrough
lesson.show("9*ln(2)/ln(3)", "solve(3^(t/9) = 2, t)", "unset t")
```

**3.** At `1/(10π) ≈ 0.0318` cm/s. From `V = (4/3)πr³`, `V' = 4πr²·r'`, so `r' = 10/(4πr²)`,
and at `r = 5` that is `10/(100π)`. `pi` stays exact, and Leonardo leaves the quotient as
`10/(4π·25)`, which is `1/(10π)`:

```scala mdoc:passthrough
lesson.show("V := 4/3*pi*r^3", "derive(V, r)", "r := 5", "10/derive(V, r)", "unset r")
```

**4.** After about 11.8 minutes. The gap to the room starts at 128 °F and is 118 °F after 3
minutes, so `e^(-3k) = 118/128`; the coffee is at 165 °F when the gap is 93 °F:

```scala mdoc:passthrough
lesson.show("kc := ln(128/118)/3", "solve(72 + 128*exp(-kc*t) = 165, t)", "unset t")
```

**5.** The velocity at `t = 1` is `0`, as the worked example found from `derive`. The average
velocity over `[1, 1 + h]` is `(x(1 + h) - x(1))/h`, written with the function `pos`. This
`limit` answers in decimals, with a note:

```scala mdoc:passthrough
lesson.show("limit((pos(1 + h) - pos(1))/h, h, 0)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 3.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_vel_acc.html) (subsection
3.1.2), [section 3.2](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_rrates.html)
(subsection 3.2.2), and
[section 3.3](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_ExpGthDecay.html) (subsection
3.3.4).

## Next

[CA 03B](../03b/) turns the tangent line into a family of better and better approximations, the
Taylor polynomials, and uses derivatives again to compute limits of the form `0/0`: l'Hôpital's
rule.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their data from CLP-1: Examples 3.1.1,
3.1.3, 3.2.2, 3.2.3, 3.2.5, 3.3.3, 3.3.5, 3.3.9 and 3.3.13; exercises 1 and 5 of section 3.1;
exercises 2, 4 and 5 of section 3.2; exercise 8 for § 3.3.1, exercise 6 for § 3.3.2, and further
problem 7 of section 3.3. Mixed practice 4 takes its data from Hartman et al., *APEX Calculus*
(CC BY-NC 4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)),
Example 8.4.3. **Changes:** the computations are done with Leonardo, and `ode` checks each model
from its differential equation; the ladder of Example 3.2.2 is also worked as a formula in time;
the percentage-rate exercise uses sample exponentials; and the prose is this course's own. No
passage of either book is reproduced. The warm-up, "Where the habit fails", and mixed practice 1,
3 and 5 are the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font
License 1.1).

*Checked against Leonardo 3.9.0.*
