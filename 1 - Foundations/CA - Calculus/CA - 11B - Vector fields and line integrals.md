---
title: "CA 11B - Vector fields and line integrals"
permalink: /ca/11b/
nav_order: 35
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 11B - Vector fields and line integrals

**Goal:** after this lesson you can decide whether a vector field is conservative, find its
potential, and compute the work of a field along a curve, either from a parametrisation or from
the potential at the two ends.

**Before you start**

- **Prerequisites:** [CA 11A](../11a/) (curves and integrals along them), [CA 09B](../09b/) (the
  gradient), [CA 09A](../09a/) (partial derivatives) and [LA 01C](../../la/01c/) (the dot
  product).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus*,
  [section 2.1, Definitions and First Examples](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_vfDefs.html),
  [section 2.3, Conservative Vector Fields](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_conservativeFields.html),
  and [section 2.4, Line Integrals](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_workIntegrals.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [15.2](https://opentext.uleth.ca/apex-calculus/sec_vector_fields.html) (subsection 15.2.1,
  vector fields and the del operator) and
  [15.3](https://opentext.uleth.ca/apex-calculus/sec_line_int_vf.html) (line integrals over
  vector fields, and the fundamental theorem of line integrals).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:** [`grad` and `curl`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus).
As in [CA 11A](../11a/), you also use [`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation),
[`dot`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms), the
definite [`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration)
and [`expand`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Find the speed of `r(t) = (3t, 4t)` and the length of its path for `0 ≤ t ≤ 2`.
2. Why does `∫_C f ds` not change when `C` is travelled backwards?
3. Compute the gradient of `x²y` at `(1, 2)`.

<details markdown="1">
<summary>Answers</summary>

1. The speed is `5`, the length of `(3, 4)`, and the length of the path is `5 · 2 = 10`.
2. `ds` is a length, and a length is never negative. So the direction of travel does not enter.
3. The gradient at `(1, 2)` is `(4, 1)`. In general it is `(2xy, x²)`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How much work does a force do on a particle that moves along a curve? A *vector field* puts an
arrow at every point. It may be the velocity of a fluid, a force or a gradient. The work of a
force along a curve is a new integral along the curve, `∫_C F · dr`. Unlike the `∫_C f ds` of
[CA 11A](../11a/), it depends on the direction of travel. Some fields are gradients of a function.
These are the *conservative* fields, and the function is their *potential*. For them, the work
depends only on the two ends of the path. If you recognise such a field and find its potential,
you do not need the integral at all.

Think of a mountain. Gravity along its slopes is conservative. You may take the zigzag trail or
the straight one from the hut at `A` to the summit at `B`. Either way, the climb is the height at
`B` minus the height at `A`. The height map is the potential. A whirlpool is different. Row once
round its drain with the current, and you are back where you began. Yet the current has pushed you
all the way. No height map can describe that. A test with derivatives, the curl, spots the
whirlpool, but only where the field has no hole. The drain in the middle is exactly such a hole.

![Two panels. Left: two hikers climb a mountain from a hut at A to the summit B, one by a zigzag trail and one straight up, and one says that whichever way, the climb is the height at B minus the height at A. Right: a rower circles the drain of a whirlpool and says that he is back where he started, and the current pushed him the whole way round.](CA%20-%2011B%20-%20Comic.svg)

The lesson has two cycles. The first covers vector fields and potentials. The second covers line
integrals. A last section shows the whirlpool that passes the test.

## Vector fields and potentials

**Read:** CLP-4, [section 2.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_vfDefs.html)
and [section 2.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_conservativeFields.html).
Study them before going on.

**Key idea.**

- A vector field `F` assigns a vector to each point (CLP-4, Definition 2.1.1). In Leonardo it is
  a column whose entries are formulas in `x`, `y` and `z`.
- `F` is *conservative* when `F = ∇φ` for some function `φ`, its *potential*. Adding a constant
  to `φ` gives another potential (Definition 2.3.1). Physicists write `F = -∇φ` (Warning 2.3.2).
- The *screening test* (Theorem 2.3.9): if `F = (F₁, F₂)` is conservative, then
  `∂F₁/∂y = ∂F₂/∂x`. If `F = (F₁, F₂, F₃)` is conservative, then its *curl* `∇ × F` is zero
  (Definition 2.3.8). A plane field is tested as `(F₁, F₂, 0)`, and the third entry of its curl is
  `∂F₂/∂x - ∂F₁/∂y`. What the curl measures is the subject of [CA 11E](../11e/). Here it is a
  test.
- **The usual trap: the test only goes one way (Warning 2.3.10).** A curl that is not zero proves
  that `F` is not conservative. A zero curl alone does not prove that it is.
- To find a potential, integrate `F₁` in `x`, with a "constant" that may depend on `y` and `z`.
  Differentiate in `y`, and compare with `F₂` to find that constant's `y`-part. Then do the same
  with `z` and `F₃`. Check with `grad` at the end.
- `curl` writes its entries unsimplified, and `expand` collects them. To compare two fields,
  `expand` their difference and look for zeros.

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start with two fields that fail the test. One is CLP-4's Example 2.3.12, `F = (y, -z, x)`.
The other is the vortex of Example 2.3.11, `(-y, x)` (with `Ω = 1`), tested as a field of space
with third entry `0`. `curl` takes the field and then the coordinates, in order. *Predict* both
curls.

```scala mdoc:passthrough
lesson.show("curl([[y], [-z], [x]], x, y, z)", "curl([[-y], [x], [0]], x, y, z)")
```

Neither curl is zero, so neither field is conservative.

What does a field that passes look like? CLP-4's Example 2.3.13 passes the test. `curl` leaves
its entries unsimplified, and `expand` shows that they vanish:

```scala mdoc:passthrough
lesson.show("F := [[y^2 + 2*x*z^2 - 1], [(2*x + 1)*y], [2*x^2*z + z^3]]", "curl(F, x, y, z)",
            "expand curl(F, x, y, z)")
```

Now we find the potential, step by step. `p1` integrates `F₁` in `x`. The difference between `F₂`
and `∂p1/∂y` is what the missing term must contribute in `y`. Its integral, `y²/2`, is added by
hand. The same comparison with `F₃` gives the `z`-part. *Predict* each difference before you open
the block.

```scala mdoc:passthrough
lesson.show("p1 := integral(y^2 + 2*x*z^2 - 1, x)", "p1", "expand (2*x + 1)*y - derive(p1, y)",
            "p2 := p1 + y^2/2", "expand 2*x^2*z + z^3 - derive(p2, z)", "phi := p2 + z^4/4",
            "expand grad(phi, x, y, z) - F", "expand phi")
```

The missing terms are `y²/2` and `z⁴/4`. The potential is CLP's
`φ = xy² + x²z² - x + y²/2 + z⁴/4`, and the zero column confirms that `∇φ = F`.

**Your turn.**

1. *By hand, then check.* Find a potential for `A = (x + y, x - y)`, or show that none exists.
   (CLP-4, section 2.3, exercise 6.)
2. *With the tool.* Is `B = (x²yz + xz, x³z/3 + y, x³y/3 + x²/2 + y)` conservative? (CLP-4,
   section 2.3, exercise 8.)
3. *Explain why.* If `φ` is a potential of `F`, why is `F + (a, b, c)` conservative for every
   choice of constants `a`, `b` and `c`? Check it on the `F` of the worked example with
   `(2, -3, 5)`. (CLP-4, section 2.3, exercise 3.)

The link under this block opens the REPL with the fields of the exercises defined. The `F` and
`phi` of the worked example are still there:

```scala mdoc:passthrough
lesson.prepare("A := [[x + y], [x - y]]", "B := [[x^2*y*z + x*z], [x^3*z/3 + y], [x^3*y/3 + x^2/2 + y]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** A potential is `x²/2 + xy - y²/2`. The test passes, since `∂(x + y)/∂y = 1` and
`∂(x - y)/∂x = 1`. Integrating `x + y` in `x` gives `x²/2 + xy`. Its `y`-derivative is `x`, which
falls short of `x - y` by `-y`. So the missing term is `-y²/2`:

```scala mdoc:passthrough
lesson.show("expand curl([[x + y], [x - y], [0]], x, y, z)", "expand grad(x^2/2 + x*y - y^2/2, x, y) - A")
```

**2.** No: its curl is `(1, 0, 0)`. Two of the three conditions hold, and that makes the field
look conservative. The first condition fails, since `∂B₃/∂y = x³/3 + 1` while `∂B₂/∂z = x³/3`:

```scala mdoc:passthrough
lesson.show("expand curl(B, x, y, z)")
```

**3.** `φ + ax + by + cz` is a potential of `F + (a, b, c)`, because its gradient is
`∇φ + (a, b, c)`. So the gradient of `φ + 2x - 3y + 5z` differs from `F` by exactly `(2, -3, 5)`:

```scala mdoc:passthrough
lesson.show("expand grad(phi + 2*x - 3*y + 5*z, x, y, z) - F")
```

</details>

## Line integrals

**Read:** CLP-4, [section 2.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_workIntegrals.html).
Study it before going on.

**Key idea.**

- Let `C` be parametrised by `r(t)` for `a ≤ t ≤ b`. The *line integral* of `F` along `C` is
  `∫_C F · dr = ∫ₐᵇ F(r(t)) · r′(t) dt` (CLP-4, Definition 2.4.1). When `F` is a force, it is the
  work done along `C`.
- Travelling `C` backwards changes the sign. Travelling it faster or slower does not change the
  value.
- If `F = ∇φ`, then `∫_C F · dr = φ(P₁) - φ(P₀)` for every curve from `P₀` to `P₁` (Theorem
  2.4.2). The integral around every closed curve is then zero (Theorem 2.4.7).
- Suppose `F` has continuous partial derivatives on all of the plane or of space. Then a zero
  curl does prove that `F` is conservative (Theorem 2.4.8).
- **The usual trap: a field that is undefined at a single point is not defined on all of the
  plane.**
- In Leonardo, work as in CA 11A. Define the field with its variables, `G(x, y) := [[...], [...]]`.
  Then `G(t, t)` is `G(r(t))` on the curve `r(t) = (t, t)`, and you integrate
  `dot(G(t, t), derive(r, t))`.

**Worked example.** Does the work depend on the path? CLP-4, Example 2.4.3, integrates
`G = (xy, y² + 1)` from `(0, 0)` to `(1, 1)` along three paths. They are the straight line, the
two legs through `(1, 0)`, and the parabola `x = y²`. *Predict* whether the three values agree.

```scala mdoc:passthrough
lesson.show("G(x, y) := [[x*y], [y^2 + 1]]", "r := [[t], [t]]", "G(t, t)",
            "integral(dot(G(t, t), derive(r, t)), t, 0, 1)")
```

The two legs are two integrals, first along `(t, 0)` and then along `(1, t)`:

```scala mdoc:passthrough
lesson.show("r := [[t], [0]]", "integral(dot(G(t, 0), derive(r, t)), t, 0, 1)",
            "r := [[1], [t]]", "integral(dot(G(1, t), derive(r, t)), t, 0, 1)")
```

Last comes the parabola, `r(t) = (t², t)`. `expand` shows the integrand, and you can integrate it
by hand without trouble:

```scala mdoc:passthrough
lesson.show("r := [[t^2], [t]]", "expand dot(G(t^2, t), derive(r, t))",
            "integral(dot(G(t^2, t), derive(r, t)), t, 0, 1)")
```

The three values are `5/3`, `0 + 4/3 = 4/3` and `2/5 + 1/3 + 1 = 26/15`, as in CLP. The integral
depends on the path, so `G` is not conservative.

For a conservative field, the ends are enough. APEX, Example 15.3.17, takes
`E = (3x²y + 2x, x³ + 1)` from `A = (0, 1)` to `B = (1, 4)`, with the potential
`f = x³y + x² + y`. *Predict* `f(B) - f(A)`. Then compare it with the integral along
`r(t) = (t, t² + 2t + 1)`:

```scala mdoc:passthrough
lesson.show("E(x, y) := [[3*x^2*y + 2*x], [x^3 + 1]]", "expand curl([[3*x^2*y + 2*x], [x^3 + 1], [0]], x, y, z)",
            "f(x, y) := x^3*y + x^2 + y", "expand grad(f(x, y), x, y) - E(x, y)", "f(1, 4)", "f(0, 1)",
            "r := [[t], [t^2 + 2*t + 1]]", "integral(dot(E(t, t^2 + 2*t + 1), derive(r, t)), t, 0, 1)")
```

`E` is defined on the whole plane and its curl is zero, so it is conservative. `f` is a potential,
and `f(B) - f(A) = 9 - 1 = 8`. That is the value of the integral along the path.

**Your turn.**

1. *By hand, then check.* Compute the work of `H = (x, x + y)` from `(0, 0)` to `(1, 1)` along
   `(t, t)` and along `(t, t⁴)`, `0 ≤ t ≤ 1`. Is `H` conservative? (APEX, Example 15.3.3.)
2. *With the tool.* Find the work of `C = (x + y, x - z, z - y)` from `(1, 0, -1)` to
   `(0, -2, 3)`. Does it depend on the path? (CLP-4, section 2.4, exercise 8.)
3. *Explain why.* The integral of `K = (2y, 3x)` once round the unit circle, anticlockwise
   from `(1, 0)`, is `π`. Why does this alone prove that `K` is not conservative? What does the
   curl say? (CLP-4, Example 2.4.4.)

The link under this block opens the REPL with the three fields already defined:

```scala mdoc:passthrough
lesson.prepare("H(x, y) := [[x], [x + y]]", "C(x, y, z) := [[x + y], [x - z], [z - y]]",
               "K(x, y) := [[2*y], [3*x]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The two works are `3/2` and `9/5`, so `H` is not conservative. Along `(t, t)` the integrand
is `t + 2t = 3t`. Along `(t, t⁴)` it is `t + 4t⁴ + 4t⁷`, which integrates to
`1/2 + 4/5 + 1/2 = 9/5`. The curl agrees, since its third entry is `1`:

```scala mdoc:passthrough
lesson.show("r := [[t], [t]]", "integral(dot(H(t, t), derive(r, t)), t, 0, 1)",
            "r := [[t], [t^4]]", "expand dot(H(t, t^4), derive(r, t))",
            "integral(dot(H(t, t^4), derive(r, t)), t, 0, 1)",
            "expand curl([[x], [x + y], [0]], x, y, z)")
```

**2.** The work is `19/2`, on every path. The curl is zero and `C` is defined on all of space, so
`C` is conservative. A potential, found as in the first cycle, is `q = x²/2 + xy - yz + z²/2`. The
work is `q(0, -2, 3) - q(1, 0, -1) = 21/2 - 1`:

```scala mdoc:passthrough
lesson.show("expand curl(C(x, y, z), x, y, z)", "q(x, y, z) := x^2/2 + x*y - y*z + z^2/2",
            "expand grad(q(x, y, z), x, y, z) - C(x, y, z)", "q(0, -2, 3)", "q(1, 0, -1)")
```

**3.** A conservative field gives zero around every closed curve (Theorem 2.4.7), and `π` is not
zero. Leonardo's integral is a decimal, with a note, and `==` confirms that it is `π`. The curl
agrees, since its third entry is `∂(3x)/∂x - ∂(2y)/∂y = 1`:

```scala mdoc:passthrough
lesson.show("r := [[cos(t)], [sin(t)]]", "integral(dot(K(cos(t), sin(t)), derive(r, t)), t, 0, 2*pi)",
            "integral(dot(K(cos(t), sin(t)), derive(r, t)), t, 0, 2*pi) == pi",
            "expand curl([[2*y], [3*x], [0]], x, y, z)")
```

</details>

## Where the habit fails

The habit is to trust the screening test: zero curl, so conservative. CLP-4's Example 2.4.5 is
the whirlpool of the introduction, `V = (-y, x)/(x² + y²)`. Its speed grows towards the drain at
the origin, where `V` is not defined. First check the test. Then *predict* the integral of `V`
once round the unit circle:

```scala mdoc:passthrough
lesson.show("V(x, y) := [[-y/(x^2 + y^2)], [x/(x^2 + y^2)]]",
            "expand derive(x/(x^2 + y^2), x) - derive(-y/(x^2 + y^2), y)",
            "r := [[cos(t)], [sin(t)]]", "V(cos(t), sin(t))",
            "integral(dot(V(cos(t), sin(t)), derive(r, t)), t, 0, 2*pi)", "2*pi",
            "integral(dot(V(cos(t), sin(t)), derive(r, t)), t, 0, 2*pi) == 2*pi")
```

The two fractions of the test are opposites, so `∂V₂/∂x - ∂V₁/∂y = 0` wherever `V` is defined.
Yet the integral round the circle is `2π`, not `0`, so `V` is not conservative. How can both be
true? Theorem 2.4.8 asks for the whole plane, and `V` misses one point, the drain (Warning 2.4.9).
**Every anticlockwise loop around the drain gives `2π`, and a loop that does not enclose it gives
`0`.**

## Recall

Close this page and write down, without looking:

1. what a conservative field and its potential are;
2. the screening test, and which way it works;
3. how to find a potential;
4. how to compute `∫_C F · dr`, from a parametrisation and from a potential.

<details markdown="1">
<summary>Compare with</summary>

1. `F` is conservative when `F = ∇φ`. Then `φ` is a potential, unique up to an added constant.
2. Conservative implies a zero curl (in the plane, `∂F₁/∂y = ∂F₂/∂x`). A nonzero curl proves
   that `F` is not conservative. A zero curl proves that it is only when `F` is smooth on the whole
   plane or space.
3. Integrate `F₁` in `x`. Compare the `y`-derivative with `F₂` to find the missing `y`-terms.
   Then compare the `z`-derivative with `F₃`. Check with `grad`.
4. From a parametrisation, compute `∫ₐᵇ F(r(t)) · r′(t) dt`. For `F = ∇φ`, the integral is
   `φ(end) - φ(start)`.

</details>

## Mixed practice

1. Compute `∫_C F · dr` for `F = (xy, -x²)` along `y = x²` from `(0, 0)` to `(1, 1)`. (CLP-4,
   section 2.4, exercise 10(a).)
2. For which constants `a` and `b` is `(e^(z²), 2byz³, axze^(z²) + 3by²z²)` conservative? Find a
   potential. (CLP-4, section 2.3, exercise 11.)
3. A particle climbs the helix `(cos t, sin t, t)`, `0 ≤ t ≤ 2π`, under the force
   `(0, 0, -1)`. Find the length of its path ([CA 11A](../11a/)) and the work the force does.
4. Show that the work of `F = (2x, 2y, 2z)` along any path from the origin to `a = (a₁, a₂, a₃)` is
   `a · a`. (CLP-4, section 2.4, exercise 27.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Use paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The integral is `-1/4`. With `r(t) = (t, t²)`, the integrand is `t³ · 1 - t² · 2t = -t³`:

```scala mdoc:passthrough
lesson.show("P(x, y) := [[x*y], [-x^2]]", "r := [[t], [t^2]]", "expand dot(P(t, t^2), derive(r, t))",
            "integral(dot(P(t, t^2), derive(r, t)), t, 0, 1)")
```

**2.** The field is conservative for `a = 2` and any `b`, and a potential is `xe^(z²) + by²z³`.
The only entry of the curl that can fail is the second, `2ze^(z²) - aze^(z²)`. It vanishes for
`a = 2`. The gradient of the potential gives back the field with `a = 2`:

```scala mdoc:passthrough
lesson.show("expand curl([[exp(z^2)], [2*b*y*z^3], [a*x*z*exp(z^2) + 3*b*y^2*z^2]], x, y, z)",
            "expand grad(x*exp(z^2) + b*y^2*z^3, x, y, z)")
```

**3.** The length is `2√2π ≈ 8.8858`, since the speed is `√2`. The work is `-2π`. The force is
the gradient of `-z`, and `z` rises from `0` to `2π`. The integral along the helix agrees:

```scala mdoc:passthrough
lesson.show("r := [[cos(t)], [sin(t)], [t]]", "integral(norm(derive(r, t)), t, 0, 2*pi)",
            "integral(dot([[0], [0], [-1]], derive(r, t)), t, 0, 2*pi)")
```

**4.** `F` is the gradient of `x² + y² + z²`, which is defined everywhere. By Theorem 2.4.2 the
work is `(a₁² + a₂² + a₃²) - 0 = a · a`, whatever the path:

```scala mdoc:passthrough
lesson.show("expand grad(x^2 + y^2 + z^2, x, y, z)")
```

</details>

## More practice

In CLP-4, the exercises at the end of
[section 2.3](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_conservativeFields.html),
exercises 2 and 5 to 11, and at the end of
[section 2.4](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_workIntegrals.html), exercises
2, 4, 5 and 9 to 31. In APEX, exercises 7 to 20 of
[section 15.3](https://opentext.uleth.ca/apex-calculus/sec_line_int_vf.html).

## Next

This lesson integrated fields along curves. [CA 11C](../11c/) moves from curves to surfaces:
parametrised surfaces, their normals and their area. [CA 11D](../11d/) lets a field flow through
them. [CA 11E](../11e/) then gives the curl its meaning, and [CA 11F](../11f/) turns the
whirlpool's `2π` into a theorem.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)): Examples 2.3.11, 2.3.12,
2.3.13, 2.4.3, 2.4.4 and 2.4.5, exercises 3, 6, 8 and 11 of section 2.3, and exercises 8, 10(a)
and 27 of section 2.4. Two examples take their numbers from Hartman et al., *APEX Calculus*
(CC BY-NC 4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)):
Examples 15.3.3 and 15.3.17. **Changes:** the computations are done with Leonardo; the vortex of
Example 2.3.11 takes `Ω = 1`; the potential of Example 2.3.13 is found with the same steps, done
at the prompt; Example 2.4.4 and APEX's Example 15.3.3 become exercises; the constants of exercise
11 of section 2.3 are written in lower case; and the prose is this course's own. No passage of
either book is reproduced. The warm-up and mixed practice 3 are the course's own. This lesson is
shared under the same licence, CC BY-NC-SA 4.0. The comic is the course's own, set in Comic Neue
(SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
