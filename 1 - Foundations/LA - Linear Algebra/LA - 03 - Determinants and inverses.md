---
title: "LA 03 - Determinants and inverses"
permalink: /la/03/
nav_order: 3
---

# LA 03 - Determinants and inverses

**Goal:** find the inverse of a matrix and use it to solve a system, compute determinants by
elimination and by cofactor expansion, and decide invertibility from the determinant.

**Reading.** Austin, *Understanding Linear Algebra*, sections 3.1 and 3.4; Kuttler, *A First
Course in Linear Algebra*, chapters 2 and 3; Nicholson, *Linear Algebra with Applications*,
chapters 2 and 3.  The books derive the theory; this lesson computes it.

**You will use:** `inv`, `det`, `eye`, `hcat`, `solveSystem`, `solve` and `submatrix`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## The inverse of a matrix

A square matrix `A` is **invertible** when some `B` gives `A*B = I` and `B*A = I`; that `B` is the
inverse, written `A^-1`.  Rotating by 90 degrees one way and then the other changes nothing
(Austin, Example 3.1.3):

```scala mdoc:passthrough
lesson.show("exact on", "A := [[0, -1], [1, 0]]", "B := [[0, 1], [-1, 0]]",
            "A * B == eye(2)", "B * A == eye(2)", "inv(A) == B")
```

`inv` computes the inverse; in exact mode its entries are exact fractions (Example 3.1.5):

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [1, 1]]", "inv(A)", "A * inv(A)")
```

An inverse solves every system with that matrix at once: `A*x = b` has the one solution
`x = A^-1 b` (Proposition 3.1.6).  Austin's Activity 3.1.9:

```scala mdoc:passthrough
lesson.show("A := [[1, 0, 2], [2, 2, 1], [1, 1, 1]]", "inv(A)", "inv(A) * [[3], [4], [3]]",
            "solveSystem([[x + 2*z = 3], [2*x + 2*y + z = 4], [x + y + z = 3]], x, y, z)")
```

The inverse is what Gauss-Jordan elimination produces from `[A | I]`: the row operations that
turn `A` into `I` multiply together to `A^-1`, so applied to `I` they leave `A^-1` beside it
(Proposition 3.1.7).  Multiplying `[A | I]` by `A^-1` performs all of them at once:

```scala mdoc:passthrough
lesson.show("inv(A) * hcat(A, eye(3))")
```

The inverse of a product reverses the order, `(AB)^-1 = B^-1 A^-1`, as with the transpose in
lesson 01:

```scala mdoc:passthrough
lesson.show("B := [[1, -2, -1], [-1, 5, 6], [5, -4, 6]]",
            "inv(A * B) == inv(B) * inv(A)", "inv(A * B) == inv(A) * inv(B)")
```

Not every square matrix has an inverse.  The columns of `C` below are multiples of one another,
so `C*x` only reaches one line, and `inv` has nothing to return (Activity 3.1.4):

```scala mdoc:passthrough
lesson.show("C := [[-2, 1], [4, -2]]", "inv(C)")
```

For a `2 x 2` matrix `[[a, b], [c, d]]` the inverse has a formula: `1/(ad - bc)` times the matrix
with `a` and `d` exchanged and `b` and `c` negated.  On an example:

```scala mdoc:passthrough
lesson.show("A := [[3, 5], [1, 2]]", "inv(A)", "inv(A) == 1/(3*2 - 5*1) * [[2, -5], [-1, 3]]")
```

The number `ad - bc` decides whether the inverse exists: for `C` it is `(-2)(-2) - 1*4 = 0`.  It is
the **determinant**.

## The determinant

`det` computes it.  For a `2 x 2` matrix it is `ad - bc`; its size is the area of the
parallelogram the columns span, and its sign tells whether they keep the orientation of the
standard basis (Austin, Example 3.4.5 and Activity 3.4.7):

```scala mdoc:passthrough
lesson.show("det([[3, 5], [1, 2]])", "det(C)", "det(eye(2))", "det([[-2, 0], [0, 1]])", "det([[0, 1], [1, 0]])",
            "det([[2, 2], [0, 3]])", "det([[1, -1], [-2, 2]])")
```

The last matrix has dependent columns, which span no area: its determinant is `0`, and it has no
inverse.  That is the rule in general (Proposition 3.4.12): **a square matrix is invertible exactly
when its determinant is not zero**.  A triangular matrix's determinant is the product of its
diagonal, and the determinant of a product is the product of the determinants (Proposition
3.4.10):

```scala mdoc:passthrough
lesson.show("A := [[2, 1], [2, -1]]", "B := [[1, 0], [0, 2]]", "det(A)", "det(B)", "det(A * B)")
```

## Determinants by elimination

Each row operation changes the determinant in a known way (Proposition 3.4.13): a replacement
leaves it as it is, an interchange changes its sign, and scaling a row by `k` multiplies it by
`k`.  On Austin's Activity 3.4.14:

```scala mdoc:passthrough
lesson.show("A := [[1, -1, 2], [-2, 2, -6], [3, -1, 10]]", "det(A)",
            "det([[1, 0, 0], [2, 1, 0], [0, 0, 1]] * A)", "det([[0, 1, 0], [1, 0, 0], [0, 0, 1]] * A)",
            "det([[5, 0, 0], [0, 1, 0], [0, 0, 1]] * A)")
```

So elimination computes a determinant: reduce to a triangular `U`, multiply its diagonal, and undo
the sign of each interchange.  Austin's reduction uses two replacements and one interchange:

```scala mdoc:passthrough
lesson.show("U := [[1, 0, 0], [0, 0, 1], [0, 1, 0]] * ([[1, 0, 0], [0, 1, 0], [-3, 0, 1]] * ([[1, 0, 0], [2, 1, 0], [0, 0, 1]] * A))",
            "U", "det(U)")
```

The diagonal of `U` multiplies to `-4`, and one interchange makes `det(A) = 4`.

## Cofactor expansion

The determinant can also be expanded along any row: each entry `a_ij` times `(-1)^(i+j)` times the
determinant of the **minor** left when row `i` and column `j` are removed.  Expanding Austin's `A`
along its second row (Example 3.4.16):

```scala mdoc:passthrough
lesson.show("det([[-1, 2], [-1, 10]])", "det([[1, 2], [3, 10]])", "det([[1, -1], [3, -1]])",
            "(-1)^(2+1)*(-2)*(-8) + (-1)^(2+2)*2*4 + (-1)^(2+3)*(-6)*2")
```

The same `4`.  Expansion costs a sum over every permutation, `n!` terms, so it serves small
matrices and matrices written with letters, where it gives a formula; elimination costs about
`n^3` operations and is how determinants are computed.

A determinant written with a letter is a polynomial in it, and its roots are exactly the values
that make the matrix singular:

```scala mdoc:passthrough
lesson.show("det([[1, k], [k, 4]])", "solve(det([[1, k], [k, 4]]) = 0, k)", "unset k_1", "unset k_2")
```

## Exercises

1. Find the inverse of `[[1, 0, 2], [2, 2, 1], [1, 1, 1]]` by checking that the product with it is
   the identity, and solve `A*x = (3, 4, 3)` with it.  (Austin, Activity 3.1.9.)
2. For `B = [[1, -2, -1], [-1, 5, 6], [5, -4, 6]]`, solve `B*x = (8, 3, 36)`.  (Activity 3.1.9.)
3. Compute `det([[2, 0, -1], [3, 1, 2], [-2, 4, -3]])` by expanding along the first row.
   (Activity 3.4.17.)
4. Do `(2, -1, -2)`, `(1, -1, 2)` and `(1, 0, -4)` form a basis of three-dimensional space, that
   is, is the matrix with them as columns invertible?  (Activity 3.4.17.)
5. For which `k` is `[[1, k, 0], [k, 1, k], [0, k, 1]]` not invertible?

<details markdown="1">
<summary>Solutions</summary>

**1.**

```scala mdoc:passthrough
lesson.show("A := [[1, 0, 2], [2, 2, 1], [1, 1, 1]]", "inv(A)", "A * inv(A) == eye(3)",
            "inv(A) * [[3], [4], [3]]")
```

**2.**

```scala mdoc:passthrough
lesson.show("B := [[1, -2, -1], [-1, 5, 6], [5, -4, 6]]", "inv(B) * [[8], [3], [36]]")
```

**3.**

```scala mdoc:passthrough
lesson.show("2*det([[1, 2], [4, -3]]) - 0*det([[3, 2], [-2, -3]]) + (-1)*det([[3, 1], [-2, 4]])",
            "det([[2, 0, -1], [3, 1, 2], [-2, 4, -3]])")
```

**4.**

```scala mdoc:passthrough
lesson.show("det([[2, 1, 1], [-1, -1, 0], [-2, 2, -4]])")
```

**5.** The determinant is `1 - 2k^2`, zero at `k = 1/√2` and `k = -1/√2`:

```scala mdoc:passthrough
lesson.show("expand det([[1, k, 0], [k, 1, k], [0, k, 1]])", "solve(det([[1, k, 0], [k, 1, k], [0, k, 1]]) = 0, k)")
```

</details>

## Sources and licence

The worked examples and exercises take their numbers from Austin, *Understanding Linear Algebra*
(CC BY 4.0): Examples 3.1.3, 3.1.5 and 3.4.5, Activities 3.1.4, 3.1.9, 3.4.7, 3.4.14 and 3.4.17,
Example 3.4.16, and Propositions 3.1.6, 3.1.7, 3.4.10, 3.4.12 and 3.4.13.  **Changes:** the
examples are computed with Leonardo where the book uses Sage, the row operations of the
elimination example are applied as matrices, and the prose is this course's own; no passage of
the book is reproduced.

*Checked against the next Leonardo release: exact `solveSystem`, `solve` through `det`, an exact
symbolic `det`, and the comparison of exact matrices arrive with it.*
