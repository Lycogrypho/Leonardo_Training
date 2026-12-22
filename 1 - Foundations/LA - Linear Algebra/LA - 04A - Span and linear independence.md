---
title: "LA 04A - Span and linear independence"
permalink: /la/04a/
nav_order: 8
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 04A - Span and linear independence

**Goal:** decide whether a vector lies in the span of given vectors, whether the vectors span all
of ℝᵐ, and whether they are linearly independent, by counting pivots with `rank`.

**Before you start**

- **Prerequisites:** [LA 01A](../01a/) (linear combinations, a matrix times a vector),
  [LA 02A](../02a/) (elimination and pivots), [LA 03A](../03a/) (the inverse) and
  [LA 03B](../03b/) (determinants).
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 2.3, The span of a set of vectors](https://understandinglinearalgebra.org/sec-span.html),
  and [section 2.4, Linear independence](https://understandinglinearalgebra.org/sec-linear-dep.html).
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [4.10](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.10%3A_Spanning_Linear_Independence_and_Basis_in_R),
  the parts on spanning sets and linearly independent sets; Nicholson, *Linear Algebra with
  Applications*,
  [5.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/05%3A_Vector_Space_R/5.01%3A_Subspaces_and_Spanning)
  and
  [5.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/05%3A_Vector_Space_R/5.02%3A_Independence_and_Dimension).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:** no new command. Two met in [LA 02A](../02a/) carry this lesson:
[`rank`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#singular-values), which counts the
pivots of a matrix, and
[`hcat`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#block-matrices--a-number-counts-as-a-11-block-in-hcatvcatblkdiagkron),
which sets matrices side by side.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Is `[[2, 1], [4, 2]]` invertible?
2. Elimination on a consistent system in `x₁, x₂, x₃` leaves pivots in columns 1 and 3 only. How
   many solutions does the system have?
3. Write `[[1, 2], [3, 4]] · (1, -1)` as a combination of the columns, and compute it.

<details markdown="1">
<summary>Answers</summary>

1. No. Its determinant is `2·2 - 1·4 = 0` ([LA 03B](../03b/)).
2. Infinitely many. `x₂` has no pivot, so it is a free variable, and every value of it gives a
   solution ([LA 02A](../02a/)).
3. It is the first column minus the second, `(1, 3) - (2, 4) = (-1, -1)` ([LA 01A](../01a/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[LA 01A](../01a/) asked whether one vector `b` is a combination of given vectors. This lesson asks
the question for every `b` at once. The *span* of some vectors is everything their combinations
reach: a line, a plane, or the whole space. Some vectors in a set may also be *redundant*. They
are already reachable from the others, so dropping them loses nothing. Both questions come down to
counting pivots. Every later lesson leans on them: a basis, the rank of a matrix, the null space
and least squares are all built from span and independence.

Think of the vectors as tins of paint, and of a linear combination as a mix. The span is every
colour you can mix from the tins you own. A tin that you could have mixed yourself from the others
adds nothing to that range. A set with such a tin is *linearly dependent*. A set with no such tin
is *linearly independent*.

![A painter in a paint-spattered coat stands before a wall painted in a smooth blend from blue to red, with two tins labelled u and v at his feet. At the door a salesman holds out a tin labelled u + v. The caption reads: Thank you, but I can mix that one myself. My wall looks the same with it or without it.](LA%20-%2004A%20-%20Comic.png)

<!-- Alternative picture: LA - 04A - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles: the span of a set of vectors, then linear independence.

## The span of a set of vectors

**Read:** Austin, [section 2.3](https://understandinglinearalgebra.org/sec-span.html). Study it
before going on.

**Key idea.**

- The *span* of `v₁, …, vₙ` is the set of all their linear combinations. With
  `A = [v₁ … vₙ]`, it is the set of vectors `b` for which `A·x = b` is consistent (Austin,
  Definition 2.3.2).
- `b` lies in the span exactly when adding it as an extra column creates no new pivot. In other
  words, `rank(hcat(A, b))` equals `rank(A)`.
- The columns of an `m × n` matrix span all of ℝᵐ exactly when there is a pivot in every row,
  which means `rank(A) = m` (Proposition 2.3.17). So at least `m` vectors are needed
  (Proposition 2.3.18).
- The usual trap: more vectors need not mean a bigger span. Three vectors of ℝ³ can span only a
  plane. Two vectors of the plane can span only a line.

**Worked example.** First, switch on the two settings this course uses throughout: exact
arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)) and the
stacked matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Which vectors can two vectors of ℝ³ reach? Austin's Activity 2.3.12 takes `v₁ = (1, 1, -1)` and
`v₂ = (0, 2, 1)`, the columns of `S` below. *Predict* whether `(-2, 0, 3)` and `(1, -2, 4)` lie
in their span, and what the span is.

```scala mdoc:passthrough
lesson.show("S := [[1, 0], [1, 2], [-1, 1]]", "rank(S)", "rank(hcat(S, [[-2], [0], [3]]))",
            "rank(hcat(S, [[1], [-2], [4]]))")
```

`S` has rank 2. It has two pivots, one per column, and none in the third row. So the two columns
do not span ℝ³: their span is a plane through the origin. Adding `(-2, 0, 3)` as a third column
leaves the rank at 2, so that vector lies in the plane. Adding `(1, -2, 4)` raises the rank to 3,
so that vector lies off the plane. The same answer says more. The three columns `v₁`, `v₂`,
`(1, -2, 4)` have a pivot in every row, so together they span all of ℝ³ (part 5 of the same
activity).

Which weights make `(-2, 0, 3)`? Its first two entries fix them. The first gives `c = -2`, and
then `c + 2d = 0` gives `d = 1`. The product checks all three entries:

```scala mdoc:passthrough
lesson.show("S * [[-2], [1]]")
```

Two vectors of the plane need not span it. In Austin's Example 2.3.9, `w = (2, -2)` is `-2` times
`v = (-1, 1)`. *Predict* both ranks:

```scala mdoc:passthrough
lesson.show("rank([[-1, 2], [1, -2]])", "rank([[-1, 2, 0], [1, -2, 2]])")
```

The rank is 1, in two rows, so the span is only the line through `v`. Adding `b = (0, 2)` creates
a second pivot, so `b` is not on that line.

**Your turn.**

1. *By hand, then check.* Are `(3, 0)` and `(-2, 2)` in the span of `v = (2, 1)` and
   `w = (1, 2)`? With which weights? (Austin, Activity 2.3.4, part 2.)
2. *With the tool.* Do the columns of `A = [[3, 0, -1, 1], [1, -1, 3, 7], [3, -2, 1, 5], [-1, 2, 2, 3]]`
   span ℝ⁴? Do those of `B = [[3, 0, -1, 4], [1, -1, 3, -1], [3, -2, 1, 3], [-1, 2, 2, 1]]`?
   (Austin, section 2.3, exercise 4.) The block below names them `A4` and `B4`.
3. *Explain why.* Can three vectors span ℝ⁴?

The link under this block opens the REPL with the data of exercises 1 and 2 defined:

```scala mdoc:passthrough
lesson.show("v := [[2], [1]]", "w := [[1], [2]]",
            "A4 := [[3, 0, -1, 1], [1, -1, 3, 7], [3, -2, 1, 5], [-1, 2, 2, 3]]",
            "B4 := [[3, 0, -1, 4], [1, -1, 3, -1], [3, -2, 1, 3], [-1, 2, 2, 1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** Both are: `(3, 0) = 2v - w` and `(-2, 2) = -2v + 2w`. For `(3, 0)`, the system
`2c + d = 3`, `c + 2d = 0` gives `c = 2` and `d = -1`. The other vector is solved the same way.
In fact every vector of the plane is in this span, because `v` and `w` give two pivots in two rows:

```scala mdoc:passthrough
lesson.show("2*v - w", "-2*v + 2*w", "rank(hcat(v, w))")
```

**2.** The columns of `A` do not span ℝ⁴, and those of `B` do. `A` has rank 3, so one row has no
pivot. `B` differs from `A` only in its last column, and it has rank 4:

```scala mdoc:passthrough
lesson.show("rank(A4)", "rank(B4)")
```

**3.** No. Each pivot sits in its own column, so three columns give at most three pivots. One of
the four rows is left without one (Austin, Proposition 2.3.18). The matrix below is the course's
own. It has three columns in ℝ⁴, and rank 3:

```scala mdoc:passthrough
lesson.show("rank([[1, 0, 0], [0, 1, 0], [0, 0, 1], [1, 1, 1]])")
```

</details>

## Linear independence

**Read:** Austin, [section 2.4](https://understandinglinearalgebra.org/sec-linear-dep.html).
Study it before going on.

**Key idea.**

- Vectors are *linearly dependent* when one of them is a combination of the others, and
  *linearly independent* otherwise (Austin, Definition 2.4.6).
- Equivalently, they are dependent when some weights, not all zero, combine them into the zero
  vector. In matrix terms, `A·x = 0` has a solution other than `x = 0` (Proposition 2.4.12).
- The columns of `A` are independent exactly when there is a pivot in every column, which means
  that `rank(A)` equals the number of columns (Proposition 2.4.8). So more than `m` vectors of
  ℝᵐ are always dependent (Proposition 2.4.9).
- A dependent vector adds nothing to the span: dropping it leaves the same span.
- For a square matrix, a pivot in every column is the same as a pivot in every row. Independent
  columns, columns that span ℝⁿ, an invertible matrix and `det(A) ≠ 0` all say the same thing
  ([LA 03A](../03a/) and [LA 03B](../03b/)).

**Worked example.** Here is a set with a hidden redundancy. In Austin's Example 2.4.3,
`w₁ = (2, 2, 0)`, `w₂ = (1, 1, -1)` and `w₃ = (-5, -5, 1)` are the columns of `D` below.
Every vector has equal first and second entries. *Predict* the rank.

```scala mdoc:passthrough
lesson.show("D := [[2, 1, -5], [2, 1, -5], [0, -1, 1]]", "rank(D)", "D * [[2], [1], [1]]", "det(D)")
```

The rank is 2, with three columns. One column has no pivot, so the columns are dependent. Where do
the weights `(2, 1, 1)` come from? From Austin's relation `w₃ = -2w₁ - w₂`, moved to one side as
`2w₁ + w₂ + w₃ = 0`. They are a nonzero solution of `D·x = 0`. The three vectors span only the
plane of `w₁` and `w₂`. For a square matrix, `det(D) = 0` says the same.

In part 1 of Austin's Activity 3.5.9, the third column of a matrix `B` is twice the first minus
the second. What happens if we change one entry? Change the bottom-right entry of `B` from 0 to 1,
and call the result `C`. This second matrix is the course's own. *Predict* both ranks.

```scala mdoc:passthrough
lesson.show("B := [[1, 3, -1], [-2, 0, -4], [1, 2, 0]]", "rank(B)",
            "submatrix(B, 1, 3, 3, 3) == 2*submatrix(B, 1, 3, 1, 1) - submatrix(B, 1, 3, 2, 2)",
            "C := [[1, 3, -1], [-2, 0, -4], [1, 2, 1]]", "rank(C)", "det(C)")
```

`B` has rank 2, and the comparison confirms the relation among its columns, so they are
dependent. `C` has rank 3. It has a pivot in every column, so its columns are independent. `C` is
square, so there is also a pivot in every row. Its columns span ℝ³, and `C` is invertible.
`det(C) = 6`, which is not zero, agrees.

**Your turn.**

1. *By hand, then check.* Are `(1, 2, 0)`, `(0, 1, 3)` and `(1, 3, 3)` linearly independent?
2. *With the tool.* Are the columns of `M = [[3, 2, 0], [-1, 0, -2], [2, 1, 1]]` independent? If
   not, set the free variable `x₃ = 1` and find a nonzero solution of `M·x = 0` with `solveSystem`.
   Then write one column as a combination of the others. (Austin, Activity 2.4.10.)
3. *Explain why.* For which `k` are `(2, 0, 1)`, `(4, -2, -1)` and `(0, 2, k)` dependent? Why
   does the same value of `k` decide whether they span ℝ³? (Austin, section 2.4, exercise 9.)

This link opens the REPL with the data defined: the vectors of exercise 1 as `a1`, `a2` and `a3`,
the matrix `M`, and the vectors of exercise 3 as the columns of `Mk`:

```scala mdoc:passthrough
lesson.prepare("a1 := [[1], [2], [0]]", "a2 := [[0], [1], [3]]", "a3 := [[1], [3], [3]]",
               "M := [[3, 2, 0], [-1, 0, -2], [2, 1, 1]]", "Mk := [[2, 4, 0], [0, -2, 2], [1, -1, k]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** No, they are dependent: `(1, 3, 3)` is the sum of the other two. Adding the first two
vectors by hand shows it. The rank, 2 and not 3, confirms it:

```scala mdoc:passthrough
lesson.show("rank(hcat([[1], [2], [0]], [[0], [1], [3]], [[1], [3], [3]]))",
            "[[1], [2], [0]] + [[0], [1], [3]] == [[1], [3], [3]]")
```

**2.** No. `M` has rank 2, and `-2v₁ + 3v₂ + v₃ = 0` for its columns `v₁`, `v₂`, `v₃`. So
`v₃ = 2v₁ - 3v₂`. With `x₃ = 1`, the first two rows of `M·x = 0` read `3x₁ + 2x₂ = 0` and
`-x₁ - 2 = 0`. They give `x₁ = -2` and `x₂ = 3`. The product checks all three rows:

```scala mdoc:passthrough
lesson.show("rank(M)", "solveSystem([[3*x1 + 2*x2 = 0], [-x1 = 2]], x1, x2)", "M * [[-2], [3], [1]]")
```

**3.** Only for `k = 3`. Put the vectors as the columns of a matrix, and expand along its first
row. The determinant is `2(-2k + 2) - 4(0 - 2) = 12 - 4k`, which vanishes only at `k = 3`. The
matrix is square, so rank 3 means two things at once. There is a pivot in every column, so the
vectors are independent. There is a pivot in every row, so they span ℝ³. That is why one value of
`k` decides both. At `k = 3` the third vector is `2(2, 0, 1) - (4, -2, -1)`:

```scala mdoc:passthrough
lesson.show("det([[2, 4, 0], [0, -2, 2], [1, -1, 3]])", "rank([[2, 4, 0], [0, -2, 2], [1, -1, 3]])",
            "2*[[2], [0], [1]] - [[4], [-2], [-1]]")
```

</details>

## Where the habit fails

Is it enough to check the vectors two at a time? No. In Austin's Example 2.4.11, take
`v₁ = (2, -4, 1, 0)`, `v₂ = (1, 1, 3, -2)` and `v₃ = (3, -3, 4, -2)`. No two of them are
multiples of one another. Yet the three are dependent: `v₃ = v₁ + v₂`. Only the rank of all three
together tells:

```scala mdoc:passthrough
lesson.show("rank(hcat([[2], [-4], [1], [0]], [[1], [1], [3], [-2]], [[3], [-3], [4], [-2]]))")
```

## Recall

Close this page and write down, without looking:

1. what the span of some vectors is, and how to decide whether `b` lies in it;
2. when the columns of a matrix span ℝᵐ, and when they are linearly independent;
3. what a nonzero solution of `A·x = 0` tells you about the columns of `A`.

<details markdown="1">
<summary>Compare with</summary>

1. The span is the set of all their linear combinations. `b` lies in it exactly when `A·x = b` is
   consistent. That happens when adding `b` as a column does not raise the rank.
2. They span ℝᵐ when there is a pivot in every row (`rank = m`), and they are independent when
   there is a pivot in every column (`rank = n`). For a square matrix the two coincide, and both
   mean that the matrix is invertible.
3. Its entries are weights, not all zero, that combine the columns into the zero vector. So the
   columns are dependent, and any column with a nonzero weight is a combination of the others.

</details>

## Mixed practice

1. Is `(1, 1, 1)` in the span of `(1, 0, 1)` and `(0, 1, 1)`?
2. For which `t` are the columns of `[[1, t], [t, 4]]` linearly dependent?
3. A matrix is `3 × 5`. Can its columns be linearly independent? Can they span ℝ³? Give an
   example.
4. Write `v₃ = (-2, 6, 2)` and `v₄ = (7, -1, 1)` as combinations of `v₁ = (2, -1, 0)` and
   `v₂ = (1, 2, 1)`, and describe the span of all four. (Austin, section 2.4, exercise 10.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** No. The first two entries force the weights `c = 1` and `d = 1`. Then the third entry is
`c + d = 2`, not 1. Adding `(1, 1, 1)` as a column raises the rank to 3:

```scala mdoc:passthrough
lesson.show("rank(hcat([[1, 0], [0, 1], [1, 1]], [[1], [1], [1]]))")
```

**2.** For `t = 2` and `t = -2`. The determinant `4 - t²` vanishes there
([LA 03B](../03b/)). At both values the rank drops to 1:

```scala mdoc:passthrough
lesson.show("rank([[1, 2], [2, 4]])", "rank([[1, -2], [-2, 4]])")
```

**3.** Its columns are never independent, and they can span ℝ³. Five vectors of ℝ³ are always
dependent (Austin, Proposition 2.4.9). But three pivots, one in each row, are possible. The
example below is the course's own:

```scala mdoc:passthrough
lesson.show("rank([[1, 0, 0, 1, 2], [0, 1, 0, 3, 4], [0, 0, 1, 5, 6]])")
```

**4.** `v₃ = -2v₁ + 2v₂` and `v₄ = 3v₁ + v₂`, so the span of all four is the plane spanned by
`v₁` and `v₂`. The third entries give the weight of `v₂`, 2 and 1. The first entries then give the
weight of `v₁`:

```scala mdoc:passthrough
lesson.show("v1 := [[2], [-1], [0]]", "v2 := [[1], [2], [1]]", "-2*v1 + 2*v2", "3*v1 + v2",
            "rank(hcat(v1, v2, [[-2], [6], [2]], [[7], [-1], [1]]))")
```

</details>

## More practice

Austin's exercises at the end of
[section 2.3](https://understandinglinearalgebra.org/sec-span.html) (subsection 2.3.5) and of
[section 2.4](https://understandinglinearalgebra.org/sec-linear-dep.html) (subsection 2.4.6).

## Next

This lesson decided span and independence by counting pivots. [LA 04B](../04b/) turns the span of
a matrix's columns and the solutions of `A·x = 0` into subspaces: the column space and the null
space. It measures them with bases and dimensions.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Activities 2.3.4 and 2.3.12, Example 2.3.9, exercise 4 of section 2.3, Examples 2.4.3 and 2.4.11,
Activity 2.4.10, exercises 9 and 10 of section 2.4, and the matrix `B` of Activity 3.5.9.
**Changes:** the computations are done with Leonardo where the book uses Sage, membership in a
span is tested by comparing ranks, and the prose is this course's own. No passage of the book is
reproduced. The matrix `C` is `B` with its bottom-right entry changed from 0 to 1, and is not in
the book. The warm-up, exercise 3 of the first cycle, exercise 1 of the second and mixed practice
1 to 3 are the course's own. The picture was made with an image generator from the course's own
prompt; its stick-figure alternative is set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
