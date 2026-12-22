---
title: "LA 06A - Eigenvalues and eigenspaces"
permalink: /la/06a/
nav_order: 12
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 06A - Eigenvalues and eigenspaces

**Goal:** after this lesson you can find the directions that a square matrix only stretches, and
by how much. You find them from the characteristic equation and the null space of `A - λI`, and
you check them with `eigen` and `eig`.

**Before you start**

- **Prerequisites:** [LA 03B](../03b/) (determinants) and [LA 04B](../04b/) (null space and rank).
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 4.1, An introduction to eigenvalues and eigenvectors](https://understandinglinearalgebra.org/sec-eigen-intro.html),
  and [section 4.2, Finding eigenvalues and eigenvectors](https://understandinglinearalgebra.org/sec-eigen-find.html),
  subsections 4.2.1 to 4.2.4.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [7.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.01%3A_Eigenvalues_and_Eigenvectors_of_a_Matrix).
  Nicholson, *Linear Algebra with Applications*,
  [3.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/03%3A_Determinants_and_Diagonalization/3.03%3A_Eigenvalues_and_Eigenvectors).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:**
[`eigen` and `eig`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#decompositions--result-is-a-1n-row-use-atresult-1-k-to-index),
with [`det`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations),
[`expand`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands) and
[`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation) from
LA 03B, and [`rank`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#singular-values) with
[`size`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations) from LA 04B.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Project `b = (2, 4)` onto the line through `w = (1, 1)`.
2. For which `t` is `[[2 - t, 1], [1, 2 - t]]` singular?
3. What is the dimension of the null space of `[[1, 2], [2, 4]]`, and which vector spans it?

<details markdown="1">
<summary>Answers</summary>

1. It is `(3, 3)`. The weight is `b·w / w·w = 6/2 = 3`, and the projection is `3w`.
2. At `t = 1` and `t = 3`. The determinant is `(2 - t)² - 1`, which is zero when `2 - t = ±1`.
3. The dimension is one, and `(-2, 1)` spans the null space. The second row is twice the first,
   so the rank is 1 and one of the two variables is free. The remaining equation `x₁ + 2x₂ = 0`
   gives the vector.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Multiply a vector by a matrix, and the vector usually changes direction. Do some vectors keep
theirs? A few do. The matrix only stretches them, shrinks them or flips them, along their own line.
These are the *eigenvectors* of the matrix, and the stretch factor is the *eigenvalue*. Along an
eigenvector, multiplying by `A` is the same as multiplying by a number. So these directions are
the matrix's natural axes. Powers of a matrix, Markov chains, vibrations, principal components and the
singular value decomposition all rest on them (LA 07A to LA 09B).

Think of the matrix as a rubber sheet with arrows drawn on it, and of the multiplication as
stretching the sheet. Afterwards most arrows point somewhere new. A few arrows stay on their own
line: they only get longer, shorter or reversed. Those arrows are the eigenvectors. How much each
one was stretched is its eigenvalue.

![A worker in overalls strains to stretch a pale rubber sheet nailed to a wall along its left edge. Most of the grey arrows drawn on the sheet have been dragged to new angles, one with a dashed outline where it used to point, while a bold black arrow along the bottom lies on the same horizontal line as before, only longer. An inspector with a clipboard points at the arrows in surprise. The caption reads: Most arrows got turned. This one changed size but not direction: an eigenvector!](LA%20-%2006A_1%20-%20Comic.png)

<!-- Alternative picture: LA - 06A - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first covers eigenvectors and the characteristic equation, which
finds the possible stretch factors. The second covers eigenspaces and multiplicity, which finds
the arrows that go with each factor.

## Eigenvectors and the characteristic equation

**Read:** Austin, [section 4.1](https://understandinglinearalgebra.org/sec-eigen-intro.html), and
[section 4.2](https://understandinglinearalgebra.org/sec-eigen-find.html), subsection 4.2.2.
Study them before going on.

**Key idea.**

- An *eigenvector* of a square matrix `A` is a non-zero vector `v` with `Av = λv` for some
  number `λ`, its *eigenvalue* (Austin, Definition 4.1.2). Every non-zero multiple of `v` is an
  eigenvector for the same `λ`.
- `Av = λv` with `v ≠ 0` says that `(A - λI)v = 0` has a non-zero solution, so `A - λI` is
  singular. The eigenvalues are therefore the roots of the *characteristic equation*
  `det(A - λI) = 0`. For an `n × n` matrix its left side is a polynomial of degree `n`.
- For a triangular matrix, `det(A - λI)` is the product of the factors `(aᵢᵢ - λ)`, so the
  eigenvalues are the diagonal entries.
- `λ = 0` is allowed, and it means that `A` is singular. But `v = 0` never counts as an
  eigenvector.
- The usual trap: row reduction changes the eigenvalues. Read them off the diagonal only of a
  matrix that is already triangular, never off its echelon form.

**Worked example.** This course uses two settings throughout, so switch them on first: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the stacked matrix
display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Which vectors does a matrix only stretch? Austin's Example 4.1.3 takes `A = [[7, 6], [6, -2]]`, `v = (2, 1)` and `w = (-1, 2)`. *Predict*
`A·v` before you open the block, and decide whether `(1, 0)` is an eigenvector.

```scala mdoc:passthrough
lesson.show("A := [[7, 6], [6, -2]]", "v := [[2], [1]]", "w := [[-1], [2]]",
            "A * v", "A * v == 10*v", "A * w == -5*w", "A * [[1], [0]]")
```

`v` is stretched by 10, and `w` is flipped and stretched by 5. So their eigenvalues are `10` and
`-5`. `(1, 0)` goes to `(7, 6)`, which is not a multiple of `(1, 0)`. So `(1, 0)` is not an
eigenvector.

What does the minus sign of `-5` mean? A negative eigenvalue is that flip. The arrow keeps its
line and turns the other way round.

![At a fair whose sign reads Eigen-Fair: Same Line, Any Length!, three children in T-shirts with an arrow on them stand before three funhouse mirrors. The first mirror, labelled lambda x = 2, lambda y = 0, shows a boy twice as wide, his sideways arrow twice as long. The second, labelled lambda x = 0.5, lambda y = 2, shows a girl tall and thin, her upward arrow twice as long. The third, labelled lambda x = 0, lambda y = -1, shows a boy upside down, his upward arrow now pointing down along the same line. The caption reads: Negative eigenvalues can turn an arrow the other way around.](LA%20-%2006A_2%20-%20Comic.png)

The products only check a guess. How do we find the eigenvalues without guessing? We solve the
characteristic equation. Austin's Example 4.2.3 takes `B = [[-4, 4], [-12, 10]]`. *Predict* the degree of `det(B - λI)`.

```scala mdoc:passthrough
lesson.show("B := [[-4, 4], [-12, 10]]", "expand det(B - lambda*eye(2))",
            "solve(det(B - lambda*eye(2)) = 0, lambda)")
```

`expand` writes the polynomial `λ² - 6λ + 8` with all its brackets
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). `solve` finds its roots, `2` and
`4`, and binds them as `lambda_1` and `lambda_2`
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). `lambda` itself stays free, so we
can use it again below.

Is there a shortcut? For the triangular matrix of Austin's Example 4.2.5, *predict* the eigenvalues without any
computation. `eigen` lists the eigenvalues of a matrix as a row:

```scala mdoc:passthrough
lesson.show("T := [[4, 2, 3], [0, -2, -1], [0, 0, 3]]", "eigen(T)")
```

They are the diagonal entries `4`, `-2` and `3`. `eigen` computes numerically, so it answers in
decimals even in exact mode ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The
note under the answer offers the exact form. `eigen` also lists the eigenvalues in an order of its
own, so do not rely on the order.

**Your turn.**

1. *By hand, then check.* Show that `(2, 1)` and `(1, 1)` are eigenvectors of
   `M = [[8, -10], [5, -7]]`, and find their eigenvalues. (Austin, section 4.1, exercise 1(a).)
2. *With the tool.* Find the characteristic polynomial of `N = [[-1, 2], [2, 2]]`, its
   eigenvalues, and the multiplicity of each. (Austin, section 4.2, exercise 1(d).)
3. *Explain why.* A classmate row-reduces `P = [[1, 2], [2, 1]]` to `[[1, 2], [0, -3]]` and reads
   off the eigenvalues `1` and `-3`. Explain the mistake, and find the true eigenvalues. (The
   matrix is from Austin's Activity 4.2.2.)

The link under this block opens the REPL with the three matrices defined:

```scala mdoc:passthrough
lesson.show("M := [[8, -10], [5, -7]]", "N := [[-1, 2], [2, 2]]", "P := [[1, 2], [2, 1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The eigenvalues are `3` for `(2, 1)` and `-2` for `(1, 1)`. By hand,
`M·(2, 1) = (16 - 10, 10 - 7) = (6, 3)`, which is three times `(2, 1)`. And
`M·(1, 1) = (-2, -2)`, which is minus twice `(1, 1)`:

```scala mdoc:passthrough
lesson.show("M * [[2], [1]]", "M * [[1], [1]]")
```

**2.** The characteristic polynomial is `λ² - λ - 6 = (λ + 2)(λ - 3)`, so the eigenvalues are
`-2` and `3`, each of multiplicity 1:

```scala mdoc:passthrough
lesson.show("expand det(N - lambda*eye(2))", "solve(det(N - lambda*eye(2)) = 0, lambda)")
```

**3.** The eigenvalues of `P` are `-1` and `3`. Row operations change the matrix, and its
eigenvalues change with it. `[[1, 2], [0, -3]]` is a different matrix, and its eigenvalues `1` and `-3`
are not those of `P`. The diagonal gives the eigenvalues only of a matrix that is triangular to
begin with. The characteristic equation of `P` itself is `(1 - λ)² - 4 = 0`:

```scala mdoc:passthrough
lesson.show("solve(det(P - lambda*eye(2)) = 0, lambda)")
```

</details>

## Eigenspaces and multiplicity

**Read:** Austin, [section 4.2](https://understandinglinearalgebra.org/sec-eigen-find.html),
subsections 4.2.3 and 4.2.4. Study them before going on.

**Key idea.**

- The *eigenspace* `E_λ` is the null space of `A - λI`: every eigenvector for `λ`, together
  with `0`. Find it by elimination on `A - λI`, as in [LA 04B](../04b/).
- Its dimension is the number of columns minus the rank of `A - λI` ([LA 04B](../04b/)).
- The *multiplicity* of `λ` is the number of times it is a root of the characteristic
  polynomial. Then `1 ≤ dim E_λ ≤ multiplicity` (Austin, Proposition 4.2.12). An `n × n` matrix
  with `n` different real eigenvalues therefore has a basis of ℝⁿ made of eigenvectors
  (Proposition 4.2.17).
- `eig(A)` returns the row `[[V, D]]`. The eigenvectors are the columns of `V`, the eigenvalues
  are on the diagonal of `D`, and `AV = VD`. Each column has length 1 and an arbitrary sign.
  Column `j` goes with the `j`-th diagonal entry of `D`.
- The usual trap: a repeated eigenvalue does not promise a plane of eigenvectors. Its eigenspace
  can be a single line.

**Worked example.** Which arrows go with the eigenvalues `4` and `2` of `B`? Austin's
Example 4.2.7 finds them. For `λ = 4`, `B - 4I = [[-8, 4], [-12, 6]]`. Both rows say
`-2x + y = 0`, so one equation remains, and `(1, 2)` spans `E_4`. For `λ = 2`,
`B - 2I = [[-6, 4], [-12, 8]]`. Both rows say `-3x + 2y = 0`, and `(2, 3)` spans `E_2`. Austin
writes `(1/2, 1)` for `E_4`, and `(1, 2)` is twice that vector. *Predict* the two
ranks before you open the block.

```scala mdoc:passthrough
lesson.show("B - 4*eye(2)", "B - 2*eye(2)", "rank(B - 4*eye(2))", "rank(B - 2*eye(2))",
            "B * [[1], [2]] == 4*[[1], [2]]", "B * [[2], [3]] == 2*[[2], [3]]")
```

Each rank is 1, so each eigenspace has dimension `2 - 1 = 1`. Each eigenspace is a line. The two lines together give
a basis of ℝ² made of eigenvectors.

A repeated root is where the dimension can fall short. Austin's Examples 4.2.13 and 4.2.14 each
have one eigenvalue of multiplicity 2. The dimension of each eigenspace is the number of columns
minus the rank of `A - λI`. *Predict* both before you open the block.

```scala mdoc:passthrough
lesson.show("C := [[-1, 0], [0, -1]]", "expand det(C - lambda*eye(2))",
            "size(C, 2) - rank(C + eye(2))",
            "F := [[1, 1], [-1, 3]]", "expand det(F - lambda*eye(2))",
            "size(F, 2) - rank(F - 2*eye(2))")
```

The polynomials are `(λ + 1)²` and `(λ - 2)²`. For `C`, `C + I` is the zero matrix, so the
eigenspace of `-1` is the whole plane. For `F`, `F - 2I = [[-1, 1], [-1, 1]]` leaves the single
equation `y = x`. So the eigenspace of `2` is the line through `(1, 1)` (Example 4.2.8), and `F`
has no basis of eigenvectors.

`eig` does both steps numerically. `V, D := eig(B)` binds both parts of the answer at once
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)):

```scala mdoc:passthrough
lesson.show("V, D := eig(B)", "B * V == V * D", "eig(F)")
```

Each column of `V` is a multiple of `(1, 2)` or of `(2, 3)`, scaled to length 1. It sits in the
same position as its eigenvalue on the diagonal of `D`. The entries are decimals, as for `eigen`,
so `==` holds within the display precision
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)).

What happens with `F`? There is no invertible `V` with `FV = VD`. Its columns would have to be
eigenvectors, and they all lie on one line. So `eig` declines, and a call that Leonardo declines
comes back as the call itself
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)). [LA 07B](../07b/) returns to such
matrices.

**Your turn.**

1. *By hand, then check.* `P = [[1, 2], [2, 1]]` of the previous exercise has the eigenvalues `3`
   and `-1`. Find a vector spanning each eigenspace. (Austin, Activity 4.2.6, items 1 and 2.)
2. *With the tool.* `K = [[-5, -2, -6], [-2, -2, -4], [2, 1, 2]]` has the characteristic equation
   `(-2 - λ)²(-1 - λ) = 0`. Find the dimension of each eigenspace. Is there a basis of ℝ³ made
   of eigenvectors of `K`? (Austin, Activity 4.2.18, item 4.)
3. *Explain why.* Without computing any eigenvector, explain why each eigenspace of the
   triangular `T` of the first cycle is a line, and why eigenvectors of `T` form a basis of ℝ³.
   Then check the dimensions.

The link under this block opens the REPL with `K` defined, and `P` and `T` are still defined from
above:

```scala mdoc:passthrough
lesson.show("K := [[-5, -2, -6], [-2, -2, -4], [2, 1, 2]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `E_3` is spanned by `(1, 1)` and `E_{-1}` by `(-1, 1)`. `P - 3I = [[-2, 2], [2, -2]]`
leaves the equation `y = x`, and `P + I = [[2, 2], [2, 2]]` leaves `y = -x`. Each matrix has
rank 1, and the products give `3·(1, 1)` and `-1·(-1, 1)`:

```scala mdoc:passthrough
lesson.show("rank(P - 3*eye(2))", "rank(P + eye(2))", "P * [[1], [1]]", "P * [[-1], [1]]")
```

**2.** Both eigenspaces are lines, so there is no basis of eigenvectors. The eigenvalue `-2` has
multiplicity 2 but an eigenspace of dimension 1. The eigenvalue `-1` adds one more line. Two lines
cannot hold three independent vectors.

```scala mdoc:passthrough
lesson.show("size(K, 2) - rank(K + 2*eye(3))", "size(K, 2) - rank(K + eye(3))")
```

**3.** The eigenvalues `4`, `-2` and `3` are different, so each has multiplicity 1. Then
`1 ≤ dim E_λ ≤ 1` forces dimension 1 (Proposition 4.2.12). Three different eigenvalues of a
`3 × 3` matrix give a basis of eigenvectors (Proposition 4.2.17). Each line below is columns
minus rank for one eigenvalue:

```scala mdoc:passthrough
lesson.show("size(T, 2) - rank(T - 4*eye(3))", "size(T, 2) - rank(T + 2*eye(3))",
            "size(T, 2) - rank(T - 3*eye(3))")
```

</details>

## Recall

Close this page and write down, without looking:

1. what an eigenvector and its eigenvalue are;
2. how to find the eigenvalues of a matrix, and the shortcut for a triangular one;
3. how to find an eigenspace and its dimension;
4. what the multiplicity of an eigenvalue says about its eigenspace.

<details markdown="1">
<summary>Compare with</summary>

1. An eigenvector is a non-zero vector `v` that the matrix only scales: `Av = λv`. The factor `λ`
   is its eigenvalue.
2. Solve the characteristic equation `det(A - λI) = 0`. For a triangular matrix the eigenvalues
   are the diagonal entries, but row reduction changes them.
3. The eigenspace of `λ` is the null space of `A - λI`, found by elimination. Its dimension is
   the number of columns minus the rank of `A - λI`.
4. The dimension lies between 1 and the multiplicity. When it falls short for some eigenvalue,
   there is no basis of eigenvectors.

</details>

## Mixed practice

1. Show that `0` is an eigenvalue of `[[2, 6], [1, 3]]` and find an eigenvector for it. What
   does this say about the determinant?
2. Find the characteristic polynomial and the eigenvalues of `[[4, -1], [4, 0]]`, with their
   multiplicities. Is there a basis of ℝ² made of eigenvectors? (Austin, section 4.2,
   exercises 1(a) and 2.)
3. Check that the eigenvectors `v = (2, 1)` and `w = (-1, 2)` of the first worked example are
   orthogonal. Write `(5, 0)` as a combination of them using projections, and use the combination
   to compute `A·(5, 0)` without multiplying by `A`.
4. Find the eigenvalues of `J = [[1, 1, 1], [1, 1, 1], [1, 1, 1]]` and the dimension of each
   eigenspace. Start from the null space of `J`. (Austin, section 4.1, exercise 8(c).)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers are
small, work on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** `(3, -1)` is an eigenvector for `0`, so the matrix is singular, and its determinant is
`0`. The second column is three times the first, so `3·(first column) - (second column) = 0`.
That sum is the product with `(3, -1)`:

```scala mdoc:passthrough
lesson.show("[[2, 6], [1, 3]] * [[3], [-1]]", "det([[2, 6], [1, 3]])")
```

**2.** The polynomial is `λ² - 4λ + 4 = (λ - 2)²`, so `2` is the only eigenvalue, with
multiplicity 2. Its eigenspace has dimension 1, so there is no basis of eigenvectors.
`A - 2I = [[2, -1], [4, -2]]` has rank 1, and its null space is the line through `(1, 2)`:

```scala mdoc:passthrough
lesson.show("expand det([[4, -1], [4, 0]] - lambda*eye(2))", "2 - rank([[4, -1], [4, 0]] - 2*eye(2))")
```

**3.** `v·w = -2 + 2 = 0`, so they are orthogonal ([LA 05A](../05a/)). Projections give
`(5, 0) = 2v - w`, with the weights `(5, 0)·v / v·v = 10/5 = 2` and
`(5, 0)·w / w·w = -5/5 = -1`. Then `A·(5, 0) = 2·10v - (-5)w = 20v + 5w = (35, 30)`. The names
`A`, `v` and `w` still hold the first worked example's values:

```scala mdoc:passthrough
lesson.show("dot(v, w)", "A * [[5], [0]] == 20*v + 5*w")
```

**4.** The eigenvalues are `0`, with an eigenspace of dimension 2, and `3`, with the line
through `(1, 1, 1)`. The null space of `J` is the eigenspace of `0`. `J` has rank 1, so this
eigenspace has dimension `3 - 1 = 2`: it is the plane `x + y + z = 0`. Every row of `J` sums to 3, so
`J·(1, 1, 1) = 3·(1, 1, 1)`:

```scala mdoc:passthrough
lesson.show("J := [[1, 1, 1], [1, 1, 1], [1, 1, 1]]", "3 - rank(J)", "J * [[1], [1], [1]]")
```

The dimensions add up to 3, so there is no room for another eigenvalue.

</details>

## More practice

Austin's exercises at the end of
[section 4.1](https://understandinglinearalgebra.org/sec-eigen-intro.html) (subsection 4.1.5),
and exercises 1 to 3 at the end of
[section 4.2](https://understandinglinearalgebra.org/sec-eigen-find.html) (subsection 4.2.7).

## Next

[LA 06B](../06b/) meets real matrices with no real eigenvalue. It checks eigenvalues against the
trace and the determinant. It also finds the dominant eigenvector by multiplying by the matrix
again and again.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Definition 4.1.2, Example 4.1.3, exercises 1(a) and 8(c) of section 4.1, the matrix of
Activity 4.2.2 (item 3), Examples 4.2.3, 4.2.5, 4.2.7, 4.2.8, 4.2.13 and 4.2.14,
Propositions 4.2.12 and 4.2.17, Activity 4.2.6 (items 1 and 2), Activity 4.2.18 (item 4), and
exercises 1(a), 1(d) and 2 of section 4.2. **Changes:** the computations are done with Leonardo
where the book uses Sage, eigenspace dimensions are read from the rank, Example 4.2.7's basis
vector `(1/2, 1)` is scaled to `(1, 2)`, and the prose is this course's own. No passage of the
book is reproduced. The warm-up, the row-reduction question of the first cycle's exercise 3, and
mixed practice 1 and 3 are the course's own. The two pictures were made with an image generator
from the course's own prompts; the stick-figure alternative of the first is set in Comic Neue
(SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
