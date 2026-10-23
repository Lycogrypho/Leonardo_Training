---
title: "LA 05 - Orthogonality and least squares"
permalink: /la/05/
nav_order: 5
---

# LA 05 - Orthogonality and least squares

**Goal:** split a vector into a part inside a subspace and a part orthogonal to it, build orthogonal
bases and the `QR` factorisation from any basis, and use them to solve an inconsistent system in
the least-squares sense.

**Reading.** Austin, *Understanding Linear Algebra*, sections 6.2 to 6.5; Kuttler, *A First Course
in Linear Algebra*, chapter 4; Nicholson, *Linear Algebra with Applications*, chapters 5 and 8.
The books derive the theory; this lesson computes it.

**You will use:** `transpose`, `hcat`, `dot`, `norm`, `rank`, `solveSystem`, `size`, `qr`, `inv`,
`regress` and `cond`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## The orthogonal complement

The **orthogonal complement** `W⊥` of a subspace `W` is the set of vectors orthogonal to every
vector of `W` (Austin, Definition 6.2.4).  If the columns of `A` are a basis of `W`, then
`transpose(A) * x` lists the dot products of `x` with those columns (Proposition 6.2.11), so `W⊥`
is the null space of `transpose(A)`: `Col(A)⊥ = Nul(Aᵀ)` (Proposition 6.2.13).  Austin's Example
6.2.12 takes a plane in four-dimensional space:

```scala mdoc:passthrough
lesson.show("exact on", "w1 := [[1], [0], [2], [1]]", "w2 := [[2], [1], [3], [4]]", "A := hcat(w1, w2)",
            "transpose(A)",
            "expand solveSystem([[x1 + 2*x3 + x4 = 0], [2*x1 + x2 + 3*x3 + 4*x4 = 0]], x1, x2)")
```

Setting `x3 = 1, x4 = 0` and then `x3 = 0, x4 = 1` gives two vectors, and both are orthogonal to
the plane:

```scala mdoc:passthrough
lesson.show("v1 := [[-2], [1], [1], [0]]", "v2 := [[-1], [-2], [0], [1]]",
            "transpose(A) * v1 == zeros(2, 1)", "transpose(A) * v2 == zeros(2, 1)",
            "rank(A) + rank(hcat(v1, v2)) == size(A, 1)")
```

The dimensions of `W` and `W⊥` add up to the dimension of the space they live in (Proposition
6.2.17) — rank plus nullity of lesson 04, read for `Aᵀ`.

## Orthogonal bases and projection

When a basis is **orthogonal**, its weights need no system at all: the weight of `wᵢ` in `b` is
`dot(b, wᵢ) / dot(wᵢ, wᵢ)` (Proposition 6.3.5).  Austin's Activity 6.3.7:

```scala mdoc:passthrough
lesson.show("u1 := [[1], [-1], [1]]", "u2 := [[1], [1], [0]]", "u3 := [[1], [-1], [-2]]",
            "dot(u1, u2)", "dot(u1, u3)", "dot(u2, u3)", "b := [[2], [4], [-4]]",
            "dot(b, u1) / dot(u1, u1)", "dot(b, u2) / dot(u2, u2)", "dot(b, u3) / dot(u3, u3)",
            "-2*u1 + 3*u2 + u3 == b")
```

The same weights, kept only for the basis of a subspace `W`, give the **orthogonal projection**
`b̂` of `b` onto `W`: the vector of `W` closest to `b`, the one for which `b - b̂` is orthogonal to
`W` (Definition 6.3.14 and Proposition 6.3.18).  Adding up `wᵢ wᵢᵀ / (wᵢ · wᵢ)` over the basis gives
the **projection matrix** `P`, here for Austin's plane of Example 6.3.20:

```scala mdoc:passthrough
lesson.show("p1 := [[2], [2], [-1]]", "p2 := [[1], [0], [2]]", "dot(p1, p2)",
            "P := (1/dot(p1, p1)) * p1 * transpose(p1) + (1/dot(p2, p2)) * p2 * transpose(p2)", "P",
            "P * P == P", "rank(P)", "c := [[3], [9], [6]]", "chat := P * c", "chat",
            "dot(c - chat, p1)", "dot(c - chat, p2)")
```

`P` matches the matrix Austin obtains from an orthonormal basis, `P = QQᵀ`; applying it twice
changes nothing, and what it leaves out of `c` is orthogonal to the plane.

## Gram-Schmidt and the QR factorisation

**Gram-Schmidt** turns any basis into an orthogonal one: each vector loses its projection onto
the ones already processed (Austin, section 6.4).  Example 6.4.6:

```scala mdoc:passthrough
lesson.show("a1 := [[2], [-1], [2]]", "a2 := [[-3], [3], [0]]", "a3 := [[-2], [7], [1]]",
            "q1 := a1",
            "q2 := a2 - (dot(a2, q1)/dot(q1, q1)) * q1",
            "q3 := a3 - (dot(a3, q1)/dot(q1, q1)) * q1 - (dot(a3, q2)/dot(q2, q2)) * q2",
            "q2", "q3", "norm(q1)", "norm(q2)", "norm(q3)")
```

Every new vector has length 3, so dividing by 3 makes the basis **orthonormal**.  Collecting the
unit vectors as the columns of `Q`, and the coefficients that rebuild the original columns as an
upper-triangular `R`, gives `A = QR` (Proposition 6.4.9).  `qr` computes it numerically — the
square roots of a general basis are not rational — and here it reproduces Austin's `R` of Example
6.4.10:

```scala mdoc:passthrough
lesson.show("M := hcat(a1, a2, a3)", "Q, R := qr(M)", "transpose(Q) * Q == eye(3)", "Q * R == M")
```

## Least squares

An inconsistent system `A x = b` has no solution, but it has a **least-squares** one: the `x̂`
that makes `A x̂` the projection of `b` onto `Col(A)`.  Then `b - A x̂` is orthogonal to the
columns, `Aᵀ(b - A x̂) = 0`, which is the system of **normal equations** `AᵀA x̂ = Aᵀb`
(Proposition 6.5.8).  Austin's Example 6.5.9:

```scala mdoc:passthrough
lesson.show("A := [[2, 1], [2, 0], [-1, 3]]", "b := [[16], [-1], [7]]",
            "transpose(A) * A", "transpose(A) * b",
            "xhat := inv(transpose(A) * A) * transpose(A) * b", "xhat",
            "transpose(A) * (b - A * xhat) == zeros(2, 1)")
```

The same answer comes from the `QR` factorisation, `x̂ = R⁻¹Qᵀb` (Proposition 6.5.14), and from
`regress`, which solves this way:

```scala mdoc:passthrough
lesson.show("Q, R := qr(A)", "inv(R) * transpose(Q) * b", "regress(A, b)")
```

A **line of best fit** is a least-squares problem: for the points `(1, 1)`, `(2, 1)`, `(3, 3)` of
Activity 6.5.3 the line `y = c + m t` asks for `c + m tᵢ = yᵢ` at every point, one row each:

```scala mdoc:passthrough
lesson.show("X := [[1, 1], [1, 2], [1, 3]]", "y := [[1], [1], [3]]",
            "inv(transpose(X) * X) * transpose(X) * y")
```

The best line is `y = t - 1/3`.

## Why not the normal equations

In exact arithmetic the normal equations are as good as any route.  In floating point they are
not: forming `AᵀA` **squares the condition number**, the factor by which a matrix can amplify a
relative error.  A design whose columns are nearly parallel shows it:

```scala mdoc:passthrough
lesson.show("D := [[1, 1], [1, 1.001], [1, 1.002]]", "cond(D)", "cond(D)^2", "cond(transpose(D) * D)")
```

Each power of ten in the condition number can cost a decimal digit of the answer, so the route
through `AᵀA` loses twice as many.  That is why `regress` works from `QR`, and `pinv` from the
singular value decomposition of lesson 09, and neither forms `AᵀA`.

## Exercises

1. Find a basis of `W⊥` for the subspace `W` of four-dimensional space spanned by
   `(-2, 2, 2, -4)` and `(-2, 3, 5, -5)`, and check the dimensions.  (Austin, Exercise 6.2.6.1.)
2. `w1 = (1, 1, 1)` and `w2 = (1, -2, 1)` span a plane.  Check they are orthogonal and project
   `b = (2, 1, -1)` onto the plane.  (Exercise 6.3.5.1.)
3. Find the `QR` factorisation of `[[4, 7], [-2, 4], [4, 4]]`.  (Exercise 6.4.5.2.)
4. Find the line of best fit through `(1, 1)`, `(2, 1)`, `(3, 1)`, `(4, 2)` and its value at
   `3.5`.  (Exercise 6.5.7.2.)
5. What happens when Gram-Schmidt is applied to `(2, 1, 1)`, `(1, 2, 2)`, `(3, 0, 0)`?
   (Exercise 6.4.5.5.)

<details markdown="1">
<summary>Solutions</summary>

**1.**

```scala mdoc:passthrough
lesson.show("A := [[-2, -2], [2, 3], [2, 5], [-4, -5]]",
            "expand solveSystem([[-2*x1 + 2*x2 + 2*x3 - 4*x4 = 0], [-2*x1 + 3*x2 + 5*x3 - 5*x4 = 0]], x1, x2)",
            "n1 := [[-2], [-3], [1], [0]]", "n2 := [[-1], [1], [0], [1]]",
            "transpose(A) * hcat(n1, n2) == zeros(2, 2)", "rank(A) + rank(hcat(n1, n2)) == size(A, 1)")
```

`x3 = 1, x4 = 0` and `x3 = 0, x4 = 1` give the two basis vectors; `W` and `W⊥` are both planes,
and their dimensions add up to 4.

**2.**

```scala mdoc:passthrough
lesson.show("w1 := [[1], [1], [1]]", "w2 := [[1], [-2], [1]]", "dot(w1, w2)", "b := [[2], [1], [-1]]",
            "bhat := (dot(b, w1)/dot(w1, w1)) * w1 + (dot(b, w2)/dot(w2, w2)) * w2", "bhat",
            "dot(b - bhat, w1)", "dot(b - bhat, w2)")
```

**3.**

```scala mdoc:passthrough
lesson.show("Q, R := qr([[4, 7], [-2, 4], [4, 4]])", "Q * R == [[4, 7], [-2, 4], [4, 4]]")
```

**4.**

```scala mdoc:passthrough
lesson.show("X := [[1, 1], [1, 2], [1, 3], [1, 4]]", "y := [[1], [1], [1], [2]]",
            "beta := inv(transpose(X) * X) * transpose(X) * y", "beta", "[[1, 3.5]] * beta")
```

The line is `y = 1/2 + (3/10) t`, and its value at `3.5` is `31/20`.

**5.**

```scala mdoc:passthrough
lesson.show("g1 := [[2], [1], [1]]", "g2 := [[1], [2], [2]]", "g3 := [[3], [0], [0]]",
            "rank(hcat(g1, g2, g3))", "g3 == 2*g1 - g2", "qr(hcat(g1, g2, g3))")
```

The three vectors are dependent, `g3 = 2 g1 - g2`, so after removing its projections onto the first
two the third leaves the zero vector, which cannot be normalised: there is no orthogonal basis of
three vectors to find.  `qr` refuses such a matrix and stays unevaluated.

</details>

## Sources and licence

The worked examples and exercises take their numbers from Austin, *Understanding Linear Algebra*
(CC BY 4.0): Examples 6.2.12, 6.3.20, 6.4.6, 6.4.10 and 6.5.9, Activities 6.3.7 and 6.5.3,
Exercises 6.2.6.1, 6.3.5.1, 6.4.5.2, 6.4.5.5 and 6.5.7.2, Definitions 6.2.4 and 6.3.14, and
Propositions 6.2.11, 6.2.13, 6.2.17, 6.3.5, 6.3.18, 6.4.9, 6.5.8 and 6.5.14.  **Changes:** the
examples are computed with Leonardo where the book uses Sage, projections are built from an
orthogonal basis so they stay exact, and the prose is this course's own; no passage of the book is
reproduced.

*Checked against the next Leonardo release: `dot`, `norm`, `size` and exact `solveSystem` arrive
with it.*
