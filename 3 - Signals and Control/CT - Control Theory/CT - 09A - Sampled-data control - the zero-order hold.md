---
title: "CT 09A - Sampled-data control: the zero-order hold"
permalink: /ct/09a/
nav_order: 9
parent: "CT - Control Theory"
grand_parent: "Signals and Control"
---

# CT 09A - Sampled-data control: the zero-order hold

**Goal:** after this lesson you can model a plant behind a zero-order hold by its pulse transfer
function and check that the model is exact at the sampling instants. You can also find the gain at
which a sampled loop goes unstable, and see how that gain depends on the sampling period.

**Before you start**

- **Prerequisites:** CT 02 (the feedback loop), CT 03 (poles and stability) and CT 04 (time
  responses). You also need the z-transform, from course ST, and [CA 03B](../../ca/03b/)
  (exponential decay) and [CA 07A](../../ca/07a/) (limits of sequences and the geometric series).
- **Study first:** Iqbal, *Introduction to Control Systems*,
  [section 7.2, Pulse Transfer Function](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/07%3A_Design_of_Sampled-Data_Systems/7.02%3A_Pulse_Transfer_Function),
  [section 7.3, Sampled-Data System Response](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/07%3A_Design_of_Sampled-Data_Systems/7.02%3A_Sampled-Data_System_Response),
  subsections *Unit-Pulse Response* and *Unit-Step Response*, and
  [section 7.4, Stability of Sampled-Data Systems](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/07%3A_Design_of_Sampled-Data_Systems/7.03%3A_Stability_of_Sampled-Data_Systems),
  subsections *Stability Region in the Complex Plane* and *Stability of the Closed-Loop System*.
- **Alternatives:** none. This lesson follows Iqbal alone.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:** these commands, new in this lesson:
[`c2d`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#control-systems) with the method
`zoh`,
[`stateSpace` and `dlsim`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#control-systems),
and [`isStableDiscrete`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#control-systems).
You also use `tfpoles`, `tfzeros`, `feedback` and `isStable`, on the same rows, which you met in
CT 02 and CT 03. Finally,
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms)
sweeps a gain.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Under unit negative feedback, the plant `K/(s + 1)` gives the closed loop `K/(s + 1 + K)`.
   Where is its pole, and for which `K > 0` is the loop stable?
2. The samples of `e⁻ᵗ` at `t = 0, 0.2, 0.4, ...` form a geometric sequence. What is its ratio,
   and where does the sequence go? ([CA 07A](../../ca/07a/))
3. Which of `0.6 + 0.7i` and `-0.5 + 0.9i` lies inside the unit circle?

<details markdown="1">
<summary>Answers</summary>

1. The pole is at `s = -1 - K`. It lies in the left half-plane for every `K > 0`, so the loop is
   stable at every positive gain.
2. The ratio is `e^(-0.2) ≈ 0.819`, since `e^(-0.2(k+1)) = e^(-0.2)·e^(-0.2k)`. The ratio lies
   between 0 and 1, so the samples fall towards 0.
3. `0.6 + 0.7i` lies inside: its squared modulus is `0.36 + 0.49 = 0.85 < 1`. The squared modulus
   of `-0.5 + 0.9i` is `0.25 + 0.81 = 1.06 > 1`, so it lies outside.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What does a plant look like to the computer that controls it? The computer sees a continuous
plant only through samples. Every `T` seconds it reads the output and computes a command. A
digital-to-analog converter then holds that command constant until the next sample. This is a
*zero-order hold*. Seen from the computer, the hold and the plant together form a discrete system,
with a *pulse transfer function* `G(z)`. That model is exact at the sampling instants, and you can
design the controller on it.

The price is time. Each command is computed from an error that grows older until the next sample.
So a loop that was stable at every gain in continuous time can go unstable once it is sampled.

Think of a walker who follows a chalk line with her eyes closed. Once a second she peeks and sees
how far she is from the line. She picks a new heading and holds it, eyes shut, until the next peek.
Her path is a chain of straight pieces, one per second. The held heading is the zero-order hold.

If she turns gently, each piece brings her closer to the line. If she turns hard, she crosses the
line before the next peek and lands further off on the other side. Then she zigzags away. Peeking
more often lets her turn harder before that happens. The peeks are the samples, and how hard she
turns is the gain.

![Two panels. Left: a smiling stick figure with closed eyes walks along a chalk line, her path a chain of straight pieces with a dot at each peek, each piece closer to the line, and she says: I peek once a second and turn a little. Right: the same walker turns hard at each peek, and her straight pieces cross the line and land further off each time, in a widening zigzag; she says: I peek once a second and turn hard! The caption says that a zero-order hold keeps each command until the next sample, like a heading held between peeks; gentle turns bring her back to the line, hard ones overshoot it further at every peek; so a sampled loop has a critical gain, and peeking more often raises it.](CT%20-%2009A%20-%20Comic.svg)

The lesson has two cycles. The first builds the pulse transfer function, the model of a plant
behind a hold, and shows where it is exact. The second is about the stability of a sampled loop:
the unit circle, the critical gain and the sampling period. Then "Where the habit fails" samples a
loop that no gain can make unstable in continuous time.

## The pulse transfer function

**Read:** Iqbal,
[section 7.2](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/07%3A_Design_of_Sampled-Data_Systems/7.02%3A_Pulse_Transfer_Function),
and, in
[section 7.3](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/07%3A_Design_of_Sampled-Data_Systems/7.02%3A_Sampled-Data_System_Response),
the unit-pulse and unit-step responses. Study them before going on.

**Key idea.**

- The zero-order hold keeps each sample for one period `T`. Its transfer function is
  `(1 - e^(-sT))/s`. A plant `G(s)` behind it, read at the sampling instants, has the pulse
  transfer function `G(z) = (1 - z⁻¹)·Z{G(s)/s}` (Iqbal, section 7.2).
  [`c2d(G, s, z, T, zoh)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#control-systems)
  computes it. You always write the method.
- Each pole `p` of `G(s)` becomes the pole `e^(pT)` of `G(z)`. Zeros do not map that way:
  `G(z)` may have zeros that `G(s)` lacks.
- The model is exact at the sampling instants for an input held constant over each period. That
  is what the hold delivers. A unit step is such an input, so the sampled step response is the
  continuous one, sample for sample. Between the samples the model says nothing.
- `G(z) = b/(z - a)` is the difference equation `y(k+1) = a·y(k) + b·u(k)`. It is a model with
  one state, `stateSpace([[a]], [[b]], [[1]], [[0]])`, and `dlsim(sys, u, x0)` runs it over a row
  of inputs.
- The usual trap: the unit pulse `1, 0, 0, ...` behind a hold is not an impulse. It is a rectangle
  of height 1 and width `T`. Its response divided by `T` only approaches the impulse response as
  `T` shrinks.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What does a first-order plant become behind a hold? In Iqbal, Example 7.2.1, the plant
`a/(s + a)` behind a hold has `G(z) = (1 - e^(-aT))/(z - e^(-aT))`. Take `a = 1` and `T = 0.2`.
`:=` names each step, and the echo shows the definition, not its value
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). *Predict* the pole and the
numerator.

```scala mdoc:passthrough
lesson.show("Gp := 1/(s+1)", "Gd := c2d(Gp, s, z, 1/5, zoh)", "Gd", "tfpoles(Gd, z)", "exp(-1/5)",
            "1 - exp(-1/5)")
```

`Gd` prints `0.18127/(-0.81873 + z)`, that is `0.18127/(z - 0.81873)`. This is Iqbal's
`0.181/(z - 0.819)`. Why does the note say that the coefficients are decimal approximations? They
are `e^(-1/5)` and `1 - e^(-1/5)`, as the last two lines confirm, and both are irrational. The
pole `-1` of `Gp` has become `e^(-1/5)`.

Next, Iqbal's Example 7.2.2 takes the plant `1/(s(s + 1))`, with the same period. *Predict* the
poles of its pulse transfer function.

```scala mdoc:passthrough
lesson.show("G2 := 1/(s*(s+1))", "tfpoles(G2, s)", "Gd2 := c2d(G2, s, z, 1/5, zoh)", "tfpoles(Gd2, z)",
            "tfzeros(Gd2, z)")
```

The poles 0 and -1 of `G2` become `1 = e^0` and `0.81873 = e^(-1/5)`. But where does the zero at
`-0.93553` come from? `G2` has no finite zero, so the zero has no counterpart there. It comes from
the hold and the sampling.
Iqbal writes the result as `0.0187(z + 0.936)/((z - 1)(z - 0.819))`.

Now let's look at the response (Iqbal, Examples 7.3.3 and 7.3.5). `Gd` is the difference
equation `y(k+1) = e^(-1/5)·y(k) + (1 - e^(-1/5))·u(k)`. So the state-space model has
`A = e^(-1/5)`, `B = 1 - e^(-1/5)`, `C = 1` and `D = 0`. `dlsim` runs it from rest over six
samples of a unit step, from `t = 0` to `t = 1`.
*Predict* whether the samples equal `1 - e⁻ᵗ` at those instants.

```scala mdoc:passthrough
lesson.show("sys := stateSpace([[exp(-1/5)]], [[1 - exp(-1/5)]], [[1]], [[0]])",
            "dlsim(sys, [[1, 1, 1, 1, 1, 1]], [[0]])", "tabulate(1 - exp(-k/5), k, 0, 5)")
```

They agree to every printed digit: `0, 0.18127, 0.32968, ...`. Iqbal has `0, 0.181, 0.329, ...`.
The hold turns the step into a step, so the model is exact here.

The unit pulse is another matter. Iqbal compares the pulse response, divided by `T`, with the
impulse response `e⁻ᵗ`. *Predict* whether they agree at `t = 0.2`.

```scala mdoc:passthrough
lesson.show("dlsim(sys, [[1, 0, 0, 0, 0, 0]], [[0]])", "5*dlsim(sys, [[1, 0, 0, 0, 0, 0]], [[0]])",
            "tabulate(exp(-k/5), k, 0, 5)", "tabulate((1 - exp(-1/5))*exp(-(k - 1)/5), k, 1, 5)")
```

They do not agree: at `t = 0.2` we get `0.90635` against `0.81873`. After that, both fall by the
same ratio `e^(-1/5)`. **The pulse behind a hold is a rectangle of width 0.2, not an impulse.**
The last line is the continuous response to that rectangle, `(1 - e^(-0.2))·e^(-(t - 0.2))` after
`t = 0.2`. It matches the samples from the first `dlsim` exactly.

**Your turn.**

1. *By hand, then check.* Use Example 7.2.1's formula to find the pulse transfer function of
   `2/(s + 2)` behind a hold, with `T = 0.2`.
2. *With the tool.* Find the poles and the zero of the pulse transfer function of
   `Gc = 1/((s + 1)(s + 2))`, with `T = 0.2`. Which exponentials are the poles?
3. *Explain why.* `G2` has no finite zero, yet `Gd2` has one at `-0.93553`. Is it the image of
   anything under `z = e^(sT)`? Compute it again with `T = 1` and `T = 0.05`, and say what it
   depends on.

The link below opens the REPL with `Gc` defined:

```scala mdoc:passthrough
lesson.prepare("Gc := 1/((s+1)*(s+2))")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `G(z) = 0.32968/(z - 0.67032)`. With `a = 2` and `T = 0.2`, `aT = 0.4`. So the pole is
`e^(-0.4)` and the numerator is `1 - e^(-0.4)`.

```scala mdoc:passthrough
lesson.show("c2d(2/(s+2), s, z, 1/5, zoh)", "exp(-2/5)", "1 - exp(-2/5)")
```

**2.** The poles are `0.67032 = e^(-2/5)` and `0.81873 = e^(-1/5)`. They are the images of the
poles -2 and -1 of `Gc`. The zero is at `-0.81873`, and `Gc` has no such zero.

```scala mdoc:passthrough
lesson.show("Gcd := c2d(Gc, s, z, 1/5, zoh)", "tfpoles(Gcd, z)", "tfzeros(Gcd, z)", "exp(-1/5)",
            "exp(-2/5)")
```

**3.** No. `G2` has no finite zero to map. The zero comes from sampling the response of the hold
and the plant, and it moves with `T`. It is `-0.71828` at `T = 1`, `-0.93553` at `T = 0.2`, and
`-0.98347` at `T = 0.05`, so it moves towards `-1` as `T` shrinks. Only the poles follow
`z = e^(sT)`.

```scala mdoc:passthrough
lesson.show("tfzeros(c2d(G2, s, z, 1, zoh), z)", "tfzeros(c2d(G2, s, z, 1/20, zoh), z)")
```

</details>

## Stability of a sampled loop

**Read:** Iqbal,
[section 7.4](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/07%3A_Design_of_Sampled-Data_Systems/7.03%3A_Stability_of_Sampled-Data_Systems),
the stability region and the stability of the closed-loop system. Jury's test and the bilinear
transform are the book's hand methods. Here `isStableDiscrete` does their work. Study the section
before going on.

**Key idea.**

- `z = e^(sT)` has modulus `e^(Re(s)·T)`. So it maps the left half-plane inside the unit circle,
  and the imaginary axis onto the circle. A sampled system is stable when every pole lies strictly
  inside the unit circle.
  [`isStableDiscrete(G, z)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#control-systems)
  tests this.
- With a gain `K` in the loop, the closed-loop poles are the roots of `1 + K·G(z) = 0`. You get
  them with `tfpoles(feedback(k*Gd, 1, z), z)`.
- The *critical gain* is where a pole crosses the unit circle. Sweep the gain with `tabulate`,
  then read the poles on either side of the change.
- A shorter period crowds the poles towards `z = 1` and raises the critical gain.
- The usual trap: `isStable` asks about the left half-plane, not the unit circle. On a function
  of `z` it answers a different question.

**Worked example.** Which test should you use on a function of `z`? *Predict* the three answers:
the continuous test and the discrete test on `Gd`, and the discrete test on `Gd2`.

```scala mdoc:passthrough
lesson.show("isStable(Gd, z)", "isStableDiscrete(Gd, z)", "isStableDiscrete(Gd2, z)")
```

`Gd`'s pole `0.81873` lies inside the unit circle, so `Gd` is stable. But the pole also lies in
the right half-plane, and that is what `isStable` sees. `Gd2` has a pole at `z = 1`, on the
circle. It is the integrator of `G2`, mapped by `e^0`. A pole on the circle is marginal, and
marginal is not stable.

Now let's close the loop. Iqbal's Example 7.4.3 takes the loop `K·Gd2` with unit feedback.
*Predict* the largest integer gain that keeps it stable.

```scala mdoc:passthrough
lesson.show("tabulate(isStableDiscrete(feedback(k*Gd2, 1, z), z), k, 8, 12)")
```

The loop is stable up to `K = 10` and unstable from 11. Let's look at the poles at these two
gains. `at(row, 1, 1)` takes the first pole of the row, and `abs` gives its modulus:

```scala mdoc:passthrough
lesson.show("k := 10", "tfpoles(feedback(k*Gd2, 1, z), z)", "abs(at(tfpoles(feedback(k*Gd2, 1, z), z), 1, 1))",
            "unset k", "k := 11", "tfpoles(feedback(k*Gd2, 1, z), z)",
            "abs(at(tfpoles(feedback(k*Gd2, 1, z), z), 1, 1))", "unset k")
```

A complex pair crosses the circle between the two gains. Its modulus is `0.99698` at 10 and
`1.00573` at 11. Iqbal finds the crossing at `K = 10.34`. His page writes one pole of `G(z)` as
`0.181`, but it is `0.819`.

What happens when the period changes? *Predict* the critical gain with `T = 1` and with `T = 0.1`.

```scala mdoc:passthrough
lesson.show("Gd3 := c2d(G2, s, z, 1, zoh)", "tabulate(isStableDiscrete(feedback(k*Gd3, 1, z), z), k, 1, 4)",
            "Gd4 := c2d(G2, s, z, 1/10, zoh)",
            "tabulate(isStableDiscrete(feedback(k*Gd4, 1, z), z), k, 18, 22)",
            "isStable(feedback(1000*G2, 1, s), s)")
```

The loop goes unstable between 2 and 3 with `T = 1`, between 10 and 11 with `T = 0.2`, and
between 20 and 21 with `T = 0.1`. **Halving the period roughly doubles the critical gain.** The
continuous loop, `s² + s + K`, is stable at every positive gain, 1000 included. Sampling faster
brings the sampled loop closer to it.

**Your turn.**

1. *By hand, then check.* With `T = 0.5`, where do `s = -1 + 2i` and `s = 1 + 2i` land under
   `z = e^(sT)`? Is each inside the unit circle?
2. *With the tool.* Take `Gx = 1/(s(s + 2))` behind a hold. Find the critical gain of the loop
   `K·Gx` with `T = 0.1` and with `T = 0.5`, to the nearest integer below.
3. *Explain why.* `isStableDiscrete(Gd2, z)` answers `false`, yet the loop `K·Gd2` with `K = 1`
   is stable. How can both be true?

The link below opens the REPL with `Gx` defined:

```scala mdoc:passthrough
lesson.prepare("Gx := 1/(s*(s+2))")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `-1 + 2i` lands inside, at modulus `e^(-0.5) ≈ 0.607`. `1 + 2i` lands outside, at modulus
`e^(0.5) ≈ 1.649`. The modulus of `e^(sT)` is `e^(Re(s)·T)`. The imaginary part only turns the
point, by `2·0.5 = 1` radian.

```scala mdoc:passthrough
lesson.show("exp((-1 + 2i)/2)", "abs(exp((-1 + 2i)/2))", "exp(-1/2)", "abs(exp((1 + 2i)/2))", "exp(1/2)")
```

**2.** It is 41 with `T = 0.1` and 9 with `T = 0.5`. The loop is stable at those gains and
unstable at the next integer. Making the period five times shorter raises the critical gain more
than fourfold.

```scala mdoc:passthrough
lesson.show("tabulate(isStableDiscrete(feedback(k*c2d(Gx, s, z, 1/10, zoh), 1, z), z), k, 38, 44)",
            "tabulate(isStableDiscrete(feedback(k*c2d(Gx, s, z, 1/2, zoh), 1, z), z), k, 7, 12)")
```

**3.** `Gd2` alone has a pole at `z = 1`, on the circle. That pole is the integrator, so `Gd2` is
not stable. The feedback moves both poles. With `K = 1` they are `0.9 ± 0.16203i`, of modulus
below 1, so the loop is stable. Stability belongs to the system being tested, here the closed
loop. It does not belong to the plant inside it.

```scala mdoc:passthrough
lesson.show("k := 1", "isStableDiscrete(feedback(k*Gd2, 1, z), z)", "tfpoles(feedback(k*Gd2, 1, z), z)",
            "unset k")
```

</details>

## Where the habit fails

In continuous time, a first-order plant under proportional feedback is stable at every gain. The
closed-loop pole `-1 - K` only moves further left as the gain grows. Does that habit survive
sampling? *Predict* what sampling does to the loop (Iqbal, Example 7.4.1).

```scala mdoc:passthrough
lesson.show("k := 100", "tfpoles(feedback(k*Gp, 1, s), s)", "unset k", "isStable(feedback(100*Gp, 1, s), s)",
            "tabulate(isStableDiscrete(feedback(k*Gd, 1, z), z), k, 8, 12)", "k := 11",
            "tfpoles(feedback(k*Gd, 1, z), z)", "unset k")
```

In continuous time the gain 100 puts the pole at `-101`, which is safely stable. Sampled with
`T = 0.2`, the same loop is unstable from `K = 11`, with its pole at `-1.17523`. Why? The
closed-loop pole is `z = e^(-T) - K(1 - e^(-T))`. As `K` grows, the pole moves left along the real
axis. It leaves the unit circle at `-1`, when `K = (1 + e^(-T))/(1 - e^(-T))`. A negative pole
flips the sign of the error at every sample. Like the walker who turns hard, each held correction
overshoots the line, by more than the last. Here is the critical gain, then the same formula for
`T = 0.1, 0.2, ..., 1`:

```scala mdoc:passthrough
lesson.show("(1 + exp(-1/5))/(1 - exp(-1/5))", "tabulate((1 + exp(-k/10))/(1 - exp(-k/10)), k, 1, 10)")
```

At `T = 0.2` the critical gain is `10.03331`, and Iqbal gives `K < 10`. His range also has a
lower end, `K > -1`. That end concerns positive feedback, which this lesson leaves aside. The
critical gain falls from about 20 at `T = 0.1` to about 2.2 at `T = 1`, roughly as `2/T`. The
continuous loop is the limit `T → 0`, where no gain is too large. **The instability belongs to
the hold, which acts on an error up to one period old.**

## Recall

Close this page and write down, without looking:

1. how a plant behind a zero-order hold becomes a pulse transfer function, and what maps by
   `z = e^(sT)`;
2. where that model is exact, and why the pulse response is not the sampled impulse response;
3. when a sampled loop is stable, how to find its critical gain, and how the period moves it.

<details markdown="1">
<summary>Compare with</summary>

1. `G(z) = (1 - z⁻¹)·Z{G(s)/s}`, which `c2d(G, s, z, T, zoh)` computes. Each pole `p` maps to
   `e^(pT)`. The zeros do not map, and `G(z)` may gain a zero that moves with `T`.
2. The model is exact at the sampling instants, for inputs held over each period, such as a step.
   There the samples equal the continuous response. The unit pulse behind a hold is a rectangle
   of width `T`, so its response divided by `T` only approaches the impulse response as `T`
   shrinks.
3. A sampled loop is stable when every closed-loop pole lies strictly inside the unit circle. The
   poles are the roots of `1 + K·G(z) = 0`. Sweep `K` with `isStableDiscrete`, then read the poles
   on both sides of the change. A shorter period raises the critical gain, roughly as `1/T`. A loop
   that is stable at every gain in continuous time can have a critical gain once it is sampled.

</details>

## Mixed practice

1. The input `1, 1, 1, 0, 0, 0` is a pulse of height 1 lasting 0.6 s. Run it through `sys`, the
   model of `Gd`, and check the last sample against the continuous response of `1/(s + 1)` at
   `t = 1`.
2. From [CA 07A](../../ca/07a/): the step samples of `Gd` are `1 - 0.81873ᵏ`, `k = 0, 1, 2, ...`. At
   which `k` does the output first reach 95% of its final value, and at what time?
3. Rework Iqbal's Example 7.4.1 with `T = 1`. Find the pulse transfer function of `1/(s + 1)` and
   its critical gain by the formula of "Where the habit fails". Then confirm the gain with a sweep.
4. *By hand, then check* (Iqbal, Example 7.4.2). For which `K` are both roots of
   `z² + z + K` inside the unit circle? Their product is `K`.

The link below opens the REPL with `Gp` and `sys` defined:

```scala mdoc:passthrough
lesson.prepare("Gp := 1/(s+1)", "sys := stateSpace([[exp(-1/5)]], [[1 - exp(-1/5)]], [[1]], [[0]])")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The samples are `0, 0.18127, 0.32968, 0.45119, 0.3694, 0.30244`. They rise as the step did
while the input is on, and then they decay. After the pulse ends at `t = 0.6`, the continuous
response is `(1 - e^(-0.6))·e^(-(t - 0.6))`. At `t = 1` it is `0.30244`, the last sample.

```scala mdoc:passthrough
lesson.show("dlsim(sys, [[1, 1, 1, 0, 0, 0]], [[0]])", "(1 - exp(-3/5))*exp(-2/5)")
```

**2.** At sample `k = 15`, that is at `t = 3` s. The step samples are `1 - e^(-k/5)`, and
`1 - e^(-n/5) = 0.95` gives `n ≈ 14.98`. So `k = 15` is the first sample above 95%. The sample
`k = 14` gives about 0.939, and `k = 15` gives about 0.950. `solve` binds `n`
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)), so we unset it afterwards.

```scala mdoc:passthrough
lesson.show("solve(1 - exp(-n/5) = 0.95, n)", "unset n")
```

**3.** `G(z) = 0.63212/(z - 0.36788)`, with `e^(-1) ≈ 0.36788`. The critical gain is
`(1 + e^(-1))/(1 - e^(-1)) ≈ 2.164`. The sweep finds the loop stable at 2 and unstable at 3.

```scala mdoc:passthrough
lesson.show("c2d(Gp, s, z, 1, zoh)", "(1 + exp(-1))/(1 - exp(-1))",
            "tabulate(isStableDiscrete(feedback(k*c2d(Gp, s, z, 1, zoh), 1, z), z), k, 1, 4)")
```

**4.** For `0 < K < 1`. If the roots are complex, they share the modulus `√K`, which must be
below 1. At `K = 0` the roots are 0 and -1, on the circle. For small positive `K` the roots are
real, near 0 and near -1 and inside. Here is the sweep, with `K` in quarters, from `-1/4` to `5/4`:

```scala mdoc:passthrough
lesson.show("tabulate(isStableDiscrete(1/(z^2 + z + k/4), z), k, -1, 5)")
```

The roots are inside the circle at `1/4`, `1/2` and `3/4` only.

</details>

## More practice

The book has no exercises. Rework Iqbal's Examples 7.2.1 and 7.4.1 with `a = 2` and `a = 5`, and
`T = 0.1`, `0.5` and `1`. Find the pulse transfer function by the formula, then by `c2d`. Find the
critical gain by the formula, then by a sweep. Then take Example 7.4.3 with `a/(s(s + a))`,
`a = 2`, and tabulate its critical gain against `1/T` for `T = 0.05`, `0.1`, `0.2` and `0.5`.

## Next

CT 09B returns to Iqbal's chapter 7 for what this lesson leaves aside. It computes the z-transform
at the prompt and solves the difference equations of section 7.3 by the inverse z-transform. It
also designs digital controllers by emulation, with Tustin's method and the others of section 7.6.
Those designs must stay below the critical gains you found in this lesson.

## Sources and licence

This lesson adapts Kamran Iqbal, *Introduction to Control Systems* (University of Arkansas at
Little Rock, LibreTexts edition,
[eng.libretexts.org](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29),
[CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/)), and is shared under the
same licence. The worked examples follow Iqbal's Examples 7.2.1, 7.2.2, 7.3.3, 7.3.5, 7.4.1 and
7.4.3, and mixed practice 3 and 4 follow his Examples 7.4.1 and 7.4.2. **Changes:** the
computations are done with Leonardo instead of the book's MATLAB code, and the effect of the
sampling period is added. The prose is this course's own, and no passage of the book is
reproduced. The book has no exercises, so the warm-up, the exercises, the mixed practice and the
solutions are the course's own.
The comic is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
