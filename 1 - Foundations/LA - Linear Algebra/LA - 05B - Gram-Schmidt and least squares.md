---
title: "LA 05B - Gram-Schmidt and least squares"
permalink: /la/05b/
nav_order: 11
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 05B - Gram-Schmidt and least squares

**Goal:** after this lesson you can turn any basis into an orthonormal one and factor a matrix as
`A = QR`. You can also find the least-squares solution of a system that has no solution, a line of
best fit included.

**Before you start**

- **Prerequisites:** [LA 05A](../05a/) (projections onto a subspace), [LA 03A](../03a/) (the
  inverse) and [LA 02A](../02a/) (rank and consistency).
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 6.4, Finding orthogonal bases](https://understandinglinearalgebra.org/sec-gram-schmidt.html),
  and [section 6.5, Orthogonal least squares](https://understandinglinearalgebra.org/sec-least-squares.html),
  subsections 6.5.1 to 6.5.4.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [4.11](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.11%3A_Orthogonality),
  from the Gram-Schmidt process to least squares. Nicholson, *Linear Algebra with Applications*,
  [8.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.01%3A_Orthogonal_Complements_and_Projections)
  (Gram-Schmidt),
  [8.4](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.04%3A_QR-Factorization)
  and
  [5.6](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/05%3A_Vector_Space_R/5.06%3A_Best_Approximation_and_Least_Squares).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`qr`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#decompositions--result-is-a-1n-row-use-atresult-1-k-to-index),
[`regress`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#descriptive-statistics-and-inference)
and [`cond`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#singular-values), with
[`inv`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations) for the normal
equations.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Project `b = (3, 1)` onto the line spanned by `w = (1, 1)`.
2. `W` is a plane through the origin of ℝ³. What is the dimension of `W⊥`?
3. Invert `[[2, 1], [1, 1]]`.

<details markdown="1">
<summary>Answers</summary>

1. It is `(2, 2)`. The weight is `(b·w)/(w·w) = 4/2 = 2`.
2. It is `1`. The dimensions of `W` and `W⊥` add up to 3.
3. It is `[[1, -1], [-1, 2]]`. The determinant is 1, so you swap the two diagonal entries and
   change the signs of the other two.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What can we do with a system that has no solution? LA 05A projected onto a subspace when an
orthogonal basis of it was at hand. This lesson removes that condition, and then puts the
projection to work. Gram-Schmidt builds an orthogonal basis from any basis. It also packs the
result as a factorisation `A = QR`. Least squares answers a system that has no solution. When `b`
is not in the column space of `A`, the best `x` is the one that sends `A·x` to the projection of
`b`. Every line of best fit is this computation, and so is every calibration from noisy
measurements.

Think of the column space as a road and of `b` as a house in a field beside it. A car stands for
any `A·x`, and it can only drive on the road. When the house is off the road, there is no `x` with
`A·x = b`. The best you can do is park at the point of the road closest to the door. There the
footpath to the door meets the road at a right angle. In the algebra, the footpath is the leftover
`b - A·x̂`, and it is orthogonal to the column space. That right angle is the equation that finds
`x̂`.

![A car stands on a road beside a sign that reads Col(A). In the field beyond, a house flying a flag marked b sits away from the road, and a footpath runs from its door straight to a parking box painted on the road. A man with a map stands by the car while the driver leans out of the window. The caption reads: The map says no road reaches the house, so we park in Ax, where the walk to b is shortest.](LA%20-%2005B%20-%20Comic.png)

<!-- Alternative picture: LA - 05B - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first covers Gram-Schmidt and the QR factorisation, and the second
covers least squares. A last section shows why the normal equations are the wrong road in
decimals.

## Gram-Schmidt and the QR factorisation

**Read:** Austin, [section 6.4](https://understandinglinearalgebra.org/sec-gram-schmidt.html).
Study it before going on.

**Key idea.**

- *Gram-Schmidt* turns a basis `v₁, …, vₙ` into an orthogonal one. It starts with `w₁ = v₁`.
  Each next `wₖ` is `vₖ` minus its projection onto `w₁, …, wₖ₋₁`, computed with LA 05A's
  formula. The formula applies because those vectors are already orthogonal. At each step,
  `w₁, …, wₖ` span the same space as `v₁, …, vₖ`.
- Dividing each `wₖ` by its length gives an *orthonormal* basis `u₁, …, uₙ`.
- A matrix `A` with independent columns has a *QR factorisation* `A = QR`. The columns of `Q` are
  the `uₖ`, an orthonormal basis of `Col(A)`. `R` is square and upper triangular (Austin,
  Proposition 6.4.9). Then `QᵀQ = I`.
- Lengths bring square roots, so Leonardo's `qr` answers in decimals.
- The usual trap: with dependent columns, some `wₖ` comes out zero. A zero vector cannot be
  divided by its length.

**Worked example.** This course uses two settings throughout, so switch them on first: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the stacked matrix
display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Austin's Example 6.4.6 starts from a basis `v₁, v₂, v₃` of ℝ³. How do we make it orthogonal? A
definition with names on the right stores the formula and echoes it with its current value below
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). So the block then types `w2` and
`w3` to show the values alone. *Predict* the three dot products of the new vectors before you
open it.

```scala mdoc:passthrough
lesson.show("v1 := [[2], [-1], [2]]", "v2 := [[-3], [3], [0]]", "v3 := [[-2], [7], [1]]",
            "w1 := v1",
            "w2 := v2 - (dot(v2, w1)/dot(w1, w1)) * w1",
            "w3 := v3 - (dot(v3, w1)/dot(w1, w1)) * w1 - (dot(v3, w2)/dot(w2, w2)) * w2",
            "w2", "w3", "dot(w1, w2)", "dot(w1, w3)", "dot(w2, w3)",
            "norm(w1)", "norm(w2)", "norm(w3)")
```

The new vectors are `w₂ = (-1, 2, 2)` and `w₃ = (2, 2, -1)`. The three dot products are 0, and
all three vectors have length 3. Dividing by 3 makes the basis orthonormal.

Leonardo's `qr` does the same work in one command. The columns of `A` below are `v₁, v₂, v₃`. `qr` answers with the pair `Q`, `R` as a row, and
`Q, R :=` names both ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)). Like every
decomposition, it answers in decimals even in exact mode
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)):

```scala mdoc:passthrough
lesson.show("A := [[2, -3, -2], [-1, 3, 7], [2, 0, 1]]", "Q, R := qr(A)",
            "transpose(Q) * Q == eye(3)", "Q * R == A")
```

The columns of `Q` are `w₁, w₂, w₃` divided by 3. `R` is the `R` of Austin's Example 6.4.10. Its
entries are the lengths and the weights that rebuild each `vₖ` from the `uₖ`. A `0.0` beside
an exact `0` marks a decimal result (R8). The two checks compare decimals, and `==` on decimals
holds within the display precision
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)).

**Your turn.**

1. *By hand, then check.* Apply Gram-Schmidt to `v₁ = (1, 1)`, `v₂ = (0, 2)`, then make the
   basis orthonormal. (Austin, Preview Activity 6.4.1.)
2. *With the tool.* Find the QR factorisation of `C = [[4, 7], [-2, 4], [4, 4]]`, and say which
   exact numbers its decimals stand for. (Austin, section 6.4, exercise 2.)
3. *Explain why.* What happens when Gram-Schmidt is applied to `g₁ = (2, 1, 1)`,
   `g₂ = (1, 2, 2)`, `g₃ = (3, 0, 0)`, and what does Leonardo's `qr` do with them? (Austin,
   section 6.4, exercise 5.)

The link under this block opens the REPL with the data of exercises 2 and 3 defined:

```scala mdoc:passthrough
lesson.show("C := [[4, 7], [-2, 4], [4, 4]]", "g1 := [[2], [1], [1]]", "g2 := [[1], [2], [2]]",
            "g3 := [[3], [0], [0]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The orthogonal basis is `w₁ = (1, 1)` and `w₂ = (-1, 1)`, and the orthonormal basis is
`(1, 1)/√2`, `(-1, 1)/√2`. The weight of `v₁` in `v₂` is `(v₂·v₁)/(v₁·v₁) = 2/2 = 1`, so
`w₂ = v₂ - v₁`. Both new vectors have length `√2`. The names `s1` and `s2` keep these data apart
from those of the worked example:

```scala mdoc:passthrough
lesson.show("s1 := [[1], [1]]", "s2 := [[0], [2]]", "s2 - (dot(s2, s1)/dot(s1, s1)) * s1",
            "dot(s1, [[-1], [1]])")
```

**2.** `R = [[6, 6], [0, 3√5]]`, and the columns of `Q` are `(2, -1, 2)/3` and `(1, 2, 0)/√5`.
The first column of `C` has length 6. The second column's weight on `u₁` is 6. What is left of
it, `(3, 6, 0)`, has length `√45 = 3√5`, which is the `6.7082` that `qr` prints. The decimals
`0.44721` and `0.89443` are `1/√5` and `2/√5`:

```scala mdoc:passthrough
lesson.show("Q, R := qr(C)", "Q * R == C")
```

**3.** The third vector becomes the zero vector, because the three are dependent:
`g₃ = 2g₁ - g₂`. Gram-Schmidt turns the second vector into `(-1, 1, 1)`. The third loses
everything to its projections. A zero vector cannot be normalised, so there is no third
orthonormal vector. Leonardo's `qr` declines such a matrix, and the call comes back as itself
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). Is that a rule of the mathematics?
No, it is Leonardo's choice. A factorisation with a singular `R` does exist for dependent columns.
Gram-Schmidt does not build it, and `qr` does not attempt it.

```scala mdoc:passthrough
lesson.show("h1 := g1", "h2 := g2 - (dot(g2, h1)/dot(h1, h1)) * h1",
            "h3 := g3 - (dot(g3, h1)/dot(h1, h1)) * h1 - (dot(g3, h2)/dot(h2, h2)) * h2",
            "h2", "h3", "g3 == 2*g1 - g2", "qr(hcat(g1, g2, g3))")
```

</details>

## Least squares

**Read:** Austin, [section 6.5](https://understandinglinearalgebra.org/sec-least-squares.html),
subsections 6.5.1 to 6.5.4. Study them before going on.

**Key idea.**

- `A·x = b` has no solution when `b` is not in `Col(A)`. Then `rank(hcat(A, b))` is larger than
  `rank(A)` ([LA 02A](../02a/)).
- A *least-squares solution* `x̂` makes `A·x̂` the projection `b̂` of `b` onto `Col(A)`, the
  point of the column space closest to `b`. The leftover `b - A·x̂` is orthogonal to every
  column, so `Aᵀ(b - A·x̂) = 0`. This is the system of *normal equations* `AᵀA·x̂ = Aᵀb`. With
  independent columns, `x̂` is unique (Proposition 6.5.8).
- With `A = QR`, `x̂ = R⁻¹Qᵀb` (Proposition 6.5.14). `regress(X, y)` takes the matrix first and
  the right-hand side second, and solves by QR. It adds no column of ones, so a model with an
  intercept puts that column in `X` itself.
- A *line of best fit* `y = k + m·t` through points `(tᵢ, yᵢ)` asks for `k + m·tᵢ = yᵢ` at
  every point. `X` has a column of ones and a column of the `tᵢ`, so the first entry of the
  answer is the intercept `k` and the second the slope `m`.
- The usual trap: `x̂` does not solve `A·x = b`. It solves `A·x = b̂`. The leftover is not zero,
  only as short as it can be.

**Worked example.** What is the best answer to a system with no solution? Take Austin's
Example 6.5.9. *Predict* whether `A·x = b` has a solution, then
open the block.

```scala mdoc:passthrough
lesson.show("A := [[2, 1], [2, 0], [-1, 3]]", "b := [[16], [-1], [7]]", "rank(A)", "rank(hcat(A, b))",
            "transpose(A) * A", "transpose(A) * b",
            "xhat := inv(transpose(A) * A) * transpose(A) * b", "xhat",
            "b - A * xhat", "transpose(A) * (b - A * xhat)")
```

`b` raises the rank from 2 to 3. So `b` is not in the column space, and the system has no
solution. The normal equations give `x̂ = (3, 4)`. The leftover `b - A·x̂` is not zero, but `Aᵀ`
sends it to zero. So it is orthogonal to both columns: this is the right angle at the parking
spot.

The same answer comes from the QR factorisation, `x̂ = R⁻¹Qᵀb`, and from `regress(A, b)`:

```scala mdoc:passthrough
lesson.show("Q, R := qr(A)", "inv(R) * transpose(Q) * b", "regress(A, b)")
```

Both routes go through a QR factorisation, so both answer in decimals. Under each answer,
Leonardo notes that its decimals look like the whole numbers 3 and 4.

Now a line of best fit, from Austin's Activity 6.5.3. Which line `y = k + m·t` passes closest to
the points `(1, 1)`, `(2, 1)` and `(3, 3)`? Each point gives one equation `k + m·tᵢ = yᵢ`. So
`X` has a column of ones and the column of the `tᵢ`, and `ydata` holds the `yᵢ`. *Predict* the
sign of the slope.

```scala mdoc:passthrough
lesson.show("X := [[1, 1], [1, 2], [1, 3]]", "ydata := [[1], [1], [3]]",
            "inv(transpose(X) * X) * transpose(X) * ydata", "regress(X, ydata)")
```

The first entry is the intercept and the second is the slope, so the best line is `y = -1/3 + t`.
The slope is positive. `regress` gives the same two numbers in decimals.

**Your turn.**

1. *By hand, then check.* Write the normal equations for `A₂ = [[1, -1], [2, -1], [-1, 3]]` and
   `b₂ = (-8, 5, -10)`, solve them, and check that the leftover is orthogonal to the columns.
   (The data are Austin's, section 6.5, exercise 1.)
2. *With the tool.* Find the line of best fit through `(1, 1)`, `(2, 1)`, `(3, 1)`, `(4, 2)` and
   its value at `t = 3.5`, with the normal equations and with `regress`. (Austin, section 6.5,
   exercise 2.)
3. *Explain why.* `regress` adds no column of ones. What does `regress([[1], [2], [3]], ydata)`
   fit to the points of the worked example, and why can its leftover not be shorter than that of
   `y = -1/3 + t`?

The link under this block opens the REPL with the data of exercises 1 and 2 defined, beside the
worked example's `X` and `ydata`:

```scala mdoc:passthrough
lesson.show("A2 := [[1, -1], [2, -1], [-1, 3]]", "b2 := [[-8], [5], [-10]]",
            "X4 := [[1, 1], [1, 2], [1, 3], [1, 4]]", "y4 := [[1], [1], [1], [2]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The solution is `x̂ = (-1, -3)`. Here `A₂ᵀA₂ = [[6, -6], [-6, 11]]` and
`A₂ᵀb₂ = (12, -27)`, so the normal equations are `6x - 6y = 12` and `-6x + 11y = -27`. The last line checks that `A₂ᵀ` sends the
leftover to zero:

```scala mdoc:passthrough
lesson.show("transpose(A2) * A2", "transpose(A2) * b2",
            "solveSystem([[6*x - 6*y = 12], [-6*x + 11*y = -27]], x, y)",
            "transpose(A2) * (b2 - A2 * [[-1], [-3]])")
```

**2.** The line is `y = 1/2 + (3/10)·t`, and its value at `3.5` is `31/20 = 1.55`. In exact mode
`3.5` is read as the fraction `7/2` ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)),
so the value stays exact. `regress` gives the same intercept and slope in decimals:

```scala mdoc:passthrough
lesson.show("fit4 := inv(transpose(X4) * X4) * transpose(X4) * y4", "fit4", "[[1, 3.5]] * fit4",
            "regress(X4, y4)")
```

**3.** It fits the best line through the origin, `y = (6/7)·t`. The single number that `regress`
prints is the slope `6/7` in decimals. Its leftover cannot be shorter. The lines through the
origin are some of the lines `y = k + m·t`, those with `k = 0`, and least squares already found
the best of all of them. The squared lengths of the two leftovers, `5/7` against `2/3`,
confirm it:

```scala mdoc:passthrough
lesson.show("regress([[1], [2], [3]], ydata)", "res0 := ydata - 6/7 * [[1], [2], [3]]", "dot(res0, res0)",
            "res1 := ydata - X * [[-1/3], [1]]", "dot(res1, res1)")
```

</details>

## Where the habit fails

In exact arithmetic the normal equations are as good as any route. The habit of always forming
`AᵀA` fails in decimals. The *condition number* `cond(M)` is the factor by which solving with `M`
can magnify a relative error in the data. Forming `AᵀA` squares it. A matrix whose columns are
nearly parallel shows the effect. In exact mode the decimals you type are read as fractions, so
`1.001` comes back as `1001/1000` ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).
`cond` answers in decimals anyway. *Predict* `cond(transpose(D) * D)` from `cond(D)`.

```scala mdoc:passthrough
lesson.show("D := [[1, 1], [1, 1.001], [1, 1.002]]", "cond(D)", "cond(D)^2", "cond(transpose(D) * D)")
```

`cond(D)` is about 2450, and `cond(DᵀD)` is about six million. That is its square, up to rounding.
Here is a rule of thumb, not a theorem: each factor of ten in the condition number can cost about
one decimal digit of the answer. So the route through `AᵀA` can lose twice as many digits as a route that
works on `A` itself. That is why `regress` works from the QR factorisation and never forms
`AᵀA`. [LA 09B](../09b/) meets the condition number again, through the singular values.

## Recall

Close this page and write down, without looking:

1. the steps of Gram-Schmidt;
2. what `Q` and `R` are in `A = QR`;
3. what a least-squares solution is, and the system that finds it;
4. why `regress` avoids `AᵀA`.

<details markdown="1">
<summary>Compare with</summary>

1. Keep the first vector. From each next one, subtract its projections onto the vectors already
   kept. To make the basis orthonormal, divide each result by its length.
2. The columns of `Q` are an orthonormal basis of `Col(A)`, so `QᵀQ = I`. `R` is square and upper
   triangular. It holds the weights that rebuild the columns of `A` from those of `Q`.
3. It is the `x̂` for which `A·x̂` is the projection of `b` onto `Col(A)`. Then `b - A·x̂` is as
   short as possible and orthogonal to every column. It solves the normal equations `AᵀA·x̂ = Aᵀb`, or
   `x̂ = R⁻¹Qᵀb`.
4. Forming `AᵀA` squares the condition number, so in decimals it can lose about twice as many
   digits. QR works on `A` itself.

</details>

## Mixed practice

1. For Austin's Example 6.5.9 (the first worked example of the least-squares cycle), compute the
   squared length of the leftover `b - A·x` at `x̂ = (3, 4)` and at `x = (3, 5)`. Which is
   smaller, and why must it be?
2. `v₁ = (1, 1, 1)` and `v₂ = (1, -2, -2)` are a basis of a plane `W`. Find an orthogonal basis
   of `W`, and project `(3, 4, -2)` onto `W`.
3. Fit a quadratic `y = β₀ + β₁t + β₂t²` to the points `(1, 1)`, `(2, 1)`, `(3, 1)`, `(4, 2)` by
   least squares, and find its value at `t = 3.5`.
4. The columns of `K = [[1, 2], [2, 4], [3, 6]]` are dependent. Compute `KᵀK` and its
   determinant. What goes wrong with the normal equations, and what does not?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers are
small, work on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** At `x̂` the squared length is 89, and at `(3, 5)` it is 99. `x̂` must win. `A·x̂` is the
point of the column space closest to `b`, and `A·(3, 5)` is another point of it. The block redefines
`A` and `b`, so that its run link starts from Austin's data:

```scala mdoc:passthrough
lesson.show("A := [[2, 1], [2, 0], [-1, 3]]", "b := [[16], [-1], [7]]",
            "r := b - A * [[3], [4]]", "dot(r, r)", "s := b - A * [[3], [5]]", "dot(s, s)")
```

**2.** The orthogonal basis is `(1, 1, 1)`, `(2, -1, -1)`, and the projection of `(3, 4, -2)` is
`(3, 1, 1)`. The data are Austin's, section 6.4, exercise 1, named `m1`, `m2` and `f` here. The
weight of `v₁` in `v₂` is `-3/3 = -1`, so `w₂ = v₂ + v₁`. The projection's weights are `5/3`
and `4/6 = 2/3`:

```scala mdoc:passthrough
lesson.show("m1 := [[1], [1], [1]]", "m2 := [[1], [-2], [-2]]",
            "n2 := m2 - (dot(m2, m1)/dot(m1, m1)) * m1", "n2", "f := [[3], [4], [-2]]",
            "(dot(f, m1)/dot(m1, m1)) * m1 + (dot(f, n2)/dot(n2, n2)) * n2")
```

**3.** The quadratic is `y = 7/4 - (19/20)·t + (1/4)·t²`, and its value at `3.5` is
`119/80 ≈ 1.49`. The points are Austin's, section 6.5, exercise 3. `X` gains a third column, the
squares `tᵢ²`. The row that evaluates the fit at `3.5` is `(1, 3.5, 3.5²)`:

```scala mdoc:passthrough
lesson.show("X3 := [[1, 1, 1], [1, 2, 4], [1, 3, 9], [1, 4, 16]]", "y3 := [[1], [1], [1], [2]]",
            "fit3 := inv(transpose(X3) * X3) * transpose(X3) * y3", "fit3",
            "[[1, 3.5, 12.25]] * fit3", "regress(X3, y3)")
```

**4.** `KᵀK = [[14, 28], [28, 56]]` has determinant 0, so it has no inverse. The normal equations
have infinitely many solutions. The second column of `K` is twice the first, and the rank is 1.
So many weights `x` give the same `K·x`. What does not go wrong is the projection. `b̂` is still
the one point of `Col(K)` closest to `b`, and only its weights are not unique. That is why
Proposition 6.5.8 asks for independent columns.

```scala mdoc:passthrough
lesson.show("K := [[1, 2], [2, 4], [3, 6]]", "transpose(K) * K", "det(transpose(K) * K)", "rank(K)")
```

</details>

## More practice

Austin's exercises at the end of
[section 6.4](https://understandinglinearalgebra.org/sec-gram-schmidt.html) (subsection 6.4.5)
and of [section 6.5](https://understandinglinearalgebra.org/sec-least-squares.html) (subsection
6.5.7).

## Next

[LA 06A](../06a/) turns from subspaces to the directions that a matrix only stretches. These are
its eigenvectors, and the stretch factors are its eigenvalues. Their eigenspaces are found as null
spaces.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Preview Activity 6.4.1, Examples 6.4.6 and 6.4.10, exercises 1, 2 and 5 of section 6.4, Activity
6.5.3, Example 6.5.9, and exercises 1, 2 and 3 of section 6.5. **Changes:** the computations are
done with Leonardo where the book uses Sage. Exercise 1 of section 6.5 asks here for the normal
equations, where the book asks for an orthogonal basis. The line of best fit is written
`y = k + m·t`. The prose is this course's own. No passage of the book is reproduced. The
warm-up, the "explain why" exercise on `regress`, the example with nearly parallel columns, and
mixed practice 1 and 4 are the course's own. The picture was made with an image generator from
the course's own prompt; its stick-figure alternative is set in Comic Neue (SIL Open Font License
1.1).

*Checked against Leonardo 3.9.0.*
