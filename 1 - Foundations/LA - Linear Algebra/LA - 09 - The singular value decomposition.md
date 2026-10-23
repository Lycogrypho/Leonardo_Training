---
title: "LA 09 - The singular value decomposition"
permalink: /la/09/
nav_order: 9
---

# LA 09 - The singular value decomposition

**Goal:** write any matrix as `UΣVᵀ`, read its rank and its four fundamental subspaces from the
factors, and use them for least squares, the pseudoinverse, the best low-rank approximation and
the condition number.

**Reading.** Austin, *Understanding Linear Algebra*, sections 7.4 and 7.5; Kuttler, *A First
Course in Linear Algebra*, chapter 7; Nicholson, *Linear Algebra with Applications*, chapter 8.
The books derive the theory; this lesson computes it.

**You will use:** `svd`, `transpose`, `eigen`, `rank`, `nullspace`, `pinv`, `regress`, `norm`, `cond`
and `inv`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## Singular values

The **Gram matrix** `G = AᵀA` is symmetric and positive semidefinite, so lesson 08 diagonalises it
with non-negative eigenvalues.  Their square roots are the **singular values** of `A`, and the
orthonormal eigenvectors `vᵢ` of `G` are its **right singular vectors**; `Avᵢ = σᵢuᵢ` defines the
**left** ones.  Austin's Example 7.4.4:

```scala mdoc:passthrough
lesson.show("exact on", "A := [[1, 2], [-1, 2]]", "transpose(A) * A", "U, S, V := svd(A)",
            "U * S * transpose(V) == A")
```

`G` is diagonal with `8` and `2`, so the singular values are `√8` and `√2`.  `svd` computes the
factors in floating point — square roots of a general matrix are not rational — and `A = UΣVᵀ`
holds to the display precision.  Every matrix has such a decomposition, rectangular ones included
(Theorem 7.4.8).

## Rank and the four subspaces

The number of non-zero singular values is the rank, and the factors carry orthonormal bases for
the four fundamental subspaces: the first `r` columns of `U` span `Col(A)`, the last columns of `V`
span `Nul(A)` (Theorem 7.4.13).  Austin's Example 7.4.7, a `2 × 3` matrix:

```scala mdoc:passthrough
lesson.show("B := [[2, -2, 1], [-4, -8, -8]]", "U2, S2, V2 := svd(B)", "rank(B)",
            "U3, S3, V3 := svd(B, full)", "S3", "nullspace(B)", "B * [[2], [1], [-2]] == zeros(2, 1)")
```

The singular values are `12` and `3`.  `svd(B)` is the reduced decomposition (Proposition 7.4.15),
keeping only what the rank needs; `svd(B, full)` completes `V` to a `3 × 3` orthogonal matrix,
whose last column, a multiple of `(2, 1, -2)`, spans the null space — `nullspace` reads it off
the same decomposition.

## Least squares and the pseudoinverse

With the reduced decomposition `A = UᵣΣᵣVᵣᵀ`, the least-squares solution of `Ax = b` is
`x̂ = VᵣΣᵣ⁻¹Uᵣᵀb`, and `A⁺ = VᵣΣᵣ⁻¹Uᵣᵀ` is the **pseudoinverse** (Proposition 7.5.3).  Austin's
Activity 7.5.2, a line through three points:

```scala mdoc:passthrough
lesson.show("X := [[1, 0], [1, 1], [1, 2]]", "y := [[-1], [3], [6]]", "pinv(X) * y", "regress(X, y)",
            "inv(transpose(X) * X) * transpose(X) * y")
```

The three routes agree on `(-5/6, 7/2)`.  The pseudoinverse also answers when the columns are
dependent, where `AᵀA` has no inverse: it then gives the **shortest** least-squares solution.

```scala mdoc:passthrough
lesson.show("K := [[1, 1], [1, 1]]", "inv(K)", "pinv(K)", "pinv(K) * [[2], [2]]")
```

## The best low-rank approximation

Keeping the `k` largest singular values gives `Aₖ = σ₁u₁v₁ᵀ + … + σₖuₖvₖᵀ`, of rank `k`, the
closest matrix of that rank to `A`; the 2-norm of the error is the first singular value left out
(Austin, section 7.5.3).  Activity 7.5.4 builds `A` from its factors:

```scala mdoc:passthrough
lesson.show("H := (1/2) * [[1, 1, 1, 1], [1, 1, -1, -1], [1, -1, 1, -1], [1, -1, -1, 1]]",
            "W := (1/2) * [[1, 1, 1, 1], [1, -1, -1, 1], [-1, -1, 1, 1], [-1, 1, -1, 1]]",
            "M := H * [[500, 0, 0, 0], [0, 100, 0, 0], [0, 0, 20, 0], [0, 0, 0, 4]] * transpose(W)",
            "h1 := submatrix(H, 1, 4, 1, 1)", "w1 := submatrix(W, 1, 4, 1, 1)",
            "M1 := 500 * h1 * transpose(w1)", "rank(M1)", "norm(M - M1)", "norm(M)")
```

`M₁` has rank 1, and the error `M - M₁` has norm `100`, the second singular value; the norm of `M`
itself is the first, `500`.  Image compression is this idea at scale: a picture's matrix is stored
as a few singular triples.

## The condition number

The ratio `σ₁/σₙ` of the largest to the smallest singular value is the **condition number**: how
much a relative change in `b` can be magnified in the solution of `Ax = b`.  Austin's Exercise
7.5.8.8:

```scala mdoc:passthrough
lesson.show("C := [[1.0001, 1], [1, 1]]", "cond(C)", "inv(C) * [[2.0001], [2]]", "inv(C) * [[2], [2.0001]]")
```

A change of `10⁻⁴` in `b` moves the solution from `(1, 1)` to `(-1, 3.0001)`: the condition number
of about `4·10⁴` is the warning.

## Exercises

1. Find the singular values, the rank and a basis of the null space of `[[1, 2, 1], [0, -1, 2]]`.
   (Austin, Exercise 7.4.6.1.)
2. Find the singular values of `[[2, 3], [0, 2]]`.  (Exercise 7.4.6.2(b).)
3. Check that `|det A|` is the product of the singular values for `A = [[1, 2], [-1, 2]]`.
   (Exercise 7.4.6.8.)
4. Fit `y = β₀ + β₁x + β₂x²` to `(0, 1)`, `(1, 0)`, `(2, 1.5)`, `(3, 4)`, `(4, 8)`.  (Exercise
   7.5.8.2.)
5. What are the rank and the singular values of `uvᵀ` for `u = (2, -3)` and `v = (2, 0, 1)`?
   (Exercise 7.5.8.3.)

<details markdown="1">
<summary>Solutions</summary>

**1.**

```scala mdoc:passthrough
lesson.show("A := [[1, 2, 1], [0, -1, 2]]", "A * transpose(A)", "U, S, V := svd(A)", "rank(A)",
            "A * [[-5], [2], [1]] == zeros(2, 1)")
```

`AAᵀ` is diagonal with `6` and `5`, so the singular values are `√6` and `√5`; the rank is 2, and
the null space is the line through `(-5, 2, 1)`.

**2.**

```scala mdoc:passthrough
lesson.show("A := [[2, 3], [0, 2]]", "transpose(A) * A", "eigen(transpose(A) * A)", "U, S, V := svd(A)")
```

The Gram matrix has the eigenvalues `16` and `1`, so the singular values are `4` and `1`.

**3.**

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [-1, 2]]", "det(A)", "U, S, V := svd(A)", "at(S, 1, 1) * at(S, 2, 2)")
```

**4.**

```scala mdoc:passthrough
lesson.show("X := [[1, 0, 0], [1, 1, 1], [1, 2, 4], [1, 3, 9], [1, 4, 16]]", "y := [[1], [0], [1.5], [4], [8]]",
            "pinv(X) * y", "regress(X, y)")
```

**5.**

```scala mdoc:passthrough
lesson.show("P := [[2], [-3]] * [[2, 0, 1]]", "P", "rank(P)", "U, S, V := svd(P)", "norm([[2], [-3]]) * norm([[2], [0], [1]])")
```

</details>

## Sources and licence

The worked examples and exercises take their numbers from Austin, *Understanding Linear Algebra*
(CC BY 4.0): Examples 7.4.4 and 7.4.7, Activities 7.5.2 and 7.5.4, Exercises 7.4.6.1, 7.4.6.2,
7.4.6.8, 7.5.8.2, 7.5.8.3 and 7.5.8.8, Theorems 7.4.8 and 7.4.13, and Propositions 7.4.15 and
7.5.3.  **Changes:** the examples are computed with Leonardo where the book uses Sage, and the
prose is this course's own; no passage of the book is reproduced.

*Checked against the next Leonardo release: `norm` and the comparison of exact matrices arrive
with it.*
