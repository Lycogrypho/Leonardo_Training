---
title: "LA 03B - Determinants"
permalink: /la/03b/
nav_order: 7
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 03B - Determinants

**Goal:** read the determinant of a matrix as a scale factor of area, compute it by elimination
and by cofactor expansion, and use it to decide whether a matrix is invertible.

**Before you start**

- **Prerequisites:** [LA 03A](../03a/) for the inverse, and [LA 02A](../02a/) for elimination
  written with elementary matrices.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 3.4, Determinants](https://understandinglinearalgebra.org/sec-determinants.html),
  subsections 3.4.1 to 3.4.4.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [3.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/03%3A_Determinants/3.01%3A_Basic_Techniques)
  to
  [3.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/03%3A_Determinants/3.03%3A_Finding_Determinants_using_Row_Operations);
  Nicholson, *Linear Algebra with Applications*,
  [3.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/03%3A_Determinants_and_Diagonalization/3.01%3A_The_Cofactor_Expansion)
  and
  [3.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/03%3A_Determinants_and_Diagonalization/3.02%3A_Determinants_and_Matrix_Inverses).
- **Time:** two and a half sessions of 25 minutes, and fifteen minutes for the warm-up, the
  recall and the mixed practice.

**You will use:** [`det`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations),
[`expand`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands),
[`blkdiag`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#block-matrices--a-number-counts-as-a-11-block-in-hcatvcatblkdiagkron),
and [`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation)
from LA 01C, here to find the values of a letter that make a determinant zero.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. What is the inverse of `[[2, 0], [0, 5]]`?
2. `A` and `B` are invertible. What is `(AB)⁻¹`?
3. Which elementary matrix interchanges rows 1 and 2 of a matrix with three rows?

<details markdown="1">
<summary>Answers</summary>

1. `[[1/2, 0], [0, 1/5]]`. Each diagonal entry is undone by its reciprocal.
2. `B⁻¹A⁻¹`, in reverse order.
3. `[[0, 1, 0], [1, 0, 0], [0, 0, 1]]`. It is the identity with its first two rows interchanged.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[LA 03A](../03a/) ended with a number, `ad - bc`, that decides whether a `2 × 2` matrix has an
inverse. Does a bigger matrix have such a number too? Yes: every square matrix has one, its
*determinant*. It answers the invertibility question in one line. It shows up again in
eigenvalues ([LA 06A](../06a/)). And it measures how a matrix changes areas and volumes.

Think of a matrix as a photocopier with a zoom setting. Feed it the unit square, and it prints a
parallelogram. The determinant is the zoom factor for area. A minus sign means the copy comes out
mirrored. At zero the copy is flat, a segment or a point, and no copier can rebuild the original
from it. That is why a matrix with determinant zero has no inverse.

![At a copy-shop counter a clerk spreads his hands apologetically to a customer. Her copy lies on the counter: a blank sheet with a single line across it. The copier's dial is labelled det, and a note pinned to the wall reads: det 6, six times the area; det -1, mirror copy. The caption reads: Your copy came out at zero, madam. No machine can make a square out of a line.](LA%20-%2003B%20-%20Comic.png)

<!-- Alternative picture: LA - 03B - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has three short cycles: what the determinant measures, determinants by elimination,
and cofactor expansion. The last one also handles a matrix with a letter in it.

## What the determinant measures

**Read:** Austin, [section 3.4](https://understandinglinearalgebra.org/sec-determinants.html),
subsections 3.4.1 and 3.4.2, and Proposition 3.4.12 at the start of 3.4.3. Study them before
going on.

**Key idea.**

- For a `2 × 2` matrix, `det [[a, b], [c, d]] = ad - bc`. Its absolute value is the area of the
  parallelogram spanned by the columns. That area is the factor by which the matrix scales every
  area. Its sign is positive when the columns keep the orientation of the standard basis, and
  negative when they flip it (Austin, Definition 3.4.4).
- `det(A) = 0` exactly when the parallelogram collapses. A square matrix is invertible exactly
  when its determinant is not zero (Proposition 3.4.12).
- The determinant of a triangular matrix is the product of its diagonal. For products,
  `det(AB) = det(A)·det(B)` (Proposition 3.4.10).
- The usual trap: `det(kA)` is `kⁿ·det(A)` for an `n × n` matrix, not `k·det(A)`, because every
  one of the `n` rows is scaled.

**Worked example.** First, switch on the two settings this course uses throughout. The first is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The second is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's look at five matrices from Austin. The identity and `[[-2, 0], [0, 1]]` are from Example
3.4.5. The interchange `[[0, 1], [1, 0]]` and the dependent `[[1, -1], [-2, 2]]` are from
Activity 3.4.7, items 2 and 5. `[[2, 2], [0, 3]]` is from Figure 3.4.9. *Predict* each
determinant from the picture: how big is the image of the unit square, and is it flipped?

```scala mdoc:passthrough
lesson.show("det(eye(2))", "det([[-2, 0], [0, 1]])", "det([[0, 1], [1, 0]])",
            "det([[2, 2], [0, 3]])", "det([[1, -1], [-2, 2]])")
```

The identity copies the unit square as it is, so its determinant is `1`. `[[-2, 0], [0, 1]]`
stretches the square to twice the width and mirrors it, which gives `-2`. The interchange keeps
the area and mirrors, which gives `-1`. `[[2, 2], [0, 3]]` makes a parallelogram with base 2 and
height 3, so it gives `6`. The last matrix has its columns on one line. They span no area, so the
determinant is `0`.

Let's test the product rule on Austin's Activity 3.4.7, item 6. *Predict* `det(AB)` from the
first two answers:

```scala mdoc:passthrough
lesson.show("A := [[2, 1], [2, -1]]", "B := [[1, 0], [0, 2]]", "det(A)", "det(B)", "det(A * B)")
```

Copying with `B` and then with `A` scales areas by `2` and then by `-4`, so by `-8` in all.

The singular `C` of LA 03A (Austin, Activity 3.1.4) has determinant zero, and no inverse:

```scala mdoc:passthrough
lesson.show("C := [[-2, 1], [4, -2]]", "det(C)", "inv(C)")
```

**Your turn.**

1. *By hand, then check.* Compute `det [[2, 5], [0, 1]]` and `det [[2, 0], [-3, 1]]`. Why does the
   entry off the diagonal not matter? (Austin, Activity 3.4.7, items 3 and 4.)
2. *With the tool.* Take `W = [[1, 2, 0], [0, 1, 3], [2, 0, 1]]`. Compute `det(W)`, `det(2W)` and
   `det(W·W)`. Which rule explains each answer from the first?
3. *Explain why.* `A` and `B` are `5 × 5`, with `det(A) = -2` and `det(B) = 5`. Find `det(2A)`,
   `det(A³)`, `det(AB)`, `det(-A)` and `det(AB⁻¹)`. (Austin, section 3.4, exercise 6.)

The link under this block opens the REPL with `W` defined:

```scala mdoc:passthrough
lesson.show("W := [[1, 2, 0], [0, 1, 3], [2, 0, 1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** Both determinants are `2`. Each matrix is triangular, so its determinant is the product
`2·1` of its diagonal. Geometrically, the off-diagonal entry slides one side of the rectangle
along the other. This is a shear. It keeps the base and the height, so it keeps the area:

```scala mdoc:passthrough
lesson.show("det([[2, 5], [0, 1]])", "det([[2, 0], [-3, 1]])")
```

**2.** `det(W) = 13`, `det(2W) = 104` and `det(W·W) = 169`. Doubling each of the three rows
multiplies the determinant by `2³ = 8`, and the product rule gives `13·13`:

```scala mdoc:passthrough
lesson.show("det(W)", "det(2*W)", "det(W*W)")
```

**3.** `det(2A) = 2⁵·(-2) = -64`, `det(A³) = (-2)³ = -8`, `det(AB) = -10`,
`det(-A) = (-1)⁵·(-2) = 2`, and `det(AB⁻¹) = -2/5`, since `det(B⁻¹) = 1/det(B)`. Here is a check on
one pair of such matrices. It is not a proof. `blkdiag(-2, eye(4))` is the diagonal matrix with
`-2` and then four ones on its diagonal.

```scala mdoc:passthrough
lesson.show("A5 := blkdiag(-2, eye(4))", "B5 := blkdiag(5, eye(4))", "det(2*A5)", "det(A5*A5*A5)",
            "det(A5*B5)", "det(-1*A5)", "det(A5*inv(B5))")
```

</details>

## Determinants by elimination

**Read:** Austin, [section 3.4](https://understandinglinearalgebra.org/sec-determinants.html),
subsection 3.4.3. Study it before going on.

**Key idea.**

- Each row operation changes the determinant in a known way (Austin, Proposition 3.4.13): a
  replacement leaves it unchanged, an interchange changes its sign, and scaling a row by `k`
  multiplies it by `k`.
- So elimination computes determinants. Reduce to a triangular `U` and multiply the diagonal of
  `U`. Then change the sign once for each interchange, and divide by each scaling factor used.
  Most programs compute determinants this way.
- In the language of LA 02A, a replacement matrix has determinant `1`, an interchange has `-1`,
  and a scaling by `k` has `k`. The product rule does the rest.
- For an invertible `A`, `det(A⁻¹) = 1/det(A)` (Proposition 3.4.15).
- The usual trap: scaling a row to tidy it up changes the determinant. A forgotten interchange
  flips its sign.

**Worked example.** What does each kind of row operation do to a determinant? Austin's Activity
3.4.14 applies one operation of each kind to its matrix,
now named `A`. *Predict* the three determinants after `det(A)`:

```scala mdoc:passthrough
lesson.show("A := [[1, -1, 2], [-2, 2, -6], [3, -1, 10]]", "det(A)",
            "det([[1, 0, 0], [2, 1, 0], [0, 0, 1]] * A)", "det([[0, 1, 0], [1, 0, 0], [0, 0, 1]] * A)",
            "det([[5, 0, 0], [0, 1, 0], [0, 0, 1]] * A)")
```

The replacement leaves `4`, the interchange gives `-4`, and scaling row 1 by 5 gives `20`.

Austin's reduction of `A` uses two replacements and then one interchange. The definition of `U`
has names on its right, so `:=` stores the formula and echoes it
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). The next line shows its value.
*Predict* `det(U)`:

```scala mdoc:passthrough
lesson.show("U := [[1, 0, 0], [0, 0, 1], [0, 1, 0]] * ([[1, 0, 0], [0, 1, 0], [-3, 0, 1]] * ([[1, 0, 0], [2, 1, 0], [0, 0, 1]] * A))",
            "U", "det(U)")
```

The diagonal of `U` multiplies to `1·2·(-2) = -4`. The reduction used one interchange, so
`det(A) = 4`. The inverse scales areas back down:

```scala mdoc:passthrough
lesson.show("det(inv(A))")
```

**Your turn.**

1. *By hand, then check.* Reduce `G = [[1, -1, 3], [0, 2, -2], [2, 1, 3]]` to a triangular matrix
   with replacements, and read off `det(G)`. Is `G` invertible? (Austin, Activity 3.4.14, item 7.)
2. *With the tool.* Compute `det(H)` and `det(H⁻¹)` for
   `H = [[2, 1, -2, -3], [3, 0, -1, -2], [-3, 4, 1, 2], [1, 3, 3, -1]]`. Is `H` invertible?
   (Austin, Activity 3.4.17, item 4.)
3. *Explain why.* True or false? First, adding 5 times row 1 to row 3 multiplies the determinant
   by 5. Second, if a matrix row reduces to one with determinant 0, its own determinant is 0.
   (Austin, section 3.4, exercise 5, items a and d.)

The link under this block opens the REPL with `G` and `H` defined:

```scala mdoc:passthrough
lesson.show("G := [[1, -1, 3], [0, 2, -2], [2, 1, 3]]",
            "H := [[2, 1, -2, -3], [3, 0, -1, -2], [-3, 4, 1, 2], [1, 3, 3, -1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `det(G) = 0`, so `G` is not invertible. Subtracting twice row 1 from row 3 gives
`[0, 3, -3]`. Subtracting `3/2` of row 2 from that gives `[0, 0, 0]`. The triangular result has a
zero on its diagonal, and the replacements did not change the determinant:

```scala mdoc:passthrough
lesson.show("[[1, 0, 0], [0, 1, 0], [0, -3/2, 1]] * ([[1, 0, 0], [0, 1, 0], [-2, 0, 1]] * G)", "det(G)")
```

**2.** `det(H) = 72` and `det(H⁻¹) = 1/72`, so `H` is invertible:

```scala mdoc:passthrough
lesson.show("det(H)", "det(inv(H))")
```

**3.** The first is false, and the second is true. Adding a multiple of one row to another is a
replacement, and a replacement leaves the determinant unchanged. Every row operation multiplies
the determinant by a nonzero number: `1`, `-1` or `k ≠ 0`. So a determinant that ends at zero
started at zero. On
`H`, the replacement matrix that adds 5 times row 1 to row 3 leaves `72`:

```scala mdoc:passthrough
lesson.show("det([[1, 0, 0, 0], [0, 1, 0, 0], [5, 0, 1, 0], [0, 0, 0, 1]] * H)")
```

</details>

## Cofactor expansion

**Read:** Austin, [section 3.4](https://understandinglinearalgebra.org/sec-determinants.html),
subsection 3.4.4. Study it before going on.

**Key idea.**

- The *minor* `Mᵢⱼ` of an entry is the determinant of the matrix left when its row `i` and
  column `j` are deleted. Its *cofactor* is `Cᵢⱼ = (-1)^(i+j)·Mᵢⱼ`. (Austin describes them
  without naming them. The names are Kuttler's and Nicholson's.)
- Along any row `i`, `det(A) = aᵢ₁Cᵢ₁ + … + aᵢₙCᵢₙ`. The same holds along any column. The signs
  `(-1)^(i+j)` form a checkerboard with `+` in the top left corner.
- Expand along the row or column with the most zeros.
- Expansion has `n!` terms, so it serves small matrices. It also serves matrices with letters in
  them, where it gives a formula. A determinant with a letter is a polynomial in it, and its roots
  are the values that make the matrix singular.
- The usual trap: forgetting the checkerboard sign.

**Worked example.** Can we get the same `4` without elimination? Austin's Example 3.4.16 expands
the matrix `A` of the previous cycle along its second row, `(-2, 2, -6)`. *Predict* the three
minors, then the sum.

```scala mdoc:passthrough
lesson.show("det([[-1, 2], [-1, 10]])", "det([[1, 2], [3, 10]])", "det([[1, -1], [3, -1]])",
            "(-1)^(2+1)*(-2)*(-8) + (-1)^(2+2)*2*4 + (-1)^(2+3)*(-6)*2")
```

The sum is `4`, the same as elimination gave.

What if the matrix has a letter in it? Then the determinant is a formula. Leonardo writes
`4 - k²` with all its brackets ([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). `solve` binds its roots
as `k_1` and `k_2` ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)), so the last two
lines remove them before `k` is used again. *Predict* the values of `k` that make
`[[1, k], [k, 4]]` singular.

```scala mdoc:passthrough
lesson.show("det([[1, k], [k, 4]])", "solve(det([[1, k], [k, 4]]) = 0, k)", "unset k_1", "unset k_2")
```

At `k = -2` and `k = 2` the matrix is singular. For every other `k` it is invertible.

**Your turn.**

1. *By hand, then check.* Compute `det(J)` for `J = [[2, 0, -1], [3, 1, 2], [-2, 4, -3]]` by
   expanding along the first row. (Austin, Activity 3.4.17, item 1.)
2. *With the tool.* Find `det [[-2, 1, k], [2, 3, 0], [1, 2, 2]]` as a formula in `k`, and the
   value of `k` that makes the matrix singular. (Austin, section 3.4, exercise 4.)
3. *Explain why.* Is the matrix `Q` with columns `(2, -1, -2)`, `(1, -1, 2)` and `(1, 0, -4)`
   invertible? Explain the answer from the columns themselves. (Austin, Activity 3.4.17, item 3,
   asks the same question with the word basis, which [LA 04B](../04b/) introduces.)

The link under this block opens the REPL with `J` and `Q` defined:

```scala mdoc:passthrough
lesson.show("J := [[2, 0, -1], [3, 1, 2], [-2, 4, -3]]", "Q := [[2, 1, 1], [-1, -1, 0], [-2, 2, -4]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `det(J) = -36`. Along the first row: `2·det [[1, 2], [4, -3]] - 0·(…) + (-1)·det [[3, 1], [-2, 4]]`
`= 2·(-11) - 14 = -36`. The zero in the middle saves one minor:

```scala mdoc:passthrough
lesson.show("2*det([[1, 2], [4, -3]]) - 0*det([[3, 2], [-2, -3]]) + (-1)*det([[3, 1], [-2, 4]])",
            "det([[2, 0, -1], [3, 1, 2], [-2, 4, -3]])")
```

**2.** The determinant is `k - 16`, so the matrix is singular only at `k = 16`. Expanding along the
third column, `k·det [[2, 3], [1, 2]] + 2·det [[-2, 1], [2, 3]] = k - 16`. Leonardo prints the
same polynomial with its brackets. `solve` binds the single root as `k`, so the last line removes
it:

```scala mdoc:passthrough
lesson.show("det([[-2, 1, k], [2, 3, 0], [1, 2, 2]])", "solve(det([[-2, 1, k], [2, 3, 0], [1, 2, 2]]) = 0, k)",
            "unset k")
```

**3.** No: `det(Q) = 0`. The first column minus the second is `(1, 0, -4)`, which is the third
column. So the columns lie in one plane, and the parallelepiped they span is flat. In the words of
[LA 01A](../01a/), `Q·(1, -1, -1) = 0`:

```scala mdoc:passthrough
lesson.show("det(Q)", "Q * [[1], [-1], [-1]]")
```

</details>

## Where the habit fails

The determinant respects products: `det(AB) = det(A)·det(B)`. Does it respect sums too? It is
tempting to expect so, but it fails at once, on the identity:

```scala mdoc:passthrough
lesson.show("det(eye(2) + eye(2))", "det(eye(2)) + det(eye(2))", "det(3*eye(3))")
```

`I + I = 2I` doubles both sides of the unit square, so its determinant is `4`, not `1 + 1`. In three
dimensions, `3I` scales volume by `3³ = 27`.

## Recall

Close this page and write down, without looking:

1. what the determinant of a `2 × 2` matrix measures, and what its sign means;
2. how the determinant decides invertibility;
3. what each kind of row operation does to the determinant;
4. the cofactor expansion along a row.

<details markdown="1">
<summary>Compare with</summary>

1. `ad - bc`. Its absolute value is the area of the parallelogram spanned by the columns: the
   factor by which the matrix scales areas. It is negative when the matrix flips orientation.
2. A square matrix is invertible exactly when its determinant is not zero.
3. A replacement leaves it unchanged, an interchange changes its sign, and scaling a row by `k`
   multiplies it by `k`. So reduce to triangular, multiply the diagonal, and correct for
   interchanges and scalings.
4. `det(A) = aᵢ₁Cᵢ₁ + … + aᵢₙCᵢₙ`, where the cofactor `Cᵢⱼ` is `(-1)^(i+j)` times the
   determinant of the matrix without row `i` and column `j`.

</details>

## Mixed practice

1. For which `k` is `[[1, k, 0], [k, 1, k], [0, k, 1]]` not invertible?
2. Find the determinant of `[[-3, 0, 0, 0], [4, 1, 0, 0], [-1, 4, -4, 0], [0, 3, 2, 3]]` by
   cofactor expansion, and say which rule of the first cycle it illustrates.
3. A `3 × 3` matrix `A` has `det(A) = 3`. Find `det(A⁻¹)` and `det(3A)`.
4. Three replacements, of the kind LA 02A writes as elementary matrices, reduce
   `[[1, 3, -2], [-3, -6, 3], [2, 0, -2]]` to `U = [[1, 3, -2], [0, 3, -3], [0, 0, -4]]`. What is
   the determinant of the original matrix?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** At `k = 1/√2` and `k = -1/√2`. Expanding along the first row gives `1 - 2k²`, which is zero
exactly there. `expand` multiplies the polynomial out. Despite its name, it has nothing to do
with cofactor expansion. Exact arithmetic has no square roots, so `solve` finds the two roots
numerically and prints them as decimals, `±0.70711` ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).
The last two lines remove the names it binds:

```scala mdoc:passthrough
lesson.show("expand det([[1, k, 0], [k, 1, k], [0, k, 1]])", "solve(det([[1, k, 0], [k, 1, k], [0, k, 1]]) = 0, k)",
            "unset k_1", "unset k_2")
```

**2.** The determinant is `36`, the product `(-3)·1·(-4)·3` of the diagonal. Expanding along the
first row leaves one term each time, and that is the triangular rule. (Austin, Activity 3.4.17,
item 2.)

```scala mdoc:passthrough
lesson.show("det([[-3, 0, 0, 0], [4, 1, 0, 0], [-1, 4, -4, 0], [0, 3, 2, 3]])")
```

**3.** `det(A⁻¹) = 1/3` and `det(3A) = 3³·3 = 81`. Here is a check on one such matrix, the
diagonal `blkdiag(3, eye(2))`:

```scala mdoc:passthrough
lesson.show("Q3 := blkdiag(3, eye(2))", "det(inv(Q3))", "det(3*Q3)")
```

**4.** `-12`. It is the product `1·3·(-4)` of the diagonal of `U`, because replacements do not
change the determinant. (The matrix and its reduction are Austin's Example 3.1.14.)

```scala mdoc:passthrough
lesson.show("det([[1, 3, -2], [-3, -6, 3], [2, 0, -2]])", "det([[1, 3, -2], [0, 3, -3], [0, 0, -4]])")
```

</details>

## More practice

Austin's exercises at the end of
[section 3.4](https://understandinglinearalgebra.org/sec-determinants.html) (subsection 3.4.6).
Exercises 1, 2, 10, 12 and 13 compute. Exercises 3, 7 and 8 explain.

## Next

[LA 04A](../04a/) asks what a set of vectors reaches, its span, and when none of them is
redundant. The determinant helps there too: for `n` vectors of ℝⁿ, a nonzero determinant answers
both questions at once.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Examples 3.4.5 and 3.4.16, Activity 3.4.7 (items 2 to 6), the matrix of Figure 3.4.9,
Activities 3.4.14 (items 3 to 7) and 3.4.17 (items 1 to 4), exercises 4, 5 and 6 of section 3.4,
and, from section 3.1, Activity 3.1.4 and Example 3.1.14. Definition 3.4.4 and Propositions
3.4.10, 3.4.12, 3.4.13 and 3.4.15 are cited. **Changes:** the computations are done with Leonardo
where the book uses Sage, the row operations of Activity 3.4.14 are applied as matrices, and the
prose is this course's own. No passage of the book is reproduced. The warm-up, `W`, the matrix
`[[1, k], [k, 4]]`, the diagonal matrices of the checks, the first mixed-practice exercise and the
sums of identities are the course's own. The picture was made with an image generator from the
course's own prompt; its stick-figure alternative is set in Comic Neue (SIL Open Font License
1.1).

*Checked against Leonardo 3.9.0.*
