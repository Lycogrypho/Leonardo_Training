---
title: "LA 04 - Subspaces, rank and null space"
permalink: /la/04/
nav_order: 4
---

# LA 04 - Subspaces, rank and null space

**Goal:** describe the two subspaces a matrix carries — its column space and its null space — by
bases, count their dimensions with the rank, and check that they add up to the number of
columns.

**Reading.** Austin, *Understanding Linear Algebra*, sections 2.3, 2.4, 3.2 and 3.5; Kuttler, *A
First Course in Linear Algebra*, chapter 4; Nicholson, *Linear Algebra with Applications*, chapter
5.  The books derive the theory; this lesson computes it.

**You will use:** `rank`, `submatrix`, `solveSystem`, `zeros`, `size`, `nullspace`, `orth` and
`norm`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## The column space and the rank

The **column space** `Col(A)` is the span of the columns of `A`: every vector `A*x` can reach.  Its
dimension is the **rank**, the number of pivots elimination finds (Austin, Definition 3.5.11 and
Proposition 3.5.12).  Austin's Example 3.5.10 has five columns in three-dimensional space:

```scala mdoc:passthrough
lesson.show("exact on", "A := [[2, 0, -4, -6, 0], [-4, -1, 7, 11, 2], [0, -1, -1, -1, 2]]", "rank(A)")
```

Rank 2: the five columns span only a plane.  The first two columns already have rank 2, so they
are a basis of the plane, and the other three are combinations of them:

```scala mdoc:passthrough
lesson.show("v1 := submatrix(A, 1, 3, 1, 1)", "v2 := submatrix(A, 1, 3, 2, 2)",
            "rank(hcat(v1, v2))",
            "submatrix(A, 1, 3, 3, 3) == -2*v1 + v2", "submatrix(A, 1, 3, 4, 4) == -3*v1 + v2",
            "submatrix(A, 1, 3, 5, 5) == -2*v2")
```

Those three relations are not an accident of this example: each is a way of writing zero as a
combination of the columns, which is exactly what the null space collects.

## The null space

The **null space** `Nul(A)` is the set of all `x` with `A*x = 0` (Definition 3.5.13).  The third
row of `A` is twice the first plus the second, so two equations remain, with the pivot
unknowns `x1`, `x2` and the free unknowns `x3`, `x4`, `x5`.  Solving for the pivot unknowns
describes every solution; `expand` collects the terms of each answer:

```scala mdoc:passthrough
lesson.show("submatrix(A, 3, 3, 1, 5) == 2*submatrix(A, 1, 1, 1, 5) + submatrix(A, 2, 2, 1, 5)",
            "expand solveSystem([[2*x1 - 4*x3 - 6*x4 = 0], [-4*x1 - x2 + 7*x3 + 11*x4 + 2*x5 = 0]], x1, x2)")
```

Setting one free unknown to `1` and the others to `0` in turn gives three solutions, and every
solution is a combination of them: they are a basis of `Nul(A)` (Example 3.5.15).

```scala mdoc:passthrough
lesson.show("w1 := [[2], [-1], [1], [0], [0]]", "w2 := [[3], [-1], [0], [1], [0]]", "w3 := [[0], [2], [0], [0], [1]]",
            "A * w1 == zeros(3, 1)", "A * w2 == zeros(3, 1)", "A * w3 == zeros(3, 1)",
            "rank(hcat(w1, w2, w3))")
```

The first basis vector is the relation `2 v1 - v2 + v3 = 0` from the previous section, read as a
vector of weights.

## Rank plus nullity

The column space here has dimension `2` and the null space dimension `3`, the number of basis
vectors `w1`, `w2`, `w3`.  `size(M, 2)` counts the columns of a matrix, so the sum can be checked
against the number of columns of `A`:

```scala mdoc:passthrough
lesson.show("size(A, 2)", "rank(A) + size(hcat(w1, w2, w3), 2) == size(A, 2)")
```

That holds for every matrix (Proposition 3.5.17): each column is either a pivot column, counted
by the rank, or a free one, contributing a basis vector of the null space.

`nullspace` and `orth` compute bases of the two subspaces numerically, by the singular value
decomposition of lesson 09.  Their vectors are orthonormal rather than the tidy ones above, and
in decimals, but they span the same spaces, so their numbers of columns are the dimensions:

```scala mdoc:passthrough
lesson.show("N := nullspace(A)", "size(N, 2)", "size(orth(A), 2)", "norm(A * N)")
```

`A*N` is the zero matrix up to rounding, as a basis of the null space must give.

## Independent columns and invertible matrices

Columns are **linearly independent** when the only combination giving zero is the trivial one,
that is, when the null space holds only the zero vector.  Then every column is a pivot column
and the rank is the number of columns.  `nullspace` answers `false` when there is no non-zero
vector to return (Austin, Activity 3.5.9):

```scala mdoc:passthrough
lesson.show("B := [[1, 3, -1], [-2, 0, -4], [1, 2, 0]]", "rank(B)",
            "submatrix(B, 1, 3, 3, 3) == 2*submatrix(B, 1, 3, 1, 1) - submatrix(B, 1, 3, 2, 2)",
            "C := [[1, 3, -1], [-2, 0, -4], [1, 2, 1]]", "rank(C)", "nullspace(C)", "det(C)")
```

`B` has rank 2: its third column is twice the first minus the second.  `C`, which differs from `B`
in one entry, has rank 3: its columns are independent, and
for a square matrix that is the same as being invertible (lesson 03): the column space is all of
three-dimensional space and the null space is only zero.

## Exercises

1. For `A = [[2, -1, 2, 3], [1, 0, 0, 2], [-2, 2, -4, -2]]`, find the rank, a basis of the column
   space among the columns, and a basis of the null space.  (Austin, Preview Activity 3.5.1.)
2. Find a basis of the null space of `[[1, 3, -1, 2], [-2, 0, -4, 2], [1, 2, 0, 1]]` and check rank
   plus nullity.  (Activity 3.5.14.)
3. What is the column space of `[[-2, -4, 0, 6], [1, 2, 0, -3]]`?  (Activity 3.5.9.)
4. Are `(1, 2, 0)`, `(0, 1, 3)` and `(1, 3, 3)` linearly independent?

<details markdown="1">
<summary>Solutions</summary>

**1.**

```scala mdoc:passthrough
lesson.show("A := [[2, -1, 2, 3], [1, 0, 0, 2], [-2, 2, -4, -2]]", "rank(A)",
            "v1 := submatrix(A, 1, 3, 1, 1)", "v2 := submatrix(A, 1, 3, 2, 2)", "rank(hcat(v1, v2))",
            "submatrix(A, 1, 3, 3, 3) == -2*v2", "submatrix(A, 1, 3, 4, 4) == 2*v1 + v2",
            "A * [[0], [2], [1], [0]] == zeros(3, 1)", "A * [[-2], [-1], [0], [1]] == zeros(3, 1)",
            "rank(hcat([[0], [2], [1], [0]], [[-2], [-1], [0], [1]]))")
```

Rank 2, so the first two columns are a basis of the column space; two independent solutions of
`A*x = 0` are a basis of the null space, since `4 - 2 = 2`.

**2.**

```scala mdoc:passthrough
lesson.show("A := [[1, 3, -1, 2], [-2, 0, -4, 2], [1, 2, 0, 1]]", "rank(A)",
            "A * [[-2], [1], [1], [0]] == zeros(3, 1)", "A * [[1], [-1], [0], [1]] == zeros(3, 1)",
            "size(nullspace(A), 2)", "rank(A) + size(nullspace(A), 2) == size(A, 2)")
```

The two solutions are independent, neither being a multiple of the other, so they are a basis:
rank 2 plus nullity 2 is the four columns.

**3.** Rank 1: every column is a multiple of `(-2, 1)`, so the column space is the line through it.

```scala mdoc:passthrough
lesson.show("rank([[-2, -4, 0, 6], [1, 2, 0, -3]])")
```

**4.** No: the rank is 2, not 3, and the third vector is the sum of the other two.

```scala mdoc:passthrough
lesson.show("rank(hcat([[1], [2], [0]], [[0], [1], [3]], [[1], [3], [3]]))",
            "[[1], [2], [0]] + [[0], [1], [3]] == [[1], [3], [3]]")
```

</details>

## Sources and licence

The worked examples and exercises take their numbers from Austin, *Understanding Linear Algebra*
(CC BY 4.0): Examples 3.5.10 and 3.5.15, Preview Activity 3.5.1, Activities 3.5.9 and 3.5.14,
Definitions 3.5.11 and 3.5.13, and Propositions 3.5.12 and 3.5.17.  **Changes:** the examples are
computed with Leonardo where the book uses Sage, the dependencies among the columns are checked as
matrix equations, and the prose is this course's own; no passage of the book is reproduced.

*Checked against the next Leonardo release: exact `solveSystem`, the comparison of exact matrices
and `size` arrive with it.*
