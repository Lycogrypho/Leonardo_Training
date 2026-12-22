---
title: "LA 10 - The matrix exponential and matrix equations"
permalink: /la/10/
nav_order: 20
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 10 - The matrix exponential and matrix equations

**Goal:** after this lesson you can compute the matrix exponential `eᴬ`, use it to solve a linear
system of differential equations `y' = Ay`, and solve the matrix equations of Sylvester and
Lyapunov by turning them into ordinary linear systems, using the second one to decide stability.

**Before you start**

- **Prerequisites:** [LA 07A](../07a/) for diagonalisation, [LA 07B](../07b/) for the Jordan
  form, and [LA 08B](../08b/) for positive definite matrices. You also need the derivative of
  `eᵃᵗ`.
- **Study first:** Nicholson, *Linear Algebra with Applications*,
  [3.7, An Application to Systems of Differential Equations](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/03%3A_Determinants_and_Diagonalization/3.07%3A_An_Application_to_Systems_of_Differential_Equations).
  It solves `y' = Ay` by diagonalising `A`.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [7.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.03%3A_Applications_of_Spectral_Theory),
  subsection "The Matrix Exponential". It defines `eᴬ`, which Nicholson does not. Austin has no
  section on the matrix exponential. His
  [section 4.4, Dynamical systems](https://understandinglinearalgebra.org/sec-dynamical.html),
  treats the discrete analogue `xₖ₊₁ = Axₖ`.
- **Time:** three sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall
  and the mixed practice.

The course DE builds on this lesson for linear systems of differential equations.

**You will use:**
[`expm`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#matrix-exponential--a-single-matrix-not-a-row),
[`exp`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#mathematical-functions) and the
constant [`pi`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#built-in-constants),
[`ode`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#ordinary-differential-equations),
[`kron`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#block-matrices--a-number-counts-as-a-11-block-in-hcatvcatblkdiagkron),
and [`solve` with a matrix unknown](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--matrix-equation).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. What are the singular values of `[[2, 0], [0, -5]]`?
2. A matrix has singular values `10` and `0.01`. What is its condition number?
3. `A = PDP⁻¹` with `D = diag(-2, 1)`. Write `A⁵` with `P` and `D`. And for
   `J = [[3, 1], [0, 3]] = 3I + N`, what is `N²`?

<details markdown="1">
<summary>Answers</summary>

1. `5` and `2`. They are the absolute values of the diagonal entries, largest first (LA 09A).
2. `1000`, the largest singular value over the smallest (LA 09B).
3. `A⁵ = PD⁵P⁻¹` with `D⁵ = diag(-32, 1)`, because each inner pair `P⁻¹P` cancels (LA 07A).
   `N` is `[[0, 1], [0, 0]]`, and `N² = 0` (LA 07B).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Springs, circuits, populations and chemical reactions change continuously. Near a resting state,
many of them obey a linear system `y' = Ay`: the rate of change of the state is a matrix times the
state. For one equation `y' = ay`, the answer is `y(t) = eᵃᵗy(0)`. Can the same formula work for
a whole system? The *matrix exponential* makes it work. After that come equations whose unknown
is a matrix. One of them, Lyapunov's, tells whether every motion of `y' = Ay` dies out.

Think of a remote control with a fast-forward button. `A` is the rule that says how the state
moves right now. `e^(At)` is the button that skips ahead `t` seconds: `y(t) = e^(At)y(0)`.
Sometimes you want to know how the film ends without pressing play at all. Will the swing come to
rest? The Lyapunov equation answers that with one linear system and one definiteness test.

![In a park a child sits on a swing, and a man points a remote control at it. On a bench beside them a woman holds a notepad filled with numbers and stares in surprise. The caption reads: No need to press play: we can already tell the swing will stop.](LA%20-%2010%20-%20Comic.png)

<!-- Alternative picture: LA - 10 - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has three cycles: the matrix exponential, linear systems of differential equations, and
matrix equations.

## The matrix exponential

**Read:** Kuttler, [7.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.03%3A_Applications_of_Spectral_Theory),
subsection "The Matrix Exponential". Nicholson, the primary book here, does not define `eᴬ`.
Study it before going on.

**Key idea.**

- `eᴬ = I + A + A²/2! + A³/3! + …`. This series converges for every square matrix.
- A diagonal matrix exponentiates its diagonal. If `A = PDP⁻¹`, then `eᴬ = PeᴰP⁻¹` (LA 07A).
- A matrix `N` is *nilpotent* when `Nᵏ = 0` from some `k` on. Then the series stops:
  `eᴺ = I + N + … + Nᵏ⁻¹/(k-1)!`.
- `e^(A+B) = eᴬeᴮ` when `AB = BA`, and not in general. A Jordan block `J = λI + N` qualifies,
  because `λI` commutes with everything. So `eᴶ = e^λ·eᴺ`.
- `expm` answers in decimals even in exact mode
  ([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). It is not `A ^ n`, which is
  repeated multiplication.
- **The usual trap: `eᴬ` is not `e` raised to each entry.** For `N = [[0, 1], [0, 0]]` that would
  give `[[1, e], [1, 1]]`, while `eᴺ = [[1, 1], [0, 1]]`.

**Worked example.** First, switch on the two settings that this course uses throughout: exact
arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)) and the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start with the two easy cases: a diagonal matrix and a nilpotent one. *Predict* `eᴬ` for
`diag(1, 2)` and for the nilpotent `N = [[0, 1], [0, 0]]`:

```scala mdoc:passthrough
lesson.show("expm([[1, 0], [0, 2]])", "exp(2)", "N := [[0, 1], [0, 0]]", "N * N", "expm(N)")
```

The diagonal becomes `e` and `e²`, and `exp(2)` confirms the second. `N² = 0`, so
`eᴺ = I + N`. `expm` prints it in decimals, and its note offers the exact `[[1, 1], [0, 1]]`.

What about a matrix that is diagonalisable but not diagonal? `A = [[-5, 6], [-3, 4]]` has the
eigenvalues `-2` and `1`, with eigenvectors `(2, 1)` and `(1, 1)`. These are the columns of `P`.
*Predict* whether `PeᴰP⁻¹` and `expm(A)` agree:

```scala mdoc:passthrough
lesson.show("A := [[-5, 6], [-3, 4]]", "P := [[2, 1], [1, 1]]",
            "P * [[exp(-2), 0], [0, exp(1)]] * inv(P)", "expm(A)")
```

They agree to every printed digit. For a Jordan block the shortcut is `e^λ(I + N)`, which here is
`e²(I + N)`:

```scala mdoc:passthrough
lesson.show("J := [[2, 1], [0, 2]]", "expm(J)", "exp(2) * [[1, 1], [0, 1]]")
```

The entries agree. Why is there a `0.0` in the first answer and a `0` in the second? The `0.0`
only marks an entry computed in floating point, and the `0` an exact one
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).

What if the two matrices do not commute? Then the product rule fails. *Predict* whether `N` and
`F = [[0, 0], [1, 0]]` commute, and compare `e^(N+F)` with `eᴺeᶠ`:

```scala mdoc:passthrough
lesson.show("F := [[0, 0], [1, 0]]", "N * F == F * N", "expm(N + F)", "expm(N) * expm(F)")
```

`e^(N+F)` has `cosh 1 ≈ 1.54308` on its diagonal and `sinh 1 ≈ 1.1752` off it. But
`eᴺeᶠ = [[2, 1], [1, 1]]`. They differ in the first digit, so this is not an effect of rounding.

**Your turn.**

1. *By hand, then check.* Compute `eᴶ` for the `3 × 3` Jordan block
   `J3 = [[-1, 1, 0], [0, -1, 1], [0, 0, -1]]`.
2. *With the tool.* `B = [[1, 2], [2, 1]]` has the eigenvalues `3` and `-1`, with eigenvectors
   `(1, 1)` and `(1, -1)`. Compute `eᴮ` as `PeᴰP⁻¹`, and compare it with `expm(B)`.
3. *Explain why.* Why is `eᴬ` invertible for every square `A`, with inverse `e⁻ᴬ`? Check it
   on `B`.

The link under this block opens the REPL with `J3` and `B` defined:

```scala mdoc:passthrough
lesson.show("J3 := [[-1, 1, 0], [0, -1, 1], [0, 0, -1]]", "B := [[1, 2], [2, 1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `eᴶ = e⁻¹·[[1, 1, 1/2], [0, 1, 1], [0, 0, 1]]`. Write `J3 = -I + N` with
`N = [[0, 1, 0], [0, 0, 1], [0, 0, 0]]`. Then `N²` has a single `1` in the corner, and `N³ = 0`.
So `eᴺ = I + N + N²/2`:

```scala mdoc:passthrough
lesson.show("expm(J3)", "exp(-1) * [[1, 1, 1/2], [0, 1, 1], [0, 0, 1]]",
            "expm(J3) == exp(-1) * [[1, 1, 1/2], [0, 1, 1], [0, 0, 1]]")
```

**2.** Both give `(1/2)·[[e³ + e⁻¹, e³ - e⁻¹], [e³ - e⁻¹, e³ + e⁻¹]]`, about
`[[10.22671, 9.85883], [9.85883, 10.22671]]`. `P2` holds the given eigenvectors as columns:

```scala mdoc:passthrough
lesson.show("P2 := [[1, 1], [1, -1]]", "P2 * [[exp(3), 0], [0, exp(-1)]] * inv(P2)", "expm(B)",
            "expm(B) == P2 * [[exp(3), 0], [0, exp(-1)]] * inv(P2)")
```

**3.** `A` and `-A` commute, so `eᴬe⁻ᴬ = e^(A-A) = e⁰ = I`. The check holds within the display
precision ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)):

```scala mdoc:passthrough
lesson.show("expm(B) * expm(-B) == eye(2)")
```

</details>

## Linear systems of differential equations

**Read:** Nicholson,
[3.7](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/03%3A_Determinants_and_Diagonalization/3.07%3A_An_Application_to_Systems_of_Differential_Equations).
Study it before going on.

**Key idea.**

- **`y' = Ay` with `y(0) = y₀` has exactly one solution, `y(t) = e^(At)y₀`.** The reason is that
  the derivative of `e^(At)` is `Ae^(At)`.
- If `A = PDP⁻¹`, this is Nicholson's Theorem 3.7.2:
  `y(t) = c₁e^(λ₁t)x₁ + … + cₙe^(λₙt)xₙ`, with the eigenvectors `xᵢ` and `c = P⁻¹y₀`.
- Each eigenvalue gives a mode `e^(λt)`. A negative real part decays, a positive one grows, and an
  imaginary part oscillates. Every solution tends to `0` exactly when every eigenvalue has a
  negative real part. `A` is then called *stable*.
- A second-order equation becomes a system. For example, `x'' = -x` is `y' = Ay` for
  `y = (x, x')`.
- `ode(A*y, y, t, 0, y0, T)` gives `y(T)`. For a constant `A` and a column `y0`, it computes the
  same `e^(AT)y₀`. So agreeing with `expm` checks nothing. Check against a closed form instead.

**Worked example.** Where is a swinging spring after a quarter period? The oscillator `x'' = -x` is
the system with `R = [[0, 1], [-1, 0]]`. Starting from `x = 1`, `x' = 0`, the solution is
`x = cos t`, `x' = -sin t`. *Predict* the state after a quarter period, `t = π/2`:

```scala mdoc:passthrough
lesson.show("R := [[0, 1], [-1, 0]]", "ode(R * y, y, t, 0, [[1], [0]], pi/2)")
```

`ode` gives `(0, -1)`, in decimals. Can we check it with `expm`? Not really: `ode` is the
shorthand for `e^(Rt)y₀`, and it ran that same exponential. So the independent check is the closed
form, here at `t = 1`:

```scala mdoc:passthrough
lesson.show("expm(R) * [[1], [0]]", "[[cos(1)], [-sin(1)]]", "expm(R) * [[1], [0]] == [[cos(1)], [-sin(1)]]")
```

**Your turn.**

1. *By hand, then check.* Solve `y' = Gy` with `G = [[-2, 1], [1, -2]]` and `y(0) = (1, 0)` from
   the eigenvectors of `G`. Then evaluate at `t = 1`.
2. *With the tool.* The damped oscillator `x'' + 2x' + 2x = 0` starts at `x = 1`, `x' = 0`. Write
   it as a system and find its eigenvalues. Then compute the state at `t = 5` with `expm` and with
   `ode`. Check against the closed form `x = e⁻ᵗ(cos t + sin t)`, `x' = -2e⁻ᵗ sin t`.
3. *Explain why.* The solutions of `y' = Gy` die out, but those of `y' = Ry` never do. Why? Check
   that `|y(10)| = |y(0)|` for `R`.

The link under this block opens the REPL with `G` and the matrix `D2` of exercise 2 defined:

```scala mdoc:passthrough
lesson.show("G := [[-2, 1], [1, -2]]", "D2 := [[0, 1], [-2, -2]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `y(t) = (1/2)e⁻ᵗ(1, 1) + (1/2)e⁻³ᵗ(1, -1)`, which is about `(0.20883, 0.15905)` at `t = 1`.
`G` has the eigenvalue `-1` with eigenvector `(1, 1)`, and `-3` with `(1, -1)`. The starting point
splits as `(1, 0) = (1/2)(1, 1) + (1/2)(1, -1)`. The last line types the closed form:

```scala mdoc:passthrough
lesson.show("eigen(G)", "expm(G) * [[1], [0]]", "[[(exp(-1) + exp(-3))/2], [(exp(-1) - exp(-3))/2]]")
```

**2.** The state at `t = 5` is about `(-0.0045, 0.0129)`, so the oscillation is dying out. With
`y = (x, x')`, the equation `x'' = -2x - 2x'` gives `D2 = [[0, 1], [-2, -2]]`. Its eigenvalues
are `-1 ± i`. The real part `-1` decays, and the imaginary part oscillates. The three routes
agree:

```scala mdoc:passthrough
lesson.show("eigen(D2)", "expm(5 * D2) * [[1], [0]]", "ode(D2 * y, y, t, 0, [[1], [0]], 5)",
            "[[exp(-5)*(cos(5) + sin(5))], [-2*exp(-5)*sin(5)]]")
```

**3.** `G` has the eigenvalues `-1` and `-3`, both negative, so `G` is stable. `R` has `±i`, with
real part `0`. So `e^(Rt)` is a rotation, which keeps lengths, and the oscillator swings forever:

```scala mdoc:passthrough
lesson.show("eigen(R)", "norm(expm(10 * R) * [[1], [0]])")
```

</details>

## Matrix equations

**Read:** none of the base texts treats matrix equations. The key idea below is self-contained.
It needs only linear systems and definiteness (LA 08B).

**Key idea.**

- A *Sylvester equation* `AX + XB = C` is linear in the unknown matrix `X`. Stack the columns of
  `X` into one vector `vec(X)`. Then `vec(AX + XB) = (I ⊗ A + Bᵀ ⊗ I)·vec(X)`, and the equation
  becomes an ordinary system `K·vec(X) = vec(C)`. Here `⊗` is the *Kronecker product*:
  `kron(A, B)` is the block matrix with blocks `aᵢⱼB`.
- `K` is invertible exactly when no eigenvalue of `A` plus an eigenvalue of `B` gives `0`. The
  solution is then unique.
- The *Lyapunov equation* `AX + XAᵀ = -Q` is the case `B = Aᵀ`. Take a positive definite `Q`,
  such as `I`. **Then `A` is stable exactly when the solution `X` is positive definite.** So one
  linear system and one definiteness test decide stability.
- `solve(A * X + X * B = C, X)` does the stacking, and it answers exactly for exact data. It also
  binds its answer to `X` ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). So
  `unset X` comes before the next equation.
- The usual trap: `AX + XB` is not `(A + B)X`. Matrix products do not commute, and that is why
  the Kronecker matrix is needed.

**Worked example.** Let's start where the equation falls apart into separate pieces. When `A2` and
`B2` are diagonal, each equation involves one entry of `X` only. *Predict* `X`:

```scala mdoc:passthrough
lesson.show("A2 := [[1, 0], [0, 2]]", "B2 := [[3, 0], [0, 4]]", "C2 := [[4, 5], [6, 6]]",
            "solve(A2 * X + X * B2 = C2, X)", "kron(eye(2), A2) + kron(transpose(B2), eye(2))")
```

The Kronecker matrix is diagonal here. So each entry is `Cᵢⱼ/(aᵢ + bⱼ)`, where `aᵢ` and `bⱼ` are
the diagonal entries of `A2` and `B2`. For instance, `6/(2 + 3) = 6/5`. The same answer comes
from the ordinary system. There, `vec(C2) = (4, 6, 5, 6)` holds the columns of `C2` stacked. The
echo of `K2` shows its formula and then its value
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("K2 := kron(eye(2), A2) + kron(transpose(B2), eye(2))", "inv(K2) * [[4], [6], [5], [6]]")
```

Read the four entries two by two: they are the columns of the `X` that `solve` found.

Now let's use a Lyapunov equation to decide stability, for `L = [[-1, 1], [0, -2]]`. *Predict*
whether its solution is positive definite:

```scala mdoc:passthrough
lesson.show("unset X", "L := [[-1, 1], [0, -2]]", "eigen(L)",
            "solve(L * X + X * transpose(L) = -eye(2), X)", "eigen(X)")
```

`L` is stable, with the eigenvalues `-2` and `-1`. The exact solution has two positive
eigenvalues, so it is positive definite, as the criterion requires.

**Your turn.**

1. *By hand, then check.* Solve `AX + XB = C` for `A = [[2, 0], [0, 3]]`, `B = [[1, 1], [0, 1]]`
   and `C = [[3, 5], [4, 9]]`, one column of `X` at a time.
2. *With the tool.* Decide whether `A4 = [[0, 1], [-2, -3]]` is stable with a Lyapunov equation
   and a definiteness test. Then confirm with its eigenvalues.
3. *Explain why.* For `A = [[1, 0], [0, -2]]` the Lyapunov solution with `Q = I` has a negative
   diagonal entry. What does that say about `A`, and why?

The link under this block opens the REPL with the matrices of exercises 1 and 2 defined:

```scala mdoc:passthrough
lesson.show("A3 := [[2, 0], [0, 3]]", "B3 := [[1, 1], [0, 1]]", "C3 := [[3, 5], [4, 9]]",
            "A4 := [[0, 1], [-2, -3]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `X = [[1, 4/3], [1, 2]]`. The first column of `B` is `(1, 0)`. So the first column of `XB`
is the first column `x₁` of `X`, and `(A + I)x₁ = (3, 4)` gives `x₁ = (1, 1)`. The second column
of `XB` is `x₁ + x₂`. So `(A + I)x₂ = (5, 9) - x₁ = (4, 8)`, which gives `x₂ = (4/3, 2)`.

```scala mdoc:passthrough
lesson.show("unset X", "solve(A3 * X + X * B3 = C3, X)")
```

**2.** `A4` is stable. The solution `X = [[1, -1/2], [-1/2, 1/2]]` has two positive eigenvalues,
`(3 ± √5)/4`, so it is positive definite. The eigenvalues of `A4`, `-1` and `-2`, confirm it.

```scala mdoc:passthrough
lesson.show("unset X", "solve(A4 * X + X * transpose(A4) = -eye(2), X)", "eigen(X)", "eigen(A4)")
```

**3.** `A` is not stable. The solution is `X = diag(-1/2, 1/4)`, and `e₁ᵀXe₁ = -1/2 < 0`. So `X`
is not positive definite, and by the criterion `A` cannot be stable. Indeed, its eigenvalue `1`
gives the growing mode `eᵗ`.

```scala mdoc:passthrough
lesson.show("unset X", "solve([[1, 0], [0, -2]] * X + X * transpose([[1, 0], [0, -2]]) = -eye(2), X)")
```

</details>

## Recall

Close this page and write down, without looking:

1. the definition of `eᴬ` and two ways to compute it;
2. when `e^(A+B) = eᴬeᴮ`;
3. the solution of `y' = Ay`, and when every solution dies out;
4. how a Sylvester equation becomes an ordinary linear system;
5. the Lyapunov test for stability.

<details markdown="1">
<summary>Compare with</summary>

1. `eᴬ = I + A + A²/2! + …`. Through a diagonalisation, `eᴬ = PeᴰP⁻¹`. For a Jordan block
   `λI + N`, it is `e^λ` times the finite series of `N`.
2. When `A` and `B` commute. In general, only then.
3. `y(t) = e^(At)y(0)`. Every solution tends to `0` exactly when every eigenvalue of `A` has a
   negative real part.
4. Stack the columns of `X`: `(I ⊗ A + Bᵀ ⊗ I)·vec(X) = vec(C)`.
5. Solve `AX + XAᵀ = -I`. `A` is stable exactly when the solution is positive definite.

</details>

## Mixed practice

1. Check that `det(eᴮ) = e^(trace B)` for `B = [[1, 2], [2, 1]]`, and say why it holds for any
   diagonalisable matrix.
2. Solve `y' = Ay` for `A = [[-5, 6], [-3, 4]]` from `y(0) = (1, 1)`. Why is the answer so
   simple? (LA 07A.)
3. What are the eigenvalues of `eᴮ` for `B = [[1, 2], [2, 1]]`? (LA 06A.)
4. Which matrices `X` commute with `[[1, 1], [0, 1]]`? Write `AX - XA = 0` entry by entry, and
   check one answer. Why is there no single solution here?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Use paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** Both are `e² ≈ 7.38906`, since `trace B = 2`. The eigenvalues of `eᴮ` are `e^λᵢ`. The
determinant is their product, `e^(λ₁ + λ₂) = e^(trace B)`.

```scala mdoc:passthrough
lesson.show("det(expm([[1, 2], [2, 1]]))", "exp(trace([[1, 2], [2, 1]]))")
```

**2.** `y(t) = eᵗ(1, 1)`, which is about `(2.71828, 2.71828)` at `t = 1`. `(1, 1)` is an
eigenvector of `A` with eigenvalue `1`. So the solution stays on its line and only grows by `eᵗ`:

```scala mdoc:passthrough
lesson.show("expm([[-5, 6], [-3, 4]]) * [[1], [1]]")
```

**3.** `e³ ≈ 20.08554` and `e⁻¹ ≈ 0.36788`. `eᴮ = PeᴰP⁻¹` has the same eigenvectors as `B`, and
the eigenvalues `e^λ`.

```scala mdoc:passthrough
lesson.show("eigen(expm([[1, 2], [2, 1]]))")
```

**4.** Exactly the matrices `[[a, b], [0, a]]`, for any `a` and `b`. Take `X = [[p, q], [r, s]]`.
Then `AX - XA = [[r, s - p], [0, -r]]`, so `r = 0` and `s = p`. Written as `AX + X(-A) = 0`, this
is a Sylvester equation. Its Kronecker matrix is singular, because the eigenvalue `1` of `A` plus
the eigenvalue `-1` of `-A` gives `0`. So there is a whole family of solutions, not one. Here is
a check on one member:

```scala mdoc:passthrough
lesson.show("Z := [[2, 5], [0, 2]]", "[[1, 1], [0, 1]] * Z == Z * [[1, 1], [0, 1]]")
```

</details>

## More practice

Try Nicholson's
[3.7 exercises](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/03%3A_Determinants_and_Diagonalization/3.07%3A_An_Application_to_Systems_of_Differential_Equations/3.7E%3A_An_Application_to_Systems_of_Differential_Equations_Exercises).
Check Nicholson's Example 3.7.2 with `expm`. Then try Kuttler's exercises 51 to 53 of
[7.E](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.E%3A_Exercises),
which ask for `e^(At)`.

## Next

This is the last lesson of LA. It gave you `e^(At)` as the solution of `y' = Ay`, and the course
DE takes up linear systems of differential equations from here.

## Sources and licence

The matrix `A = [[-5, 6], [-3, 4]]` of the first cycle and of mixed practice 2 is the one of
Austin, *Understanding Linear Algebra* (CC BY 4.0,
[understandinglinearalgebra.org](https://understandinglinearalgebra.org/)), Example 4.3.7.
**Changes:** here it is exponentiated, which the book does not do. The other examples and the
exercises are this course's own. Nicholson, *Linear Algebra with Applications*
(CC BY-NC-SA), section 3.7, and Kuttler, *A First Course in Linear Algebra* (CC BY 4.0),
section 7.3, are cited as readings, and no passage of either is reproduced. The picture was
made with an image generator from the course's own prompt. Its stick-figure alternative is set in
Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
