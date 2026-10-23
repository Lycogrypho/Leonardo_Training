---
title: "LA 06 - Eigenvalues and eigenvectors"
permalink: /la/06/
nav_order: 6
---

# LA 06 - Eigenvalues and eigenvectors

**Goal:** find the directions a matrix only stretches, from the characteristic equation by hand
and with `eigen` and `eig` by machine, and check them against the trace and the determinant.

**Reading.** Austin, *Understanding Linear Algebra*, sections 4.1, 4.2 and 5.2; Kuttler, *A First
Course in Linear Algebra*, chapter 7; Nicholson, *Linear Algebra with Applications*, chapter 3.
The books derive the theory; this lesson computes it.

**You will use:** `det`, `eye`, `solve`, `rank`, `size`, `eigen`, `eig`, `trace`, `dot` and
`norm`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## Eigenvectors

An **eigenvector** of a square matrix `A` is a non-zero vector `v` that `A` only scales:
`A v = λ v` for some number `λ`, the **eigenvalue** (Austin, Definition 4.1.2).  Austin's Example
4.1.3:

```scala mdoc:passthrough
lesson.show("exact on", "A := [[7, 6], [6, -2]]", "v := [[2], [1]]", "w := [[-1], [2]]",
            "A * v", "A * v == 10*v", "A * w == -5*w", "A * [[1], [0]]")
```

`v` is stretched by 10 and `w` flipped and stretched by 5; `(1, 0)` is sent to `(7, 6)`, which is
not a multiple of it, so it is not an eigenvector.

## The characteristic equation

`A v = λ v` with `v ≠ 0` says that `A - λI` has a non-zero null vector, so it is not invertible
and its determinant is zero.  The eigenvalues are the roots of the **characteristic equation**
`det(A - λI) = 0` (Activity 4.2.2).  Austin's Example 4.2.3:

```scala mdoc:passthrough
lesson.show("B := [[-4, 4], [-12, 10]]", "expand det(B - lambda*eye(2))",
            "solve(det(B - lambda*eye(2)) = 0, lambda)")
```

Each eigenvalue's **eigenspace** is the null space of `B - λI`, found by elimination as in
lesson 04; one equation remains for each eigenvalue here (Example 4.2.7):

```scala mdoc:passthrough
lesson.show("rank(B - 4*eye(2))", "rank(B - 2*eye(2))",
            "B * [[1], [2]] == 4*[[1], [2]]", "B * [[2], [3]] == 2*[[2], [3]]")
```

For a **triangular** matrix `det(A - λI)` is the product of the diagonal entries less `λ`, so the
eigenvalues are the diagonal (Example 4.2.5).  `eigen` lists the eigenvalues numerically:

```scala mdoc:passthrough
lesson.show("T := [[4, 2, 3], [0, -2, -1], [0, 0, 3]]", "eigen(T)")
```

## Multiplicity and the dimension of an eigenspace

A root repeated `m` times has **multiplicity** `m`, and its eigenspace has dimension between `1`
and `m` (Proposition 4.2.12).  The two ends occur in Austin's Examples 4.2.13 and 4.2.14:

```scala mdoc:passthrough
lesson.show("C := [[-1, 0], [0, -1]]", "expand det(C - lambda*eye(2))",
            "size(C, 2) - rank(C + eye(2))",
            "F := [[1, 1], [-1, 3]]", "expand det(F - lambda*eye(2))",
            "size(F, 2) - rank(F - 2*eye(2))")
```

Both have one eigenvalue of multiplicity 2.  For `C` its eigenspace is the whole plane; for `F`
it is a line, so `F` has no basis of eigenvectors.  `eig` returns the eigenvectors as the columns
of `V` beside the eigenvalues on the diagonal of `D`, with `A V = V D`:

```scala mdoc:passthrough
lesson.show("V, D := eig(B)", "B * V == V * D", "eig(F)")
```

The columns of `V` are `(1, 2)` and `(2, 3)` scaled to length 1.  For `F` there is no `V` to return, and `eig` stays unevaluated; lesson 07 returns to such matrices.

## Complex eigenvalues

A real matrix can have no real eigenvalue at all.  A rotation by a quarter turn leaves no
direction in place, and its characteristic equation is `λ² + 1 = 0` (Activity 4.2.2):

```scala mdoc:passthrough
lesson.show("R := [[0, -1], [1, 0]]", "expand det(R - lambda*eye(2))", "eigen(R)")
```

The eigenvalues of a real matrix that are not real come in **conjugate pairs**, `a ± bi`, because
the characteristic polynomial has real coefficients.

## Trace, determinant and eigenvalues

Setting `λ = 0` in `det(A - λI) = (λ₁ - λ)…(λₙ - λ)` shows that the **determinant is the product
of the eigenvalues** (Exercise 4.2.7.6); comparing the `λⁿ⁻¹` coefficients shows that the
**trace is their sum**:

```scala mdoc:passthrough
lesson.show("G := [[2, 0, 0], [-1, -3, 0], [3, 1, -2]]", "eigen(G)", "det(G)", "trace(G)")
```

## Finding an eigenvector by iteration

A computer does not solve the characteristic equation: past degree 4 there is no formula, and the
roots of a polynomial are sensitive to its coefficients.  The simplest numerical idea is the
**power method** (Austin, section 5.2): multiplying any starting vector by `A` again and again
turns it towards the eigenvector of the eigenvalue largest in absolute value, because that
component grows fastest.  For Example 5.2.3:

```scala mdoc:passthrough
lesson.show("H := [[2, 1], [1, 2]]", "x := H^10 * [[1], [0]]", "x / norm(x)",
            "dot(x, H * x) / dot(x, x)")
```

The direction approaches `(1, 1)` and the ratio `x·Hx / x·x` approaches the eigenvalue `3`; the
other component shrinks by `1/3` at every step.  `eigen` uses a refinement of the same idea, the
`QR` iteration.

## Exercises

1. Show that `(2, 1)` and `(1, 1)` are eigenvectors of `[[8, -10], [5, -7]]` and find their
   eigenvalues.  (Austin, Exercise 4.1.5.1.)
2. Find the characteristic polynomial, the eigenvalues and the eigenvectors of
   `[[-1, 2], [2, 2]]`.  (Exercise 4.2.7.1(d) and 4.2.7.2(d).)
3. `[[-5, -2, -6], [-2, -2, -4], [2, 1, 2]]` has the characteristic polynomial
   `(-2 - λ)²(-1 - λ)`.  Is there a basis of eigenvectors?  (Activity 4.2.18.)
4. Find the eigenvalues of `[[0.4, 0.3], [0.6, 0.7]]` and the vector that `A^k (0, 1)` approaches.
   (Exercise 4.2.7.8.)
5. Why does the power method not settle for `[[0, -1], [-4, 0]]`?  (Exercise 5.2.5.4.)

<details markdown="1">
<summary>Solutions</summary>

**1.**

```scala mdoc:passthrough
lesson.show("A := [[8, -10], [5, -7]]", "A * [[2], [1]]", "A * [[1], [1]]")
```

`(6, 3)` is 3 times `(2, 1)` and `(-2, -2)` is -2 times `(1, 1)`: the eigenvalues are 3 and -2.

**2.**

```scala mdoc:passthrough
lesson.show("A := [[-1, 2], [2, 2]]", "expand det(A - lambda*eye(2))",
            "solve(det(A - lambda*eye(2)) = 0, lambda)",
            "A * [[1], [2]] == 3*[[1], [2]]", "A * [[-2], [1]] == -2*[[-2], [1]]")
```

**3.**

```scala mdoc:passthrough
lesson.show("A := [[-5, -2, -6], [-2, -2, -4], [2, 1, 2]]",
            "size(A, 2) - rank(A + 2*eye(3))", "size(A, 2) - rank(A + eye(3))")
```

No: both eigenspaces are lines, and two lines cannot hold three independent vectors.  The
eigenvalue `-2` has multiplicity 2 but an eigenspace of dimension 1.

**4.**

```scala mdoc:passthrough
lesson.show("A := [[0.4, 0.3], [0.6, 0.7]]", "eigen(A)", "A^30 * [[0], [1]]")
```

The eigenvalues are 1 and 0.1; the component along the second eigenvector shrinks by a factor
of ten at every step, and what remains is `(1/3, 2/3)`, an eigenvector for 1.

**5.**

```scala mdoc:passthrough
lesson.show("A := [[0, -1], [-4, 0]]", "eigen(A)", "A * [[1], [0]]", "A^2 * [[1], [0]]")
```

The eigenvalues 2 and -2 have the same absolute value, so neither component outgrows the other:
the iterates alternate between the two axes, `(0, -4)` and `(4, 0)`, and never turn towards one
direction.

</details>

## Sources and licence

The worked examples and exercises take their numbers from Austin, *Understanding Linear Algebra*
(CC BY 4.0): Examples 4.1.3, 4.2.3, 4.2.5, 4.2.7, 4.2.13, 4.2.14 and 5.2.3, Activities 4.2.2 and
4.2.18, Exercises 4.1.5.1, 4.2.7.1, 4.2.7.2, 4.2.7.6, 4.2.7.8 and 5.2.5.4, Definition 4.1.2, and
Proposition 4.2.12.  **Changes:** the examples are computed with Leonardo where the book uses
Sage, eigenspace dimensions are read from the rank, and the prose is this course's own; no passage
of the book is reproduced.

*Checked against the next Leonardo release: `trace`, `norm`, `dot` and `size` arrive with it.*
