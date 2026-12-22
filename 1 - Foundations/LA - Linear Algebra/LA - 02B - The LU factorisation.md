---
title: "LA 02B - The LU factorisation"
permalink: /la/02b/
nav_order: 5
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 02B - The LU factorisation

**Goal:** record elimination as a factorisation `A = LU`, reuse it to solve `A·x = b` for new
right-hand sides, and read the factors of Leonardo's `lu`, which exchanges rows to keep the pivots
large.

**Before you start**

- **Prerequisites:** [LA 02A](../02a/), for elimination with elementary matrices, and
  [LA 01B](../01b/), for matrix products.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 5.1, Gaussian elimination revisited](https://understandinglinearalgebra.org/sec-gaussian-revisited.html),
  subsections 5.1.2 and 5.1.3.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [2.10](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/02%3A_Matrices/2.10%3A_LU_Factorization);
  Nicholson, *Linear Algebra with Applications*,
  [2.7](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/02%3A_Matrix_Algebra/2.07%3A_LU-Factorization).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the
  introduction and the recall.

**You will use:**
[`inv`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations), the inverse (LA 03A
studies it), [`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--matrix-equation)
with a vector as the unknown,
[`lu`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#decompositions--result-is-a-1n-row-use-atresult-1-k-to-index)
with the tuple assignment
[`L, U, P := lu(A)`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment), and
[`exact off`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. An eliminated augmented matrix has the rows `(1, 2, -1 | 3)`, `(0, 1, 2 | 1)` and
   `(0, 0, 0 | 0)`, in the unknowns `x`, `y`, `z`. How many solutions does the system have, and
   which variables are free?
2. Which elementary matrix subtracts four times row 1 from row 2 of a matrix with two rows?
3. Is `[[1, 0], [2, 1]]·[[1, 3], [0, 1]]` equal to `[[1, 3], [0, 1]]·[[1, 0], [2, 1]]`?

<details markdown="1">
<summary>Answers</summary>

1. Infinitely many, with `z` free. No pivot falls in the right-hand column, and the `z` column
   has no pivot.
2. `[[1, 0], [-4, 1]]`. The `-4` in position `(2, 1)` adds `-4` times row 1 to row 2.
3. No. The first product is `[[1, 3], [2, 7]]`, and the second is `[[7, 3], [2, 1]]`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

In LA 02A we eliminated each system from scratch, right-hand side included. But do the steps of
elimination depend on the right-hand side? They do not. They depend only on the coefficient
matrix `A`, and the right-hand side follows along. In engineering the same `A` often meets many
right-hand sides, because one structure carries many loads. Eliminating again for each load
repeats nearly all the work. The *LU factorisation* keeps that work: `A = LU`, with `L` lower
triangular and `U` upper triangular. Every numerical library solves linear systems this way, and
Leonardo's `lu` computes this factorisation.

Think of it as a season ticket. Eliminating `A` is the long queue at the ticket office, and you
queue only once. The ticket you get is the pair `L` and `U`. After that, each new right-hand side
goes through the gate quickly: two triangular solves, and no new elimination.

![In a station hall, a long queue stretches to a ticket window under a sign that reads ELIMINATION. A cheerful man in a hat strides past the queue through a row of turnstiles, each marked b, holding up a ticket that reads LU. The caption reads: I queued once for this matrix. Every new b gets through in two quick steps.](LA%20-%2002B%20-%20Comic.png)

<!-- Alternative picture: LA - 02B - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. In the first, elimination records itself as `A = LU`, and you do it by
hand with elementary matrices. In the second, on `lu`, row exchanges and floating point, Leonardo
computes the factors and exchanges rows to avoid small pivots.

## Elimination records itself: A = LU

**Read:** Austin,
[section 5.1](https://understandinglinearalgebra.org/sec-gaussian-revisited.html), subsection
5.1.3. Study it before going on.

**Key idea.**

- Eliminating `A` alone with row replacements `E₁, E₂, …, Eₖ` leaves an upper triangular
  `U = Eₖ⋯E₂E₁A`.
- Undoing the steps gives `A = LU`, with `L = (Eₖ⋯E₁)⁻¹`. `L` is lower triangular with `1` on
  the diagonal. Below the diagonal it holds the multipliers with their signs reversed, each in the
  position of the entry it cleared.
- Then `A·x = b` becomes two triangular systems. First solve `L·c = b` from the top down, then
  `U·x = c` from the bottom up. A new `b` costs only these two solves.
- The usual trap: this works when elimination needs no row exchanges. The order of the factors
  matters too: `A = L·U`, not `U·L`.

**Worked example.** First, switch on the two settings this course uses throughout. The first is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The second is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Can we get `L` and `U` from steps we already know? `A` is the coefficient matrix of Austin's
Example 1.2.5, and `E1`, `E2`, `E3` are the steps that eliminated it in [LA 02A](../02a/).
*Predict* `U`, then write `L` from the multipliers before you open the block. `inv` is the
inverse, the matrix that undoes a product. [LA 03A](../03a/) studies it. A definition with names
on the right echoes its formula, so the next line types the name to show the value ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("A := [[1, 2, 0], [2, 1, -3], [-3, -2, 1]]",
            "E1 := [[1, 0, 0], [-2, 1, 0], [0, 0, 1]]", "E2 := [[1, 0, 0], [0, 1, 0], [3, 0, 1]]",
            "E3 := [[1, 0, 0], [0, 1, 0], [0, 4/3, 1]]",
            "U := E3 * E2 * E1 * A", "U", "L := inv(E3 * E2 * E1)", "L", "L * U == A")
```

`U` is upper triangular, with the pivots `1`, `-3` and `-3`. `L` has `2`, `-3` and `-4/3` below
its diagonal. These are the multipliers `-2`, `3` and `4/3` of `E1`, `E2` and `E3`, with their
signs reversed, each in its own position. The last line confirms `A = LU`.

Now let's do the two triangular solves, for Example 1.2.5's right-hand side `b = (4, 11, -10)`.
*Predict* `c`: it is the right-hand column that elimination produced in LA 02A. `solve` with a
vector as the unknown answers `inv(L)·b`. That is the vector that substitution from the top would
give. `solve` also binds the answer to `c` ([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). The second
line does the same with `U`, and `unset` frees both names for the next solve
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("b := [[4], [11], [-10]]", "solve(L * c = b, c)", "solve(U * x = c, x)",
            "unset c", "unset x")
```

The first solve gives `c = (4, 3, 6)`. The second gives `x = (2, 1, -2)`, the solution of Example
1.2.5. No elimination was needed this time, because `L` and `U` already held it.

**Your turn.**

1. *By hand, then check.* Take `B = [[1, 2, 1], [-2, -3, -2], [3, 7, 4]]`. Find the elementary
   matrices that reduce `B` to an upper triangular `U`. Then write `L` from the multipliers,
   without computing an inverse, and check that `L·U = B`. (Austin, Activity 5.1.3.)
2. *With the tool.* Use the factors of exercise 1 to solve `B·x = b` for `b = (4, -7, 12)` and
   for `b = (2, -2, 7)`. Each takes two triangular solves. (Austin, Activity 5.1.3.)
3. *Explain why.* Why does `L` hold the multipliers of the `E`'s with their signs reversed?
   Compute `inv(E1)` for the worked example's `E1`, then compare
   `inv(E1) * inv(E2) * inv(E3)` with `L`.

The link under this block opens the REPL with `B` defined. The worked example's `E1`, `E2`, `E3`
and `L` are still there:

```scala mdoc:passthrough
lesson.show("B := [[1, 2, 1], [-2, -3, -2], [3, 7, 4]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `U = [[1, 2, 1], [0, 1, 0], [0, 0, 1]]` and `L = [[1, 0, 0], [-2, 1, 0], [3, 1, 1]]`. The
first step, `F1`, adds twice row 1 to row 2. `F2` subtracts three times row 1 from row 3, and
`F3` subtracts row 2 from row 3. Their multipliers are `2`, `-3` and `-1`, so `L` has `-2`, `3`
and `1` in the same positions. We use the names `LB` and `UB`, so that the worked example's `L`
and `U` stay intact:

```scala mdoc:passthrough
lesson.show("F1 := [[1, 0, 0], [2, 1, 0], [0, 0, 1]]", "F2 := [[1, 0, 0], [0, 1, 0], [-3, 0, 1]]",
            "F3 := [[1, 0, 0], [0, 1, 0], [0, -1, 1]]", "UB := F3 * F2 * F1 * B", "UB",
            "LB := [[1, 0, 0], [-2, 1, 0], [3, 1, 1]]", "LB * UB == B")
```

**2.** For `b = (4, -7, 12)` the solution is `x = (3, 1, -1)`, through `c = (4, 1, -1)`. For
`b = (2, -2, 7)` it is `x = (-1, 2, -1)`, through `c = (2, 2, -1)`. The factorisation is the
same for both, so the second right-hand side costs only its two solves:

```scala mdoc:passthrough
lesson.show("solve(LB * c = [[4], [-7], [12]], c)", "solve(UB * x = c, x)", "unset c", "unset x",
            "solve(LB * c = [[2], [-2], [7]], c)", "solve(UB * x = c, x)", "unset c", "unset x")
```

**3.** Each inverse undoes its step, so it carries the same multiplier with the opposite sign.
`E1` adds `-2` times row 1 to row 2, and `inv(E1)` adds `+2` times row 1 to row 2. So `inv(E1)`
is the identity with the sign of the multiplier reversed. Then
`L = inv(E3·E2·E1) = inv(E1)·inv(E2)·inv(E3)`. In this order, each multiplier lands in its own
position without mixing with the others:

```scala mdoc:passthrough
lesson.show("inv(E1)", "inv(E1) * inv(E2) * inv(E3) == L")
```

</details>

## lu: row exchanges and floating point

**Read:** Austin,
[section 5.1](https://understandinglinearalgebra.org/sec-gaussian-revisited.html), subsection
5.1.2, and the end of subsection 5.1.3. Study them before going on.

**Key idea.**

- `lu(A)` answers with three matrices `L`, `U` and `P` such that `P·A = L·U`. `P` is a
  *permutation matrix*: the identity with its rows exchanged. It records the row exchanges that
  `lu` made.
- *Partial pivoting:* in each column, `lu` brings up the entry of largest absolute value as the
  pivot. In exact arithmetic any nonzero pivot will do. In floating point, a tiny pivot makes huge
  multipliers, and rounding then destroys the digits the answer needs.
- With `lu`'s factors, `A·x = b` becomes `L·c = P·b`, then `U·x = c`.
- The usual trap: `lu` computes in decimals, even in exact mode. So an entry it prints as `0.0`
  may be a rounding residue rather than a zero. Decide such questions exactly: by elimination with
  exact elementary matrices, or with `rank`.

**Worked example.** What does `lu` do with a matrix we can also factor by hand? Austin's Example
5.1.4 factors one by hand. The names `A`, `b`, `L` and `U` take new values in this cycle. First,
the hand factors check exactly:

```scala mdoc:passthrough
lesson.show("A := [[2, -3, 1], [-4, 5, 0], [2, -2, 2]]", "b := [[8], [-13], [8]]",
            "[[1, 0, 0], [-2, 1, 0], [1, -1, 1]] * [[2, -3, 1], [0, -1, 2], [0, 0, 3]] == A")
```

`lu` answers with a row of three matrices, and a tuple assignment names all three at once
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)). *Predict* which row of `A` it
puts first.

```scala mdoc:passthrough
lesson.show("L, U, P := lu(A)", "P * A == L * U")
```

The factors are decimals, as the factors of `lu` always are
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). `0.0` rather than `0` is the mark
of a decimal. `==` between decimals holds within the display precision
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)), and that is why the check reads
`true`.

Why do `L` and `U` differ from the hand ones? `lu` exchanged rows 1 and 2, and `P` records the
exchange. In the first column, `-4` has the largest absolute value, so it became the first pivot.
The factorisation is of `P·A`, so the solves start from `P·b`:

```scala mdoc:passthrough
lesson.show("solve(L * c = P * b, c)", "solve(U * x = c, x)", "unset c", "unset x")
```

The solution is `x = (2, -1, 1)`, in decimals, as in Austin's example.

Why the largest pivot? Take the system `10⁻²⁰x + y = 1` and `x + y = 2`. Its solution is very
nearly `x = y = 1`. Let's eliminate with `10⁻²⁰` as the pivot. The second equation becomes
`(1 - 10²⁰)y = 2 - 10²⁰`, and back substitution gives `x = (1 - y)/10⁻²⁰`. *Predict* both in
floating point, with `exact off`:

```scala mdoc:passthrough
lesson.show("exact off", "(2 - 1e20)/(1 - 1e20)", "(1 - (2 - 1e20)/(1 - 1e20))/1e-20")
```

`y` comes out right. But `1 - y` has lost every digit that `x` needed, and `x` comes out `0`.
Exchanging the rows first, as `lu` does, makes `1` the pivot. Given the same system in floating
point, `solveSystem` gets both unknowns right:

```scala mdoc:passthrough
lesson.show("solveSystem([[1e-20*x + y = 1], [x + y = 2]], x, y)")
```

In exact arithmetic the question does not arise. Here is the exact answer for Austin's pivot
`10⁻⁴`. It shows how close to `1` both unknowns are:

```scala mdoc:passthrough
lesson.show("exact on", "solveSystem([[x/10000 + y = 1], [x + y = 2]], x, y)")
```

**Your turn.**

1. *With the tool.* Use the worked example's `L`, `U` and `P` to solve `A·x = (9, -16, 10)`,
   then check the solution exactly with a product. (Austin, Activity 5.1.5.) The link under the
   next block opens the REPL with the factors and this `b` defined.
2. *By hand, then check.* Factor `S = [[3, -1, 2], [2, -1, 1], [2, 1, 3]]` with `lu`. The last
   entry of its `U` prints as `0.0`. Is the last pivot really zero? Decide it by eliminating `S`
   exactly with elementary matrices, then confirm with `rank`. What does the answer say about
   the solutions of `S·x = b`? (Austin, Activity 5.1.5.)
3. *Explain why.* Exchange the two equations of the `10⁻²⁰` example, so that `1` is the pivot.
   Then compute `y` and `x` in floating point, as the worked example did. Why are they right now?

```scala mdoc:passthrough
lesson.show("b := [[9], [-16], [10]]", "S := [[3, -1, 2], [2, -1, 1], [2, 1, 3]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The solution is `x = (4, 0, 1)`. The solves give it in decimals. The product with the exact
`A` gives back `(9, -16, 10)` exactly:

```scala mdoc:passthrough
lesson.show("solve(L * c = P * b, c)", "solve(U * x = c, x)", "unset c", "unset x",
            "A * [[4], [0], [1]]")
```

**2.** The last pivot is exactly zero, so `S·x = b` never has exactly one solution. It has none
or infinitely many, depending on `b`. Why not trust the `0.0` that `lu` shows? At five digits it
could also be a rounding residue: a number like `10⁻¹⁶` that the display rounds to `0.0`. Exact
elimination settles it. `G1` subtracts `2/3` of row 1 from rows 2 and 3. `G2` adds five times the
new row 2 to row 3, and that leaves a row of zeros. `rank` finds two pivots for three columns:

```scala mdoc:passthrough
lesson.show("LS, US, PS := lu(S)", "US",
            "G1 := [[1, 0, 0], [-2/3, 1, 0], [-2/3, 0, 1]]", "G2 := [[1, 0, 0], [0, 1, 0], [0, 5, 1]]",
            "G2 * G1 * S", "rank(S)")
```

The third column has no pivot. So when a solution exists, a variable is free (LA 02A).

**3.** Both come out `1`. With the rows exchanged, we eliminate with the pivot `1`. The second
equation becomes `(1 - 10⁻²⁰)y = 1 - 2·10⁻²⁰`, so `y` is a ratio of two numbers close to `1`.
Then `x = 2 - y` neither subtracts a tiny number nor divides by one. The rounding error stays at
the size of the rounding itself:

```scala mdoc:passthrough
lesson.show("exact off", "(1 - 2e-20)/(1 - 1e-20)", "2 - (1 - 2e-20)/(1 - 1e-20)", "exact on")
```

</details>

## Recall

Close this page and write down, without looking:

1. what `L` and `U` are, and where the multipliers of elimination go;
2. how to solve `A·x = b` from `L`, `U` and `P`;
3. why `lu` exchanges rows, and what `P` records.

<details markdown="1">
<summary>Compare with</summary>

1. `U` is the upper triangular matrix that elimination leaves, and `L` is lower triangular with
   `1` on the diagonal. `L` holds each multiplier with its sign reversed, in the position of the
   entry it cleared, and `A = LU`.
2. Solve `L·c = P·b` from the top down, then `U·x = c` from the bottom up. Without row
   exchanges, `P` is the identity.
3. `lu` exchanges rows to make each pivot the entry of largest absolute value in its column. In
   floating point, a tiny pivot destroys the answer. `P` is the identity with the same rows
   exchanged, and `P·A = L·U`.

</details>

## Mixed practice

1. Factor `A = [[2, 1], [6, 5]]` as `LU` by hand, and use the factors to solve `A·x = (3, 13)`.
2. What can elimination do with `[[0, 1], [1, 1]]` without exchanging rows? What does `lu` do
   with it?
3. Does `2x + 4y = 6`, `x + 2y = 3` have no solution, one, or infinitely many? Give two
   solutions if there are several.
4. For the factors of exercise 1, compute `U·L`. Is it `A`?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `L = [[1, 0], [3, 1]]`, `U = [[2, 1], [0, 2]]`, and the solution is `x = (1/2, 2)`.
Subtracting three times row 1 from row 2 leaves `U`, so `L` has `3` below the diagonal.
`L·c = (3, 13)` gives `c = (3, 4)`. Then `U·x = c` gives `x₂ = 2` and `2x₁ + 2 = 3`:

```scala mdoc:passthrough
lesson.show("[[1, 0], [3, 1]] * [[2, 1], [0, 2]]", "[[2, 1], [6, 5]] * [[1/2], [2]]")
```

**2.** Elimination cannot start. The first pivot would be `0`, and no multiple of row 1 clears the
`1` below it. `lu` exchanges the two rows, and after that the matrix is already upper triangular.
So `P` is the exchange, `L` is the identity and `U` is the exchanged matrix:

```scala mdoc:passthrough
lesson.show("L, U, P := lu([[0, 1], [1, 1]])")
```

**3.** Infinitely many. The first equation is twice the second, so after elimination one row is
`0 = 0`, and `y` is free. Then `x = 3 - 2y`, so `(3, 0)` and `(1, 1)` are two solutions. The two
ranks agree, and the product checks `(1, 1)`:

```scala mdoc:passthrough
lesson.show("rank([[2, 4], [1, 2]])", "rank([[2, 4, 6], [1, 2, 3]])", "[[2, 4], [1, 2]] * [[1], [1]]")
```

**4.** No. `U·L = [[5, 1], [6, 2]]`, while `A = [[2, 1], [6, 5]]`. The order of the factors
matters (LA 01B):

```scala mdoc:passthrough
lesson.show("[[2, 1], [0, 2]] * [[1, 0], [3, 1]]")
```

</details>

## More practice

Austin's exercises at the end of
[section 5.1](https://understandinglinearalgebra.org/sec-gaussian-revisited.html) (subsection
5.1.5).

## Next

This lesson used `inv` without studying it. [LA 03A](../03a/) studies the inverse: when a square
matrix has one, how elimination finds it, and how it solves every system with that matrix at once.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Example 1.2.5, Activity 5.1.2, Activity 5.1.3, Example 5.1.4 and Activity 5.1.5. **Changes:** the
computations are done with Leonardo where the book uses Sage; the elimination of Example 1.2.5's
matrix is this course's own; the small pivot is `10⁻²⁰` against 64-bit floating point, where
the book has `10⁻⁴` against a three-digit computer; and the prose is this course's own. No
passage of the book is reproduced. The warm-up, the explain-why exercises and the mixed practice
are the course's own. The picture was made with an image generator from the course's own
prompt; its stick-figure alternative is set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
