---
title: "LA 08B - Definiteness and the second-derivative test"
permalink: /la/08b/
nav_order: 17
---

# LA 08B - Definiteness and the second-derivative test

**Goal:** classify a symmetric matrix as positive definite, semidefinite, negative definite or
indefinite, test it with the Cholesky factor, and use the Hessian's definiteness to classify the
stationary points of a function of two variables.

**Before you start**

- **Prerequisites:** [LA 08A](../08a/) (symmetric matrices and quadratic forms) and
  [LA 03B](../03b/) (determinants). Partial derivatives of a function of two variables are assumed.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 7.2, Quadratic forms](https://understandinglinearalgebra.org/sec-quadratic-forms.html),
  subsection 7.2.3.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [7.4](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.04%3A_Orthogonality),
  the parts on positive definite matrices and the Cholesky factorization; Nicholson, *Linear
  Algebra with Applications*,
  [8.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.03%3A_Positive_Definite_Matrices).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:** the Cholesky factor
[`chol`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#cholesky-factor---a-single-matrix-not-a-row),
[`hessian`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus),
[`stationary` and `convex`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#optimization),
and, as before, [`det`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Write the symmetric matrix of `q = x₁² + 6x₁x₂ + x₂²`.
2. What is the largest value of that `q` on unit vectors, and along which direction?
3. Compute `det [[4, 2], [2, 5]]`.

<details markdown="1">
<summary>Answers</summary>

1. `[[1, 3], [3, 1]]`: the squares' coefficients on the diagonal, half the cross coefficient off it.
2. `4`, along `(1, 1)/√2`. The eigenvalues add up to the trace, `2`, and multiply to the
   determinant, `-8`, so they are `4` and `-2`, and `(1, 1)` is an eigenvector for `4`.
3. `16`, since `4 · 5 - 2 · 2 = 16`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

In one variable, the second derivative decides a stationary point: positive gives a minimum,
negative a maximum. In two or more variables there are many directions, and the second
derivatives form a symmetric matrix, the **Hessian**. Its quadratic form says how the function
curves along each direction, so the question "minimum or not?" becomes a question about the
**signs** a quadratic form takes. That sorting of symmetric matrices, **definiteness**, also
decides whether a function is convex, and it is the test behind every optimisation method that
looks for a bottom.

Think of the graph of a quadratic form as a surface with a marble at the origin. If the surface
rises in every direction, it is a bowl, and the marble stays put: positive definite. If it rises
in some directions and falls in others, it is a saddle, and the marble rolls off sideways:
indefinite. If it is flat along some direction, a trough, the marble can drift along the bottom,
and the second derivatives alone cannot say what lies further along.

![Three panels, each with a marble and a stick figure. In the first, the marble sits at the bottom of a bowl, and the figure says it is uphill every way, a minimum. In the second, the marble rolls off the side of a saddle, and the figure says it is up this way and down that way, a saddle. In the third, the marble lies in a long flat trough, and the figure says that along the bottom it is flat, so the test cannot tell. The caption reads: at a stationary point the eigenvalues of the Hessian give the shape; all positive, a bowl; mixed signs, a saddle; a zero, a flat direction the test cannot judge.](LA%20-%2008B%20-%20Comic.svg)

The lesson has two cycles: **definiteness**, read from eigenvalues and tested with the Cholesky
factor, then **the second-derivative test**, with convexity as its global cousin.

## Definiteness

**Read:** Austin,
[section 7.2](https://understandinglinearalgebra.org/sec-quadratic-forms.html), subsection 7.2.3,
up to Proposition 7.2.16. Study it before going on.

**Key idea.**

- A symmetric `A` is **positive definite** if `q(x) > 0` for every `x ≠ 0`, **positive
  semidefinite** if `q(x) ≥ 0`, **negative definite** if `q(x) < 0`, and **indefinite** if `q`
  takes both signs (Austin, Definition 7.2.14).
- The signs of the eigenvalues decide it (Proposition 7.2.16): all positive, positive definite;
  all non-negative, semidefinite; all negative, negative definite; some of each sign,
  indefinite. A zero eigenvalue gives a non-zero `x` with `q(x) = 0`, so a matrix whose other
  eigenvalues are positive is semidefinite but not definite.
- For a `2 × 2` matrix: positive definite exactly when `a₁₁ > 0` and `det A > 0`, since `det A` is
  the product of the eigenvalues and `a₁₁ = q(e₁)`.
- **Cholesky:** `A = LLᵀ` with `L` lower triangular and a **positive** diagonal exactly when `A`
  is positive definite. Leonardo's `chol` returns that `L`, and stays unevaluated otherwise,
  semidefinite matrices included.
- The usual trap: positive entries do not make a matrix positive definite.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the stacked matrix
display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

`G = [[4, 2], [2, 5]]` and Austin's `B = [[1, 2], [2, 1]]` from Example 7.2.3 both have positive
entries. *Predict* which one is positive definite, using the `2 × 2` test.

```scala mdoc:passthrough
lesson.show("G := [[4, 2], [2, 5]]", "eigen(G)", "L := chol(G)", "L", "L * transpose(L) == G",
            "B := [[1, 2], [2, 1]]", "eigen(B)", "chol(B)")
```

`G` has two positive eigenvalues, printed as decimals because they are irrational
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), so it is positive definite. A
definition whose right side has names echoes its formula
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), so `L := chol(G)` looks just like
a refusal; the next line shows the factor itself, `[[2, 0], [1, 2]]`, and the product checks
`G = LLᵀ`. `B` has eigenvalues `3` and `-1`, so it is indefinite despite its positive entries:
`q(1, -1) = -2`. Its `chol` comes back as the call itself, Leonardo's way of declining
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)).

A matrix `HᵀH` is always positive semidefinite, because `q(x) = x · (HᵀHx) = |Hx|² ≥ 0` (Austin,
Exercise 7.2.5.7(a)). It is definite only when `Hx = 0` forces `x = 0`, that is, when the columns
of `H` are independent. Take the matrix of Austin's Exercise 7.2.5.5, there called `B`, here `H`.
*Predict* whether `chol` accepts `N = HᵀH`, looking at the columns of `H`.

```scala mdoc:passthrough
lesson.show("H := [[-2, 1], [4, -2], [2, -1]]", "N := transpose(H) * H", "N", "eigen(N)", "chol(N)",
            "H * [[1], [2]]", "dot([[1], [2]], N * [[1], [2]])")
```

The first column of `H` is `-2` times the second, so `H(1, 2) = 0`. The eigenvalues of `N` are
`30` and `0` (the `0.0` is a decimal zero, [R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)),
and the form vanishes at `(1, 2)`. `N` is positive semidefinite but not definite, and `chol`
declines it.

**Your turn.**

1. *By hand, then check.* Show that `M = [[4, -2], [-2, 10]]` is positive definite with the
   `2 × 2` test, and find its Cholesky factor `L` by matching `LLᵀ = M` entry by entry.
2. *With the tool.* Is `A = [[4, -3, -3], [-3, 4, -3], [-3, -3, 4]]` positive definite? If not,
   find a vector where its form is negative. (Austin, Exercise 7.2.5.4.)
3. *Explain why.* Why are the diagonal entries of a positive definite matrix positive? Does the
   converse hold?

The link under this block opens the REPL with `M` and `A` defined:

```scala mdoc:passthrough
lesson.show("M := [[4, -2], [-2, 10]]", "A := [[4, -3, -3], [-3, 4, -3], [-3, -3, 4]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `M` is positive definite, with `L = [[2, 0], [-1, 3]]`. The test: `a₁₁ = 4 > 0` and
`det M = 40 - 4 = 36 > 0`. Matching `LLᵀ = M` gives `l₁₁² = 4`, so `l₁₁ = 2`; then
`2l₂₁ = -2`, so `l₂₁ = -1`; then `1 + l₂₂² = 10`, so `l₂₂ = 3`.

```scala mdoc:passthrough
lesson.show("det(M)", "chol(M)", "chol(M) * transpose(chol(M)) == M")
```

**2.** No: one eigenvalue is `-2`, so `A` is indefinite, and its form is `-6` at `(1, 1, 1)`. The
other eigenvalue, `7`, is repeated. `(1, 1, 1)` is an eigenvector for `-2`, since every row of
`A` adds up to `-2`; its form is `-2 · 3`, the sum of all the entries of `A`.

```scala mdoc:passthrough
lesson.show("eigen(A)", "chol(A)", "dot([[1], [1], [1]], A * [[1], [1], [1]])")
```

**3.** Because `aᵢᵢ = q(eᵢ)`, the form at a standard basis vector, which is positive when `A` is
positive definite. The converse fails: `B` has diagonal `1, 1` and is indefinite, and `N` has
diagonal `24, 6` and is only semidefinite. On `G` and `B` from the worked example:

```scala mdoc:passthrough
lesson.show("dot([[0], [1]], G * [[0], [1]])", "dot([[1], [-1]], B * [[1], [-1]])")
```

</details>

## The second-derivative test

**Read:** Austin,
[section 7.2](https://understandinglinearalgebra.org/sec-quadratic-forms.html), subsection 7.2.3,
from Activity 7.2.17 to Proposition 7.2.18. Study it before going on.

**Key idea.**

- The **Hessian** of `f(x, y)` is the matrix of second partial derivatives. For the smooth
  functions met here the mixed partials agree, so it is symmetric at **every** point.
- At a stationary point, where the gradient is zero (Proposition 7.2.18): Hessian positive
  definite, a **local** minimum; negative definite, a local maximum; indefinite, a saddle point.
  If it is only semidefinite, with a zero eigenvalue, the test is **inconclusive**.
- A function is **convex** when its Hessian is positive semidefinite at every point. The Hessian
  of the form `q(x) = x · (Ax)` is the constant matrix `2A`, so `q` is convex exactly when `A` is
  positive semidefinite.
- The usual trap: a local minimum need not be the lowest value of the function.

**Worked example.** Austin's Activity 7.2.17 takes `f(x, y) = 2x³ - 6xy + 3y²`. Its gradient
`(6x² - 6y, -6x + 6y)` vanishes where `y = x` and `x² = x`. *Predict* the stationary points,
then the sign of the Hessian's determinant at each.

```scala mdoc:passthrough
lesson.show("f := 2*x^3 - 6*x*y + 3*y^2", "stationary(f, x, y)", "hessian(f, x, y)",
            "eigen([[12, -6], [-6, 6]])", "det([[12, -6], [-6, 6]])", "det([[0, -6], [-6, 6]])")
```

The stationary points are `(0, 0)` and `(1, 1)`; if some coordinates print as decimals such as
`1.0`, they are the exact values ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).
The Hessian is `[[12x, -6], [-6, 6]]`. At `(1, 1)` it is `[[12, -6], [-6, 6]]`, with two positive
eigenvalues and determinant `36`: positive definite, so `(1, 1)` is a local minimum. At `(0, 0)`
it is `[[0, -6], [-6, 6]]`, whose determinant `-36` is negative, so its eigenvalues have opposite
signs: a saddle. Leonardo's note under `stationary` gives the same two verdicts. The minimum is
only local: `f(1, 1) = -1`, but `f(-3, 0) = -54`, and `f` keeps falling as `x` decreases along
`y = 0`.

A quadratic form is convex exactly when its matrix is positive semidefinite, and `convex` proves
or refutes it. *Predict* the two answers: the first form is `G`'s, the second `B`'s.

```scala mdoc:passthrough
lesson.show("convex(4*x^2 + 4*x*y + 5*y^2, x, y)", "convex(x^2 + 4*x*y + y^2, x, y)")
```

`G` is positive definite, so its form is convex; `B` is indefinite, so its form is not.

**Your turn.**

1. *By hand, then check.* Find and classify the stationary points of
   `h(x, y) = x² + xy + y² - 3x`. Is `h` convex?
2. *With the tool.* Classify the stationary points of `g(x, y) = x⁴ + y⁴ - 4xy` from the
   eigenvalues of the Hessian at each. (Austin, Exercise 7.2.5.9(b), where the function is called
   `f`.)
3. *Explain why.* `x² + y⁴` and `x² - y⁴` are both stationary at the origin. Why does the
   second-derivative test say nothing about either, although one has a minimum there and the
   other does not?

The link under this block opens the REPL with `h` and `g` defined:

```scala mdoc:passthrough
lesson.show("h := x^2 + x*y + y^2 - 3*x", "g := x^4 + y^4 - 4*x*y")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The only stationary point is `(2, -1)`, a local minimum, and `h` is convex, so it is the
lowest value of `h` anywhere. The gradient `(2x + y - 3, x + 2y)` vanishes when `x = -2y` and
`-3y = 3`. The Hessian is the constant `[[2, 1], [1, 2]]`, with eigenvalues `3` and `1`: positive
definite at every point.

```scala mdoc:passthrough
lesson.show("stationary(h, x, y)", "hessian(h, x, y)", "eigen([[2, 1], [1, 2]])", "convex(h, x, y)")
```

**2.** `(1, 1)` and `(-1, -1)` are local minima, and `(0, 0)` is a saddle. The Hessian is
`[[12x², -4], [-4, 12y²]]`. At both `(1, 1)` and `(-1, -1)` it is `[[12, -4], [-4, 12]]`, with
eigenvalues `16` and `8`; at `(0, 0)` it is `[[0, -4], [-4, 0]]`, with eigenvalues `4` and `-4`.

```scala mdoc:passthrough
lesson.show("stationary(g, x, y)", "hessian(g, x, y)", "eigen([[12, -4], [-4, 12]])",
            "eigen([[0, -4], [-4, 0]])")
```

**3.** At the origin both Hessians are `[[2, 0], [0, 0]]`, which is positive semidefinite with a
zero eigenvalue, so the test is inconclusive. Along the `y` axis the second derivatives vanish,
and the fourth powers decide: `y⁴` rises, giving a minimum, and `-y⁴` falls, giving a saddle. In
both Hessians the second diagonal entry is a multiple of `y²`, zero at the origin:

```scala mdoc:passthrough
lesson.show("hessian(x^2 + y^4, x, y)", "hessian(x^2 - y^4, x, y)")
```

</details>

## Recall

Close this page and write down, without looking:

1. the four kinds of definiteness and how the eigenvalues tell them apart;
2. what `chol` tells you, and what it does not distinguish;
3. the second-derivative test, including the case it cannot decide.

<details markdown="1">
<summary>Compare with</summary>

1. Positive definite: all eigenvalues positive. Positive semidefinite: all non-negative.
   Negative definite: all negative. Indefinite: some positive and some negative.
2. `chol` returns `L` with `A = LLᵀ` exactly when `A` is positive definite. It declines
   semidefinite, indefinite and negative definite matrices alike, so a refusal does not say which.
3. At a stationary point, a positive definite Hessian gives a local minimum, a negative definite
   one a local maximum, an indefinite one a saddle. A zero eigenvalue leaves the point undecided.

</details>

## Mixed practice

1. Classify `[[-3, 1], [1, -2]]`. What does `chol` answer for it, and for its negative?
2. For which `k` is `[[1, k], [k, 4]]` positive definite? Check one value inside the range, the
   boundary, and one value outside.
3. Is `CᵀC` positive definite for `C = [[1, 0], [1, 1], [0, 1]]`? Answer first from the columns of
   `C`, as in [LA 04A](../04a/), then compute.
4. Is `x² - 2xy + y²` convex? Is its matrix positive definite?
5. The determinant of a positive definite matrix is positive ([LA 03B](../03b/), [LA 06B](../06b/)).
   Is a symmetric matrix with positive determinant positive definite?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** It is negative definite: `a₁₁ = -3 < 0` and `det = 6 - 1 = 5 > 0`, so both eigenvalues are
negative. `chol` declines it, and accepts its negative `[[3, -1], [-1, 2]]`, which is positive
definite; that factor has square roots on its diagonal, so it prints in decimals.

```scala mdoc:passthrough
lesson.show("eigen([[-3, 1], [1, -2]])", "chol([[-3, 1], [1, -2]])", "chol([[3, -1], [-1, 2]])")
```

**2.** Exactly for `-2 < k < 2`. The diagonal entry `1` is positive, and `det = 4 - k²` is positive
only there. At `k = 2` the matrix is semidefinite, `q(2, -1) = 0`, and beyond it indefinite:

```scala mdoc:passthrough
lesson.show("chol([[1, 1], [1, 4]])", "chol([[1, 2], [2, 4]])", "chol([[1, 3], [3, 4]])")
```

**3.** Yes: `CᵀC = [[2, 1], [1, 2]]`, with eigenvalues `3` and `1`. The columns of `C` are
independent, so `Cx = 0` only for `x = 0`, and `q(x) = |Cx|²` is positive for every other `x`.

```scala mdoc:passthrough
lesson.show("C := [[1, 0], [1, 1], [0, 1]]", "transpose(C) * C", "eigen(transpose(C) * C)")
```

**4.** It is convex, but its matrix `[[1, -1], [-1, 1]]` is only semidefinite: the form is
`(x - y)²`, never negative and zero along `(1, 1)`. Its eigenvalues are `2` and `0`.

```scala mdoc:passthrough
lesson.show("convex(x^2 - 2*x*y + y^2, x, y)", "chol([[1, -1], [-1, 1]])", "eigen([[1, -1], [-1, 1]])")
```

**5.** No. The determinant is the product of the eigenvalues, so it is positive when they are all
positive, but also when an even number of them are negative. `-I` of size 2 has determinant `1`
and is negative definite:

```scala mdoc:passthrough
lesson.show("det([[-1, 0], [0, -1]])", "eigen([[-1, 0], [0, -1]])")
```

</details>

## More practice

Austin's exercises at the end of
[section 7.2](https://understandinglinearalgebra.org/sec-quadratic-forms.html) (subsection
7.2.5): exercise 5, parts (b) and (c); exercise 6(a); exercises 7 and 8; exercise 9(a); and
exercise 10.

## Next

[LA 09A](../09a/) builds the singular value decomposition from the symmetric, positive
semidefinite matrix `AᵀA` met here.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Example 7.2.3 (the matrix `B`), Activity 7.2.17, Exercise 7.2.5.4, the matrix of Exercise
7.2.5.5, Exercise 7.2.5.7(a) and Exercise 7.2.5.9(b). The definitions and results cited are
Definition 7.2.14 and Propositions 7.2.16 and 7.2.18. **Changes:** the computations are done
with Leonardo where the book uses Sage; definiteness is also tested with the Cholesky factor,
and convexity with `convex`, which the book does not cover; Exercise 7.2.5.9(b)'s function is
renamed `g`; and the prose is this course's own. No passage of the book is reproduced. The
matrix `G`, the warm-up, the remaining exercises and the mixed practice are the course's own. The
stick-figure picture is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against the next Leonardo release.*
