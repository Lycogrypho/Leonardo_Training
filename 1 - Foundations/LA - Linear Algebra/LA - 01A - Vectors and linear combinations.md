---
title: "LA 01A - Vectors and linear combinations"
permalink: /la/01a/
nav_order: 1
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 01A - Vectors and linear combinations

**Goal:** write a vector as a weighted sum of others, decide whether a given vector can be written
that way, and read a matrix times a vector as such a sum of the matrix's columns.

**Before you start**

- **Prerequisites:** none among the courses. Solving a small linear system by hand is assumed;
  OpenStax [*Precalculus 2e*](https://openstax.org/details/books/precalculus-2e), chapter 9, is
  the refresher.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 2.1, Vectors and linear combinations](https://understandinglinearalgebra.org/sec-vectors-lin-combs.html),
  and [section 2.2, Matrix multiplication and linear combinations](https://understandinglinearalgebra.org/sec-matrices-lin-combs.html),
  subsections 2.2.1 to 2.2.3.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [4.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.01%3A_Vectors_in_R)
  to
  [4.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.03%3A_Geometric_Meaning_of_Vector_Addition)
  and [2.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/02%3A_Matrices/2.02%3A_Multiplication_of_Matrices);
  Nicholson, *Linear Algebra with Applications*,
  [2.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/02%3A_Matrix_Algebra/2.02%3A_Equations_Matricies_and_Transformations).
- **New to these courses?** Read [How to study with these courses](../../how-to-study/). If the
  Leonardo prompt is new to you, Leonardo's own lessons
  [R1 to R3](https://lycogrypho.github.io/Leonardo/lessons/r1.html) take about fifteen minutes.
- **Time:** two sessions of about 25 minutes, and ten minutes for the warm-up and the recall.

**You will use:** matrix literals such as
[`[[3], [1]]`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#literals), naming with
[`:=`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment),
[`solveSystem`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solvesystem--linear-systems),
[`submatrix`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#block-matrices--a-number-counts-as-a-11-block-in-hcatvcatblkdiagkron),
[`zeros` and `eye`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#constructors), and the
comparison [`==`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#comparisons).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

This is the course's first lesson, so the warm-up reaches back to what you bring with you. Answer
on paper before opening the answers.

1. Solve `2x + y = 5`, `x - y = 1`.
2. Compute `3·(2, -1) + (1, 4)`.

<details markdown="1">
<summary>Answers</summary>

1. `x = 2` and `y = 1`: adding the two equations gives `3x = 6`.
2. `(7, 1)`, since `(6, -3) + (1, 4) = (7, 1)`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Linear algebra is built from two operations on vectors: scaling a vector by a number, and adding
two vectors. Put them together and you get a **linear combination**, `c·v + d·w`, the object the
whole course keeps returning to. A system of equations, a matrix times a vector, the set of
solutions of a system, a least-squares fit: each turns out to be a question about linear
combinations.

Think of a linear combination as a recipe. The vectors are the ingredients, the weights say how
much of each goes in, and the result is the dish. Two questions follow, and this lesson answers
both. Given a recipe, what does it make? Given a dish, is there a recipe that makes it, and with
which quantities?

![A tired cook stands at a diner counter between two big jars labelled v and w, a ladle in a mixing bowl. The chalkboard behind him reads: anything, c v + d w. A customer points at him, and the caption reads: I am afraid b is not on the menu, sir; we only serve what v and w can make.](LA%20-%2001A%20-%20Comic.png)

<!-- Alternative picture: LA - 01A - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles: **vectors and linear combinations**, then **a matrix times a vector**,
which is the same idea written compactly.

## Vectors and linear combinations

**Read:** Austin, [section 2.1](https://understandinglinearalgebra.org/sec-vectors-lin-combs.html).
Study it before going on.

**Key idea.**

- A vector of ℝⁿ is a list of `n` numbers, written as a column. Scaling multiplies every entry by
  the scalar; adding adds the vectors entry by entry.
- A **linear combination** of `v₁, …, vₖ` is `c₁v₁ + … + cₖvₖ` for some scalars `c₁, …, cₖ`, its
  **weights**.
- Whether `b` is a linear combination of `v₁, …, vₖ` is a question about a linear system: the
  weights are its unknowns, and `b` is a combination exactly when the system has a solution
  (Austin, Proposition 2.1.14).
- The usual trap: two vectors of the plane need not reach the whole plane. When one is a multiple
  of the other, every combination of them lies on one line.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the stacked matrix
display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

In Leonardo a vector is a matrix with one column, typed as a list of rows with one entry each,
and `:=` gives it a name ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html),
[R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). Take Austin's `v = (3, 1)` and
`w = (-1, 2)` from Preview Activity 2.1.2. *Predict* `-2v + w` before you open the block.

```scala mdoc:passthrough
lesson.show("v := [[3], [1]]", "w := [[-1], [2]]", "2*v", "v + w", "-2*v + w")
```

Now the reverse question, from Austin's Example 2.1.13: is `b = (-11, -18)` a combination of
`v = (3, -1)` and `w = (4, 3)`? These are new vectors, so the names `v` and `w` are redefined.
Writing `c·v + d·w = b` entry by entry gives a system in `c` and `d`:

```scala mdoc:passthrough
lesson.show("v := [[3], [-1]]", "w := [[4], [3]]", "b := [[-11], [-18]]",
            "solveSystem([[3*c + 4*d = -11], [-c + 3*d = -18]], c, d)", "3*v - 5*w == b")
```

`solveSystem` answers with the values of the unknowns, `c = 3` and `d = -5`, and the last line
checks the combination exactly. The system has one solution, so `b` is a combination of `v` and
`w` in exactly one way.

In Austin's Example 2.1.16, `w = (2, -2)` is `-2` times `v = (-1, 1)`, and `b = (3, 0)` lies off
their line. *Predict* what `solveSystem` can answer.

```scala mdoc:passthrough
lesson.show("solveSystem([[-c + 2*d = 3], [c - 2*d = 0]], c, d)")
```

There is no solution, and a call that Leonardo cannot answer comes back as the call itself
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)), written out with all its brackets
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). Adding the two equations gives
`0 = 3`: the system is inconsistent, so `b` is not a combination of `v` and `w`.

**Your turn.**

1. *By hand, then check.* For `v₁ = (2, 1)`, `v₂ = (-1, 1)` and `v₃ = (-2, 0)`, compute
   `2v₁ - 3v₂ + v₃`. (Austin, section 2.1, exercise 3.)
2. *With the tool.* Can `(-31, 37)` be written as `c·v + d·w` with `v = (3, 1)` and
   `w = (-1, 2)`? With which weights? (Austin, Preview Activity 2.1.2.) The link under the next
   block opens the REPL with the three vectors already defined.
3. *Explain why.* For `v = (2, 1)` and `w = (1, 2)`, is there a vector of the plane that is not a
   combination of `v` and `w`? (Austin, Activity 2.1.11.)

```scala mdoc:passthrough
lesson.show("v := [[3], [1]]", "w := [[-1], [2]]", "b := [[-31], [37]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The combination is `(5, -1)`: `(4, 2) + (3, -3) + (-2, 0)`.

```scala mdoc:passthrough
lesson.show("2*[[2], [1]] - 3*[[-1], [1]] + [[-2], [0]]")
```

**2.** Yes, with weights `c = -25/7` and `d = 142/7`. They solve the system `3c - d = -31`,
`c + 2d = 37`, read entry by entry from `c·v + d·w = b`:

```scala mdoc:passthrough
lesson.show("solveSystem([[3*c - d = -31], [c + 2*d = 37]], c, d)", "-25/7*v + 142/7*w == b")
```

**3.** No: every vector `(p, q)` of the plane is a combination of `v` and `w`. Eliminating by
hand in `2c + d = p` and `c + 2d = q` gives `d = (2q - p)/3` and then `c = (2p - q)/3`. These
exist for every `p` and `q`, because neither `v` nor `w` is a multiple of the other. Austin's
`(15.2, 7.1)`, for instance, takes `c = 233/30` and `d = -1/3`. In exact mode a decimal you type
is read as the fraction it is, so the check is exact:

```scala mdoc:passthrough
lesson.show("solveSystem([[2*c + d = 15.2], [c + 2*d = 7.1]], c, d)",
            "233/30*[[2], [1]] - 1/3*[[1], [2]] == [[15.2], [7.1]]")
```

</details>

## A matrix times a vector

**Read:** Austin,
[section 2.2](https://understandinglinearalgebra.org/sec-matrices-lin-combs.html), subsections
2.2.1 to 2.2.3. Study them before going on.

**Key idea.**

- The product `A·x` is the linear combination of the **columns** of `A` whose weights are the
  entries of `x` (Austin, Definition 2.2.3). It is defined only when `A` has as many columns as
  `x` has entries, so an `m × n` matrix takes a vector of ℝⁿ to a vector of ℝᵐ.
- The product is **linear**: `A(c·v) = c·(Av)` and `A(v + w) = Av + Aw` (Proposition 2.2.6). In
  particular `A·0 = 0`.
- A system of equations is a single equation `A·x = b`: `A` holds the coefficients, `x` the
  unknowns, `b` the right-hand sides. Asking whether it has a solution is asking whether `b` is
  a combination of the columns of `A`, which is the question of the previous cycle.
- The **identity matrix** `I` leaves every vector unchanged.

**Worked example.** Austin's Example 2.2.2 multiplies a `3 × 2` matrix by a vector of ℝ².
*Predict* the result from the columns before you open the block. `submatrix(A, 1, 3, j, j)` is
column `j` of `A`: rows 1 to 3, columns `j` to `j`.

```scala mdoc:passthrough
lesson.show("A := [[-2, 3], [0, 2], [3, 1]]", "x := [[2], [3]]", "A * x",
            "2*submatrix(A, 1, 3, 1, 1) + 3*submatrix(A, 1, 3, 2, 2)")
```

Linearity, on Austin's Activity 2.2.5. `zeros(2, 1)` is the zero vector of ℝ², and `==`
compares two exact matrices exactly:

```scala mdoc:passthrough
lesson.show("A := [[-2, 0], [3, 1], [4, 2]]", "v := [[-2], [3]]", "w := [[1], [2]]",
            "A * zeros(2, 1)", "A*(3*v) == 3*(A*v)", "A*(v + w) == A*v + A*w")
```

The system of the previous cycle, `3c + 4d = -11` and `-c + 3d = -18`, is one matrix equation.
The columns of its matrix are that cycle's `v` and `w`, and its solution is the pair of weights
found there. `eye(2)` is the identity of size 2:

```scala mdoc:passthrough
lesson.show("M := [[3, 4], [-1, 3]]", "M * [[3], [-5]]", "eye(2) * [[3], [-5]]")
```

**Your turn.**

1. *By hand, then check.* Compute `[[1, 2, 0, -1], [2, 4, -3, -2], [-1, -2, 6, 1]] · (3, 1, -1, 1)`,
   and write the result as a combination of the matrix's columns. (Austin, Activity 2.2.4.)
2. *With the tool.* Write the system `2s + t = 3`, `s + 3t = 4` as `A·x = b`, solve it with
   `solveSystem`, and check the solution with a product.
3. *Explain why.* `A` is `3 × 2` and `y` has three entries. Why is `A·y` not defined, and what
   does Leonardo answer for it?

The link under this block opens the REPL with the matrices of exercises 1 and 3 defined:

```scala mdoc:passthrough
lesson.show("M := [[1, 2, 0, -1], [2, 4, -3, -2], [-1, -2, 6, 1]]", "A := [[-2, 3], [0, 2], [3, 1]]",
            "y := [[1], [2], [3]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The product is `(4, 11, -10)`: three times the first column, plus the second, minus the
third, plus the fourth.

```scala mdoc:passthrough
lesson.show("M * [[3], [1], [-1], [1]]",
            "3*submatrix(M, 1, 3, 1, 1) + submatrix(M, 1, 3, 2, 2) - submatrix(M, 1, 3, 3, 3) + submatrix(M, 1, 3, 4, 4)")
```

**2.** The solution is `s = 1`, `t = 1`. The coefficient matrix is `[[2, 1], [1, 3]]`, and its
product with `(1, 1)` gives back the right-hand sides:

```scala mdoc:passthrough
lesson.show("solveSystem([[2*s + t = 3], [s + 3*t = 4]], s, t)", "[[2, 1], [1, 3]] * [[1], [1]]")
```

**3.** `A·y` is not defined: each entry of `y` weights one column of `A`, and `A` has two columns
for three weights. Leonardo returns the product unevaluated:

```scala mdoc:passthrough
lesson.show("A * y")
```

</details>

## Recall

Close this page and write down, without looking:

1. what a linear combination is;
2. how to decide whether a vector is a linear combination of given vectors;
3. what `A·x` means in terms of the columns of `A`.

<details markdown="1">
<summary>Compare with</summary>

1. A sum of scalar multiples of the vectors, `c₁v₁ + … + cₖvₖ`; the scalars are its weights.
2. Write the combination entry by entry as a linear system in the weights. The vector is a
   combination exactly when that system has a solution, and each solution is a choice of weights.
3. `A·x` is the combination of the columns of `A` with the entries of `x` as weights, so
   `A·x = b` asks whether `b` is a combination of the columns.

</details>

## Mixed practice

1. Is `(1, 2, 3)` a combination of `(1, 0, 1)` and `(0, 1, 1)`? If so, with which weights?
2. Write `x₁ + 2x₂ = 4`, `3x₁ - x₂ = 5` as a matrix equation, solve it, and check the solution
   with a product.
3. For which `k` is `(2, k)` a multiple of `(1, 3)`? For which `k` is it a combination of
   `(1, 3)` and `(1, 0)`?
4. Which vectors can `[[1, 0, 2], [0, 1, -1]]` multiply, and what size is the result? Compute its
   product with `(1, 1, 1)`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** Yes, with weights `1` and `2`. Entry by entry, `c·(1, 0, 1) + d·(0, 1, 1) = (1, 2, 3)`
reads `c = 1`, `d = 2` and `c + d = 3`. The first two force the weights, and the third agrees.
The product checks it:

```scala mdoc:passthrough
lesson.show("1*[[1], [0], [1]] + 2*[[0], [1], [1]]")
```

**2.** The solution is `x₁ = 2`, `x₂ = 1`. The matrix equation is
`[[1, 2], [3, -1]] · (x₁, x₂) = (4, 5)`:

```scala mdoc:passthrough
lesson.show("solveSystem([[x1 + 2*x2 = 4], [3*x1 - x2 = 5]], x1, x2)", "[[1, 2], [3, -1]] * [[2], [1]]")
```

**3.** `(2, k)` is a multiple of `(1, 3)` only for `k = 6`, since the multiple must be `2`. It is
a combination of `(1, 3)` and `(1, 0)` for every `k`, because those two vectors are not multiples
of each other. The weights are `c = k/3` and `d = 2 - k/3`, which Leonardo writes unsimplified
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)):

```scala mdoc:passthrough
lesson.show("solveSystem([[c + d = 2], [3*c = k]], c, d)")
```

**4.** It multiplies vectors of ℝ³, one weight for each of its three columns, and the result lies
in ℝ². The product with `(1, 1, 1)` is `(3, 0)`, the sum of the columns:

```scala mdoc:passthrough
lesson.show("[[1, 0, 2], [0, 1, -1]] * [[1], [1], [1]]")
```

</details>

## More practice

Austin's exercises at the end of
[section 2.1](https://understandinglinearalgebra.org/sec-vectors-lin-combs.html) (subsection
2.1.4), and the matrix-vector exercises at the end of
[section 2.2](https://understandinglinearalgebra.org/sec-matrices-lin-combs.html) (subsection
2.2.6).

## Next

[LA 01B](../01b/) multiplies matrices by matrices, where the order of the factors matters, and
introduces the transpose.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Preview Activity 2.1.2, Examples 2.1.13 and 2.1.16, Activity 2.1.11, exercise 3 of section 2.1,
Example 2.2.2, and Activities 2.2.4 and 2.2.5. **Changes:** the computations are done with
Leonardo where the book uses Sage, and the prose is this course's own; no passage of the book is
reproduced. The warm-up and the remaining exercises are the course's own. The picture was made
with an image generator from the course's own prompt; its stick-figure alternative is set in
Comic Neue (SIL Open Font License 1.1).

*Checked against the next Leonardo release.*
