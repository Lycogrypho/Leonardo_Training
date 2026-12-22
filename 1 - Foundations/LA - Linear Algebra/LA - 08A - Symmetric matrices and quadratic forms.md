---
title: "LA 08A - Symmetric matrices and quadratic forms"
permalink: /la/08a/
nav_order: 16
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 08A - Symmetric matrices and quadratic forms

**Goal:** after this lesson you can diagonalise a symmetric matrix with an orthonormal basis of
eigenvectors, and read the largest and smallest values of its quadratic form on unit vectors off
its eigenvalues.

**Before you start**

- **Prerequisites:** [LA 05A](../05a/) for orthogonality and projections, [LA 06A](../06a/) for
  eigenvalues and `eig`, and [LA 07A](../07a/) for the diagonalisation `A = PDP⁻¹`.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 7.1, Symmetric matrices and variance](https://understandinglinearalgebra.org/sec-symmetric-matrices.html),
  subsection 7.1.2. Then
  [section 7.2, Quadratic forms](https://understandinglinearalgebra.org/sec-quadratic-forms.html),
  subsection 7.2.2.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [7.4](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.04%3A_Orthogonality):
  the parts on orthogonal diagonalisation and on quadratic forms. Nicholson, *Linear Algebra with
  Applications*,
  [8.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.02%3A_Orthogonal_Diagonalization)
  and
  [8.10](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.10%3A_An_Application_to_Constrained_Optimization).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:** no new command. The lesson relies on
[`transpose`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations),
[`dot`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms) and
[`eig`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#decompositions--result-is-a-1n-row-use-atresult-1-k-to-index).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. `A = PDP⁻¹` with `D = diag(2, -1)`. Write `A³` with `P` and a diagonal matrix.
2. What are the eigenvalues of `[[5, 2], [2, 2]]`?
3. Are `(4, 3)` and `(3, -4)` orthogonal? How long is each?

<details markdown="1">
<summary>Answers</summary>

1. `A³ = PD³P⁻¹ = P·diag(8, -1)·P⁻¹`. The inner `P⁻¹P` pairs cancel, and a diagonal matrix is
   cubed entry by entry.
2. The eigenvalues are `6` and `1`. They add up to the trace, `7`, and multiply to the
   determinant, `6`.
3. Yes. Their dot product is `12 - 12 = 0`. Each has length `√25 = 5`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[LA 07A](../07a/) diagonalised a matrix as `A = PDP⁻¹`, where the columns of `P` are eigenvectors.
Those eigenvectors can point in any directions, and `P⁻¹` takes work to compute. Is there a case
where it is easier? Yes: a *symmetric* matrix, one equal to its transpose, is the best case. Its
eigenvectors can always be chosen perpendicular and of length 1. Then `P` becomes an orthogonal
matrix `Q`, and `P⁻¹` is `Qᵀ`.

Symmetric matrices appear wherever a quantity depends on pairs of directions. Examples are
covariance matrices in statistics, Hessians in optimisation, and stiffness matrices in mechanics.
The [next part](../08b/) uses them to classify the stationary points of a function.

Think of a symmetric matrix as a baker stretching dough. However tilted the dough lies on the
table, the baker pulls only along two perpendicular lines, harder along one than along the
other. Turn the dough so those lines match the table's edges, stretch along each, and turn it
back. That is `A = QDQᵀ`. In its own axes, the stretch is diagonal.

![A beaming baker in a tall white hat stretches an oval of dough on a floured table, with two perpendicular lines marked across it along its long and short axes. A puzzled apprentice looks on. The caption reads: A diagonal stretch? It IS diagonal, son. In its own axes.](LA%20-%2008A_1%20-%20Comic.png)

<!-- Alternative picture: LA - 08A - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first, orthogonal diagonalisation, puts the spectral theorem to
work. The second covers quadratic forms, the functions a symmetric matrix defines, and their
extreme values.

## Orthogonal diagonalisation

**Read:** Austin,
[section 7.1](https://understandinglinearalgebra.org/sec-symmetric-matrices.html), subsection
7.1.2. Study it before going on.

**Key idea.**

- `A` is *symmetric* when `A = Aᵀ` (Austin, Definition 7.1.7). A square matrix `Q` is
  *orthogonal* when its columns are orthonormal. Then `QᵀQ = I` and `Q⁻¹ = Qᵀ`.
- The *spectral theorem* (Theorem 7.1.11) says: `A` is orthogonally diagonalisable, `A = QDQᵀ`
  (Definition 7.1.6), if and only if it is symmetric. Its eigenvalues are then real.
- Eigenvectors of a symmetric matrix for different eigenvalues are automatically orthogonal.
  Inside the eigenspace of a repeated eigenvalue they are not. A basis found there must be made
  orthogonal. You do that with the projection of [LA 05A](../05a/), as in one step of
  Gram-Schmidt ([LA 05B](../05b/)).
- Dividing each eigenvector `vᵢ` by its length gives the columns `uᵢ` of `Q`. Multiply out
  `QDQᵀ` column by row, and you get `A = λ₁u₁u₁ᵀ + … + λₙuₙuₙᵀ`. Each term equals
  `λᵢvᵢvᵢᵀ/(vᵢ·vᵢ)`. That form stays exact even when the lengths are square roots.
- The usual trap: a diagonalisable matrix need not be orthogonally diagonalisable. Without
  symmetry, the eigenvectors are not perpendicular, whatever their lengths.

Read `A = QDQᵀ` applied to a vector from right to left, like a dance. First `Qᵀ` turns to the
eigenvector axes. Then `D` stretches along each axis by its eigenvalue. Finally `Q` turns back.

![On a theatre stage one ballerina appears three times, to be read from right to left. On the right, above a chalk mark labelled Q transpose, she spins. In the middle she leaps in a split above two perpendicular chalk arrows labelled lambda 1 and lambda 2, her arms stretched wide. On the left, above a mark labelled Q, she spins back. In the front row a mathematician in glasses whispers to his neighbour. The caption reads: pirouette, stretch, pirouette back... ah, a classic spectral decomposition.](LA%20-%2008A_2%20-%20Comic.png)

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's build a `Q` for a symmetric matrix. Austin's Example 7.1.8 gives the symmetric
`A = [[-2, 36], [36, -23]]`, with the eigenvectors `(4, 3)` for `25` and `(3, -4)` for `-50`.
*Predict* their dot product. Then predict the number to divide them by, so that they become the
columns of an orthogonal `Q`.

```scala mdoc:passthrough
lesson.show("A := [[-2, 36], [36, -23]]", "transpose(A) == A",
            "v1 := [[4], [3]]", "v2 := [[3], [-4]]", "A * v1 == 25*v1", "A * v2 == -50*v2",
            "dot(v1, v2)", "Q := (1/5) * hcat(v1, v2)", "Q", "transpose(Q) * Q == eye(2)",
            "Q * [[25, 0], [0, -50]] * transpose(Q) == A")
```

The eigenvectors are orthogonal, as the spectral theorem promises for different eigenvalues.
Both have length 5. A definition whose right side has names echoes its formula
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). So the line after it shows `Q`,
whose entries are `±4/5` and `±3/5`. `QᵀQ = I` makes `Q` orthogonal. The last line is
`A = QDQᵀ` with `D = diag(25, -50)`.

What changes when an eigenvalue repeats? It needs one more step. Austin's Exercise 7.1.5.2 gives
`S = [[1, 2, 2], [2, 1, 2], [2, 2, 1]]`, with the eigenvalues `5`, `-1` and `-1`. `(1, 1, 1)` is
an eigenvector for `5`. Every row of `S + I` is `(2, 2, 2)`, so the eigenspace of `-1` is the
plane `x₁ + x₂ + x₃ = 0`. The vectors `p = (1, -1, 0)` and `r = (1, 0, -1)` are a basis of it.
*Predict* `p · r`: is this basis orthogonal?

```scala mdoc:passthrough
lesson.show("S := [[1, 2, 2], [2, 1, 2], [2, 2, 1]]", "w1 := [[1], [1], [1]]", "S * w1 == 5*w1",
            "S + eye(3)", "p := [[1], [-1], [0]]", "r := [[1], [0], [-1]]", "S * p == -p",
            "S * r == -r", "dot(p, r)", "w3 := r - dot(r, p)/dot(p, p) * p", "w3",
            "S * w3 == -w3", "dot(p, w3)", "dot(w1, p)", "dot(w1, w3)")
```

`p · r = 1`, so the basis is not orthogonal. Subtract from `r` its projection on `p`. This gives
`w3 = (1/2, 1/2, -1)`, which is still in the eigenspace and now orthogonal to `p`. Both `p` and
`w3` are orthogonal to `w1`, because their eigenvalue differs from the eigenvalue of `w1`.
Divided by their lengths `√3`, `√2` and `√(3/2)`, the vectors `w1`, `p` and `w3` are the columns
of `Q`, and `D = diag(5, -1, -1)`.

How do we check this exactly? Those lengths are square roots, which exact mode cannot keep
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). So the check uses the column-by-row
form of the key idea, with `1/(w3 · w3) = 2/3`:

```scala mdoc:passthrough
lesson.show("(5/3)*w1*transpose(w1) - (1/2)*p*transpose(p) - (2/3)*w3*transpose(w3) == S")
```

**Your turn.**

1. *By hand, then check.* Orthogonally diagonalise `M = [[0, 2], [2, 3]]`. (Austin, Activity
   7.1.12(a).)
2. *With the tool.* A symmetric `3 × 3` matrix `T` is not invertible, and has eigenvectors
   `a1 = (2, -1, 2)` for `20` and `a2 = (1, 4, 1)` for `-4`. Find its third eigenvalue and an
   eigenvector for it, then `Q`, `D` and `T` itself. (Austin, Exercise 7.1.5.9.)
3. *Explain why.* `C = [[1, 0], [-1, 2]]` has two different eigenvalues, so it is diagonalisable.
   Why is it not orthogonally diagonalisable? (Austin, Activity 7.1.5(c).)

The link under this block opens the REPL with the three matrices and vectors defined:

```scala mdoc:passthrough
lesson.show("M := [[0, 2], [2, 3]]", "a1 := [[2], [-1], [2]]", "a2 := [[1], [4], [1]]",
            "C := [[1, 0], [-1, 2]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `M = QDQᵀ` with `D = diag(4, -1)`, and `Q` is the matrix with columns `(1, 2)/√5` and
`(2, -1)/√5`. The characteristic polynomial is `λ² - 3λ - 4 = (λ - 4)(λ + 1)`. Solving
`(M - 4I)v = 0` gives `v = (1, 2)`, and `(M + I)v = 0` gives `(2, -1)`. They are orthogonal, and
both have length `√5`. Let `P` be the matrix of the unscaled vectors. Then `Q = P/√5`, so
`QDQᵀ = (1/5)·PDPᵀ`, which stays exact:

```scala mdoc:passthrough
lesson.show("M * [[1], [2]] == 4*[[1], [2]]", "M * [[2], [-1]] == -1*[[2], [-1]]",
            "P := [[1, 2], [2, -1]]", "(1/5) * P * [[4, 0], [0, -1]] * transpose(P) == M")
```

**2.** The third eigenvalue is `0`, with the eigenvector `a3 = (-1, 0, 1)`. It is `0` because `T`
is not invertible. The vector `a3` must be orthogonal to `a1` and `a2`. The cross product of
[LA 01C](../01c/) provides such a vector: it gives `(-9, 0, 9)`, a multiple of `a3`. The lengths
are `3`, `3√2` and `√2`. So `Q` has the columns `a1/3`, `a2/(3√2)` and `a3/√2`, and
`D = diag(20, -4, 0)`. The column-by-row form gives `T` exactly, and the eigenvalue `0` adds
nothing to it: `T = (20/9)·a1a1ᵀ - (4/18)·a2a2ᵀ`.

```scala mdoc:passthrough
lesson.show("cross(a1, a2)", "T := (20/9)*a1*transpose(a1) - (4/18)*a2*transpose(a2)", "T",
            "T * a1 == 20*a1", "T * a2 == -4*a2", "T * [[-1], [0], [1]]", "det(T)")
```

**3.** `C` is not symmetric, and by the spectral theorem only a symmetric matrix is orthogonally
diagonalisable. Concretely, its eigenvectors are the multiples of `(1, 1)` for `1`, and of
`(0, 1)` for `2`. Their dot product is not zero, and rescaling them never makes it zero:

```scala mdoc:passthrough
lesson.show("transpose(C) == C", "C * [[1], [1]]", "C * [[0], [1]]", "dot([[1], [1]], [[0], [1]])")
```

</details>

## Quadratic forms

**Read:** Austin,
[section 7.2](https://understandinglinearalgebra.org/sec-quadratic-forms.html), subsection
7.2.2. Study it before going on.

**Key idea.**

- A symmetric `m × m` matrix `A` defines the *quadratic form* `q(x) = x · (Ax)`
  (Austin, Definition 7.2.4). It is a polynomial in which every term has degree 2.
- A diagonal entry `aᵢᵢ` gives the term `aᵢᵢxᵢ²`. The equal off-diagonal entries `aᵢⱼ` and `aⱼᵢ`
  each give `aᵢⱼxᵢxⱼ`, so the cross term is `2aᵢⱼxᵢxⱼ`. To put a cross coefficient in the
  matrix, halve it.
- Scaling a vector by `c` scales the form by `c²`: `q(cx) = c²q(x)`.
- On unit vectors, the largest value of `q` is the largest eigenvalue of `A`, reached along its
  eigenvector. The smallest value is the smallest eigenvalue (Proposition 7.2.8). In the
  coordinates `y = Qᵀx`, the form has no cross terms: `q = λ₁y₁² + … + λₘyₘ²` (Theorem 7.2.13).
- The usual trap: the extremes hold on unit vectors only. On a vector `u` of any length, compare
  `q(u)/(u · u)`. That is the value of `q` at the unit vector `u/|u|`.

**Worked example.** What polynomial does a symmetric matrix hide? Austin's Example 7.2.3 takes
`B = [[1, 2], [2, 1]]`. *Predict* the coefficient of `x₁x₂` in `q`, and the value `q(1, 1)`.

```scala mdoc:passthrough
lesson.show("B := [[1, 2], [2, 1]]", "x := [[x1], [x2]]", "expand dot(x, B * x)",
            "dot([[1], [1]], B * [[1], [1]])")
```

The form is `q = x₁² + 4x₁x₂ + x₂²`, which Leonardo writes with all its brackets
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). Each off-diagonal `2` contributes
`2x₁x₂`. And `q(1, 1) = 6`. The name `x` now holds this vector for the rest of the page.

Where is a form largest on unit vectors? Austin's Example 7.2.7 asks for the extremes of the form
of `F = [[-7, -6], [-6, 2]]` on unit vectors. *Predict* them from the eigenvalues before you open
the block.

```scala mdoc:passthrough
lesson.show("F := [[-7, -6], [-6, 2]]", "eigen(F)", "V, D := eig(F)",
            "transpose(V) * V == eye(2)")
```

The eigenvalues are `5` and `-10`. Like every decomposition, `eigen` and `eig` answer in decimals
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). `V, D :=` names both parts of
`eig`'s answer ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)). The columns of `V`
are unit eigenvectors: `0.44721` is `1/√5`, and `0.89443` is `2/√5`. They lie along `(1, -2)`
for `5` and `(2, 1)` for `-10`, in whatever order and with whatever signs `eig` chooses. Because
`F` is symmetric, `V` is orthogonal. On decimals, `==` holds within the display precision
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)).

Now evaluate the form along the exact directions. Each value is divided by `u · u`, to give the
value at the unit vector:

```scala mdoc:passthrough
lesson.show("u1 := [[1], [-2]]", "u2 := [[2], [1]]", "dot(u1, F * u1) / dot(u1, u1)",
            "dot(u2, F * u2) / dot(u2, u2)", "dot([[1], [0]], F * [[1], [0]])")
```

The form reaches `5` along `(1, -2)` and `-10` along `(2, 1)`. Any other unit vector gives a value
in between, such as `-7` at `(1, 0)`.

**Your turn.**

1. *By hand, then check.* Write the quadratic form of `K = [[2, 5], [5, -3]]` and evaluate it at
   `(2, -1)`. Then find the symmetric matrix of `q = 3x₁² - 4x₁x₂ + 4x₂²`. (Austin, Activity
   7.2.5, parts (b) and (c).)
2. *With the tool.* For `W = [[4, 2], [2, 7]]`, evaluate `q(1, 1)`, and find the unit vectors
   where `q` is largest and smallest, with those values. (Austin, Exercise 7.2.5.1.)
3. *Explain why.* If `q(x) = 3`, what are `q(2x)`, `q(-x)` and `q(10x)`? If `x` is an eigenvector
   for `-4` and has length `7`, what is `q(x)`? (Austin, Activity 7.2.5, parts (d) and (e).)

The link under this block opens the REPL with `K` and `W` defined:

```scala mdoc:passthrough
lesson.show("K := [[2, 5], [5, -3]]", "W := [[4, 2], [2, 7]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `q = 2x₁² + 10x₁x₂ - 3x₂²` and `q(2, -1) = 8 - 20 - 3 = -15`. The matrix of
`3x₁² - 4x₁x₂ + 4x₂²` is `[[3, -2], [-2, 4]]`. The diagonal holds the coefficients of the
squares, and the cross coefficient `-4` is split in two halves. Here `x` is the vector `(x₁, x₂)`
defined in the worked example:

```scala mdoc:passthrough
lesson.show("expand dot(x, K * x)", "dot([[2], [-1]], K * [[2], [-1]])",
            "expand dot(x, [[3, -2], [-2, 4]] * x)")
```

**2.** `q(1, 1) = 15`. The largest value is `8`, along `(1, 2)/√5`, and the smallest is `3`, along
`(2, -1)/√5`. These are the eigenvalues of `W` and unit eigenvectors for them. So `W = QDQᵀ`,
with `D = diag(8, 3)` and `Q` the matrix of those two unit vectors:

```scala mdoc:passthrough
lesson.show("dot([[1], [1]], W * [[1], [1]])", "eigen(W)", "W * [[1], [2]] == 8*[[1], [2]]",
            "W * [[2], [-1]] == 3*[[2], [-1]]")
```

**3.** `q(2x) = 12`, `q(-x) = 3` and `q(10x) = 300`, because `q(cx) = c²q(x)`. The scalar comes
out of both factors of `x · (Ax)`. For the eigenvector, `Ax = -4x`, so
`q(x) = x · (-4x) = -4|x|² = -4 · 49 = -196`. The block checks the same two facts on `F` and
`u1` from the worked example, where `u1` is an eigenvector for `5` of length `√5`:

```scala mdoc:passthrough
lesson.show("dot(u1, F * u1)", "dot(2*u1, F * (2*u1))")
```

`q(u1) = 5 · 5 = 25`, and doubling `u1` multiplies it by `4`.

</details>

## Recall

Close this page and write down, without looking:

1. what the spectral theorem says;
2. what to do when an eigenvalue of a symmetric matrix is repeated;
3. how to read the largest and smallest values of a quadratic form on unit vectors.

<details markdown="1">
<summary>Compare with</summary>

1. A matrix is orthogonally diagonalisable exactly when it is symmetric. That means
   `A = QDQᵀ`, with `Q` orthogonal and `D` diagonal.
2. Eigenvectors for different eigenvalues are orthogonal on their own. Inside the eigenspace of a
   repeated eigenvalue, make the basis orthogonal by subtracting projections. Then divide every
   vector by its length.
3. On unit vectors, `q(x) = x · (Ax)` ranges from the smallest eigenvalue of `A` to the largest.
   Each is reached along its own eigenvector.

</details>

## Mixed practice

1. Orthogonally diagonalise `[[2, 1], [1, 2]]`, and check `QDQᵀ` exactly.
2. `Pr = (1/5)·[[1, 2], [2, 4]]` projects onto the line through `(1, 2)` ([LA 05A](../05a/)). Is it
   symmetric? What are its eigenvalues, and along which vectors?
3. Find the largest and smallest values of `q = 3x₁² - 4x₁x₂ + 6x₂²` on unit vectors, and the
   directions where they are reached. (Austin, Exercise 7.2.5.2.)
4. A symmetric `2 × 2` matrix has eigenvalue `3` along `(1, 1)` and eigenvalue `-1`. Along which
   direction is its second eigenvector? Which matrix is it?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Use paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `Q` has the columns `(1, 1)/√2` and `(1, -1)/√2`, and `D = diag(3, 1)`. The eigenvalues
add up to the trace, `4`, and multiply to the determinant, `3`. The vectors `(1, 1)` and
`(1, -1)` are eigenvectors for them. Both have length `√2`, so `QDQᵀ = (1/2)·PDPᵀ`, with `P`
the matrix of the unscaled vectors:

```scala mdoc:passthrough
lesson.show("(1/2) * [[1, 1], [1, -1]] * [[3, 0], [0, 1]] * transpose([[1, 1], [1, -1]]) == [[2, 1], [1, 2]]")
```

**2.** Yes, it is symmetric, with the eigenvalue `1` along `(1, 2)` and `0` along `(2, -1)`. A
projection leaves the vectors of its line in place, and it sends the perpendicular ones to zero.
It is the column-by-row form of the key idea with a single term, `vvᵀ/(v · v)` for `v = (1, 2)`:

```scala mdoc:passthrough
lesson.show("Pr := (1/5) * [[1, 2], [2, 4]]", "transpose(Pr) == Pr", "Pr * [[1], [2]]",
            "Pr * [[2], [-1]]", "Pr * Pr == Pr")
```

**3.** The largest value is `7`, along `(1, -2)/√5`, and the smallest is `2`, along `(2, 1)/√5`.
The matrix is `[[3, -2], [-2, 6]]`, with the cross coefficient halved. Its eigenvalues are `7`
and `2`, and the last two lines check the eigenvectors:

```scala mdoc:passthrough
lesson.show("Aq := [[3, -2], [-2, 6]]", "expand dot(x, Aq * x)", "eigen(Aq)",
            "Aq * [[1], [-2]] == 7*[[1], [-2]]", "Aq * [[2], [1]] == 2*[[2], [1]]")
```

**4.** The second eigenvector lies along `(-1, 1)`, and the matrix is `[[1, 2], [2, 1]]`, Austin's
Example 7.1.9. In the plane, the only direction orthogonal to `(1, 1)` is that of `(-1, 1)`. Both
vectors have length `√2`, so the matrix is `(1/2)·PDPᵀ` with `D = diag(3, -1)`. It is the `B`
of the worked example:

```scala mdoc:passthrough
lesson.show("(1/2) * [[1, -1], [1, 1]] * [[3, 0], [0, -1]] * transpose([[1, -1], [1, 1]]) == B")
```

</details>

## More practice

Austin's exercises at the end of
[section 7.1](https://understandinglinearalgebra.org/sec-symmetric-matrices.html) (subsection
7.1.5): exercises 1, 3, 4, 8 and 10. At the end of
[section 7.2](https://understandinglinearalgebra.org/sec-quadratic-forms.html) (subsection
7.2.5): exercise 6, parts (b) and (c).

## Next

This lesson tied the quadratic form of a symmetric matrix to its eigenvalues. [LA 08B](../08b/)
sorts symmetric matrices by the signs of their quadratic forms. It tests them with the Cholesky
factor, and it uses them to classify the stationary points of a function.

## Sources and licence

The worked examples and most exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Examples 7.1.8, 7.1.9, 7.2.3 and 7.2.7, Activities 7.1.5(c), 7.1.12(a) and 7.2.5(b)-(e), and
Exercises 7.1.5.2, 7.1.5.9, 7.2.5.1 and 7.2.5.2. The definitions and results cited are
Definitions 7.1.6, 7.1.7 and 7.2.4, Theorems 7.1.11 and 7.2.13, and Proposition 7.2.8.
**Changes:** the computations are done with Leonardo where the book uses Sage; Exercise 7.1.5.2
becomes a worked example, with the orthogonal basis of the eigenspace built by a projection;
the exact check through the column-by-row form `Σ λᵢvᵢvᵢᵀ/(vᵢ·vᵢ)` is the lesson's own; and the
prose is this course's own. No passage of the book is reproduced. The warm-up and mixed practice
2 are the course's own. The two pictures were made with an image generator from the course's own
prompts; the stick-figure alternative of the first is set in Comic Neue (SIL Open Font License
1.1).

*Checked against Leonardo 3.9.0.*
