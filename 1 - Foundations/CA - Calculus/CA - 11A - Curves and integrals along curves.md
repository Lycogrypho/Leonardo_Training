---
title: "CA 11A - Curves and integrals along curves"
permalink: /ca/11a/
nav_order: 34
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 11A - Curves and integrals along curves

**Goal:** after this lesson you can describe a moving point by a vector function `r(t)`, compute
its velocity, speed, acceleration and arc length, and integrate a function along a curve as an
ordinary integral in `t`.

**Before you start**

- **Prerequisites:** [CA 10D](../10d/) (changes of variables), [CA 04B](../04b/) (the
  fundamental theorem), [CA 02C](../02c/) (the chain rule), and [LA 01C](../../la/01c/) (the dot
  product and the length of a vector).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus*,
  [section 1.1, Derivatives, Velocity, Etc.](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_curve_derivs.html),
  and [section 1.6, Integrating Along a Curve](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_lineIntegral.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [12.2](https://opentext.uleth.ca/apex-calculus/sec_vvf_calc.html) (subsection 12.2.3,
  derivatives), [12.3](https://opentext.uleth.ca/apex-calculus/sec_vvf_motion.html) (the calculus
  of motion and distance travelled), [12.4](https://opentext.uleth.ca/apex-calculus/sec_tan_norm.html)
  (subsection 12.4.1, the unit tangent) and
  [15.1](https://opentext.uleth.ca/apex-calculus/sec_line_int_intro.html) (line integrals of
  functions, mass and centre of mass).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:** [`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation)
on a column, [`dot` and `norm`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-products-and-norms)
for the speed, and the definite
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#definite-integration)
for arc length and for integrals along a curve. As before, you also use
[`expand` and `unset`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands)
and [`stationary`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#optimization).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. In polar coordinates, what does the area element `dx dy` become, and where does the extra
   factor come from?
2. Compute `∫₀² 3t² dt`.
3. For `f = 3x + 4y + 12z`, what is the largest rate of change of `f` at a point, and in which
   direction?

<details markdown="1">
<summary>Answers</summary>

1. It becomes `r dr dθ`. The factor `r` is the Jacobian determinant of
   `(r, θ) ↦ (r cos θ, r sin θ)`.
2. The integral is `8`. An antiderivative is `t³`, and `2³ - 0³ = 8`.
3. The largest rate is `13`, along `∇f = (3, 4, 12)`. It is the length of the gradient,
   `√(9 + 16 + 144) = √169` ([CA 09B](../09b/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Until now, a function of several variables sat still on a region. Vector calculus moves along
curves: a particle's path, a wire, a road. A curve is given by a vector function
`r(t) = (x(t), y(t), z(t))`. Two questions come first. How fast does the point move, and how far
does it go? Then a third: if a quantity `f` is spread along the curve, what is its total? The
quantity might be a density, a temperature or a price. Once the curve is written out, every one
of these answers is an ordinary one-variable integral in `t`.

Think of a car on a road. The speedometer reads the speed `|r′(t)|`, the rate at which the
odometer turns. So the odometer, the arc length, is the integral of the speedometer. Now let the
road be a toll road that charges by the kilometre. The price `f` depends on where you are. The
toll is `f` times each bit of length `ds`, added up, and that is an integral along a curve.
Neither the distance nor the toll cares how fast you drove. They depend only on the road.

![Two panels. Left: a cyclist rides a winding road beside a speedometer and an odometer, and says that the odometer just adds up the speedometer. Right: a car drives towards a toll booth; the attendant says that the price per kilometre depends on where you are, and the driver answers that the toll is then f times ds, added up along the road.](CA%20-%2011A%20-%20Comic.svg)

The lesson has two cycles. The first covers velocity, speed and arc length. The second covers
integrals along a curve. A last section shows what goes wrong when `ds` is replaced by `dt`.

## Velocity, speed and arc length

**Read:** CLP-4, [section 1.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_curve_derivs.html).
Study it before going on.

**Key idea.**

- The derivative of `r(t)` is taken component by component (CLP-4, Definition 1.1.1). The
  product and chain rules carry over (Theorem 1.1.3).
- The *velocity* is `v = r′(t)`, the *speed* is `|v| = ds/dt`, and the *acceleration* is
  `r″(t)`. Where `v ≠ 0`, the unit tangent is `v/|v|` (Lemmas 1.1.4 and 1.1.5).
- The *arc length* from `t = a` to `t = b` is `∫ₐᵇ |r′(t)| dt`, the integral of the speed.
- **The usual trap: the speed carries a square root, so arc-length integrals rarely have an
  elementary antiderivative.** A numerical value is the normal answer, not a failure.
- In a column, Leonardo differentiates entry by entry. `simplify` applies `cos²u + sin²u = 1`
  to a sum such as `9 sin²t + 9 cos²t`. It does not apply it inside a square such as
  `(12 cos 2t)²`. There, apply the identity by hand, and check at a point.

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

How fast does a point move along a helix? CLP-4, Example 1.1.7, follows the helix
`r(t) = (6 sin 2t, 6 cos 2t, 5t)`. In Leonardo a curve is a column. `v := derive(r, t)` stores
the derivative as a formula ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)).
*Predict* the speed before you open the block.

```scala mdoc:passthrough
lesson.show("r := [[6*sin(2*t)], [6*cos(2*t)], [5*t]]", "v := derive(r, t)", "v",
            "simplify dot(v, v)")
```

The chain rule's factor stays unmultiplied: `6·cos(2t)·2 = 12 cos 2t`. `simplify` leaves the
squared speed as `(12 cos 2t)² + (-12 sin 2t)² + 25`, because it does not multiply out the
squares. By hand it is `144 + 25 = 169`, so the speed is `13` at every instant. A check at one
value of `t` agrees. We bind `t` and then unset it, so that the name stays free for what follows.
The arc length from `0` to `π` is then `13π`. Leonardo's definite integral is a decimal, with a
note, and `==` confirms that it agrees:

```scala mdoc:passthrough
lesson.show("t := 1", "norm(v)", "unset t", "integral(norm(v), t, 0, pi)", "13*pi",
            "integral(norm(v), t, 0, pi) == 13*pi")
```

What if the speed changes? APEX, Example 12.3.2, takes `r(t) = (t² - t, t² + t)`. *Predict* when
the point moves slowest. `expand` multiplies the squared speed out, and `stationary` finds its
minimum:

```scala mdoc:passthrough
lesson.show("q := [[t^2 - t], [t^2 + t]]", "derive(q, t)", "derive(derive(q, t), t)",
            "expand dot(derive(q, t), derive(q, t))", "stationary(8*t^2 + 2, t)")
```

The acceleration is the constant `(2, 2)`, and the squared speed is `8t² + 2`. The point is
slowest at `t = 0`, with speed `√2`. Why minimise the squared speed? It gives the same instant as
the speed itself, and it avoids the square root.

**Your turn.**

1. *By hand, then check.* For the circle `c(t) = (3 cos t, 3 sin t)`, find the speed and the
   length of one turn, `0 ≤ t ≤ 2π`. (CLP-4, Example 1.1.6, with radius 3.)
2. *With the tool.* Find the length of the corkscrew `w(t) = (t cos t, t sin t, t)` for
   `0 ≤ t ≤ √2`. (CLP-4, Example 1.1.11.)
3. *Explain why.* The helix of the worked example has constant speed. Why must its velocity be
   perpendicular to its acceleration at every instant? Check it with the `v` of the worked
   example.

The link under this block opens the REPL with the curves of the three exercises already defined:

```scala mdoc:passthrough
lesson.prepare("c := [[3*cos(t)], [3*sin(t)]]", "w := [[t*cos(t)], [t*sin(t)], [t]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The speed is `3` and the length is `6π`. The velocity is `(-3 sin t, 3 cos t)`, and its
squared length is `9 sin²t + 9 cos²t = 9`. Leonardo writes the norm with `abs` and without the
identity. A point check and the integral agree with the hand computation:

```scala mdoc:passthrough
lesson.show("norm(derive(c, t))", "t := 1", "norm(derive(c, t))", "unset t",
            "integral(norm(derive(c, t)), t, 0, 2*pi)", "6*pi",
            "integral(norm(derive(c, t)), t, 0, 2*pi) == 6*pi")
```

**2.** The length is about `2.2956`. The speed is `√(2 + t²)`. CLP's exact value,
`(2√2 + ln((√2 + 1)/(√2 - 1)))/2`, needs a substitution and partial fractions. Leonardo's
definite integral gives its decimal at once:

```scala mdoc:passthrough
lesson.show("integral(norm(derive(w, t)), t, 0, 2^(1/2))")
```

**3.** The speed is constant, so `v·v = |v|²` is constant too. By the product rule for the dot
product (CLP-4, Theorem 1.1.3), its derivative is `2 v·r″`, and that derivative is zero. For the
helix, `expand` multiplies the products out, and the terms cancel without any identity:

```scala mdoc:passthrough
lesson.show("expand dot(v, derive(v, t))")
```

</details>

## Integrals along a curve

**Read:** CLP-4, [section 1.6](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_lineIntegral.html).
Study it before going on.

**Key idea.**

- Let a curve `C` be parametrised by `r(t)` for `a ≤ t ≤ b`. The integral of `f` along `C` is
  `∫_C f ds = ∫ₐᵇ f(r(t)) |r′(t)| dt` (CLP-4, Definition 1.6.1). For a graph `y = g(x)`, the
  factor is `√(1 + g′(x)²)`.
- When `f` is a density, the integral is the mass of a wire. Divide `∫ x ds`, `∫ y ds` and
  `∫ z ds`, density included, by the mass, and you get its centre of mass.
- With `f = 1`, it is the arc length of the first cycle.
- The value depends on the curve and on `f`. It does not depend on the parametrisation, nor on the
  direction of travel, because `ds` is a length and never negative.
- **The usual trap: writing `dt` for `ds`.** The speed factor is what turns an integral in `t`
  into an integral along the curve.
- In Leonardo, define `f` with its variables, `f(x, y) := ...`. Then `f(cos(t), sin(t))` is
  `f(r(t))` on the unit circle.

**Worked example.** Let's add up a function around a circle. APEX, Example 15.1.6, integrates
`f(x, y) = x² - y² + 3` around the unit circle. The name `r` is redefined for the new curve.
*Predict* the speed, then the value. A hint: on the circle, the term `x² - y²` is `cos 2t`.

```scala mdoc:passthrough
lesson.show("f(x, y) := x^2 - y^2 + 3", "r := [[cos(t)], [sin(t)]]", "f(cos(t), sin(t))",
            "integral(f(cos(t), sin(t))*norm(derive(r, t)), t, 0, 2*pi)", "6*pi",
            "integral(f(cos(t), sin(t))*norm(derive(r, t)), t, 0, 2*pi) == 6*pi")
```

The speed is `1`. The term `cos 2t` integrates to zero over a full turn, and the constant `3`
gives `3 · 2π = 6π`.

Where does a wire balance? CLP-4, Example 1.6.2, finds the centre of mass of a helix of constant
density, `(a cos t, a sin t, bt)` for `0 ≤ t ≤ 2π`. Take `a = 2` and `b = 1`. A constant density
cancels between the moments and the mass, so the block leaves it out. The coordinates are written
straight into each integrand, `2 cos t` for `x`, so nothing needs binding. *Predict* the centre
from the shape of the helix.

```scala mdoc:passthrough
lesson.show("h := [[2*cos(t)], [2*sin(t)], [t]]", "ds := norm(derive(h, t))",
            "M := integral(ds, t, 0, 2*pi)", "integral(2*cos(t)*ds, t, 0, 2*pi)/M",
            "integral(2*sin(t)*ds, t, 0, 2*pi)/M", "integral(t*ds, t, 0, 2*pi)/M", "pi",
            "integral(t*ds, t, 0, 2*pi)/M == pi")
```

The centre is `(0, 0, π)`, which is CLP's `(0, 0, bπ)`. It lies on the axis, halfway up. `M` is
the length `2π√5`, since the speed is `√5`.

**Your turn.**

1. *By hand, then check.* Compute `∫_C (xy + z) ds` along the segment from `(1, 2, 3)` to
   `(2, 4, 5)`, parametrised as `s(t) = (1 + t, 2 + 2t, 3 + 2t)`. (CLP-4, section 1.6,
   exercise 5.)
2. *With the tool.* Compute `∫_C xy/z ds` along `p(t) = (2t³/3, √3 t², 3t)`, `1 ≤ t ≤ 2`. First
   show that the speed is a polynomial. (CLP-4, section 1.6, exercise 3.)
3. *Explain why.* A hoop `x² + y² = 1` has density `x²`. Why is its mass exactly half the
   hoop's length? (CLP-4, section 1.6, exercise 4.)

The link under this block opens the REPL with the data of the three exercises already defined:

```scala mdoc:passthrough
lesson.prepare("f1(x, y, z) := x*y + z", "s := [[1 + t], [2 + 2*t], [3 + 2*t]]",
               "f2(x, y, z) := x*y/z", "p := [[2/3*t^3], [3^(1/2)*t^2], [3*t]]",
               "hoop := [[cos(t)], [sin(t)]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The integral is `26`. The velocity is `(1, 2, 2)`, so the speed is `3`. Along the segment,
`xy + z = 2(1 + t)² + 3 + 2t = 5 + 6t + 2t²`. Its integral from `0` to `1` is
`5 + 3 + 2/3 = 26/3`, and times `3` that is `26`:

```scala mdoc:passthrough
lesson.show("norm(derive(s, t))", "f1(1 + t, 2 + 2*t, 3 + 2*t)",
            "integral(3*f1(1 + t, 2 + 2*t, 3 + 2*t), t, 0, 1)")
```

**2.** The integral is `3842√3/315 ≈ 21.1255`. The squared speed is `4t⁴ + 12t² + 9`, which is
`(2t² + 3)²`, so the speed is `2t² + 3`. Along the curve, `xy/z = (2√3/9)t⁴`. Integrate
`(2√3/9)(2t⁶ + 3t⁴)` from `1` to `2` by hand, and you get the exact value. Leonardo's definite
integral is a decimal, with a note, and the last line compares it with the exact value:

```scala mdoc:passthrough
lesson.show("expand dot(derive(p, t), derive(p, t))", "f2(2/3*t^3, 3^(1/2)*t^2, 3*t)",
            "integral(f2(2/3*t^3, 3^(1/2)*t^2, 3*t)*(2*t^2 + 3), t, 1, 2)",
            "integral(f2(2/3*t^3, 3^(1/2)*t^2, 3*t)*(2*t^2 + 3), t, 1, 2) == 3842*3^(1/2)/315")
```

**3.** The mass is `π`, half of `2π`. By the symmetry of the circle, the densities `x²` and `y²`
give the same mass. Their sum is the density `x² + y² = 1`, whose mass is the length `2π`. So
each of the two is half of it:

```scala mdoc:passthrough
lesson.show("integral(cos(t)^2*norm(derive(hoop, t)), t, 0, 2*pi)",
            "integral(sin(t)^2*norm(derive(hoop, t)), t, 0, 2*pi)",
            "integral((cos(t)^2 + sin(t)^2)*norm(derive(hoop, t)), t, 0, 2*pi)",
            "integral(cos(t)^2*norm(derive(hoop, t)), t, 0, 2*pi) == pi")
```

</details>

## Where the habit fails

The habit from one-variable calculus is to integrate in the variable at hand. Along a curve, `dt`
in place of `ds` gives a number that belongs to the parametrisation, not to the curve. APEX,
Example 12.3.4, traces the same arc of the parabola `y = x²` in two ways: `a(t) = (t, t²)` and
`b(t) = (t³, t⁶)`. Both run from `(0, 0)` to `(1, 1)` for `0 ≤ t ≤ 1`. Integrate `f = x²` along
the arc. On `a`, `x²` is `t²`, and on `b` it is `t⁶`. *Predict* which of the four integrals below
agree.

```scala mdoc:passthrough
lesson.show("a := [[t], [t^2]]", "b := [[t^3], [t^6]]", "integral(t^2, t, 0, 1)", "integral(t^6, t, 0, 1)",
            "integral(t^2*norm(derive(a, t)), t, 0, 1)", "integral(t^6*norm(derive(b, t)), t, 0, 1)")
```

Without the speed, the two parametrisations give `1/3` and `1/7`. With it, both give the same
decimal, `0.60634`, which is the integral along the arc. Why do they agree? The substitution
`u = t³` turns one integral into the other. **The factor `|r′(t)|` is exactly the change of
variable that the substitution needs.**

## Recall

Close this page and write down, without looking:

1. the velocity, speed and acceleration of `r(t)`;
2. the arc length of `r(t)` for `a ≤ t ≤ b`;
3. the formula for `∫_C f ds`, and how to get `f(r(t))` in Leonardo;
4. why `ds` cannot be replaced by `dt`.

<details markdown="1">
<summary>Compare with</summary>

1. The velocity is `v = r′(t)`, taken component by component. The speed is `|v|`, and the
   acceleration is `r″(t)`.
2. The arc length is `∫ₐᵇ |r′(t)| dt`, the integral of the speed. It is usually computed
   numerically.
3. `∫ₐᵇ f(r(t)) |r′(t)| dt`. Define `f(x, y, z) := ...` and apply it to the components of
   `r(t)`.
4. An integral in `t` depends on how the curve is parametrised. The factor `|r′(t)|` makes the
   result a property of the curve alone.

</details>

## Mixed practice

1. Find the length of the graph `y = x^(3/2)` for `0 ≤ x ≤ 4`, numerically and exactly. (The
   exact value takes a substitution, as in [CA 04B](../04b/).)
2. For `m(t) = (t, t², t³)`, find the velocity, the speed and the acceleration at `t = 1`, and
   the tangent line there.
3. Compute `∫_C (x² + y² + 2) ds` along the segment from `(-2, -1)` to `(1, 2)`. (APEX,
   section 15.1, exercise 5.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Use paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The length is `(8/27)(10^(3/2) - 1) ≈ 9.0734`. For a graph, `ds = √(1 + y′²) dx` with
`y′ = (3/2)x^(1/2)`, so the integrand is `√(1 + 9x/4)`. The substitution `u = 1 + 9x/4` gives
the exact value. `==` confirms that Leonardo's decimal agrees with it:

```scala mdoc:passthrough
lesson.show("integral((1 + derive(x^(3/2), x)^2)^(1/2), x, 0, 4)",
            "integral((1 + derive(x^(3/2), x)^2)^(1/2), x, 0, 4) == 8/27*(10^(3/2) - 1)")
```

**2.** At `t = 1` the point is `(1, 1, 1)`, the velocity is `(1, 2, 3)`, the speed is `√14`, and
the acceleration is `(0, 2, 6)`. The tangent line is `(1, 1, 1) + s·(1, 2, 3)`, as in
[CA 02A](../02a/) for a graph. `u` is stored as a formula, so binding `t` evaluates it there:

```scala mdoc:passthrough
lesson.show("m := [[t], [t^2], [t^3]]", "u := derive(m, t)", "t := 1", "m", "u", "norm(u)",
            "derive(u, t)", "unset t")
```

**3.** The integral is `12√2 ≈ 16.971`. Take `r(t) = (-2 + 3t, -1 + 3t)`, `0 ≤ t ≤ 1`. The speed
is `3√2`, and `x² + y² + 2 = 18t² - 18t + 7` integrates to `6 - 9 + 7 = 4`:

```scala mdoc:passthrough
lesson.show("x := -2 + 3*t", "y := -1 + 3*t", "norm(derive([[x], [y]], t))",
            "integral((x^2 + y^2 + 2)*norm(derive([[x], [y]], t)), t, 0, 1)",
            "integral((x^2 + y^2 + 2)*norm(derive([[x], [y]], t)), t, 0, 1) - 12*2^(1/2)",
            "unset x", "unset y")
```

</details>

## More practice

In CLP-4, the exercises at the end of
[section 1.1](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_curve_derivs.html), Stage 2
(exercises 11 to 24), and at the end of
[section 1.6](https://personal.math.ubc.ca/~CLP/CLP4/clp_4_vc/sec_lineIntegral.html), exercises
2 to 7. In APEX, exercises 5 to 14 of
[section 15.1](https://opentext.uleth.ca/apex-calculus/sec_line_int_intro.html).

## Next

This lesson turned every quantity along a curve into an integral in `t`. [CA 11B](../11b/)
replaces the function `f` by a vector field and `ds` by `dr`. The result is the work that a force
does along a path. Unlike this lesson's integrals, it depends on the direction of travel.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-4 Vector Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)): Examples 1.1.6, 1.1.7, 1.1.11
and 1.6.2, and exercises 3, 4 and 5 of section 1.6. Some examples and exercises take their numbers
from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)): Examples 12.3.2,
12.3.4 and 15.1.6, and exercise 5 of section 15.1. **Changes:** the computations are done with
Leonardo; Example 1.6.2 takes `a = 2` and `b = 1`; Example 1.1.6 becomes an exercise with radius
3; exercise 3 of section 1.6 asks first for the speed, and exercise 4 asks why the mass is half
the length; the two parametrisations of APEX's Example 12.3.4 are taken on `[0, 1]` and used to
integrate a function along the arc; and the prose is this course's own. No passage of either
book is reproduced. The warm-up, the first cycle's "explain why" exercise and mixed practice 1
and 2 are the course's own. This lesson is shared under the same licence, CC BY-NC-SA 4.0. The
picture is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
