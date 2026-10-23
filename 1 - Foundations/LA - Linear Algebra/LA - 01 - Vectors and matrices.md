---
title: "LA 01 - Vectors and matrices"
permalink: /la/01/
nav_order: 1
---

# LA 01 - Vectors and matrices

**Goal:** combine vectors and multiply matrices, read a matrix-vector product as a combination of
columns, and measure vectors with the dot and cross products.

**Reading.** Austin, *Understanding Linear Algebra*, sections 2.1, 2.2 and 6.1; Kuttler, *A First
Course in Linear Algebra*, chapters 2 and 4; Nicholson, *Linear Algebra with Applications*,
chapters 2 and 4 (the cross product).  The books derive the theory; this lesson computes it.

**You will use:** matrix literals, `+`, `*`, `transpose`, `eye`, `zeros`, `submatrix`,
`solveSystem`, `dot`, `norm` and `cross`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## Exact arithmetic first

Every computation in this course can be checked against a hand calculation, so the first line
turns on exact arithmetic: a number you type is kept as the fraction it is, and an integer stays
an integer.

```scala mdoc:passthrough
lesson.show("exact on")
```

## Vectors and linear combinations

A vector is a matrix with one column, written as a list of one-element rows.  Scaling and adding
work component by component:

```scala mdoc:passthrough
lesson.show("v := [[3], [1]]", "w := [[-1], [2]]", "2*v", "-v", "v + w")
```

A **linear combination** of `v` and `w` is `c*v + d*w` for some weights `c` and `d`.  With `c = -2`
and `d = 1` (Austin, Preview Activity 2.1.2):

```scala mdoc:passthrough
lesson.show("-2*v + w")
```

Whether a vector `b` is a combination of `v` and `w` is a question about a linear system: the
weights are its unknowns.  Austin's Example 2.1.13 asks it for `b = (-11, -18)`:

```scala mdoc:passthrough
lesson.show("v := [[3], [-1]]", "w := [[4], [3]]", "b := [[-11], [-18]]",
            "solveSystem([[3*c + 4*d = -11], [-c + 3*d = -18]], c, d)", "3*v - 5*w == b")
```

The system has exactly one solution, and the last line checks it.  When `w` is a multiple of `v`
every combination lies on one line, and a `b` off that line is no combination at all (Example
2.1.16, `v = (-1, 1)`, `w = (2, -2)`, `b = (3, 0)`).  `solveSystem` then has nothing to return and
leaves the call unevaluated:

```scala mdoc:passthrough
lesson.show("solveSystem([[-c + 2*d = 3], [c - 2*d = 0]], c, d)")
```

Why the system has no solution, and how elimination tells *no* solution from *infinitely many*,
is lesson 02.

## A matrix times a vector

The product `A*x` is the combination of the **columns** of `A` weighted by the entries of `x`.
Austin's Example 2.2.2, with the combination spelled out beside it (`submatrix(A, 1, 3, j, j)` is
column `j`):

```scala mdoc:passthrough
lesson.show("A := [[-2, 3], [0, 2], [3, 1]]", "x := [[2], [3]]", "A * x",
            "2*submatrix(A, 1, 3, 1, 1) + 3*submatrix(A, 1, 3, 2, 2)")
```

An `m x n` matrix takes an `n`-vector to an `m`-vector.  The product is **linear**: it sends the
zero vector to zero, and scaling or adding before multiplying gives what scaling or adding after
does (Activity 2.2.5):

```scala mdoc:passthrough
lesson.show("A := [[-2, 0], [3, 1], [4, 2]]", "v := [[-2], [3]]", "w := [[1], [2]]",
            "A * zeros(2, 1)", "A*(3*v) == 3*(A*v)", "A*(v + w) == A*v + A*w")
```

The identity matrix `eye(n)` leaves every vector as it is:

```scala mdoc:passthrough
lesson.show("eye(2)", "eye(2) * v == v")
```

## Matrix products

The columns of `P*Q` are `P` times the columns of `Q`, so `P` needs as many columns as `Q` has rows.
Austin's Example 2.2.11 multiplies a `4 x 2` matrix by a `2 x 3` one:

```scala mdoc:passthrough
lesson.show("P := [[4, 2], [0, 1], [-3, 4], [2, 0]]", "Q := [[-2, 3, 0], [1, 2, -2]]", "P * Q", "Q * P")
```

`Q*P` is not defined, `2 x 3` against `4 x 2`, and is left unevaluated rather than given an
answer.  Even when both orders are defined they rarely agree, and two habits from the arithmetic
of numbers fail (Activity 2.2.13): a product can be zero with neither factor zero, and `A*B = A*C`
does not give `B = C`.

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [3, -2]]", "B := [[0, 4], [2, -1]]", "A * B", "B * A")
```

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [-2, -4]]", "A * [[2, -4], [-1, 2]]",
            "A * [[3, 0], [1, 3]] == A * [[1, 2], [2, 2]]", "[[3, 0], [1, 3]] == [[1, 2], [2, 2]]")
```

The **transpose** exchanges rows and columns, and reverses the order of a product:

```scala mdoc:passthrough
lesson.show("transpose(Q)", "transpose(P*Q) == transpose(Q)*transpose(P)")
```

## The dot product, length and angle

The dot product of two vectors of one length is the number `u₁v₁ + u₂v₂ + …` (Austin section
6.1).  `transpose(u)*v` computes the same sum but answers a `1 x 1` **matrix**, which does not add
to a number; `dot` answers the number:

```scala mdoc:passthrough
lesson.show("dot([[2], [-3]], [[4], [1]])", "transpose([[2], [-3]]) * [[4], [1]]",
            "dot([[2], [0], [-3], [1]], [[-1], [3], [1], [2]])")
```

The length of `v` is `√(v·v)`, which `norm` computes; the angle `θ` between `v` and `w` satisfies
`v·w = |v||w|cos θ` (Activity 6.1.7):

```scala mdoc:passthrough
lesson.show("v := [[3], [2]]", "w := [[-1], [3]]", "dot(v, v)", "norm(v)",
            "acos(dot(v, w)/(norm(v)*norm(w))) * 180/pi")
```

The angle is about 75 degrees.  Two vectors are **orthogonal** when their dot product is zero, so
finding the `k` that makes `(6, k)` orthogonal to `w` is an equation in `k`:

```scala mdoc:passthrough
lesson.show("solve(dot([[6], [k]], w) = 0, k)")
```

`solve` also binds its answer, so `k` is `2` from here on.

## The cross product

For two vectors in three dimensions, `cross(u, v)` is a vector orthogonal to both, following the
right-hand rule, and its length is the area of the parallelogram they span (Nicholson, chapter
4).  On the coordinate vectors:

```scala mdoc:passthrough
lesson.show("cross([[1], [0], [0]], [[0], [1], [0]])", "cross([[0], [1], [0]], [[1], [0], [0]])")
```

Exchanging the factors reverses the result.  For two general vectors, orthogonality to both and
the area `|a||b| sin θ` check out:

```scala mdoc:passthrough
lesson.show("a := [[1], [2], [0]]", "b := [[0], [1], [3]]", "n := cross(a, b)", "n",
            "dot(a, n)", "dot(b, n)", "norm(n)",
            "norm(a)*norm(b)*sin(acos(dot(a, b)/(norm(a)*norm(b))))")
```

## Exercises

1. Is `(-31, 37)` a linear combination of `(3, 1)` and `(-1, 2)`?  If so, with which weights?
   (Austin, Preview Activity 2.1.2.)
2. Compute `[[1, 2, 0, -1], [2, 4, -3, -2], [-1, -2, 6, 1]] * [[3], [1], [-1], [1]]`, and write it
   as a combination of the columns.  (Activity 2.2.4.)
3. For `u = (1, -2, 2)`, `v = (1, 1, 1)` and `w = (0, 2, -1)`, which pairs are orthogonal?  What is
   the angle between `u` and `v`?  (Austin, exercise 6.1.2.)
4. Find a vector of length 1 orthogonal to both `(1, 2, 0)` and `(0, 1, 3)`.
5. For `A = [[1, 3, 2], [-3, 4, -1]]` and `B = [[3, 0], [1, 2], [-2, -1]]`, compute `A*B` and `B*A`.
   Why can they never be equal?  (Activity 2.2.13.)

<details markdown="1">
<summary>Solutions</summary>

**1.** The weights solve a linear system, as in the lesson.  It has one solution, so the answer
is yes, with weights `-25/7` and `142/7`:

```scala mdoc:passthrough
lesson.show("solveSystem([[3*c - d = -31], [c + 2*d = 37]], c, d)", "-25/7*[[3], [1]] + 142/7*[[-1], [2]]")
```

**2.** The product is `3` times the first column, plus the second, minus the third, plus the
fourth:

```scala mdoc:passthrough
lesson.show("M := [[1, 2, 0, -1], [2, 4, -3, -2], [-1, -2, 6, 1]]", "M * [[3], [1], [-1], [1]]")
```

**3.** No pair is orthogonal, since no dot product is zero; the angle between `u` and `v` is
about 79 degrees:

```scala mdoc:passthrough
lesson.show("u := [[1], [-2], [2]]", "v := [[1], [1], [1]]", "w := [[0], [2], [-1]]",
            "dot(u, v)", "dot(u, w)", "dot(v, w)", "acos(dot(u, v)/(norm(u)*norm(v))) * 180/pi")
```

**4.** The cross product is orthogonal to both; dividing by its length makes it a unit vector:

```scala mdoc:passthrough
lesson.show("n := cross([[1], [2], [0]], [[0], [1], [3]])", "n / norm(n)", "norm(n / norm(n))")
```

**5.** `A*B` is `2 x 2` and `B*A` is `3 x 3`, so they cannot be equal:

```scala mdoc:passthrough
lesson.show("A := [[1, 3, 2], [-3, 4, -1]]", "B := [[3, 0], [1, 2], [-2, -1]]", "A * B", "B * A")
```

</details>

## Sources and licence

The worked examples and exercises take their numbers from Austin, *Understanding Linear Algebra*
(CC BY 4.0): Preview Activity 2.1.2, Examples 2.1.13, 2.1.16, 2.2.2 and 2.2.11, Activities 2.2.4,
2.2.5 and 2.2.13, Example 6.1.3, Activity 6.1.7 and exercise 6.1.2.  **Changes:** the examples
are computed with Leonardo where the book uses Sage, and the prose is this course's own; no
passage of the book is reproduced.  The cross-product section follows the topic of Nicholson's
chapter 4 with its own examples.

*Checked against the next Leonardo release: `dot`, `cross`, `norm`, exact `eye` and
`solveSystem`, and the comparison of exact matrices arrive with it.*
