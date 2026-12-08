---
title: "LA 02A - Linear systems and elimination"
permalink: /la/02a/
nav_order: 4
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 02A - Linear systems and elimination

**Goal:** solve a linear system by elimination, written as products of elementary matrices, and
read from the eliminated system whether it has one solution, infinitely many or none.

**Before you start**

- **Prerequisites:** [LA 01A](../01a/), for a system as one matrix equation `A·x = b`, and
  [LA 01B](../01b/), for matrix products and why the order of the factors matters.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 1.1, What can we expect](https://understandinglinearalgebra.org/sec-expect.html),
  [section 1.2, Finding solutions to linear systems](https://understandinglinearalgebra.org/sec-finding-solutions.html),
  and
  [section 1.4, Pivots and their influence on solution spaces](https://understandinglinearalgebra.org/sec-pivots.html).
  Section 1.3 introduces Sage, which these lessons replace with Leonardo.
- **Alternatives:** Kuttler, *A First Course in Linear Algebra*,
  [1.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/01%3A_Systems_of_Equations/1.02%3A_Elementary_Operations),
  [1.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/01%3A_Systems_of_Equations/1.03%3A_Gaussian_Elimination)
  and
  [2.8](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/02%3A_Matrices/2.08%3A_Elementary_Matrices);
  Nicholson, *Linear Algebra with Applications*,
  [1.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/01%3A_Systems_of_Linear_Equations/1.01%3A_Solutions_and_Elementary_Operations),
  [1.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/01%3A_Systems_of_Linear_Equations/1.02%3A_Gaussian_Elimination)
  and
  [2.5](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/02%3A_Matrix_Algebra/2.05%3A_Elementary_Matrices).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the
  introduction and the recall.

**You will use:**
[`hcat`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#block-matrices--a-number-counts-as-a-11-block-in-hcatvcatblkdiagkron)
to put a column beside a matrix,
[`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation) for one
equation in one unknown,
[`unset`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands),
[`rank`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#singular-values), and, from
LA 01A,
[`solveSystem`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solvesystem--linear-systems).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Compute `E·A` for `E = [[1, 0], [-3, 1]]` and `A = [[1, 2], [3, 4]]`. Which row of `A`
   changed, and how?
2. Is `(3, 0, 1)` a solution of `x + 2y - z = 2`? Write the left-hand side as a dot product.
3. Write the system `2x - y = 1`, `x + 3y = 11` as `A·x = b`, and check that `(2, 3)` solves it.

<details markdown="1">
<summary>Answers</summary>

1. `E·A = [[1, 2], [0, -2]]`. The first row is unchanged, and the second became row 2 minus three
   times row 1: `(3, 4) - 3·(1, 2) = (0, -2)`.
2. Yes: the left-hand side is the dot product of `(1, 2, -1)` with `(x, y, z)`, and
   `(1, 2, -1)·(3, 0, 1) = 3 + 0 - 1 = 2`.
3. `A = [[2, -1], [1, 3]]` and `b = (1, 11)`; `A·(2, 3) = (4 - 3, 2 + 9) = (1, 11)`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Every question of LA 01A, whether `b` is a combination of given vectors and with which weights,
came down to solving a linear system. This lesson gives the one method that solves them all,
**elimination**, and shows that it does more than produce an answer: it also says whether there
is exactly one answer, infinitely many, or none. Elimination is what `solveSystem` does for you,
and it returns in nearly every later lesson: the inverse, the rank, the null space and the
factorisations are all elimination seen from another side.

Think of elimination as a detective cross-examining witnesses. Each equation is a witness's
statement about the unknowns. Adding a multiple of one statement to another gives a statement
that is true whenever both were, and the step can be undone, so the facts do not change: only how
directly they are told. The detective keeps combining until each statement names fewer unknowns.
Three endings are possible. Every unknown is pinned down: one solution. A statement collapses to
`0 = 0`: that witness only repeated the others, and some unknown stays free. A statement
collapses to `0 = -1`: the stories contradict each other, and there is no solution.

![A detective in a deerstalker hat, with a pipe and a magnifying glass, studies a blackboard that reads x + 2 = 5, then 0 = 0, then 0 = -1, the last circled in red. Below it three witnesses in flat caps sit on a bench and eye each other; one points at his neighbour. The caption reads: Gentlemen, after the third elimination your stories add up to 0 = -1. There is no solution.](LA%20-%2002A%20-%20Comic.png)

<!-- Alternative picture: LA - 02A - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles: **elimination as matrix multiplication**, which solves a system, then
**one solution, infinitely many, or none**, which reads the eliminated system.

## Elimination as matrix multiplication

**Read:** Austin,
[section 1.2](https://understandinglinearalgebra.org/sec-finding-solutions.html), subsections
1.2.1 and 1.2.2, and the pictures of
[section 1.1](https://understandinglinearalgebra.org/sec-expect.html). Study them before going
on.

**Key idea.**

- Three operations on the equations keep the set of solutions: exchanging two equations,
  multiplying one by a nonzero number, and adding a multiple of one equation to another (a
  **row replacement**). Each can be undone by an operation of the same kind.
- The **augmented matrix** `[A | b]` holds one equation per row: its coefficients, then its
  right-hand side.
- Each operation is a product `E·[A | b]`, where the **elementary matrix** `E` is the identity
  with the operation done to it. A number `c` in position `(i, j)` of the identity, `i ≠ j`, adds
  `c` times row `j` to row `i`.
- Elimination clears the entries below each **pivot**, column by column. The result is
  triangular, and **back substitution** solves it from the last equation up.
- The usual trap: `E` multiplies from the left. On the right, `[A | b]·E` would combine columns,
  not equations ([LA 01B](../01b/): the order of the factors matters).

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and the stacked matrix
display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Austin's Example 1.2.5 is a system of three equations in three unknowns. `solveSystem` takes the
equations as a column and the unknowns after them, as in LA 01A:

```scala mdoc:passthrough
lesson.show("solveSystem([[x + 2*y = 4], [2*x + y - 3*z = 11], [-3*x - 2*y + z = -10]], x, y, z)")
```

The same system is the matrix equation `A·x = b`, with the coefficients in `A` and the right-hand
sides in `b`. The solution is the vector that `A` sends to `b`:

```scala mdoc:passthrough
lesson.show("A := [[1, 2, 0], [2, 1, -3], [-3, -2, 1]]", "b := [[4], [11], [-10]]",
            "A * [[2], [1], [-2]] == b")
```

Now the elimination that `solveSystem` hides. `hcat(A, b)` puts `b` beside `A`, which gives the
augmented matrix. A definition with names on the right stores the formula and echoes it, so the
next line types the name to show the value
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). `E1` has `-2` in position
`(2, 1)`: *predict* `E1 * M` before you open the block, then predict each later product.

```scala mdoc:passthrough
lesson.show("M := hcat(A, b)", "M",
            "E1 := [[1, 0, 0], [-2, 1, 0], [0, 0, 1]]", "E1 * M",
            "E2 := [[1, 0, 0], [0, 1, 0], [3, 0, 1]]", "E2 * E1 * M",
            "E3 := [[1, 0, 0], [0, 1, 0], [0, 4/3, 1]]", "E3 * E2 * E1 * M")
```

`E1` subtracts twice row 1 from row 2, `E2` adds three times row 1 to row 3, and `E3` adds `4/3`
of row 2 to row 3. The pivots are `1`, `-3` and `-3`, the first nonzero entry of each row, and
every entry below a pivot is now zero. The last row reads `-3z = 6`: *predict* `z`, then `y` and
`x`. `solve` binds each answer to its name
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)), so every line uses the values
found before it, and `unset` removes the bindings at the end
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), so that `x`, `y` and `z` are free
again for the next systems.

```scala mdoc:passthrough
lesson.show("solve(-3*z = 6, z)", "solve(-3*y - 3*z = 3, y)", "solve(x + 2*y = 4, x)",
            "unset x", "unset y", "unset z")
```

Back substitution finds `z = -2`, `y = 1` and `x = 2`, the answer `solveSystem` gave.

**Your turn.**

1. *By hand, then check.* Solve `x + y + 2z = 1`, `2x - y - 2z = 2`, `-x + y + z = 0` by
   elimination and back substitution, then check with `solveSystem`. (Austin, Activity 1.2.6,
   item 1.)
2. *With the tool.* Reduce the augmented matrix of `x + 2y - z = 1`, `3x + 2y + 2z = 7`,
   `-x + 4z = -3` to triangular form with elementary matrices of your choice, solve by back
   substitution with `solve`, and check the solution with a product. (Austin, Activity 1.2.7,
   item 1.) The link under the next block opens the REPL with the augmented matrix defined as
   `M2`.
3. *Explain why.* Which matrix undoes the worked example's `E1`? Why does it matter for the
   solutions that every row replacement can be undone?

```scala mdoc:passthrough
lesson.show("M2 := [[1, 2, -1, 1], [3, 2, 2, 7], [-1, 0, 4, -3]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The solution is `x = 1`, `y = 2`, `z = -1`. Subtract twice row 1 from row 2 and add row 1
to row 3: the rows become `(0, -3, -6 | 0)` and `(0, 2, 3 | 1)`. Add `2/3` of the new row 2 to
row 3: it becomes `(0, 0, -1 | 1)`, so `z = -1`, then `-3y + 6 = 0` gives `y = 2`, and
`x + 2 - 2 = 1` gives `x = 1`.

```scala mdoc:passthrough
lesson.show("solveSystem([[x + y + 2*z = 1], [2*x - y - 2*z = 2], [-x + y + z = 0]], x, y, z)")
```

**2.** The solution is `x = 3`, `y = -1`, `z = 0`. One choice of steps: `F1` subtracts three
times row 1 from row 2, `F2` adds row 1 to row 3, and `F3` adds half of the new row 2 to row 3.
The last row then reads `(11/2)z = 0`:

```scala mdoc:passthrough
lesson.show("F1 := [[1, 0, 0], [-3, 1, 0], [0, 0, 1]]", "F2 := [[1, 0, 0], [0, 1, 0], [1, 0, 1]]",
            "F3 := [[1, 0, 0], [0, 1, 0], [0, 1/2, 1]]", "F3 * F2 * F1 * M2",
            "solve(11/2*z = 0, z)", "solve(-4*y + 5*z = 4, y)", "solve(x + 2*y - z = 1, x)",
            "unset x", "unset y", "unset z",
            "[[1, 2, -1], [3, 2, 2], [-1, 0, 4]] * [[3], [-1], [0]]")
```

The product gives back the right-hand sides `(1, 7, -3)`. Other choices of steps give other
triangular matrices, but the same solution.

**3.** The matrix `[[1, 0, 0], [2, 1, 0], [0, 0, 1]]`, which adds back twice row 1 to row 2. A
solution of the old system satisfies the new one, because each new equation is a combination of
old ones. Because the step can be undone, the converse holds too, so elimination neither loses
solutions nor adds any:

```scala mdoc:passthrough
lesson.show("[[1, 0, 0], [2, 1, 0], [0, 0, 1]] * E1 == eye(3)")
```

</details>

## One solution, infinitely many, or none

**Read:** Austin,
[section 1.2](https://understandinglinearalgebra.org/sec-finding-solutions.html), subsection
1.2.3, and [section 1.4](https://understandinglinearalgebra.org/sec-pivots.html). Study them
before going on.

**Key idea.**

- After elimination, the first nonzero entry of each row is its **pivot**, and each pivot lies to
  the right of the one above it.
- A system has **no solution** exactly when a pivot falls in the right-hand column, that is, when
  a row reads `0 = c` with `c ≠ 0` (Austin, Proposition 1.4.5). If every row of the coefficient
  matrix has a pivot, no such row can appear, and the system has a solution for every `b`
  (Proposition 1.4.6).
- A system with a solution has **exactly one** when every column of the coefficient matrix has a
  pivot, and **infinitely many** when some column has none (Principle 1.4.8). The unknowns of
  the columns with a pivot are the **pivot variables** (Austin calls them basic variables); the
  others are the **free variables**, which take any value.
- The number of pivots is the **rank**; [LA 04B](../04b/) studies it, and `rank` counts it.
- The usual trap: `solveSystem` leaves the call unevaluated both when there is no solution and
  when there are infinitely many. Its silence does not say which: elimination does.

**Worked example.** Austin's Activity 1.2.6, items 2 and 3, has two systems with the same
coefficients, whose right-hand sides differ only in the last entry, `3` for the first and `2` for
the second. *Predict* what `solveSystem` does with the first.

```scala mdoc:passthrough
lesson.show("solveSystem([[-x - 2*y + 2*z = -1], [2*x + 4*y - z = 5], [x + 2*y = 3]], x, y, z)")
```

The call comes back unevaluated: a refusal is the call itself
([R4](https://lycogrypho.github.io/Leonardo/lessons/r4.html)), written out with all its brackets
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). Elimination tells why. The names
`A`, `M`, `E1` and `E2` are redefined for these systems, and `N` is the augmented matrix of the
second. Here `E1` does both replacements of the first column at once, adding twice row 1 to
row 2 and row 1 to row 3; `E2` subtracts `2/3` of row 2 from row 3:

```scala mdoc:passthrough
lesson.show("A := [[-1, -2, 2], [2, 4, -1], [1, 2, 0]]",
            "M := hcat(A, [[-1], [5], [3]])", "N := hcat(A, [[-1], [5], [2]])",
            "E1 := [[1, 0, 0], [2, 1, 0], [1, 0, 1]]", "E2 := [[1, 0, 0], [0, 1, 0], [0, -2/3, 1]]",
            "E2 * E1 * M", "E2 * E1 * N")
```

The last row of the second reads `0 = -1`: no `x`, `y` and `z` satisfy it, so the second system
has **no solution**. The last row of the first reads `0 = 0`, which every vector satisfies. The
two equations left have their pivots in the `x` and `z` columns and none in the `y` column, so
`x` and `z` are pivot variables and `y` is a free variable.

Back substitution, by hand: the second row, `3z = 3`, gives `z = 1`, and the first,
`-x - 2y + 2 = -1`, gives `x = 3 - 2y`. Every value of `y` gives a solution, so there are
**infinitely many**, a line of them. Two of them, for `y = 0` and `y = 1`:

```scala mdoc:passthrough
lesson.show("A * [[3], [0], [1]] == [[-1], [5], [3]]", "A * [[1], [1], [1]] == [[-1], [5], [3]]")
```

Counting the pivots: `A` has two, the consistent augmented matrix `M` still two, and the
inconsistent `N` three, the extra one in the right-hand column. `rank` counts them. It works in
decimals inside, with a tolerance for what counts as zero
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), but its answer is a whole number:

```scala mdoc:passthrough
lesson.show("rank(A)", "rank(M)", "rank(N)")
```

A system has a solution exactly when the augmented matrix has the same rank as the coefficient
matrix, and then the solution is unique exactly when that rank equals the number of unknowns.

**Your turn.**

1. *By hand, then check.* Which are the pivot variables and the free variables of
   `x + 2z = -1`, `y + z = 2`? Describe every solution, and check two of them with a product.
   (Austin, Example 1.2.11, item 1.)
2. *With the tool.* The coefficient matrix `G = [[1, 1, 1], [1, 2, 3], [2, 3, 4]]` is defined
   under this list. Decide with `rank` whether `G·x = b` has no solution, one or infinitely many,
   for `b = (2, 5, 7)` and for `b = (2, 5, 8)`. For the system that has solutions, find the one
   with `z = 0` and check it.
3. *Explain why.* A system has two equations and three unknowns. Can it have exactly one
   solution? Can it have none?

```scala mdoc:passthrough
lesson.show("C := [[1, 0, 2], [0, 1, 1]]", "d := [[-1], [2]]", "G := [[1, 1, 1], [1, 2, 3], [2, 3, 4]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `x` and `y` are the pivot variables and `z` is free, so every solution is
`x = -1 - 2z`, `y = 2 - z`, for any `z`. The system is already eliminated: its coefficient matrix
`C` has pivots in the first two columns and none in the third. `z = 2` gives `(-5, 0, 2)`, and
`z = 0` gives `(-1, 2, 0)`:

```scala mdoc:passthrough
lesson.show("C * [[-5], [0], [2]] == d", "C * [[-1], [2], [0]] == d")
```

**2.** For `b = (2, 5, 7)` there are infinitely many solutions, and for `b = (2, 5, 8)` none. The
rank of `G` is 2. With `b = (2, 5, 7)` the augmented matrix keeps rank 2: no pivot in the
right-hand column, and only two pivots for three unknowns, so one variable is free. With
`b = (2, 5, 8)` the rank becomes 3, so a pivot falls in the right-hand column. For `z = 0` the
first two equations read `x + y = 2` and `x + 2y = 5`, so `y = 3` and `x = -1`:

```scala mdoc:passthrough
lesson.show("rank(G)", "rank(hcat(G, [[2], [5], [7]]))", "rank(hcat(G, [[2], [5], [8]]))",
            "G * [[-1], [3], [0]]")
```

**3.** It never has exactly one solution, but it can have none. Two equations give at most two
pivots, one per row, so at least one of the three columns has no pivot: when solutions exist, a
variable is free and there are infinitely many. The system `x + y + z = 1`, `x + y + z = 2` has
none, since subtracting the first from the second leaves `0 = 1`. Its coefficient matrix has
rank 1 and its augmented matrix rank 2:

```scala mdoc:passthrough
lesson.show("rank([[1, 1, 1], [1, 1, 1]])", "rank([[1, 1, 1, 1], [1, 1, 1, 2]])")
```

</details>

## Where the habit fails

The habit is to count: as many equations as unknowns means one solution. The worked example had
three equations in three unknowns, and gave infinitely many solutions in one case and none in the
other. The opposite also happens: three equations in two unknowns can have exactly one solution.
Take `x + y = 3`, `x - y = 1` and `2x + y = 5`. `solveSystem` leaves a system with more equations
than unknowns unevaluated, even when it has a solution, so solve the first two equations and
check the third with a product:

```scala mdoc:passthrough
lesson.show("solveSystem([[x + y = 3], [x - y = 1]], x, y)", "[[1, 1], [1, -1], [2, 1]] * [[2], [1]]")
```

The first two equations give `x = 2`, `y = 1`, and the product shows that the third holds too.
What decides is where the pivots fall, not how many equations there are.

## Recall

Close this page and write down, without looking:

1. which operations on the equations keep the solutions, and how one is written as a matrix;
2. how to read from the eliminated augmented matrix whether a system has no solution, one, or
   infinitely many;
3. what a free variable is.

<details markdown="1">
<summary>Compare with</summary>

1. Exchanging two equations, multiplying one by a nonzero number, and adding a multiple of one to
   another. Each is a product `E·[A | b]`, where `E` is the identity with the same operation done
   to it; `c` in position `(i, j)` adds `c` times row `j` to row `i`.
2. A pivot in the right-hand column, a row `0 = c` with `c ≠ 0`, means no solution. Otherwise
   there is one solution if every column of the coefficient matrix has a pivot, and infinitely
   many if some column has none.
3. An unknown whose column has no pivot. It can take any value, and the pivot variables follow
   from it by back substitution.

</details>

## Mixed practice

1. Solve `2x + y = 5`, `4x + 3y = 11` with a single elementary matrix and back substitution,
   then check the solution with a product.
2. For which `h` does `x + 2y = 3`, `2x + 4y = h` have a solution? How many does it have then?
3. Is `(1, 1, 4)` a combination of `(1, 0, 2)`, `(0, 1, 1)` and `(1, 1, 3)`?
4. For `S = [[1, 0, 0], [2, 1, 0], [0, 0, 1]]` and `T = [[1, 0, 0], [0, 1, 0], [0, 5, 1]]`,
   compute `T·S` and `S·T`. Why do they differ, as row operations?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The solution is `x = 2`, `y = 1`. Subtracting twice row 1 from row 2 of the augmented
matrix leaves `y = 1`, and then `2x + 1 = 5` gives `x = 2`:

```scala mdoc:passthrough
lesson.show("[[1, 0], [-2, 1]] * [[2, 1, 5], [4, 3, 11]]", "[[2, 1], [4, 3]] * [[2], [1]]")
```

**2.** Only for `h = 6`, and then there are infinitely many solutions. Subtracting twice the first
equation from the second leaves `0 = h - 6`. For `h = 6` that row is `0 = 0`, and `y` is free;
for any other `h` it is a contradiction. In ranks, for `h = 6` and `h = 7`:

```scala mdoc:passthrough
lesson.show("rank([[1, 2], [2, 4]])", "rank([[1, 2, 3], [2, 4, 6]])", "rank([[1, 2, 3], [2, 4, 7]])")
```

**3.** No. As in LA 01A, the weights solve the system whose coefficient matrix has the three
vectors as columns, `[[1, 0, 1], [0, 1, 1], [2, 1, 3]]`, with right-hand side `(1, 1, 4)`.
Subtracting twice row 1 from row 3, then row 2 from row 3, leaves the row `0 = 1`. The third
vector is the sum of the first two, so the three reach no more than two would, and `(1, 1, 4)` is
not among them. The ranks show the extra pivot:

```scala mdoc:passthrough
lesson.show("rank([[1, 0, 1], [0, 1, 1], [2, 1, 3]])", "rank([[1, 0, 1, 1], [0, 1, 1, 1], [2, 1, 3, 4]])")
```

**4.** `T·S = [[1, 0, 0], [2, 1, 0], [10, 5, 1]]` and `S·T = [[1, 0, 0], [2, 1, 0], [0, 5, 1]]`.
In `T·S`, `S` acts first and adds twice row 1 to row 2; `T` then adds five times that new row 2
to row 3, which carries ten times row 1 with it. In `S·T`, `T` acts first and uses the old row 2,
so row 1 never reaches row 3:

```scala mdoc:passthrough
lesson.show("S := [[1, 0, 0], [2, 1, 0], [0, 0, 1]]", "T := [[1, 0, 0], [0, 1, 0], [0, 5, 1]]",
            "T * S", "S * T")
```

</details>

## More practice

Austin's exercises at the end of
[section 1.2](https://understandinglinearalgebra.org/sec-finding-solutions.html) (subsection
1.2.5) and of [section 1.4](https://understandinglinearalgebra.org/sec-pivots.html) (subsection
1.4.5).

## Next

[LA 02B](../02b/) records elimination as a factorisation `A = LU`, and shows why Leonardo's `lu`
exchanges rows.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Example 1.2.5, Activity 1.2.6 (items 1 to 3), Activity 1.2.7 (item 1), Example 1.2.11 (item 1),
Propositions 1.4.5 and 1.4.6, and Principle 1.4.8. **Changes:** the computations are done with
Leonardo where the book uses Sage, the row operations of the worked examples are this course's
own, and the prose is this course's own; no passage of the book is reproduced. The warm-up, the
exercises on `G`, the explain-why exercises, the system of "Where the habit fails" and the mixed
practice are the course's own. The picture was made with an image generator from the course's
own prompt; its stick-figure alternative is set in Comic Neue (SIL Open Font License 1.1).

*Checked against the next Leonardo release.*
