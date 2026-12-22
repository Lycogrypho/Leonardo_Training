---
title: "LA 01A - Vectors and linear combinations"
permalink: /la/01a/
nav_order: 1
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 01A - Vectors and linear combinations

**Goal:** after this lesson you can write a vector as a weighted sum of others, decide whether a
given vector can be written that way, and read a matrix times a vector as such a sum of the
matrix's columns.

**Before you start**

- **Prerequisites:** none among the courses. You should be able to solve a small linear system by
  hand. OpenStax [*Precalculus 2e*](https://openstax.org/details/books/precalculus-2e), chapter 9, is
  the refresher.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 2.1, Vectors and linear combinations](https://understandinglinearalgebra.org/sec-vectors-lin-combs.html),
  and [section 2.2, Matrix multiplication and linear combinations](https://understandinglinearalgebra.org/sec-matrices-lin-combs.html).
  In section 2.2, read subsections 2.2.1 to 2.2.3.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [4.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.01%3A_Vectors_in_R)
  to
  [4.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.03%3A_Geometric_Meaning_of_Vector_Addition)
  and [2.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/02%3A_Matrices/2.02%3A_Multiplication_of_Matrices).
  Nicholson, *Linear Algebra with Applications*,
  [2.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/02%3A_Matrix_Algebra/2.02%3A_Equations_Matricies_and_Transformations).
- **New to these courses?** Read [How to study with these courses](../../how-to-study/). If the
  Leonardo prompt is new to you, start with Leonardo's own lessons
  [R1 to R3](https://lycogrypho.github.io/Leonardo/lessons/r1.html). They take about fifteen
  minutes.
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

This is the course's first lesson, so the warm-up reaches back to what you already bring with you.
Answer on paper before you open the answers.

1. Solve `2x + y = 5`, `x - y = 1`.
2. Compute `3·(2, -1) + (1, 4)`.

<details markdown="1">
<summary>Answers</summary>

1. The solution is `x = 2` and `y = 1`. Adding the two equations gives `3x = 6`.
2. The result is `(7, 1)`, since `(6, -3) + (1, 4) = (7, 1)`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Linear algebra is built from two operations on vectors. You can scale a vector by a number, and
you can add two vectors. Put the two together and you get a *linear combination*, `c·v + d·w`.
Why does such a plain object matter so much? The whole course keeps returning to it. A
system of equations, a matrix times a vector, the set of solutions of a system and a least-squares
fit each turn out to be a question about linear combinations.

Think of a linear combination as a recipe. The vectors are the ingredients, and the weights say
how much of each goes in. The result is the dish. Two questions follow, and this lesson answers
both. Given a recipe, what does it make? Given a dish, is there a recipe that makes it, and with
which quantities? A dish that no recipe makes, like `b` in the picture, is a vector that is not a
combination of `v` and `w`.

![A tired cook stands at a diner counter between two big jars labelled v and w, a ladle in a mixing bowl. The chalkboard behind him reads: anything, c v + d w. A customer points at him, and the caption reads: I am afraid b is not on the menu, sir; we only serve what v and w can make.](LA%20-%2001A%20-%20Comic.png)

<!-- Alternative picture: LA - 01A - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first covers vectors and linear combinations. The second covers a
matrix times a vector, which is the same idea written compactly.

## Vectors and linear combinations

**Read:** Austin, [section 2.1](https://understandinglinearalgebra.org/sec-vectors-lin-combs.html).
Study it before going on.

**Key idea.**

- A vector of ℝⁿ is a list of `n` numbers, written as a column. Scaling multiplies every entry by
  the scalar. Adding adds the vectors entry by entry.
- A *linear combination* of `v₁, …, vₖ` is `c₁v₁ + … + cₖvₖ` for some scalars `c₁, …, cₖ`. The
  scalars are its *weights*.
- Whether `b` is a linear combination of `v₁, …, vₖ` is a question about a linear system. The
  weights are its unknowns, and `b` is a combination exactly when the system has a solution
  (Austin, Proposition 2.1.14).
- **The usual trap: two vectors of the plane need not reach the whole plane.** When one is a
  multiple of the other, every combination of them lies on one line.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

How do you type a vector in Leonardo? A vector is a matrix with one column. You type it as a list
of rows with one entry each, and `:=` gives it a name
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html),
[R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). Let's take Austin's `v = (3, 1)`
and `w = (-1, 2)` from Preview Activity 2.1.2. *Predict* `-2v + w` before you open the block.

```scala mdoc:passthrough
lesson.show("v := [[3], [1]]", "w := [[-1], [2]]", "2*v", "v + w", "-2*v + w")
```

Now the reverse question, from Austin's Example 2.1.13. Is `b = (-11, -18)` a combination of
`v = (3, -1)` and `w = (4, 3)`? These are new vectors, so we redefine the names `v` and `w`. Write
`c·v + d·w = b` entry by entry, and you get a system in `c` and `d`:

```scala mdoc:passthrough
lesson.show("v := [[3], [-1]]", "w := [[4], [3]]", "b := [[-11], [-18]]",
            "solveSystem([[3*c + 4*d = -11], [-c + 3*d = -18]], c, d)", "3*v - 5*w == b")
```

`solveSystem` answers with the values of the unknowns, `c = 3` and `d = -5`. The last line checks
the combination exactly. The system has one solution, so `b` is a combination of `v` and
`w` in exactly one way.

What if the two vectors lie on one line? In Austin's Example 2.1.16, `w = (2, -2)` is `-2` times
`v = (-1, 1)`, and `b = (3, 0)` lies off their line. *Predict* what `solveSystem` can answer.

```scala mdoc:passthrough
lesson.show("solveSystem([[-c + 2*d = 3], [c - 2*d = 0]], c, d)")
```

There is no solution. When Leonardo cannot answer a call, it gives back the call itself
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)), written out with all its brackets
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). Adding the two equations gives
`0 = 3`. The system is inconsistent, so `b` is not a combination of `v` and `w`.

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

**1.** The combination is `(5, -1)`. It is the sum `(4, 2) + (3, -3) + (-2, 0)`.

```scala mdoc:passthrough
lesson.show("2*[[2], [1]] - 3*[[-1], [1]] + [[-2], [0]]")
```

**2.** Yes, with weights `c = -25/7` and `d = 142/7`. They solve the system `3c - d = -31`,
`c + 2d = 37`. You read that system entry by entry from `c·v + d·w = b`:

```scala mdoc:passthrough
lesson.show("solveSystem([[3*c - d = -31], [c + 2*d = 37]], c, d)", "-25/7*v + 142/7*w == b")
```

**3.** No. Every vector `(p, q)` of the plane is a combination of `v` and `w`. Eliminate by hand
in `2c + d = p` and `c + 2d = q`, and you get `d = (2q - p)/3` and then `c = (2p - q)/3`. These
weights exist for every `p` and `q`, because neither `v` nor `w` is a multiple of the other. For
instance, Austin's `(15.2, 7.1)` takes `c = 233/30` and `d = -1/3`. In exact mode, a decimal you
type is read as the fraction it is, so the check is exact:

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

- **The product `A·x` is the linear combination of the columns of `A` whose weights are the
  entries of `x`** (Austin, Definition 2.2.3). It is defined only when `A` has as many columns as
  `x` has entries. So an `m × n` matrix takes a vector of ℝⁿ to a vector of ℝᵐ.
- The product is *linear*: `A(c·v) = c·(Av)` and `A(v + w) = Av + Aw` (Proposition 2.2.6). In
  particular, `A·0 = 0`.
- A system of equations is a single equation `A·x = b`. `A` holds the coefficients, `x` the
  unknowns, and `b` the right-hand sides. Asking whether the system has a solution is asking
  whether `b` is a combination of the columns of `A`. That is the question of the previous cycle.
- The *identity matrix* `I` leaves every vector unchanged.

**Worked example.** Austin's Example 2.2.2 multiplies a `3 × 2` matrix by a vector of ℝ².
*Predict* the result from the columns before you open the block. In the last line,
`submatrix(A, 1, 3, j, j)` is column `j` of `A`: rows 1 to 3, columns `j` to `j`.

```scala mdoc:passthrough
lesson.show("A := [[-2, 3], [0, 2], [3, 1]]", "x := [[2], [3]]", "A * x",
            "2*submatrix(A, 1, 3, 1, 1) + 3*submatrix(A, 1, 3, 2, 2)")
```

Does the product respect scaling and sums? Let's check linearity on Austin's Activity 2.2.5.
`zeros(2, 1)` is the zero vector of ℝ², and `==` compares two exact matrices exactly:

```scala mdoc:passthrough
lesson.show("A := [[-2, 0], [3, 1], [4, 2]]", "v := [[-2], [3]]", "w := [[1], [2]]",
            "A * zeros(2, 1)", "A*(3*v) == 3*(A*v)", "A*(v + w) == A*v + A*w")
```

Remember the system of the previous cycle, `3c + 4d = -11` and `-c + 3d = -18`. It is one
matrix equation. The columns of its matrix are that cycle's `v` and `w`, and its solution is the
pair of weights we found there. `eye(2)` is the identity of size 2:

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

The link under this block opens the REPL with the matrices of exercises 1 and 3 already defined:

```scala mdoc:passthrough
lesson.show("M := [[1, 2, 0, -1], [2, 4, -3, -2], [-1, -2, 6, 1]]", "A := [[-2, 3], [0, 2], [3, 1]]",
            "y := [[1], [2], [3]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The product is `(4, 11, -10)`. It is three times the first column, plus the second, minus
the third, plus the fourth.

```scala mdoc:passthrough
lesson.show("M * [[3], [1], [-1], [1]]",
            "3*submatrix(M, 1, 3, 1, 1) + submatrix(M, 1, 3, 2, 2) - submatrix(M, 1, 3, 3, 3) + submatrix(M, 1, 3, 4, 4)")
```

**2.** The solution is `s = 1`, `t = 1`. The coefficient matrix is `[[2, 1], [1, 3]]`. Its
product with `(1, 1)` gives back the right-hand sides:

```scala mdoc:passthrough
lesson.show("solveSystem([[2*s + t = 3], [s + 3*t = 4]], s, t)", "[[2, 1], [1, 3]] * [[1], [1]]")
```

**3.** `A·y` is not defined. Each entry of `y` weights one column of `A`, but `A` has two columns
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

1. A linear combination is a sum of scalar multiples of the vectors, `c₁v₁ + … + cₖvₖ`. The
   scalars are its weights.
2. Write the combination entry by entry as a linear system in the weights. The vector is a
   combination exactly when that system has a solution, and each solution is a choice of weights.
3. `A·x` is the combination of the columns of `A` with the entries of `x` as weights. So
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

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, use paper.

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
of each other. The weights are `c = k/3` and `d = 2 - k/3`. Leonardo writes them unsimplified
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)):

```scala mdoc:passthrough
lesson.show("solveSystem([[c + d = 2], [3*c = k]], c, d)")
```

**4.** It multiplies vectors of ℝ³, because it has three columns and needs one weight for each.
The result lies in ℝ². The product with `(1, 1, 1)` is `(3, 0)`, which is the sum of the columns:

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

This lesson read `A·x` as a combination of columns. [LA 01B](../01b/) multiplies a matrix by a
matrix, where the order of the factors matters. It also introduces the transpose.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Preview Activity 2.1.2, Examples 2.1.13 and 2.1.16, Activity 2.1.11, exercise 3 of section 2.1,
Example 2.2.2, and Activities 2.2.4 and 2.2.5. **Changes:** the computations are done with
Leonardo where the book uses Sage, and the prose is this course's own. No passage of the book is
reproduced. The warm-up and the remaining exercises are the course's own. The picture was made
with an image generator from the course's own prompt. Its stick-figure alternative is set in
Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
