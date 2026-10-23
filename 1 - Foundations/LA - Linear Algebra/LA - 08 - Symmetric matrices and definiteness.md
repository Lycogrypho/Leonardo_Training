---
title: "LA 08 - Symmetric matrices and definiteness"
permalink: /la/08/
nav_order: 8
---

# LA 08 - Symmetric matrices and definiteness

**Goal:** diagonalise a symmetric matrix with an orthonormal basis, read a quadratic form's
largest and smallest values off its eigenvalues, and classify a matrix as positive definite,
semidefinite or indefinite.

**Reading.** Austin, *Understanding Linear Algebra*, sections 7.1 and 7.2; Kuttler, *A First
Course in Linear Algebra*, chapter 7; Nicholson, *Linear Algebra with Applications*, chapter 8.
The books derive the theory; this lesson computes it.

**You will use:** `transpose`, `dot`, `eigen`, `expand`, `chol`, `det`, `hessian`, `stationary`
and `convex`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## Symmetric matrices

A matrix is **symmetric** when `A = Aᵀ` (Austin, Definition 7.1.7).  Its eigenvectors for
different eigenvalues are orthogonal, so it can be diagonalised by an **orthogonal** matrix `Q`,
whose inverse is its transpose: `A = QDQᵀ`.  Austin's Example 7.1.8:

```scala mdoc:passthrough
lesson.show("exact on", "A := [[-2, 36], [36, -23]]", "transpose(A) == A",
            "v1 := [[4], [3]]", "v2 := [[3], [-4]]", "A * v1 == 25*v1", "A * v2 == -50*v2",
            "dot(v1, v2)", "Q := (1/5) * hcat(v1, v2)", "transpose(Q) * Q == eye(2)",
            "Q * [[25, 0], [0, -50]] * transpose(Q) == A")
```

The eigenvectors have length 5, so dividing by 5 makes them orthonormal and `Q` orthogonal.  The
**spectral theorem** says the converse as well: a matrix can be diagonalised by an orthogonal
matrix only if it is symmetric (Theorem 7.1.11).

## Quadratic forms

A symmetric `A` defines the **quadratic form** `q(x) = x · (Ax)` (Definition 7.2.4).  Austin's
Example 7.2.3:

```scala mdoc:passthrough
lesson.show("B := [[1, 2], [2, 1]]", "x := [[x1], [x2]]", "expand dot(x, B * x)",
            "dot([[1], [1]], B * [[1], [1]])")
```

The off-diagonal entry `2` appears twice in `x₁x₂`, which is why it reads `4x₁x₂`.  On unit
vectors the largest value of `q` is the largest eigenvalue, reached along its eigenvector, and the
smallest is the smallest (Proposition 7.2.8).  For a vector of any length, dividing by `u · u`
rescales it to the unit case.  Austin's Example 7.2.7:

```scala mdoc:passthrough
lesson.show("unset x", "F := [[-7, -6], [-6, 2]]", "eigen(F)",
            "u1 := [[1], [-2]]", "u2 := [[2], [1]]", "dot(u1, F * u1) / dot(u1, u1)",
            "dot(u2, F * u2) / dot(u2, u2)", "dot([[1], [0]], F * [[1], [0]])")
```

The form reaches `5` along `(1, -2)` and `-10` along `(2, 1)`; every other direction, such as
`(1, 0)`, gives a value in between.

## Definiteness

A symmetric `A` is **positive definite** when `q(x) > 0` for every non-zero `x`, **positive
semidefinite** when `q(x) ≥ 0`, **negative definite** when `q(x) < 0`, and **indefinite** when `q`
takes both signs (Definition 7.2.14).  The signs of the eigenvalues decide it (Proposition
7.2.16).  `chol`, the Cholesky factor `A = LLᵀ`, exists exactly for the positive definite
matrices, so its refusal is a test:

```scala mdoc:passthrough
lesson.show("G := [[4, 2], [2, 5]]", "eigen(G)", "L := chol(G)", "L", "L * transpose(L) == G",
            "eigen(B)", "chol(B)")
```

`G` has two positive eigenvalues and the Cholesky factor `[[2, 0], [1, 2]]`; `B` has `3` and `-1`,
is indefinite, and `chol` stays unevaluated.  A semidefinite matrix is refused as well: `HᵀH` is always positive
semidefinite, and definite only when `H` has independent columns (Austin, Exercise 7.2.5.7):

```scala mdoc:passthrough
lesson.show("H := [[-2, 1], [4, -2], [2, -1]]", "N := transpose(H) * H", "N", "eigen(N)", "chol(N)",
            "H * [[1], [2]]")
```

## The second-derivative test

At a stationary point of a function of several variables, the matrix of second derivatives, the
**Hessian**, is symmetric, and its definiteness decides the point: positive definite gives a local
minimum, negative definite a maximum, indefinite a saddle (Proposition 7.2.18).  Austin's Activity
7.2.17:

```scala mdoc:passthrough
lesson.show("f := 2*x^3 - 6*x*y + 3*y^2", "stationary(f, x, y)", "hessian(f, x, y)",
            "eigen([[12, -6], [-6, 6]])")
```

At `(1, 1)` the Hessian is `[[12, -6], [-6, 6]]`, with two positive eigenvalues: a minimum.  At
`(0, 0)` it is `[[0, -6], [-6, 6]]`, whose determinant `-36` is negative, so its eigenvalues
have opposite signs: a saddle.

The same idea makes a quadratic form a **convex** function exactly when its matrix is positive
semidefinite; `convex` proves or refutes it:

```scala mdoc:passthrough
lesson.show("convex(4*x^2 + 4*x*y + 5*y^2, x, y)", "convex(x^2 + 4*x*y + y^2, x, y)")
```

The first form is `G`'s, the second `B`'s.

## Exercises

1. Orthogonally diagonalise `[[1, 2, 2], [2, 1, 2], [2, 2, 1]]`, whose eigenvalues are `5`, `-1`
   and `-1`.  (Austin, Exercise 7.1.5.2.)
2. Find the largest and smallest values of `q = 3x₁² - 4x₁x₂ + 6x₂²` on unit vectors.
   (Exercise 7.2.5.2.)
3. Is `[[4, -3, -3], [-3, 4, -3], [-3, -3, 4]]` positive definite?  (Exercise 7.2.5.4.)
4. Classify the stationary points of `f = x⁴ + y⁴ - 4xy`.  (Exercise 7.2.5.9(b).)

<details markdown="1">
<summary>Solutions</summary>

**1.**

```scala mdoc:passthrough
lesson.show("A := [[1, 2, 2], [2, 1, 2], [2, 2, 1]]", "w1 := [[1], [1], [1]]", "w2 := [[1], [-1], [0]]",
            "w3 := [[1], [1], [-2]]", "A * w1 == 5*w1", "A * w2 == -w2", "A * w3 == -w3",
            "dot(w1, w2)", "dot(w1, w3)", "dot(w2, w3)")
```

The three vectors are eigenvectors and pairwise orthogonal; divided by their lengths `√3`, `√2`
and `√6` they are the columns of `Q`, with `D = diag(5, -1, -1)`.

**2.**

```scala mdoc:passthrough
lesson.show("A := [[3, -2], [-2, 6]]", "z := [[z1], [z2]]", "expand dot(z, A * z)", "eigen(A)",
            "A * [[1], [-2]] == 7*[[1], [-2]]", "A * [[2], [1]] == 2*[[2], [1]]")
```

The largest value is `7`, along `(1, -2)/√5`, and the smallest `2`, along `(2, 1)/√5`.

**3.**

```scala mdoc:passthrough
lesson.show("A := [[4, -3, -3], [-3, 4, -3], [-3, -3, 4]]", "eigen(A)", "chol(A)")
```

No: the eigenvalue `-2` makes it indefinite, and `chol` refuses it.

**4.**

```scala mdoc:passthrough
lesson.show("g := x^4 + y^4 - 4*x*y", "stationary(g, x, y)")
```

</details>

## Sources and licence

The worked examples and exercises take their numbers from Austin, *Understanding Linear Algebra*
(CC BY 4.0): Examples 7.1.8, 7.2.3 and 7.2.7, Activity 7.2.17, Exercises 7.1.5.2, 7.2.5.2,
7.2.5.4, 7.2.5.5, 7.2.5.7 and 7.2.5.9, Definitions 7.1.7, 7.2.4 and 7.2.14, Propositions 7.2.8,
7.2.16 and 7.2.18, and Theorem 7.1.11.  **Changes:** the examples are computed with Leonardo where
the book uses Sage, definiteness is also tested by the Cholesky factor and by `convex`, and the
prose is this course's own; no passage of the book is reproduced.

*Checked against the next Leonardo release: `dot`, `size` and the comparison of exact matrices
arrive with it.*
