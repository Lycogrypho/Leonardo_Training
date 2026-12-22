---
title: "LA 07A - Diagonalisation and powers"
permalink: /la/07a/
nav_order: 14
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 07A - Diagonalisation and powers

**Goal:** after this lesson you can write a matrix as `PDP⁻¹` when it has a basis of
eigenvectors, recognise when it has not, and use the factorisation to compute its powers and the
long run of a Markov chain.

**Before you start**

- **Prerequisites:** [LA 06A](../06a/) for eigenvalues, eigenvectors, eigenspaces and their
  dimension. [LA 03A](../03a/) for inverses, and [LA 03B](../03b/) for determinants.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 4.3, Diagonalization, similarity, and powers of a matrix](https://understandinglinearalgebra.org/sec-eigen-diag.html),
  subsections 4.3.1 to 4.3.3. Then
  [section 4.5, Markov chains and Google's PageRank algorithm](https://understandinglinearalgebra.org/sec-stochastic.html),
  subsections 4.5.1 to 4.5.3.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [7.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.02%3A_Diagonalization)
  and
  [7.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.03%3A_Applications_of_Spectral_Theory).
  Nicholson, *Linear Algebra with Applications*,
  [3.4](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/03%3A_Determinants_and_Diagonalization/3.04%3A_Diagonalization)
  and
  [2.9](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/02%3A_Matrix_Algebra/2.09%3A_An_Application_to_Markov_Chains).
- **Time:** two sessions of about 25 minutes, and about 25 minutes for the warm-up, the
  introduction, the recall and the mixed practice.

**You will use:** no command new to the course. The central ones are
[`eig`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#decompositions--result-is-a-1n-row-use-atresult-1-k-to-index),
named with a tuple assignment `V, E := eig(A)`, and
[`inv` and the power `^`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. What are the eigenvalues of `[[2, 1], [0, 3]]`? Give an eigenvector for the larger one.
2. Is `(1, -2)` an eigenvector of `[[4, 1], [2, 3]]`? If so, for which eigenvalue?
3. Compute the inverse of `[[2, 1], [1, 1]]`.

<details markdown="1">
<summary>Answers</summary>

1. The eigenvalues are `2` and `3`. The matrix is triangular, so its eigenvalues are its diagonal
   entries. For `3`, `A - 3I = [[-1, 1], [0, 0]]` gives `-x + y = 0`, so `(1, 1)` is an
   eigenvector.
2. Yes, for `2`. The product is `(4 - 2, 2 - 6) = (2, -4)`, which is `2·(1, -2)`.
3. The inverse is `[[1, -1], [-1, 2]]`. The determinant is `2 - 1 = 1`, so the inverse is the
   matrix with the diagonal swapped and the other two entries negated.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

A matrix usually mixes the entries of a vector: each entry of `Av` depends on every entry of
`v`. LA 06A found the directions that a matrix does not mix. These are its eigenvectors, and the
matrix only stretches them. Suppose there are enough of them to make a basis. Then describe
every vector by its coordinates along those eigenvectors. In those coordinates, the matrix does
nothing but stretch each coordinate by its eigenvalue. That is *diagonalisation*, `A = PDP⁻¹`.

Why does it help? It turns hard questions about `A` into easy questions about the numbers on the
diagonal of `D`. What is `A¹⁰⁰`? Where does a process that applies `A` once a day end up?

Think of `P` as an interpreter. Read `PDP⁻¹x` from right to left. First, `P⁻¹` translates `x`
into the language of the eigenvectors, that is, into its coordinates along them. Then `D`
stretches each coordinate. Finally, `P` translates the result back. To apply `A` a hundred times,
you do not need to translate at every step. You translate once, stretch a hundred times, and
translate back once.

![On the left, a weary clerk at a desk writes A times A times A beneath a towering stack of paper tagged A to the power 100. On the right, a calm clerk stands behind a counter with three wire trays labelled P inverse, D and P, a sheet on its way from the first to the second, under a sign that reads A to the power 100 while you wait. The caption reads: Why multiply a hundred times? Translate into eigenvectors once, stretch, and translate back.](LA%20-%2007A%20-%20Comic.png)

<!-- Alternative picture: LA - 07A - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first, diagonalisation, builds `P` and `D` and says when they
exist. The second, powers and the long run, uses them, with Markov chains as the application.

## Diagonalisation

**Read:** Austin, [section 4.3](https://understandinglinearalgebra.org/sec-eigen-diag.html),
subsections 4.3.1 and 4.3.2. Study them before going on.

**Key idea.**

- A square matrix `A` is *diagonalisable* when `A = PDP⁻¹` for some invertible `P` and some
  diagonal `D` (Austin, Definition 4.3.6).
- Read `AP = PD` column by column. It says that `A` times column `j` of `P` is the `j`-th
  diagonal entry of `D` times that column. So the columns of `P` are eigenvectors, and the
  diagonal of `D` holds their eigenvalues in the same order. Hence `A` is diagonalisable exactly
  when ℝⁿ has a basis of eigenvectors of `A` (Proposition 4.3.9). Such a basis gives `P`
  (Proposition 4.3.4).
- The test: the eigenspace of `λ` has dimension `n - rank(A - λI)`, the number of columns minus
  the rank, as in LA 04B. `A` is diagonalisable when these dimensions add up to `n`.
- `n` distinct real eigenvalues are always enough. Each gives an eigenvector, and eigenvectors
  for different eigenvalues are independent (Austin, subsection 4.3.2).
- The usual trap: a repeated eigenvalue decides nothing by itself. `[[2, 0], [0, 2]]` is already
  diagonal, while `[[0, 4], [-1, 4]]` below is not diagonalisable. Count the dimensions of the
  eigenspaces.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Someone hands you a `P` and a `D`. How do you check that they diagonalise `A`? Austin's Example
4.3.7 proposes `P = [[2, 1], [1, 1]]` and `D = diag(-2, 1)` for `A = [[-5, 6], [-3, 4]]`.
*Predict* the eigenvalues from the characteristic polynomial, and which column of `P` goes with
which of them, before you open the block.

```scala mdoc:passthrough
lesson.show("A := [[-5, 6], [-3, 4]]", "expand det(A - lambda*eye(2))",
            "P := [[2, 1], [1, 1]]", "D := [[-2, 0], [0, 1]]",
            "A * P == P * D", "P * D * inv(P) == A")
```

The characteristic polynomial is `λ² + λ - 2`. It factors as `(λ + 2)(λ - 1)`, so the eigenvalues
are `-2` and `1`. The first column of `P`, `(2, 1)`, is an eigenvector for `-2`, the first
diagonal entry of `D`. The second column, `(1, 1)`, goes with `1`. Both checks are exact. The
inverse of this `P` is the warm-up's third answer.

`eig` finds a decomposition of its own. It returns its two factors as a row, and a tuple
assignment names them at once ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).
Like every decomposition, it answers in decimals, even in exact mode
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)):

```scala mdoc:passthrough
lesson.show("V, E := eig(A)", "A * V == V * E")
```

The columns of `V` are `(2, 1)` and `(1, 1)` scaled to length 1. Each sits in the column of its
eigenvalue on the diagonal of `E`. Here `eig` chose the order of `P`, but the order is its own,
and the sign of each column is arbitrary. Does that matter? No: any order and any non-zero
multiples give a valid `P`, as long as `P` and `D` stay in step. On decimal results, `==` holds
within the display precision ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). So the
last check is not an exact one.

What happens when an eigenvalue repeats? Austin's Example 4.3.8 has one. *Predict* whether a `P`
exists.

```scala mdoc:passthrough
lesson.show("B := [[0, 4], [-1, 4]]", "expand det(B - lambda*eye(2))",
            "size(B, 2) - rank(B - 2*eye(2))", "eig(B)")
```

The characteristic polynomial is `λ² - 4λ + 4 = (λ - 2)²`. So `2` is the only eigenvalue, with
multiplicity 2. Its eigenspace has dimension `2 - 1 = 1`: a line, spanned by `(2, 1)`. Two
independent eigenvectors do not exist, so no invertible `P` exists either. `eig` comes back as
the call itself, which is how Leonardo says it cannot answer
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). [LA 07B](../07b/) finds the
nearest thing to a diagonal form for `B`.

**Your turn.**

1. *By hand, then check.* Diagonalise `K = [[-2, -2], [-2, 1]]`: find `P` and `D`. (Austin,
   Exercise 4.3.6.1(a).)
2. *With the tool.* Is `N = [[1, 0, 0], [2, -2, 0], [0, 1, 4]]` diagonalisable? If so, find an
   exact `P` and `D`, and check them with a product. (Austin, Exercise 4.3.6.1(d).)
3. *Explain why.* A `2 × 2` matrix is diagonalisable and has the single eigenvalue `4`. Why must
   it be `4I`? What does that say about `Y = [[4, 2], [0, 4]]`? (Adapted from Austin, Exercise
   4.3.6.4(e).)

The link under this block opens the REPL with the three matrices defined:

```scala mdoc:passthrough
lesson.show("K := [[-2, -2], [-2, 1]]", "N := [[1, 0, 0], [2, -2, 0], [0, 1, 4]]",
            "Y := [[4, 2], [0, 4]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `P = [[1, 2], [-2, 1]]` with `D = diag(2, -3)`. The characteristic polynomial is
`λ² + λ - 6 = (λ - 2)(λ + 3)`. For `2`, the first row of `K - 2I = [[-4, -2], [-2, -1]]` reads
`-4x - 2y = 0`, which gives `(1, -2)`. For `-3`, `K + 3I = [[1, -2], [-2, 4]]` gives `x - 2y = 0`,
which gives `(2, 1)`.

```scala mdoc:passthrough
lesson.show("expand det(K - lambda*eye(2))",
            "K * [[1], [-2]] == 2*[[1], [-2]]", "K * [[2], [1]] == -3*[[2], [1]]",
            "PK := [[1, 2], [-2, 1]]", "PK * [[2, 0], [0, -3]] * inv(PK) == K")
```

**2.** Yes. `N` is triangular, so its eigenvalues are its diagonal entries `1`, `-2` and `4`:
three distinct values. Each eigenvector comes from the triangular system `(N - λI)x = 0`, which
you solve from the top:

- for `1`, the equations `2x - 3y = 0` and `y + 3z = 0` give `(-9, -6, 2)`;
- for `-2`, `3x = 0` and `y + 6z = 0` give `(0, -6, 1)`;
- for `4`, `x = 0` and `y = 0` leave `z` free, which gives `(0, 0, 1)`.

With these as the columns of `P`, in that order, `D = diag(1, -2, 4)`. The determinant shows that
`P` is invertible:

```scala mdoc:passthrough
lesson.show("PN := [[-9, 0, 0], [-6, -6, 0], [2, 1, 1]]", "DN := [[1, 0, 0], [0, -2, 0], [0, 0, 4]]",
            "N * PN == PN * DN", "det(PN)")
```

**3.** If `A = P(4I)P⁻¹`, then `A = 4PP⁻¹ = 4I`, whatever `P` is. So the only diagonalisable
`2 × 2` matrix whose single eigenvalue is `4` is `4I` itself. `Y` is triangular, so it has the
single eigenvalue `4`. But it is not `4I`. So it is not diagonalisable, and `eig` declines it:

```scala mdoc:passthrough
lesson.show("eig(Y)")
```

</details>

## Powers and the long run

**Read:** Austin, [section 4.3](https://understandinglinearalgebra.org/sec-eigen-diag.html),
subsection 4.3.3, and [section 4.5](https://understandinglinearalgebra.org/sec-stochastic.html),
subsections 4.5.1 to 4.5.3. Study them before going on.

**Key idea.**

- If `A = PDP⁻¹`, then `Aᵏ = PDᵏP⁻¹` (Austin, Proposition 4.3.13). In `PDP⁻¹·PDP⁻¹·…`
  every inner `P⁻¹P` cancels. `Dᵏ` is the diagonal raised to the `k`-th power. So `Aᵏ` costs two
  matrix products for any `k`.
- In the long run, the eigenvalue of largest absolute value wins. Write the start as a
  combination of eigenvectors: each component is multiplied by its eigenvalue at every step.
- A *stochastic* matrix has non-negative entries, and each of its columns adds up to 1
  (Definition 4.5.2). `1` is always one of its eigenvalues. Why? Each column of `A - I` adds up to
  0, so the rows of `A - I` add up to the zero row. They are dependent, and `det(A - I) = 0`
  (LA 03B). A *steady-state* vector `q` has non-negative entries adding up to 1, and `Aq = q`
  (Definition 4.5.4).
- Suppose some power of a stochastic `A` has only positive entries. Then every other eigenvalue
  has absolute value below 1. Every chain converges to the one steady state, whatever the start.
  This is the Perron–Frobenius theorem, Austin's Theorem 4.5.9.
- The usual trap: without a positive power, the chain need not settle (exercise 3 below).

**Worked example.** How much work is `M¹⁰` once you know `P` and `D`? Austin's Example 4.3.10
builds `M` from `P = [[1, 1], [1, 2]]`, here named `Q`, and `D = diag(2, -2)`. *Predict* `M¹⁰`
from the eigenvalues before you open the block.

```scala mdoc:passthrough
lesson.show("M := [[6, -4], [8, -6]]", "Q := [[1, 1], [1, 2]]", "M * Q == Q * [[2, 0], [0, -2]]",
            "Q * [[2^10, 0], [0, (-2)^10]] * inv(Q)", "M^10",
            "Q * [[2^11, 0], [0, (-2)^11]] * inv(Q) == 1024*M")
```

`2¹⁰ = (-2)¹⁰ = 1024`, so `D¹⁰ = 1024·I` and `M¹⁰ = Q(1024·I)Q⁻¹ = 1024·I`. The factorised
form stays exact. So does `M^10`, which gives the same matrix. The payoff is that any power costs
the same two products. `D¹¹ = 1024·D`, so `M¹¹ = 1024·M`, as the last line checks. Every even
power of `M` is a multiple of `I`, and every odd power is a multiple of `M`.

Now a process that runs day after day. Austin's Example 4.3.14 returns to the car-rental company
of Activity 4.1.10. It has two locations, and it starts with all 1000 cars at the first. Read the
columns of `T`. Of the cars at the first location, 80% are there the next day and 20% are at the
second. Of those at the second, 60% move to the first and 40% stay. *Predict* how the cars are
shared in the long run.

```scala mdoc:passthrough
lesson.show("T := [[0.8, 0.6], [0.2, 0.4]]", "eigen(T)", "T * [[3], [1]] == [[3], [1]]",
            "T^30 * [[1000], [0]]")
```

Why does `T` echo with fifths? In exact mode, a decimal you type is read as the fraction it is.
The eigenvalues of `T` are `1` and `0.2`, with the eigenvectors `(3, 1)` and `(-1, 1)`. The
start is `(1000, 0) = 250·(3, 1) - 250·(-1, 1)`. So after `k` days the cars are
`250·(3, 1) - 250·0.2ᵏ·(-1, 1)`. The second term is multiplied by `0.2` every day. After 30 days
it is below `10⁻¹⁸` of a car, and `T³⁰(1000, 0)` agrees with the steady share `(750, 250)` to
every printed digit.

**Your turn.**

1. *By hand, then check.* `A = PDP⁻¹` with `P = [[2, 2], [1, -1]]` and `D = diag(3, -1)`.
   Compute `A`, then `A⁴` as `PD⁴P⁻¹`, and check it against `A·A·A·A`. (Adapted from Austin,
   Activity 4.3.11(e).)
2. *With the tool.* In Austin's Activity 4.5.3 voters move between three parties with
   `S = [[0.6, 0, 0.2], [0.4, 0.6, 0.2], [0, 0.4, 0.6]]`. Find its eigenvalues, check that
   `(0.2, 0.4, 0.4)` is a steady state, and follow the start `(0.4, 0.3, 0.3)` for 40 steps.
3. *Explain why.* `Z = [[0, 1], [1, 0]]` is stochastic, and `(0.5, 0.5)` is a steady state. Why
   does the chain that starts at `(1, 0)` never settle? (Austin, Activity 4.5.6.)

The link under this block opens the REPL with the data of the three exercises:

```scala mdoc:passthrough
lesson.show("P1 := [[2, 2], [1, -1]]", "D1 := [[3, 0], [0, -1]]",
            "S := [[0.6, 0, 0.2], [0.4, 0.6, 0.2], [0, 0.4, 0.6]]", "Z := [[0, 1], [1, 0]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `A = [[1, 4], [1, 1]]` and `A⁴ = [[41, 80], [20, 41]]`. By hand,
`P⁻¹ = ¼·[[1, 2], [1, -2]]` (LA 03A) and `D⁴ = diag(81, 1)`. A definition with names on the right
stores the formula, and it echoes the formula with its value below
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). The line after it shows the value
alone:

```scala mdoc:passthrough
lesson.show("A1 := P1 * D1 * inv(P1)", "A1", "P1 * [[81, 0], [0, 1]] * inv(P1)",
            "A1 * A1 * A1 * A1")
```

**2.** Every start approaches `(0.2, 0.4, 0.4)`. The eigenvalues are `1` and the complex pair
`0.4 ± 0.2i`. The absolute value of the pair is `√(0.4² + 0.2²) = √0.2 ≈ 0.45 < 1`. So that part
of any start shrinks by a factor of about 0.45 at every step. (LA 07B shows that a complex pair
also turns the vector.) `S·S` has only positive entries, so the Perron–Frobenius theorem applies:

```scala mdoc:passthrough
lesson.show("eigen(S)", "S * [[0.2], [0.4], [0.4]] == [[0.2], [0.4], [0.4]]", "S * S",
            "S^40 * [[0.4], [0.3], [0.3]]")
```

The steady state is the one that the discussion after Austin's Activity 4.5.3 finds.

**3.** The chain swaps the two states at every step: `(1, 0)`, `(0, 1)`, `(1, 0)`, and so on.
The eigenvalues are `1` and `-1`, and `(1, 0) = ½·(1, 1) + ½·(1, -1)`. The component along
`(1, -1)` is multiplied by `-1` at every step. It changes sign, but it never shrinks. The powers
of `Z` alternate between `Z` and `I`. So none has only positive entries, and Perron–Frobenius
does not apply.

```scala mdoc:passthrough
lesson.show("eigen(Z)", "Z * [[1], [0]]", "Z * [[0], [1]]")
```

</details>

## Recall

Close this page and write down, without looking:

1. what diagonalisable means, and how to test it;
2. why `Aᵏ = PDᵏP⁻¹`, and what it costs;
3. why `1` is an eigenvalue of every stochastic matrix, and when a Markov chain is sure to
   settle.

<details markdown="1">
<summary>Compare with</summary>

1. `A = PDP⁻¹` with `P` invertible and `D` diagonal. Equivalently, ℝⁿ has a basis of
   eigenvectors of `A`, and they form the columns of `P`. To test it, add the dimensions of the
   eigenspaces, `n - rank(A - λI)` for each eigenvalue. They must reach `n`. Distinct eigenvalues
   always suffice.
2. The inner `P⁻¹P` cancel in the product of `k` copies of `PDP⁻¹`. The cost is two matrix
   products and the `k`-th powers of the diagonal entries, whatever `k` is.
3. The columns of `A - I` add up to 0, so its rows are dependent and `det(A - I) = 0`. The chain
   settles at the one steady state from every start when some power of `A` has only positive
   entries (Perron–Frobenius).

</details>

## Mixed practice

1. Is `[[-1, 1], [-1, -3]]` diagonalisable?
2. Find the steady state of the stochastic matrix `[[0.7, 0.6], [0.3, 0.4]]`.
3. For which `k` is `[[1, k], [1, 1]]` invertible? Show that for `k = 1` it is diagonalisable all
   the same.
4. `W` has the eigenvector `(1, 1)` for the eigenvalue `1` and the eigenvector `(1, -1)` for
   `1/2`. Build `W`, and say what `Wᵏ(3, 1)` approaches as `k` grows.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Use paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** No. The characteristic polynomial is `λ² + 4λ + 4 = (λ + 2)²`. The eigenspace of `-2`
has dimension `2 - 1 = 1`, since `A + 2I = [[1, 1], [-1, -1]]` has rank 1. (Austin, Exercise
4.3.6.1(b).)

```scala mdoc:passthrough
lesson.show("expand det([[-1, 1], [-1, -3]] - lambda*eye(2))", "2 - rank([[-1, 1], [-1, -3]] + 2*eye(2))",
            "eig([[-1, 1], [-1, -3]])")
```

**2.** The steady state is `(2/3, 1/3)`. `A - I = [[-0.3, 0.6], [0.3, -0.6]]` gives `x = 2y`, so
`(2, 1)` is an eigenvector for `1`. Dividing it by the sum of its entries makes them add up to 1.
(Austin, Exercise 4.5.6.1(d).)

```scala mdoc:passthrough
lesson.show("T2 := [[0.7, 0.6], [0.3, 0.4]]", "q := [[2/3], [1/3]]", "T2 * q == q")
```

**3.** It is invertible for every `k ≠ 1`, since the determinant is `1 - k` (LA 03B). For `k = 1`
the matrix `[[1, 1], [1, 1]]` is singular. But its eigenvalues `0` and `2` are distinct, so it is
diagonalisable, with the eigenvectors `(1, -1)` for `0` and `(1, 1)` for `2`. Being invertible
and being diagonalisable are separate questions. An eigenvalue `0` is allowed on the diagonal of
`D`.

```scala mdoc:passthrough
lesson.show("det([[1, 1], [1, 1]])",
            "[[1, 1], [1, 1]] * [[1, 1], [-1, 1]] == [[1, 1], [-1, 1]] * [[0, 0], [0, 2]]")
```

**4.** `W = [[3/4, 1/4], [1/4, 3/4]]`, and `Wᵏ(3, 1)` approaches `(2, 2)`. `W` is
`P·diag(1, 1/2)·P⁻¹` with `P = [[1, 1], [1, -1]]`. The start is `(3, 1) = 2·(1, 1) + (1, -1)`, so
`Wᵏ(3, 1) = 2·(1, 1) + (1/2)ᵏ·(1, -1)`. The second term halves at every step:

```scala mdoc:passthrough
lesson.show("W := [[3/4, 1/4], [1/4, 3/4]]", "W * [[1], [1]]", "W * [[1], [-1]]",
            "W^40 * [[3], [1]]")
```

</details>

## More practice

Austin's exercises at the end of
[section 4.3](https://understandinglinearalgebra.org/sec-eigen-diag.html) (subsection 4.3.6):
1, 3, 4, 7 and 10. Then the exercises at the end of
[section 4.5](https://understandinglinearalgebra.org/sec-stochastic.html) (subsection 4.5.6): 1,
4, and the group 6 to 8, which proves that `1` is an eigenvalue of every stochastic matrix.

## Next

This lesson needed a basis of real eigenvectors. [LA 07B](../07b/) turns to the matrices that have
none. A complex pair of eigenvalues becomes a rotation and a scaling, and a missing eigenvector
becomes a Jordan block.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Examples 4.3.7, 4.3.8, 4.3.10 and 4.3.14, Activities 4.3.11(e), 4.5.3 and 4.5.6, and Exercises
4.3.6.1(a), (b) and (d), 4.3.6.4(e) and 4.5.6.1(d); the lesson also cites Definitions 4.3.6,
4.5.2 and 4.5.4, Propositions 4.3.4, 4.3.9 and 4.3.13, and Theorem 4.5.9. **Changes:** the
computations are done with Leonardo where the book uses Sage, Activity 4.3.11(e) and Exercise
4.3.6.4(e) are recast as the questions above, and the prose is this course's own; no passage of
the book is reproduced. The warm-up and mixed practice exercises 3 and 4 are the course's own.
The picture was made with an image generator from the course's own prompt; its stick-figure
alternative is set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
