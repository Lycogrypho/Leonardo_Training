---
title: "CA 09A - Partial derivatives and the chain rule"
permalink: /ca/09a/
nav_order: 27
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 09A - Partial derivatives and the chain rule

**Goal:** after this lesson you can compute the partial derivatives of a function of several
variables, of any order, at a point or as formulas. You can show that a limit in two variables
does not exist by following two paths. And you can differentiate a composition with the
multivariable chain rule, and check it against direct substitution.

**Before you start**

- **Prerequisites:** [CA 02B](../02b/) and [CA 02C](../02c/) (the rules of differentiation, the
  one-variable chain rule), [CA 02D](../02d/) (implicit derivatives) and [CA 02E](../02e/) (higher
  derivatives).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus*,
  [section 2.1, Limits](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_limits.html),
  [section 2.2, Partial Derivatives](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_partials.html),
  [section 2.3, Higher Order Derivatives](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_higher_order.html)
  (the optional proof can wait) and
  [section 2.4, The Chain Rule](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_chain_rule.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [13.2](https://opentext.uleth.ca/apex-calculus/sec_multi_limit.html) (limits and continuity),
  [13.3](https://opentext.uleth.ca/apex-calculus/sec_partial_derivatives.html), subsections
  13.3.1 and 13.3.3 (first and second partial derivatives), and
  [13.5](https://opentext.uleth.ca/apex-calculus/sec_multi_chain.html) (the multivariable chain
  rule).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) in one
variable at a time, nested for higher and mixed partials;
[`expand`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands) to
collect an answer and to check that a difference is zero; functions of several variables,
`F(x, y) := ...`, evaluated as `F(1, 0)`; and, as before,
[`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Write the Maclaurin series of `eˣ` up to the term in `x³`.
2. Differentiate `sin(x²)`.
3. Find the slope `dy/dx` of the circle `x² + y² = 25` at `(3, 4)`.

<details markdown="1">
<summary>Answers</summary>

1. `1 + x + x²/2 + x³/6`. The coefficient of `xⁿ` is `1/n!`, because every derivative of `eˣ`
   is `1` at `0` (CA 08B).
2. `2x·cos(x²)`, by the chain rule. It is the outer derivative `cos` at `x²`, times the inner
   derivative `2x` (CA 02B).
3. `-3/4`. Differentiating implicitly, `2x + 2y·y' = 0`, so `y' = -x/y` (CA 02D).

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What is the slope of a hillside? Think of a function of two variables as a landscape: `f(x, y)`
is the height above the point `(x, y)`. From one point the ground can rise in one direction and
fall in another, so there is no single "slope". Calculus in several variables starts by taking
one direction at a time. You freeze every variable but one, and differentiate in that one. These
*partial derivatives* are the raw material of everything that follows in this course: tangent
planes, gradients, optimisation and, in CLP-4, vector fields.

Think of a hiker on a hillside crossed by a grid of streets, some running east and some north.
Walking due east, she feels one slope, `∂f/∂x`. Walking due north, she feels another, `∂f/∂y`.
On a winding trail she moves east and north at once, and the rate at which she climbs mixes the
two. It is the east slope times her eastward speed, plus the north slope times her northward
speed. That mixture is the chain rule.

![Two panels. In the first, a stick-figure hiker stands on a hill at the corner of two streets, signposted east and north; she says that walking east the hill climbs 3 for every 1, and walking north it is flat. In the second, she walks a winding trail across the same hill and says that her climb rate is the east slope times her east speed plus the north slope times her north speed. The caption reads: a partial derivative is the slope along one street, with the other coordinate held fixed; on a winding path the slopes add up, each weighted by how fast you move along its street; that sum is the chain rule.](CA%20-%2009A%20-%20Comic.svg)

The lesson has two cycles. The first covers partial derivatives, first and higher, with limits
as the warning that two variables are not one. The second covers the chain rule, with implicit
differentiation as its most common use.

## Partial derivatives

**Read:** CLP-3, [section 2.1](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_limits.html),
[section 2.2](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_partials.html) up to
Example 2.2.10, and
[section 2.3](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_higher_order.html) up to
Theorem 2.3.4. Study them before going on.

**Key idea.**

- `∂f/∂x` is the ordinary derivative in `x` with `y` held constant. It is the slope of the slice of
  the graph in the plane `y = b` (CLP-3, Definition 2.2.1 and Remark 2.2.3).
- **A limit in two variables must be the same along every path to the point.** Two paths with
  different limits prove that it does not exist (Example 2.1.9). Equal limits along every line
  prove nothing (Example 2.1.10).
- Higher partials differentiate again: `f_xy` is `(f_x)_y`. When both mixed partials are
  continuous, the order does not matter: `f_xy = f_yx` (Clairaut, Theorem 2.3.4).
- The usual trap is that "has partial derivatives" is weaker than in one variable. Both partials
  can exist at a point where `f` is not even continuous (Example 2.2.9, below).

**Worked example.** First, switch on the two settings that this course uses throughout. One is
exact arithmetic, so that a fraction you type stays a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The other is the display
that writes answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

How do you tell Leonardo to hold `y` constant? You do not need to. `derive` differentiates in the
one variable it is given, and treats every other name as a constant. That is exactly a partial
derivative. Let's take CLP's Example 2.2.4, `f = x³ + y² + 4xy²`. *Predict* `f_x` and `f_y`
before you open the block.

```scala mdoc:passthrough
lesson.show("f := x^3 + y^2 + 4*x*y^2", "derive(f, x)", "derive(f, y)", "expand derive(f, y)")
```

Leonardo writes a derivative as it computes it, so `f_y` first comes out as `2*y + 4*x*2*y`.
`expand` collects it into `2y + 8xy`. To evaluate at `(1, 0)`, give the partials names, bind `x`
and `y`, and read the names. This works because a definition follows the current bindings
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). Unset the variables afterwards, so
that they are free again.

```scala mdoc:passthrough
lesson.show("fx := derive(f, x)", "fy := derive(f, y)", "x := 1", "y := 0", "fx", "fy",
            "unset x", "unset y")
```

`f_x(1, 0) = 3` and `f_y(1, 0) = 0`, as in the book.

Is there a shorter way to ask for a value at a point? You can define a function of several
variables as in one variable, with all its parameters in the brackets: `F(x, y) := ...`. Then
`F(1, 0)` is its value at the point `(1, 0)`, the two-variable form of `f(a)`. The parameters
belong to the definition, so `x` and `y` stay free. Write the body out in full. The partial
derivatives are still read by binding, as above.

```scala mdoc:passthrough
lesson.show("F(x, y) := x^3 + y^2 + 4*x*y^2", "F(1, 0)", "F(-1, 2)")
```

`F(1, 0) = 1` and `F(-1, 2) = -1 + 4 - 16 = -13`.

What about limits? `limit` takes one variable, so we examine a limit in two variables one path at
a time. CLP's Example 2.1.9 takes `q = (x² - y²)/(x² + y²)` at the origin. Along the line `y = mx`,
binding `y` to `m*x` turns `q` into a function of `x` alone. *Predict* the limit along the
`x` axis (`m = 0`) and along `y = 2x`.

```scala mdoc:passthrough
lesson.show("q := (x^2 - y^2)/(x^2 + y^2)", "y := m*x", "q", "m := 0", "limit(q, x, 0)",
            "m := 2", "limit(q, x, 0)", "unset m", "unset y")
```

Along `y = mx`, `q` is the constant `(1 - m²)/(1 + m²)`. So its limit is `1` along the `x` axis
and `-3/5` along `y = 2x`. Two paths give two values, so the limit does not exist.

Now mixed partials, on CLP's Example 2.3.1, `g = e^(my)·cos(nx)`. *Predict* whether the order of
differentiation matters.

```scala mdoc:passthrough
lesson.show("g := exp(m*y)*cos(n*x)", "derive(derive(g, x), y)", "derive(derive(g, y), x)",
            "expand derive(derive(g, x), y) - derive(derive(g, y), x)")
```

Both orders give `-mn·e^(my)·sin(nx)`, and the difference expands to `0`. Throughout this
lesson, we compare two formulas this way: we `expand` their difference.

**Your turn.**

1. *By hand, then check.* Find `f_x` and `f_y` at `(-3, 4)` for `p = 1/√(x² + y²)`. (CLP-3,
   exercise 2.2.2.4(c), where the function is called `f`.)
2. *With the tool.* For `r = 1/(u + 2v + 3w)`, find `∂³r/∂u∂v∂w` at `(3, 2, 1)`, and check
   that differentiating in the opposite order gives the same value. (CLP-3, exercise
   2.3.3.3(c).)
3. *Explain why.* Is there a function `f(x, y)` with `f_x = eʸ` and `f_y = eˣ`? (CLP-3,
   exercise 2.3.3.2.)

The link under this block opens the REPL with `p` and `r` defined:

```scala mdoc:passthrough
lesson.prepare("p := (x^2 + y^2)^(-1/2)", "r := 1/(u + 2*v + 3*w)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `f_x(-3, 4) = 3/125` and `f_y(-3, 4) = -4/125`. Write `p = (x² + y²)^(-1/2)`. The
one-variable chain rule gives `p_x = -x(x² + y²)^(-3/2)` and `p_y = -y(x² + y²)^(-3/2)`. At the
point `x² + y² = 25`, so `(x² + y²)^(-3/2) = 1/125`.

```scala mdoc:passthrough
lesson.show("px := derive(p, x)", "py := derive(p, y)", "x := -3", "y := 4", "px", "py",
            "unset x", "unset y")
```

**2.** Both orders give `-9/2500`. Each derivative brings down one more power and one more
coefficient. With `s = u + 2v + 3w`, we get `r_u = -s⁻²`, then `r_uv = 4s⁻³`, then
`r_uvw = -36s⁻⁴`. At the point `s = 10`. The formula Leonardo builds is long, so the block
only evaluates it:

```scala mdoc:passthrough
lesson.show("ruvw := derive(derive(derive(r, u), v), w)", "rwvu := derive(derive(derive(r, w), v), u)",
            "u := 3", "v := 2", "w := 1", "ruvw", "rwvu", "unset u", "unset v", "unset w")
```

**3.** No. Such an `f` would have continuous mixed partials `f_xy = (eʸ)_y = eʸ` and
`f_yx = (eˣ)_x = eˣ`. Clairaut's theorem would make them equal. But `eʸ ≠ eˣ` away from the line
`y = x`. Here are the two derivatives the argument needs:

```scala mdoc:passthrough
lesson.show("derive(exp(y), y)", "derive(exp(x), x)")
```

</details>

## The chain rule

**Read:** CLP-3,
[section 2.4](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_chain_rule.html), subsections
2.4.1 and 2.4.2, and Example 2.2.10 again. Study them before going on.

**Key idea.**

- If `x` and `y` depend on `t`, then `F(t) = f(x(t), y(t))` has
  `dF/dt = f_x·dx/dt + f_y·dy/dt`, with the partials evaluated at `(x(t), y(t))`
  (CLP-3, Theorem 2.4.1 and Equation 2.4.2). There is one term for each intermediate variable.
- With two parameters `s` and `t`, the same sum is written once for `∂/∂s` and once for `∂/∂t`.
- **Implicit differentiation:** if `G(x, y, z) = 0` defines `z(x, y)`, the chain rule applied to
  `G(x, y, z(x, y)) = 0` gives `z_x = -G_x/G_z` (Example 2.2.10).
- In Leonardo, binding `x := cos(t)` makes every formula in `x` a formula in `t`, so `derive(f, t)`
  differentiates the composition directly. The chain rule is the second route, and the two must
  agree.
- The usual trap is evaluating the partials at `(s, t)` instead of at `(x(s, t), y(s, t))`.

**Worked example.** How fast does `f` change as a point moves along a curve? CLP's Example 2.4.6
takes `f = x² - y²` along `x = cos t`, `y = sin t`. *Predict* `dF/dt` from the chain rule before
you open the block. After `x` and `y` are bound, the partials are still the partial derivatives of
`f`, `2x` and `-2y`. That is because Leonardo differentiates in `x` before it puts `cos t` in its
place.

```scala mdoc:passthrough
lesson.show("f := x^2 - y^2", "fx := derive(f, x)", "fy := derive(f, y)",
            "x := cos(t)", "y := sin(t)", "f", "fx", "fy", "expand derive(f, t)",
            "expand derive(f, t) - (fx*derive(x, t) + fy*derive(y, t))", "unset x", "unset y")
```

The direct derivative is `-4 cos t sin t`, as in the book. The chain-rule sum is
`2x·(-sin t) + (-2y)·cos t`, with `x = cos t` and `y = sin t`. The two differ by `0`.

Now implicit differentiation, on CLP's Example 2.2.10. The equation `z⁵ + y²eᶻ + e²ˣ = 0`
defines `z(x, y)` near `(0, 0, -1)`. *Predict* `∂z/∂x` there from `-G_x/G_z`.

```scala mdoc:passthrough
lesson.show("G := z^5 + y^2*exp(z) + exp(2*x)", "Gx := derive(G, x)", "Gz := derive(G, z)",
            "x := 0", "y := 0", "z := -1", "G", "-Gx/Gz", "unset x", "unset y", "unset z")
```

`G` is `0` at the point, so the point lies on the surface. There `G_x = 2e²ˣ = 2` and
`G_z = 5z⁴ + y²eᶻ = 5`, so `∂z/∂x = -2/5`.

**Your turn.**

1. *By hand, then check.* Find `∂w/∂s` and `∂w/∂t` for `w = x² + y² + z²` with `x = st`,
   `y = s cos t`, `z = s sin t`, by the chain rule. (CLP-3, exercise 2.4.5.6.)
2. *With the tool.* `Z = x²y + x` with `x = s² + 3t` and `y = 2s - t`. Find `∂Z/∂s` and
   `∂Z/∂t` at `s = 1`, `t = 2`. (APEX, Example 13.5.8, where the function is called `z`.)
3. *Explain why.* `w = f(x, y, t)`, with `x` and `y` depending on `t`. At some instant
   `f_x = 2`, `f_y = -3`, `f_t = 5`, `dx/dt = 1` and `dy/dt = 2`. Find `dw/dt`, and explain why
   it differs from `f_t`. (CLP-3, exercise 2.4.5.3.)

The link under this block opens the REPL with `Z` and with exercise 1's `w`, called `W`, defined:

```scala mdoc:passthrough
lesson.prepare("W := x^2 + y^2 + z^2", "Z := x^2*y + x")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `∂w/∂s = 2st² + 2s` and `∂w/∂t = 2s²t`. The chain rule gives
`w_s = 2x·t + 2y·cos t + 2z·sin t = 2st² + 2s(cos²t + sin²t)` and
`w_t = 2x·s + 2y·(-s sin t) + 2z·(s cos t) = 2s²t`. Leonardo agrees, and applies
`cos²t + sin²t = 1` itself.

```scala mdoc:passthrough
lesson.show("x := s*t", "y := s*cos(t)", "z := s*sin(t)", "expand derive(W, s)", "expand derive(W, t)",
            "unset x", "unset y", "unset z")
```

**2.** `∂Z/∂s = 100` and `∂Z/∂t = -46`. At `s = 1`, `t = 2` the intermediate values are `x = 7`
and `y = 0`. The chain rule gives `Z_s = (2xy + 1)·2s + x²·2 = 2 + 98` and
`Z_t = (2xy + 1)·3 + x²·(-1) = 3 - 49`.

```scala mdoc:passthrough
lesson.show("x := s^2 + 3*t", "y := 2*s - t", "Zs := derive(Z, s)", "Zt := derive(Z, t)",
            "s := 1", "t := 2", "Zs", "Zt", "unset s", "unset t", "unset x", "unset y")
```

**3.** `dw/dt = 1`. The chain rule has three terms, one per argument of `f`:
`f_x·dx/dt + f_y·dy/dt + f_t = 2·1 + (-3)·2 + 5`. `f_t` is only the last term. It is the rate of
change with `x` and `y` held fixed. `dw/dt` also counts the change that comes from `x` and `y`
moving.

```scala mdoc:passthrough
lesson.show("2*1 + (-3)*2 + 5")
```

</details>

## Where the habit fails

In one variable, a function with a derivative at a point is continuous there. Is the same true in
two variables? No: having both partial derivatives does not even give that. CLP's Example 2.2.9
takes `h = x²/(x - y)` off the line `y = x`, and `h = 0` on it. On the `x` axis `h = x`, and on
the `y` axis `h = 0`. So `h_x(0, 0) = 1` and `h_y(0, 0) = 0` by the definition. Yet along the
curve `y = x - x³`, which reaches the origin, `h = 1/x`:

```scala mdoc:passthrough
lesson.show("h := x^2/(x - y)", "y := x - x^3", "h", "limit(h, x, 0, +)", "limit(h, x, 0, -)",
            "unset y")
```

Near the origin `h` runs off to `+∞` and `-∞`, yet its value at the origin is `0`. So it is not
continuous there. **The partials only look along the two axes.** The chain rule, the tangent plane
of [CA 09B](../09b/) and the gradient need more. They need partial derivatives that are continuous
near the point. Every function built from the usual formulas has them, away from its singular
points.

## Recall

Close this page and write down, without looking:

1. what `∂f/∂x` means, and how Leonardo computes it at a point;
2. how to show that a limit in two variables does not exist;
3. when `f_xy = f_yx`;
4. the chain rule for `f(x(t), y(t))`, and the formula for `z_x` when `G(x, y, z) = 0`.

<details markdown="1">
<summary>Compare with</summary>

1. It is the derivative in `x` with every other variable held constant: the slope along the `x`
   direction. `derive(f, x)` treats the other names as constants. To evaluate it, bind the
   variables, read the result, and unset them.
2. Find two paths to the point along which the limits differ. Agreement along many paths,
   even every line, proves nothing.
3. When both mixed partials are continuous (Clairaut's theorem).
4. `dF/dt = f_x·x'(t) + f_y·y'(t)`, with the partials taken at `(x(t), y(t))`. And
   `z_x = -G_x/G_z`.

</details>

## Mixed practice

1. `zy - y + x = ln(xyz)` defines `z(x, y)` near `(-1, -2, 1/2)`. Find `∂z/∂x` and `∂z/∂y`
   there. (CLP-3, exercise 2.2.2.6.)
2. For `f = x²y³`, find `f_xx`, `f_xyy` and `f_yxy`. Why are the last two equal? (CLP-3,
   exercise 2.3.3.3(a).)
3. Find the slope of the curve `x² + xy + y³ = 3` at `(1, 1)` as `-F_x/F_y`, as in
   [CA 02D](../02d/).
4. Does `xy/(x² + y²)` have a limit at the origin? Follow the lines `y = x` and `y = -x`.
5. Find `f_xxy` for `f = e^(2x + 3y)` without differentiating three times.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), and on paper where
the algebra is short.

<details markdown="1">
<summary>Solutions</summary>

**1.** `∂z/∂x = 1/2` and `∂z/∂y = 0`. Let `K = zy - y + x - ln(xyz)`. At the point `K = 0`,
`K_x = 1 - 1/x = 2`, `K_y = z - 1 - 1/y = 0` and `K_z = y - 1/z = -4`. Then `z_x = -K_x/K_z` and
`z_y = -K_y/K_z`.

```scala mdoc:passthrough
lesson.show("K := z*y - y + x - ln(x*y*z)", "Kx := derive(K, x)", "Ky := derive(K, y)",
            "Kz := derive(K, z)", "x := -1", "y := -2", "z := 1/2", "K", "-Kx/Kz", "-Ky/Kz",
            "unset x", "unset y", "unset z")
```

**2.** `f_xx = 2y³`, and `f_xyy = f_yxy = 12xy`. The two are equal by Clairaut's theorem, applied
to `f_x` and `f_y`, whose partials are continuous polynomials.

```scala mdoc:passthrough
lesson.show("expand derive(derive(x^2*y^3, x), x)", "expand derive(derive(derive(x^2*y^3, x), y), y)",
            "expand derive(derive(derive(x^2*y^3, y), x), y)")
```

**3.** The slope is `-3/4`. Let `F = x² + xy + y³ - 3`. At `(1, 1)`, `F_x = 2x + y = 3` and
`F_y = x + 3y² = 4`. The point lies on the curve, because `F = 0` there.

```scala mdoc:passthrough
lesson.show("F := x^2 + x*y + y^3 - 3", "Fx := derive(F, x)", "Fy := derive(F, y)", "x := 1",
            "y := 1", "F", "-Fx/Fy", "unset x", "unset y")
```

**4.** No. Along `y = mx` the function is the constant `m/(1 + m²)`. It is `1/2` along `y = x`
and `-1/2` along `y = -x`.

```scala mdoc:passthrough
lesson.show("P := x*y/(x^2 + y^2)", "y := m*x", "m := 1", "limit(P, x, 0)", "m := -1",
            "limit(P, x, 0)", "unset m", "unset y")
```

**5.** `f_xxy = 12e^(2x + 3y)`. Each `x` derivative brings down a factor `2` and each `y`
derivative a factor `3`, so `f_xxy = 2·2·3·f` (CLP-3, Example 2.3.2).

```scala mdoc:passthrough
lesson.show("expand derive(derive(derive(exp(2*x + 3*y), x), x), y)")
```

</details>

## More practice

Try CLP-3's exercises: in
[section 2.2](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_partials.html), exercises 4(a),
4(b), 5 and 9; in
[section 2.3](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_higher_order.html), exercises
3(b), 4 and 6(a); in
[section 2.4](https://personal.math.ubc.ca/~CLP/CLP3/clp_3_mc/sec_chain_rule.html), exercises 8,
16, 22 and 23(b). The answers are in the book's appendices.

## Next

[CA 09B](../09b/) puts the two partial derivatives together. They become the tilt of the tangent
plane and the best linear approximation of `f`. They also become one vector, the gradient, whose
dot product with a direction gives the slope along it.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-3 Multivariable Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), sections 2.1 to 2.4: Examples
2.1.9, 2.2.4, 2.2.9, 2.2.10, 2.3.1 and 2.4.6, exercises 2.2.2.4(c), 2.2.2.6, 2.3.3.2,
2.3.3.3(a), 2.3.3.3(c), 2.4.5.3 and 2.4.5.6; the results cited are Definition 2.2.1, Remark
2.2.3, Example 2.1.10, Example 2.3.2, Theorem 2.3.4, Theorem 2.4.1 and Equation 2.4.2. Exercise 2
of the second cycle is Example 13.5.8 of Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)). **Changes:** the
computations are done with Leonardo, limits along paths by binding `y` to the path, and every
derivative is checked by a second route; some functions are renamed (`p`, `r`, `Z`, `K`, `h`);
the prose is this course's own, and no passage of either book is reproduced. The warm-up and
mixed practice exercises 3 to 5 are the course's own. The lesson is shared under the same
licence, CC BY-NC-SA 4.0. The stick-figure picture is the course's own, set in Comic Neue (SIL
Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
