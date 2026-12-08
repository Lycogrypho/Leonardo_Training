---
title: "CA 01B - Limits at infinity and continuity"
permalink: /ca/01b/
nav_order: 2
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 01B - Limits at infinity and continuity

**Goal:** find the limit of a function as `x` grows without bound, decide where a function is
continuous, and use the intermediate value theorem to trap a root in a short interval.

**Before you start**

- **Prerequisites:** [CA 01A](../01a/) (limits at a point, one-sided limits and the limit laws).
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus*,
  [section 1.5, Limits at Infinity](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_5.html),
  and [section 1.6, Continuity](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_6.html).
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [1.6, Limits Involving Infinity](https://opentext.uleth.ca/apex-calculus/sec_limits_infty.html),
  subsection 1.6.4, and [1.5, Continuity](https://opentext.uleth.ca/apex-calculus/sec_continuity.html).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:** [`limit`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#limits) at
`inf` and `-inf`;
[`solve`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--single-equation) for the
points where a function breaks or crosses a value, and
[`solve` on an inequality](https://lycogrypho.github.io/Leonardo/cheatsheet.html#solve--inequalities)
for the interval where it is defined; the comparison
[`==`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#equation-relations) to check
continuity at a point.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Find `lim_{x→2} (x² - 4)/(x - 2)`.
2. Find the one-sided limits of `1/(x - 1)` at 1.
3. Why can a table of values suggest a limit but never prove one?

<details markdown="1">
<summary>Answers</summary>

1. `4`: the quotient is `x + 2` for `x ≠ 2` ([CA 01A](../01a/), the limit laws).
2. `-∞` from the left and `+∞` from the right: `x - 1` is a small negative number just left
   of 1, and a small positive one just right of it.
3. It samples finitely many points, and different points can suggest different limits, as the
   two tables of `sin(π/x)` near 0 did ([CA 01A](../01a/), "Where the habit fails").

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

CA 01A let `x` approach a point. This lesson first lets it run off to infinity, which describes
long-run behaviour: the level a concentration settles at, the horizontal asymptote of a graph.
Then it names the functions whose limit at a point is simply their value there, the
**continuous** ones. Continuity is what makes substitution legitimate, and it carries a
guarantee, the intermediate value theorem: a continuous function that is negative at one end of
an interval and positive at the other has a root in between. That guarantee is the basis of the
bisection method, and of every claim that "an equation has a solution" which no formula proves.

Think of a hiker climbing from a valley at 500 metres to a summit at 1500. Whatever the path,
she crosses the 1000-metre line somewhere, even if no sign marks the spot: a continuous path
cannot skip a height. A frog crossing a stream is another matter. It jumps from one bank to the
other and never touches the water: a jump can skip any value. Continuity is what forbids the
jump, and the theorem needs it.

![Two panels. Left: a stick-figure hiker on a winding path from a valley marked 500 m to a summit marked 1500 m; a dashed line marks 1000 m, and the hiker says she never saw the 1000 m sign, but she must have crossed it. Right: a frog in mid-leap over a stream from one bank to the other, saying that it went from one side to the other and never touched the water.](CA%20-%2001B%20-%20Comic.svg)

The lesson has two cycles: **limits at infinity**, then **continuity and the intermediate value
theorem**. A last section shows a sign change that hides no root.

## Limits at infinity

**Read:** CLP-1, [section 1.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_5.html).
Study it before going on.

**Key idea.**

- `lim_{x→∞} f(x) = L` means that `f(x)` is as close to `L` as you like for every large enough
  `x` (CLP-1, Definition 1.5.1); `x → -∞` likewise. `1/x` tends to 0 at both (Theorem 1.5.3),
  and the limit laws hold as before (Theorem 1.5.4).
- A rational function: factor the highest power of `x` out of numerator and denominator. Equal
  degrees give the ratio of the leading coefficients, a lower numerator gives 0, a higher one
  gives `±∞`.
- A square root: `√(x²) = |x|`, which is `-x` for negative `x`. Limits at `+∞` and `-∞` can
  then differ in sign (Examples 1.5.6 and 1.5.7).
- `∞ - ∞` and `∞/∞` are undetermined (Theorem 1.5.9): the limit may be anything, or not exist.
- In Leonardo, `limit` answers a rational function or a polynomial directly. A difference of two
  roots it may leave unevaluated: multiply by the conjugate, as the book does, and it answers.

**Worked example.** First switch on the two settings this course uses throughout: exact
arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)) and the display
with the fewest brackets ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

CLP-1 Example 1.5.5, `q(x) = (x² - 3x + 4)/(3x² + 8x + 1)`. As a function, as in CA 01A,
`q(10^k)` lets `tabulate` read `q` at 10, 100, 1000 and 10000. *Predict* the limit from the
leading terms before you open the block.

```scala mdoc:passthrough
lesson.show("q(x) := (x^2 - 3*x + 4)/(3*x^2 + 8*x + 1)", "tabulate(q(10^k), k, 1, 4)",
            "limit(q(x), x, inf)", "limit(q(x), x, -inf)")
```

The values creep up towards `1/3`, the ratio of the leading coefficients, at both ends. A root
changes that: CLP-1 Examples 1.5.6 and 1.5.7 take `√(4x² + 1)/(5x - 1)`. *Predict* the sign at
`-∞`.

```scala mdoc:passthrough
lesson.show("limit((4*x^2 + 1)^(1/2)/(5*x - 1), x, inf)", "limit((4*x^2 + 1)^(1/2)/(5*x - 1), x, -inf)")
```

The limits are `2/5` and `-2/5`, in decimals with the fractions in the notes. For large `x` the
numerator is about `2|x|` and the denominator about `5x`: at `-∞` they have opposite signs.

The numerator of `q` on its own is a polynomial whose terms pull in opposite directions, an
`∞ - ∞` term by term. Factoring out `x²`, the book's first step for `q`, shows why the highest
power wins, and `limit` agrees with both forms:

```scala mdoc:passthrough
lesson.show("limit(x^2 - 3*x + 4, x, inf)", "limit(x^2*(1 - 3/x + 4/x^2), x, inf)")
```

Finally `∞ - ∞`, from CLP-1 Example 1.5.10. `F = x⁻²`, `G = 2x⁻²` and `H = x⁻² - 1` all tend to
`+∞` at 0. *Predict* the three differences, then read them at `x = 10^(-k)`:

```scala mdoc:passthrough
lesson.show("F(x) := x^(-2)", "G(x) := 2*x^(-2)", "H(x) := x^(-2) - 1",
            "tabulate(F(10^(-k)) - G(10^(-k)), k, 1, 4)", "tabulate(F(10^(-k)) - H(10^(-k)), k, 1, 4)",
            "tabulate(G(10^(-k)) - H(10^(-k)), k, 1, 4)")
```

Three differences of the same kind, `∞ - ∞`, and three answers: `F - G = -x⁻²` tends to `-∞`,
`F - H = 1` is 1 everywhere, and `G - H = x⁻² + 1` tends to `+∞`. The algebra decides; the
shape `∞ - ∞` does not.

**Your turn.**

1. *By hand, then check.* Find `lim_{x→∞} (5x² - 3x + 1)/(3x² + x + 7)`. (CLP-1, section 1.5,
   exercise 13.)
2. *With the tool.* Find `lim_{x→∞} (√(x² + x) - x)`. What does Leonardo answer for the
   difference as written, and what must you do first? (CLP-1, section 1.5, exercise 12.)
3. *Explain why.* Find the limits of `(x + 1)/√(x²)` at `-∞` and at `+∞`. Why do they differ?
   (CLP-1, section 1.5, exercises 18 and 19.)

Exercises 1 and 3 need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
Exercise 2 opens with the difference defined as `d`:

```scala mdoc:passthrough
lesson.prepare("d := (x^2 + x)^(1/2) - x")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The limit is `5/3`. Numerator and denominator both have degree 2, so the limit is the
ratio of the leading coefficients:

```scala mdoc:passthrough
lesson.show("limit((5*x^2 - 3*x + 1)/(3*x^2 + x + 7), x, inf)")
```

**2.** The limit is `1/2`. As written it is `∞ - ∞`, and Leonardo leaves it unevaluated.
Multiplying above and below by the conjugate `√(x² + x) + x` turns the difference into
`x/(√(x² + x) + x)`, an `∞/∞` with leading terms `x` and `2x`:

```scala mdoc:passthrough
lesson.show("limit(d, x, inf)", "limit(x/((x^2 + x)^(1/2) + x), x, inf)")
```

**3.** The limit is `-1` at `-∞` and 1 at `+∞`. `√(x²) = |x|`, so the quotient is
`(x + 1)/|x|`: for large negative `x` that is `-(x + 1)/x`, close to `-1`, and for large positive
`x` it is close to 1.

```scala mdoc:passthrough
lesson.show("limit((x + 1)/(x^2)^(1/2), x, -inf)", "limit((x + 1)/(x^2)^(1/2), x, inf)")
```

</details>

## Continuity and the intermediate value theorem

**Read:** CLP-1, [section 1.6](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_6.html).
Study it before going on.

**Key idea.**

- `f` is **continuous at `a`** when `lim_{x→a} f(x) = f(a)` (CLP-1, Definition 1.6.1): `f(a)`
  exists, the limit exists, and the two agree. One-sided continuity and continuity on `[a, b]`
  use the one-sided limits (Definitions 1.6.2 and 1.6.3).
- A discontinuity is **removable** (the limit exists but is not the value), a **jump** (the
  one-sided limits differ) or **infinite** (Example 1.6.4).
- Sums, products, quotients with a nonzero denominator, and compositions of continuous functions
  are continuous (Theorems 1.6.5 and 1.6.10), and so are the usual functions on their domains
  (Theorem 1.6.8). A formula is continuous wherever it is defined, so finding where it is
  continuous means solving for where a denominator vanishes or a square root meets a negative
  number.
- **The intermediate value theorem** (Theorem 1.6.12): if `f` is continuous on `[a, b]` and `Y`
  lies between `f(a)` and `f(b)`, then `f(c) = Y` for some `c` in `[a, b]`. Halving the interval
  and keeping the half where the sign changes is **bisection** (Example 1.6.15).
- The usual trap: the theorem says that `c` exists, not where, and only for a function
  continuous on the whole closed interval.

**Worked example.** The three discontinuities of CLP-1 Example 1.6.4. The jump, `x` left of 1
and `x + 2` from 1 on, is `x + 2·step(x - 1)`, as in CA 01A. *Predict* its one-sided limits and
its value at 1.

```scala mdoc:passthrough
lesson.show("f(x) := x + 2*step(x - 1)", "limit(f(x), x, 1, -)", "limit(f(x), x, 1, +)", "f(1)")
```

The value at 1 is 3, the right-hand limit, so `f` is continuous from the right at 1 and not
from the left: a jump. The other two, the removable `(x³ - x²)/(x - 1)` of CA 01A and the
infinite `1/x²`:

```scala mdoc:passthrough
lesson.show("h := (x^3 - x^2)/(x - 1)", "limit(h, x, 1)", "limit(1/x^2, x, 0)")
```

`h` has a limit at 1 and no value there; giving it the value 1 removes the break. `1/x²` has
neither a finite limit nor a value at 0, and no choice of value can help.

Where is `sin(x)/(x² - 5x + 6)` continuous? (CLP-1 Example 1.6.9.) Everywhere its denominator is
not 0. `solve` finds those points and binds them as `x_1` and `x_2`
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)), and `unset` frees the names:

```scala mdoc:passthrough
lesson.show("solve(x^2 - 5*x + 6 = 0, x)", "unset x_1", "unset x_2",
            "limit(sin(x)/(x^2 - 5*x + 6), x, 2, -)", "limit(sin(x)/(x^2 - 5*x + 6), x, 2, +)")
```

The function is continuous except at 2 and 3, where it has infinite discontinuities: `sin` is
not 0 there. At a point of continuity the limit is the value, which `==` can check. CLP-1
Example 1.6.11's `sin(x² + cos x)`, at 1:

```scala mdoc:passthrough
lesson.show("limit(sin(x^2 + cos(x)), x, 1) == sin(1 + cos(1))")
```

Now the intermediate value theorem, on CLP-1 Examples 1.6.14 and 1.6.15:
`v(x) = x - 1 + sin(πx/2)` on `[0, 1]`. *Predict* the sign at each midpoint before you open the
block.

```scala mdoc:passthrough
lesson.show("v(x) := x - 1 + sin(pi*x/2)", "v(0)", "v(1)", "v(1/2)", "v(1/4)", "v(3/8)", "v(7/16)")
```

The function is continuous, `-1` at 0 and 1 at 1, so it has a root in `[0, 1]`. At `1/2` the
value is exact, `√2/2 - 1/2`, positive since `√2/2 ≈ 0.707`. The midpoints keep the half where
the sign changes: `[0, 1/2]`, `[1/4, 1/2]`, `[3/8, 1/2]`, `[3/8, 7/16]`. After
four steps the root is trapped in an interval of length `1/16`. `solve` finishes the job
numerically when it finds no formula, and binds `x`:

```scala mdoc:passthrough
lesson.show("solve(x - 1 + sin(pi*x/2) = 0, x)", "unset x")
```

The root, `0.40539`, lies in `[3/8, 7/16] = [0.375, 0.4375]`.

**Your turn.**

1. *By hand, then check.* `f(x)` is `x² - 4` for `x < c` and `3x` for `x ≥ c`. For which `c` is
   `f` continuous? (CLP-1, section 1.6, exercise 19.)
2. *With the tool.* Find an interval of length one that contains a root of
   `P(x) = x⁷ - 15x⁶ + 9x² - 18x + 15`. (CLP-1, section 1.6, exercise 26.)
3. *Explain why.* Where is `1/√(x² - 1)` continuous? Why are 1 and `-1` left out? (CLP-1,
   section 1.6, exercise 14.)

Exercises 1 and 3 need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
Exercise 2 opens with `P` defined:

```scala mdoc:passthrough
lesson.prepare("P(x) := x^7 - 15*x^6 + 9*x^2 - 18*x + 15")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** `c = -1` or `c = 4`. Each piece is continuous, so only the joint at `c` matters. There the
left-hand limit is `c² - 4` and the value, which is also the right-hand limit, is `3c`; they
must agree, `c² - 4 = 3c`, and `c² - 3c - 4 = (c + 1)(c - 4)`:

```scala mdoc:passthrough
lesson.show("solve(c^2 - 4 = 3*c, c)", "unset c_1", "unset c_2")
```

**2.** `[0, 1]`, and also `[14, 15]`. A table of `P` at the whole numbers shows its sign: `P(0)`
is 15, `P(1)` is `-8`, and `P` stays negative up to `P(14)`, then `P(15)` is positive. A
polynomial is continuous, so the theorem puts a root in each interval where the sign changes:

```scala mdoc:passthrough
lesson.show("tabulate(P(k), k, 0, 15)")
```

**3.** It is continuous where `x < -1` or `x > 1`, and nowhere else. The formula is defined only
where `x² - 1 > 0`: at `±1` the denominator is 0, and between them the square root meets a
negative number. A function cannot be continuous where it is not defined:

```scala mdoc:passthrough
lesson.show("solve(x^2 - 1 > 0, x)")
```

</details>

## Where the habit fails

The habit: a function that changes sign on an interval has a root there, so bisect. Try it on
`tan x` over `[1, 2]`. *Predict* what the values at the midpoints do as the interval shrinks.

```scala mdoc:passthrough
lesson.show("tan(1)", "tan(2)", "tan(3/2)", "tan(7/4)", "tan(13/8)", "tan(25/16)", "tan(51/32)",
            "25/16 < pi/2 and pi/2 < 51/32")
```

`tan 1 > 0` and `tan 2 < 0`, and bisection obediently keeps the half where the sign changes:
`[3/2, 2]`, `[3/2, 7/4]`, `[3/2, 13/8]`, `[25/16, 13/8]`, `[25/16, 51/32]`. But the values at the
midpoints stay large instead of shrinking, and the interval closes in on `π/2 ≈ 1.5708`, which the
last line places inside it: there `tan` has no value and a vertical asymptote. `tan` is not continuous on `[1, 2]`, so the theorem
promises nothing, and there is no root: `tan` jumps from `+∞` to `-∞` across `π/2`, the frog's
leap. Near a true root the values shrink towards 0; near a pole they blow up. Check continuity
before you trust a sign change.

## Recall

Close this page and write down, without looking:

1. how to find the limit of a rational function at `±∞`;
2. why a square root can make the limits at `+∞` and `-∞` differ;
3. the three conditions for continuity at a point, and the three kinds of discontinuity;
4. the intermediate value theorem, and what it needs.

<details markdown="1">
<summary>Compare with</summary>

1. Factor the highest power out of numerator and denominator. Equal degrees: the ratio of the
   leading coefficients; a lower numerator: 0; a higher one: `±∞`.
2. `√(x²) = |x|`, which is `-x` for negative `x`, so a sign changes between the two ends.
3. `f(a)` exists, `lim_{x→a} f(x)` exists, and they are equal. Removable (the limit exists but
   is not the value), jump (the one-sided limits differ), infinite (the function is unbounded).
4. If `f` is continuous on `[a, b]` and `Y` lies between `f(a)` and `f(b)`, then `f(c) = Y` for
   some `c` in `[a, b]`. It needs continuity on the whole closed interval, and it does not say
   where `c` is.

</details>

## Mixed practice

1. Find `lim_{x→∞} (5x² + 10)/(3x³ + 2x² + x)`.
2. Find the limits of `4/(e⁻ˣ + 1)` at `-∞` and at `+∞`.
3. `a(x) = x·sin(1/x)` for `x ≠ 0`, and `a(0) = k`. For which `k` is `a` continuous at 0?
4. Use the intermediate value theorem to find `∛7` to two decimal places, with tables of `x³ - 7`.
5. Is `(x² - 4)/(x - 2)` continuous at 2? Can a value at 2 make it continuous?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The limit is 0: the numerator has the lower degree. (CLP-1, section 1.5, exercise 17.)

```scala mdoc:passthrough
lesson.show("limit((5*x^2 + 10)/(3*x^3 + 2*x^2 + x), x, inf)")
```

**2.** The limit is 0 at `-∞` and 4 at `+∞`. At `-∞`, `e⁻ˣ` grows without bound and the quotient
shrinks to 0; at `+∞`, `e⁻ˣ` tends to 0 and the quotient to `4/1`. (APEX, section 1.6,
exercise 11.)

```scala mdoc:passthrough
lesson.show("limit(4/(exp(-x) + 1), x, -inf)", "limit(4/(exp(-x) + 1), x, inf)")
```

**3.** `k = 0`. Continuity at 0 needs `k` to be the limit, and `|x·sin(1/x)| ≤ |x|` squeezes the
limit to 0, as in [CA 01A](../01a/). (CLP-1, section 1.6, exercise 11.)

```scala mdoc:passthrough
lesson.show("limit(x*sin(1/x), x, 0)")
```

**4.** `∛7 ≈ 1.91`. `x³ - 7` is continuous, `-6` at 1 and 1 at 2. A table in steps of `1/10`
finds the sign change between 1.9 and 2, and a table in steps of `1/100` between 1.91 and 1.92.
`solve` gives more digits and binds `x`. (CLP-1, section 1.6, exercise 27.)

```scala mdoc:passthrough
lesson.show("tabulate((1 + k/10)^3 - 7, k, 8, 10)", "tabulate((19/10 + k/100)^3 - 7, k, 0, 2)",
            "solve(x^3 = 7, x)", "unset x")
```

**5.** No, it has no value at 2; giving it the value 4 makes it continuous. The limit at 2 is 4,
as in the warm-up, so the discontinuity is removable:

```scala mdoc:passthrough
lesson.show("limit((x^2 - 4)/(x - 2), x, 2)")
```

</details>

## More practice

CLP-1's exercises at the end of
[section 1.5](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_5.html) (subsection 1.5.2)
and of [section 1.6](https://personal.math.ubc.ca/~CLP/CLP1/clp_1_dc/sec_1_6.html) (subsection
1.6.4). APEX's exercises at the end of
[section 1.5](https://opentext.uleth.ca/apex-calculus/sec_continuity.html) and of
[section 1.6](https://opentext.uleth.ca/apex-calculus/sec_limits_infty.html).

## Next

[CA 02A](../02a/) takes the limits of CA 01A's tangent slopes and velocities and makes them a
definition: the derivative, the limit of a difference quotient at a point.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-1 Differential Calculus* (University of
British Columbia, CC BY-NC-SA 4.0, [personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)),
and is shared under the same licence. Its worked examples and some exercises take their
functions from the book: Examples 1.5.5, 1.5.6, 1.5.7 and 1.5.10, Examples 1.6.4, 1.6.9, 1.6.11,
1.6.14 and 1.6.15, exercises 12, 13, 17, 18 and 19 of section 1.5, and exercises 11, 14, 19, 26
and 27 of section 1.6. Exercise 11 of section 1.6 of Hartman et al., *APEX Calculus* (CC BY-NC
4.0, [opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)), is mixed
practice 2. **Changes:** the computations are done with Leonardo; the jump of Example 1.6.4 is
written with `step`; the tables of Example 1.5.10 replace the book's algebra as a first look;
exercise 27 of section 1.6 is worked with tables of exact values where the book allows only a
calculator's four operations; and the prose is this course's own. No passage of either book is
reproduced. The warm-up, the example on `tan`, and mixed practice 5 are the course's own. The
picture is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.8.3.*
