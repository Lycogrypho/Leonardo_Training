---
title: "LA 07 - Diagonalisation and the Jordan form"
permalink: /la/07/
nav_order: 7
---

# LA 07 - Diagonalisation and the Jordan form

**Goal:** write a matrix as `PDP⁻¹` when it has a basis of eigenvectors, use that to compute its
powers and the long-run behaviour of a Markov chain, and build the Jordan form when it has not.

**Reading.** Austin, *Understanding Linear Algebra*, sections 4.3 to 4.5; Kuttler, *A First
Course in Linear Algebra*, chapter 7; Nicholson, *Linear Algebra with Applications*, chapters 3
and 11.  For the Jordan form, Hefferon, *Linear Algebra*, chapter 5, and Axler, *Linear Algebra
Done Right*, chapter 8.  The books derive the theory; this lesson computes it.

**You will use:** `eig`, `eigen`, `jordan`, `inv`, `det`, `rank`, `size`, `eye`, `zeros`, `hcat`
and `^`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## Diagonalisation

If `A` has a basis of eigenvectors, put them as the columns of `P` and their eigenvalues on the
diagonal of `D`: then `AP = PD`, and since `P` is invertible, `A = PDP⁻¹` (Austin, Proposition
4.3.4).  Such an `A` is **diagonalisable** (Definition 4.3.6).  Austin's Example 4.3.7:

```scala mdoc:passthrough
lesson.show("exact on", "A := [[-5, 6], [-3, 4]]", "expand det(A - lambda*eye(2))",
            "P := [[2, 1], [1, 1]]", "D := [[-2, 0], [0, 1]]",
            "A * P == P * D", "P * D * inv(P) == A")
```

The characteristic polynomial is `(λ + 2)(λ - 1)`; the columns of `P` are eigenvectors for `-2`
and `1`, in the order of the diagonal of `D`.  `eig` finds the same decomposition numerically, its
eigenvectors scaled to length 1 and listed in another order:

```scala mdoc:passthrough
lesson.show("V, E := eig(A)", "A * V == V * E")
```

## When there are not enough eigenvectors

A matrix is diagonalisable exactly when it has a basis of eigenvectors (Proposition 4.3.9).
Austin's Example 4.3.8 has a single eigenvalue whose eigenspace is a line:

```scala mdoc:passthrough
lesson.show("B := [[0, 4], [-1, 4]]", "expand det(B - lambda*eye(2))",
            "size(B, 2) - rank(B - 2*eye(2))", "eig(B)")
```

The eigenvalue `2` has multiplicity 2 and an eigenspace of dimension 1, so there is no `P`, and
`eig` stays unevaluated rather than return two copies of one eigenvector.

## Powers

If `A = PDP⁻¹` then `Aᵏ = PDᵏP⁻¹`, and a power of a diagonal matrix is the powers of its
diagonal (Proposition 4.3.13).  Austin's Example 4.3.10 has eigenvalues `2` and `-2`, so its tenth
power is `2¹⁰` times the identity:

```scala mdoc:passthrough
lesson.show("M := [[6, -4], [8, -6]]", "Q := [[1, 1], [1, 2]]", "M * Q == Q * [[2, 0], [0, -2]]",
            "Q * [[2^10, 0], [0, (-2)^10]] * inv(Q)", "M^10")
```

`M^10` multiplies in floating point, which is why it prints decimals; the diagonalised form stays
exact.

## Markov chains

A **stochastic** matrix has non-negative columns that each add up to 1, and its powers move a
distribution forward one step at a time (Austin, Definition 4.5.2).  Every stochastic matrix has
the eigenvalue 1; a **steady-state** vector `q` is an eigenvector for it, `Aq = q`.  Austin's
Example 4.3.14 follows 1000 rental cars between two locations:

```scala mdoc:passthrough
lesson.show("T := [[0.8, 0.6], [0.2, 0.4]]", "eigen(T)", "T * [[3], [1]] == [[3], [1]]",
            "T^30 * [[1000], [0]]")
```

The eigenvector `(3, 1)` for the eigenvalue 1 shares the 1000 cars as 750 and 250, and the
other eigenvalue, `0.2`, makes every other component die away: after 30 steps the chain has
reached the steady state.  When some power of `A` has only positive entries, this always
happens, whatever the start (the Perron–Frobenius theorem, Austin's Theorem 4.5.9).  Activity
4.5.3's three parties have the steady state `(0.2, 0.4, 0.4)`, although two of their eigenvalues
are complex:

```scala mdoc:passthrough
lesson.show("S := [[0.6, 0, 0.2], [0.4, 0.6, 0.2], [0, 0.4, 0.6]]", "eigen(S)",
            "S * [[0.2], [0.4], [0.4]] == [[0.2], [0.4], [0.4]]")
```

## Complex eigenvalues: rotation and scaling

A real `2 × 2` matrix with the complex eigenvalues `a ± bi` is not diagonalisable over the reals,
but it is **similar** to `C = [[a, -b], [b, a]]`, which rotates and scales (Proposition 4.3.17).
Austin's Activity 4.3.16:

```scala mdoc:passthrough
lesson.show("R := [[-2, 2], [-5, 4]]", "eigen(R)", "P2 := [[1, 1], [2, 1]]", "C := [[1, -1], [1, 1]]",
            "P2 * C * inv(P2) == R", "det(C)")
```

`C` rotates by `π/4` and scales by `√2`, the modulus of `1 + i`, whose square `det(C)` is.

## The Jordan form

A matrix with too few eigenvectors is still similar to an almost diagonal one, its **Jordan
form**: the eigenvalues on the diagonal, and a `1` above the diagonal for each missing
eigenvector.  For `B` above, the missing direction is a **generalised eigenvector** `v2` with
`(B - 2I)v2 = v1`, where `v1` is the eigenvector.  The first row of that system reads
`-2a + 4b = 2`, so `b = 0` gives `v2 = (-1, 0)`:

```scala mdoc:passthrough
lesson.show("v1 := [[2], [1]]", "(B - 2*eye(2)) * v1 == zeros(2, 1)", "v2 := [[-1], [0]]",
            "(B - 2*eye(2)) * v2 == v1", "PJ := hcat(v1, v2)", "J := [[2, 1], [0, 2]]",
            "PJ * J * inv(PJ) == B")
```

`B = PJP⁻¹` with `J = [[2, 1], [0, 2]]`, a single **Jordan block**.  Its powers carry a term the
diagonal case has not, `Jᵏ = [[2ᵏ, k·2ᵏ⁻¹], [0, 2ᵏ]]`:

```scala mdoc:passthrough
lesson.show("J^5")
```

That `k·2ᵏ⁻¹` is why a repeated eigenvalue without enough eigenvectors makes a system grow faster
than its eigenvalue alone suggests.  `jordan` computes the same form exactly, for any exact matrix
whose eigenvalues are rational, with the eigenvalues ascending and the `1`s above the diagonal:

```scala mdoc:passthrough
lesson.show("P3, J3 := jordan(B)", "P3 * J3 * inv(P3) == B")
```

Its `P` differs from ours: the generalised eigenvector is any solution of `(B - 2I)v2 = v1`, so
many `P` give the same `J`.  In floating point the Jordan form is not computable — a repeated
eigenvalue comes out of the computation split by a tiny amount — so for a decimal matrix `jordan`
answers only when it is diagonalisable.

## Exercises

1. Diagonalise `[[-2, -2], [-2, 1]]`.  (Austin, Exercise 4.3.6.1(a).)
2. `[[3, -4], [2, -1]]` has complex eigenvalues.  Find `C = [[a, -b], [b, a]]` and `P` with
   `A = PCP⁻¹`.  (Exercises 4.3.6.2(c) and 4.3.6.8.)
3. Is `[[1, 0, 0], [2, -2, 0], [0, 1, 4]]` diagonalisable?  (Exercise 4.3.6.1(d).)
4. Find the steady state of the stochastic matrix `[[0.7, 0.6], [0.3, 0.4]]`.  (Exercise
   4.5.6.1.)
5. Find the Jordan form of `[[4, 2], [0, 4]]`.  (Exercise 4.3.6.5(b).)

<details markdown="1">
<summary>Solutions</summary>

**1.**

```scala mdoc:passthrough
lesson.show("A := [[-2, -2], [-2, 1]]", "expand det(A - lambda*eye(2))",
            "A * [[1], [-2]] == 2*[[1], [-2]]", "A * [[2], [1]] == -3*[[2], [1]]",
            "P := [[1, 2], [-2, 1]]", "P * [[2, 0], [0, -3]] * inv(P) == A")
```

**2.**

```scala mdoc:passthrough
lesson.show("A := [[3, -4], [2, -1]]", "eigen(A)", "P := [[2, 0], [1, 1]]", "C := [[1, -2], [2, 1]]",
            "P * C * inv(P) == A")
```

**3.**

```scala mdoc:passthrough
lesson.show("A := [[1, 0, 0], [2, -2, 0], [0, 1, 4]]", "eigen(A)", "V, E := eig(A)", "A * V == V * E")
```

**4.**

```scala mdoc:passthrough
lesson.show("T := [[0.7, 0.6], [0.3, 0.4]]", "q := [[2/3], [1/3]]", "T * q == q")
```

**5.**

```scala mdoc:passthrough
lesson.show("A := [[4, 2], [0, 4]]", "size(A, 2) - rank(A - 4*eye(2))", "v1 := [[1], [0]]",
            "v2 := [[0], [1/2]]", "(A - 4*eye(2)) * v2 == v1", "P := hcat(v1, v2)",
            "P * [[4, 1], [0, 4]] * inv(P) == A", "jordan(A)")
```

</details>

## Sources and licence

The worked examples and exercises take their numbers from Austin, *Understanding Linear Algebra*
(CC BY 4.0): Examples 4.3.7, 4.3.8, 4.3.10 and 4.3.14, Activities 4.3.16 and 4.5.3, Exercises
4.3.6.1, 4.3.6.2, 4.3.6.5, 4.3.6.8 and 4.5.6.1, Definitions 4.3.6 and 4.5.2, Propositions 4.3.4,
4.3.9, 4.3.13 and 4.3.17, and Theorem 4.5.9.  The Jordan form section is this course's own.
**Changes:** the examples are computed with Leonardo where the book uses Sage, and the prose is
this course's own; no passage of the book is reproduced.

*Checked against the next Leonardo release: `size`, exact `solveSystem`, the comparison of exact
matrices, `eig`'s refusal of a defective matrix and the exact `jordan` arrive with it.*
