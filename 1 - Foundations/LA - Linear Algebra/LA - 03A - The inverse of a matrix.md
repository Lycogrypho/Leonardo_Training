---
title: "LA 03A - The inverse of a matrix"
permalink: /la/03a/
nav_order: 6
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 03A - The inverse of a matrix

**Goal:** decide whether a square matrix has an inverse, find it by elimination, and use it to
solve every system with that matrix at once.

**Before you start**

- **Prerequisites:** [LA 01A](../01a/) and [LA 01B](../01b/) for products of matrices, and
  [LA 02A](../02a/) for elimination written with elementary matrices.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 3.1, Invertibility](https://understandinglinearalgebra.org/sec-matrix-inverse.html),
  subsections 3.1.1 to 3.1.3.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [2.6](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/02%3A_Matrices/2.06%3A__The_Identity_and_Inverses)
  and
  [2.7](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/02%3A_Matrices/2.07%3A_Finding_the_Inverse_of_a_Matrix);
  Nicholson, *Linear Algebra with Applications*,
  [2.4](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/02%3A_Matrix_Algebra/2.04%3A_Matrix_Inverses).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:** [`inv`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations), and
[`hcat`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#block-matrices--a-number-counts-as-a-11-block-in-hcatvcatblkdiagkron)
from LA 02A to put the identity beside a matrix.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Which elementary matrix subtracts 3 times row 1 from row 2 of a matrix with three rows?
2. You have `A = LU`, with `L` lower triangular and `U` upper triangular. To solve `A·x = b`,
   which two triangular systems do you solve, and in what order?
3. Compute `[[1, 2], [3, 4]] · (2, -1)`.

<details markdown="1">
<summary>Answers</summary>

1. `[[1, 0, 0], [-3, 1, 0], [0, 0, 1]]`. It is the identity with `-3` in row 2, column 1.
2. First `L·y = b`, from the top down, then `U·x = y`, from the bottom up (LA 02B).
3. `(0, 2)`. It is twice the first column minus the second: `(2, 6) - (2, 4)`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

A matrix acts on vectors: `A` takes `x` to `A·x`. Solving `A·x = b` asks the reverse question:
which `x` lands on `b`? Sometimes one matrix answers that question for every `b` at once. That
matrix is the *inverse* of `A`, written `A⁻¹`, and with it solving a system becomes a single
product. The inverse also tells which matrices lose information: they are the ones that have no
inverse.

Think of the inverse as an undo button. You put on your socks, then your shoes. To undo that, you
take off the shoes first, then the socks. Matrices work the same way: the undo of a product runs
in reverse order. Some actions have no undo at all. A matrix that squashes the whole plane onto
one line cannot be reversed, because many vectors land on the same point.

![A man in a bathrobe sits on the edge of his bed taking off his shoes, tagged A, over socks marked B. A framed embroidery on the wall reads (AB) inverse equals B inverse times A inverse. A hat tagged C lies on the floor. The caption reads: Shoes off first, then the socks. The hat, I am afraid, has no undo.](LA%20-%2003A%20-%20Comic.png)

<!-- Alternative picture: LA - 03A - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. In the first, the inverse undoes a matrix: you find inverses by
elimination and meet matrices that have none. The second is about solving with an inverse.

## The inverse undoes a matrix

**Read:** Austin, [section 3.1](https://understandinglinearalgebra.org/sec-matrix-inverse.html),
subsections 3.1.1 and 3.1.2. Study them before going on.

**Key idea.**

- A square matrix `A` is *invertible* when some `B` gives `AB = I`. Then `BA = I` as well, and
  `B` is the inverse `A⁻¹` (Austin, Definition 3.1.2 and Proposition 3.1.8). A square matrix with
  no inverse is called *singular*.
- To find `A⁻¹`, row reduce `[A | I]`. If the left half becomes `I`, the right half is `A⁻¹`
  (Proposition 3.1.7). In the language of LA 02A, the product of the elementary matrices that turn
  `A` into `I` is `A⁻¹`.
- If elimination leaves a row of zeros in the left half, it can never become `I`, and `A` is
  singular. This happens, for instance, when one column is a multiple of another.
- The usual trap: `A⁻¹` is not the matrix of the reciprocals of the entries.

**Worked example.** First, switch on the two settings this course uses throughout. The first is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The second is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What undoes a rotation? In Austin's Example 3.1.3, `A` rotates the plane by 90 degrees
counterclockwise, and `B` rotates it by 90 degrees clockwise. *Predict* the products `AB` and
`BA` before you open the block. `inv` computes the inverse:

```scala mdoc:passthrough
lesson.show("A := [[0, -1], [1, 0]]", "B := [[0, 1], [-1, 0]]",
            "A * B == eye(2)", "B * A == eye(2)", "inv(A) == B")
```

One rotation undoes the other, in either order, so each is the inverse of the other.

How do we find an inverse we cannot guess? By elimination. Let's work Austin's Example 3.1.5,
where `A` is redefined as `[[1, 2], [1, 1]]`. `hcat(A, eye(2))` is `[A | I]`. Three row
operations turn the left half into `I`. `E1` subtracts row 1 from row 2, `E2` multiplies row 2 by
`-1`, and `E3` subtracts twice row 2 from row 1. *Predict* what the right half becomes.

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [1, 1]]", "hcat(A, eye(2))",
            "E1 := [[1, 0], [-1, 1]]", "E2 := [[1, 0], [0, -1]]", "E3 := [[1, -2], [0, 1]]",
            "E1 * hcat(A, eye(2))", "E3 * E2 * E1 * hcat(A, eye(2))", "E3 * E2 * E1 == inv(A)")
```

The left half is now `I`, and the right half is `[[-1, 2], [1, -1]]`. The right half is the
product `E3·E2·E1` of the three operations, and that is what `inv` computes.

Does every square matrix have an inverse? No. The columns of `C` below, from Austin's Activity
3.1.4, are multiples of one another. So `C·x` only reaches one line. *Predict* what elimination
does to `[C | I]`. Here `R` adds twice row 1 to row 2:

```scala mdoc:passthrough
lesson.show("C := [[-2, 1], [4, -2]]", "inv(C)", "R := [[1, 0], [2, 1]]", "R * hcat(C, eye(2))")
```

`inv` has nothing to return, so it leaves the call unevaluated
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). Elimination shows why. The left
half of the second row is now zero, so no row operation can make that half `I`. `C` is singular.

**Your turn.**

1. *By hand, then check.* Find the inverse of `K = [[3, -2], [1, -1]]` by row reducing
   `[K | I]`, then check it with a product. (Austin, Activity 3.1.4.)
2. *With the tool.* Find the inverse of `L = [[1, 0, 0], [-2, 1, 0], [3, -4, 1]]`, and check both
   products with `L`. What shape does the inverse have? (Austin, section 3.1, exercise 3.)
3. *Explain why.* Can a square matrix with two equal columns be invertible? Test your answer on
   `[[1, 1, 2], [3, 3, 0], [5, 5, 1]]`. (Austin, section 3.1, exercise 8, asks the same about
   any such matrix.)

The link under this block opens the REPL with `K` and `L` defined:

```scala mdoc:passthrough
lesson.show("K := [[3, -2], [1, -1]]", "L := [[1, 0, 0], [-2, 1, 0], [3, -4, 1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `K⁻¹ = [[1, -2], [1, -3]]`. Start from `[K | I]` and interchange the rows, to get
`[1, -1 | 0, 1]` on top. Subtract 3 times the new row 1 from row 2, to get `[0, 1 | 1, -3]`.
Then add row 2 to row 1, to get `[1, 0 | 1, -2]`. The product with `K` gives back the identity:

```scala mdoc:passthrough
lesson.show("inv(K)", "K * [[1, -2], [1, -3]] == eye(2)")
```

**2.** `L⁻¹ = [[1, 0, 0], [2, 1, 0], [5, 4, 1]]`. It is lower triangular, like `L`. Both products
are the identity:

```scala mdoc:passthrough
lesson.show("inv(L)", "L * inv(L) == eye(3)", "inv(L) * L == eye(3)")
```

The two multipliers below the diagonal only change sign, but the corner entry is `5`, not `-3`.
Undoing several row operations at once mixes them. That is why we compute the inverse instead of
guessing it.

**3.** No. Suppose columns `i` and `j` are equal. Take the vector with `1` in place `i`, `-1` in
place `j` and zeros elsewhere. The matrix sends it to `0`, and it sends the zero vector to `0`
too. Two different vectors land on the same point, so no matrix can undo the action. On the given
matrix, `inv` stays unevaluated:

```scala mdoc:passthrough
lesson.show("inv([[1, 1, 2], [3, 3, 0], [5, 5, 1]])")
```

</details>

## Solving with an inverse

**Read:** Austin, [section 3.1](https://understandinglinearalgebra.org/sec-matrix-inverse.html),
subsection 3.1.3. Study it before going on.

**Key idea.**

- If `A` is invertible, `A·x = b` has the solution `x = A⁻¹b` for every `b` (Austin,
  Proposition 3.1.6). It has no other: multiplying `A·x = b` by `A⁻¹` forces it.
- The inverse of a product reverses the order: `(AB)⁻¹ = B⁻¹A⁻¹` (Proposition 3.1.10). The undo
  of "`B`, then `A`" is "undo `A`, then undo `B`", as with the transpose in [LA 01B](../01b/).
- A `2 × 2` matrix `[[a, b], [c, d]]` is invertible exactly when `ad - bc ≠ 0`, and then its
  inverse is `1/(ad - bc)` times `[[d, -b], [-c, a]]` (the formula after Proposition 3.1.10).
- In exact mode `inv` answers in exact fractions.
- The usual trap: `(AB)⁻¹` is not `A⁻¹B⁻¹`, because matrix products do not commute.

**Worked example.** What does an inverse give us when we solve a system? Austin's Activity 3.1.9
solves one with an inverse, and `A` is redefined as its matrix. *Predict* how many solutions
`A·x = (3, 4, 3)` has, once you know that `inv(A)` exists.

```scala mdoc:passthrough
lesson.show("A := [[1, 0, 2], [2, 2, 1], [1, 1, 1]]", "inv(A)", "inv(A) * [[3], [4], [3]]",
            "solveSystem([[x + 2*z = 3], [2*x + 2*y + z = 4], [x + y + z = 3]], x, y, z)")
```

The product `A⁻¹b` and `solveSystem` agree on the one solution, `(-1, 2, 2)`.

The same activity pairs `A` with a second matrix, now named `B`. *Predict* which order of the
two inverses gives `(AB)⁻¹`:

```scala mdoc:passthrough
lesson.show("B := [[1, -2, -1], [-1, 5, 6], [5, -4, 6]]",
            "inv(A * B) == inv(B) * inv(A)", "inv(A * B) == inv(A) * inv(B)")
```

The reversed order gives `(AB)⁻¹`. The order of the factors does not.

Finally, let's try the `2 × 2` formula on a matrix of the course's own, `A = [[1, 2], [3, 4]]`.
Here `ad - bc = 4 - 6 = -2`. *Predict* which entries of `A⁻¹` are fractions.

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [3, 4]]", "inv(A)", "inv(A) == 1/(1*4 - 2*3) * [[4, -2], [-3, 1]]")
```

The inverse is `[[-2, 1], [3/2, -1/2]]`. Its second row holds the fractions, and they stay exact.
The number `ad - bc` decides whether the inverse exists. For the singular `C` of the first cycle
it is `(-2)(-2) - 1·4 = 0`. This number is the *determinant*, the subject of [LA 03B](../03b/).

**Your turn.**

1. *By hand, then check.* Invert `N = [[4, 3], [2, 2]]` with the `2 × 2` formula, and use the
   inverse to solve `N·x = (1, 0)`.
2. *With the tool.* Explain why `F = [[3, -1, 1, 4], [0, 2, 3, 1], [-2, 1, 0, -2], [3, 0, 1, 2]]`
   is invertible, and solve `F·x = (3, 2, -3, -1)`. (Austin, section 3.1, exercise 1.)
3. *Explain why.* Show that `(AB)(B⁻¹A⁻¹) = I`. Then say why `A⁻¹B⁻¹` does not work in
   general. Check both on `G1 = [[1, 1], [0, 1]]` and `G2 = [[1, 0], [1, 1]]`. (Austin,
   Activity 3.1.9, asks for the same regrouping.)

The link under this block opens the REPL with the data of the three exercises:

```scala mdoc:passthrough
lesson.show("N := [[4, 3], [2, 2]]", "F := [[3, -1, 1, 4], [0, 2, 3, 1], [-2, 1, 0, -2], [3, 0, 1, 2]]",
            "g := [[3], [2], [-3], [-1]]", "G1 := [[1, 1], [0, 1]]", "G2 := [[1, 0], [1, 1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `N⁻¹ = [[1, -3/2], [-1, 2]]`, and the solution is `x = (1, -1)`. Here `ad - bc = 8 - 6 = 2`,
so `N⁻¹` is `1/2` times `[[2, -3], [-2, 4]]`. Multiplied by `(1, 0)`, it gives its own first
column:

```scala mdoc:passthrough
lesson.show("inv(N)", "inv(N) * [[1], [0]]")
```

**2.** The solution is `x = (-1/2, -21, 35/2, -17/2)`. `F` is invertible, because `inv(F)`
answers with a matrix instead of staying unevaluated. The vector `g` holds the right-hand sides:

```scala mdoc:passthrough
lesson.show("inv(F) * g", "F * (inv(F) * g) == g")
```

**3.** Regroup: `(AB)(B⁻¹A⁻¹) = A(BB⁻¹)A⁻¹ = A·I·A⁻¹ = AA⁻¹ = I`. With `A⁻¹B⁻¹`, the middle
factors are `B` and `A⁻¹`. They do not cancel unless `A` and `B` happen to commute. Here is the
check on `G1` and `G2`, which do not commute:

```scala mdoc:passthrough
lesson.show("inv(G1 * G2) == inv(G2) * inv(G1)", "inv(G1 * G2) == inv(G1) * inv(G2)")
```

</details>

## Where the habit fails

With numbers, `ab = ac` and `a ≠ 0` give `b = c`: you cancel `a`. Can you cancel a matrix `A`
the same way? Only when `A` is invertible, because cancelling means multiplying by `A⁻¹`. And a
matrix can be nonzero and still singular. `H` below is the course's own, and its second column
is twice its first.

```scala mdoc:passthrough
lesson.show("H := [[1, 2], [2, 4]]", "H * eye(2) == H * [[3, 0], [-1, 1]]",
            "eye(2) == [[3, 0], [-1, 1]]", "inv(H)")
```

The two products are equal, but the two right factors are not. `H` has no inverse to cancel
with.

## Recall

Close this page and write down, without looking:

1. what it means for `A` to be invertible;
2. how to find `A⁻¹` by elimination, and how elimination shows that there is none;
3. how an inverse solves `A·x = b`;
4. the inverse of a product `AB`.

<details markdown="1">
<summary>Compare with</summary>

1. `A` is square, and some `B` gives `AB = I`. Then `BA = I` too, and that `B` is `A⁻¹`. A
   square matrix with no inverse is singular.
2. Row reduce `[A | I]`. If the left half becomes `I`, the right half is `A⁻¹`. If a row of
   zeros appears in the left half, `A` is singular.
3. `x = A⁻¹b` is the one solution, for every right-hand side `b`.
4. `(AB)⁻¹ = B⁻¹A⁻¹`: undo the last step first.

</details>

## Mixed practice

1. Solve `x + 2y = 5`, `3x + 5y = 13` with the inverse of its coefficient matrix.
2. Which matrix undoes the elementary matrix `[[1, 0, 0], [0, 1, 0], [4, 0, 1]]`? Say which row
   operation each one performs.
3. For which values of `k` does `[[k, 2], [2, k]]` have an inverse?
4. `A` is a `3 × 3` invertible matrix. How many solutions does `A·x = 0` have, and what does that
   say about writing `0` as a combination of the columns of `A`?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The solution is `x = 1`, `y = 2`. The coefficient matrix `[[1, 2], [3, 5]]` has
`ad - bc = -1`, so its inverse is `[[-5, 2], [3, -1]]`. That inverse times `(5, 13)` is the
solution:

```scala mdoc:passthrough
lesson.show("inv([[1, 2], [3, 5]])", "inv([[1, 2], [3, 5]]) * [[5], [13]]")
```

**2.** `[[1, 0, 0], [0, 1, 0], [-4, 0, 1]]`. The given matrix adds 4 times row 1 to row 3. Its
inverse subtracts 4 times row 1 from row 3, and that puts the row back:

```scala mdoc:passthrough
lesson.show("inv([[1, 0, 0], [0, 1, 0], [4, 0, 1]])")
```

**3.** For every `k` except `2` and `-2`. Here `ad - bc = k² - 4`, which is zero exactly at
`k = ±2`. At `k = 2`, `inv` stays unevaluated. At `k = 3`, the inverse is `1/5` times
`[[3, -2], [-2, 3]]`:

```scala mdoc:passthrough
lesson.show("inv([[2, 2], [2, 2]])", "inv([[3, 2], [2, 3]])")
```

**4.** Exactly one, `x = 0`, since `x = A⁻¹·0 = 0`. So there is only one way to write `0` as a
combination of the columns of `A` ([LA 01A](../01a/)): with all weights zero. Here is the check
with the matrix of Austin's Activity 3.1.9:

```scala mdoc:passthrough
lesson.show("inv([[1, 0, 2], [2, 2, 1], [1, 1, 1]]) * zeros(3, 1)")
```

</details>

## More practice

Austin's exercises at the end of
[section 3.1](https://understandinglinearalgebra.org/sec-matrix-inverse.html) (subsection
3.1.6). Exercises 2, 4, 5 and 7 suit Leonardo. Exercises 6, 11 and 12 are proofs.

## Next

This lesson met the number `ad - bc` on `2 × 2` matrices. [LA 03B](../03b/) turns it into the
determinant of a matrix of any size: what it measures, how elimination computes it, and why it is
zero exactly when the inverse is missing.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Examples 3.1.3 and 3.1.5, Activities 3.1.4 and 3.1.9, and exercises 1, 3 and 8 of section 3.1;
Definition 3.1.2 and Propositions 3.1.6, 3.1.7, 3.1.8 and 3.1.10 are cited. **Changes:** the
computations are done with Leonardo where the book uses Sage, the elimination of Example 3.1.5 is
written with elementary matrices, and the prose is this course's own. No passage of the book is
reproduced. The warm-up, the matrices `[[1, 2], [3, 4]]`, `N`, `G1`, `G2` and `H`, the matrix
with two equal columns, and the mixed practice are the course's own. The picture was made with an
image generator from the course's own prompt; its stick-figure alternative is set in Comic Neue
(SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
