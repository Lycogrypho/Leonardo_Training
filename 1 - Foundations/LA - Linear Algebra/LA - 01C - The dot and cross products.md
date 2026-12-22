---
title: "LA 01C - The dot and cross products"
permalink: /la/01c/
nav_order: 3
parent: "LA - Linear Algebra"
grand_parent: "Foundations"
---

# LA 01C - The dot and cross products

**Goal:** after this lesson you can measure vectors with the dot product: their lengths, the angle
between two of them, and whether they are orthogonal. You can also build a vector orthogonal to
two given vectors of ℝ³ with the cross product.

**Before you start**

- **Prerequisites:** [LA 01A](../01a/) and [LA 01B](../01b/).
- **Study first:** Austin, *Understanding Linear Algebra*,
  [section 6.1, The dot product](https://understandinglinearalgebra.org/sec-dot-product.html),
  subsections 6.1.1 and 6.1.2. Subsection 6.1.3, on k-means clustering, is an application you may
  leave for later. Austin has no cross product. For it, study Kuttler, *A First Course in Linear
  Algebra*,
  [section 4.9, The cross product](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.09%3A_The_Cross_Product),
  up to the box product.
- **Alternatives:** Kuttler,
  [4.4](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.04%3A_Length_of_a_Vector)
  and
  [4.7](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.07%3A_The_Dot_Product).
  Nicholson, *Linear Algebra with Applications*,
  [4.2](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/04%3A_Vector_Geometry/4.02%3A_Projections_and_Planes)
  (its parts on the dot product and angles and on the cross product) and
  [4.3](https://math.libretexts.org/Bookshelves/Linear_Algebra/Linear_Algebra_with_Applications_(Nicholson)/04%3A_Vector_Geometry/4.03%3A_More_on_the_Cross_Product).
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up and the recall.

**You will use:**
[`dot`, `norm` and `cross`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms),
[`acos` and `sin`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#mathematical-functions),
the constant [`pi`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#built-in-constants),
`exact off` and `exact on` around one line
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)), and
[`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation) for one
equation in one unknown.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. `A` is `2 × 3` and `B` is `3 × 4`. What size is `AB`? Is `BA` defined?
2. If `AB = [[1, 2], [3, 4]]`, what is `BᵀAᵀ`?
3. Write `(5, 4)` as a combination of `(1, 1)` and `(1, -1)`.

<details markdown="1">
<summary>Answers</summary>

1. `AB` is `2 × 4`. `BA` is not defined. It would be `3 × 4` times `2 × 3`, and the inner sizes
   `4` and `2` differ.
2. The answer is `[[1, 3], [2, 4]]`. `BᵀAᵀ = (AB)ᵀ`, so it is the transpose of the given product.
3. `(5, 4) = 9/2·(1, 1) + 1/2·(1, -1)`. The weights solve `c + d = 5`, `c - d = 4`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

So far we have added vectors, scaled them and multiplied them by matrices. But how long is a
vector, and what angle do two vectors make? The dot product answers both. From one number, `v·w`,
come the length of a vector and the angle between two vectors. It also gives the most useful
relation in the rest of the course, *orthogonality*. Projections
([LA 05A](../05a/)), least squares ([LA 05B](../05b/)), symmetric matrices ([LA 08A](../08a/))
and the SVD ([LA 09A](../09a/)) are all built on it.

Think of pulling a sled with a rope. Only the part of your pull that goes along the path moves the
sled. If you pull along the path, all of it counts. If you pull at an angle, less of it counts. If
you pull straight up, at a right angle to the path, none of it counts. The dot product measures
exactly that: how much of one vector goes along another. When the answer is zero, the two vectors
are orthogonal.

![Two people in winter coats pull loaded sleds across a snowy field. On the left, a red-faced man pulls his rope straight up, at a right angle marked beside it, and his sled stays put. On the right, a woman pulls her rope low, along the path, and her sled glides forward. The caption reads: Only the part of the pull along the path counts. Pull at a right angle, and the dot product is zero.](LA%20-%2001C%20-%20Comic.png)

<!-- Alternative picture: LA - 01C - Comic.svg, the stick-figure version of the same metaphor. -->

The lesson has two cycles. The first covers the dot product, length and angle. The second covers
the cross product, which builds a vector of ℝ³ orthogonal to two given ones.

## The dot product, length and angle

**Read:** Austin, [section 6.1](https://understandinglinearalgebra.org/sec-dot-product.html),
subsections 6.1.1 and 6.1.2. Study them before going on.

**Key idea.**

- The *dot product* of two vectors of ℝᵐ is the number `v·w = v₁w₁ + v₂w₂ + … + vₘwₘ`.
- The length comes from `v·v = |v|²`, so `|v| = √(v·v)`.
- The angle comes from `v·w = |v||w| cos θ`, where `θ` is the angle between `v` and `w`. So the
  sign of `v·w` tells you the kind of angle before any arithmetic. It is positive for an acute
  angle and negative for an obtuse one.
- `v` and `w` are *orthogonal* when `v·w = 0` (Austin, Definition 6.1.9).
- `vᵀw` is a row times a column ([LA 01B](../01b/)). It holds the same sum, but as a `1 × 1`
  matrix.
- The usual trap: a length is often a square root, such as `√13`, and no fraction is equal to it.
  Exact mode keeps it as a root. But an angle computed from it with `acos` comes back as a
  decimal.

**Worked example.** First, switch on the two settings this course uses throughout. One is exact
arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the stacked
matrix display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start with two dot products from Austin: `(2, -3)·(4, 1)` in subsection 6.1.1, and
`(2, 0, -3, 1)·(-1, 3, 1, 2)` in Example 6.1.3. *Predict* both, and what `vᵀw` gives for the
first pair.

```scala mdoc:passthrough
lesson.show("dot([[2], [-3]], [[4], [1]])", "transpose([[2], [-3]]) * [[4], [1]]",
            "dot([[2], [0], [-3], [1]], [[-1], [3], [1], [2]])")
```

`dot` answers the numbers `5` and `-3`. The row times the column holds the same `5`, but as a
`1 × 1` matrix. A `1 × 1` matrix does not add to a number, and that is why the course uses `dot`.

How long is `v = (3, 2)`, and what angle does it make with `w = (-1, 3)`? These are the vectors of
Austin's Activity 6.1.7. `norm` is the length, and `acos` answers in radians. `180/pi` converts the
angle to degrees. Exact mode keeps `pi` a symbol beside the decimal angle. So the conversion runs
with `exact off` for that one line, and `exact on` comes straight back. *Predict* `v·v` and
whether the angle is acute.

```scala mdoc:passthrough
lesson.show("v := [[3], [2]]", "w := [[-1], [3]]", "dot(v, v)", "norm(v)",
            "acos(dot(v, w)/(norm(v)*norm(w)))",
            "exact off", "acos(dot(v, w)/(norm(v)*norm(w))) * 180/pi", "exact on")
```

`v·v = 13`, so `|v| = √13`. Exact mode keeps it as a root
([R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). `acos` answers a decimal,
`1.30454` radians, which is `74.74488` degrees. The angle is acute, as `v·w = 3 > 0` said
in advance.

For which `k` is `(6, k)` orthogonal to `w`? Orthogonality turns this question into an equation.
`solve` answers one equation in one unknown:

```scala mdoc:passthrough
lesson.show("solve(dot([[6], [k]], w) = 0, k)", "dot([[6], [k]], w)")
```

The answer is `k = 2`. `solve` also binds its answer, so `k` is `2` from here on
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). The second line is the check:
`(6, 2)·(-1, 3) = 0`.

**Your turn.**

1. *By hand, then check.* For `p = (1, -2, 2)`, `q = (1, 1, 1)` and `r = (0, 2, -1)`, compute
   `p·p`, `p·q`, `p·r` and `|p|`, and find the `m` that makes `p` orthogonal to `m·q + 5r`.
   (Austin, section 6.1, exercise 2.) Then say whether any two of `p`, `q` and `r` are orthogonal.
2. *With the tool.* Find the angle between `g = (-1, 1, 2)` and `h = (2, 1, -1)` in degrees. Before
   computing, say from the sign of `g·h` whether it is acute or obtuse. (Kuttler, Example 4.7.4.)
3. *Explain why.* Why is `v·v` never negative, and zero only for the zero vector? What does that
   say about a vector that is orthogonal to itself?

The link under this block opens the REPL with the vectors of exercises 1 and 2 already defined:

```scala mdoc:passthrough
lesson.show("p := [[1], [-2], [2]]", "q := [[1], [1], [1]]", "r := [[0], [2], [-1]]",
            "g := [[-1], [1], [2]]", "h := [[2], [1], [-1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `p·p = 9`, `p·q = 1`, `p·r = -6`, `|p| = 3`, and `m = 30`. No two of the three vectors are
orthogonal. The dot product distributes over combinations, so
`p·(m·q + 5r) = m(p·q) + 5(p·r) = m - 30`. This is zero for `m = 30`. For the pairs,
`p·q = 1`, `p·r = -6` and `q·r = 1`, and none of them is zero. The question about pairs is the
course's own.

```scala mdoc:passthrough
lesson.show("dot(p, p)", "dot(p, q)", "dot(p, r)", "dot(q, r)", "norm(p)",
            "solve(m*dot(p, q) + 5*dot(p, r) = 0, m)", "dot(p, 30*q + 5*r)")
```

**2.** The angle is 120 degrees. It is obtuse, as `g·h = -3 < 0` predicts. Both lengths are `√6`, so
`cos θ = -3/6 = -1/2`, and `θ = 2π/3`. `acos` answers it as a decimal, `2.0944` radians.

```scala mdoc:passthrough
lesson.show("dot(g, h)", "acos(dot(g, h)/(norm(g)*norm(h)))",
            "exact off", "acos(dot(g, h)/(norm(g)*norm(h))) * 180/pi", "exact on")
```

**3.** `v·v = v₁² + … + vₘ²` is a sum of squares, so it is never negative. It is zero only when
every entry is zero. A vector orthogonal to itself has `v·v = 0`, so it is the zero vector. For
`(-3, 4)`, the two squares `9` and `16` add up to `25`:

```scala mdoc:passthrough
lesson.show("dot([[-3], [4]], [[-3], [4]])")
```

</details>

## The cross product

**Read:** Kuttler,
[section 4.9](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.09%3A_The_Cross_Product),
up to the box product. Study it before going on.

**Key idea.**

- For `u` and `v` in ℝ³, `u × v = (u₂v₃ - u₃v₂, u₃v₁ - u₁v₃, u₁v₂ - u₂v₁)` (Kuttler,
  Theorem 4.9.1). It exists only in ℝ³.
- **`u × v` is orthogonal to both `u` and `v`.** The three vectors `u`, `v`, `u × v` follow the
  right-hand rule (Definition 4.9.2).
- Its length is `|u||v| sin θ`, the area of the parallelogram that `u` and `v` span (Example
  4.9.2).
- The order matters, as for matrix products: `v × u = -(u × v)`. Also, `u × u = 0` (Proposition
  4.9.1).
- The usual trap: the middle entry is `u₃v₁ - u₁v₃`, not `u₁v₃ - u₃v₁`. A wrong sign there still
  gives a vector, but not an orthogonal one. So check the result with two dot products.

**Worked example.** What happens when we swap the factors? *Predict* the cross product of the
first two coordinate vectors, in both orders.

```scala mdoc:passthrough
lesson.show("cross([[1], [0], [0]], [[0], [1], [0]])", "cross([[0], [1], [0]], [[1], [0], [0]])")
```

`(1, 0, 0) × (0, 1, 0)` is `(0, 0, 1)`, as the right-hand rule says. Exchanging the factors
reverses the result. Now take two vectors of the course's own, `a = (1, 2, 0)` and
`b = (0, 1, 3)`. The next block checks orthogonality and compares `|a × b|` with `|a||b| sin θ`.
The right side of `n := cross(a, b)` has names in it. So Leonardo stores the formula and echoes it
with its current value below ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). Typing
`n` shows the value alone.

```scala mdoc:passthrough
lesson.show("a := [[1], [2], [0]]", "b := [[0], [1], [3]]", "n := cross(a, b)", "n",
            "dot(a, n)", "dot(b, n)", "norm(n)",
            "norm(a)*norm(b)*sin(acos(dot(a, b)/(norm(a)*norm(b))))")
```

`a × b = (6, -3, 1)`, and it is orthogonal to `a` and to `b`. Its length is `√46 ≈ 6.78233`. The
value of `|a||b| sin θ` goes through `acos`, so it prints as a decimal. It agrees to every digit
shown.

**Your turn.**

1. *By hand, then check.* Compute `s × t` for `s = (1, -1, 2)` and `t = (3, -2, 1)`, and check
   that it is orthogonal to both. (Kuttler, Example 4.9.1.)
2. *With the tool.* Find the area of the parallelogram spanned by `s` and `t` (Kuttler, Example
   4.9.2), and a vector of length 1 orthogonal to both.
3. *Explain why.* Why is `u × (c·u) = 0` for every vector `u` of ℝ³ and every number `c`? Answer
   with the parallelogram.

```scala mdoc:passthrough
lesson.show("s := [[1], [-1], [2]]", "t := [[3], [-2], [1]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `s × t = (3, 5, 1)`. Entry by entry, it is `(-1)·1 - 2·(-2) = 3`, `2·3 - 1·1 = 5`, and
`1·(-2) - (-1)·3 = 1`. Both dot products are zero:

```scala mdoc:passthrough
lesson.show("cross(s, t)", "dot(s, cross(s, t))", "dot(t, cross(s, t))")
```

**2.** The area is `|s × t| = √35`, about `5.916`. The vector `(s × t)/|s × t|` is about
`(0.507, 0.845, 0.169)`. It has length 1, and it is orthogonal to both because it is a positive
multiple of `s × t`. Its negative is the other answer.

```scala mdoc:passthrough
lesson.show("norm(cross(s, t))", "cross(s, t) / norm(cross(s, t))", "norm(cross(s, t) / norm(cross(s, t)))")
```

**3.** `u` and `c·u` lie on one line, so the parallelogram they span is flat and its area is zero.
Put another way, the angle between them is `0` or `180` degrees, and `sin θ = 0`. A vector of
length zero is the zero vector. Here is the check with exercise 1's `s`:

```scala mdoc:passthrough
lesson.show("cross(s, s)", "cross(s, 2*s)")
```

</details>

## Recall

Close this page and write down, without looking:

1. how to compute `v·w`, and what kind of object it is;
2. how the length of a vector and the angle between two vectors come from the dot product;
3. the test for orthogonality;
4. what `u × v` is orthogonal to, and what its length measures.

<details markdown="1">
<summary>Compare with</summary>

1. Multiply the vectors entry by entry and add. The result is a number, not a vector.
2. `|v| = √(v·v)`, and `cos θ = v·w/(|v||w|)` for non-zero `v` and `w`.
3. `v` and `w` are orthogonal when `v·w = 0`.
4. It is orthogonal to both `u` and `v`. Its length, `|u||v| sin θ`, is the area of the
   parallelogram they span.

</details>

## Mixed practice

1. Is `(1, 1, 1)` orthogonal to every combination of `(1, -1, 0)` and `(0, 1, -1)`? Why?
2. For `x = (1, 2, 2)`, compute `xᵀx` and `x·x`. What is `|x|`?
3. Turn `(3, 4)` a quarter turn by multiplying it by `[[0, -1], [1, 0]]`. Check that the result is
   orthogonal to `(3, 4)` and has the same length. (Austin, Preview Activity 6.1.1.)
4. Find the area of the triangle with vertices `(1, 2, 3)`, `(0, 2, 5)` and `(5, 1, 2)`.
   (Kuttler, Example 4.9.3.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, use paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** Yes. `(1, 1, 1)` is orthogonal to both vectors, and the dot product distributes over
combinations. So `(1, 1, 1)·(c·(1, -1, 0) + d·(0, 1, -1)) = c·0 + d·0 = 0` for every `c` and `d`.
Here is the check with `c = 2` and `d = -5`:

```scala mdoc:passthrough
lesson.show("dot([[1], [1], [1]], [[1], [-1], [0]])", "dot([[1], [1], [1]], [[0], [1], [-1]])",
            "dot([[1], [1], [1]], 2*[[1], [-1], [0]] - 5*[[0], [1], [-1]])")
```

**2.** `xᵀx` is the `1 × 1` matrix holding `9`, `x·x` is the number `9`, and `|x| = 3`.

```scala mdoc:passthrough
lesson.show("x := [[1], [2], [2]]", "transpose(x) * x", "dot(x, x)", "norm(x)")
```

**3.** The product is `(-4, 3)`. As in [LA 01A](../01a/), it is a combination of the matrix's
columns: `3·(0, 1) + 4·(-1, 0)`. Its dot product with `(3, 4)` is `-12 + 12 = 0`, and both
lengths are `5`.

```scala mdoc:passthrough
lesson.show("T := [[0, -1], [1, 0]]", "T * [[3], [4]]", "dot([[3], [4]], T * [[3], [4]])", "norm(T * [[3], [4]])")
```

**4.** The area is `√54/2 = 3√6/2`, about `3.674`. It is half the parallelogram spanned by two
sides. From the first vertex, the sides are `(-1, 0, 2)` and `(4, -1, -1)`. Their cross product
is `(2, 7, 1)`, of length `√54`.

```scala mdoc:passthrough
lesson.show("cross([[0], [2], [5]] - [[1], [2], [3]], [[5], [1], [2]] - [[1], [2], [3]])",
            "norm(cross([[0], [2], [5]] - [[1], [2], [3]], [[5], [1], [2]] - [[1], [2], [3]])) / 2")
```

</details>

## More practice

Austin's exercises 1, 3, 4, 6 and 7 at the end of
[section 6.1](https://understandinglinearalgebra.org/sec-dot-product.html) (subsection 6.1.5).
Then the cross-product exercises in Kuttler's
[exercises for chapter 4](https://math.libretexts.org/Bookshelves/Linear_Algebra/A_First_Course_in_Linear_Algebra_(Kuttler)/04%3A_R/4.E%3A_Exercises).

## Next

[LA 02A](../02a/) turns to linear systems. There, elimination decides whether a vector is a
combination of given vectors. [LA 01A](../01a/) could ask that question, but it could not yet
answer it in general.

## Sources and licence

The worked examples and some exercises take their numbers from Austin, *Understanding Linear
Algebra* (CC BY 4.0, [understandinglinearalgebra.org](https://understandinglinearalgebra.org/)):
the dot product in subsection 6.1.1, Example 6.1.3, Activity 6.1.7, exercise 2 of section 6.1,
and Preview Activity 6.1.1; and from Kuttler, *A First Course in Linear Algebra* (CC BY 4.0,
Lyryx): Examples 4.7.4, 4.9.1, 4.9.2 and 4.9.3. **Changes:** the computations are done with
Leonardo where Austin uses Sage. The questions about orthogonal pairs, unit vectors and `v·v` are
the course's own, and so is the prose. No passage of either book is reproduced. The warm-up, the
vectors `a` and `b` of the cross-product example, and mixed practice 1 and 2 are the course's own.
The picture was made with an image generator from the course's own prompt. Its
stick-figure alternative is set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
