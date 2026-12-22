---
title: "CT 07 - Root locus"
permalink: /ct/07/
nav_order: 7
parent: "CT - Control Theory"
grand_parent: "Signals and Control"
---

# CT 07 - Root locus

**Goal:** after this lesson you can draw the root locus of a loop closed around a gain `K`, and
read from it where the closed-loop poles start, meet and go as `K` grows. You can also find the
gain at which the loop turns unstable, and choose a gain for a given damping ratio.

**Before you start**

- **Prerequisites:** CT 03 (poles, zeros and stability), CT 04 (the damping ratio of a
  second-order response) and CT 06 (proportional control, with gains swept by `tabulate`). You
  also need [CA 03E](../../ca/03e/) (critical points).
- **Study first:** Iqbal, *Introduction to Control Systems*,
  [section 5.1, Root Locus Fundamentals](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/05%3A_Control_System_Design_with_Root_Locus/5.01%3A_Control_System_Design_with_Root_Locus)
  and
  [section 5.2, Static Controller Design](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/05%3A_Control_System_Design_with_Root_Locus/5.02%3A_Static_Controller_Design).
- **Alternatives:** Roberge, *Operational Amplifiers: Theory and Practice*,
  [4.3 Root-locus techniques](https://eng.libretexts.org/Bookshelves/Electrical_Engineering/Electronics/Operational_Amplifiers%3A_Theory_and_Practice_%28Roberge%29/04%3A_Stability/4.03%3A_ROOT-LOCUS_TECHNIQUES).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`rlocus`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands), which is
new in this lesson and draws the locus in the browser.
[`feedback`, `tfpoles` and `isStable`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#control-systems)
give the closed-loop poles at one gain, and
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms)
sweeps the gain.
[`at`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indexing-decomposition-results)
picks one pole out of the row.
[`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation) with
[`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) finds the
points where branches meet.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson("ct/07")
```

## Warm-up

Answer on paper before you open the answers.

1. Find the roots of `s² + 2s + 5`.
2. A system has the pair of poles `-1 ± 2i`. Does its response die out, and does it oscillate?
3. Find the largest value of `-x(x + 2)` on `[-2, 0]`, and where it is reached.
   ([CA 03E](../../ca/03e/))

<details markdown="1">
<summary>Answers</summary>

1. `-1 ± 2i`. The quadratic formula gives `-1 ± √(1 - 5)`.
2. Both. The pair contributes `e⁻ᵗ(A·cos 2t + B·sin 2t)`. The real part `-1` makes it decay,
   and the imaginary part `2` makes it oscillate at 2 rad/s.
3. `1`, at `x = -1`. The derivative `-2x - 2` vanishes there, and the ends give `0`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

A proportional controller has one knob, the gain `K`. Close the loop around `K·G`, and the
closed-loop poles depend on `K`. Each value of the knob puts them somewhere else. With them, it
changes the speed, the damping and the stability of the loop. You could compute the poles one
gain at a time, but that answers one question at a time. The *root locus* draws them for every
gain at once. Then the whole design question, "which `K`?", can be read off a single picture. The
shape of the locus follows from the open-loop poles and zeros alone, by a few rules.

Think of the locus as a railway map. At `K = 0` each closed-loop pole waits at a station, and the
stations are the open-loop poles. Turning up the gain sets the trains moving. The poles leave
their stations, but they can only travel along the tracks the plant has laid. Each track ends at a
zero or runs off the map. The trains are the closed-loop poles, the tracks are the branches of the
locus, and choosing `K` is choosing where the trains stop. One border on the map matters above
all: the imaginary axis. A train that crosses it has taken the loop into instability.

![Two panels. Left: a stick figure turns a dial labelled K; beside it, a map with two stations marked by crosses on a horizontal line, joined by a track that turns, halfway between them, into a vertical track going up and down; a little cart rides each vertical branch. The figure says: turn up the gain, the poles leave their stations and ride the tracks. Right: a map with three stations; two tracks curve away from the line and cross a dashed vertical border, marked K = 6, into a region labelled unstable; a stick figure standing on the track says: stop before this border, beyond it the loop is unstable. The caption says that a root locus is a railway map: at K = 0 the closed-loop poles sit at the open-loop poles, as the gain grows they can only move along the tracks the plant has laid down, and choosing K chooses where they stop.](CT%20-%2007%20-%20Comic.svg)

The lesson has two cycles. The first, the locus and its rules, works on a second-order plant. The
second reads a third-order locus: where its branches meet, bend towards their asymptotes and cross
into the right half-plane. It then goes back to the second-order plant to choose a gain for a
damping ratio. "Where the habit fails" then adds one pole to a loop that was stable at every gain.

## The locus and its rules

**Read:** Iqbal,
[section 5.1](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/05%3A_Control_System_Design_with_Root_Locus/5.01%3A_Control_System_Design_with_Root_Locus),
the parts "Root Locus" (Examples 5.1.1 and 5.1.2) and "Root Locus Rules". Study them before
going on.

**Key idea.**

- With `G = N(s)/D(s)` and unity negative feedback around `K·G`, the closed-loop poles are the
  roots of `D(s) + K·N(s) = 0`. As `K` runs from 0 upwards, they trace the *root locus*, one
  branch per pole.
- At `K = 0` the branches start at the open-loop poles. As `K` grows, `m` of them end at the `m`
  open-loop zeros, and the other `n - m` run off to infinity.
- A point of the real axis is on the locus when the number of real poles and zeros to its right
  is odd. The locus is symmetric about the real axis.
- Two branches that meet on the real axis leave it at a *breakaway point*. On the real axis
  `K = -D(x)/N(x)`, and the breakaway point is where this `K` is stationary: `dK/dx = 0`.
- The usual trap: reading a locus as a function of time. **A locus is a map of positions, one for
  each gain.** Time enters only through the poles at the gain you choose.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start with Iqbal, Example 5.1.2: `G = 1/(s(s + 2))`. Its closed-loop poles are the roots of
`s² + 2s + K`. The open-loop poles are 0 and -2:

```scala mdoc:passthrough
lesson.show("G := 1/(s*(s+2))", "tfpoles(G, s)")
```

*Predict* the closed-loop poles as `K` goes from 0.5 to 3 in steps of a half. Where are they
real, and where do they meet? `tabulate` steps by 1, so the sweep writes `k/2` for the gain.

```scala mdoc:passthrough
lesson.show("tabulate(tfpoles(feedback(k/2*G, 1, s), s), k, 1, 6)")
```

At `K = 0.5` the two poles are still real. Each is on its way from its station towards -1. At
`K = 1` they meet at -1. From then on they are a complex pair: the real part stays at -1, and the
imaginary part grows. At `K = 2` they are `-1 ± i`, as in the book's table.

How do you see the whole locus at once? In the browser, one line draws it: `rlocus G s 0.1 100`,
with the gain running from 0.1 to 100. Leonardo's
[R7](https://lycogrypho.github.io/Leonardo/lessons/r7.html) shows the drawing words. The same
line draws it here:

```scala mdoc:passthrough
lesson.figure("CT - 07 - locus.svg", "rlocus G s 0.1 100")
```

Do the rules predict this shape? Let's check. The segment `[-2, 0]` has one pole to the right of
each of its points, so it is on the locus. To the left of -2 there are two, so that part is not.
The breakaway point is where `K = -x(x + 2)` is stationary. `solve` binds its answer, so we solve
in a fresh name, `x`, and unset it afterwards
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). We never solve in `s` or `k`,
because the rest of the page needs them free. The gain at that point is `-x(x + 2)`:

```scala mdoc:passthrough
lesson.show("solve(derive(-x*(x+2), x) = 0, x)", "-x*(x+2)", "unset x")
```

The branches break away at -1, with `K = 1`. This is the double pole of the sweep.

**Your turn.**

1. *By hand, then check.* For `G1 = 1/((s + 1)(s + 3))`, find the part of the real axis on the
   locus, the breakaway point and its gain. Say where the branches go after it. Then check the
   closed-loop poles for `K = 1, 2, 3`.
2. *With the tool.* For `G4 = 1/(s(s + 4))`, a sweep of whole gains shows where the two
   closed-loop poles stop being real. Find that gain, and confirm it with `dK/dx = 0`.
3. *Explain why.* Above `K = 1`, the closed-loop poles of `G = 1/(s(s + 2))` keep the real part
   -1, however large the gain. Why? What does it say about the stability of this loop?

Exercise 1 opens with the plant loaded as `G1`:

```scala mdoc:passthrough
lesson.prepare("G1 := 1/((s+1)*(s+3))")
```

Exercise 2 opens with `G4`:

```scala mdoc:passthrough
lesson.prepare("G4 := 1/(s*(s+4))")
```

Exercise 3 needs only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The locus holds `[-3, -1]`, and the branches break away at -2 with `K = 1`. After that
they run vertically up and down the line `Re s = -2`. Why that segment? Each point of `[-3, -1]`
has one pole to its right. The points left of -3 have two, and those right of -1 have none.
`K = -(x + 1)(x + 3)` is stationary at the midpoint -2, where it is 1. The sweep shows the double
pole at `K = 1`, and the real part fixed at -2 after it:

```scala mdoc:passthrough
lesson.show("tabulate(tfpoles(feedback(k*G1, 1, s), s), k, 1, 3)",
            "solve(derive(-(x+1)*(x+3), x) = 0, x)", "-(x+1)*(x+3)", "unset x")
```

**2.** The gain is `K = 4`, where the two poles meet at -2. The sweep shows two real poles up to
`K = 3`, the double pole at `K = 4` and a complex pair from `K = 5`. The check agrees:
`K = -x(x + 4)` is stationary at -2, where it is 4:

```scala mdoc:passthrough
lesson.show("tabulate(tfpoles(feedback(k*G4, 1, s), s), k, 1, 6)",
            "solve(derive(-x*(x+4), x) = 0, x)", "-x*(x+4)", "unset x")
```

**3.** The sum of the two poles never changes. The two poles of `s² + 2s + K` always add up to
-2, the negative of the coefficient of `s`, and `K` does not touch that coefficient. Once the
poles are a conjugate pair, they share one real part, which is half of -2. So the branches stay
on the line `Re s = -1`, in the left half-plane. The loop is stable at every positive gain. A
larger gain only makes it oscillate faster. At `K = 100`:

```scala mdoc:passthrough
lesson.show("k := 100", "tfpoles(feedback(k*G, 1, s), s)", "unset k")
```

</details>

## Reading a third-order locus

**Read:** Iqbal,
[section 5.1](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/05%3A_Control_System_Design_with_Root_Locus/5.01%3A_Control_System_Design_with_Root_Locus),
Example 5.1.4 and the part "Analytic RL Constraints", then
[section 5.2](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29/05%3A_Control_System_Design_with_Root_Locus/5.02%3A_Static_Controller_Design).
Study them before going on.

**Key idea.**

- The `n - m` branches that run to infinity follow straight *asymptotes*. Their angles are
  `(2q + 1)·180°/(n - m)`, `q = 0, 1, …`. They all leave one point of the real axis, the
  *centroid* `(sum of the poles - sum of the zeros)/(n - m)`.
- With `n - m ≥ 3`, some asymptotes point into the right half-plane, so the locus must cross the
  imaginary axis. The *crossing gain* is where `isStable` turns from `true` to `false`. There the
  closed loop has a pair of poles on the axis. By hand, put `s = jω` into `D(s) + K·N(s) = 0`,
  and set its real and imaginary parts to zero.
- A point `s` is on the locus when the angle of `G(s)` is 180°. The gain there is
  `K = 1/|G(s)|`: this is the magnitude condition.
- A pole pair `-σ ± jω_d` has the *damping ratio* `ζ = σ/|p|`. This is the cosine of its angle
  from the negative real axis. To choose `K` for a given `ζ`, find where the locus crosses that
  ray.
- The usual trap: not every root of `dK/dx = 0` is a breakaway point. Only the roots on a
  real-axis segment of the locus are.

**Worked example.** What changes with a third pole? Iqbal, Examples 5.1.4 and 5.2.2, take
`G3 = 1/(s(s + 1)(s + 2))`, with three poles and no zero.

```scala mdoc:passthrough
lesson.show("G3 := 1/(s*(s+1)*(s+2))", "tfpoles(G3, s)")
```

*Predict* the asymptotes and their centroid, which part of the real axis is on the locus, and
whether the loop goes unstable. Then draw the locus. The app takes the same line:

```scala mdoc:passthrough
lesson.figure("CT - 07 - third-order.svg", "rlocus G3 s 0.01 20")
```

There are three asymptotes, at 60°, 180° and 300°, from the centroid `(0 - 1 - 2)/3 = -1`. The
segment `[-1, 0]` is on the locus, and so is everything left of -2. The branches from 0 and -1
meet between them. `K = -x(x + 1)(x + 2)` is stationary at two points, and `solve` binds them as
`x_1` and `x_2`:

```scala mdoc:passthrough
lesson.show("solve(derive(-x*(x+1)*(x+2), x) = 0, x)", "-x_2*(x_2+1)*(x_2+2)", "unset x_1",
            "unset x_2")
```

Which of the two is the breakaway point? Only `x_2 = -1 + √3/3 ≈ -0.42` lies on `[-1, 0]`. So the
branches break away there, at the gain `2√3/9 ≈ 0.385`. The other root, about -1.58, is off the
locus. Note that Iqbal prints the breakaway point as -0.38. The root of the book's own equation,
`3σ² + 6σ + 2 = 0`, is -0.42.

Now the crossing. *Predict* the largest whole gain that keeps the loop stable:

```scala mdoc:passthrough
lesson.show("tabulate(isStable(feedback(k*G3, 1, s), s), k, 1, 10)", "k := 6",
            "tfpoles(feedback(k*G3, 1, s), s)", "unset k")
```

The loop is stable up to `K = 5`, and not at 6. At `K = 6` two poles sit on the axis at
`±1.41421i`, that is `±j√2`, and the third pole is at -3. So the loop oscillates at √2 rad/s. It
is stable for `0 < K < 6`, as in Example 5.2.2.

Last, let's choose a gain for a damping ratio. We go back to the second-order plant `G` of the
first cycle. *Predict* the gain that gives the pair the damping ratio `ζ = 1/2`. Above the
breakaway gain the pair stays on the line `Re s = -1`, so `σ = 1`. The ratio `ζ = 1/2` asks for
the modulus `|p| = σ/ζ = 2`. `K` is the product of the two poles, so `K = |p|² = 4`. Here are the
poles at that gain, and the modulus of the second one (`at` picks it out of the row):

```scala mdoc:passthrough
lesson.show("k := 4", "tfpoles(feedback(k*G, 1, s), s)",
            "abs(at(tfpoles(feedback(k*G, 1, s), s), 1, 2))", "unset k")
```

The pair is `-1 ± 1.73205i`, of modulus 2. So `ζ = 1/2`, and the pair lies on the ray at 60° from
the negative real axis. Leonardo has no command for the real part or the damping ratio of a pole,
so here we read `σ` off the printed pair. On a third-order locus the pair's real part moves with
the gain. There, Iqbal's Example 5.2.1 reads the gain for `ζ = 0.7` off the plot of the locus.

**Your turn.**

1. *By hand, then check.* For `M = 1/(s(s + 2)(s + 4))`, find the asymptotes and their
   centroid. Then find the gain at which the locus crosses the imaginary axis, and the frequency
   there, by putting `s = jω` into `s³ + 6s² + 8s + K = 0`. Check both with a sweep of
   `isStable` and the poles at that gain.
2. *With the tool.* For the same `M`, find the breakaway point and the gain there with `solve`.
   Say which root of `dK/dx = 0` lies on the locus, and check the double pole at that gain.
3. *Explain why.* The poles of `M`, `0, -2, -4`, are those of `G3` doubled. Its crossing
   frequency, `2√2`, is twice that of `G3`. By what factor does the crossing gain grow, and why?

Exercises 1 and 2 open with the plant loaded as `M`:

```scala mdoc:passthrough
lesson.prepare("M := 1/(s*(s+2)*(s+4))")
```

Exercise 3 needs only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The asymptotes leave the centroid `(0 - 2 - 4)/3 = -2` at 60°, 180° and 300°. The
crossing is at `K = 48`, at `ω = 2√2 ≈ 2.83` rad/s. With `s = jω`, the equation becomes
`(K - 6ω²) + j(8ω - ω³) = 0`. The imaginary part vanishes at `ω² = 8`, and then the real part
gives `K = 6·8 = 48`. The sweep is stable up to 47 and not at 48. At 48 two poles are at
`±2.82843i`, and the third is at -6:

```scala mdoc:passthrough
lesson.show("tabulate(isStable(feedback(k*M, 1, s), s), k, 45, 50)", "k := 48",
            "tfpoles(feedback(k*M, 1, s), s)", "unset k")
```

**2.** The branches break away at `-2 + 2√3/3 ≈ -0.845`, with `K = 16√3/9 ≈ 3.08`. The real-axis
locus of `M` is `[-2, 0]` and everything left of -4. `K = -x(x + 2)(x + 4)` is stationary at
`-2 ± 2√3/3`, and only `x_2` lies on `[-2, 0]`. The other root, about -3.15, lies between -4 and
-2, off the locus. At that gain two closed-loop poles coincide at -0.8453, and the third is at
-4.3094:

```scala mdoc:passthrough
lesson.show("solve(derive(-x*(x+2)*(x+4), x) = 0, x)", "-x_2*(x_2+2)*(x_2+4)", "unset x_1",
            "unset x_2", "k := 16*√3/9", "tfpoles(feedback(k*M, 1, s), s)", "unset k")
```

**3.** The crossing gain grows by 8, from 6 to 48: the cube of the factor 2. Why? The
characteristic polynomial of `M` is `s(s + 2)(s + 4) + K`. Writing `s = 2u` turns it into
`8·(u(u + 1)(u + 2) + K/8)`. This is the polynomial of `G3` in `u`, with the gain `K/8`. So `M`
with gain `K` has its poles where `G3` with gain `K/8` has them, each doubled. `G3` crosses at
`u = ±j√2` with `K/8 = 6`, so `M` crosses at `s = ±j2√2` with `K = 48`. The breakaway gains
scale the same way: `8·2√3/9 = 16√3/9`.

</details>

## Where the habit fails

Here is the habit. A loop is stable at every gain, and then the plant gains one more part, such as
a sensor or an actuator lag. That part is itself stable, so the loop should stay stable. Does it?
The plant `P2 = 1/((s + 1)(s + 2))` has two poles, vertical asymptotes and no crossing. Add a
pole at -3: `P = 1/((s + 1)(s + 2)(s + 3))`. Every pole of `P` is stable. *Predict* which of the
two loops survives the gains 55 to 65.

```scala mdoc:passthrough
lesson.show("P2 := 1/((s+1)*(s+2))", "tabulate(isStable(feedback(k*P2, 1, s), s), k, 55, 65)",
            "P := 1/((s+1)*(s+2)*(s+3))", "tabulate(isStable(feedback(k*P, 1, s), s), k, 55, 65)",
            "k := 60", "tfpoles(feedback(k*P, 1, s), s)", "unset k")
```

The two-pole loop is stable at every gain swept. The three-pole loop is stable up to 59 and not
at 60. At 60 two poles sit on the imaginary axis at `±3.31662i`, that is `±j√11`. What changed?
The third pole changed the number of asymptotes from two, both vertical, to three. Two of them
leave the centroid -2 at ±60°, and those two must cross the axis. Here are the two loci together,
as two layers joined by ` ; `. The app draws them the same way:

```scala mdoc:passthrough
lesson.figure("CT - 07 - third-pole.svg", "rlocus P2 s 0.1 100 ; rlocus P s 0.1 100")
```

**A gain chosen on a model that leaves out a lag is only as safe as the model.** So draw the locus
of the whole loop, sensor and actuator included.

## Recall

Close this page and write down, without looking:

1. what the root locus is, and where its branches start and end;
2. the rules for the real axis, the asymptotes and the breakaway points;
3. how to find the gain where the locus crosses the imaginary axis, and the gain for a given
   damping ratio.

<details markdown="1">
<summary>Compare with</summary>

1. The root locus shows the closed-loop poles of `K·G` under unity negative feedback as `K` grows
   from 0. They are the roots of `D(s) + K·N(s)`. The branches start at the open-loop poles. `m`
   branches end at the zeros, and `n - m` go to infinity.
2. A real point is on the locus when an odd number of real poles and zeros lie to its right.
   The asymptotes leave the centroid `(Σ poles - Σ zeros)/(n - m)` at the angles
   `(2q + 1)·180°/(n - m)`. The breakaway points are the roots of `dK/dx = 0`, with
   `K = -D(x)/N(x)`, that lie on the real-axis locus.
3. The crossing gain is where `isStable` turns `false`, with two poles on the axis. By hand, put
   `s = jω` into the characteristic equation. For a damping ratio `ζ`, find where the locus
   meets the ray at the angle `arccos ζ` from the negative real axis. The pair `-σ ± jω_d` has
   `ζ = σ/|p|`. On a second-order locus, where `σ` is fixed, `|p| = σ/ζ` gives the gain.

</details>

## Mixed practice

1. For `G5 = 1/(s(s + 3))`, find the gain that gives the damping ratio 1/2, and the closed-loop
   poles there.
2. For `G1 = 1/((s + 1)(s + 3))` of the first cycle, find the gain that puts the closed-loop
   poles on the rays at 45° from the negative real axis, `ζ = 1/√2`.
3. From [CA 03E](../../ca/03e/): the breakaway point of `1/(s(s + 6))` is where
   `K = -x(x + 6)` is largest on `[-6, 0]`. Find it and the gain there.
4. For `P = 1/((s + 1)(s + 2)(s + 3))` of "Where the habit fails", find where the branches leave
   the real axis, and at which gain.

Exercise 1 opens with the plant loaded as `G5`, beside `G1` and `P` from above:

```scala mdoc:passthrough
lesson.prepare("G5 := 1/(s*(s+3))")
```

Work them on paper first, then in the REPL.

<details markdown="1">
<summary>Solutions</summary>

**1.** The gain is `K = 9`, with the poles `-1.5 ± 2.59808i`. Above the breakaway point the pair
stays on the line `Re s = -1.5`, half the sum of the poles 0 and -3. With `ζ = 1/2`, its modulus
is `1.5/(1/2) = 3`. `K` is the product of the two poles, so `K = |p|² = 9`:

```scala mdoc:passthrough
lesson.show("k := 9", "tfpoles(feedback(k*G5, 1, s), s)",
            "abs(at(tfpoles(feedback(k*G5, 1, s), s), 1, 2))", "unset k")
```

**2.** The gain is `K = 5`, with the poles `-2 ± 2i`. The pair stays on `Re s = -2`. At 45° its
imaginary part is 2 as well. `K + 3` is the product of the poles, so `K + 3 = 2² + 2² = 8`:

```scala mdoc:passthrough
lesson.show("k := 5", "tfpoles(feedback(k*G1, 1, s), s)", "unset k")
```

**3.** The breakaway point is -3, with `K = 9`. The derivative `-2x - 6` vanishes at -3, and the
ends of `[-6, 0]` give 0:

```scala mdoc:passthrough
lesson.show("solve(derive(-x*(x+6), x) = 0, x)", "-x*(x+6)", "unset x")
```

**4.** The branches leave the real axis at `-2 + √3/3 ≈ -1.42`, with `K = 2√3/9 ≈ 0.385`. The
real-axis locus is `[-2, -1]` and everything left of -3. So of the two roots of `dK/dx = 0`, only
`x_2` counts. The other, about -2.58, lies between -3 and -2, off the locus:

```scala mdoc:passthrough
lesson.show("solve(derive(-(x+1)*(x+2)*(x+3), x) = 0, x)", "-(x_2+1)*(x_2+2)*(x_2+3)",
            "unset x_1", "unset x_2")
```

Why is this the same gain as for `G3`? `P` is `G3` moved one unit to the left. Moving the poles
moves the locus with them, and the gain at each point of the locus stays the same. Only the
imaginary axis stays where it was. That is why `P` crosses it at 60 and `G3` at 6.

</details>

## More practice

Iqbal has no exercises. Instead, rework its examples with this lesson's commands. Example 5.1.1,
`1/(s + 1)`, has a single branch. In Example 5.1.3, `K(s + 3)/(s(s + 2))`, a zero bends the locus
into a circle. For 5.1.3, draw the locus with `rlocus` in the app. Then find its two break points
from `K = -x(x + 2)/(x + 3)`. The book gives -1.27 and -4.73.

## Next

This lesson chose one gain on a locus that the plant fixes. Iqbal's sections 5.3 to 5.5 go
further: they reshape the locus itself, by adding a compensator's pole and zero. CT 08 designs the
same compensators from the loop's frequency response. It reads stability from gain and phase
margins instead of from the poles.

## Sources and licence

This lesson adapts Kamran Iqbal, *Introduction to Control Systems* (University of Arkansas at
Little Rock; LibreTexts edition,
[eng.libretexts.org](https://eng.libretexts.org/Bookshelves/Industrial_and_Systems_Engineering/Introduction_to_Control_Systems_%28Iqbal%29)),
shared under [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/), and is
shared under the same licence. The worked examples take their plants and numbers from Iqbal:
Examples 5.1.2, 5.1.4 and 5.2.2. Roberge, *Operational Amplifiers: Theory and Practice*
(MIT, CC BY-NC-SA 4.0) is cited as an alternative reading. **Changes:** the book's Octave code is
replaced by Leonardo. The breakaway point of Example 5.1.4 is given as -0.42, the root of the
book's own equation. The prose is this course's own, and no passage of the book is reproduced.
The warm-up, the exercises, the mixed practice and the solutions are the course's own. The comic
is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
