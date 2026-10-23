# LA - Linear Algebra: preliminary syllabus

*Preliminary, 2026-10-17; base texts and lesson map settled 2026-10-19. Lesson 01 drafted 2026-10-20, lessons 02-04 2026-10-21, 05-08 2026-10-22, 09-10 2026-10-23: all ten drafted, awaiting review.*

## Purpose

Matrices as the language of linear problems, with every hand computation checkable: exactly,
through rational arithmetic, or numerically, through the decompositions.

## Prerequisites

None among the courses. Elimination on small systems is assumed; OpenStax *Precalculus 2e*,
chapter 9, is the refresher.

## Base texts

Three open textbooks, each lesson reading from whichever serves it best (settled 2026-10-19):

- Austin, *Understanding Linear Algebra* (CC BY 4.0): computational throughout, with Sage cells
  where these lessons use Leonardo; applications such as Markov chains, image compression and
  principal components.
- Kuttler, *A First Course in Linear Algebra* (Lyryx, CC BY 4.0): the traditional treatment.
- Nicholson, *Linear Algebra with Applications* (Lyryx, CC BY-NC-SA): applications, the vector
  geometry of dot and cross products, and the Jordan form (Ch 11).

Cited as readings only, since their licences do not allow adapting them into these pages:
Hefferon, *Linear Algebra* (GFDL or CC BY-SA), and Axler, *Linear Algebra Done Right* (CC BY-NC
4.0), both for the Jordan form.

Further partial readings, from the 2026-10-17 survey:

- MIT's *Math, Numerics, and Programming* (CC BY-NC-SA 4.0), Ch 16-17 and 25-26, for lessons 01,
  02 and 05; it has no eigenvalues, SVD or Jordan form.
- Dahleh, Dahleh and Verghese, *Dynamic Systems and Control* (CC BY-NC-SA 4.0), Ch 1-5: a
  graduate review of projection, least squares, the SVD and conditioning, for lessons 05 and 09.
- Scharf, *A First Course in Electrical and Computer Engineering* (CC BY 3.0), Ch 4-5: linear
  systems and homogeneous transforms in an engineering setting.
- OpenStax *Precalculus 2e*, Ch 9, and *Calculus* volume 3, Ch 2: the refresher and the geometric
  vectors.

## Lessons

| # | Lesson | Reading (Austin / Kuttler / Nicholson) | Computed with Leonardo |
|---|---|---|---|
| 01 | Vectors and matrices | 2.1-2.2, 6.1 / Ch 2, 4 / Ch 2, 4 | matrix literals, `transpose`, products, `eye`, `zeros`, `ones`, `dot`, `cross` |
| 02 | Linear systems and elimination | Ch 1, 5.1 / Ch 1 / Ch 1, 2 | `solveSystem`, elimination as products of elementary matrices in exact arithmetic, `hcat`, `inv`, `lu` with partial pivoting, `rank` to count pivots |
| 03 | Determinants and inverses | 3.1, 3.4 / Ch 2, 3 / Ch 2, 3 | `det`, `inv`, exact rational results, determinants by elimination and by cofactor expansion, the values of a parameter that make a matrix singular |
| 04 | Subspaces, rank and null space | 2.3-2.4, 3.2, 3.5 / Ch 4 / Ch 5 | `rank`, column dependencies checked as matrix equations, the null space by `solveSystem` on the pivot unknowns, `nullspace`, `orth`, `size`, rank plus nullity as `rank(A) + size(nullspace(A), 2) == size(A, 2)` |
| 05 | Orthogonality and least squares | Ch 6 / Ch 4 / Ch 5, 8 | `dot`, `norm`, `qr`, `regress`, `cond`; projections kept exact from an orthogonal basis; why the normal equations square the condition number |
| 06 | Eigenvalues and eigenvectors | 4.1-4.2, 5.2 / Ch 7 / Ch 3 | the characteristic equation with `det` and `solve`, `eigen`, `eig`, complex eigenvalues of real matrices, `trace` and `det` against the eigenvalues, the power method |
| 07 | Diagonalisation and the Jordan form | 4.3-4.5 / Ch 7 / Ch 3, 11 | `A = PDP⁻¹` checked exactly, `eig` and its refusal of a defective matrix, powers through `D^k`, Markov chains and steady states, the rotation-scaling form of a complex pair, the Jordan form built from a generalised eigenvector and checked against the exact `jordan` |
| 08 | Symmetric matrices and definiteness | 7.1-7.2 / Ch 7 / Ch 8 | orthogonal diagonalisation `QDQᵀ`, quadratic forms with `dot` and their extremes on unit vectors, `chol` (refused unless positive definite), eigenvalue signs, the second-derivative test with `stationary` and `hessian`, `convex` on a quadratic form |
| 09 | The singular value decomposition | 7.3-7.5 / Ch 7 / Ch 8 | singular values from the Gram matrix, `svd` (reduced and `full`), rank and the four subspaces, least squares and `pinv`, the best low-rank approximation with `norm`, `cond` |
| 10 | The matrix exponential and matrix equations | - / - / Ch 3 | `expm` and `e^A = P e^D P⁻¹`, the Jordan-block and non-commuting cases, `y' = Ay` by `expm` and by `ode`, exact `solve` for Sylvester and Lyapunov equations, `kron`; **DE** refers here for linear systems |

Kuttler and Nicholson are mapped by chapter until their sections are read from the books.

## Outside the course

- Abstract vector spaces beyond matrices, and proofs: the textbook carries them.
- Row-reduced echelon form as a command: elimination is shown through `lu` and exact
  arithmetic instead.

## Open questions

None: the base texts and lesson 10's place were settled on 2026-10-19. `dot`, `cross`, `trace`
and `norm`, which lessons 01, 05, 06 and 09 need, were added to Leonardo on 2026-10-20, and
`size`, which lesson 04 uses, on 2026-10-21; they reach readers with its next release.
