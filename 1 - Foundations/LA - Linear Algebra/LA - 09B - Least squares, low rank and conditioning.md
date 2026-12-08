---
title: "LA 09B - Least squares, low rank and conditioning"
permalink: /la/09b/
nav_order: 19
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 09B - Least squares, low rank and conditioning

**Goal:** use the singular value decomposition to solve least-squares problems with the
pseudoinverse, to approximate a matrix by one of lower rank, and to measure with the condition
number how much the solution of `Ax = b` can be trusted.

**Before you start**

- **Prerequisites:** [LA 09A](../09a/) for the decomposition and its three sizes, and
  [LA 05B](../05b/) for least squares and the normal equations.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 7.5, Using singular value decompositions](https://understandinglinearalgebra.org/sec-svd-uses.html),
  subsections 7.5.2, 7.5.3 and 7.5.5, and exercise 8 of subsection 7.5.8, which defines the
  condition number.
- **Alternatives:** Nicholson, *Linear Algebra with Applications*,
  [8.6](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.06%3A_The_Singular_Value_Decomposition),
  "The Pseudoinverse of a Matrix". Neither Nicholson nor Kuttler treats low-rank approximation
  or the condition number.
- **Time:** three sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall
  and the mixed practice.

**You will use:**
[`pinv`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#singular-values), and two commands
met before that now read singular values:
[`norm`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms) of a
matrix and [`cond`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#singular-values).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. A `3 × 2` matrix has singular values `5` and `0`. What is its rank, and which column of the
   full `U` spans its column space?
2. A matrix has singular values `4` and `1`. What are the eigenvalues of `AᵀA`?
3. Which square system does the least-squares solution of `Ax = b` solve, and when is that
   solution unique?

<details markdown="1">
<summary>Answers</summary>

1. The rank is `1`, one non-zero singular value, and the first column of `U` spans `Col(A)`.
2. `16` and `1`: the singular values are the square roots of those eigenvalues.
3. The normal equations `AᵀA x̂ = Aᵀb` (LA 05B). The solution is unique exactly when the columns of
   `A` are independent, so that `AᵀA` is invertible.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[LA 09A](../09a/) built the decomposition; this lesson uses it. Three of its uses carry most of
applied linear algebra: least squares when the columns are dependent, compression of data, and
the question every numerical answer should face, how much a small error in the data can change
it.

Think of a sound engineer at a mixing desk. The SVD splits a matrix into **channels**, one per
singular triple `(σᵢ, uᵢ, vᵢ)`: the channel listens in direction `vᵢ`, plays in direction `uᵢ`,
and its slider stands at volume `σᵢ`. To undo the mix, divide each channel by its volume; a
muted channel stays muted, because nothing was recorded there (the pseudoinverse). To save
space, keep the loud channels and drop the quiet ones (the low-rank approximation). And the
ratio of the loudest to the quietest volume says how loud the quiet channel's hiss becomes when
you undo the mix (the condition number).

![A sound engineer in headphones sits at a large mixing desk and winces as a loudspeaker, its woofer turned into a huge screaming mouth, blasts music notes at him and blows his hair back. The caption reads: To undo the mix, he divided by every volume, including the whisper.](LA%20-%2009B_1%20-%20Comic.png)

<!-- Alternative picture: LA - 09B - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has three short cycles: **least squares and the pseudoinverse**, **the best low-rank
approximation**, and **the condition number**.

## Least squares and the pseudoinverse

**Read:** Austin, [section 7.5](https://understandinglinearalgebra.org/sec-svd-uses.html),
subsection 7.5.2. Study it before going on.

**Key idea.**

- With the reduced decomposition `A = UᵣΣᵣVᵣᵀ`, `x̂ = VᵣΣᵣ⁻¹Uᵣᵀb` is a least-squares solution of
  `Ax = b` (Proposition 7.5.3). The `n × m` matrix `A⁺ = VᵣΣᵣ⁻¹Uᵣᵀ` is the **pseudoinverse**: it
  inverts every non-zero singular value and leaves the zero ones out.
- When the columns of `A` are independent, `A⁺b` is the unique least-squares solution, the one
  the normal equations give. When they are dependent, `AᵀA` has no inverse and there are
  infinitely many least-squares solutions; `A⁺b` is the **shortest** of them.
- `AA⁺b` is the projection of `b` onto `Col(A)`, and `A⁺ = A⁻¹` when `A` is square and
  invertible (Austin, Exercise 7.5.8.7).
- The usual trap: `pinv` and `regress` answer in decimals even in exact mode
  ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)); the normal equations stay exact
  when the data are exact.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)) and the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Austin's Activity 7.5.2 fits the line of best fit `y = β₀ + β₁x` to the points `(0, -1)`,
`(1, 3)` and `(2, 6)`: one row `[1, xᵢ]` of `X` per point. *Predict* which of the three routes
answers in fractions:

```scala mdoc:passthrough
lesson.show("X := [[1, 0], [1, 1], [1, 2]]", "y := [[-1], [3], [6]]", "pinv(X) * y", "regress(X, y)",
            "inv(transpose(X) * X) * transpose(X) * y")
```

The three routes agree on `β₀ = -5/6` and `β₁ = 7/2`. Only the normal equations stay exact;
`pinv` and `regress` print `-0.83333` and `3.5`. The columns of `X` are independent, so economy
and reduced decompositions coincide, and Proposition 7.5.3 can be typed as it stands:

```scala mdoc:passthrough
lesson.show("UX, SX, VX := svd(X)", "VX * inv(SX) * transpose(UX) * y")
```

When the columns are dependent, the normal equations fail and the pseudoinverse does not.
*Predict* what `inv` does with `K = [[1, 1], [1, 1]]`, the matrix `B` of Austin's
Exercise 7.5.8.8:

```scala mdoc:passthrough
lesson.show("K := [[1, 1], [1, 1]]", "inv(K)", "pinv(K)", "pinv(K) * [[2], [2]]")
```

`K` is singular, so `inv(K)` comes back as the call itself
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). `pinv(K)` has every entry `1/4`,
as its note says. Every `x` with `x₁ + x₂ = 2` solves `Kx = (2, 2)`; `(1, 1)` is the shortest of
them, and it is the one `pinv` picks.

**Your turn.**

1. *By hand, then check.* Write down the pseudoinverse of `D = [[3, 0], [0, 0], [0, 0]]`. What
   size is it?
2. *With the tool.* Fit `y = β₀ + β₁x + β₂x²` to `(0, 1)`, `(1, 0)`, `(2, 1.5)`, `(3, 4)`, `(4, 8)`
   with `pinv`, and get the exact coefficients from the normal equations. (Austin,
   Exercise 7.5.8.2.)
3. *Explain why.* `(1, 3)` is not in the column space of `K`. Compute `pinv(K)·(1, 3)` and
   explain why it equals the answer for `(2, 2)`.

The link under this block opens the REPL with `D` and the data of exercise 2 defined:

```scala mdoc:passthrough
lesson.show("D := [[3, 0], [0, 0], [0, 0]]", "Xq := [[1, 0, 0], [1, 1, 1], [1, 2, 4], [1, 3, 9], [1, 4, 16]]",
            "yq := [[1], [0], [1.5], [4], [8]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `D⁺ = [[1/3, 0, 0], [0, 0, 0]]`, a `2 × 3` matrix. `D` is already in SVD form with
`σ₁ = 3` and `σ₂ = 0`: the first is inverted, the second stays zero, and the shape is
transposed.

```scala mdoc:passthrough
lesson.show("pinv(D)")
```

**2.** The best parabola is `y = 61/70 - (47/35)x + (11/14)x²`, about
`0.87143 - 1.34286x + 0.78571x²`. `Xq` has one row `[1, xᵢ, xᵢ²]` per point, and the decimal
`1.5` is read as `3/2` in exact mode, so the normal equations give fractions:

```scala mdoc:passthrough
lesson.show("pinv(Xq) * yq", "regress(Xq, yq)", "inv(transpose(Xq) * Xq) * transpose(Xq) * yq")
```

**3.** Both give `(1, 1)`. `pinv` first projects `b` onto `Col(K)`, the line through `(1, 1)`,
and the projection of `(1, 3)` is `(2, 2)`; from there it is the previous problem. The second line
shows the projection `KK⁺b`:

```scala mdoc:passthrough
lesson.show("pinv(K) * [[1], [3]]", "K * pinv(K) * [[1], [3]]")
```

</details>

## The best low-rank approximation

**Read:** Austin, [section 7.5](https://understandinglinearalgebra.org/sec-svd-uses.html),
subsections 7.5.3 and 7.5.5. Study them before going on.

**Key idea.**

- `A = σ₁u₁v₁ᵀ + σ₂u₂v₂ᵀ + … + σᵣuᵣvᵣᵀ`: a sum of rank-one matrices, one per **singular triple**
  `(σᵢ, uᵢ, vᵢ)`, loudest first.
- Keeping the first `k` terms gives `Aₖ`, of rank `k`, the closest matrix of rank `k` to `A`. The
  2-norm of the error `A - Aₖ` is `σₖ₊₁`, the first singular value left out.
- `norm` of a matrix is its 2-norm, the largest singular value `σ₁`.
- Storing `Aₖ` for an `m × n` matrix takes `k(m + n + 1)` numbers instead of `mn`: image
  compression is this count at scale.
- The usual trap: "loudest" means largest `σ`, not the largest entry of `A`, and singular values
  carry no sign.

On the mixing desk, `Aₖ` keeps the `k` loudest channels and drops the rest, and the error is the
loudest channel dropped.

![On a concert stage, players in top hats tagged sigma 1, sigma 2 and sigma 3, a tuba and two violins, play in the spotlight beside a cellist, and a wide ribbon of music flows out over the hall. Three small players tagged with the last sigmas, carrying a triangle and two flutes, tiptoe off into the wings. In the audience a bearded man with a monocle gives a thumbs-up. The caption reads: Drop the quiet channels and the music barely changes.](LA%20-%2009B_2%20-%20Comic.png)

**Worked example.** Austin's Activity 7.5.4 builds a `4 × 4` matrix `M` from its factors: the
orthogonal matrices `U` and `V` of the book, named `H` and `W` here, and the singular values
`500`, `100`, `20` and `4`. From `M` on, each right side holds names, so each echo shows the
formula it stores and then its value ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). `h1` and `w1` are the first
columns, so `M1` keeps the loudest channel. *Predict* `norm(M - M1)` and `norm(M)`:

```scala mdoc:passthrough
lesson.show("H := (1/2) * [[1, 1, 1, 1], [1, 1, -1, -1], [1, -1, 1, -1], [1, -1, -1, 1]]",
            "W := (1/2) * [[1, 1, 1, 1], [1, -1, -1, 1], [-1, -1, 1, 1], [-1, 1, -1, 1]]",
            "M := H * [[500, 0, 0, 0], [0, 100, 0, 0], [0, 0, 20, 0], [0, 0, 0, 4]] * transpose(W)",
            "h1 := submatrix(H, 1, 4, 1, 1)", "w1 := submatrix(W, 1, 4, 1, 1)",
            "M1 := 500 * h1 * transpose(w1)", "rank(M1)", "norm(M - M1)", "norm(M)")
```

`M1` has rank `1`. The error `M - M1` has norm `100`, the second singular value, and `M` itself
has norm `500`, the first. `norm` answers in decimals, and its notes offer the integers.

**Your turn.**

1. *By hand, then check.* Find the best rank-one approximation of `[[3, 0], [0, -4]]` and the
   norm of its error.
2. *With the tool.* Build `M2` from `M1` by adding the second channel, and check its rank and the
   norm of `M - M2`. The worked example's run link has `H`, `W`, `M` and `M1` defined.
3. *Explain why.* A grey-scale photograph is a `316 × 310` matrix (Austin, Activity 7.5.6). How
   many numbers does its rank-50 approximation need, against the full matrix?

The link under this block opens the REPL with the matrix of exercise 1 defined:

```scala mdoc:passthrough
lesson.show("N := [[3, 0], [0, -4]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `[[0, 0], [0, -4]]`, with error norm `3`. The singular values are `4` and `3`, in that
order: the loudest channel is the second coordinate, whatever its sign.

```scala mdoc:passthrough
lesson.show("UN, SN, VN := svd(N)", "norm(N - [[0, 0], [0, -4]])")
```

**2.** `M2` has rank `2`, and the error has norm `20`, the third singular value:

```scala mdoc:passthrough
lesson.show("h2 := submatrix(H, 1, 4, 2, 2)", "w2 := submatrix(W, 1, 4, 2, 2)",
            "M2 := M1 + 100 * h2 * transpose(w2)", "rank(M2)", "norm(M - M2)")
```

**3.** `50 · (316 + 310 + 1) = 31 350` numbers against `316 · 310 = 97 960`, about a third. Each
channel costs one column `uᵢ` of 316 numbers, one `vᵢ` of 310 and one `σᵢ`, and the quiet
channels dropped are the ones the eye hardly notices.

</details>

## The condition number

**Read:** Austin, [section 7.5](https://understandinglinearalgebra.org/sec-svd-uses.html),
exercise 8 of subsection 7.5.8. Study it before going on.

**Key idea.**

- The **condition number** of a square invertible `A` is `cond(A) = σ₁/σₙ`, the largest singular
  value over the smallest.
- In `Ax = b`, a relative change in `b` can grow by up to `cond(A)` in the solution:
  `|Δx|/|x| ≤ cond(A)·|Δb|/|b|`.
- The reason: `A⁻¹` divides by each `σᵢ`, so a change of `b` along `uₙ` grows by `1/σₙ`, one
  along `u₁` only by `1/σ₁`.
- As a rule of thumb, about `log₁₀ cond(A)` decimal digits of the answer are at risk.
- The usual trap: a small determinant is not the warning. Scaling `A` changes `det(A)` but not
  `cond(A)`.

**Worked example.** Austin's Exercise 7.5.8.8 takes `C = [[1.0001, 1], [1, 1]]`, there called `A`; the two
right-hand sides below are the lesson's own. In exact mode a decimal you type is read as the
fraction it is ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), so `inv(C)` stays
exact while `cond` answers in decimals. *Predict* how far the solution moves when `b` changes by
`10⁻⁴`:

```scala mdoc:passthrough
lesson.show("C := [[1.0001, 1], [1, 1]]", "cond(C)", "inv(C) * [[2.0001], [2]]", "inv(C) * [[2], [2.0001]]")
```

A change of `10⁻⁴` in two entries of `b` moves the solution from `(1, 1)` to
`(-1, 30001/10000)`, that is `(-1, 3.0001)`. The condition number, about `40002`, is the
warning. Measured, the amplification of the relative change nearly reaches it, because `b` lies
almost along `u₁` and the change almost along `u₂`, the worst case. The echoes of `x1` and `x2`
show the formula and then its value ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("b1 := [[2.0001], [2]]", "b2 := [[2], [2.0001]]", "x1 := inv(C) * b1", "x2 := inv(C) * b2",
            "(norm(x2 - x1)/norm(x1)) / (norm(b2 - b1)/norm(b1))")
```

**Your turn.**

1. *By hand, then check.* What is the condition number of `[[4, 0], [0, 0.01]]`?
2. *With the tool.* With the left singular vectors `u1` and `u2` of `C`, compute
   `norm(inv(C) * u1)`, `norm(inv(C) * u2)` and their ratio. Which direction of change is
   dangerous?
3. *Explain why.* Compare `det(C)` with `det(1000 * C)`, and `cond(C)` with `cond(1000 * C)`.
   Which one measures how trustworthy the solutions are?

The link under this block opens the REPL with the singular vectors of `C` defined (the echoes of `u1`
and `u2` show the formula and then its value):

```scala mdoc:passthrough
lesson.show("UC, SC, VC := svd(C)", "u1 := submatrix(UC, 1, 2, 1, 1)", "u2 := submatrix(UC, 1, 2, 2, 2)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `400`: the matrix is diagonal with singular values `4` and `0.01`.

```scala mdoc:passthrough
lesson.show("cond([[4, 0], [0, 0.01]])")
```

**2.** About `0.5` and about `20000`, and their ratio is `cond(C)`. A change of `b` along `u₂`,
the quiet channel, is the dangerous one: `inv(C)` sends `uᵢ` to `vᵢ/σᵢ`, of length `1/σᵢ`.

```scala mdoc:passthrough
lesson.show("norm(inv(C) * u1)", "norm(inv(C) * u2)", "norm(inv(C) * u2) / norm(inv(C) * u1)")
```

**3.** The condition number. `det(C) = 1/10000` and `det(1000 * C) = 100`: scaling by `1000`
multiplies a `2 × 2` determinant by `10⁶`. It multiplies every singular value by `1000`, so their
ratio does not change, and neither does the sensitivity of the solutions.

```scala mdoc:passthrough
lesson.show("det(C)", "det(1000 * C)", "cond(1000 * C)")
```

</details>

## Recall

Close this page and write down, without looking:

1. the pseudoinverse in terms of the reduced SVD, and which least-squares solution it picks;
2. the best rank-`k` approximation and the size of its error;
3. the condition number, and what it bounds.

<details markdown="1">
<summary>Compare with</summary>

1. `A⁺ = VᵣΣᵣ⁻¹Uᵣᵀ`. `A⁺b` is a least-squares solution, the unique one when the columns are
   independent, the shortest one when they are not.
2. `Aₖ = σ₁u₁v₁ᵀ + … + σₖuₖvₖᵀ`; the 2-norm of `A - Aₖ` is `σₖ₊₁`.
3. `cond(A) = σ₁/σₙ`. It bounds how much a relative change in `b` can grow in the solution of
   `Ax = b`.

</details>

## Mixed practice

1. Check that `|det A|` is the product of the singular values for `A = [[1, 2], [-1, 2]]`.
   (Austin, Exercise 7.4.6.8.)
2. For the line of best fit of the first cycle, which vector of `Col(X)` is closest to `y`?
3. `C` is invertible, yet `rank(C, 0.001)` answers differently from `rank(C)`. Why?
4. Why are the singular values of `[[2, 1], [1, 2]]` equal to its eigenvalues? (Austin,
   Exercise 7.4.6.3, and LA 08A and 08B.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** Both are `4`: `det(A) = 2 + 2`, and `√8·√2 = 4`. `at(S, i, i)` reads the diagonal entry
of `S` ([cheatsheet](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indexing-decomposition-results)).
The reason: `det U` and `det V` are `±1`, so `|det A| = det Σ`.

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [-1, 2]]", "det(A)", "U, S, V := svd(A)", "at(S, 1, 1) * at(S, 2, 2)")
```

**2.** `(-5/6, 8/3, 37/6)`, the projection `XX⁺y` (Austin, Exercise 7.5.8.7), which is `X` times
the coefficients found in the first cycle:

```scala mdoc:passthrough
lesson.show("X * pinv(X) * y", "X * [[-5/6], [7/2]]")
```

**3.** `rank(C)` is `2` and `rank(C, 0.001)` is `1`. The tolerance counts a singular value as zero
when it is below `0.001` times the largest, and `σ₂/σ₁ = 1/cond(C)` is about `2.5·10⁻⁵`. At
three digits, `C` cannot be told from a matrix of rank one: that is what a large condition number
means.

```scala mdoc:passthrough
lesson.show("rank(C)", "rank(C, 0.001)")
```

**4.** Both are `3` and `1`. The matrix is symmetric and positive definite, so its eigenvalues are
positive and the singular values, their absolute values (LA 09A), are the eigenvalues
themselves:

```scala mdoc:passthrough
lesson.show("eigen([[2, 1], [1, 2]])", "U9, S9, V9 := svd([[2, 1], [1, 2]])")
```

</details>

## More practice

Austin's exercises at the end of
[section 7.5](https://understandinglinearalgebra.org/sec-svd-uses.html) (subsection 7.5.8),
especially 1, 7 and 8, and Activity 7.5.6 on image compression. Nicholson's
[8.6 exercises](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.06%3A_The_Singular_Value_Decomposition/8.6E%3A_The_Singular_Value_Decomposition_Exercises)
on the pseudoinverse.

## Next

[LA 10](../10/) leaves decompositions for the matrix exponential, which solves linear systems of
differential equations, and for equations whose unknown is a whole matrix.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Activities 7.5.2, 7.5.4 and 7.5.6, Proposition 7.5.3, Exercises 7.5.8.2, 7.5.8.7 and 7.5.8.8,
and Exercises 7.4.6.3 and 7.4.6.8. **Changes:** the computations are done with Leonardo where the
book uses Sage, and the prose is this course's own; the right-hand sides `(2.0001, 2)` and
`(2, 2.0001)` used with Exercise 7.5.8.8's matrix are the lesson's own (the book builds its
right-hand sides from singular vectors); no passage of the book is reproduced. The warm-up, the
exercises on `D`, on `[[3, 0], [0, -4]]` and on `[[4, 0], [0, 0.01]]`, and mixed practice 3 are
the course's own. The two pictures were made with an image generator from the course's own
prompts; the stick-figure alternative of the first is set in Comic Neue (SIL Open Font License
1.1).

*Checked against the next Leonardo release.*
