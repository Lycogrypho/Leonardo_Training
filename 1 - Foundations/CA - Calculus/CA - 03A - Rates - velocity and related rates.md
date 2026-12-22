---
title: "CA 03A - Rates: velocity and related rates"
permalink: /ca/03a/
nav_order: 8
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 03A - Rates: velocity and related rates

**Goal:** after this lesson you can read velocity and acceleration from a position, and find the
rate of one quantity from the rate of another tied to it.

**Before you start**

- **Prerequisites:** [CA 02C](../02c/) (the chain rule, exponentials and logarithms),
  [CA 02D](../02d/) (implicit derivatives) and [CA 02E](../02e/) (higher derivatives); [CA 01B](../01b/) for `solve` on an
  inequality.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 3.1, Velocity and Acceleration](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_vel_acc.html)
  and [section 3.2, Related Rates](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_rrates.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [2.2, Interpretations of the Derivative](https://opentext.uleth.ca/apex-calculus/sec_interp_deriv.html#subsec-derivative-motion)
  (the derivative and motion), and
  [4.2, Related Rates](https://opentext.uleth.ca/apex-calculus/sec_related_rates.html).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:** no new command;
[`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) and
[`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation), on
equations and on [inequalities](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--inequalities),
do the work.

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

1. `-3/4`. Differentiating implicitly gives `2x + 2y·y' = 0`, so `y' = -x/y`.
2. `(x + 2)·eˣ`. The product rule gives the first derivative `(x + 1)·eˣ`. The product rule
   again adds one more `eˣ`.
3. `y = 1 + x`. The value and the slope at `0` are both `e⁰ = 1`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

CA 02A to 02E built the derivative as a rate of change. Now let's put it to work on two kinds of
question that every science asks. How fast is a body moving, and is it speeding up? And when
two quantities are tied by an equation, how fast does one change when the other does?

Think of a derivative as a speedometer fitted to a changing quantity. It reads how fast the
quantity moves at this instant, not how far it has gone. Follow a braking car's speedometer down
to zero, and you know where the car stops. Now tie two quantities together, as a ladder ties its
foot to its top. Then their speedometers are tied too, and the reading of one fixes the reading
of the other. The next part, [CA 03B](../03b/), makes the speedometer's reading depend on the
quantity itself. A glass of iced tea is an example: it warms faster the colder it is than the
room. The equation that results has an exponential for its answer.

![A small round car has braked hard and stopped just short of a brick wall, two long skid marks behind it and a big speedometer on its roof, its needle swung down. The driver grins at the wheel, and a cat on top of the wall looks down, smiling. The caption reads: Watch the speedometer fall to zero, and you know where you stop.](CA%20-%2003A%20-%20Comic.png)

<!-- Alternative picture: CA - 03A - Comic.svg, the stick-figure version of both cycles' metaphors. -->

The lesson has two cycles. The first covers velocity and acceleration, and the second covers
related rates.

## Velocity and acceleration

**Read:** CLP-1, [section 3.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_vel_acc.html).
Study it before going on.

**Key idea.**

- For a body at position `x(t)` on a line, the *velocity* is `v = x'(t)` and the
  *acceleration* is `a = v'(t) = x''(t)`. The sign of `v` says which way the body moves. The
  *speed* is `|v|`.
- The body halts where `v = 0`, and it moves right on the intervals where `v > 0`.
- You can also go back, from acceleration to velocity to position. Each step needs one starting
  value. For example, a body falling from rest has `v = g·t` and has fallen `g·t²/2`.
- The usual trap: a positive acceleration does not mean speeding up. **The speed grows only when
  `v` and `a` have the same sign.**

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Where does a moving body stop, and which way does it go in between? CLP-1's Example 3.1.1
follows a body at `x(t) = t³ - 3t + 2`. We call the position `pos`, which keeps `x` free for the
next cycle. `pos` is a function, so `pos(-1)` is the position at `t = -1` ([CA 02A](../02a/)). A
definition with names on the right stores the formula, so the block asks for `vel` and `acc` to
see them ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). *Predict* when the body
halts, and where.

```scala mdoc:passthrough
lesson.show("pos(t) := t^3 - 3*t + 2", "vel := derive(pos, t)", "acc := derive(vel, t)", "vel", "acc",
            "solve(vel = 0, t)", "unset t_1", "unset t_2", "solve(3*t^2 - 3 > 0, t)", "pos(-1)", "pos(1)")
```

The acceleration `3*2*t` is `6t`, left unmultiplied
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). `solve` binds the two instants
where the velocity is zero to `t_1` and `t_2`. So the block unsets them before it uses `t` again
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). Why is the derivative written out
in the inequality? Given `vel > 0`, `solve` leaves the call as it is. Now we can read the motion.
The body moves right before `t = -1` and halts at `x = 4`. It moves left until `t = 1` and halts
at `x = 0`. Then it moves right for ever.

CLP-1's Example 3.1.3 asks how fast a car may go if it must stop within 50 m, braking at
64000 km/h². From speed `q`, its velocity is `q - 64000t`, so it stops at `t = q/64000`. By then it
has travelled `q·t - 32000t²` km. `xs(q/64000)` reads that distance at the stopping time, and
`expand` collects it:

```scala mdoc:passthrough
lesson.show("xs(t) := q*t - 32000*t^2", "xs(q/64000)", "expand xs(q/64000)",
            "solve(q^2/128000 <= 1/20, q)")
```

The stopping distance is `q²/128000` km, and it stays under `0.05` km for speeds up to
80 km/h. What about the negative half of the answer? It is a car reversing, which lies outside
the question.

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

**1.** No. The acceleration is `-9.8` m/s² at every instant, the top included. The velocity
`-9.8t + 19.6` is zero at `t = 2`, but it is still decreasing there:

```scala mdoc:passthrough
lesson.show("ball := -49/10*t^2 + 98/5*t", "derive(derive(ball, t), t)")
```

**2.** It lands at 14 m/s. Falling from rest, it has dropped `4.9t²` metres after `t` seconds.
So it lands when `4.9t² = 10`, at `t = 10/7` s, and its speed then is `9.8·10/7`. The positive
root is `t_2`:

```scala mdoc:passthrough
lesson.show("solve(drop = 10, t)", "98/10*t_2", "unset t_1", "unset t_2")
```

**3.** No, it is slowing down. At `t = 1/2` the velocity is `-9/4` and the acceleration is `3`.
The body moves left while the acceleration pushes right. So the speed `|v|` shrinks, until the
body halts at `t = 1`.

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
- Here is the recipe. Name the quantities, and write the equation that holds at *every* instant.
  Differentiate it in `t`. **Only then put in the values of the instant asked about.**
- For an equation `F(x, y) = 0`, differentiating in `t` gives `F_x·x' + F_y·y' = 0`. So
  `y' = -F_x·x'/F_y`, which is CA 02D's implicit derivative times the known rate.
- Leonardo has no unknown functions such as `x(t)`, so there are two routes. You can write each
  quantity as a formula in `t` and `derive` it. Or you can use the partial derivatives above,
  with the known rate as a name.
- The usual trap is to put in the instant's values before differentiating. Those values hold at
  one instant only, and their derivative is zero.

![At night, a man strolls away from a street lamp while the tip of his long shadow races ahead of him, as fast as the little dog running beside it. The caption reads: He strolls. The tip of his shadow runs. The lamp ties their speeds together.](CA%20-%2003A_2%20-%20Comic%20option%20A.png)

<!-- Alternative picture: CA - 03A_2 - Comic option C.png, a balloon blown up with the same breath each time. -->

**Worked example.** In CLP-1's Example 3.2.2, a 5 m ladder leans on a wall, and its foot slides
away at 1 m/s. How fast does the top slide down? With the foot at `x` and the top at height `y`,
`x² + y² = 25`. *Predict* the speed of the top when the foot is 3 m from the wall. Then compare
with both routes. The first route uses the partial derivatives, with the foot's rate named `dx`:

```scala mdoc:passthrough
lesson.show("F := x^2 + y^2 - 25", "-derive(F, x)*dx/derive(F, y)", "x := 3", "y := 4", "dx := 1",
            "-derive(F, x)*dx/derive(F, y)", "unset x", "unset y", "unset dx")
```

The second route writes the top as a formula in time. `t` seconds after the instant asked about,
the foot is at `3 + t` metres, so the top is at `√(25 - (3 + t)²)`:

```scala mdoc:passthrough
lesson.show("top := (25 - (3 + t)^2)^(1/2)", "derive(top, t)", "t := 0", "top", "derive(top, t)",
            "unset t")
```

Both routes give `-3/4`. The top slides down at 3/4 m/s while the foot moves out at 1 m/s.

Here is CLP-1's Example 3.2.5. At noon, boat A is 15 km west of boat B. A sails east at 3 km/h,
and B sails north at 4 km/h. How fast is the distance between them changing at 3 pm? After `t`
hours they are `15 - 3t` km apart east-west and `4t` km apart north-south:

```scala mdoc:passthrough
lesson.show("z := ((15 - 3*t)^2 + (4*t)^2)^(1/2)", "t := 3", "z", "derive(z, t)", "unset t")
```

At 3 pm the boats are `6√5` km apart, and the distance grows at `√5` km/h, about 2.24 km/h.
Why no decimals? In exact mode the square roots stay exact surds.

**Your turn.**

1. *By hand, then check.* A point moves on the circle `x² + y² = 1`. At the point
   `(2/√5, 1/√5)`, `dy/dt = 3`. Find `dx/dt`. (CLP-1, section 3.2, exercise 2.)
2. *With the tool.* Particle A starts at `(10, 0)` and moves toward the origin at 2 units/s.
   Particle B starts at `(0, 12)` and moves toward the origin at 3 units/s. How fast is the
   distance between them changing when A is at `(4, 0)`? (CLP-1, section 3.2, exercise 5.) Work
   it in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
3. *Explain why.* `P` grows at 10% a year and `Q` shrinks at 5% a year. Why does `P·Q` grow at
   5% a year and `P/Q` at 15%? Check it on `P = e^(t/10)` and `Q = e^(-t/20)` at some instant.
   (After CLP-1, Example 3.2.3 and section 3.2, exercise 4.)

<details markdown="1">
<summary>Solutions</summary>

**1.** `dx/dt = -3/2`. Differentiating `x² + y² = 1` gives `2x·x' + 2y·y' = 0`, so
`x' = -y·y'/x = -(1/√5)·3/(2/√5) = -3/2`. Here the unknown rate is `x'`. So the roles of `x` and
`y` swap in the formula, and the given rate is named `dy`:

```scala mdoc:passthrough
lesson.show("C := x^2 + y^2 - 1", "-derive(C, y)*dy/derive(C, x)", "x := 2/5^(1/2)", "y := 1/5^(1/2)",
            "dy := 3", "-derive(C, y)*dy/derive(C, x)", "unset x", "unset y", "unset dy")
```

**2.** The distance shrinks at `17/5 = 3.4` units/s. After `t` seconds A is at `(10 - 2t, 0)` and
B is at `(0, 12 - 3t)`. So their distance is `√((10 - 2t)² + (12 - 3t)²)`. A reaches `(4, 0)` at
`t = 3`, which `solve` binds to `t`. B is then at `(0, 3)`, 5 units from A:

```scala mdoc:passthrough
lesson.show("d := ((10 - 2*t)^2 + (12 - 3*t)^2)^(1/2)", "solve(10 - 2*t = 4, t)", "d", "derive(d, t)",
            "unset t")
```

**3.** The logarithm turns products into sums: `ln(PQ) = ln P + ln Q`. And the derivative of a
logarithm is the percentage rate divided by 100: `(ln P)' = P'/P`. So the rates of `P` and `Q`
add in `PQ`, which gives `10% + (-5%) = 5%`. They subtract in `P/Q`, which gives
`10% - (-5%) = 15%`. Let's check it on the sample functions at `t = 2`. Any instant gives the
same:

```scala mdoc:passthrough
lesson.show("P := exp(t/10)", "Q := exp(-t/20)", "t := 2", "derive(P/Q, t)/(P/Q)",
            "derive(P*Q, t)/(P*Q)", "unset t")
```

</details>

## Where the habit fails

With numbers, putting the data in early is a good habit. Fewer letters mean fewer slips. In a
related-rates problem, though, this habit destroys the answer. Suppose you put the ladder's
`x = 3` in before differentiating. Then the height of the top becomes the number
`√(25 - 3²) = 4`, whose rate is zero. *Predict* what `derive` answers:

```scala mdoc:passthrough
lesson.show("derive((25 - 3^2)^(1/2), t)")
```

A number has derivative zero, so the top seems to stand still. Yet the related-rates cycle found
it sliding down at 3/4 m/s. The equation `x² + y² = 25` holds at every instant, but `x = 3`
holds at one. **Differentiate what holds at every instant, and only then put in the instant.**

## Recall

Close this page and write down, without looking:

1. how velocity and acceleration follow from position, and when a body speeds up;
2. the steps of a related-rates problem;
3. why the values of the instant go in only after differentiating.

<details markdown="1">
<summary>Compare with</summary>

1. `v = x'` and `a = v' = x''`. The body speeds up when `v` and `a` have the same sign.
2. Name the quantities, write the equation that holds at every instant, differentiate it in
   `t`, then put in the values of the instant and solve for the unknown rate.
3. The values hold at one instant only. If you put them in first, they turn a quantity into a
   number, and the derivative of a number is zero.

</details>

## Mixed practice

1. A body moves along a line with `x(t) = t·e^(-t)`, `t ≥ 0`. When does it halt, and how far
   from the origin is it then?
2. A spherical balloon is inflated at 10 cm³/s. How fast is its radius growing when the radius is
   5 cm?
3. From [CA 02A](../02a/): compute the velocity of the worked example's body at `t = 1` as the
   limit of average velocities over `[1, 1 + h]`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** It halts at `t = 1`, at `1/e ≈ 0.368` from the origin. The velocity is
`(1 - t)·e^(-t)`, which is zero only at `t = 1`. Why does the root come back as the decimal
`1.0`? `solve` answers this one by a numerical search:

```scala mdoc:passthrough
lesson.show("w(t) := t*exp(-t)", "derive(w, t)", "solve(derive(w, t) = 0, t)", "unset t", "w(1)")
```

**2.** The radius grows at `1/(10π) ≈ 0.0318` cm/s. From `V = (4/3)πr³`, we get
`V' = 4πr²·r'`, so `r' = 10/(4πr²)`. At `r = 5` that is `10/(100π)`. `pi` stays exact, and
Leonardo leaves the quotient as `10/(4π·25)`, which is `1/(10π)`:

```scala mdoc:passthrough
lesson.show("V := 4/3*pi*r^3", "derive(V, r)", "r := 5", "10/derive(V, r)", "unset r")
```

**3.** The velocity at `t = 1` is `0`, as the worked example found from `derive`. The average
velocity over `[1, 1 + h]` is `(x(1 + h) - x(1))/h`, and the block writes it with the function
`pos`. This `limit` answers in decimals, with a note:

```scala mdoc:passthrough
lesson.show("limit((pos(1 + h) - pos(1))/h, h, 0)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 3.1](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_vel_acc.html) (subsection
3.1.2) and [section 3.2](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_rrates.html)
(subsection 3.2.2).

## Next

[CA 03B](../03b/) takes the quantities whose rate is set by the quantity itself: a radioactive
sample, a cooling cup, a growing population. It solves their equations, and the answer is an
exponential. The rates you read in this lesson become the left-hand side of those equations.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their data from CLP-1: Examples 3.1.1,
3.1.3, 3.2.2, 3.2.3 and 3.2.5; exercises 1 and 5 of section 3.1; and exercises 2, 4 and 5 of
section 3.2. **Changes:** the computations are done with Leonardo; the ladder of Example 3.2.2 is
also worked as a formula in time; the percentage-rate exercise uses sample exponentials; and the
prose is this course's own. No passage of the book is reproduced. The warm-up, "Where the habit
fails", and the mixed practice are the course's own. The comic is the course's own, set in
Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
