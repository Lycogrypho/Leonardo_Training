---
title: "CA 10D - Changes of variables and the Jacobian"
permalink: /ca/10d/
nav_order: 33
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 10D - Changes of variables and the Jacobian

**Goal:** after this lesson you can find the area or volume element of any change of variables
from its Jacobian determinant, and use a change of variables to turn an awkward region into a
simple one.

**Before you start**

- **Prerequisites:** [CA 10C](../10c/) (triple integrals in cylindrical and spherical
  coordinates), [CA 09A](../09a/) (partial derivatives) and [LA 03B](../../la/03b/)
  (determinants).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus*,
  [section 3.8, Integrals in general coordinates](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_Jacobian.html).
  The book marks this section optional.
- **Alternatives:** none among the course's books. Hartman et al., *APEX Calculus*, has no section
  on general changes of variables.
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`jacobian`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#vector-calculus), the matrix
of partial derivatives of a change of variables, and
[`det`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations) from LA 03B for its
determinant. You also use
[`expand`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands) to tidy
a determinant.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Write the volume element in cylindrical and in spherical coordinates, and the range of `φ`.
2. Set up the volume of the unit ball as a triple integral in cylindrical coordinates, with `r`
   innermost, and compute it.
3. Find the partial derivatives of `x = (u² - v²)/2` with respect to `u` and to `v`, and write
   `det [[a, b], [c, d]]`.

<details markdown="1">
<summary>Answers</summary>

1. The elements are `dV = r dr dθ dz` and `dV = ρ² sin φ dρ dθ dφ`. The angle `φ` runs from 0
   to `π`, measured from the positive `z` axis ([CA 10C](../10c/)).
2. The volume is `∫₀^2π ∫₋₁¹ ∫₀^√(1 - z²) r dr dz dθ = 4π/3`. At height `z` the slice is a disc
   of radius `√(1 - z²)`. The `r` integral gives `(1 - z²)/2`, and its integral over `z` is `2/3`.
   The turn gives `2π` ([CA 10C](../10c/)).
3. `∂x/∂u = u` and `∂x/∂v = -v` ([CA 09A](../09a/)). The determinant is
   `det [[a, b], [c, d]] = ad - bc` ([LA 03B](../../la/03b/)).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Where do the factors `r` and `ρ² sin φ` come from? [CA 10A](../10a/) and [CA 10C](../10c/) each
brought a coordinate system with its own element: `r` for polar and for cylindrical coordinates,
and `ρ² sin φ` for spherical ones. They are not three facts to learn, but one. Any change of
variables stretches the small tiles of its own coordinates by a factor. That factor is the
absolute value of a determinant, the *Jacobian*. This lesson computes it with `jacobian` and
`det`, and finds the three elements again. It also uses new variables to turn an awkward region
into a rectangle.

Think of a map of the world on a grid of equal squares. On many such maps Greenland looks as
large as Africa, though Africa is about fourteen times larger. The squares are equal on paper,
but the land that each one stands for is not. To measure a country from the map, you count its
squares and multiply each one by the local scale, which changes from place to place. A change of
variables is such a map. The rectangle of `(u, v)` is the paper, and the region is the land.
`|det J|` is the scale of each square.

![Two panels. Left: a child points at a world map drawn on a grid of equal squares, where Greenland at the top looks as large as Africa below it, and says: Greenland is as big as Africa! Right: an adult holds a magnifying glass over Greenland on the same map and answers that the squares are equal on paper, not on the land, so each square must be multiplied by its scale, the absolute value of det J. The caption says that a change of variables is a map: each small square du dv of the paper stands for the absolute value of det J times du dv of the land, and the scale changes from place to place, so it goes inside the integral, square by square.](CA%20-%2010D%20-%20Comic.svg)

The lesson has one cycle, on changes of variables and the Jacobian. Then "Where the habit fails"
shows how the order of the variables changes the sign of the Jacobian.

## Changes of variables and the Jacobian

**Read:** CLP-3,
[section 3.8](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_Jacobian.html). Study it before
going on.

**Key idea.**

- Take a change of variables `x = x(u, v)`, `y = y(u, v)`. It sends a small rectangle `du` by `dv`
  to nearly a parallelogram, whose area is `|det J| du dv`. Here `J` is the matrix of the partial
  derivatives of `x` and `y` (CLP-3, Equation 3.8.2 and Theorem 3.8.3). In three variables,
  `dV = |det J| du dv dw` (Equation 3.8.8).
- In Leonardo, `jacobian([[x], [y]], u, v)` has one row for each of `x` and `y`, and one column
  for each of `u` and `v`. CLP writes the transpose. A matrix and its transpose have the same
  determinant ([LA 03B](../../la/03b/)), so `|det J|` is the same.
- `det` of a symbolic matrix comes back unsimplified. `expand` tidies it, and `simplify` also
  applies `cos² + sin² = 1`.
- As in CA 10C, write `t` for `θ`, `p` for `ρ` and `f` for `φ`.
- **The usual trap is the absolute value: `det J` can be negative, but an area cannot.**

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets and stacks a matrix
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)). The Jacobians of this lesson use
that stacked display.

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Can we get the `r` of polar coordinates back from a determinant? CLP-3, Example 3.8.5, does
exactly that. *Predict* the determinant before you open the block.

```scala mdoc:passthrough
lesson.show("J := jacobian([[r*cos(t)], [r*sin(t)]], r, t)", "J", "det(J)", "expand det(J)",
            "simplify det(J)")
```

The determinant is `r·cos² t + r·sin² t`, and `simplify` reduces it to `r`.

The same method works for coordinates you have not met before. CLP-3, Example 3.8.6, uses
*parabolic coordinates*, `x = (u² - v²)/2` and `y = uv`. Here `expand` reaches the book's answer
directly:

```scala mdoc:passthrough
lesson.show("jacobian([[(u^2 - v^2)/2], [u*v]], u, v)", "expand det(jacobian([[(u^2 - v^2)/2], [u*v]], u, v))")
```

So `dA = (u² + v²) du dv`. Leonardo writes the entry `u` as `4*u/4`, unsimplified
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)).

Now let's use a change of variables to simplify a region. CLP-3, Example 3.8.7, integrates
`y/(1 + x)` over `0 ≤ x ≤ 1`, `1 + x ≤ y ≤ 2 + 2x`. Take the new variables `s = x` and
`t = y/(1 + x)`. They turn the region into the square `0 ≤ s ≤ 1`, `1 ≤ t ≤ 2`, and the integrand
into `t`. Inverted, the change is `x = s` and `y = t(1 + s)`. *Predict* the determinant, then
compare the two integrals.

```scala mdoc:passthrough
lesson.show("det(jacobian([[s], [t*(1 + s)]], s, t))", "integral(integral(y/(1 + x), y, 1 + x, 2 + 2*x), x, 0, 1)",
            "integral(integral(t*(1 + s), t, 1, 2), s, 0, 1)")
```

The determinant is `1 + s`, which Leonardo writes with a factor `1` and a term `0`. Both
integrals print `2.25`, with a note that points at the book's `9/4`.

**Your turn.**

1. *By hand, then check.* CLP-3, Example 3.8.4, swaps the axes: `x = Y`, `y = X`. Find `det J`
   and the area element.
2. *With the tool.* Find the volume element of cylindrical coordinates,
   `x = r cos θ`, `y = r sin θ`, `z = z`, from its Jacobian. (CLP-3, Example 3.8.9.)
3. *Explain why.* The linear map `x = 2u + v`, `y = u - v` sends the unit square of the `uv` plane
   to a parallelogram. Find its area from `det J`, and say why the formula takes the absolute
   value.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** `det J = -1`, so `dA = |-1| dX dY = dX dY`. The matrix is `J = [[0, 1], [1, 0]]`, the
identity with its rows swapped, and its determinant is `-1`:

```scala mdoc:passthrough
lesson.show("det(jacobian([[Y], [X]], X, Y))", "abs(det(jacobian([[Y], [X]], X, Y)))")
```

**2.** The element is `dV = r dr dθ dz`. The determinant comes back as `r·cos² θ + r·sin² θ`,
with zeros left in, and `simplify` reduces it to `r`:

```scala mdoc:passthrough
lesson.show("K := det(jacobian([[r*cos(t)], [r*sin(t)], [z]], r, t, z))", "K", "simplify K")
```

**3.** The area is 3. The matrix `J = [[2, 1], [1, -1]]` has determinant `-3`. The map turns the
square over, as the swap of exercise 1 does. An area is never negative, so the area element is
`|det J| du dv = 3 du dv`:

```scala mdoc:passthrough
lesson.show("det(jacobian([[2*u + v], [u - v]], u, v))")
```

</details>

## Where the habit fails

The habit says that the Jacobian determinant is the volume element. It is, up to sign, and the
sign depends on the order in which you list the variables. CLP-3, Example 3.8.10, finds the
spherical element `ρ² sin φ`. Leonardo's determinant is too long to read, and `simplify` does not
shorten it enough. So evaluate it at a point, once with the variables in the order `(ρ, θ, φ)`
and once in the order `(ρ, φ, θ)`. *Predict* the two signs.

```scala mdoc:passthrough
lesson.show("S1 := det(jacobian([[p*sin(f)*cos(t)], [p*sin(f)*sin(t)], [p*cos(f)]], p, t, f))",
            "S2 := det(jacobian([[p*sin(f)*cos(t)], [p*sin(f)*sin(t)], [p*cos(f)]], p, f, t))",
            "p := 2", "f := 1/2", "t := 6/5", "S1", "S2", "p^2*sin(f)", "unset p", "unset f", "unset t")
```

With `(ρ, θ, φ)` the determinant is `-ρ² sin φ`. With `(ρ, φ, θ)` it is `+ρ² sin φ`. Why? To
swap two variables is to swap two columns of `J`, and that changes the sign of the determinant
([LA 03B](../../la/03b/)). Neither order is wrong. The volume element is the absolute value,
`ρ² sin φ`, which is positive because `0 ≤ φ ≤ π`. **A formula with `det J` and no absolute
value bars works only when the order happens to give a positive sign.**

## Recall

Close this page and write down, without looking:

1. what the Jacobian determinant measures, and why the formula takes its absolute value;
2. how Leonardo's `jacobian` relates to CLP's matrix;
3. the Jacobians of polar, cylindrical and spherical coordinates;
4. what listing two variables the other way round does to `det J`, and to the element.

<details markdown="1">
<summary>Compare with</summary>

1. `|det J|` is the factor by which the change of variables stretches a small area or volume.
   `det J` is negative when the map turns things over, or when two variables are listed the other
   way round. An area or a volume is never negative.
2. Leonardo's matrix has a row for each old coordinate and a column for each new variable. CLP
   writes its transpose. The determinants are equal.
3. They are `r`, `r` and `ρ² sin φ`, up to sign: the elements of CA 10A and CA 10C.
4. It swaps two columns of `J`, so `det J` changes sign. The element `|det J|` stays the same.

</details>

## Mixed practice

1. Find the area of the ellipse `x²/9 + y²/4 ≤ 1` through the change of variables
   `x = 3r cos θ`, `y = 2r sin θ`.
2. The map `x = 2u`, `y = 3v`, `z = w` sends the unit ball onto the ellipsoid
   `x²/4 + y²/9 + z² ≤ 1`. Find its `det J`, and the ellipsoid's volume from the ball's
   `4π/3` ([CA 10C](../10c/)).
3. The region `R` is `0 ≤ x + y ≤ 2`, `0 ≤ x - y ≤ 2`, a square turned by 45 degrees. Compute
   `∬_R (x + y) dA` through `u = x + y`, `v = x - y`. Then check it in `x` and `y`, where `R`
   needs two pieces ([CA 10A](../10a/)).
4. A solid cylinder `x² + y² ≤ 1`, `0 ≤ z ≤ 2`, has density `z`. Find its mass in cylindrical
   coordinates ([CA 10C](../10c/)).

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The area is `6π`. The determinant is `6r·cos² θ + 6r·sin² θ = 6r`, and the ellipse is
`0 ≤ r ≤ 1`, `0 ≤ θ ≤ 2π`. In general, the ellipse with semi-axes `a` and `b` has area `πab`:

```scala mdoc:passthrough
lesson.show("simplify det(jacobian([[3*r*cos(t)], [2*r*sin(t)]], r, t))",
            "integral(integral(6*r, r, 0, 1), t, 0, 2*pi)", "6*pi",
            "integral(integral(6*r, r, 0, 1), t, 0, 2*pi) == 6*pi")
```

**2.** `det J = 6`, and the volume is `8π`. The map stretches the three axes by 2, 3 and 1, so
`J` is diagonal and every small box grows six times. The volume is `6 · 4π/3`. Six times the
ball's integral of [CA 10C](../10c/) answers as a decimal, with a note, and `==` confirms `8π`:

```scala mdoc:passthrough
lesson.show("det(jacobian([[2*u], [3*v], [w]], u, v, w))",
            "6*integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, pi), t, 0, 2*pi)",
            "6*integral(integral(integral(p^2*sin(f), p, 0, 1), f, 0, pi), t, 0, 2*pi) == 8*pi")
```

**3.** The integral is 2. Solved for `x` and `y`, the change is `x = (u + v)/2`,
`y = (u - v)/2`. Its `det J` is `-1/2`, so `dA = (1/2) du dv`. `R` becomes the square
`0 ≤ u, v ≤ 2`, and the integrand becomes `u`. In `x` and `y`, `R` has the corners `(0, 0)`,
`(1, 1)`, `(2, 0)` and `(1, -1)`. Up to `x = 1`, `y` runs from `-x` to `x`. After it, `y` runs
from `x - 2` to `2 - x`. Both ways give 2:

```scala mdoc:passthrough
lesson.show("det(jacobian([[(u + v)/2], [(u - v)/2]], u, v))",
            "integral(integral(u/2, u, 0, 2), v, 0, 2)",
            "integral(integral(x + y, y, -x, x), x, 0, 1) + integral(integral(x + y, y, x - 2, 2 - x), x, 1, 2)")
```

**4.** The mass is `2π`. The integrand is the density times the element, `z · r`. From the
antiderivative below, the `r` integral is `z/2`. The turn gives `2π`, and `∫₀² z/2 dz = 1`.
The nested call answers as the decimal of `2π`, with a note:

```scala mdoc:passthrough
lesson.show("integral(integral(integral(z*r, r, 0, 1), z, 0, 2), t, 0, 2*pi)",
            "integral(z*r, r)", "integral(z/2, z, 0, 2)")
```

</details>

## More practice

CLP-3 has no exercises for section 3.8. Instead, take the worked examples of
[section 3.2](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_polars.html),
[section 3.6](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_cylindrical.html) and
[section 3.7](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_spherical.html). Check each
area or volume element with `jacobian` and `det` before you integrate.

## Next

This lesson explained every area and volume element as one determinant. [CA 11A](../11a/) leaves
regions for curves. It finds a curve's velocity and speed by `derive`, its arc length, and
integrals along it. Each of these is an ordinary integral once the curve is parametrised.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence, CC BY-NC-SA 4.0. The worked examples and several exercises take their maps from its
Examples 3.8.4, 3.8.5, 3.8.6, 3.8.7, 3.8.9 and 3.8.10. **Changes:** the computations are done
with Leonardo, and the prose is this course's own. No passage of the book is reproduced. The
warm-up, the linear map of the cycle's third exercise, the ellipse, the ellipsoid, the turned square, the
cylinder's mass, and the section on the sign of the Jacobian are the course's own. The comic is
the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
