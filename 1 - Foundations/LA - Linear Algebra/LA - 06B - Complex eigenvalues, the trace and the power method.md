---
title: "LA 06B - Complex eigenvalues, the trace and the power method"
permalink: /la/06b/
nav_order: 13
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 06B - Complex eigenvalues, the trace and the power method

**Goal:** after this lesson you can recognise a real matrix whose eigenvalues are not all real,
check eigenvalues against the trace and the determinant, and find the dominant eigenvector of a
matrix by multiplying by it again and again.

**Before you start**

- **Prerequisites:** [LA 06A](../06a/) for eigenvalues and eigenspaces, and [LA 01C](../01c/)
  for length and the dot product.
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 4.2, Finding eigenvalues and eigenvectors](https://understandinglinearalgebra.org/sec-eigen-find.html),
  Activity 4.2.2 and exercise 6. Then
  [section 5.2, Finding eigenvectors numerically](https://understandinglinearalgebra.org/sec-power-method.html),
  subsections 5.2.1 and 5.2.2.
- **Alternatives:** Nicholson, *Linear Algebra with Applications*. Section
  [3.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/03%3A_Determinants_and_Diagonalization/3.03%3A_Eigenvalues_and_Eigenvectors)
  has the rotation in Example 3.3.7, and section
  [8.5](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/08%3A_Orthogonality/8.05%3A_Computing_Eigenvalues)
  has the power method. Kuttler's
  [7.1](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/07%3A_Spectral_Theory/7.01%3A_Eigenvalues_and_Eigenvectors_of_a_Matrix)
  allows complex eigenvalues, but it covers neither topic in depth.
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:** [`trace`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations).
The power method also relies on the matrix power
[`A ^ n`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations), together with
[`norm` and `dot`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms)
from earlier lessons.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. What are the eigenvalues of `[[3, 1], [0, 2]]`?
2. Is `(1, -1)` an eigenvector of `[[2, 1], [1, 2]]`? For which eigenvalue?
3. Scale `(3, 4)` to length 1.

<details markdown="1">
<summary>Answers</summary>

1. The eigenvalues are `3` and `2`. The matrix is triangular, so they are its diagonal entries.
2. Yes, for the eigenvalue `1`. The product is `(2 - 1, 1 - 2) = (1, -1)`.
3. The answer is `(3/5, 4/5)`, because the length is `√(9 + 16) = 5`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[LA 06A](../06a/) found eigenvalues as the roots of a polynomial. This lesson asks three
questions about them. What if the polynomial has no real roots? How can you check a list of
eigenvalues quickly? And how does a computer find them at all? No formula gives the roots of a
polynomial of degree five or more. The answer to the last question is the *power method*. You
multiply a vector by the matrix again and again, and you watch where it points.

Think of the eigenvector components of the vector as teams in a tug-of-war. At every
multiplication, each team pulls with the size of its eigenvalue. After ten steps, a team with
eigenvalue `3` has pulled `3¹⁰ = 59049` times as hard as a team with eigenvalue `1`. So the
direction ends up belonging to the strongest team, unless two teams are equally strong. The
teams are the eigenvector components, and the winner is the dominant eigenvector.

![A tug-of-war on grass, with a flag tied to the middle of the rope. On the left a skinny boy with the number 1 on his vest is dragged forward, his heels ploughing furrows in the turf; on the right a muscular man with the number 3 leans back, grinning. A referee holds up a sign that reads STEP 10. The caption reads: Fifty-nine thousand and forty-nine to one. I think we know which way this vector is pointing.](LA%20-%2006B%20-%20Comic.png)

<!-- Alternative picture: LA - 06B - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first covers complex eigenvalues, the trace and the determinant.
The second covers the power method. A last section looks at the matrices where the power method
never settles.

## Complex eigenvalues, the trace and the determinant

**Read:** Austin, [section 4.2](https://understandinglinearalgebra.org/sec-eigen-find.html),
Activity 4.2.2 (items 6 and 7) and exercise 6 of subsection 4.2.7. Study them before going on.

**Key idea.**

- An `n × n` matrix has exactly `n` eigenvalues, if you count them with multiplicity and allow
  complex numbers. A real matrix can have fewer real ones, or none.
- The non-real eigenvalues of a real matrix come in *conjugate pairs* `a ± bi`. The reason is that
  its characteristic polynomial has real coefficients. So a real matrix of odd size has at least
  one real eigenvalue.
- The determinant is the product of the eigenvalues. To see it, set `λ = 0` in
  `det(A - λI) = (λ₁ - λ)…(λₙ - λ)` (Austin, section 4.2, exercise 6). The *trace* is the sum of
  the diagonal entries, and it is the sum of the eigenvalues. Both count each eigenvalue with its
  multiplicity.
- For a `2 × 2` matrix these two numbers fix everything. The characteristic polynomial is
  `λ² - (trace)λ + det`.
- The usual trap: the trace is the sum of the eigenvalues, but the diagonal entries are not the
  eigenvalues unless the matrix is triangular. And for larger matrices, two different lists can
  share their sum and their product. So the check can pass on a wrong list.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is
the stacked matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What happens to the eigenvalues of a matrix that turns every vector? `R = [[0, -1], [1, 0]]`
turns the plane by a quarter turn (Austin, Activity 4.2.2, item 6). *Predict* which directions it
leaves on their own line, then open the block.

```scala mdoc:passthrough
lesson.show("R := [[0, -1], [1, 0]]", "expand det(R - lambda*eye(2))", "eigen(R)")
```

No direction survives a quarter turn. Indeed, `λ² + 1` has no real root. `eigen` answers with
the conjugate pair `i` and `-i`.

Now the check. `B = [[-4, 4], [-12, 10]]` from [LA 06A](../06a/) has the eigenvalues `2` and `4`.
It is not triangular, so its diagonal says nothing about them directly. *Predict* the trace and
the determinant from the eigenvalues alone.

```scala mdoc:passthrough
lesson.show("B := [[-4, 4], [-12, 10]]", "eigen(B)", "trace(B)", "det(B)")
```

`eigen` lists `2` and `4`, in decimals and in an order of its own
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The trace `-4 + 10 = 6` is
`2 + 4`. The determinant `-40 + 48 = 8` is `2 · 4`.

**Your turn.**

1. *By hand, then check.* `W = [[-5, -2, -6], [4, 1, 8], [2, 1, 2]]` has the characteristic
   equation `(-2 - λ)(1 - λ)(-1 - λ) = 0` (Austin, Activity 4.2.18, item 5). Compute its trace
   and its determinant by hand, and compare them with the eigenvalues.
2. *With the tool.* Find the characteristic polynomial and the eigenvalues of
   `Q = [[1, -2], [1, 3]]`, and check them against the trace and the determinant.
3. *Explain why.* Why must a real `3 × 3` matrix have a real eigenvalue, while a real `2 × 2`
   matrix may have none? Check it on `U = [[1, 0, 0], [0, 0, -1], [0, 1, 0]]`, a quarter turn
   of space about the first axis (Austin, section 4.1, exercise 9(d)).

The link under this block opens the REPL with the three matrices defined:

```scala mdoc:passthrough
lesson.show("W := [[-5, -2, -6], [4, 1, 8], [2, 1, 2]]", "Q := [[1, -2], [1, 3]]",
            "U := [[1, 0, 0], [0, 0, -1], [0, 1, 0]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The trace is `-2` and the determinant is `2`. They are the sum and the product of the
eigenvalues `-2`, `1` and `-1`. By hand, the trace is `-5 + 1 + 2 = -2`. Expanding along the
first row gives the determinant `-5·(2 - 8) + 2·(8 - 16) - 6·(4 - 2) = 30 - 16 - 12 = 2`:

```scala mdoc:passthrough
lesson.show("trace(W)", "det(W)", "eigen(W)")
```

**2.** The polynomial is `λ² - 4λ + 5`, and the eigenvalues are the conjugate pair `2 + i` and
`2 - i`. Their sum `4` is the trace `1 + 3`. Their product `4 + 1 = 5` is the determinant
`3 + 2`:

```scala mdoc:passthrough
lesson.show("expand det(Q - lambda*eye(2))", "eigen(Q)", "trace(Q)", "det(Q)")
```

**3.** The characteristic polynomial of a real `3 × 3` matrix has three roots. Its non-real
roots come in conjugate pairs. Three roots cannot all be paired, so at least one is real. A
`2 × 2` matrix can have its two roots as one pair, like `R`. For `U` the real eigenvalue is `1`.
Its eigenvector is the axis of the turn, which the turn leaves in place. The other two
eigenvalues are `i` and `-i`, as for `R`:

```scala mdoc:passthrough
lesson.show("eigen(U)", "U * [[1], [0], [0]]")
```

</details>

## The power method

**Read:** Austin, [section 5.2](https://understandinglinearalgebra.org/sec-power-method.html),
subsections 5.2.1 and 5.2.2. Study them before going on.

**Key idea.**

- Write the start as a combination of eigenvectors, `x₀ = c₁v₁ + … + cₙvₙ`. Then
  `Aᵏx₀ = c₁λ₁ᵏv₁ + … + cₙλₙᵏvₙ`. Each component is multiplied by its eigenvalue at every step.
- Suppose one eigenvalue `λ₁` is strictly larger in absolute value than all the others. We call
  it the *dominant* eigenvalue. At every step, each other component shrinks by the factor
  `|λᵢ/λ₁| < 1` relative to the `v₁` component. So `Aᵏx₀` turns towards the line of `v₁`.
- This works from almost any start, provided `c₁ ≠ 0`. A start with no `v₁` component, such as
  another eigenvector, never finds `v₁`.
- The direction settles, but the vector does not: its length grows or shrinks like `|λ₁|ᵏ`.
  Austin scales each step by the largest entry. This lesson divides by the length at the end.
- Once `x` lies close to the line of `v₁`, `Ax ≈ λ₁x`. So the quotient `x·Ax / x·x` is close to
  `λ₁`. Austin reads `λ₁` from the scaling factors instead.
- The usual trap: with no dominant eigenvalue, nothing settles. Examples are `2` and `-2`, or a
  conjugate pair (see "Where the habit fails" below).

**Worked example.** Let's watch the tug-of-war on Austin's Example 5.2.3. It takes
`H = [[2, 1], [1, 2]]`, with the eigenvalue `3` for `v₁ = (1, 1)` and `1` for `v₂ = (-1, 1)`. It
starts from `x₀ = (1, 0) = ½v₁ - ½v₂`. *Predict* the first three products before you open the
block.

```scala mdoc:passthrough
lesson.show("H := [[2, 1], [1, 2]]", "H * [[1], [0]]", "H^2 * [[1], [0]]", "H^3 * [[1], [0]]")
```

The products are `(2, 1)`, `(5, 4)` and `(14, 13)`. The two entries draw closer in ratio. That is
the direction turning towards `(1, 1)`.

Now take ten steps, then read the direction and the quotient. `norm` gives the length, as in
[LA 01C](../01c/):

```scala mdoc:passthrough
lesson.show("x := H^10 * [[1], [0]]", "x / norm(x)", "dot(x, H * x) / dot(x, x)")
```

In exact terms, `H¹⁰x₀ = ½·3¹⁰v₁ - ½v₂ = (29525, 29524)`. Scaled to length 1, it is
`(29525, 29524)/√1743392201`. Exact mode keeps this as a root. It is almost
`(1, 1)/√2 ≈ (0.70711, 0.70711)`. The quotient is the fraction `5230176602/1743392201`, which is
`3 - 1/1743392201`.

Why is the quotient so close to `3`? At every step, the `v₂` component was multiplied by `1/3`
relative to the `v₁` component. After ten steps it is `3¹⁰ = 59049` times smaller. Leonardo's own
`eigen` refines the same idea. It uses the QR iteration, a power method that works on all the
directions at once.

**Your turn.**

1. *By hand, then check.* For `S = [[0.5, 0.2], [0.4, 0.7]]` and `x₀ = (1, 0)`, compute `x₁ = Sx₀`
   and `x₂ = Sx₁` by hand. Then take thirty steps with the tool, and read off the dominant
   eigenvalue and the direction of its eigenvector. (Austin, Activity 5.2.4.)
2. *With the tool.* Find the eigenvalues of `M = [[0.4, 0.3], [0.6, 0.7]]` and the vector that
   `Mᵏ(0, 1)` approaches. Why do the entries of the limit add up to 1? (Austin, section 4.2,
   exercise 8.)
3. *Explain why.* `A` has the eigenvalues `4` and `-3`, and `B` has `4` and `1`. To reach the
   same accuracy, which needs more steps of the power method? (Austin, section 5.2, exercise 6.)

The link under this block opens the REPL with `S` and `M` defined. In exact mode, a decimal you
type is read as the fraction it is:

```scala mdoc:passthrough
lesson.show("S := [[0.5, 0.2], [0.4, 0.7]]", "M := [[0.4, 0.3], [0.6, 0.7]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The dominant eigenvalue is `0.9`, and the direction is that of `(1, 2)`. By hand,
`x₁ = (0.5, 0.4)` and `x₂ = (0.25 + 0.08, 0.2 + 0.28) = (0.33, 0.48)`. The eigenvalues are `0.9`
and `0.3`, from the trace `1.2` and the determinant `0.27`. So the vector itself shrinks like
`0.9ᵏ`, and that is why we read only its direction. Scaled to length 1, `(1, 2)` is
`(0.44721, 0.89443)`:

```scala mdoc:passthrough
lesson.show("S * [[1], [0]]", "S * (S * [[1], [0]])", "y := S^30 * [[1], [0]]", "y / norm(y)",
            "dot(y, S * y) / dot(y, y)")
```

**2.** The eigenvalues are `1` and `0.1`, and `Mᵏ(0, 1)` approaches `(1/3, 2/3)`, an eigenvector
for `1`. At every step, the other component is multiplied by `0.1`. Each column of `M` adds up to
1, so multiplying by `M` keeps the sum of the entries. The start `(0, 1)` has the sum 1:

```scala mdoc:passthrough
lesson.show("eigen(M)", "M^30 * [[0], [1]]")
```

Here `λ₁ = 1`, so the vector neither grows nor shrinks, and it needs no scaling.

**3.** `A` needs more steps. At every step, the unwanted component is multiplied by `3/4`
relative to the dominant one for `A`, and by `1/4` for `B`. After ten steps that is `(3/4)¹⁰`,
about `0.056`, against `(1/4)¹⁰`, about one in a million:

```scala mdoc:passthrough
lesson.show("(3/4)^10", "(1/4)^10")
```

</details>

## Where the habit fails

Repeating an operation usually makes things settle. Here it does not, when two eigenvalues are
equally large. `G = [[0, -1], [-4, 0]]` (Austin, section 5.2, exercise 4) has the eigenvalues `2`
and `-2`. *Predict* the first three steps from `(1, 0)`. Nested products keep the answers exact:

```scala mdoc:passthrough
lesson.show("G := [[0, -1], [-4, 0]]", "eigen(G)", "G * [[1], [0]]", "G * (G * [[1], [0]])",
            "G * (G * (G * [[1], [0]]))")
```

The iterates are `(0, -4)`, `(4, 0)` and `(0, -16)`. They jump between the two axes and grow
fourfold every two steps. So the direction never settles. Why does neither component win? Because
`|2| = |-2|`: the two teams pull equally hard. The quarter turn `R` of the first cycle fails in
the same way. Its eigenvalues `i` and `-i` also have the same size, and `R` turns every vector
forever.

## Recall

Close this page and write down, without looking:

1. why the non-real eigenvalues of a real matrix come in pairs;
2. how the trace and the determinant relate to the eigenvalues;
3. what the power method does, what it finds, and when it fails.

<details markdown="1">
<summary>Compare with</summary>

1. The characteristic polynomial has real coefficients, so the conjugate of a root is a root.
2. The trace is the sum of the eigenvalues, and the determinant is their product, counted with
   multiplicity. For a `2 × 2` matrix they give the characteristic polynomial
   `λ² - (trace)λ + det`.
3. It multiplies a start by `A` again and again. Suppose one eigenvalue is strictly largest in
   absolute value, and the start has a component along its eigenvector. Then the direction
   approaches that eigenvector, and `x·Ax / x·x` approaches the eigenvalue. With two eigenvalues
   of the same size, it never settles.

</details>

## Mixed practice

1. Find the eigenvalues of `[[2, 3], [3, 2]]` from its trace and determinant alone, then an
   eigenvector for each. Which direction does the power method find from `(1, 0)`?
2. A real `3 × 3` matrix has the eigenvalues `2` and `1 + i`. What is the third, and what are its
   trace and determinant? Check on `E = [[2, 0, 0], [0, 1, -1], [0, 1, 1]]`.
3. The power method on a matrix gives the eigenvalue `3` with the eigenvector `v` from one start,
   and `3` with an eigenvector `w`, not a multiple of `v`, from another. What can you conclude
   about the eigenspace of `3`? (Austin, section 5.2, exercise 7.)
4. In the worked example of the power method, `x₀ = (1, 0) = ½v₁ - ½v₂`. Since `v₁ = (1, 1)` and
   `v₂ = (-1, 1)` are orthogonal, find these weights by projection, as in [LA 05A](../05a/).

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Use paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The eigenvalues are `5` and `-1`, with the eigenvectors `(1, 1)` and `(-1, 1)`. The power
method finds the line of `(1, 1)`. The trace is `4` and the determinant is `4 - 9 = -5`, so the
characteristic polynomial is `λ² - 4λ - 5 = (λ - 5)(λ + 1)`. The dominant eigenvalue is `5`, and
`(1, 0) = ½(1, 1) - ½(-1, 1)` has a component along `(1, 1)`:

```scala mdoc:passthrough
lesson.show("eigen([[2, 3], [3, 2]])", "[[2, 3], [3, 2]] * [[1], [1]]", "[[2, 3], [3, 2]] * [[-1], [1]]")
```

**2.** The third eigenvalue is `1 - i`. The trace is `2 + (1 + i) + (1 - i) = 4`, and the
determinant is `2·(1 + i)(1 - i) = 2·2 = 4`. `E` has the block `[[1, -1], [1, 1]]`. Its
characteristic polynomial `λ² - 2λ + 2` has the roots `1 ± i`:

```scala mdoc:passthrough
lesson.show("E := [[2, 0, 0], [0, 1, -1], [0, 1, 1]]", "eigen(E)", "trace(E)", "det(E)")
```

**3.** The eigenspace of `3` has dimension at least 2. It holds both `v` and `w`, which are
independent ([LA 06A](../06a/)). So `3` is a repeated eigenvalue. The power method lands on
whichever vector of that plane the start's components point to. No computation is needed.

**4.** The weights are `½` and `-½`: `x₀·v₁ / v₁·v₁ = 1/2` and `x₀·v₂ / v₂·v₂ = -1/2`. The
projections give the weights directly, because the eigenvectors of `H` are orthogonal:

```scala mdoc:passthrough
lesson.show("dot([[1], [0]], [[1], [1]]) / dot([[1], [1]], [[1], [1]])",
            "dot([[1], [0]], [[-1], [1]]) / dot([[-1], [1]], [[-1], [1]])")
```

</details>

## More practice

Exercises 6 and 8 at the end of Austin's
[section 4.2](https://understandinglinearalgebra.org/sec-eigen-find.html) (subsection 4.2.7), and
exercises 4 to 9 at the end of
[section 5.2](https://understandinglinearalgebra.org/sec-power-method.html) (subsection 5.2.5).
Where Austin uses Sage's `power` command, multiply by the matrix in Leonardo.

## Next

[LA 07A](../07a/) takes a whole basis of eigenvectors. These are the components that the power
method multiplied one by one. With them, it writes a matrix as `PDP⁻¹` and computes its powers
through the diagonal matrix. It also finds the long run of a Markov chain. That is a matrix like
`M` above, whose columns add up to 1.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
Activity 4.2.2 (item 6), the matrix and characteristic equation of Activity 4.2.18 (item 5),
exercises 6 and 8 of section 4.2, exercise 9(d) of section 4.1, Example 5.2.3, the matrix and
start of Activity 5.2.4, and exercises 4, 6 and 7 of section 5.2. **Changes:** the computations
are done with Leonardo where the book uses Sage, the trace check and the quotient `x·Ax / x·x`
are added, the power method divides by the length where the book scales by the largest entry,
and the prose is this course's own; no passage of the book is reproduced. The warm-up, the
trace-and-determinant check on `B`, the second exercise of the first cycle (`Q`), and mixed
practice 1, 2 and 4 are the course's own. The picture was made with an image generator from the
course's own prompt; its stick-figure alternative is set in Comic Neue (SIL Open Font License
1.1).

*Checked against Leonardo 3.9.0.*
