---
title: "LA 01B - Matrix products and the transpose"
permalink: /la/01b/
nav_order: 2
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 01B - Matrix products and the transpose

**Goal:** after this lesson you can multiply two matrices column by column, tell from their sizes
whether a product is defined and how big it is, recognise the habits from numbers that fail for
matrices, and transpose a matrix and a product.

**Before you start**

- **Prerequisites:** [LA 01A](../01a/).
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 2.2, Matrix multiplication and linear combinations](https://understandinglinearalgebra.org/sec-matrices-lin-combs.html),
  subsection 2.2.4. For the transpose, read
  [section 6.2, Orthogonal complements and the matrix transpose](https://understandinglinearalgebra.org/sec-transpose.html),
  subsections 6.2.3 and 6.2.4 only. Austin introduces the transpose in chapter 6. The rest of
  section 6.2 waits for [LA 05A](../05a/).
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [2.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/02%3A_Matrices/2.02%3A_Multiplication_of_Matrices)
  to
  [2.5](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/02%3A_Matrices/2.05%3A_The_Transpose).
  Nicholson, *Linear Algebra with Applications*,
  [2.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/02%3A_Matrix_Algebra/2.03%3A_Matrix_Multiplication),
  and [2.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/02%3A_Matrix_Algebra/2.01%3A_Matrix_Addition_Scalar_Multiplication_and_Transposition)
  for the transpose.
- **Time:** two sessions of about 25 minutes, fifteen minutes on where the habits from numbers
  fail, and fifteen minutes for the warm-up and the recall.

**You will use:** the product
[`*`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations) between two matrices,
and [`transpose`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Compute `[[2, -1], [0, 3]] · (1, 2)` as a combination of the matrix's columns.
2. Is `(1, 1)` a combination of `(2, 4)` and `(-1, -2)`?
3. Solve `3x - y = 1`, `x + y = 3`.

<details markdown="1">
<summary>Answers</summary>

1. The product is `(0, 6)`. It is one times the first column plus two times the second,
   `(2, 0) + (-2, 6)`.
2. No. `(-1, -2)` is `-1/2` times `(2, 4)`, so both vectors lie on the line `y = 2x`. Every
   combination of them lies on that line too, and `(1, 1)` is off it.
3. The solution is `x = 1` and `y = 2`. Adding the two equations gives `4x = 4`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[LA 01A](../01a/) multiplied a matrix by a vector. How do we multiply a matrix by a matrix? We do
the same operation once for each column. This product is how linear algebra writes one step after
another. In `(AB)x`, the vector meets `B` first and then `A`. Every factorisation later in the
course is a matrix written as such a product: `LU` in [LA 02B](../02b/), `PDP⁻¹` in
[LA 07A](../07a/), and the SVD in [LA 09A](../09a/).

Think of a product as a routine of two steps, like getting dressed. `B` is putting on socks, and
`A` is putting on shoes. `AB` means socks first, then shoes. Swap the steps and you do not get the
same result. This is the first habit from numbers that fails. `2·3 = 3·2`, but `AB` and `BA` are
rarely equal. Two more habits fail with it.

![A man in a suit stands in a hallway with his briefcase, ready to leave, wearing his white underpants over his trousers. A colleague holding a coffee cup stares at him. The caption reads: You can get a better result, dear. Just mind the order of the operation.](LA%20-%2001B%20-%20Comic.png)

<!-- Alternative picture: LA - 01B - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first covers a matrix times a matrix, and the second covers the
transpose. A last section looks at where the habits from numbers fail.

## A matrix times a matrix

**Read:** Austin, [section 2.2](https://understandinglinearalgebra.org/sec-matrices-lin-combs.html),
subsection 2.2.4. Study it before going on.

**Key idea.**

- **Column `j` of `AB` is `A` times column `j` of `B`** (Austin, Definition 2.2.10). So the
  product is a row of matrix-vector products.
- `AB` is defined only when `A` has as many columns as `B` has rows. An `m × n` matrix times an
  `n × p` matrix is `m × p` (Observation 2.2.12).
- Entry `(i, j)` of `AB` is row `i` of `A` against column `j` of `B`. You multiply entry by entry
  and add. This is the rule for computing by hand (Kuttler, section 2.3).
- `(AB)x = A(Bx)`, so `B` acts first, then `A`. Products are associative, `A(BC) = (AB)C`. They
  also distribute over sums, `A(B + C) = AB + AC` (Austin, the properties after Activity 2.2.13).
- The usual trap: the sizes that must agree are the inner two. `4 × 2` times `2 × 3` is defined,
  but `2 × 3` times `4 × 2` is not.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Austin's Example 2.2.11 multiplies a `4 × 2` matrix `P` by a `2 × 3` matrix `Q`. *Predict* the
size of `PQ`, and whether `QP` is defined, before you open the block.

```scala mdoc:passthrough
lesson.show("P := [[4, 2], [0, 1], [-3, 4], [2, 0]]", "Q := [[-2, 3, 0], [1, 2, -2]]", "P * Q", "Q * P")
```

`PQ` is `4 × 3`. `QP` is not defined, because it puts `2 × 3` against `4 × 2`. So it comes back
as the call itself ([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)) rather than as an
answer. Let's check one entry by hand. Entry `(3, 2)` of `PQ` is row 3 of `P` against column 2 of
`Q`: `(-3)·3 + 4·2 = -1`, as in the block.

Do the column view and the order of the steps hold on the same matrices?
`submatrix(Q, 1, 2, 2, 2)` is column 2 of `Q`, rows 1 to 2. So the first line should give column
2 of `PQ`. The second line multiplies `(1, 1, 1)` in two ways. One is by `PQ` at once. The other
is by `Q` first and then by `P`.

```scala mdoc:passthrough
lesson.show("P * submatrix(Q, 1, 2, 2, 2)", "(P*Q)*[[1], [1], [1]] == P*(Q*[[1], [1], [1]])")
```

**Your turn.**

1. *By hand, then check.* For `M = [[1, 3, 2], [-3, 4, -1]]` and
   `N = [[3, 0], [1, 2], [-2, -1]]`, explain why `MN` is defined, give its size, and compute it.
   (Austin, Activity 2.2.13, parts 1 to 3.)
2. *With the tool.* For `A = [[1, 2], [3, -2]]`, `B = [[0, 4], [2, -1]]` and
   `C = [[-1, 3], [4, 3]]`, compute `A(B + C)` and compare it with `AB + AC`. Then compare `A(BC)`
   with `(AB)C`. (Austin, Activity 2.2.13, parts 5 and 6.)
3. *Explain why.* `A` is `3 × 5` and `AB` is `3 × 2`. What size is `B`? Can `BA` be defined?

The link under this block opens the REPL with the matrices of exercises 1 and 2 already defined:

```scala mdoc:passthrough
lesson.show("M := [[1, 3, 2], [-3, 4, -1]]", "N := [[3, 0], [1, 2], [-2, -1]]",
            "A := [[1, 2], [3, -2]]", "B := [[0, 4], [2, -1]]", "C := [[-1, 3], [4, 3]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `MN` is the `2 × 2` matrix `[[2, 4], [-3, 9]]`. It is defined because `M` has three
columns and `N` has three rows. Its size is the outer pair, `2 × 2`. For instance, entry
`(1, 1)` is `1·3 + 3·1 + 2·(-2) = 2`.

```scala mdoc:passthrough
lesson.show("M * N")
```

**2.** Both comparisons hold. `A(B + C) = AB + AC = [[11, 11], [-15, 17]]`, and
`A(BC) = (AB)C`. These are the distributive and associative laws, and matrices keep them.

```scala mdoc:passthrough
lesson.show("A*(B + C)", "A*(B + C) == A*B + A*C", "A*(B*C) == (A*B)*C")
```

**3.** `B` is `5 × 2`, and `BA` is not defined. `AB` needs `B` to have five rows, one for each
column of `A`. `AB` takes its number of columns from `B`. Then `BA` would be `5 × 2` times
`3 × 5`, and the inner sizes `2` and `3` differ. You can try it with any matrices of these sizes
in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

</details>

## The transpose

**Read:** Austin, [section 6.2](https://understandinglinearalgebra.org/sec-transpose.html),
subsections 6.2.3 and 6.2.4. Study them before going on.

**Key idea.**

- The *transpose* `Aᵀ` of an `m × n` matrix is the `n × m` matrix whose rows are the columns
  of `A` (Austin, Definition 6.2.8). Entry `(i, j)` of `Aᵀ` is entry `(j, i)` of `A`.
- It respects sums and scalars: `(A + B)ᵀ = Aᵀ + Bᵀ` and `(sA)ᵀ = sAᵀ`. It also undoes itself,
  `(Aᵀ)ᵀ = A` (the properties in subsection 6.2.4).
- **The transpose of a product reverses the order: `(AB)ᵀ = BᵀAᵀ`.**
- The usual trap is to write `AᵀBᵀ` instead. For non-square matrices, `AᵀBᵀ` is often not even
  defined.
- A column vector transposed is a row. For `v` in ℝⁿ, `vᵀ` is `1 × n`. [LA 01C](../01c/) uses
  this.

**Worked example.** What does the transpose do to a wide matrix? Austin's Example 6.2.9
transposes a `2 × 4` matrix. *Predict* `Rᵀ` and its size before you open the block.

```scala mdoc:passthrough
lesson.show("R := [[4, -3, 0, 5], [-1, 2, 1, 3]]", "transpose(R)")
```

Now let's test the product rule on the first cycle's `P` and `Q`, which are still defined.
*Predict* which of the last two lines gives an answer.

```scala mdoc:passthrough
lesson.show("transpose(Q)", "transpose(P*Q) == transpose(Q)*transpose(P)", "transpose(P) * transpose(Q)")
```

`(PQ)ᵀ` equals `QᵀPᵀ`, which is a `3 × 2` matrix times a `2 × 4` one. In the other order, `Pᵀ`
is `2 × 4` and `Qᵀ` is `3 × 2`. So `PᵀQᵀ` is not defined, and it comes back unevaluated.

**Your turn.**

1. *By hand, then check.* Write `Sᵀ` for `S = [[3, 4], [-1, 2], [0, -2]]`, and give its size.
   (Austin, Activity 6.2.10, part 1.)
2. *With the tool.* For `A = [[1, 0, -3], [2, -2, 1]]`, `B = [[3, -4, 1], [0, 1, 2]]` and
   `C = [[1, 0, -3], [2, -2, 1], [3, 2, 0]]`, compare `(A + B)ᵀ` with `Aᵀ + Bᵀ` and `(Aᵀ)ᵀ` with
   `A`. Compute `AC`, compare `(AC)ᵀ` with `CᵀAᵀ`, and say whether `AᵀCᵀ` is defined. (Austin,
   Activity 6.2.15, parts 1, 2 and 4.)
3. *Explain why.* Why is `AAᵀ` defined whatever the size of `A`, and why is it equal to its own
   transpose? Check both on exercise 2's `A`.

The link under this block opens the REPL with the matrices defined. They redefine the first
cycle's `A`, `B` and `C`:

```scala mdoc:passthrough
lesson.show("S := [[3, 4], [-1, 2], [0, -2]]", "A := [[1, 0, -3], [2, -2, 1]]",
            "B := [[3, -4, 1], [0, 1, 2]]", "C := [[1, 0, -3], [2, -2, 1], [3, 2, 0]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `Sᵀ = [[3, -1, 0], [4, 2, -2]]`, a `2 × 3` matrix. Its rows are the two columns of `S`.

```scala mdoc:passthrough
lesson.show("transpose(S)")
```

**2.** The first two comparisons hold. `AC = [[-8, -6, -3], [1, 6, -8]]`, and `(AC)ᵀ = CᵀAᵀ`.
`AᵀCᵀ` is not defined. `Aᵀ` is `3 × 2` and `Cᵀ` is `3 × 3`, so the inner sizes `2` and `3`
differ.

```scala mdoc:passthrough
lesson.show("transpose(A + B) == transpose(A) + transpose(B)", "transpose(transpose(A)) == A",
            "A * C", "transpose(A*C) == transpose(C)*transpose(A)", "transpose(A) * transpose(C)")
```

**3.** If `A` is `m × n`, then `Aᵀ` is `n × m`. So the inner sizes of `AAᵀ` are both `n`, and
the product is `m × m`. Its transpose is `(Aᵀ)ᵀAᵀ = AAᵀ`, by the product rule and `(Aᵀ)ᵀ = A`. For
exercise 2's `A`, `AAᵀ = [[10, -1], [-1, 9]]`. A matrix equal to its transpose is called
*symmetric*. [LA 08A](../08a/) is about such matrices.

```scala mdoc:passthrough
lesson.show("A * transpose(A)", "transpose(A*transpose(A)) == A*transpose(A)")
```

</details>

## Where the habit fails

**Read:** Austin, [section 2.2](https://understandinglinearalgebra.org/sec-matrices-lin-combs.html),
Activity 2.2.13 and the caution that follows it.

Which rules from the arithmetic of numbers still hold for matrices? Three of them do not carry
over. The order of the factors matters. A product can be zero with neither factor zero. Finally, a
common factor cannot be cancelled. Each claim comes before the block that shows it.

**The order matters.** Take Austin's `A = [[1, 2], [3, -2]]` and `B = [[0, 4], [2, -1]]`. The
matrices are square, so both orders are defined. *Predict* whether `AB = BA`. The block
redefines `A` and `B`.

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [3, -2]]", "B := [[0, 4], [2, -1]]", "A * B", "B * A")
```

The two products differ. A pair of matrices with `AB = BA` is the exception, not the rule.

**A zero product with non-zero factors.** Can two non-zero matrices multiply to zero? Austin's
next `A = [[1, 2], [-2, -4]]` times `[[2, -4], [-1, 2]]` gives the zero matrix, although neither
factor is zero:

```scala mdoc:passthrough
lesson.show("A := [[1, 2], [-2, -4]]", "A * [[2, -4], [-1, 2]]")
```

The reason is in [LA 01A](../01a/). `A` times a vector is a combination of the columns of `A`.
The second column of `A` is twice the first, so `A·(2, -1) = 0`. Each column of the second factor is
a multiple of `(2, -1)`.

**No cancellation.** For numbers, `ab = ac` with `a ≠ 0` gives `b = c`. For matrices it does not.
With the same `A`, the matrices `B = [[3, 0], [1, 3]]` and `C = [[1, 2], [2, 2]]` give `AB = AC`,
although `B ≠ C`.

```scala mdoc:passthrough
lesson.show("A * [[3, 0], [1, 3]] == A * [[1, 2], [2, 2]]", "[[3, 0], [1, 3]] == [[1, 2], [2, 2]]",
            "A * ([[3, 0], [1, 3]] - [[1, 2], [2, 2]])")
```

The last line shows why. `B - C = [[2, -2], [-1, 1]]` has columns that are multiples of `(2, -1)`.
So `A(B - C)` is the zero matrix, and that is the same as `AB = AC`. The second and third habits
fail for the same reason. A non-zero matrix can send a non-zero vector to zero.

**Your turn.**

1. *With the tool.* Find a non-zero `2 × 2` matrix `F` with `DF = 0` for `D = [[1, 3], [2, 6]]`,
   and check it. (Modelled on Austin, section 2.2, exercise 5.)
2. *Explain why.* For numbers, `ab = ac` with `a ≠ 0` gives `b = c` through `a(b - c) = 0`.
   Which step of that argument fails for matrices?

```scala mdoc:passthrough
lesson.show("D := [[1, 3], [2, 6]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** One answer is `F = [[3, 6], [-1, -2]]`. Any non-zero matrix whose columns are multiples of
`(3, -1)` works. The second column of `D` is three times the first, so `D·(3, -1) = 0`.

```scala mdoc:passthrough
lesson.show("D * [[3, 6], [-1, -2]]")
```

**2.** The step that fails is the one from `a(b - c) = 0` to `b - c = 0`. For numbers, a product
of two non-zero numbers is never zero. For matrices it can be, as `DF = 0` showed. So
`A(B - C) = 0` with `A ≠ 0` leaves `B - C` free to be non-zero.

</details>

## Recall

Close this page and write down, without looking:

1. when `AB` is defined, and what size it is;
2. how to get column `j` of `AB`, and entry `(i, j)`;
3. three habits from numbers that fail for matrices;
4. the transpose of a product.

<details markdown="1">
<summary>Compare with</summary>

1. `AB` is defined when `A` has as many columns as `B` has rows. An `m × n` times an `n × p` is
   `m × p`.
2. Column `j` of `AB` is `A` times column `j` of `B`. Entry `(i, j)` is row `i` of `A` against
   column `j` of `B`, multiplied entry by entry and added.
3. `AB` need not equal `BA`. `AB = 0` does not force `A = 0` or `B = 0`. `AB = AC` does not give
   `B = C`.
4. `(AB)ᵀ = BᵀAᵀ`, with the order reversed.

</details>

## Mixed practice

1. For `U = [[1, 2], [0, 1]]`, compute `U·U` by hand, then check it.
2. Compute `[[2, 1], [1, 3]] · [[1, 0], [2, -1]]` column by column, writing each column as a
   combination of the columns of the first matrix.
3. `K` is `2 × 3`, `L` is `3 × 3` and `y` is in ℝ³. Which of `KL`, `LK`, `Ky`, `yᵀL` and `Lyᵀ`
   are defined, and what size is each?
4. For `W = [[1, 2], [3, -2]]`, explain why `W` and `W·W` commute, although most pairs of matrices
   do not.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, use paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** `U·U = [[1, 4], [0, 1]]`. Its column 2 is `U·(2, 1) = 2·(1, 0) + 1·(2, 1) = (4, 1)`.
Leonardo also has a power, `U ^ 2`. On an exact matrix, though, it still answers in decimals, like
the other commands listed in [R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html). So this
course writes `U*U`:

```scala mdoc:passthrough
lesson.show("U := [[1, 2], [0, 1]]", "U * U", "U ^ 2")
```

**2.** The product is `[[4, -1], [7, -3]]`. Its first column is `1·(2, 1) + 2·(1, 3) = (4, 7)`,
and its second is `0·(2, 1) - 1·(1, 3) = (-1, -3)`.

```scala mdoc:passthrough
lesson.show("[[2, 1], [1, 3]] * [[1, 0], [2, -1]]")
```

**3.** `KL` is `2 × 3`, `Ky` is in ℝ², and `yᵀL` is a `1 × 3` row. `LK` is not defined, because
it is `3 × 3` times `2 × 3`. Neither is `Lyᵀ`, which is `3 × 3` times `1 × 3`. Any matrices of
these sizes show it. The ones below are the course's own:

```scala mdoc:passthrough
lesson.show("K := [[1, 0, 2], [0, 1, 1]]", "L := [[1, 1, 0], [0, 1, 1], [1, 0, 1]]", "y := [[1], [2], [3]]",
            "K * L", "L * K", "K * y", "transpose(y) * L", "L * transpose(y)")
```

**4.** `W(WW) = (WW)W` by associativity. Both sides are `W` three times, grouped differently. So `W`
commutes with `W·W`, and with every product of copies of itself.

```scala mdoc:passthrough
lesson.show("W := [[1, 2], [3, -2]]", "W*(W*W) == (W*W)*W")
```

</details>

## More practice

Austin's exercises 5, 7 and 8 at the end of
[section 2.2](https://understandinglinearalgebra.org/sec-matrices-lin-combs.html) (subsection
2.2.6) use matrix products. Exercise 4, part (b), at the end of
[section 6.2](https://understandinglinearalgebra.org/sec-transpose.html) (subsection 6.2.6) is on
the transpose of a product.

## Next

[LA 01C](../01c/) measures vectors. The dot product gives lengths and angles. The transpose of this
lesson returns there: `vᵀw` turns out to be a `1 × 1` matrix holding the dot product.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Example 2.2.11, Activity 2.2.13 (parts 1 to 3 and 5 to 8), Example 6.2.9, Activity 6.2.10
(part 1) and Activity 6.2.15 (parts 1, 2 and 4). **Changes:** the computations are done with
Leonardo where the book uses Sage. The question about `AAᵀ` and the zero product with `D` are the
course's own, and so is the prose. No passage of the book is reproduced. The warm-up, the mixed
practice and its matrices are the course's own. The picture was made with an image generator from
the course's own prompt. Its stick-figure alternative is set in Comic Neue
(SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
