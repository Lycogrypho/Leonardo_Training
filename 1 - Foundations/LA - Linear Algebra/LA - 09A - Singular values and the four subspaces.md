---
title: "LA 09A - Singular values and the four subspaces"
permalink: /la/09a/
nav_order: 18
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 09A - Singular values and the four subspaces

**Goal:** after this lesson you can write any matrix, square or not, as `UΣVᵀ`, find its singular
values from the Gram matrix, and read from the factors its rank and orthonormal bases of its four
fundamental subspaces.

**Before you start**

- **Prerequisites:** [LA 08A](../08a/) for symmetric matrices and orthogonal diagonalisation,
  [LA 08B](../08b/) for positive semidefinite matrices, and [LA 04B](../04b/) for rank and the
  null space.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 7.4, Singular value decompositions](https://understandinglinearalgebra.org/sec-svd-intro.html).
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [7.4](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.04%3A_Orthogonality),
  subsection "The Singular Value Decomposition". Nicholson, *Linear Algebra with Applications*,
  [8.6](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.06%3A_The_Singular_Value_Decomposition),
  up to "Fundamental Subspaces".
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:**
[`svd` and `svd(A, full)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#singular-values).
You will also use [`rank` and `nullspace`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#singular-values)
from LA 04B: Leonardo computes them from the same decomposition.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. For any matrix `A`, why is `AᵀA` symmetric, and why is none of its eigenvalues negative?
2. Orthogonally diagonalise `[[2, 1], [1, 2]]`: give its eigenvalues and unit eigenvectors.
3. What are the rank of `[[1, 2], [2, 4]]` and a basis of its null space?

<details markdown="1">
<summary>Answers</summary>

1. `(AᵀA)ᵀ = AᵀAᵀᵀ = AᵀA`, so it is symmetric. Take a unit eigenvector `x` with eigenvalue `λ`.
   Then `λ = xᵀAᵀAx = |Ax|² ≥ 0`. So the matrix is positive semidefinite (LA 08B).
2. The eigenvalues are `3` and `1`, with unit eigenvectors `(1, 1)/√2` and `(1, -1)/√2`. The two
   eigenvectors are orthogonal, as the spectral theorem promises.
3. The rank is `1`, since the second row is twice the first. The null space is the line through
   `(-2, 1)`. It comes from `x₁ + 2x₂ = 0`, with `x₂` the free variable.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Eigenvalues describe square matrices, and they describe completely only the diagonalisable ones.
What about a `3 × 5` matrix, or a square one that cannot be diagonalised? The *singular value
decomposition* (SVD) describes every matrix, rectangular ones included, with no exception.
Numerical work trusts it more than any other decomposition. It measures rank reliably, solves
least-squares problems, compresses data and tells how much an answer can be trusted. This lesson
builds it, and [LA 09B](../09b/) puts it to work.

Think of a pizza maker with a round ball of dough. The ball stands for the unit circle. Whatever
the matrix, the pizza maker does three things. First, they turn the dough: that is `Vᵀ`. Next,
they roll it out along two perpendicular directions, by `σ₁` one way and `σ₂` across: that is
`Σ`. Last, they turn the result again: that is `U`. The circle becomes an ellipse. The stretch
factors are the *singular values*. A stretch of zero flattens one direction away completely, and
the directions flattened away are the null space.

![In a pizzeria kitchen three pieces of dough lie in a row on a marble counter: a ball with a thumbprint, the same ball given a quarter turn, and the dough rolled out into a long oval. The pizza maker holds up a single thin breadstick to a doubtful customer. The caption reads: Turn it, stretch it, turn it again, you get pizza. Stretch one way by zero and you get a breadstick.](LA%20-%2009A_1%20-%20Comic.png)

<!-- Alternative picture: LA - 09A - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first covers singular values and the decomposition. The second
covers rank and the four subspaces. That is where the three sizes of SVD come in: full, reduced
and Leonardo's economy form.

## Singular values and the decomposition

**Read:** Austin, [section 7.4](https://understandinglinearalgebra.org/sec-svd-intro.html),
subsections 7.4.1 and 7.4.2. Study them before going on.

**Key idea.**

- The *Gram matrix* `G = AᵀA` is symmetric and positive semidefinite. So it has orthonormal
  eigenvectors `v₁, …, vₙ`, with eigenvalues `λ₁ ≥ … ≥ λₙ ≥ 0`. The *singular values* of `A`
  are `σᵢ = √λᵢ`, listed largest first. The `vᵢ` are its *right singular vectors*.
- For each `σᵢ ≠ 0`, `uᵢ = Avᵢ/σᵢ` is a unit vector, a *left singular vector*, so that
  `Avᵢ = σᵢuᵢ`. When `σᵢ = 0`, this formula defines nothing. The remaining `uᵢ` are chosen to
  complete an orthonormal basis.
- Every `m × n` matrix can be written `A = UΣVᵀ`. Here `U` and `V` are orthogonal, and `Σ` holds
  the singular values on its diagonal (Theorem 7.4.8).
- `Aᵀ = VΣᵀUᵀ` has the same singular values (Proposition 7.4.9). For a wide matrix, the smaller
  matrix `AAᵀ` gives them faster.
- **The usual trap: singular values are not the eigenvalues of `A`.** They are the square roots of
  the eigenvalues of `AᵀA`. They are never negative, and they exist for rectangular matrices too.

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start with a square matrix. Austin's Example 7.4.4 takes `A = [[1, 2], [-1, 2]]`. *Predict*
the Gram matrix and the singular values before you open the block. `svd` answers with the three
factors as a row, and the tuple assignment names them `U`, `S` and `V`
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)):

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [-1, 2]]", "transpose(A) * A", "U, S, V := svd(A)",
            "U * S * transpose(V) == A")
```

`G` is diagonal with `2` and `8`, so the singular values are `√8 ≈ 2.82843` and
`√2 ≈ 1.41421`. They are irrational. Like every decomposition, `svd` answers in decimals even in
exact mode ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). On decimals, `==` holds
within the display precision ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)).

Why does `V` swap the two axes? `svd` lists the singular values largest first. The larger
eigenvalue of `G`, `8`, sits in its second diagonal entry. So the first right singular vector is
the second axis. The signs of singular vectors are arbitrary: `-vᵢ` with `-uᵢ` would serve as
well.

The decomposition says, column by column, that `A` sends each `vᵢ` to `σᵢuᵢ`. *Predict* the
first column of `A·V`:

```scala mdoc:passthrough
lesson.show("A * V", "U * S", "A * V == U * S")
```

**Your turn.**

1. *By hand, then check.* Find the singular values of `[[2, 3], [0, 2]]` from its Gram matrix.
   (Austin, Exercise 7.4.6.2(b).)
2. *With the tool.* Find the singular values of the `2 × 3` matrix `[[1, 0, -1], [1, 1, 1]]`
   from the `2 × 2` matrix `AAᵀ`. Then check that `svd` rebuilds the matrix. (Austin,
   Activity 7.4.6.)
3. *Explain why.* For a symmetric matrix the singular values are the absolute values of the
   eigenvalues. Why? Check it on `[[1, 2], [2, 1]]`. (Austin, Exercise 7.4.6.9, and Example 7.4.5.)

The link under this block opens the REPL with the three matrices defined:

```scala mdoc:passthrough
lesson.show("A2 := [[2, 3], [0, 2]]", "A3 := [[1, 0, -1], [1, 1, 1]]", "A4 := [[1, 2], [2, 1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The singular values are `4` and `1`. The Gram matrix is `[[4, 6], [6, 13]]`, with trace
`17` and determinant `16`. So its eigenvalues solve `λ² - 17λ + 16 = 0`, and they are `16` and
`1`.

```scala mdoc:passthrough
lesson.show("transpose(A2) * A2", "eigen(transpose(A2) * A2)", "U2, S2, V2 := svd(A2)")
```

The eigenvalues of `A2` itself are `2` and `2`. The singular values are something else.

**2.** The singular values are `√3 ≈ 1.73205` and `√2 ≈ 1.41421`. The rows of the matrix are
orthogonal, so `AAᵀ` is diagonal with `2` and `3`. Its eigenvalues are the non-zero eigenvalues
of `AᵀA`:

```scala mdoc:passthrough
lesson.show("A3 * transpose(A3)", "U3, S3, V3 := svd(A3)", "U3 * S3 * transpose(V3) == A3")
```

**3.** The singular values of `[[1, 2], [2, 1]]` are `3` and `1`, the absolute values of its
eigenvalues `3` and `-1`. For a symmetric `A`, `AᵀA = A²`, whose eigenvalues are the squares
`λ²`. So `σ = √(λ²) = |λ|`. The order in which `eigen` lists them carries no meaning:

```scala mdoc:passthrough
lesson.show("eigen(A4)", "U4, S4, V4 := svd(A4)")
```

</details>

## Rank and the four subspaces

**Read:** Austin, [section 7.4](https://understandinglinearalgebra.org/sec-svd-intro.html),
subsections 7.4.3 and 7.4.4. Study them before going on.

**Key idea.**

- The rank of `A` is the number `r` of non-zero singular values.
- The full decomposition carries orthonormal bases of all four fundamental subspaces
  (Theorem 7.4.13). The first `r` columns of `U` span `Col(A)`, and the last `m - r` span
  `Nul(Aᵀ)`. The first `r` columns of `V` span `Col(Aᵀ)`, the row space, and the last `n - r`
  span `Nul(A)`.
- Three sizes of SVD are in use:
  - *full*, `svd(A, full)`: `U` is `m × m`, `Σ` is `m × n`, `V` is `n × n`;
  - *reduced*, Austin's (Proposition 7.4.15): it keeps only the `r` columns that belong to
    non-zero singular values, so `Σᵣ` is `r × r` and invertible;
  - *economy*, Leonardo's default `svd(A)`: it keeps `k = min(m, n)` columns, zero singular values
    included. It equals the reduced form only when `r = k`.
- **The usual trap: the null space lives in the last columns of `V` of the full decomposition.**
  The economy `V` of a wide matrix stops short of them.

What does a singular value of zero do? It is a stretch turned all the way down. The direction
`vᵢ` it acts on is flattened to nothing. So `vᵢ` lies in the null space, and the rank drops by
one.

![A DJ in sunglasses and headphones, in a T-shirt that reads Every matrix is a remix, works two turntables with a machine between them labelled Sigma, whose orange clamps stretch a record and whose two dials are labelled sigma 1 and sigma 2. A crowd cheers on the right. On the left a worried apprentice works a smaller copy of the same rig. The caption reads: Two decks, one stretch. That's the whole set. But... Hey, who dropped the bass into the null space?](LA%20-%2009A_2%20-%20Comic.png)

The two dials are the singular values: a dial turned to zero sends its part of the music into the
null space.

**Worked example.** Where is the null space of a wide matrix? Austin's Example 7.4.7 is a `2 × 3`
matrix. *Predict* its rank, and how many columns of the full `V` span its null space:

```scala mdoc:passthrough
lesson.show("B := [[2, -2, 1], [-4, -8, -8]]", "UB, SB, VB := svd(B)", "rank(B)",
            "UF, SF, VF := svd(B, full)", "nullspace(B)", "B * [[2], [1], [-2]] == zeros(2, 1)")
```

The singular values are `12` and `3`. Both are non-zero, so the rank is `2`. Now we can read the
four subspaces:

- `Col(B)` is spanned by both columns of `U`. That is all of ℝ², so `Nul(Bᵀ)` holds only `0`.
- The row space is spanned by the two columns of the economy `VB`.
- `Nul(B)` is spanned by the third column of the full `VF`, which is a multiple of `(2, 1, -2)`.

`nullspace` returns the same line. Its note offers the exact fractions `(-2/3, -1/3, 2/3)`, and
the last line checks `(2, 1, -2)` exactly. The economy `VB` has only two columns, so the null
space is not in it.

When the rank is smaller than `min(m, n)`, the economy and reduced forms differ. Austin's
Exercise 7.5.8.3 builds the rank-one matrix `uvᵀ` from `u = (2, -3)` and `v = (2, 0, 1)`.
*Predict* how many singular values `svd` shows. The right side of `P :=` holds no names, so its
echo is already the matrix ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("P := [[2], [-3]] * [[2, 0, 1]]", "P", "rank(P)", "U, S, V := svd(P)",
            "norm([[2], [-3]]) * norm([[2], [0], [1]])")
```

The economy `S` is `2 × 2`, and it keeps a zero singular value. Austin's reduced form keeps only
the first, `σ₁ = |u|·|v| = √65 ≈ 8.06226`, as the last line confirms. So `P = σ₁u₁v₁ᵀ`, with
`u₁` a multiple of `(2, -3)` and `v₁` a multiple of `(2, 0, 1)`. Note that these names `U`, `S`
and `V` replace those of the first cycle.

**Your turn.**

1. *By hand, then check.* For `[[1, 2, 1], [0, -1, 2]]`, find the singular values from `AAᵀ`,
   the rank, and a basis of the null space. (Austin, Exercise 7.4.6.1.)
2. *With the tool.* For `[[1, 0, -1], [2, 2, 0], [-1, 1, 2]]`, find the singular values and the
   rank. Find a vector spanning `Nul(A)` and one spanning `Nul(Aᵀ)`, and check both. (Austin,
   Exercise 7.4.6.5, which asks for `Nul(A)` and `Col(A)`.)
3. *Explain why.* Why is `rank(Aᵀ) = rank(A)` for every matrix? Check it on `B`. (Austin,
   Proposition 7.4.12.)

The link under this block opens the REPL with the matrices of exercises 1 and 2 defined:

```scala mdoc:passthrough
lesson.show("A5 := [[1, 2, 1], [0, -1, 2]]", "A6 := [[1, 0, -1], [2, 2, 0], [-1, 1, 2]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The singular values are `√6` and `√5`, the rank is `2`, and the null space is the line
through `(-5, 2, 1)`. The rows are orthogonal, so `AAᵀ = [[6, 0], [0, 5]]`. Elimination gives
`x₂ = 2x₃` from the second row and `x₁ = -5x₃` from the first, with `x₃` the free variable.
`nullspace` gives a unit multiple of that vector, and the last line checks it exactly:

```scala mdoc:passthrough
lesson.show("A5 * transpose(A5)", "U5, S5, V5 := svd(A5)", "rank(A5)", "nullspace(A5)",
            "A5 * [[-5], [2], [1]] == zeros(2, 1)")
```

**2.** The singular values are `3`, `√7 ≈ 2.64575` and `0`, so the rank is `2`. `Nul(A)` is the
line through `(1, -1, 1)`, which is the last column of `V6` up to scale. `Nul(Aᵀ)` is the line
through `(4, -1, 2)`, which is the last column of `U6` up to scale. The matrix is square, so the
economy and full forms coincide. By hand, the Gram matrix `[[6, 3, -3], [3, 5, 2], [-3, 2, 5]]`
has eigenvalues `9`, `7` and `0`.

```scala mdoc:passthrough
lesson.show("U6, S6, V6 := svd(A6)", "rank(A6)", "A6 * [[1], [-1], [1]] == zeros(3, 1)",
            "transpose(A6) * [[4], [-1], [2]] == zeros(3, 1)")
```

**3.** `Aᵀ = VΣᵀUᵀ` is a singular value decomposition of `Aᵀ`. It has the same non-zero singular
values, and the rank counts them. For `B`, both ranks are `2`:

```scala mdoc:passthrough
lesson.show("rank(transpose(B))")
```

</details>

## Recall

Close this page and write down, without looking:

1. how the singular values of `A` are found;
2. what `A = UΣVᵀ` says about each right singular vector;
3. where the four fundamental subspaces sit in the factors;
4. how the full, reduced and economy forms differ.

<details markdown="1">
<summary>Compare with</summary>

1. They are the square roots of the eigenvalues of `AᵀA`, largest first. The non-zero ones also
   come from `AAᵀ`.
2. `Avᵢ = σᵢuᵢ`. `A` sends each `vᵢ` to a multiple of `uᵢ`, and the unit circle to an ellipse.
3. Take the full form, with `r` non-zero singular values. The first `r` columns of `U` span
   `Col(A)`, and the rest span `Nul(Aᵀ)`. The first `r` columns of `V` span the row space, and the
   rest span `Nul(A)`.
4. Full: square `U` and `V`, and `Σ` of the shape of `A`. Reduced: only the `r` non-zero singular
   values. Economy (`svd(A)`): `min(m, n)` of them, zeros included.

</details>

## Mixed practice

1. Find the singular values of `[[4, 0, 0], [0, 0, 2]]` without computing `AᵀA`. (Austin,
   Exercise 7.4.6.2(c).)
2. Both eigenvalues of `[[1, 1], [0, 1]]` are `1`. Are its singular values `1` and `1` too?
3. A `10 × 7` matrix has `σ₇ = 4`. What are its rank and its null space, and what is the dimension
   of `Nul(Aᵀ)`? (Austin, Exercise 7.4.6.10(d).)
4. For the `B` of the worked example, is `BBᵀ` positive definite? Is `BᵀB`? Answer with `chol`
   (LA 08B).

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Use paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `4` and `2`. The rows are orthogonal, so `AAᵀ = [[16, 0], [0, 4]]`:

```scala mdoc:passthrough
lesson.show("U7, S7, V7 := svd([[4, 0, 0], [0, 0, 2]])")
```

**2.** No. They are `(1 + √5)/2 ≈ 1.61803` and `(√5 - 1)/2 ≈ 0.61803`. The Gram matrix
`[[1, 1], [1, 2]]` has eigenvalues `(3 ± √5)/2`. For a matrix that is not symmetric, eigenvalues
and singular values are unrelated in general:

```scala mdoc:passthrough
lesson.show("eigen([[1, 1], [0, 1]])", "U8, S8, V8 := svd([[1, 1], [0, 1]])")
```

**3.** The rank is `7`, because all seven singular values are at least `σ₇ = 4 > 0`. So the
columns are independent, and `Nul(A)` is only `0`. `Nul(Aᵀ)` has dimension `10 - 7 = 3`.

**4.** `BBᵀ` is positive definite, and `BᵀB` is not. `BBᵀ = [[9, 0], [0, 144]]`. Its eigenvalues,
`144` and `9`, are the squares of the singular values, so `chol` returns a factor. `BᵀB` is
`3 × 3` with rank `2`, so it has the eigenvalue `0`. It is semidefinite but not definite, and
`chol` comes back as the call itself ([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)):

```scala mdoc:passthrough
lesson.show("B * transpose(B)", "chol(B * transpose(B))", "chol(transpose(B) * B)")
```

</details>

## More practice

Try Austin's exercises at the end of
[section 7.4](https://understandinglinearalgebra.org/sec-svd-intro.html), in subsection 7.4.6,
especially 2(a), 2(d), 3, 4, 6, 7 and 11. Then try Nicholson's
[8.6 exercises](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.06%3A_The_Singular_Value_Decomposition/8.6E%3A_The_Singular_Value_Decomposition_Exercises).

## Next

This lesson built the decomposition, and [LA 09B](../09b/) uses it. It covers least squares and
the pseudoinverse, the best low-rank approximation, and the condition number.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Examples 7.4.4, 7.4.5 and 7.4.7, Activity 7.4.6, Theorems 7.4.8 and 7.4.13, Propositions 7.4.9,
7.4.12 and 7.4.15, Exercises 7.4.6.1, 7.4.6.2(b) and (c), 7.4.6.5, 7.4.6.9 and 7.4.6.10(d), and
Exercise 7.5.8.3. **Changes:** the computations are done with Leonardo where the book uses Sage,
the prose is this course's own, and exercise 7.4.6.5 also asks for `Nul(Aᵀ)`. No passage of the
book is reproduced. The warm-up and mixed practice 2 and 4 are the course's own. The two pictures
were made with an image generator from the course's own prompts. The stick-figure alternative of
the first is set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
