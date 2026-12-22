---
title: "CT 12A - Optimal control and estimation: LQR and the Kalman gain"
permalink: /ct/12a/
nav_order: 12
parent: "CT - Control Theory"
grand_parent: "Signals and Control"
---

# CT 12A - Optimal control and estimation: LQR and the Kalman gain

**Goal:** after this lesson you can design a discrete state feedback by pricing state error
against input, read the Riccati solution and the closed-loop poles it gives, and compute the
steady Kalman gain of the dual estimation problem and read what its covariance says.

**Before you start**

- **Prerequisites:** [CT 09A](../09a/), for sampled models, `dlsim` and the unit circle. You also
  need CT 10 (state space) and CT 11 (state feedback and pole placement). From linear algebra you
  need [LA 06B](../../la/06b/) for complex eigenvalues, [LA 08B](../../la/08b/) for positive
  definite matrices and [LA 10](../../la/10/) for the Lyapunov equation. Last, you need variance
  and the normal distribution, from course FP or SI.
- **Study first:** nothing. This lesson stands on its own. Each cycle opens with its problem,
  stated in a few sentences.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  twenty-five minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`dlqr`, `dare`, `dlyap` and `kalmanGain`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#control-systems),
which are new in this lesson. You met `stateSpace` and `dlsim`, on the same row, in
[CT 09A](../09a/).
[Tuple binding](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment),
`K, P := dlqr(...)`, names both parts of an answer. From LA you know
[`eigen`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#decompositions--result-is-a-1n-row-use-atresult-1-k-to-index)
and [`chol`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#cholesky-factor--a-single-matrix-not-a-row).
The lesson also uses [`eye`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#constructors) and
[`zeros`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#constructors),
[`transpose` and `inv`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations),
[`at`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indexing-decomposition-results) to
pick an entry, and [`abs`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#scalar-functions-over-matrices-element-wise)
entry by entry.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. A sampled first-order loop has its closed-loop pole at `z = -0.6`. Is it stable, and what do
   its samples do after a disturbance? ([CT 09A](../09a/))
2. Is `S = [[2, 1], [1, 2]]` positive definite? Compute `xᵀSx` for `x = (1, -1)`.
   ([LA 08B](../../la/08b/))
3. What are the eigenvalues of `[[0.9, 0.1], [0, 0.5]]`, and do its powers tend to the zero
   matrix? ([LA 07A](../../la/07a/))

<details markdown="1">
<summary>Answers</summary>

1. It is stable, because `|-0.6| < 1`. The samples change sign at every step and shrink by the
   factor 0.6.
2. Yes. Its eigenvalues are 1 and 3, and both are positive. For `x = (1, -1)`,
   `xᵀSx = 2 - 1 - 1 + 2 = 2`.
3. The eigenvalues are 0.9 and 0.5, read on the diagonal of a triangular matrix. Both have
   modulus below 1, so the powers tend to the zero matrix. They get there at the pace of the
   larger one, 0.9.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Pole placement, in CT 11, moves the closed-loop poles wherever you ask. But where should you ask?
Pole placement does not say. The *linear-quadratic regulator* (LQR) asks a different question.
You state what an error in the state costs and what an input costs. The regulator then returns
the state feedback with the smallest total cost over the whole run. The answer comes from one
matrix equation, the discrete algebraic *Riccati equation*.

The same equation, turned around, answers a problem that state feedback leaves open. The law
needs the whole state, but a sensor gives only part of it, and with noise. The *Kalman gain* says
how far to trust each new measurement against the model's own prediction.

Think of a driver hired to bring a car back to the middle of its lane. The driver's pay is docked
by a price list: so much for every bit of distance from the middle, at every moment, and so much
for every turn of the wheel. When a turn costs as much as a bit of drift, the driver eases back
gently and accepts some drift. When turning is nearly free, the driver swings the wheel at once,
and the passengers hold on. Past a point, though, the car gets back hardly any sooner.

Nothing else about the driver changes: the price list alone sets the style. The driver is the
regulator, the distance from the middle is the state error, the turn of the wheel is the input,
and the price list is the cost. The Kalman gain strikes the same bargain on the navigator's side,
where the prices are the noises. It weighs how far the model can go wrong between two readings
against how blurred each reading is.

![Two panels. Left: a smiling stick-figure driver turns a big steering wheel gently under a price list that says drifting costs 1 coin and turning costs 1 coin; she says: Turning costs as much as drifting. I'll ease back. Right: under a price list that says turning is almost free, the driver spins the wheel hard, with motion lines, and a smiling passenger holds on to his hat; she says: Turning is almost free? Then hold on! The caption says that LQR hands the controller a price list, so much for each bit of error and so much for each push; that a cheap input is spent freely, with big early moves, for a return barely quicker; and that the Kalman gain strikes the same bargain between trusting the model and trusting the sensor.](CT%20-%2012A%20-%20Comic.svg)

The lesson has two cycles. The first is the linear-quadratic regulator: its cost, its law, the
Riccati solution and the weights. The second is the steady Kalman gain: the noise model, the
gain, its covariance and the duality with the regulator. Then "Where the habit fails" makes the
input cheaper and cheaper.

## The linear-quadratic regulator

**The problem.** A cart on a level track has its acceleration set by a computer every 0.1 s. It
starts 1 m from its target, at rest. A state feedback `u = -K·x`, from its position and velocity,
will bring it back. But CT 11 leaves the choice of `K` to us. Which gain should we choose? We want
the one that brings the cart back at the least total cost, where the cost charges every bit of
distance, speed and push along the way.

**Key idea.**

- The model is `x[k+1] = A·x[k] + B·u[k]`, and the cost is
  `J = Σ (x[k]ᵀ·Q·x[k] + u[k]ᵀ·R·u[k])` over `k = 0, 1, 2, ...`. The matrix `Q` prices the
  state, and it is symmetric and positive semidefinite. The matrix `R` prices the input, and it is
  symmetric and positive definite ([LA 08B](../../la/08b/)).
- The best law is a state feedback `u = -K·x`, with the same gain at every step.
  [`dlqr(A, B, Q, R)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#control-systems)
  answers the row `[[K, P]]`.
- `P` is the stabilising solution of the discrete algebraic Riccati equation
  `P = AᵀPA - AᵀPB(R + BᵀPB)⁻¹BᵀPA + Q`. The command `dare(A, B, Q, R)` solves this equation
  alone. The gain follows from `P`: `K = (R + BᵀPB)⁻¹BᵀPA`. The least cost from a state `x0` is
  `x0ᵀ·P·x0`.
- Every eigenvalue of `A - B·K` lies strictly inside the unit circle. Leonardo proves it before
  answering, and it declines when no gain can stabilise the plant.
- Only the ratio of `Q` to `R` shapes the gain. A dearer state, or a cheaper input, buys larger
  inputs and moves poles towards 0. It does not move every pole, as "Where the habit fails" shows.
- The usual trap is taking `P` for the gain. `P` prices the states, and `K` acts on them.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

The plant is the cart behind a zero-order hold, with `T = 0.1` s, as in CT 09A. The state is the
position and the velocity, and the input is the acceleration. `Bd` is `(T²/2, T)`. The sign `:=`
names each matrix ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). `Q = I` charges
position and velocity alike, and `R = 1` charges the input as much. *Predict* the sign of each
entry of `K`.

```scala mdoc:passthrough
lesson.show("Ad := [[1, 1/10], [0, 1]]", "Bd := [[1/200], [1/10]]", "C := [[1, 0]]", "D := [[0]]",
            "Q := eye(2)", "R := [[1]]", "K, P := dlqr(Ad, Bd, Q, R)", "dare(Ad, Bd, Q, R)")
```

The law is `u = -0.91707·position - 1.6356·velocity`. Both entries of `K` are positive, so the
push points back towards the target and against the motion. `dare` answers the same `P`.

Why does the note say that the entries are decimal approximations? A Riccati solution is
irrational in general, so the decimals are all there is to print. The first exercise below finds
`2 + √5` in the simplest case. From `x0 = (1, 0)`, the least cost `x0ᵀ·P·x0` is the top-left
entry of `P`, `17.83493`. The gain follows from `P` by the formula of the key idea:

```scala mdoc:passthrough
lesson.show("inv(R + transpose(Bd)*P*Bd)*transpose(Bd)*P*Ad")
```

Now let's look at the closed loop. *Predict* whether its poles are real, and how far the cart gets
in one second.

```scala mdoc:passthrough
lesson.show("Ac := Ad - Bd*K", "eigen(Ac)", "abs(eigen(Ac))",
            "dlsim(stateSpace(Ac, Bd, C, D), zeros(1, 11), [[1], [0]])",
            "dlsim(stateSpace(Ac, Bd, -K, D), zeros(1, 11), [[1], [0]])")
```

The poles are the complex pair `0.91593 ± 0.04585i`. Their modulus is `0.91707`, inside the unit
circle. `dlsim` runs the loop from `x0 = (1, 0)` over eleven samples, from `t = 0` to `t = 1` s,
with no outside input. With `C` as the output matrix, it shows the position. With `-K`, it shows
the input `u = -K·x`.

In one second the cart covers about 28 cm of its metre. The push starts at `-0.91707` and fades
as the cart picks up speed. At the last sample it turns positive: the loop has begun to brake.

What changes when the input costs less, or more? Make it a hundred times cheaper, then a hundred
times dearer. *Predict* which gain is larger, and which poles lie nearer the unit circle.

```scala mdoc:passthrough
lesson.show("K2, P2 := dlqr(Ad, Bd, Q, [[1/100]])", "eigen(Ad - Bd*K2)",
            "K3, P3 := dlqr(Ad, Bd, Q, [[100]])", "abs(eigen(Ad - Bd*K3))")
```

The cheap input buys a gain about six times `K` on the position, and two real poles, `0.38414`
and `0.9043`. The dear input gives a gain about a tenth of `K` on the position. Its poles are a
complex pair of modulus `0.97735`, nearer the circle, so the return is slower. Notice that the
cheap design moved one pole a long way and the other hardly at all. "Where the habit fails" comes
back to it.

**Your turn.**

1. *By hand, then check.* Take the scalar plant `x[k+1] = 2·x[k] + u[k]`, with `Q = R = 1`. For
   scalars `a`, `b`, `q`, `r` the Riccati equation reads `p = a²p - a²b²p²/(r + b²p) + q`, and
   the gain is `k = abp/(r + b²p)`. Find `p`, `k` and the closed-loop pole `a - bk`. Is the plant
   stable on its own?
2. *With the tool.* What does any gain cost? A gain `G` that stabilises the plant runs
   `x[k] = (A - B·G)ᵏ·x0`. Its cost from `x0` is `x0ᵀ·X·x0`, where `X` solves
   `(A - BG)ᵀX(A - BG) - X + Q + GᵀRG = 0`, and
   `dlyap(transpose(Ad - Bd*G), Q + transpose(G)*R*G)` solves it. Under the first price list,
   `Q = I` and `R = 1`, find the cost from `x0 = (1, 0)` of `K`, `K2` and `K3`. Which is
   cheapest?
3. *Explain why.* Multiply both `Q` and `R` by 10. What happens to `K`, and to `P`?

The link below opens the REPL with `x0` defined. `Ad`, `Bd`, `Q`, `R`, `K`, `K2` and `K3` come
from the worked example:

```scala mdoc:passthrough
lesson.prepare("x0 := [[1], [0]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `p = 2 + √5 ≈ 4.23607` and `k = (1 + √5)/2 ≈ 1.61803`, the golden ratio. The closed-loop
pole is `(3 - √5)/2 ≈ 0.38197`. With `a = 2` and `b = q = r = 1` the equation is
`p = 4p - 4p²/(1 + p) + 1`. Multiplied by `1 + p`, it becomes `p² - 4p - 1 = 0`. Its roots are
`2 ± √5`. The stabilising one is the positive root, since a cost cannot be negative. Then
`k = 2p/(1 + p)`. The plant alone, with its pole at 2, is unstable. The feedback brings the pole
inside the circle.

```scala mdoc:passthrough
lesson.show("dlqr([[2]], [[1]], [[1]], [[1]])", "2 + √5", "(1 + √5)/2", "2 - (1 + √5)/2")
```

**2.** `K` costs `17.83493`, `K2` costs `51.55695` and `K3` costs `35.52781`. `K` is the
cheapest, as it must be under the price list it was designed for. For `K`, the matrix `X` is `P`
itself. `K2` pays for inputs that `R = 1` prices high, and `K3` pays for a long drift.

Why does the equation hold? The cost sums `x0ᵀ·((A - BG)ᵀ)ᵏ·W·(A - BG)ᵏ·x0`, with
`W = Q + GᵀRG`. That sum `X` satisfies `(A - BG)ᵀX(A - BG) = X - W`. This is the discrete form of
the Lyapunov equation of [LA 10](../../la/10/).

```scala mdoc:passthrough
lesson.show("dlyap(transpose(Ac), Q + transpose(K)*R*K)", "transpose(x0)*P*x0",
            "X2 := dlyap(transpose(Ad - Bd*K2), Q + transpose(K2)*R*K2)", "transpose(x0)*X2*x0",
            "X3 := dlyap(transpose(Ad - Bd*K3), Q + transpose(K3)*R*K3)", "transpose(x0)*X3*x0")
```

**3.** `K` stays the same and `P` becomes ten times larger. Every run now costs ten times as
much, so the cheapest run is still the same one, made by the same gain. `P` measures cost, so it
scales with it. Only the ratio of `Q` to `R` shapes the design.

```scala mdoc:passthrough
lesson.show("dlqr(Ad, Bd, 10*Q, 10*R)")
```

</details>

## The steady Kalman gain

**The problem.** The law `u = -K·x` needs the velocity. But the cart carries only a position
sensor, and a noisy one. The model is not perfect either: the track has bumps it does not know
about. An *estimator* keeps a guess `x̂` of the state. It predicts with the model, then corrects
the guess with each measurement: `x̂ ← x̂ + M·(y - C·x̂)`. Which `M` should it use? We want the one
that makes the error of the guess as small as it can be, on average, once the estimator has
settled.

**Key idea.**

- The noise model is `x[k+1] = A·x[k] + B·u[k] + w[k]` and `y[k] = C·x[k] + v[k]`. The process
  noise `w` and the measurement noise `v` have mean zero and covariances `Qw` and `Rv`. They are
  independent of each other and fresh at every step.
- The update `x̂ = x̂⁻ + M·(y - C·x̂⁻)` corrects the prediction `x̂⁻` by the *innovation*
  `y - C·x̂⁻`. The innovation is what the sensor says that the prediction did not expect.
  [`kalmanGain(A, C, Qw, Rv)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#control-systems)
  answers the row `[[M, P]]`. `M` is the steady gain. `P` is the *a priori* covariance: the
  covariance of the prediction's error just before a measurement.
- How do you read `P`? Its diagonal holds the variance of each component's error. The square
  root of a variance is a standard deviation, in the state's own units. An off-diagonal entry says
  how two errors move together. After the update the covariance is `(I - M·C)·P`, which is
  smaller.
- *Duality.* `P` is `dare(Aᵀ, Cᵀ, Qw, Rv)`. This is the regulator's equation, with `Aᵀ` for `A`,
  `Cᵀ` for `B`, `Qw` for `Q` and `Rv` for `R`. Then `M = P·Cᵀ·(C·P·Cᵀ + Rv)⁻¹`. With one position
  sensor, the first entry of `M` is `P₁₁/(P₁₁ + Rv)`: the prediction's variance over the total.
- The trade-off mirrors the regulator's. A noisy sensor, with a large `Rv`, gives a small `M`:
  trust the model. A poor model, with a large `Qw`, gives a large `M`: trust the sensor.
- The usual trap is reading `P` as the error after the measurement. `kalmanGain` answers the a
  priori covariance. The a posteriori one is `(I - M·C)·P`.

**Worked example.** Suppose that at each step the bumps add noise of variance 0.01 to the
position and to the velocity, independently. The sensor reads the position with noise of variance
0.1. So `Qw = I/100` and `Rv = 1/10`. *Predict* whether the prediction, just before a
measurement, knows the position better or worse than the sensor alone.

```scala mdoc:passthrough
lesson.show("M, Pk := kalmanGain(Ad, C, eye(2)/100, [[1/10]])", "√(at(Pk, 1, 1))", "√(1/10)",
            "(eye(2) - M*C)*Pk", "√(at((eye(2) - M*C)*Pk, 1, 1))")
```

Before a measurement, the position error has the standard deviation `0.22274` m. That is below
the sensor's `√10/10 ≈ 0.316` m. Does that surprise you? The model is fed by all the past
measurements, so it knows the position better than any single reading. The gain still takes a
third of each innovation, `0.33162`, and the update lowers the deviation to `0.1821` m.

No sensor reads the velocity, yet it is estimated too. The second entry of `M` corrects it from
the position's innovation. This works because the two errors move together, as the off-diagonal
entry `0.03868` of `Pk` says.

Now let's check the duality. *Predict* what `dare` answers on the transposed problem.

```scala mdoc:passthrough
lesson.show("dare(transpose(Ad), transpose(C), eye(2)/100, [[1/10]])",
            "Pk*transpose(C)*inv(C*Pk*transpose(C) + [[1/10]])")
```

We gave the regulator's equation `Adᵀ` and `Cᵀ`, with the noise covariances as weights, and it
gives `Pk`. The formula of the key idea then gives `M` back from it. One solver serves both
problems.

Last, let's try a sensor a hundred times better, then one a hundred times worse. The answers are
not bound to names here, so each is the row `[[M, P]]` written out in full. *Predict* the first
entry of `M` in each.

```scala mdoc:passthrough
lesson.show("kalmanGain(Ad, C, eye(2)/100, [[1/1000]])", "kalmanGain(Ad, C, eye(2)/100, [[10]])")
```

With the good sensor, the gain takes `0.924` of each innovation, and the position variance before
a measurement falls to `0.01216`. With the poor one, it takes `0.08203`, and the variance rises to
`0.89361`. The filter leans on whichever source is the more reliable.

**Your turn.**

1. *By hand, then check.* Take the scalar model `x[k+1] = x[k]/2 + w[k]`, `y[k] = x[k] + v[k]`,
   with `Qw = Rv = 1`. For scalars the dual equation reads
   `p = a²p - a²c²p²/(rv + c²p) + qw`, and the gain is `m = cp/(c²p + rv)`. Find `p` and `m`.
2. *With the tool.* The bumps get worse: `Qw = I/10`, ten times the worked example's, with the
   same sensor. Find `M`, the a priori covariance, and the standard deviation of the position
   error before a measurement. Which way did the gain move, and why?
3. *Explain why.* `kalmanGain` answers `M` and `P` before a single measurement has been taken.
   How can it? And what does the estimate itself need that they do not?

The link below opens the REPL with `Qw` defined:

```scala mdoc:passthrough
lesson.prepare("Qw := eye(2)/10")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `p = (1 + √65)/8 ≈ 1.13278` and `m = p/(p + 1) ≈ 0.53113`. With `a = 1/2` and
`c = qw = rv = 1` the equation is `p = p/4 - (p²/4)/(1 + p) + 1`. Multiplied by `4(1 + p)`, it
becomes `4p² - p - 4 = 0`. Its positive root is `(1 + √65)/8`.

```scala mdoc:passthrough
lesson.show("kalmanGain([[1/2]], [[1]], [[1]], [[1]])", "(1 + √65)/8")
```

**2.** `M` is about `(0.653, 0.589)`, about twice the worked example's. The position's standard
deviation before a measurement is about `0.434` m, worse than the sensor's `0.316`. The model now
drifts more between readings, so its prediction is worth less. The filter therefore takes more of
each innovation.

```scala mdoc:passthrough
lesson.show("Mw, Pw := kalmanGain(Ad, C, Qw, [[1/10]])", "√(at(Pw, 1, 1))")
```

**3.** It can, because the covariance obeys its own recursion, which involves only `A`, `C`, `Qw`
and `Rv`. That recursion says how fast errors grow between readings and how much each reading
removes. The measurements never enter it, so the steady `M` and `P` can be computed at the design
stage. The estimate `x̂` is another matter. It is built from the measurements themselves, one
update at a time.

</details>

## Where the habit fails

The habit says: a cheaper input makes the loop faster, so to go faster, make the input cheaper.
Let's test it. Take `R = 1/10000`, a hundred times cheaper than the price that gave `K2`.
*Predict* the first push and the position at 1 s, against `K2`'s.

```scala mdoc:passthrough
lesson.show("K4, P4 := dlqr(Ad, Bd, Q, [[1/10000]])", "eigen(Ad - Bd*K4)",
            "dlsim(stateSpace(Ad - Bd*K2, Bd, C, D), zeros(1, 11), [[1], [0]])",
            "dlsim(stateSpace(Ad - Bd*K2, Bd, -K2, D), zeros(1, 11), [[1], [0]])",
            "dlsim(stateSpace(Ad - Bd*K4, Bd, C, D), zeros(1, 11), [[1], [0]])",
            "dlsim(stateSpace(Ad - Bd*K4, Bd, -K4, D), zeros(1, 11), [[1], [0]])", "exp(-1/10)")
```

The first push grows from `-0.91707` with `R = 1` to `-5.89385` with `R = 1/100`, and to
`-9.43064` with `R = 1/10000`. The position at 1 s goes from `0.71905` to `0.41225`, and then
only to `0.3873`. One pole has gone almost to 0: it is `0.00983`. So the first push sets the
velocity in a single step. The other pole has stayed at `0.90476`, close to
`e^(-1/10) = 0.90484`.

Why does the second pole not move? The reason is in `Q`, which charges velocity as much as
position. Rushing back means moving fast, and speed is charged too. So once pushing is nearly
free, the cheapest way back is to move at about the speed of the remaining distance, `v ≈ -x`.
That is roughly a return with a time constant of 1 s, whose sampled pole would be `e^(-T)`.

**Past a point, then, a cheaper input does not make the loop faster: `Q` sets the pace, and `R`
only decides how hard the actuator pushes to get there.** A real actuator has a limit. A design
that asks for a push of 9.4 m/s² at the first sample may not get it. The loop that runs is then
not the loop that was designed.

## Recall

Close this page and write down, without looking:

1. the cost the regulator minimises, the law it gives, what `dlqr` answers and what `P` means;
2. how the weights shape the design, and what a cheaper input buys and costs;
3. the noise model of the Kalman gain, what `kalmanGain` answers, and how it is the regulator's
   problem turned around.

<details markdown="1">
<summary>Compare with</summary>

1. The cost is `J = Σ (xᵀQx + uᵀRu)` over the whole run, with `Q` positive semidefinite and `R`
   positive definite. The best law is `u = -K·x`, one gain for every step. `dlqr(A, B, Q, R)`
   answers `[[K, P]]`. `P` is the stabilising solution of the Riccati equation (`dare`),
   `K = (R + BᵀPB)⁻¹BᵀPA`, and `x0ᵀPx0` is the least cost from `x0`. `A - BK` is stable.
2. Only the ratio of `Q` to `R` matters. A cheaper input gives larger gains and larger pushes,
   and it moves poles towards 0. It does not move all of them. The pace is set by what `Q`
   charges, and past a point the extra push buys almost nothing.
3. The noise model is `x[k+1] = Ax + Bu + w`, `y = Cx + v`, with independent noises of
   covariances `Qw` and `Rv`. `kalmanGain(A, C, Qw, Rv)` answers `[[M, P]]`: the steady update
   gain and the a priori covariance. `P` is `dare(Aᵀ, Cᵀ, Qw, Rv)` and `M = PCᵀ(CPCᵀ + Rv)⁻¹`. A
   noisy sensor lowers `M`, and a poor model raises it.

</details>

## Mixed practice

1. From [CT 09A](../09a/): the scalar plant `x[k+1] = 2·x[k] + u[k]` of the first exercise is
   unstable on its own. Name its LQR gain for `Q = R = 1` as `Ks`. Run the regulated loop from
   `x = 1` over five samples with `dlsim`, and read the ratio between samples.
2. From [LA 08B](../../la/08b/): is the `P` of the worked example positive definite? Test it in
   two ways, and say why it has to be.
3. `dlqr([[2]], [[0]], [[1]], [[1]])` declines. Why can no gain help?
4. Give the cart a velocity sensor instead, `Cv = [[0, 1]]`. Then
   `kalmanGain(Ad, Cv, eye(2)/100, [[1/10]])` declines. Why? The message is written for the
   regulator: how does it apply here?
5. Give the cart a velocity sensor as well, as noisy as the position sensor: `C = I` and
   `Rv = I/10`, with the worked example's `Qw = I/100`. By how much does each variance before a
   measurement fall, and which falls more?

The link below opens the REPL with `Cv` defined:

```scala mdoc:passthrough
lesson.prepare("Cv := [[0, 1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The samples are `1, 0.38197, 0.1459, ...`, a geometric sequence of ratio
`(3 - √5)/2 ≈ 0.38197`. That ratio is the closed-loop pole `2 - Ks` of the first exercise. The
pole lies inside the unit circle, so the samples fall towards 0.

```scala mdoc:passthrough
lesson.show("Ks, Ps := dlqr([[2]], [[1]], [[1]], [[1]])",
            "dlsim(stateSpace([[2]] - [[1]]*Ks, [[1]], [[1]], [[0]]), zeros(1, 5), [[1]])")
```

**2.** Yes. Its eigenvalues, `7.83326` and `27.85826`, are positive. `chol` also finds its
Cholesky factor, and `chol` would refuse a matrix that is not positive definite. Why must `P` be
positive definite? `x0ᵀPx0` is the least cost from `x0`. With `Q = I`, the very first term of any
run already charges `x0ᵀx0 > 0` for every `x0 ≠ 0`.

```scala mdoc:passthrough
lesson.show("eigen(P)", "chol(P)")
```

**3.** With `b = 0` the input never reaches the state. The plant's pole 2 lies outside the unit
circle. So whatever the gain, the closed loop is the plant itself, and it is unstable. No
stabilising solution exists, and Leonardo says so rather than answer with one
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)).

```scala mdoc:passthrough
lesson.show("dlqr([[2]], [[0]], [[1]], [[1]])")
```

**4.** The velocity readings say nothing about where the cart is. Two carts a metre apart with
the same velocity give the same readings. The process noise keeps moving the position, and no
measurement pulls its error back. So the error's variance grows without end and has no steady
value.

By duality, `kalmanGain` solves the regulator's equation for `Adᵀ` and `Cvᵀ`. In the message,
then, `A` stands for `Adᵀ` and `B` for `Cvᵀ`, and the first reason it lists is the one that
holds. That pair is not stabilisable, and this is the same fact seen from the regulator's side.
The sensor `Cv` cannot see a motion of `Ad` that does not die out: here the position, whose pole
is 1.

```scala mdoc:passthrough
lesson.show("kalmanGain(Ad, Cv, eye(2)/100, [[1/10]])")
```

**5.** The position's variance falls from `0.04962` to `0.03859`, and the velocity's from
`0.13827` to `0.03675`. The velocity gains far more. Before, it was known only through the
position readings and the model. `M` is now a 2×2 matrix, with one column per sensor.

```scala mdoc:passthrough
lesson.show("Mb, Pb := kalmanGain(Ad, eye(2), eye(2)/100, eye(2)/10)")
```

</details>

## More practice

The course has no book for this lesson, so here are exercises of its own. Sample the cart with
`T = 0.05` and `T = 0.2`, where `Bd = (T²/2, T)`. Repeat the sweep of `R` from 100 to `1/10000`:
the gains, the closed-loop poles, the first push and the position at 1 s. Then weight the velocity
by `1/10`, 1 and 10 at a fixed `R`, and say how the slow pole moves.

For the estimator, compute the steady gain for `Rv` from `1/1000` to 10, and check
`M₁ = P₁₁/(P₁₁ + Rv)` in each case. Then put all the process noise on the velocity,
`Qw = [[0, 0], [0, 1/50]]`, and compare the gain with the worked example's.

## Next

This lesson gave the two steady gains, `K` and `M`, and CT 12B puts them to work. It runs the
Kalman filter step by step on simulated measurements. You will see each update and each
prediction, the estimate closing on the true state, and the covariance settling on the steady
`P` that this lesson computed in one call. Then CT 12B puts the estimator in the loop: the
regulator's law becomes `u = -K·x̂`, fed with the estimate.

## Sources and licence

This lesson adapts no book. Its text, its examples and its exercises are the course's own. The
comic is the course's own too, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
