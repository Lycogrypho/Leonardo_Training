---
title: "LA 10 - The matrix exponential and matrix equations"
permalink: /la/10/
nav_order: 10
---

# LA 10 - The matrix exponential and matrix equations

**Goal:** compute the matrix exponential `e^A`, use it to solve a linear system of differential
equations, and solve the linear matrix equations of control theory — Sylvester's and Lyapunov's —
by turning them into ordinary linear systems.

**Reading.** Nicholson, *Linear Algebra with Applications*, chapter 3 (linear systems of
differential equations).  This lesson's examples are its own.  The course **DE** refers here for
linear systems.

**You will use:** `expm`, `exp`, `inv`, `ode`, `solve`, `kron` and `transpose`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## The matrix exponential

The exponential series `eˣ = 1 + x + x²/2! + …` makes sense for a square matrix:
`e^A = I + A + A²/2! + A³/3! + …`.  For a diagonal matrix it exponentiates the diagonal, and for a
**nilpotent** one, whose powers vanish from some point on, the series stops:

```scala mdoc:passthrough
lesson.show("exact on", "expm([[1, 0], [0, 2]])", "exp(2)", "N := [[0, 1], [0, 0]]", "N * N", "expm(N)")
```

`N² = 0`, so `e^N = I + N`.  `expm` computes the series by **scaling and squaring**, in floating
point, which is why its answers are decimals.

## Through diagonalisation and the Jordan form

If `A = PDP⁻¹` then `Aᵏ = PDᵏP⁻¹` term by term, so `e^A = P e^D P⁻¹` (lesson 07).  The matrix of
lesson 07 has eigenvalues `-2` and `1`:

```scala mdoc:passthrough
lesson.show("A := [[-5, 6], [-3, 4]]", "P := [[2, 1], [1, 1]]",
            "P * [[exp(-2), 0], [0, exp(1)]] * inv(P)", "expm(A)")
```

For a Jordan block `J = λI + N` the two parts commute, so `e^J = e^λ · e^N = e^λ(I + N)`:

```scala mdoc:passthrough
lesson.show("J := [[2, 1], [0, 2]]", "expm(J)", "exp(2) * [[1, 1], [0, 1]]")
```

The rule `e^(A+B) = e^A e^B` needs `A` and `B` to commute.  Without it, it fails:

```scala mdoc:passthrough
lesson.show("E := [[0, 1], [0, 0]]", "F := [[0, 0], [1, 0]]", "E * F == F * E",
            "expm(E + F) == expm(E) * expm(F)")
```

## Linear systems of differential equations

The system `y' = Ay` with `y(0) = y₀` has the solution `y(t) = e^(At) y₀`, because the derivative of
the series `e^(At)` is `A e^(At)`.  The oscillator `x'' = -x` is the system `y = (x, x')` with
`A = [[0, 1], [-1, 0]]`; starting from `x = 1, x' = 0`, after a quarter period `x` is `0` and `x'`
is `-1`:

```scala mdoc:passthrough
lesson.show("R := [[0, 1], [-1, 0]]", "expm(R * pi/2) * [[1], [0]]",
            "ode(R * y, y, t, 0, [[1], [0]], pi/2)")
```

`ode` solves the same system: with a column as the initial value it uses the matrix exponential.

## Matrix equations

A **Sylvester equation** `AX + XB = C` is linear in the unknown matrix `X`.  Stacking the columns of
`X` into one vector, `vec(AX + XB) = (I ⊗ A + Bᵀ ⊗ I) vec(X)`, an ordinary system with a
**Kronecker product** for its matrix.  `solve` takes the equation as written:

```scala mdoc:passthrough
lesson.show("A2 := [[1, 0], [0, 2]]", "B2 := [[3, 0], [0, 4]]", "C2 := [[4, 5], [6, 6]]",
            "solve(A2 * X + X * B2 = C2, X)", "kron(eye(2), A2) + kron(transpose(B2), eye(2))")
```

The Kronecker matrix is diagonal here, so each entry is `Cᵢⱼ/(aᵢ + bⱼ)`.  The answer is exact, and
`solve` binds it to `X`, which is why `X` is unset before the next equation.

The **Lyapunov equation** `AX + XAᵀ = -Q` decides stability: for a stable `A` (eigenvalues with
negative real parts) and a positive definite `Q`, its solution is positive definite.

```scala mdoc:passthrough
lesson.show("unset X", "L := [[-1, 1], [0, -2]]", "eigen(L)",
            "solve(L * X + X * transpose(L) = -eye(2), X)", "eigen(X)")
```

`L` is stable, its eigenvalues `-2` and `-1`, and the solution has two positive eigenvalues.

## Exercises

1. Compute `e^A` for `A = [[1, 1], [0, 1]]` and compare with `e·[[1, 1], [0, 1]]`.
2. Solve `y' = [[-2, 1], [1, -2]] y` with `y(0) = (1, 0)` at `t = 1`, by `expm` and by `ode`.
3. Solve `AX + XB = C` for `A = [[2, 0], [0, 3]]`, `B = [[1, 1], [0, 1]]` and `C = [[3, 5], [4, 9]]`.
4. Solve the Lyapunov equation `AX + XAᵀ = -I` for `A = [[-2, 0], [0, -3]]`.

<details markdown="1">
<summary>Solutions</summary>

**1.**

```scala mdoc:passthrough
lesson.show("expm([[1, 1], [0, 1]])", "exp(1) * [[1, 1], [0, 1]]")
```

**2.**

```scala mdoc:passthrough
lesson.show("G := [[-2, 1], [1, -2]]", "eigen(G)", "expm(G) * [[1], [0]]",
            "ode(G * y, y, t, 0, [[1], [0]], 1)")
```

**3.**

```scala mdoc:passthrough
lesson.show("unset X", "solve([[2, 0], [0, 3]] * X + X * [[1, 1], [0, 1]] = [[3, 5], [4, 9]], X)")
```

**4.**

```scala mdoc:passthrough
lesson.show("unset X", "solve([[-2, 0], [0, -3]] * X + X * transpose([[-2, 0], [0, -3]]) = -eye(2), X)")
```

</details>

## Sources and licence

The examples and exercises are this course's own; Nicholson's chapter 3 is cited as a reading only.

*Checked against the next Leonardo release.*
