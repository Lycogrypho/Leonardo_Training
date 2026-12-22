---
title: "LA 05A - Orthogonal complements and projections"
permalink: /la/05a/
nav_order: 10
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 05A - Orthogonal complements and projections

**Goal:** after this lesson you can find every vector orthogonal to a subspace. You can also split
a vector into its projection onto the subspace plus a part orthogonal to it.

**Before you start**

- **Prerequisites:** [LA 04B](../04b/) (null space, rank plus nullity) and [LA 01C](../01c/) (dot
  product, orthogonality). The transpose comes from [LA 01B](../01b/).
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 6.2, Orthogonal complements and the matrix transpose](https://understandinglinearalgebra.org/sec-transpose.html),
  and [section 6.3, Orthogonal bases and projections](https://understandinglinearalgebra.org/sec-orthogonal-bases.html).
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [4.11](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.11%3A_Orthogonality),
  up to its orthogonal projections. Nicholson, *Linear Algebra with Applications*,
  [5.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/05%3A_Vector_Space_R/5.03%3A_Orthogonality)
  and
  [8.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.01%3A_Orthogonal_Complements_and_Projections).
- **Time:** two sessions of about 25 minutes, five minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:** no command new to the course. The lesson leans on
[`transpose`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations) and
[`dot`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms), with
[`solveSystem`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solvesystem--linear-systems)
and `rank` from earlier lessons.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. A `3 × 5` matrix has rank 2. What is the dimension of its null space?
2. Are `(1, 2, -1)` and `(3, -1, 1)` orthogonal?
3. What is the transpose of `[[1, 2, 3], [4, 5, 6]]`?

<details markdown="1">
<summary>Answers</summary>

1. It is `3`. Rank plus nullity is the number of columns, and `2 + 3 = 5`.
2. Yes. Their dot product is `3 - 2 - 1 = 0`.
3. It is `[[1, 4], [2, 5], [3, 6]]`. The rows become the columns.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Two vectors are orthogonal when their dot product is zero. What does it mean for a vector to be
orthogonal to a whole subspace? This lesson grows the idea from pairs of vectors to subspaces. The
vectors orthogonal to a subspace `W` form a subspace of their own, `W⊥`. Every vector splits into
a piece inside `W` plus a piece in `W⊥`. That split drives least squares in the next lesson, every
line of best fit, and the decompositions later in the course.

Think of `W` as a floor and of a vector `b` as a stick standing on it. At noon the sun is straight
overhead. Then the stick's shadow on the floor is the *projection* of `b` onto `W`: the point of
the floor closest to the stick's tip. The line that drops from the tip to the end of the shadow
stands at a right angle to the floor. A pole that stands straight up casts no shadow at all, so it
lies in `W⊥`.

![In a sunny town square at noon, a man holds a slanted pole tagged b over ground marked W in chalk. A chalk line drops straight down from the pole's tip to the end of its short shadow, with a right-angle mark. Beside him a boy holds a flagpole straight up, and it casts no shadow at all. The caption reads: At noon a shadow is as close to the tip as the ground can get. Stand up straight and you have none.](LA%20-%2005A%20-%20Comic.png)

<!-- Alternative picture: LA - 05A - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first covers the orthogonal complement, and the second covers
orthogonal bases and projections. A short last section shows the projection formula failing on a basis that is not
orthogonal.

## The orthogonal complement

**Read:** Austin, [section 6.2](https://understandinglinearalgebra.org/sec-transpose.html).
Study it before going on.

**Key idea.**

- The *orthogonal complement* `W⊥` of a subspace `W` of ℝᵐ is the set of vectors orthogonal to
  every vector of `W` (Austin, Definition 6.2.4). It is a subspace. To test a vector against `W`,
  it is enough to test it against a basis of `W`.
- If the columns of `A` span `W`, the entries of `Aᵀx` are the dot products of `x` with those
  columns (Proposition 6.2.11). So `W⊥` is the null space of the transpose,
  `Col(A)⊥ = Nul(Aᵀ)` (Proposition 6.2.13). You find it with the free variables, as in LA 04B.
- The dimensions add up: `dim W + dim W⊥ = m` (Proposition 6.2.17). This is rank plus nullity
  for `Aᵀ`, whose rank equals the rank of `A` (Proposition 6.2.16).
- The usual trap: `W⊥` is `Nul(Aᵀ)`, not `Nul(A)`. `Nul(A)` holds weights for the columns and
  lives in ℝⁿ. `W⊥` lives in ℝᵐ, beside `W`.

**Worked example.** This course uses two settings throughout, so switch them on first: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the stacked matrix
display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Which vectors of ℝ⁴ are orthogonal to a whole plane? Austin's Example 6.2.12 takes the plane `W`
spanned by `(1, 0, 2, 1)` and `(2, 1, 3, 4)`. These are the columns of `A` below. *Predict* the
dimension of `W⊥` before you open the block.

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [0, 1], [2, 3], [1, 4]]", "transpose(A)",
            "expand solveSystem([[x1 + 2*x3 + x4 = 0], [2*x1 + x2 + 3*x3 + 4*x4 = 0]], x1, x2)")
```

The two equations are the rows of `Aᵀ` times `x = (x1, x2, x3, x4)`. `solveSystem` solves for
the pivot variables `x1` and `x2`. Then `expand` multiplies out each answer. Leonardo writes the
answer out with all its brackets ([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)).
It reads `x1 = -2x3 - x4` and `x2 = x3 - 2x4`, with `x3` and `x4` free.

Setting `x3 = 1, x4 = 0` and then `x3 = 0, x4 = 1` gives a basis of `W⊥`. Let's check it. `Aᵀ`
times both vectors at once gives the zero matrix. The dimensions add up to the 4 of ℝ⁴, where
`size(A, 1)` counts the rows of `A`:

```scala mdoc:passthrough
lesson.show("v1 := [[-2], [1], [1], [0]]", "v2 := [[-1], [-2], [0], [1]]",
            "transpose(A) * hcat(v1, v2)", "rank(A) + rank(hcat(v1, v2)) == size(A, 1)")
```

So the dimension of `W⊥` is 2. `W` and `W⊥` are both planes. They are two planes of ℝ⁴ that
meet only at the origin, at right angles.

**Your turn.**

1. *By hand, then check.* Find a basis of `W⊥` when `W` is the line of ℝ³ spanned by
   `w = (1, -1, 2)`, and check the dimensions.
2. *With the tool.* Find a basis of `W⊥` for the subspace `W` of ℝ⁴ spanned by
   `(-2, 2, 2, -4)` and `(-2, 3, 5, -5)`, the columns of `B` below, and check the dimensions.
   (Austin, section 6.2, exercise 1.)
3. *Explain why.* For the worked example's `A`, `Nul(A)` holds only the zero vector, yet `W⊥` is a
   plane. Why is that no contradiction? What does `nullspace(A)` answer?

The link under this block opens the REPL with the matrix of exercise 2 defined, beside the worked
example's `A`:

```scala mdoc:passthrough
lesson.show("B := [[-2, -2], [2, 3], [2, 5], [-4, -5]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `W⊥` is the plane `x₁ - x₂ + 2x₃ = 0`, with basis `(1, 1, 0)` and `(-2, 0, 1)`. The one
equation says that `x` is orthogonal to `w`. With `x₂` and `x₃` free, `x₁ = x₂ - 2x₃`.
Setting `x₂ = 1, x₃ = 0` and then `x₂ = 0, x₃ = 1` gives the two vectors. `W` is a line and `W⊥`
a plane, so the dimensions add up: `1 + 2 = 3`.

```scala mdoc:passthrough
lesson.show("w := [[1], [-1], [2]]", "dot(w, [[1], [1], [0]])", "dot(w, [[-2], [0], [1]])")
```

**2.** `W⊥` is the plane with basis `(-2, -3, 1, 0)` and `(-1, 1, 0, 1)`. The equations are the
rows of `Bᵀ` times `x`. Leonardo leaves the division by `-2` undone, so its answer reads
`x1 = -2x3 - x4` and `x2 = -3x3 + x4` once simplified. Setting `x3 = 1, x4 = 0` and then
`x3 = 0, x4 = 1` gives the two basis vectors. `W` and `W⊥` are both planes, and `2 + 2 = 4`:

```scala mdoc:passthrough
lesson.show("expand solveSystem([[-2*x1 + 2*x2 + 2*x3 - 4*x4 = 0], [-2*x1 + 3*x2 + 5*x3 - 5*x4 = 0]], x1, x2)",
            "n1 := [[-2], [-3], [1], [0]]", "n2 := [[-1], [1], [0], [1]]",
            "transpose(B) * hcat(n1, n2)", "rank(B) + rank(hcat(n1, n2)) == size(B, 1)")
```

**3.** There is no contradiction, because `Nul(A)` and `W⊥` are different spaces. `Nul(A)` holds
the weights `x` of ℝ² with `A·x = 0`. The two columns of `A` are independent, since the rank is 2
and there are two columns. So only the zero weights give zero. `W⊥` is `Nul(Aᵀ)`, a subspace of ℝ⁴.
`nullspace` answers `false` when there is no non-zero vector to return:

```scala mdoc:passthrough
lesson.show("rank(A)", "nullspace(A)")
```

</details>

## Orthogonal bases and projections

**Read:** Austin,
[section 6.3](https://understandinglinearalgebra.org/sec-orthogonal-bases.html). Study it before
going on.

**Key idea.**

- An *orthogonal set* is a set of non-zero vectors, each orthogonal to the others (Definition
  6.3.2). It is always linearly independent (Proposition 6.3.6).
- If `w₁, …, wₙ` is an orthogonal basis and `b` lies in their span, the weight of `wᵢ` in `b` is
  `(b·wᵢ)/(wᵢ·wᵢ)` (Proposition 6.3.5). Each weight takes one dot product, and there is no
  system to solve.
- The same sum, over an orthogonal basis of a subspace `W`, gives the *orthogonal projection*
  `b̂` of `b` onto `W` (Proposition 6.3.18). It is the vector of `W` closest to `b`, the one for
  which `b - b̂` is orthogonal to `W` (Definition 6.3.14). So `b = b̂ + (b - b̂)` splits `b` into a
  piece in `W` plus a piece in `W⊥` (Proposition 6.3.22).
- Collecting the terms gives the *projection matrix*
  `P = w₁w₁ᵀ/(w₁·w₁) + … + wₙwₙᵀ/(wₙ·wₙ)`, and `P·b = b̂`.
- The usual trap: both formulas need an orthogonal basis. Check that first, with one `dot` per
  pair.

**Worked example.** How much work does an orthogonal basis save? Austin's Activity 6.3.7 gives three vectors of ℝ³ and `b = (2, 4, -4)`. The
three `dot` lines check that the basis is orthogonal. *Predict* the weights before you open the
block.

```scala mdoc:passthrough
lesson.show("w1 := [[1], [-1], [1]]", "w2 := [[1], [1], [0]]", "w3 := [[1], [-1], [-2]]",
            "dot(w1, w2)", "dot(w1, w3)", "dot(w2, w3)", "b := [[2], [4], [-4]]",
            "dot(b, w1) / dot(w1, w1)", "dot(b, w2) / dot(w2, w2)", "dot(b, w3) / dot(w3, w3)",
            "-2*w1 + 3*w2 + w3 == b")
```

Three dot products and three divisions give `b = -2w₁ + 3w₂ + w₃`. There was no system to solve.
The last line checks the result exactly.

Now let's project onto a plane. `W` is spanned by `w₁ = (2, 2, -1)` and `w₂ = (1, 0, 2)`, and
`b = (3, 9, 6)` (Austin, Activity 6.3.15 and Example 6.3.20). These are new vectors, so the block
redefines `w1`, `w2` and `b`. `dot(w1, w2)` is 0, so the projection formula applies. *Predict* the two weights of
`b̂`.

```scala mdoc:passthrough
lesson.show("w1 := [[2], [2], [-1]]", "w2 := [[1], [0], [2]]", "b := [[3], [9], [6]]", "dot(w1, w2)",
            "dot(b, w1) / dot(w1, w1)", "dot(b, w2) / dot(w2, w2)", "2*w1 + 3*w2")
```

The weights are 2 and 3, so `b̂ = (7, 4, 4)`. The projection matrix does the same job for every
`b` at once. A definition with names on the right stores the formula and echoes it
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). So the next line types the name to
see its value:

```scala mdoc:passthrough
lesson.show("P := (1/dot(w1, w1)) * w1 * transpose(w1) + (1/dot(w2, w2)) * w2 * transpose(w2)", "P",
            "bhat := P * b", "bhat", "b - bhat", "dot(b - bhat, w1)", "dot(b - bhat, w2)",
            "P * P == P", "rank(P)")
```

`P` sends `b` to the same `(7, 4, 4)`. What it leaves out is `b - b̂ = (-4, 5, 2)`. This piece is
orthogonal to both basis vectors, so it is orthogonal to the whole plane. In the picture, it is
the line from the end of the shadow up to the tip. Projecting twice changes nothing
(`P·P = P`). The rank of `P` is 2, the dimension of the plane it projects onto.

**Your turn.**

1. *By hand, then check.* Write `b = (7, 4)` in the orthogonal basis `w₁ = (1, 2)`,
   `w₂ = (-2, 1)` of ℝ², with one dot product per weight. (Austin, Preview Activity 6.3.1.)
2. *With the tool.* `w₁ = (1, 1, 1)` and `w₂ = (1, -2, 1)` span a plane `W`. Check that they are
   orthogonal, project `b = (2, 1, -1)` onto `W`, and find the projection matrix and its rank.
   (Austin, section 6.3, exercise 1.) The link under the next block opens the REPL with `w1`,
   `w2` and `b` redefined.
3. *Explain why.* Why is `P·P = P` for every projection matrix, and why is the rank of `P` the
   dimension of `W`?

```scala mdoc:passthrough
lesson.show("w1 := [[1], [1], [1]]", "w2 := [[1], [-2], [1]]", "b := [[2], [1], [-1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The weights are `3` and `-2`. For the first, `b·w₁ = 15` and `w₁·w₁ = 5`. For the second,
`b·w₂ = -10` and `w₂·w₂ = 5`. The names `a1`, `a2` and `y` keep these data apart from those of
exercise 2:

```scala mdoc:passthrough
lesson.show("a1 := [[1], [2]]", "a2 := [[-2], [1]]", "y := [[7], [4]]",
            "dot(y, a1) / dot(a1, a1)", "dot(y, a2) / dot(a2, a2)", "3*a1 - 2*a2 == y")
```

**2.** The projection is `b̂ = (1/2, 1, 1/2)`, and the projection matrix has rank 2.
`dot(w1, w2)` is 0, so the formula applies. `b - b̂` is orthogonal to both vectors. Do we need to
define `P` again? No. `P` was stored as a formula in `w1` and `w2`
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), so with the new vectors it is the
projection matrix of this plane:

```scala mdoc:passthrough
lesson.show("dot(w1, w2)", "bhat := (dot(b, w1)/dot(w1, w1)) * w1 + (dot(b, w2)/dot(w2, w2)) * w2",
            "bhat", "dot(b - bhat, w1)", "dot(b - bhat, w2)", "P", "P * b == bhat", "rank(P)")
```

**3.** `P·b` already lies in `W`, and projecting a vector of `W` leaves it where it is. So
`P(P·b) = P·b` for every `b`. For the rank: every `P·b` lies in `W`, and every `w` of `W` is
`P·w`. So the column space of `P` is `W`, and its rank is `dim W`. Here is the check for the plane
of exercise 2:

```scala mdoc:passthrough
lesson.show("P * P == P", "P * w1 == w1", "P * w2 == w2")
```

</details>

## Where the habit fails

The habit is to project onto each basis vector and add. It works only for an orthogonal basis.
The plane of the second worked example is also spanned by `w₁ = (2, 2, -1)` and
`v = (3, 2, 1)`, which is `w₁ + w₂`. These two vectors are not orthogonal. *Predict* whether the
sum still gives `(7, 4, 4)`.

```scala mdoc:passthrough
lesson.show("w1 := [[2], [2], [-1]]", "v := [[3], [2], [1]]", "b := [[3], [9], [6]]", "dot(w1, v)",
            "wrong := (dot(b, w1)/dot(w1, w1)) * w1 + (dot(b, v)/dot(v, v)) * v", "wrong",
            "dot(b - wrong, w1)")
```

`dot(w1, v)` is not 0, and the sum is not `(7, 4, 4)`. It is a vector of the plane, but not the
closest one, because `b` minus it is not orthogonal to `w₁`. **Make the basis orthogonal first.**
The method that does it is Gram-Schmidt, the first cycle of the next lesson.

## Recall

Close this page and write down, without looking:

1. what `W⊥` is, and how to compute it from vectors that span `W`;
2. how the dimensions of `W` and `W⊥` are related;
3. the projection formula, and the condition it needs;
4. what is special about `b - b̂`.

<details markdown="1">
<summary>Compare with</summary>

1. `W⊥` is the set of vectors orthogonal to every vector of `W`. Put the spanning vectors as the
   columns of `A`. Then `W⊥ = Nul(Aᵀ)`: solve `Aᵀx = 0` for the pivot variables, and read a basis
   off the free variables.
2. They add up to the dimension of the whole space: `dim W + dim W⊥ = m`.
3. `b̂ = Σ (b·wᵢ)/(wᵢ·wᵢ) wᵢ`, or `b̂ = P·b`. The basis `w₁, …, wₙ` of `W` must be orthogonal.
4. It is orthogonal to `W`. So `b = b̂ + (b - b̂)` splits `b` into a piece in `W` and a piece in
   `W⊥`. And `b̂` is the vector of `W` closest to `b`.

</details>

## Mixed practice

1. Project `b = (1, 1, 1)` onto the line `L` spanned by `(1, 2, -2)`. Find the projection matrix
   of `L` and its rank.
2. `(1, 1, 1, 1)` and `(0, 1, 1, -2)` span a plane `W` of ℝ⁴. Split `b = (9, 2, -2, 3)` as
   `b̂ + b⊥`, with `b̂` in `W` and `b⊥` in `W⊥`, and find a basis of `W⊥`.
3. Find the rank of `M = [[1, 2, 3], [2, 4, 6]]`, the dimension of its null space, and a basis
   of `Col(M)⊥`.
4. For which `k` is `(1, k, 2)` in `W⊥`, where `W` is spanned by `(3, -1, 1)` and `(1, 1, -3)`?
5. Can a non-zero vector lie in both `W` and `W⊥`?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers are
small, work on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** The projection is `b̂ = (1/9, 2/9, -2/9)`. The projection matrix `uuᵀ/9` has rank 1, the
dimension of the line. A single vector `u = (1, 2, -2)` is an orthogonal basis of `L`, with
`b·u = 1` and `u·u = 9`. The data are Austin's, from Activity 6.3.21:

```scala mdoc:passthrough
lesson.show("u := [[1], [2], [-2]]", "(dot([[1], [1], [1]], u)/dot(u, u)) * u",
            "Pu := (1/dot(u, u)) * u * transpose(u)", "Pu", "rank(Pu)")
```

**2.** The split is `b̂ = (3, 2, 2, 5)` and `b⊥ = (6, 0, -4, -2)`. `W⊥` has basis `(0, -1, 1, 0)`
and `(-3, 2, 0, 1)`. The data are Austin's, from Activity 6.3.21, and `b` is called `d` here. The
two spanning vectors are orthogonal, so the weights are `12/4 = 3` and `-6/6 = -1`. `W⊥` is the
null space of the `2 × 4` matrix with rows `(1, 1, 1, 1)` and `(0, 1, 1, -2)`. With `x₃` and `x₄`
free, `x₂ = -x₃ + 2x₄` and `x₁ = -3x₄`. The last two lines check that both basis vectors are
orthogonal to `W`, and that `b⊥` is `-4` times the first minus twice the second:

```scala mdoc:passthrough
lesson.show("z1 := [[1], [1], [1], [1]]", "z2 := [[0], [1], [1], [-2]]", "d := [[9], [2], [-2], [3]]",
            "dot(z1, z2)", "dhat := (dot(d, z1)/dot(z1, z1)) * z1 + (dot(d, z2)/dot(z2, z2)) * z2",
            "dhat", "d - dhat",
            "transpose(hcat(z1, z2)) * hcat([[0], [-1], [1], [0]], [[-3], [2], [0], [1]])",
            "d - dhat == -4*[[0], [-1], [1], [0]] - 2*[[-3], [2], [0], [1]]")
```

**3.** The rank is 1, the null space has dimension 2, and `Col(M)⊥` is the line spanned by
`(2, -1)`. The second row is twice the first, so there is one pivot. Rank plus nullity is
`1 + 2 = 3`, the number of columns ([LA 04B](../04b/)). `Col(M)` is the line of ℝ² spanned by
`(1, 2)`. So `Col(M)⊥ = Nul(Mᵀ)` is a line of ℝ² too, and `1 + 1 = 2`:

```scala mdoc:passthrough
lesson.show("M := [[1, 2, 3], [2, 4, 6]]", "rank(M)", "transpose(M) * [[2], [-1]]")
```

**4.** `k = 5`. Orthogonality to the two spanning vectors gives `3 - k + 2 = 0` and
`1 + k - 6 = 0`, and both say `k = 5`:

```scala mdoc:passthrough
lesson.show("transpose([[3, 1], [-1, 1], [1, -3]]) * [[1], [5], [2]]")
```

**5.** No. Such a vector `v` would be orthogonal to itself, so `v·v = 0`. But `v·v` is the squared
length of `v` ([LA 01C](../01c/)), so `v = 0`. Austin asks this as Checkpoint 6.2.21.

</details>

## More practice

Austin's exercises at the end of
[section 6.2](https://understandinglinearalgebra.org/sec-transpose.html) (subsection 6.2.6) and of
[section 6.3](https://understandinglinearalgebra.org/sec-orthogonal-bases.html) (subsection
6.3.5).

## Next

[LA 05B](../05b/) builds an orthogonal basis from any basis, by Gram-Schmidt. Then it uses this
lesson's projection to answer systems that have no solution, by least squares.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Example 6.2.12, exercise 1 of section 6.2, Checkpoint 6.2.21, Preview Activity 6.3.1, Activities
6.3.7, 6.3.15 and 6.3.21, Example 6.3.20, and exercise 1 of section 6.3. **Changes:** the
computations are done with Leonardo where the book uses Sage. Projections are built from an
orthogonal basis, so they stay exact, where Example 6.3.20 normalises it. The prose is this
course's own. No passage of the book is reproduced. The warm-up, exercise 1 of the first cycle,
the "explain why" exercises, the basis that is not orthogonal, and mixed practice 3 and 4 are the
course's own. The picture was made with an image generator from the course's own prompt; its
stick-figure alternative is set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
