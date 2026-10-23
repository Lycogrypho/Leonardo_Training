---
title: "LA 02 - Linear systems and elimination"
permalink: /la/02/
nav_order: 2
---

# LA 02 - Linear systems and elimination

**Goal:** solve a linear system by elimination, read from the eliminated system whether it has
one solution, infinitely many or none, and record elimination as a factorisation `A = LU`.

**Reading.** Austin, *Understanding Linear Algebra*, sections 1.1-1.4 and 5.1; Kuttler, *A First
Course in Linear Algebra*, chapter 1; Nicholson, *Linear Algebra with Applications*, chapters 1
and 2 (the LU factorisation).  The books derive the theory; this lesson computes it.

**You will use:** `solveSystem`, `solve`, `hcat`, matrix products, `inv`, `lu` and `rank`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.scala.leonardo.docs.Lesson
val lesson = Lesson()
```

## A system and its solution

As in lesson 01, exact arithmetic is on from the first line.  `solveSystem` takes the equations
as a column and the unknowns after them (Austin, Example 1.2.5):

```scala mdoc:passthrough
lesson.show("exact on",
            "solveSystem([[x + 2*y = 4], [2*x + y - 3*z = 11], [-3*x - 2*y + z = -10]], x, y, z)")
```

The same system is one matrix equation `A*x = b`, with the coefficients in `A` and the right-hand
sides in `b`; the solution is the vector that `A` sends to `b`:

```scala mdoc:passthrough
lesson.show("A := [[1, 2, 0], [2, 1, -3], [-3, -2, 1]]", "b := [[4], [11], [-10]]",
            "A * [[2], [1], [-2]] == b")
```

## Elimination as matrix multiplication

Elimination works on the **augmented matrix** `[A | b]`, whose rows are the equations.  Adding a
multiple of one row to another changes the equations but not their solutions, and it is itself a
product: the identity matrix with that multiple written into it, multiplying from the left.
`hcat` puts `b` beside `A`:

```scala mdoc:passthrough
lesson.show("M := hcat(A, b)", "M",
            "E1 := [[1, 0, 0], [-2, 1, 0], [0, 0, 1]]", "E1 * M",
            "E2 := [[1, 0, 0], [0, 1, 0], [3, 0, 1]]", "E2 * E1 * M",
            "E3 := [[1, 0, 0], [0, 1, 0], [0, 4/3, 1]]", "E3 * E2 * E1 * M")
```

`E1` subtracts twice row 1 from row 2, `E2` adds three times row 1 to row 3, and `E3` adds `4/3`
of row 2 to row 3.  The first nonzero entry of each row is its **pivot**, and every entry below a
pivot is now zero: the system is triangular.  **Back substitution** solves it from the bottom
up.  `solve` binds each answer, so every line uses the ones before it:

```scala mdoc:passthrough
lesson.show("solve(-3*z = 6, z)", "solve(-3*y - 3*z = 3, y)", "solve(x + 2*y = 4, x)",
            "unset x", "unset y", "unset z")
```

## Elimination records itself: A = LU

The three steps applied to `A` alone leave an upper triangular `U`.  Undoing them is the inverse
of their product, which is lower triangular with the multipliers in it, signs reversed: that is
`L`, and `A = LU`.

```scala mdoc:passthrough
lesson.show("U := E3 * E2 * E1 * A", "U", "L := inv(E3 * E2 * E1)", "L", "L * U == A")
```

Once `A = LU` is known, `A*x = b` is two triangular systems: `L*c = b` by substitution from the
top, then `U*x = c` from the bottom.  A second right-hand side reuses `L` and `U` without
eliminating again.

## One solution, infinitely many, or none

Austin's Activity 1.2.6 has two systems with the same coefficients and right-hand sides that
differ only in the last entry.  `solveSystem` leaves the call unevaluated whenever there is not
exactly one solution, as it does for the first:

```scala mdoc:passthrough
lesson.show("solveSystem([[-x - 2*y + 2*z = -1], [2*x + 4*y - z = 5], [x + 2*y = 3]], x, y, z)")
```

Elimination tells the two cases apart.  The same two steps reduce both augmented matrices:

```scala mdoc:passthrough
lesson.show("A := [[-1, -2, 2], [2, 4, -1], [1, 2, 0]]",
            "M := hcat(A, [[-1], [5], [3]])", "N := hcat(A, [[-1], [5], [2]])",
            "E1 := [[1, 0, 0], [2, 1, 0], [1, 0, 1]]", "E2 := [[1, 0, 0], [0, 1, 0], [0, -2/3, 1]]",
            "E2 * E1 * M", "E2 * E1 * N")
```

The last row of the second reads `0 = -1`: no `x`, `y` and `z` satisfy it, so that system has
**no solution**.  The last row of the first reads `0 = 0`, which every vector satisfies, and the
two equations left have no pivot in the `y` column.  `y` is a **free variable**: any value of it
gives a solution, and the pivot variables `x` and `z` follow from it.  `solveSystem` on the two
remaining equations, for the pivot variables, gives every solution at once:

```scala mdoc:passthrough
lesson.show("solveSystem([[-x + 2*z = -1 + 2*y], [3*z = 3]], x, z)",
            "A * [[3], [0], [1]] == [[-1], [5], [3]]", "A * [[1], [1], [1]] == [[-1], [5], [3]]")
```

So `x = 3 - 2y` and `z = 1`, for every `y`: **infinitely many** solutions, a line of them.  The
rule behind both cases (Austin, Propositions 1.4.5 and 1.4.6 and Principle 1.4.8): a system has
no solution exactly when a pivot falls in the right-hand column, and a solution that exists is
unique exactly when every column of `A` has a pivot.

The number of pivots is the **rank**, which lesson 04 studies.  Counting them here: `A` has two,
the consistent augmented matrix still two, the inconsistent one three, the extra pivot being the
one in the right-hand column.

```scala mdoc:passthrough
lesson.show("rank(A)", "rank(M)", "rank(N)")
```

## lu: elimination in floating point

`lu(A)` computes the factorisation numerically, so it answers in decimals even in exact mode.  By
hand, Austin's Example 5.1.4 gives these factors:

```scala mdoc:passthrough
lesson.show("A := [[2, -3, 1], [-4, 5, 0], [2, -2, 2]]", "b := [[8], [-13], [8]]",
            "[[1, 0, 0], [-2, 1, 0], [1, -1, 1]] * [[2, -3, 1], [0, -1, 2], [0, 0, 3]] == A")
```

`lu` returns three matrices, which a tuple assignment names at once:

```scala mdoc:passthrough
lesson.show("L, U, P := lu(A)", "P * A == L * U")
```

Its `L` and `U` differ from the hand ones because `lu` first exchanged rows 1 and 2, which the
**permutation matrix** `P` records: it chose `-4`, the entry of largest size in the first
column, as the first pivot.  The factorisation is of `P*A`, so the two triangular solves start
from `P*b`:

```scala mdoc:passthrough
lesson.show("solve(L * c = P * b, c)", "solve(U * w = c, w)", "unset c", "unset w")
```

The `unset` lines matter: a bound `c` would be substituted into the next `solve` for `c`, which
would then have no unknown left to solve for.

## Why the largest pivot

In exact arithmetic any nonzero pivot will do.  In floating point a tiny pivot is a disaster
(Austin, Activity 5.1.2, there with a three-digit computer).  Take `10^-20 x + y = 1` and
`x + y = 2`, whose solution is very nearly `x = y = 1`, and eliminate with `10^-20` as the pivot:
the second equation becomes `(1 - 10^20) y = 2 - 10^20`, and back substitution gives
`x = (1 - y)/10^-20`.

```scala mdoc:passthrough
lesson.show("exact off", "(2 - 1e20)/(1 - 1e20)", "(1 - (2 - 1e20)/(1 - 1e20))/1e-20")
```

`y` is right, but `1 - y` lost every digit `x` needed, and `x` comes out `0`.  Exchanging the rows
first, as `lu` does, makes `1` the pivot and the answer correct.  `solveSystem` pivots the same
way:

```scala mdoc:passthrough
lesson.show("solveSystem([[1e-20*x + y = 1], [x + y = 2]], x, y)")
```

In exact arithmetic the question does not arise, and the exact answer shows how close to `1` both
unknowns are, here for Austin's `10^-4`:

```scala mdoc:passthrough
lesson.show("exact on", "solveSystem([[x/10000 + y = 1], [x + y = 2]], x, y)")
```

## Exercises

1. Solve `x + y + 2z = 1`, `2x - y - 2z = 2`, `-x + y + z = 0`.  (Austin, Activity 1.2.6.)
2. Solve `x + 2y - z = 1`, `3x + 2y + 2z = 7`, `-x + 4z = -3`, and check the answer as a
   matrix product.  (Activity 1.2.7.)
3. For `A = [[1, 2, 1], [-2, -3, -2], [3, 7, 4]]`, find elementary matrices that reduce `A` to an
   upper triangular `U`, and the `L` with `A = LU`.  Use them to solve `A*x = b` for
   `b = (4, -7, 12)` and for `b = (2, -2, 7)`.  (Activity 5.1.3.)
4. Describe every solution of `x + 2z = -1`, `y + z = 2`, and check two of them.  (Example
   1.2.11.)
5. Show with `lu` that `B = [[3, -1, 2], [2, -1, 1], [2, 1, 3]]` has a zero pivot, so that
   `B*x = b` cannot have exactly one solution for any `b`.  (Activity 5.1.5.)

<details markdown="1">
<summary>Solutions</summary>

**1.** One solution:

```scala mdoc:passthrough
lesson.show("solveSystem([[x + y + 2*z = 1], [2*x - y - 2*z = 2], [-x + y + z = 0]], x, y, z)")
```

**2.** One solution, which `A` sends to `b`:

```scala mdoc:passthrough
lesson.show("solveSystem([[x + 2*y - z = 1], [3*x + 2*y + 2*z = 7], [-x + 4*z = -3]], x, y, z)",
            "[[1, 2, -1], [3, 2, 2], [-1, 0, 4]] * [[3], [-1], [0]]")
```

**3.** Add twice row 1 to row 2, subtract three times row 1 from row 3, then subtract row 2 from
row 3.  `L` holds the multipliers with their signs reversed:

```scala mdoc:passthrough
lesson.show("A := [[1, 2, 1], [-2, -3, -2], [3, 7, 4]]",
            "E1 := [[1, 0, 0], [2, 1, 0], [0, 0, 1]]", "E2 := [[1, 0, 0], [0, 1, 0], [-3, 0, 1]]",
            "E3 := [[1, 0, 0], [0, 1, 0], [0, -1, 1]]",
            "U := E3 * E2 * E1 * A", "U", "L := inv(E3 * E2 * E1)", "L", "L * U == A",
            "solve(L * c = [[4], [-7], [12]], c)", "solve(U * w = c, w)", "unset c", "unset w",
            "solve(L * c = [[2], [-2], [7]], c)", "solve(U * w = c, w)", "unset c", "unset w")
```

**4.** `z` is free, and the pivot variables follow from it:

```scala mdoc:passthrough
lesson.show("solveSystem([[x = -1 - 2*z], [y = 2 - z]], x, y)",
            "[[1, 0, 2], [0, 1, 1]] * [[-5], [0], [2]]", "[[1, 0, 2], [0, 1, 1]] * [[-1], [2], [0]]")
```

**5.** The last pivot of `U` is `0`, so the third column has no pivot and a solution, when one
exists, is never unique:

```scala mdoc:passthrough
lesson.show("L, U, P := lu([[3, -1, 2], [2, -1, 1], [2, 1, 3]])", "U")
```

</details>

## Sources and licence

The worked examples and exercises take their numbers from Austin, *Understanding Linear Algebra*
(CC BY 4.0): Example 1.2.5, Activities 1.2.6 and 1.2.7, Example 1.2.11, Propositions 1.4.5 and
1.4.6, Principle 1.4.8, Activity 5.1.2, Activity 5.1.3, Example 5.1.4 and Activity 5.1.5.
**Changes:** the examples are computed with Leonardo where the book uses Sage, the row operations
of the first example are this course's own, the small pivot is `10^-20` against a 64-bit
computer where the book has `10^-4` against a three-digit one, and the prose is this course's
own; no passage of the book is reproduced.

*Checked against the next Leonardo release: exact `solveSystem` arrives with it.*
