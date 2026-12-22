---
title: "CA 03E - Extreme values and optimisation"
permalink: /ca/03e/
nav_order: 12
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 03E - Extreme values and optimisation

**Goal:** find and classify the extreme values of a function, global ones on an interval
included, and solve applied optimisation problems.

**Before you start**

- **Prerequisites:** [CA 03C](../03c/) (Taylor polynomials), [CA 02E](../02e/) (higher
  derivatives), and [CA 01B](../01b/) (limits at infinity, continuity, `solve` on an
  inequality).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 3.5, Optimisation](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_optimise.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [3.1, Extreme Values](https://opentext.uleth.ca/apex-calculus/sec_extreme_values.html),
  [3.4, Concavity and the Second Derivative](https://opentext.uleth.ca/apex-calculus/sec_concavity.html)
  for the second derivative test, and
  [4.3, Optimization](https://opentext.uleth.ca/apex-calculus/sec_optimization.html).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:**
[`stationary` and `minimize`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#optimization),
new in this lesson.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Write the Maclaurin polynomial of order 2 of `cos x`.
2. Compute the limit of `(1 - cos x)/x²` as `x → 0`.
3. Solve `x² - 4 > 0`.

<details markdown="1">
<summary>Answers</summary>

1. `1 - x²/2`. The value at `0` is `1`, the slope is `0`, and the second derivative is `-1`.
2. `1/2`. `1 - cos x` starts with `x²/2`. You can also apply l'Hôpital's rule twice.
3. `x < -2` or `x > 2`. The parabola is positive outside its roots `±2`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What is the largest area a fence can enclose? Which box is the cheapest, and which path the
shortest? These are optimisation problems. Optimisation is the use of the derivative that pays
its way in every field. This lesson finds a function's highest and lowest points and puts them to
work. [CA 03F](../03f/) then uses the same tools to draw the function's portrait.

Think of a hiker on a fenced plot of hilly land. The fog is so thick that she sees only the
ground under her boots. She cannot see the summit, but she can feel the slope. Where the ground is
flat, she may stand on a top or in a hollow. She may also stand on a ledge where the path goes on
climbing. At the fence the ground need not be flat at all. Yet the highest point of her plot may
be right there. So she lists every flat spot, every sharp kink and both fences, and she compares
their heights. In the same way, the flat spots are the critical points, the kinks are the singular
points, and the fences are the endpoints of the interval.

![Two panels. Left: a hiker in thick fog stands on a flat spot of a hilly path inside a fenced plot and says that flat ground can be a top, a hollow, or just a ledge. Right: the same hiker stands at the fence, where the path is still climbing, and says that the highest point of the plot is at the fence.](CA%20-%2003E%20-%20Comic.svg)

The lesson has two cycles: local and global extrema, then optimisation problems. "Where the habit
fails" then shows what to do when the second derivative test is silent.

## Local and global extrema

**Read:** CLP-1, [section 3.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_optimise.html),
subsections 3.5.1 and 3.5.2. Study them before going on.

**Key idea.**

- At an interior local maximum or minimum where `f'` exists, `f' = 0` (CLP-1, Theorem 3.5.4).
  Points with `f'(c) = 0` are *critical points*. Points where `f'(c)` does not exist are
  *singular points* (Definition 3.5.6).
- **Second derivative test:** at a critical point, `f'' < 0` gives a local maximum, and `f'' > 0`
  gives a local minimum (Theorem 3.5.5).
- **Global extrema on `[a, b]`:** a continuous `f` has both. They sit at critical points, at
  singular points or at the endpoints. So compare `f` at all of them (Corollary 3.5.13).
- `stationary(f, x)` lists the points where `f' = 0`. A note classifies each one by the second
  derivative test. It binds nothing, and it gives irrational points in decimals.
  `solve(derive(f, x) = 0, x)` gives them exactly, and binds them
  ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)).
- The usual trap: `f'(c) = 0` does not make `c` an extremum (`x³` at `0`). And an extremum need
  not have `f' = 0` (an endpoint, or `|x|` at `0`).

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The second setting is the
display that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Where is `f(x) = x³ - 6x` largest and smallest on `[-2, 3]`? That is CLP-1's Example 3.5.8.
*Predict* which candidate wins each title. `stationary` finds and classifies the critical points,
and `solve` finds them exactly. `f` is a function, so `f(3)` is its value at a candidate
([CA 02A](../02a/)):

```scala mdoc:passthrough
lesson.show("f(x) := x^3 - 6*x", "stationary(f, x)", "solve(derive(f, x) = 0, x)", "unset x_1", "unset x_2",
            "f(-2)", "f(2^(1/2))", "f(-2^(1/2))", "f(3)")
```

The candidates are the endpoints `-2` and `3` and the critical points `±√2`. The global maximum
is `9`, at the endpoint `3`. Notice that `f'` is not zero there. The global minimum is
`-4√2 ≈ -5.66`, at `√2`.

Does every critical point give a maximum or a minimum? No. CLP-1's Example 3.5.9 shows that `x³`
has a critical point at `0` that is neither. There `f''(0) = 0`, and the test is silent:

```scala mdoc:passthrough
lesson.show("stationary(x^3, x)")
```

**Your turn.**

1. *By hand, then check.* Find the global extrema of `x² + 6x - 10` on `[-5, 5]`. (CLP-1,
   exercises for § 3.5.2, exercise 4.)
2. *With the tool.* Find the global extrema of `x⁵ - 5x + 2` on `[-2, 0]`. (CLP-1, exercises for
   § 3.5.3, exercise 1.) The link under the next block opens the REPL with the function `f1`
   defined.
3. *Explain why.* `|x|` has its global minimum at `0`. Why does `stationary` not find it? What
   kind of point is `0`? (CLP-1, Example 3.5.10.)

```scala mdoc:passthrough
lesson.prepare("f1(x) := x^5 - 5*x + 2")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The global minimum is `-19`, at `x = -3`, and the global maximum is `45`, at `x = 5`. The
only critical point is `-3`, from `2x + 6 = 0`. The values at `-5`, `-3` and `5` are `-15`,
`-19` and `45`:

```scala mdoc:passthrough
lesson.show("q(x) := x^2 + 6*x - 10", "stationary(q, x)", "q(-5)", "q(-3)", "q(5)")
```

**2.** The global maximum is `6`, at `x = -1`, and the global minimum is `-20`, at `x = -2`. The
critical points are `±1`, and only `-1` lies in `[-2, 0]`. Compare it with the endpoints:

```scala mdoc:passthrough
lesson.show("stationary(f1, x)", "f1(-2)", "f1(-1)", "f1(0)")
```

**3.** `0` is a singular point, not a critical point. `|x|` has a corner there. Its derivative,
`x/|x|`, is `-1` on the left, `1` on the right, and undefined at `0`. `stationary` looks only for
`f' = 0`. So it finds nothing and leaves the call as written
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). You have to list singular points by
hand:

```scala mdoc:passthrough
lesson.show("stationary(abs(x), x)", "derive(abs(x), x)")
```

</details>

## Optimisation problems

**Read:** CLP-1, [section 3.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_optimise.html),
subsection 3.5.3. Study it before going on.

**Key idea.**

- The steps: draw the situation and name the quantities. Write the quantity to optimise. Use the
  constraint to leave it in **one** variable. Find the domain. Then compare the candidates.
- The modelling is your work. Leonardo does the last step, and checks it.
- A domain that is not closed and bounded needs an argument of its own. Suppose a function grows
  without bound at both ends of its domain. Then a global minimum sits at a critical or singular
  point (CLP-1, Theorem 3.5.17).
- `minimize(f, [[x]], [[x0]], newton)` searches numerically from `x0`. It returns a *local*
  minimiser, and only when it can certify it. With bounds,
  `minimize(f, [[x]], [[x0]], lo, hi, pbfgs)` searches inside `[lo, hi]`.
- The usual trap is forgetting the domain. A critical point outside it is no answer, and an
  endpoint inside it may be.

**Worked example.** How do you fold the biggest box from a sheet of card? In CLP-1's Example
3.5.16, squares of side `x` are cut from the corners of a 6 × 9 inch sheet. Then the sides are
folded up into an open box. Its volume is `x(6 - 2x)(9 - 2x)`, on `0 ≤ x ≤ 3`. *Predict* which
of the two critical points is the answer.

```scala mdoc:passthrough
lesson.show("W(x) := x*(6 - 2*x)*(9 - 2*x)", "expand W", "stationary(W, x)", "solve(derive(W, x) = 0, x)",
            "unset x_1", "unset x_2", "W(5/2 - 7^(1/2)/2)")
```

Only `(5 - √7)/2 ≈ 1.18` lies in `[0, 3]`, and the volume is zero at both endpoints. So the best
box has corners of `1.18` inches, and it holds `10 + 7√7 ≈ 28.5` cubic inches. The other critical
point, `3.82`, would need more sheet than there is.

Now CLP-1's Example 3.5.25. A rod is carried horizontally round the corner from a corridor 3 m
wide into one 2 m wide. When it touches the corner at angle `θ`, it spans `3/sin θ + 2/cos θ`.
The longest rod that fits is the minimum of that length. The equation `ℓ'(θ) = 0` is awkward. So
`minimize` searches from `θ = 0.7`, and CLP's closed form checks the result:

```scala mdoc:passthrough
lesson.show("ell(th) := 3/sin(th) + 2/cos(th)", "minimize(ell, [[th]], [[7/10]], newton)", "ell(0.85277)",
            "(2^(2/3) + 3^(2/3))^(3/2)")
```

`minimize` answers with a column, in decimals, and `ell(0.85277)` reads the length there. A rod
of about 7.02 m is the longest that goes round the corner.

**Your turn.**

1. *By hand, then check.* CLP-1's Example 3.5.15 leaves an open box with a square base of side
   `b` and a volume of `V(b) = 18b - (3/2)b³`, for `0 ≤ b ≤ √12`. Find the largest volume.
2. *With the tool.* A soda can holds 355 cm³. Which radius uses the least metal, and how tall is
   that can? (APEX, section 4.3, exercise 9.) Work it in the
   [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
3. *Explain why.* CLP-1's Example 3.5.18 finds the point of the line `y = 6 - 3x` closest to
   `(7, 5)`. It does so by minimising the *squared* distance `10(x² - 2x + 5)`. Why does that give
   the same point as minimising the distance itself?

<details markdown="1">
<summary>Solutions</summary>

**1.** The largest volume is `24` m³, at `b = 2`. `V'(b) = 18 - (9/2)b²` is zero at `b = ±2`.
Only `2` is in the domain. At the endpoints, `V(0) = 0` and `V(√12) = 0`:

```scala mdoc:passthrough
lesson.show("V(b) := 18*b - 3/2*b^3", "stationary(V, b)", "V(2)")
```

**2.** The radius is about 3.84 cm and the height about 7.67 cm, exactly twice the radius. With
radius `r`, the height is `355/(πr²)`. So the metal is `S = 2πr² + 710/r`. It grows without
bound as `r → 0` and as `r → ∞`. Its one critical point is then the global minimum (Theorem
3.5.17). `solve` finds it in decimals and binds it to `r`, and the height there equals `2r`.
Real cans are about 12 cm tall, so their shape is not chosen to save metal:

```scala mdoc:passthrough
lesson.show("S(r) := 2*pi*r^2 + 710/r", "solve(derive(S, r) = 0, r)", "2*r", "355/(pi*r^2) == 2*r",
            "unset r")
```

**3.** The square root is increasing. Distances are never negative, so `ℓ₁ < ℓ₂` exactly when
`ℓ₁² < ℓ₂²`. The two functions are therefore smallest at the same `x`. The square has no root in
it, so its derivative is simpler. The closest point is `(1, 3)`, at distance `2√10`:

```scala mdoc:passthrough
lesson.show("L2(x) := 10*(x^2 - 2*x + 5)", "stationary(L2, x)", "L2(1)^(1/2)")
```

</details>

## Where the habit fails

The second derivative test is quick. Because of that, it is easy to read its silence as
"neither". But at a critical point where `f'' = 0`, the test says nothing at all. `x⁴`, `-x⁴` and
`x³` all have `f'(0) = f''(0) = 0`. *Predict* what each has at `0`.

```scala mdoc:passthrough
lesson.show("stationary(x^4, x)", "stationary(-x^4, x)")
```

`stationary` cannot decide either. The sign of `f'` on each side can. Let's tabulate the
derivatives `4x³`, `-4x³` and `3x²` from `-2` to `2`. They show a minimum (falling, then rising),
a maximum (rising, then falling), and neither (rising on both sides):

```scala mdoc:passthrough
lesson.show("tabulate(4*j^3, j, -2, 2)", "tabulate(-4*j^3, j, -2, 2)", "tabulate(3*j^2, j, -2, 2)")
```

**When the second derivative is zero, go back to the first.** Where `f'` changes from negative to
positive, there is a minimum. Where it changes from positive to negative, there is a maximum.
With no change, there is neither.

## Recall

Close this page and write down, without looking:

1. where the global extrema of a continuous function on `[a, b]` can be;
2. the second derivative test, and what to do when it is silent;
3. the steps of an optimisation problem.

<details markdown="1">
<summary>Compare with</summary>

1. At critical points (`f' = 0`), singular points (`f'` undefined) or the endpoints. Compare the
   values of `f` at all of them.
2. At a critical point, `f'' < 0` gives a local maximum and `f'' > 0` a local minimum. When
   `f'' = 0`, look at the sign of `f'` on each side.
3. Draw and name. Write the quantity to optimise in one variable, using the constraint. Find the
   domain. Compare the candidates.

</details>

## Mixed practice

1. Find the local maximum and the local minimum of `x³ - 12x + 4`, with their values. (CLP-1,
   exercises for § 3.5.3, exercise 4.)
2. 100 ft of fence enclose a rectangle along a stream, which needs no fence. Which rectangle has
   the largest area? (APEX, Example 4.3.4.)
3. From [CA 03C](../03c/): `eˣ - x` has a critical point at `0`. Classify it with its Taylor
   polynomial of order 2.
4. Check the worked example of the first cycle with `minimize`. Find the global minimum of
   `x³ - 6x` on `[-2, 3]`, and its global maximum as the minimum of `6x - x³`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** There is a local maximum `20` at `x = -2`, and a local minimum `-12` at `x = 2`. Both come
from `3x² - 12 = 0`:

```scala mdoc:passthrough
lesson.show("c(x) := x^3 - 12*x + 4", "stationary(c, x)", "c(-2)", "c(2)")
```

**2.** The side along the stream is 50 ft and the other two are 25 ft, for 1250 ft². Let `x` be
the side along the stream. The other two sides are `(100 - x)/2`, and the area is `50x - x²/2` on
`[0, 100]`. The area is zero at both ends:

```scala mdoc:passthrough
lesson.show("stationary(50*x - x^2/2, x)")
```

**3.** It is a local minimum. Near `0`, `eˣ - x ≈ 1 + x²/2`, which is smallest at `0`.
`stationary` leaves this function as written. So `solve` finds the critical point, and the Taylor
polynomial classifies it:

```scala mdoc:passthrough
lesson.show("stationary(exp(x) - x, x)", "solve(exp(x) - 1 = 0, x)", "unset x",
            "maclaurin(exp(x) - x, x, 2)")
```

**4.** The minimum is at `√2 ≈ 1.41421` and the maximum at the endpoint `3`, as the worked example
found. `minimize` searches locally, so each search starts near its answer. Both answers come in
decimals, and their notes say so. No exact method answers a numerical search.

```scala mdoc:passthrough
lesson.show("minimize(x^3 - 6*x, [[x]], [[1]], -2, 3, pbfgs)", "minimize(6*x - x^3, [[x]], [[2]], -2, 3, pbfgs)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 3.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_optimise.html) (subsection
3.5.4). APEX's exercises of
[section 4.3](https://opentext.uleth.ca/apex-calculus/sec_optimization.html) add more
optimisation problems.

## Next

This lesson read the first and second derivatives at single points. [CA 03F](../03f/) sketches
graphs. The same derivatives, with a few limits, show where a function rises and falls, where it
bends, and where it runs off to infinity.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their functions from CLP-1: Examples 3.5.8,
3.5.9, 3.5.10, 3.5.15, 3.5.16, 3.5.18 and 3.5.25; exercise 4 for § 3.5.2; and exercises 1 and 4
for § 3.5.3. Two exercises take their data from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)): Example 4.3.4 and
exercise 9 of section 4.3. **Changes:** the computations are done with Leonardo; Example 3.5.15
starts from its volume function; Example 3.5.25 is solved numerically and checked against CLP's
closed form; and the prose is this course's own. No passage of either book is reproduced. The
warm-up, "Where the habit fails", and mixed practice 3 and 4 are the course's own. The picture is
the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
