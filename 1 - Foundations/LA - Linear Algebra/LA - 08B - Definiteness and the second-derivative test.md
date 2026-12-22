---
title: "LA 08B - Definiteness and the second-derivative test"
permalink: /la/08b/
nav_order: 17
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 08B - Definiteness and the second-derivative test

**Goal:** after this lesson you can classify a symmetric matrix as positive definite,
semidefinite, negative definite or indefinite, test it with the Cholesky factor, and use the
Hessian's definiteness to classify the stationary points of a function of two variables.

**Before you start**

- **Prerequisites:** [LA 08A](../08a/) (symmetric matrices and quadratic forms) and
  [LA 03B](../03b/) (determinants). You also need partial derivatives of a function of two
  variables.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 7.2, Quadratic forms](https://understandinglinearalgebra.org/sec-quadratic-forms.html).
  Read subsection 7.2.3.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [7.4](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.04%3A_Orthogonality).
  Read the parts on positive definite matrices and the Cholesky factorization. Nicholson, *Linear
  Algebra with Applications*,
  [8.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.03%3A_Positive_Definite_Matrices).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:** the Cholesky factor
[`chol`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#cholesky-factor--a-single-matrix-not-a-row),
[`hessian`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus),
[`stationary` and `convex`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#optimization),
and, as before, [`det`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Write the symmetric matrix of `q = x₁² + 6x₁x₂ + x₂²`.
2. What is the largest value of that `q` on unit vectors, and along which direction?
3. Compute `det [[4, 2], [2, 5]]`.

<details markdown="1">
<summary>Answers</summary>

1. `[[1, 3], [3, 1]]`. The coefficients of the squares go on the diagonal, and half the cross
   coefficient goes off it.
2. `4`, along `(1, 1)/√2`. The eigenvalues add up to the trace, `2`, and multiply to the
   determinant, `-8`. So they are `4` and `-2`, and `(1, 1)` is an eigenvector for `4`.
3. `16`, since `4 · 5 - 2 · 2 = 16`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How do you tell a minimum from a maximum when a function has two variables? In one variable, the
second derivative decides a stationary point. A positive second derivative gives a minimum, and a
negative one gives a maximum. In two or more variables there are many directions. The second
derivatives form a symmetric matrix, the *Hessian*. Its quadratic form says how the function
curves along each direction. So the question "minimum or not?" becomes a question about the signs
that a quadratic form takes.

Sorting symmetric matrices by those signs is called *definiteness*. It also decides whether a
function is convex. It is the test behind every optimisation method that looks for a bottom.

Think of the graph of a quadratic form as a surface, with a marble at the origin. If the surface
rises in every direction, it is a bowl, and the marble stays where it is: the form is positive
definite. If the surface rises in some directions and falls in others, it is a saddle, and the
marble rolls off sideways: the form is indefinite. If the surface is flat along some direction, it
is a trough. The marble can drift along the bottom, and the second derivatives alone cannot say
what lies further along.

![In a riding school's tack room an instructor points at a horse's saddle on a stand, with a marble rolling off its side. On the table below, another marble rests at the bottom of a white bowl. Children watch. The caption reads: In the bowl, uphill every way. On the saddle, up front to back and down side to side. Guess which one is a minimum.](LA%20-%2008B%20-%20Comic.png)

<!-- Alternative picture: LA - 08B - Comic.svg, the stick-figure version of the same metaphor, which also shows the flat trough. -->

The lesson has two cycles. The first covers definiteness: we read it from the eigenvalues and test
it with the Cholesky factor. The second covers the second-derivative test, with convexity as its
global counterpart.

## Definiteness

**Read:** Austin,
[section 7.2](https://understandinglinearalgebra.org/sec-quadratic-forms.html), subsection 7.2.3,
up to Proposition 7.2.16. Study it before going on.

**Key idea.**

- A symmetric `A` is *positive definite* if `q(x) > 0` for every `x ≠ 0`, and *positive
  semidefinite* if `q(x) ≥ 0`. It is *negative definite* if `q(x) < 0`, and *indefinite* if `q`
  takes both signs (Austin, Definition 7.2.14).
- The signs of the eigenvalues decide it (Proposition 7.2.16). All positive: positive definite.
  All non-negative: semidefinite. All negative: negative definite. Some of each sign: indefinite.
  A zero eigenvalue gives a non-zero `x` with `q(x) = 0`. So a matrix whose other eigenvalues are
  positive is semidefinite but not definite.
- A `2 × 2` matrix is positive definite exactly when `a₁₁ > 0` and `det A > 0`. The reason is
  that `det A` is the product of the eigenvalues, and `a₁₁ = q(e₁)`.
- `A = LLᵀ`, with `L` lower triangular and a positive diagonal, exactly when `A` is positive
  definite. That `L` is the *Cholesky factor*, and Leonardo's `chol` returns it. On any other
  matrix `chol` stays unevaluated, and that includes semidefinite matrices.
- **The usual trap: positive entries do not make a matrix positive definite.**

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Do positive entries make a matrix positive definite? `G = [[4, 2], [2, 5]]` and Austin's
`B = [[1, 2], [2, 1]]` from Example 7.2.3 both have positive entries. *Predict* which one is
positive definite, using the `2 × 2` test.

```scala mdoc:passthrough
lesson.show("G := [[4, 2], [2, 5]]", "eigen(G)", "L := chol(G)", "L", "L * transpose(L) == G",
            "B := [[1, 2], [2, 1]]", "eigen(B)", "chol(B)")
```

`G` has two positive eigenvalues, so it is positive definite. They print as decimals because they
are irrational ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). Notice how
`L := chol(G)` answers. A definition whose right side has names echoes its formula and then its
value ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). So the factor
`[[2, 0], [1, 2]]` appears below the formula, and the product checks `G = LLᵀ`.

`B` has eigenvalues `3` and `-1`, so it is indefinite despite its positive entries. For example,
`q(1, -1) = -2`. Its `chol` comes back as the call itself, which is Leonardo's way of declining
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)).

What about a matrix of the form `HᵀH`? It is always positive semidefinite, because
`q(x) = x · (HᵀHx) = |Hx|² ≥ 0` (Austin, Exercise 7.2.5.7(a)). It is definite only when `Hx = 0`
forces `x = 0`, that is, when the columns of `H` are independent. Take the matrix of Austin's
Exercise 7.2.5.5. The book calls it `B`, and here it is `H`. *Predict* whether `chol` accepts
`N = HᵀH`, looking at the columns of `H`.

```scala mdoc:passthrough
lesson.show("H := [[-2, 1], [4, -2], [2, -1]]", "N := transpose(H) * H", "N", "eigen(N)", "chol(N)",
            "H * [[1], [2]]", "dot([[1], [2]], N * [[1], [2]])")
```

The first column of `H` is `-2` times the second, so `H(1, 2) = 0`. The eigenvalues of `N` are
`30` and `0`. The `0.0` is a decimal zero
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The form vanishes at `(1, 2)`. So
`N` is positive semidefinite but not definite, and `chol` declines it.

**Your turn.**

1. *By hand, then check.* Show with the `2 × 2` test that `M = [[4, -2], [-2, 10]]` is positive
   definite. Then find its Cholesky factor `L` by matching `LLᵀ = M` entry by entry.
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

**1.** `M` is positive definite, with `L = [[2, 0], [-1, 3]]`. For the test, `a₁₁ = 4 > 0` and
`det M = 40 - 4 = 36 > 0`. Matching `LLᵀ = M` gives `l₁₁² = 4`, so `l₁₁ = 2`. Then
`2l₂₁ = -2`, so `l₂₁ = -1`. Finally `1 + l₂₂² = 10`, so `l₂₂ = 3`.

```scala mdoc:passthrough
lesson.show("det(M)", "chol(M)", "chol(M) * transpose(chol(M)) == M")
```

**2.** No. One eigenvalue is `-2`, so `A` is indefinite, and its form is `-6` at `(1, 1, 1)`. The
other eigenvalue, `7`, is repeated. Every row of `A` adds up to `-2`, so `(1, 1, 1)` is an
eigenvector for `-2`. Its form is `-2 · 3`, which is the sum of all the entries of `A`.

```scala mdoc:passthrough
lesson.show("eigen(A)", "chol(A)", "dot([[1], [1], [1]], A * [[1], [1], [1]])")
```

**3.** A diagonal entry `aᵢᵢ` is `q(eᵢ)`, the form at a standard basis vector. That value is
positive when `A` is positive definite. The converse fails. `B` has diagonal `1, 1` and is
indefinite, and `N` has diagonal `24, 6` and is only semidefinite. Here is the check on `G` and
`B` from the worked example:

```scala mdoc:passthrough
lesson.show("dot([[0], [1]], G * [[0], [1]])", "dot([[1], [-1]], B * [[1], [-1]])")
```

</details>

## The second-derivative test

**Read:** Austin,
[section 7.2](https://understandinglinearalgebra.org/sec-quadratic-forms.html), subsection 7.2.3,
from Activity 7.2.17 to Proposition 7.2.18. Study it before going on.

**Key idea.**

- The *Hessian* of `f(x, y)` is the matrix of second partial derivatives. For the smooth
  functions in this lesson the mixed partials agree. So the Hessian is symmetric at every point.
- At a stationary point the gradient is zero, and the Hessian decides (Proposition 7.2.18). A
  positive definite Hessian gives a local minimum. A negative definite one gives a local maximum,
  and an indefinite one a saddle point. If it is only semidefinite, with a zero eigenvalue, the
  test is inconclusive.
- A function is *convex* when its Hessian is positive semidefinite at every point. The Hessian of
  the form `q(x) = x · (Ax)` is the constant matrix `2A`. So `q` is convex exactly when `A` is
  positive semidefinite.
- **The usual trap: a local minimum need not be the lowest value of the function.**

**Worked example.** Where does a cubic in two variables have a minimum? Austin's Activity 7.2.17
takes `f(x, y) = 2x³ - 6xy + 3y²`. Its gradient is `(6x² - 6y, -6x + 6y)`, and it vanishes where
`y = x` and `x² = x`. *Predict* the stationary points, then the sign of the Hessian's determinant
at each.

```scala mdoc:passthrough
lesson.show("f := 2*x^3 - 6*x*y + 3*y^2", "stationary(f, x, y)", "hessian(f, x, y)",
            "eigen([[12, -6], [-6, 6]])", "det([[12, -6], [-6, 6]])", "det([[0, -6], [-6, 6]])")
```

The stationary points are `(0, 0)` and `(1, 1)`, and the Hessian is `[[12x, -6], [-6, 6]]`. At
`(1, 1)` it is `[[12, -6], [-6, 6]]`. It has two positive eigenvalues and determinant `36`, so it
is positive definite, and `(1, 1)` is a local minimum. At `(0, 0)` it is `[[0, -6], [-6, 6]]`.
Its determinant, `-36`, is negative, so its eigenvalues have opposite signs, and the point is a
saddle. Leonardo's note under `stationary` gives the same two verdicts.

Is `(1, 1)` the lowest point of `f`? No: the minimum is only local. `f(1, 1) = -1`, but
`f(-3, 0) = -54`, and `f` keeps falling as `x` decreases along `y = 0`.

For a quadratic form, the question becomes global. A quadratic form is convex exactly when its
matrix is positive semidefinite, and `convex` proves or refutes it. *Predict* the two answers.
The first form is `G`'s, and the second is `B`'s.

```scala mdoc:passthrough
lesson.show("convex(4*x^2 + 4*x*y + 5*y^2, x, y)", "convex(x^2 + 4*x*y + y^2, x, y)")
```

`G` is positive definite, so its form is convex. `B` is indefinite, so its form is not.

**Your turn.**

1. *By hand, then check.* Find and classify the stationary points of
   `h(x, y) = x² + xy + y² - 3x`. Is `h` convex?
2. *With the tool.* Classify the stationary points of `g(x, y) = x⁴ + y⁴ - 4xy` from the
   eigenvalues of the Hessian at each. (Austin, Exercise 7.2.5.9(b), where the function is called
   `f`.)
3. *Explain why.* `x² + y⁴` and `x² - y⁴` are both stationary at the origin. One has a minimum
   there and the other does not. Why does the second-derivative test say nothing about either?

The link under this block opens the REPL with `h` and `g` defined:

```scala mdoc:passthrough
lesson.show("h := x^2 + x*y + y^2 - 3*x", "g := x^4 + y^4 - 4*x*y")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The only stationary point is `(2, -1)`. It is a local minimum, and since `h` is convex, `h`
takes its lowest value there. The gradient `(2x + y - 3, x + 2y)` vanishes when `x = -2y` and
`-3y = 3`. The Hessian is the constant `[[2, 1], [1, 2]]`, with eigenvalues `3` and `1`. So it is
positive definite at every point.

```scala mdoc:passthrough
lesson.show("stationary(h, x, y)", "hessian(h, x, y)", "eigen([[2, 1], [1, 2]])", "convex(h, x, y)")
```

**2.** `(1, 1)` and `(-1, -1)` are local minima, and `(0, 0)` is a saddle. The Hessian is
`[[12x², -4], [-4, 12y²]]`. At both `(1, 1)` and `(-1, -1)` it is `[[12, -4], [-4, 12]]`, with
eigenvalues `16` and `8`. At `(0, 0)` it is `[[0, -4], [-4, 0]]`, with eigenvalues `4` and `-4`.

```scala mdoc:passthrough
lesson.show("stationary(g, x, y)", "hessian(g, x, y)", "eigen([[12, -4], [-4, 12]])",
            "eigen([[0, -4], [-4, 0]])")
```

**3.** For both functions the test is inconclusive. At the origin both Hessians are
`[[2, 0], [0, 0]]`, which is positive semidefinite with a zero eigenvalue. Along the `y` axis the
second derivatives vanish, so the fourth powers decide. `y⁴` rises, which gives a minimum. `-y⁴`
falls, which gives a saddle. In both Hessians the second diagonal entry is a multiple of `y²`,
and that is zero at the origin:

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
   semidefinite, indefinite and negative definite matrices alike. So a refusal does not say which
   of the three you have.
3. At a stationary point, a positive definite Hessian gives a local minimum, a negative definite
   one a local maximum, and an indefinite one a saddle. A zero eigenvalue leaves the point
   undecided.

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

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Use paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** It is negative definite. `a₁₁ = -3 < 0` and `det = 6 - 1 = 5 > 0`, so both eigenvalues are
negative. `chol` declines it, but it accepts its negative `[[3, -1], [-1, 2]]`, which is positive
definite. That factor has square roots on its diagonal, `√3` and `√15/3`, and exact mode keeps
them as roots.

```scala mdoc:passthrough
lesson.show("eigen([[-3, 1], [1, -2]])", "chol([[-3, 1], [1, -2]])", "chol([[3, -1], [-1, 2]])")
```

**2.** Exactly for `-2 < k < 2`. The diagonal entry `1` is positive, and `det = 4 - k²` is positive
only in that range. At `k = 2` the matrix is semidefinite, since `q(2, -1) = 0`. Beyond it, the
matrix is indefinite:

```scala mdoc:passthrough
lesson.show("chol([[1, 1], [1, 4]])", "chol([[1, 2], [2, 4]])", "chol([[1, 3], [3, 4]])")
```

**3.** Yes. `CᵀC = [[2, 1], [1, 2]]`, with eigenvalues `3` and `1`. The columns of `C` are
independent, so `Cx = 0` only for `x = 0`. Then `q(x) = |Cx|²` is positive for every other `x`.

```scala mdoc:passthrough
lesson.show("C := [[1, 0], [1, 1], [0, 1]]", "transpose(C) * C", "eigen(transpose(C) * C)")
```

**4.** It is convex, but its matrix `[[1, -1], [-1, 1]]` is only semidefinite. The form is
`(x - y)²`: it is never negative, and it is zero along `(1, 1)`. Its eigenvalues are `2` and `0`.

```scala mdoc:passthrough
lesson.show("convex(x^2 - 2*x*y + y^2, x, y)", "chol([[1, -1], [-1, 1]])", "eigen([[1, -1], [-1, 1]])")
```

**5.** No. The determinant is the product of the eigenvalues. It is positive when they are all
positive, but also when an even number of them are negative. For example, `-I` of size 2 has
determinant `1` and is negative definite:

```scala mdoc:passthrough
lesson.show("det([[-1, 0], [0, -1]])", "eigen([[-1, 0], [0, -1]])")
```

</details>

## More practice

Try Austin's exercises at the end of
[section 7.2](https://understandinglinearalgebra.org/sec-quadratic-forms.html), in subsection
7.2.5: exercise 5, parts (b) and (c); exercise 6(a); exercises 7 and 8; exercise 9(a); and
exercise 10.

## Next

This lesson showed that a matrix `AᵀA` is symmetric and positive semidefinite. [LA 09A](../09a/)
builds the singular value decomposition from that matrix.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Example 7.2.3 (the matrix `B`), Activity 7.2.17, Exercise 7.2.5.4, the matrix of Exercise
7.2.5.5, Exercise 7.2.5.7(a) and Exercise 7.2.5.9(b). The definitions and results cited are
Definition 7.2.14 and Propositions 7.2.16 and 7.2.18. **Changes:** the computations are done
with Leonardo where the book uses Sage. Definiteness is also tested with the Cholesky factor, and
convexity with `convex`, which the book does not cover. Exercise 7.2.5.9(b)'s function is renamed
`g`, and the prose is this course's own. No passage of the book is reproduced. The matrix `G`, the
warm-up, the remaining exercises and the mixed practice are the course's own. The picture was made
with an image generator from the course's own prompt. Its stick-figure alternative is set in Comic
Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
