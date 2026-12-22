---
title: "LA 07B - Rotation-scaling and the Jordan form"
permalink: /la/07b/
nav_order: 15
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 07B - Rotation-scaling and the Jordan form

**Goal:** after this lesson you can take a real matrix with no basis of real eigenvectors, write
it in the form closest to diagonal, and read from that form what the matrix and its powers do.
The closest form is a rotation-scaling block for a complex pair of eigenvalues, or a Jordan block
for a missing eigenvector.

**Before you start**

- **Prerequisites:** [LA 07A](../07a/) for diagonalisation and powers, [LA 06A](../06a/) for
  eigenspaces, and [LA 06B](../06b/) for complex eigenvalues.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 4.3, Diagonalization, similarity, and powers of a matrix](https://understandinglinearalgebra.org/sec-eigen-diag.html),
  subsection 4.3.4, Similarity and complex eigenvalues. Austin does not treat the Jordan form. For
  it, read Nicholson, *Linear Algebra with Applications*,
  [11.2, The Jordan Canonical Form](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/11%3A_Canonical_Forms/11.02%3A_The_Jordan_Canonical_Form):
  the definition of a Jordan block and the statement of the theorem. The proofs can wait.
- **Alternatives:** Nicholson,
  [11.1, Block Triangular Form](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/11%3A_Canonical_Forms/11.01%3A_Block_Triangular_Form),
  the step before 11.2. For the Jordan form, also Hefferon,
  [*Linear Algebra*](https://hefferon.net/linearalgebra/), chapter Five, and Axler,
  [*Linear Algebra Done Right*](https://linear.axler.net/), chapter 8, both as readings.
- **Time:** two sessions of about 25 minutes, and about 25 minutes for the warm-up, the
  introduction, the recall and the mixed practice.

**You will use:**
[`jordan`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#decompositions--result-is-a-1n-row-use-atresult-1-k-to-index),
which returns the row `[[P, J]]`.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Is `[[3, 1], [0, 3]]` diagonalisable?
2. `A = PDP⁻¹` with `D = diag(2, -1)`. Write `A³` in the same way.
3. What are the eigenvalues of `[[1, -2], [2, 1]]`?

<details markdown="1">
<summary>Answers</summary>

1. No. Its only eigenvalue is `3`, twice, and `A - 3I = [[0, 1], [0, 0]]` has rank 1. So the
   eigenspace is a line. It holds one independent eigenvector, and two are needed.
2. `A³ = PD³P⁻¹` with `D³ = diag(8, -1)`.
3. The eigenvalues are `1 ± 2i`. The characteristic equation is `(1 - λ)² + 4 = 0`, so
   `1 - λ = ±2i`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

LA 07A diagonalised the matrices that have a basis of real eigenvectors. What if a matrix has no
such basis? Two things can stand in the way. The eigenvalues may be complex, as for a rotation.
Then no real vector is only stretched. Or an eigenvalue may be repeated with too few
eigenvectors, like Austin's `[[0, 4], [-1, 4]]`.

In both cases the matrix still has a simplest form, close to diagonal. For a complex pair it is a
`2 × 2` *rotation-scaling* block. For a missing eigenvector it is a *Jordan block*, with a `1`
above the diagonal. These forms say what the matrix does, and what its powers do, as plainly as
`D` does.

Think of a tailor. A diagonal `D` is the suit that fits perfectly, and it needs a full set of
eigenvectors. When the customer is one eigenvector short, no diagonal cut will close. The
tailor's closest fit keeps the eigenvalues on the diagonal. It adds one stitch, a `1` just above
the diagonal, for each missing eigenvector. The suit is the matrix's simplest form, and the
stitch is what the Jordan block adds to `D`.

![In a tailor's shop under a sign that reads DIAGONAL SUITS, a stout customer in a T-shirt marked B wears a jacket that will not close. The smiling tailor, a tape measure round his neck, holds up another jacket whose tag shows the matrix 2, 1; 0, 2, with the 1 circled in red. The caption reads: One eigenvector short, sir. The diagonal won't close, but our Jordan cut has a single stitch above it.](LA%20-%2007B%20-%20Comic.png)

<!-- Alternative picture: LA - 07B - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first covers complex eigenvalues, where the closest fit is a
rotation and a scaling. The second covers the Jordan form, the closest fit when eigenvectors are
missing.

## Complex eigenvalues: rotation and scaling

**Read:** Austin, [section 4.3](https://understandinglinearalgebra.org/sec-eigen-diag.html),
subsection 4.3.4. Study it before going on.

**Key idea.**

- `A` is *similar* to `B` when `A = PBP⁻¹` for some invertible `P` (Austin, Definition
  4.3.15). It is the same map, described in another basis. Similar matrices have the same
  characteristic polynomial, and so the same eigenvalues (Exercise 4.3.6.6).
- A real `2 × 2` matrix with the eigenvalues `a ± bi`, `b ≠ 0`, is similar to
  `C = [[a, -b], [b, a]]` (Proposition 4.3.17). `C` rotates by the angle `θ` of the point
  `(a, b)`. It scales by `r = √(a² + b²)`, the absolute value of `a + bi`, and `det(C) = r²`.
- To build `P`, take an eigenvector `v` for `a - bi`. You find it with complex arithmetic, by
  hand. Its real part is the first column of `P`, and its imaginary part is the second. Austin's
  Exercise 4.3.6.8 says the same thing from the other eigenvalue. Write an eigenvector for
  `a + bi` as `v₁ - i·v₂`, and then `P = [v₁ v₂]`.
- The usual trap: the real and imaginary parts of an eigenvector for `a + bi` give a `P` for
  `[[a, b], [-b, a]]`, not for `C`. Austin's Activity 4.3.16 shows both choices.
- Powers: `Cᵏ` rotates by `kθ` and scales by `rᵏ`. So the iterates spiral out when `r > 1`,
  circle when `r = 1`, and spiral in when `r < 1`.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What does a matrix with complex eigenvalues do to the plane? Austin's Activity 4.3.16 takes
`R = [[-2, 2], [-5, 4]]`, whose eigenvalues are `1 ± i`. *Predict* `C`, the angle and the scale
factor before you open the block.

```scala mdoc:passthrough
lesson.show("R := [[-2, 2], [-5, 4]]", "eigen(R)", "P := [[1, 1], [2, 1]]", "C := [[1, -1], [1, 1]]",
            "P * C * inv(P) == R", "det(C)")
```

`eigen` answers in decimals, as it does even in exact mode
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The eigenvalues are `1 ± i`, so
`a = 1` and `b = 1`. The columns of `P` come from an eigenvector for `1 - i`. The first row of
`(R - (1 - i)I)v = 0` reads `(-3 + i)x + 2y = 0`. Taking `x = 1 + i` gives `y = 2 + i`, so
`v = (1 + i, 2 + i) = (1, 2) + i·(1, 1)`. So `P = [[1, 1], [2, 1]]`, and the check is exact.

Now read the geometry. `det(C) = 2 = r²`, and `(a, b) = (1, 1)` lies at 45°. So, seen in the basis
`(1, 2)`, `(1, 1)`, `R` turns every vector by `π/4` and stretches it by `√2`.

That makes powers easy to predict. *Predict* `C⁸`: eight turns of `π/4` and eight factors `√2`.

```scala mdoc:passthrough
lesson.show("C * C", "C*C*C*C*C*C*C*C", "R*R*R*R*R*R*R*R")
```

`C²` is a quarter turn scaled by 2. Eight turns of `π/4` make a full turn, and `(√2)⁸ = 16`. So
`C⁸ = 16·I`. Then `R⁸ = P(16·I)P⁻¹ = 16·I` as well, although no single entry of `R` hints at it.

**Your turn.**

1. *By hand, then check.* Find `C` and `P` with `F = PCP⁻¹` for `F = [[2, 2], [-1, 4]]`.
   (Austin, Exercise 4.3.6.8.)
2. *With the tool.* For `G = [[3, -4], [2, -1]]`, find `C` and `P`, and say by which factor `G`
   scales in the basis of the columns of `P`. (Adapted from Austin, Exercise 4.3.6.2(c).)
3. *Explain why.* What happens to `Hᵏ(1, 0)` as `k` grows, for `H = [[0, -0.8], [0.8, 0]]`?
   (Adapted from Austin, Exercise 4.3.6.9(b) and (d).)

The link under this block opens the REPL with the three matrices defined:

```scala mdoc:passthrough
lesson.show("F := [[2, 2], [-1, 4]]", "G := [[3, -4], [2, -1]]", "H := [[0, -0.8], [0.8, 0]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `C = [[3, -1], [1, 3]]` and `P = [[1, 1], [1, 0]]`. The characteristic polynomial is
`λ² - 6λ + 10`, so the eigenvalues are `3 ± i`. For `3 - i`, the second row of
`F - (3 - i)I = [[-1 + i, 2], [-1, 1 + i]]` reads `-x + (1 + i)y = 0`. So `y = 1` gives
`v = (1 + i, 1) = (1, 1) + i·(1, 0)`.

```scala mdoc:passthrough
lesson.show("eigen(F)", "PF := [[1, 1], [1, 0]]", "CF := [[3, -1], [1, 3]]", "F * PF == PF * CF")
```

**2.** `C = [[1, -2], [2, 1]]` and, for example, `P = [[2, 0], [1, 1]]`. `G` scales by `√5` and
turns by the angle of `(1, 2)`, about 63°. The eigenvalues are `1 ± 2i`. For `1 - 2i`, the second
row of `G - (1 - 2i)I` reads `2x + (-2 + 2i)y = 0`, so `x = (1 - i)y`. Taking `y = 1 + i` gives
`x = 2`, and `v = (2, 1 + i) = (2, 1) + i·(0, 1)`. Any non-zero complex multiple of `v` works too.
For example, `y = 1` gives `P = [[1, -1], [1, 0]]`.

```scala mdoc:passthrough
lesson.show("eigen(G)", "PG := [[2, 0], [1, 1]]", "CG := [[1, -2], [2, 1]]",
            "PG * CG * inv(PG) == G", "det(CG)")
```

**3.** The iterates spiral into the origin. `H` is already of the form `C`, with `a = 0` and
`b = 0.8`. Its eigenvalues are `±0.8i`. So each step turns the vector a quarter turn and
multiplies its length by `r = 0.8`. Two quarter turns are a half turn, which is why `H·H` is
`-0.64·I`. After 20 steps the length is `0.8²⁰`, about `0.0115`. Leonardo prints it as a
decimal:

```scala mdoc:passthrough
lesson.show("H * H", "H^20 * [[1], [0]]")
```

</details>

## The Jordan form

**Read:** Nicholson,
[11.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/11%3A_Canonical_Forms/11.02%3A_The_Jordan_Canonical_Form),
the definition of a Jordan block and the statement of the theorem. Study them before going on.

**Key idea.**

- A *Jordan block* has one number `λ` on its diagonal, `1`s on the diagonal just above it, and
  zeros elsewhere: `[λ]`, `[[λ, 1], [0, λ]]`, and so on. A matrix is in *Jordan form* when it is
  block diagonal with Jordan blocks along its diagonal.
- Every square matrix whose eigenvalues are real is similar to a matrix in Jordan form. That form
  is unique up to the order of the blocks (Nicholson, 11.2). With complex entries, every square
  matrix is similar to one.
- Each block carries one eigenvector. The number of blocks for `λ` is the dimension of its
  eigenspace, and their sizes add up to its multiplicity. A diagonalisable matrix has only
  `1 × 1` blocks: its Jordan form is `D`.
- Take a `2 × 2` matrix with a double eigenvalue `λ` and a single line of eigenvectors. Take an
  eigenvector `v₁`, and solve `(A - λI)v₂ = v₁` for a *generalised eigenvector* `v₂`. Then
  `Av₁ = λv₁` and `Av₂ = v₁ + λv₂`. These are the two columns of `AP = PJ` for `P = [v₁ v₂]` and
  `J = [[λ, 1], [0, λ]]`.
- The hard part is the order: the eigenvector first, then the generalised eigenvector. `P` is not
  unique, because `v₁` may be any non-zero multiple of the eigenvector, with `v₂` scaled to match.
  `J` is unique.
- Powers: `Jᵏ = [[λᵏ, k·λᵏ⁻¹], [0, λᵏ]]`. It has a factor `k` that a diagonal matrix never shows.
- The usual trap: you cannot trust a Jordan form computed from decimals. Change one entry by a
  rounding error, and a double eigenvalue splits in two. The matrix becomes diagonalisable, and
  `J` jumps from a block to a diagonal (exercise 3 below).

**Worked example.** How do we find the missing column of `P`? Austin's `B = [[0, 4], [-1, 4]]`
(Example 4.3.8, met in LA 07A) has the eigenvalue `2` twice. Its eigenspace is the line through
`v₁ = (2, 1)`. For `v₂ = (a, b)`, the system `(B - 2I)v₂ = v₁` reads `-2a + 4b = 2` and
`-a + 2b = 1`. The first equation is twice the second, so one equation is left: `a = 2b - 1`.
*Predict* `v₂` for `b = 0`, and `P = [v₁ v₂]`.

```scala mdoc:passthrough
lesson.show("B := [[0, 4], [-1, 4]]", "v1 := [[2], [1]]", "(B - 2*eye(2)) * v1 == zeros(2, 1)",
            "v2 := [[-1], [0]]", "(B - 2*eye(2)) * v2 == v1", "PJ := hcat(v1, v2)", "PJ",
            "J := [[2, 1], [0, 2]]", "PJ * J * inv(PJ) == B")
```

`b = 0` gives `v₂ = (-1, 0)`. `hcat` sets `v₁` and `v₂` side by side. A definition with names on
the right stores the formula, and it echoes the formula with its value `[[2, -1], [1, 0]]` below
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). The next line shows the value
alone. The last check is exact: `B` is similar to a single Jordan block.

`jordan` computes the same form. Like the other decompositions, it returns a row, here
`[[P, J]]`, and a tuple assignment names its two parts at once
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)). *Predict* its `J`.

```scala mdoc:passthrough
lesson.show("PB, JB := jordan(B)", "PB * JB * inv(PB) == B")
```

For an exact matrix whose eigenvalues are rational, `jordan` answers exactly, with the
eigenvalues in ascending order. Its `J` is ours. Its `P` is `[[-2, 1], [-1, 0]]`, exactly `-PJ`.
Why the minus sign? Leonardo chose the eigenvector `-v₁ = (-2, -1)` and the generalised
eigenvector `-v₂ = (1, 0)` that goes with it. Any non-zero multiple of the eigenvector works, with
the generalised eigenvector scaled to match.

The block shows in the powers. *Predict* `J⁵` from the formula in the key idea.

```scala mdoc:passthrough
lesson.show("J*J*J*J*J", "PJ * (J*J*J*J*J) * inv(PJ) == B*B*B*B*B")
```

`J⁵ = [[32, 80], [0, 32]]`, and `80 = 5·2⁴`. So `Bᵏ` grows like `k·2ᵏ⁻¹`. That is faster than
the eigenvalue `2` alone suggests. And `B⁵ = PJ·J⁵·PJ⁻¹`, as the last line checks.

**Your turn.**

1. *By hand, then check.* Find the Jordan form `J` of `A = [[4, 2], [0, 4]]` and a `P` with
   `A = PJP⁻¹`. What does `A` do to the plane? (Adapted from Austin, Exercise 4.3.6.5(b).)
2. *With the tool.* `Ac = [[-2, 0, 0], [1, -3, 0], [2, 0, -3]]` and
   `Ad = [[-2, 0, 0], [1, -3, 0], [2, 1, -3]]` differ in one entry. Which is diagonalisable?
   *Predict* the Jordan form of each, then compute it with `jordan`. (Adapted from Austin,
   Activity 4.3.11(c) and (d).)
3. *Explain why.* Compute the Jordan form of `[[2, 1], [1/10000, 2]]` and compare it with
   `[[2, 1], [0, 2]]`. Why would a Jordan form computed in decimals be worthless?

The link under this block opens the REPL with the matrices of exercises 1 and 2 defined:

```scala mdoc:passthrough
lesson.show("A := [[4, 2], [0, 4]]", "Ac := [[-2, 0, 0], [1, -3, 0], [2, 0, -3]]",
            "Ad := [[-2, 0, 0], [1, -3, 0], [2, 1, -3]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `J = [[4, 1], [0, 4]]`, with for example `P = [[1, 0], [0, 1/2]]`. The only eigenvalue is
`4`, and `A - 4I = [[0, 2], [0, 0]]` has rank 1. So the eigenvectors are the multiples of
`(1, 0)`. Then `(A - 4I)v₂ = (1, 0)` reads `2b = 1`, which gives `v₂ = (0, 1/2)`. Geometrically,
`A = 4·[[1, 1/2], [0, 1]]`: a horizontal shear, then a scaling by 4.

```scala mdoc:passthrough
lesson.show("size(A, 2) - rank(A - 4*eye(2))", "w1 := [[1], [0]]", "w2 := [[0], [1/2]]",
            "(A - 4*eye(2)) * w2 == w1", "PA := hcat(w1, w2)", "PA",
            "PA * [[4, 1], [0, 4]] * inv(PA) == A", "P4, J4 := jordan(A)")
```

`jordan` picks the eigenvector `(2, 0)` and the generalised eigenvector `(0, 1)`, twice ours.

**2.** `Ac` is diagonalisable, with the Jordan form `diag(-3, -3, -2)`. `Ad` is not, and its Jordan
form is `[[-3, 1, 0], [0, -3, 0], [0, 0, -2]]`. Both are triangular, with the eigenvalues `-2` and
`-3`, twice. For `Ac`, the eigenspace of `-3` has dimension 2, so it gets two `1 × 1` blocks. For
`Ad` it has only dimension 1, so it gets one `2 × 2` block:

```scala mdoc:passthrough
lesson.show("size(Ac, 2) - rank(Ac + 3*eye(3))", "size(Ad, 2) - rank(Ad + 3*eye(3))",
            "Pc, Jc := jordan(Ac)", "Pd, Jd := jordan(Ad)", "Pd * Jd * inv(Pd) == Ad")
```

`jordan` lists the eigenvalues in ascending order, and its `P` is one choice among many.

**3.** A change of `1/10000` in one entry turns a Jordan block into a diagonal matrix. The
characteristic equation of the changed matrix is `(2 - λ)² = 1/10000`. So the double eigenvalue
`2` splits into `2 ± 1/100`, and two distinct eigenvalues make the matrix diagonalisable.
Rounding errors are changes of that kind. So the Jordan form of a decimal matrix depends on
noise: the problem is ill-posed. Leonardo computes it only exactly. With `exact off`, it leaves a
defective matrix unevaluated:

```scala mdoc:passthrough
lesson.show("PE, JE := jordan([[2, 1], [1/10000, 2]])", "exact off", "jordan([[2, 1], [0, 2]])",
            "exact on")
```

</details>

## Recall

Close this page and write down, without looking:

1. what `C = [[a, -b], [b, a]]` does to the plane, and how to build `P` with `A = PCP⁻¹`;
2. what a Jordan block is, and how many blocks an eigenvalue gets;
3. how to build `P` for a `2 × 2` matrix with a double eigenvalue and a single line of
   eigenvectors.

<details markdown="1">
<summary>Compare with</summary>

1. It rotates by the angle of `(a, b)` and scales by `r = √(a² + b²)`. The columns of `P` are
   the real and imaginary parts of an eigenvector of `A` for `a - bi`.
2. A Jordan block has `λ` on the diagonal, `1`s just above it and zeros elsewhere. An eigenvalue
   gets as many blocks as its eigenspace has dimensions. Their sizes add up to its multiplicity.
3. Take an eigenvector `v₁`, solve `(A - λI)v₂ = v₁`, and set `P = [v₁ v₂]`. Then
   `J = [[λ, 1], [0, λ]]`.

</details>

## Mixed practice

1. LA 07A showed that `[[-1, 1], [-1, -3]]` is not diagonalisable. Find its Jordan form and a
   `P`.
2. Is `[[1, 2, 2], [2, 1, 2], [2, 2, 1]]` diagonalisable? Its eigenvalues are `5` and `-1`.
3. Without expanding it, what is `det([[0, 4], [-1, 4]])`? Use its Jordan form.
4. Must a real `3 × 3` matrix have a real eigenvalue? Check your answer on
   `[[0, -1, 0], [1, 0, 0], [0, 0, 2]]`.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Use paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** `J = [[-2, 1], [0, -2]]`, with for example `P = [[1, 1], [-1, 0]]`. Call the matrix `L`.
The eigenvalue `-2` is double, and `L + 2I = [[1, 1], [-1, -1]]` gives the eigenvector
`v₁ = (1, -1)`. Then `(L + 2I)v₂ = v₁` reads `a + b = 1`, and `b = 0` gives `v₂ = (1, 0)`.
(Austin, Exercise 4.3.6.1(b).)

```scala mdoc:passthrough
lesson.show("L := [[-1, 1], [-1, -3]]", "PL := [[1, 1], [-1, 0]]",
            "PL * [[-2, 1], [0, -2]] * inv(PL) == L", "QL, JL := jordan(L)")
```

**2.** Yes. Call the matrix `U`. Every entry of `U + I` equals 2, so its rank is 1, and the
eigenspace of `-1` has dimension 2. The eigenvalue `5` adds one more dimension, three in all. The
eigenvectors `(1, 1, 1)` for `5`, and `(1, -1, 0)` and `(1, 0, -1)` for `-1`, give `P`, with
`D = diag(5, -1, -1)`. (Austin, Exercise 4.3.6.1(e).)

```scala mdoc:passthrough
lesson.show("U := [[1, 2, 2], [2, 1, 2], [2, 2, 1]]", "size(U, 2) - rank(U + eye(3))",
            "PU := [[1, 1, 1], [1, -1, 0], [1, 0, -1]]",
            "U * PU == PU * [[5, 0, 0], [0, -1, 0], [0, 0, -1]]", "det(PU)")
```

**3.** The determinant is `4`. The matrix is `PJP⁻¹` with `J = [[2, 1], [0, 2]]`, from the worked
example. Then `det(PJP⁻¹) = det(P)·det(J)·det(P)⁻¹ = det(J) = 2·2` (LA 03B). Similar matrices
have the same determinant.

```scala mdoc:passthrough
lesson.show("det([[0, 4], [-1, 4]])")
```

**4.** Yes. The characteristic polynomial has degree 3 and real coefficients. So its complex
roots come in conjugate pairs, an even number of them, and at least one root is real (LA 06B).
The example turns the first two coordinates by a quarter turn and doubles the third. Its
eigenvalues are `i`, `-i` and `2`.

```scala mdoc:passthrough
lesson.show("eigen([[0, -1, 0], [1, 0, 0], [0, 0, 2]])")
```

</details>

## More practice

Austin's exercises at the end of
[section 4.3](https://understandinglinearalgebra.org/sec-eigen-diag.html) (subsection 4.3.6):
2, 5, 6, 8 and 9. For the Jordan form, Nicholson's
[exercises for 11.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/11%3A_Canonical_Forms/11.02%3A_The_Jordan_Canonical_Form/11.2E%3A_The_Jordan_Canonical_Form_Exercises).

## Next

This lesson found the closest fit when a diagonal form fails. [LA 08A](../08a/) turns to
symmetric matrices, where it never fails. They are always diagonalisable, and with a `P` whose
columns are orthogonal.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Example 4.3.8, Activities 4.3.11(c) and (d) and 4.3.16, and Exercises 4.3.6.1(b) and (e),
4.3.6.2(c), 4.3.6.5(b), 4.3.6.8 and 4.3.6.9(b) and (d); the lesson also cites Definition 4.3.15,
Proposition 4.3.17 and Exercise 4.3.6.6. **Changes:** the computations are done with Leonardo
where the book uses Sage; Exercise 4.3.6.2(c) also asks for `P`, Exercise 4.3.6.5(b) and
Activity 4.3.11(c) and (d) also ask for the Jordan form, and Exercise 4.3.6.9 asks about the
long run only; the prose is this course's own, and no passage of the book is reproduced.
Nicholson, *Linear Algebra with Applications* (Lyryx, CC BY-NC-SA), is cited as the reading for
the Jordan form, and nothing of it is adapted here; Hefferon and Axler are cited as readings only.
The Jordan-form cycle's construction of `v₂`, exercise 3 of that cycle, the warm-up and mixed
practice exercises 3 and 4 are the course's own. The picture was made with an image generator
from the course's own prompt; its stick-figure alternative is set in Comic Neue (SIL Open Font
License 1.1).

*Checked against Leonardo 3.9.0.*
