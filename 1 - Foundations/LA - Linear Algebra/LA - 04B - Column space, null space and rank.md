---
title: "LA 04B - Column space, null space and rank"
permalink: /la/04b/
nav_order: 9
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 04B - Column space, null space and rank

**Goal:** after this lesson you can describe two of the subspaces a matrix carries, its column
space and its null space, by bases. You can count their dimensions with the rank, and check that
the dimensions add up to the number of columns.

**Before you start**

- **Prerequisites:** [LA 04A](../04a/) (span and linear independence) and [LA 02A](../02a/)
  (pivot variables and free variables).
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 3.5, Subspaces](https://understandinglinearalgebra.org/sec-subspaces.html), subsections
  3.5.2 to 3.5.4.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [4.10](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.10%3A_Spanning_Linear_Independence_and_Basis_in_R),
  the parts on subspaces and basis and on the row space, column space and null space. Nicholson,
  *Linear Algebra with Applications*,
  [5.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/05%3A_Vector_Space_R/5.01%3A_Subspaces_and_Spanning)
  and
  [5.4](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/05%3A_Vector_Space_R/5.04%3A_Rank_of_a_Matrix).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:**
[`nullspace` and `orth`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#singular-values),
which give bases of the null space and the column space,
[`size`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations), which counts rows and
columns, and [`norm`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms)
of a matrix. [`rank`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#singular-values) is
not new, but it is central.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Are `(1, 2)` and `(2, 4)` linearly independent?
2. Do `(1, 0, 0)`, `(0, 1, 0)` and `(1, 1, 0)` span ℝ³?
3. A consistent system in four unknowns has two pivots. How many free variables does it have, and
   how many solutions?

<details markdown="1">
<summary>Answers</summary>

1. No. The second vector is twice the first ([LA 04A](../04a/)).
2. No. Every combination of them has third entry 0, so no combination reaches `(0, 0, 1)`. The
   matrix with these columns has rank 2, and its third row has no pivot ([LA 04A](../04a/)).
3. It has `4 - 2 = 2` free variables, and so infinitely many solutions ([LA 02A](../02a/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Which systems `A·x = b` have a solution, and how many solutions does a solvable one have? An
`m × n` matrix `A` takes vectors of ℝⁿ to vectors of ℝᵐ, and two sets that come with it answer
these questions. The *column space* is everything `A·x` can reach. It is a subset of ℝᵐ, and it
says which systems `A·x = b` have a solution. The *null space* is every `x` that `A` sends to zero.
It is a subset of ℝⁿ, and it says how many solutions a solvable system has.

Both sets are subspaces, so each has a basis and a dimension. The two dimensions always add up to
`n`. [LA 05A](../05a/) and [LA 09A](../09a/) build on this pair.

Think of `A` as a vending machine with `n` buttons, one per column. Whatever combination of
buttons you press, the machine delivers `A·x`. Its range of products is the column space. Some
combinations deliver nothing at all, and those inputs form the null space. Each button is either a
pivot column or a free one. A pivot button adds a new kind of product. A free button only adds
another way of getting what the others already give, and so another way of getting nothing.

![A customer presses the buttons of a vending machine labelled A. It has five buttons, numbered 1 to 5, but only two kinds of can on display, and its outlet holds a card that reads 0. A station attendant leaning on a mop looks on. The caption reads: Five buttons, sir, two kinds of drink: three ways to get nothing at all.](LA%20-%2004B%20-%20Comic.png)

<!-- Alternative picture: LA - 04B - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first covers the column space and the rank. The second covers the
null space, and rank plus nullity.

## The column space and the rank

**Read:** Austin, [section 3.5](https://understandinglinearalgebra.org/sec-subspaces.html),
subsections 3.5.2 and 3.5.3. Study them before going on.

**Key idea.**

- A *subspace* of ℝᵖ is the span of some vectors (Austin, Definition 3.5.2). So it contains the
  zero vector and every combination of its vectors. A *basis* of a subspace is a linearly
  independent set that spans it. Its *dimension* is the number of vectors in any basis
  (Definition 3.5.6).
- The *column space* `Col(A)` is the span of the columns of `A`. It is a subspace of ℝᵐ
  (Definition 3.5.8). Its dimension is the *rank*, the number of pivots (Definition 3.5.11). The
  columns of `A` that hold pivots are a basis (Proposition 3.5.12).
- Every other column is a combination of the pivot columns to its left, with the weights read off
  its column of the reduced matrix.
- Leonardo has no command for the reduced form. Instead, the rank of the first `k` columns grows
  by one exactly when column `k` is a pivot column.
- The usual trap: the basis is made of `A`'s own columns. The columns of the reduced matrix
  usually span a different subspace.

**Worked example.** This course uses two settings throughout, so switch them on first: exact
arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)) and the
stacked matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Austin's Example 3.5.10 puts five columns in ℝ³. What is the largest rank such a matrix could
have? *Predict* it, then open the block.

```scala mdoc:passthrough
lesson.show("A := [[2, 0, -4, -6, 0], [-4, -1, 7, 11, 2], [0, -1, -1, -1, 2]]", "rank(A)")
```

The rank is 2, not 3. The five columns span only a plane through the origin. Austin's reduced
matrix has its pivots in columns 1 and 2, so the first two columns of `A` are a basis of `Col(A)`.
In their pivot rows, columns 3 to 5 of the reduced matrix read `(-2, 1)`, `(-3, 1)` and `(0, -2)`.
Those are the weights of the other three columns. Let's check them. `submatrix(A, 1, 3, j, j)` is
column `j` of `A`:

```scala mdoc:passthrough
lesson.show("v1 := submatrix(A, 1, 3, 1, 1)", "v1", "v2 := submatrix(A, 1, 3, 2, 2)", "v2",
            "rank(hcat(v1, v2))",
            "submatrix(A, 1, 3, 3, 3) == -2*v1 + v2", "submatrix(A, 1, 3, 4, 4) == -3*v1 + v2",
            "submatrix(A, 1, 3, 5, 5) == -2*v2")
```

When its right side holds names, `:=` stores the formula and echoes it with its current value below
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). Typing the name again shows the
column alone. Together, `v1` and `v2` have rank 2, so they are independent and span the plane.
Each of the other columns is the combination we predicted.

**Your turn.**

1. *By hand, then check.* Austin reduces `P = [[2, -1, 2, 3], [1, 0, 0, 2], [-2, 2, -4, -2]]` to
   `[[1, 0, 0, 2], [0, 1, -2, 1], [0, 0, 0, 0]]`. Name the pivot columns, give a basis of
   `Col(P)`, and write the other columns of `P` as combinations of it. (Austin, Preview
   Activity 3.5.1.)
2. *With the tool.* Find the pivot columns of
   `Q = [[0, 2, 0, -4, 0, 6], [0, -4, -1, 7, 0, -16], [0, 6, 0, -12, 3, 15], [0, 4, -1, -9, 0, 8]]`
   by watching the rank of its first `k` columns grow. What are the rank and a basis of `Col(Q)`,
   and in which ℝᵖ does `Col(Q)` lie? (Austin, section 3.5, exercise 1.)
3. *Explain why.* Why is the column space of `[[-2, -4, 0, 6], [1, 2, 0, -3]]` a line? (Austin,
   Activity 3.5.9, part 3.)

The link under this block opens the REPL with `P` and `Q` defined:

```scala mdoc:passthrough
lesson.show("P := [[2, -1, 2, 3], [1, 0, 0, 2], [-2, 2, -4, -2]]",
            "Q := [[0, 2, 0, -4, 0, 6], [0, -4, -1, 7, 0, -16], [0, 6, 0, -12, 3, 15], [0, 4, -1, -9, 0, 8]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The pivot columns are 1 and 2, so `p₁ = (2, 1, -2)` and `p₂ = (-1, 0, 2)` are a basis of
`Col(P)`. That column space is a plane in ℝ³. Column 3 of the reduced matrix reads `(0, -2)`, so
the third column of `P` is `-2p₂`. Column 4 reads `(2, 1)`, so the fourth column is `2p₁ + p₂`:

```scala mdoc:passthrough
lesson.show("rank(P)", "p1 := submatrix(P, 1, 3, 1, 1)", "p2 := submatrix(P, 1, 3, 2, 2)",
            "submatrix(P, 1, 3, 3, 3) == -2*p2", "submatrix(P, 1, 3, 4, 4) == 2*p1 + p2")
```

**2.** The pivot columns are 2, 3 and 5, so the rank is 3. Columns 2, 3 and 5 of `Q` are a basis
of `Col(Q)`, which is a three-dimensional subspace of ℝ⁴. Column 1 is zero, so it is not a pivot
column. From column 2 on, the rank of the first `k` columns is 1, 2, 2, 3, 3. It grows at columns
2, 3 and 5.

```scala mdoc:passthrough
lesson.show("rank(submatrix(Q, 1, 4, 1, 2))", "rank(submatrix(Q, 1, 4, 1, 3))",
            "rank(submatrix(Q, 1, 4, 1, 4))", "rank(submatrix(Q, 1, 4, 1, 5))", "rank(Q)")
```

**3.** Every column is a multiple of `(-2, 1)`. The second column is twice the first, the third is
zero, and the fourth is `-3` times the first. So the rank is 1, and the column space is the line through
`(-2, 1)`:

```scala mdoc:passthrough
lesson.show("rank([[-2, -4, 0, 6], [1, 2, 0, -3]])")
```

</details>

## The null space, and rank plus nullity

**Read:** Austin, [section 3.5](https://understandinglinearalgebra.org/sec-subspaces.html),
subsection 3.5.4. Study it before going on.

**Key idea.**

- The *null space* `Nul(A)` is the set of all `x` with `A·x = 0`. It is a subspace of ℝⁿ
  (Austin, Definition 3.5.13).
- To find a basis, solve for the pivot variables in terms of the free variables. Then set one free
  variable to 1 and the others to 0, in turn: each choice gives one basis vector.
- The dimension of `Nul(A)` is the *nullity*. It is therefore the number of free variables,
  `n - rank(A)` (Proposition 3.5.16). So `rank(A) + nullity = n` (Proposition 3.5.17), because
  each column is either a pivot column or a free one.
- A vector of the null space is a list of weights that combine the columns into zero. In other
  words, it is a dependency among the columns.
- The usual trap: `Col(A)` lies in ℝᵐ and `Nul(A)` in ℝⁿ. For a matrix that is not square, a
  vector cannot belong to both.

**Worked example.** Which vectors does the matrix `A` of the previous cycle send to zero? Its third
row is twice the first plus the second, so `A·x = 0` comes down to its first two equations. The pivot variables are `x1`
and `x2`, and the free variables are `x3`, `x4` and `x5`. *Predict* what the relation
`column 3 = -2v₁ + v₂` says about the null space.

```scala mdoc:passthrough
lesson.show("submatrix(A, 3, 3, 1, 5) == 2*submatrix(A, 1, 1, 1, 5) + submatrix(A, 2, 2, 1, 5)",
            "expand solveSystem([[2*x1 - 4*x3 - 6*x4 = 0], [-4*x1 - x2 + 7*x3 + 11*x4 + 2*x5 = 0]], x1, x2)")
```

The first line confirms the row relation. We asked `solveSystem` for `x1` and `x2`, so it writes
each pivot variable in terms of the free ones. Then `expand` multiplies out the products. The
answer reads `x1 = 2x3 + 3x4` and `x2 = -x3 - x4 + 2x5`.

Now set one free variable to 1 and the others to 0, in turn. This gives three solutions (Austin,
Example 3.5.15):

```scala mdoc:passthrough
lesson.show("w1 := [[2], [-1], [1], [0], [0]]", "w2 := [[3], [-1], [0], [1], [0]]", "w3 := [[0], [2], [0], [0], [1]]",
            "A * w1 == zeros(3, 1)", "A * w2 == zeros(3, 1)", "A * w3 == zeros(3, 1)",
            "rank(hcat(w1, w2, w3))")
```

Each vector solves `A·x = 0`, and the three are independent, since their rank is 3. Every solution
is `x3·w1 + x4·w2 + x5·w3`, so they span `Nul(A)`. They are a basis, and the nullity is 3.

This answers the prediction. Read as weights, these vectors are the three relations of the
previous cycle, moved to one side. `w1` says
`2v₁ - v₂ + (column 3) = 0`, that is, `column 3 = -2v₁ + v₂`. Likewise `w2` says
`column 4 = -3v₁ + v₂`, and `w3` says `column 5 = -2v₂`.

Can Leonardo find such bases for us? `nullspace` and `orth` compute bases of `Nul(A)` and `Col(A)`
numerically, with the singular value decomposition of [LA 09A](../09a/). Like every decomposition,
they answer in decimals even in exact mode
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). Their columns are orthonormal, not
the tidy vectors above. They still span the same subspaces, so the number of columns is the
dimension. `size(M, 2)` counts the columns of `M`:

```scala mdoc:passthrough
lesson.show("N := nullspace(A)", "size(N, 2)", "size(orth(A), 2)", "norm(A * N)")
```

The dimensions are 3 and 2. Why does `size` print them as `3.0` and `2.0`? It answers in the kind
of number its matrix holds, and these matrices hold decimals. The note beneath each answer offers
`rationalize`, but we do not need it here.

The `norm` of a matrix is the largest factor by which it stretches a vector. So
`norm(A*N) = 0.0` means that `A·N` is the zero matrix up to rounding, as a basis of the null space
must give. The `0.0` is a decimal approximation, as its note says. Finally, let's compare rank
plus nullity with the number of columns:

```scala mdoc:passthrough
lesson.show("size(A, 2)", "rank(A) + size(N, 2) == size(A, 2)")
```

**Your turn.**

1. *By hand, then check.* Find a basis of the null space of
   `K = [[1, 3, -1, 2], [-2, 0, -4, 2], [1, 2, 0, 1]]` by elimination, and check rank plus nullity.
   (Austin, Activity 3.5.14, part 1.)
2. *With the tool.* For the matrix `Q` of the previous cycle, what is the nullity? Find a basis of
   `Nul(Q)` from Austin's reduced form,
   `[[0, 1, 0, -2, 0, 3], [0, 0, 1, 1, 0, 4], [0, 0, 0, 0, 1, -1], [0, 0, 0, 0, 0, 0]]`, and check
   it with a product and with `nullspace`. (Austin, section 3.5, exercise 1.)
3. *Explain why.* Can the null space of a `3 × 5` matrix contain only the zero vector?

The link under this block opens the REPL with `K` defined. `Q` is still defined from the previous
cycle.

```scala mdoc:passthrough
lesson.show("K := [[1, 3, -1, 2], [-2, 0, -4, 2], [1, 2, 0, 1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** A basis is `(-2, 1, 1, 0)` and `(1, -1, 0, 1)`. Elimination reduces `K` to
`[[1, 0, 2, -1], [0, 1, -1, 1], [0, 0, 0, 0]]`. So `x1 = -2x3 + x4` and `x2 = x3 - x4`, and the
free variables are `x3` and `x4`. Setting `x3 = 1, x4 = 0` and then `x3 = 0, x4 = 1` gives the two
vectors. The rank is 2 and the nullity is 2. Together they add up to the four columns:

```scala mdoc:passthrough
lesson.show("rank(K)", "K * [[-2], [1], [1], [0]]", "K * [[1], [-1], [0], [1]]",
            "rank(K) + size(nullspace(K), 2) == size(K, 2)")
```

**2.** The nullity is `6 - 3 = 3`, and a basis is `(1, 0, 0, 0, 0, 0)`, `(0, 2, -1, 1, 0, 0)` and
`(0, -3, -4, 0, 1, 1)`. The free variables are `x1`, `x4` and `x6`. The reduced rows say
`x2 = 2x4 - 3x6`, `x3 = -x4 - 4x6` and `x5 = x6`. Setting each free variable to 1 in turn gives one
vector. The first vector says that the zero first column of `Q` is a dependency on its own. The
three columns of `Z` below are the basis. `Q·Z` is zero, `Z` has rank 3, and `nullspace` agrees on
the dimension:

```scala mdoc:passthrough
lesson.show("Z := hcat([[1], [0], [0], [0], [0], [0]], [[0], [2], [-1], [1], [0], [0]], [[0], [-3], [-4], [0], [1], [1]])",
            "Q * Z", "rank(Z)", "size(nullspace(Q), 2)")
```

**3.** No. Its nullity is at least 2. A matrix has at most one pivot per row, so the rank is at
most 3. So at least `5 - 3 = 2` of the five variables are free. The matrix below is the course's
own example. Its rank is 3, and `nullspace` returns two columns:

```scala mdoc:passthrough
lesson.show("size(nullspace([[1, 0, 0, 1, 2], [0, 1, 0, 3, 4], [0, 0, 1, 5, 6]]), 2)")
```

</details>

## Recall

Close this page and write down, without looking:

1. what the column space and the null space of an `m × n` matrix are, and where each lies;
2. how to find a basis of each;
3. what rank plus nullity equals, and why.

<details markdown="1">
<summary>Compare with</summary>

1. `Col(A)` is the span of the columns: the vectors `A·x` can reach. It lies in ℝᵐ. `Nul(A)` is
   the set of solutions of `A·x = 0`, and it lies in ℝⁿ.
2. For `Col(A)`, take the pivot columns of `A` itself. For `Nul(A)`, solve for the pivot
   variables. Then set each free variable to 1 and the others to 0, in turn.
3. It equals the number of columns `n`. Each column is either a pivot column, counted by the rank,
   or a free one. A free column gives one basis vector of the null space.

</details>

## Mixed practice

1. Give a basis of the column space and of the null space of `[[1, 2], [2, 4], [3, 6]]`, and say
   where each lies.
2. What does `nullspace` answer for `C = [[1, 3, -1], [-2, 0, -4], [1, 2, 1]]` from
   [LA 04A](../04a/), and why?
3. For `A = [[2, -4], [-1, 2]]`, describe `Nul(A)`. Then describe all solutions of
   `A·x = (4, -2)`. Is that set a subspace? (Austin, section 3.5, exercise 10.)
4. A `5 × 7` matrix has rank 4. What are the dimensions of its column space and of its null space,
   and in which spaces do they lie?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers are
small, work on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** The column space is the line through `(1, 2, 3)` in ℝ³, and the null space is the line
through `(-2, 1)` in ℝ². The second column is twice the first, so the rank is 1. The first column
is a basis of the column space. Moved to one side, that relation gives the null vector `(-2, 1)`:

```scala mdoc:passthrough
lesson.show("rank([[1, 2], [2, 4], [3, 6]])", "[[1, 2], [2, 4], [3, 6]] * [[-2], [1]]")
```

**2.** It answers `false`, because there is no nonzero vector to return. `C` has rank 3, so its
columns are independent. Its null space holds only the zero vector, which has no basis vectors.
This agrees with its determinant, 6, which is not zero ([LA 03B](../03b/)).

```scala mdoc:passthrough
lesson.show("nullspace([[1, 3, -1], [-2, 0, -4], [1, 2, 1]])")
```

**3.** `Nul(A)` is the line through `(2, 1)`, since the second column is `-2` times the first. One
solution of `A·x = (4, -2)` is `(2, 0)`, because `(4, -2)` is twice the first column. Every
solution is `(2, 0) + t·(2, 1)`: one solution plus the null space. That set is a line that misses
the origin, so it is not a subspace.

```scala mdoc:passthrough
lesson.show("rank([[2, -4], [-1, 2]])", "[[2, -4], [-1, 2]] * [[2], [1]]", "[[2, -4], [-1, 2]] * [[2], [0]]")
```

**4.** The column space has dimension 4 and lies in ℝ⁵. The null space has dimension `7 - 4 = 3`
and lies in ℝ⁷.

</details>

## More practice

Austin's exercises at the end of
[section 3.5](https://understandinglinearalgebra.org/sec-subspaces.html) (subsection 3.5.6).

## Next

[LA 05A](../05a/) brings in right angles. It finds the vectors orthogonal to a column space as a
null space, and it projects a vector onto a subspace. [LA 05B](../05b/) then uses the projection
for least squares, on a system `A·x = b` whose `b` lies outside `Col(A)`. Both lessons work with
the column space and the null space of this one.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Examples 3.5.10 and 3.5.15, Preview Activity 3.5.1, part 3 of Activity 3.5.9, part 1 of
Activity 3.5.14, and exercises 1 and 10 of section 3.5. **Changes:** the computations are done
with Leonardo where the book uses Sage, pivot columns are found from the growth of the rank instead
of a reduced matrix, the dependencies among the columns are checked as matrix equations and read as
null vectors, and the prose is this course's own. No passage of the book is reproduced. The matrix
`C` of mixed practice 2 is `B` of Activity 3.5.9 with its bottom-right entry changed from 0 to 1,
as in [LA 04A](../04a/). The warm-up, exercise 3 of the second cycle and mixed practice 1, 2 and 4
are the course's own. The picture was made with an image generator from the course's own prompt;
its stick-figure alternative is set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
