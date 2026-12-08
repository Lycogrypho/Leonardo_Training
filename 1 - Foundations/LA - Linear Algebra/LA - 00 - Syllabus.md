---
title: "LA - Linear Algebra"
permalink: /la/
parent: "Foundations"
nav_order: 1
has_children: true
---
# LA - Linear Algebra: preliminary syllabus

## Purpose

Matrices as the language of linear problems, with every hand computation checkable: exactly,
through rational arithmetic, or numerically, through the decompositions.

## Prerequisites

None among the courses. Elimination on small systems is assumed; OpenStax *Precalculus 2e*,
chapter 9, is the refresher.

## Base texts

Three open textbooks. Austin is the primary book wherever it covers a lesson. Kuttler and
Nicholson offer alternative presentations, and Nicholson covers what Austin lacks: the Jordan
form and the matrix exponential.

- Austin, [*Understanding Linear Algebra*](https://understandinglinearalgebra.org/) (CC BY 4.0;
  the lessons cite the numbering of this, the author's own edition): computational throughout, with Sage cells
  where these lessons use Leonardo; applications such as Markov chains, image compression and
  principal components.
- Kuttler, *A First Course in Linear Algebra* (Lyryx, CC BY 4.0): the traditional treatment.
- Nicholson, *Linear Algebra with Applications* (Lyryx, CC BY-NC-SA): applications, the vector
  geometry of dot and cross products, and the Jordan form (Ch 11).

Cited as readings only, since their licences do not allow adapting them into these pages:
Hefferon, *Linear Algebra* (GFDL or CC BY-SA), and Axler, *Linear Algebra Done Right* (CC BY-NC
4.0), both for the Jordan form.

Further partial readings:

- MIT's *Math, Numerics, and Programming* (CC BY-NC-SA 4.0), Ch 16-17 and 25-26, for lessons
  01A to 02B and 05A to 05B; it has no eigenvalues, SVD or Jordan form.
- Dahleh, Dahleh and Verghese, *Dynamic Systems and Control* (CC BY-NC-SA 4.0), Ch 1-5: a
  graduate review of projection, least squares, the SVD and conditioning, for lessons 05A, 05B,
  09A and 09B.
- Scharf, *A First Course in Electrical and Computer Engineering* (CC BY 3.0), Ch 4-5: linear
  systems and homogeneous transforms in an engineering setting.
- OpenStax *Precalculus 2e*, Ch 9, and *Calculus* volume 3, Ch 2: the refresher and the geometric
  vectors.

## Lessons

Each lesson takes about an hour. A topic too long for one hour is split into parts, numbered
01A, 01B and so on.

| # | Lesson | Reading (Austin / Kuttler / Nicholson) | Computed with Leonardo |
|---|---|---|---|
| 01A | Vectors and linear combinations | [2.1](https://understandinglinearalgebra.org/sec-vectors-lin-combs.html)-[2.2](https://understandinglinearalgebra.org/sec-matrices-lin-combs.html) / 2.2, 4.1-4.3 / 2.2 | matrix literals, `:=`, `solveSystem`, `submatrix`, `zeros` and `eye`, `==` |
| 01B | Matrix products and the transpose | [2.2](https://understandinglinearalgebra.org/sec-matrices-lin-combs.html), [6.2](https://understandinglinearalgebra.org/sec-transpose.html) / 2.2-2.5 / 2.1, 2.3 | products of matrices, `transpose`, where the habits from numbers fail (`AB ≠ BA`) |
| 01C | The dot and cross products | [6.1](https://understandinglinearalgebra.org/sec-dot-product.html) / 4.4, 4.7, 4.9 / 4.2, 4.3 | `dot`, `norm`, `cross`, angles with `acos`, `solve` for one unknown |
| 02A | Linear systems and elimination | [1.1](https://understandinglinearalgebra.org/sec-expect.html)-[1.2](https://understandinglinearalgebra.org/sec-finding-solutions.html), [1.4](https://understandinglinearalgebra.org/sec-pivots.html) / 1.2, 1.3, 2.8 / 1.1, 1.2, 2.5 | elimination as products of elementary matrices in exact arithmetic, `hcat`, `rank` to count pivots |
| 02B | The LU factorisation | [5.1](https://understandinglinearalgebra.org/sec-gaussian-revisited.html) / 2.10 / 2.7 | `lu` with partial pivoting, `L, U, P := lu(A)`, `solve` with a vector unknown |
| 03A | The inverse of a matrix | [3.1](https://understandinglinearalgebra.org/sec-matrix-inverse.html) / 2.6, 2.7 / 2.4 | `inv`, the inverse by elimination beside the identity, exact rational results |
| 03B | Determinants | [3.4](https://understandinglinearalgebra.org/sec-determinants.html) / 3.1-3.3 / 3.1, 3.2 | `det` by elimination and by cofactor expansion, `blkdiag`, the values of a parameter that make a matrix singular |
| 04A | Span and linear independence | [2.3](https://understandinglinearalgebra.org/sec-span.html)-[2.4](https://understandinglinearalgebra.org/sec-linear-dep.html) / 4.10 / 5.1, 5.2 | `rank` and `hcat`, column dependencies checked as matrix equations |
| 04B | Column space, null space and rank | [3.5](https://understandinglinearalgebra.org/sec-subspaces.html) / 4.10 / 5.1, 5.4 | the null space by `solveSystem` on the pivot variables, `nullspace`, `orth`, `size`, rank plus nullity as `rank(A) + size(nullspace(A), 2) == size(A, 2)` |
| 05A | Orthogonal complements and projections | [6.2](https://understandinglinearalgebra.org/sec-transpose.html)-[6.3](https://understandinglinearalgebra.org/sec-orthogonal-bases.html) / 4.11 / 5.3, 8.1 | `transpose` and `dot`, projections kept exact from an orthogonal basis |
| 05B | Gram-Schmidt and least squares | [6.4](https://understandinglinearalgebra.org/sec-gram-schmidt.html)-[6.5](https://understandinglinearalgebra.org/sec-least-squares.html) / 4.11 / 5.6, 8.1, 8.4 | `qr`, `regress`, `cond`; why the normal equations square the condition number |
| 06A | Eigenvalues and eigenspaces | [4.1](https://understandinglinearalgebra.org/sec-eigen-intro.html)-[4.2](https://understandinglinearalgebra.org/sec-eigen-find.html) / 7.1 / 3.3 | the characteristic equation with `det` and `solve`, `eigen`, `eig` |
| 06B | Complex eigenvalues, the trace and the power method | [4.2](https://understandinglinearalgebra.org/sec-eigen-find.html), [5.2](https://understandinglinearalgebra.org/sec-power-method.html) / 7.1 / 3.3, 8.5 | complex eigenvalues of real matrices, `trace` and `det` against the eigenvalues, the power method with `A ^ n` |
| 07A | Diagonalisation and powers | [4.3](https://understandinglinearalgebra.org/sec-eigen-diag.html), [4.5](https://understandinglinearalgebra.org/sec-stochastic.html) / 7.2, 7.3 / 2.9, 3.4 | `A = PDP⁻¹` checked exactly, powers through `D^k`, Markov chains and steady states |
| 07B | Rotation-scaling and the Jordan form | [4.3](https://understandinglinearalgebra.org/sec-eigen-diag.html) / - / 11.1, 11.2 | the rotation-scaling form of a complex pair, `eig` and its refusal of a defective matrix, the Jordan form built from a generalised eigenvector and checked against the exact `jordan` |
| 08A | Symmetric matrices and quadratic forms | [7.1](https://understandinglinearalgebra.org/sec-symmetric-matrices.html)-[7.2](https://understandinglinearalgebra.org/sec-quadratic-forms.html) / 7.4 / 8.2, 8.10 | orthogonal diagonalisation `QDQᵀ`, quadratic forms with `dot` and their extremes on unit vectors |
| 08B | Definiteness and the second-derivative test | [7.2](https://understandinglinearalgebra.org/sec-quadratic-forms.html) / 7.4 / 8.3 | eigenvalue signs, `chol` (refused unless positive definite), the second-derivative test with `stationary` and `hessian`, `convex` on a quadratic form |
| 09A | Singular values and the four subspaces | [7.4](https://understandinglinearalgebra.org/sec-svd-intro.html) / 7.4 / 8.6 | singular values from the Gram matrix, `svd` (the economy form, and `full`), rank and the four subspaces |
| 09B | Least squares, low rank and conditioning | [7.5](https://understandinglinearalgebra.org/sec-svd-uses.html) / - / 8.6 | least squares and `pinv`, the best low-rank approximation with `norm`, `cond` |
| 10 | The matrix exponential and matrix equations | - / 7.3 / 3.7 | `expm` and `e^A = P e^D P⁻¹`, the Jordan-block and non-commuting cases, `y' = Ay` by `expm` and by `ode`, exact `solve` for Sylvester and Lyapunov equations, `kron`; **DE** refers here for linear systems |

Kuttler and Nicholson are cited by section number here; each lesson links the sections it uses.

## Outside the course

- Abstract vector spaces beyond matrices, and proofs: the textbook carries them.
- Row-reduced echelon form as a command: elimination is shown through `lu` and exact
  arithmetic instead.

## Open questions

None.
