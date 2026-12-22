---
title: "CA 06A - Integration by parts and trigonometric integrals"
permalink: /ca/06a/
nav_order: 19
parent: "CA - Calculus"
grand_parent: "Foundations"
---

# CA 06A - Integration by parts and trigonometric integrals

**Goal:** after this lesson you can integrate products such as `x·eˣ` and `eˣ·sin x` by parts,
integrate powers of sine, cosine, tangent and secant, and check every antiderivative, Leonardo's
included, by differentiating it back.

**Before you start**

- **Prerequisites:** [CA 04B](../04b/) for the fundamental theorem and substitution, and
  [CA 02B](../02b/) for the product rule.
- **Study first:** Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus*,
  [section 1.7, Integration by parts](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_intbyparts.html),
  and [section 1.8, Trigonometric Integrals](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigint.html).
  In section 1.8, read subsections 1.8.1 and 1.8.2.
- **Alternatives:** Hartman et al., *APEX Calculus*,
  [6.2, Integration by Parts](https://opentext.uleth.ca/apex-calculus/sec_IBP.html), and
  [6.3, Trigonometric Integrals](https://opentext.uleth.ca/apex-calculus/sec_trigint.html).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`consolidate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment) to freeze an
answer before differentiating it, with
[`integral`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indefinite-integration),
[`derive`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#differentiation) and
[`expand`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands) from the
earlier lessons.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. Compute `∫ 2x·cos(x²) dx`.
2. Find the average value of `x²` on `[0, 3]`.
3. Differentiate `x·eˣ`.

<details markdown="1">
<summary>Answers</summary>

1. The answer is `sin(x²) + C`, by the substitution `u = x²`, `du = 2x dx` ([CA 04B](../04b/)).
2. The average is `3`. The integral `∫₀³ x² dx = 9` is divided by the length of the interval, 3
   ([CA 05B](../05b/)).
3. The answer is `eˣ + x·eˣ`, by the product rule ([CA 02B](../02b/)). Integration by parts runs
   this rule backwards.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How do you integrate a product such as `x·eˣ`? Substitution undoes the chain rule. This
lesson adds the method that undoes the product rule, *integration by parts*. It also adds a family
of recipes for *trigonometric integrals*. These recipes use `sin²x + cos²x = 1` to turn a power of
sines and cosines into something a substitution can finish. Together with substitution, they
integrate most of the functions you meet in practice, and the next two lessons build on them.

Think of integration by parts as a trade-in counter. You hand over the integral you cannot do,
`∫ u dv`. You get back a product you can write down, `uv`, plus another integral, `∫ v du`. The
trade is good when the integral you get back is easier than the one you gave. For example,
differentiating `u = x` turns it into `1`. If you trade the other way round, you leave with a
harder integral than the one you brought. A trigonometric integral is a trade too. You set one
factor aside for `du`, and you trade the rest for the other function with `cos²x = 1 - sin²x`.

![Two panels. Left: at a counter marked Trade-in, a customer hands over a box labelled the integral of x e to the x; the clerk gives back a card reading x e to the x and a smaller box labelled minus the integral of e to the x, and the customer says that is a fair trade. Right: another customer, who chose u = e to the x, walks away carrying a much bigger box labelled the integral of x squared e to the x over 2, and the clerk calls after him that he traded down.](CA%20-%2006A%20-%20Comic.svg)

The lesson has two cycles. The first is integration by parts. The second is trigonometric
integrals. A last section shows where an antiderivative printed without its absolute value gives a
complex number.

## Integration by parts

**Read:** CLP-2, [section 1.7](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_intbyparts.html).
Study it before going on.

**Key idea.**

- *Integration by parts* is the product rule integrated: `∫ u dv = uv - ∫ v du` (CLP-2,
  Theorem 1.7.2). For a definite integral, `uv` is evaluated at both ends too.
- Choose `u` so that it becomes simpler when differentiated. Choose `dv` so that you can integrate
  it. A polynomial is the usual `u`, because each trade lowers its degree. So `∫ x²eˣ dx` takes
  two trades.
- A lone `ln x` is integrated by parts with `u = ln x` and `dv = dx`. Its derivative `1/x` is
  easier than the logarithm.
- For `∫ eˣ sin x dx`, two trades bring back the integral you started from. Treat that integral as
  an unknown, and solve the equation for it (CLP-2, Examples 1.7.10 and 1.7.11).
- The usual trap: in `∫ x·eˣ dx`, the choice `u = eˣ`, `dv = x dx` raises the power of `x`. It
  makes the new integral harder.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes
answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start with CLP-2's Example 1.7.1. It integrates `x·eˣ` with `u = x` and `dv = eˣ dx`.
*Predict* the antiderivative before you open the block. The check differentiates the answer back.
`expand` collects the terms that the product rule spreads out:

```scala mdoc:passthrough
lesson.show("integral(x*exp(x), x)", "expand derive(x*exp(x) - exp(x), x)")
```

Leonardo's answers leave out the constant of integration, so add the `+ C` yourself. Example 1.7.6
needs two trades for `∫ x²eˣ dx`, and Leonardo's answer keeps the bracket of the second one. How do
we check it? Differentiate the answer itself, as in [CA 04A](../04a/). Why not
`derive(integral(f, x), x)`? By the fundamental theorem it hands `f` straight back, without
differentiating anything. `consolidate` freezes the answer into a name, and then the derivative is
a real check:

```scala mdoc:passthrough
lesson.show("integral(x^2*exp(x), x)", "F := consolidate(integral(x^2*exp(x), x))",
            "expand derive(F, x)")
```

Two more cases follow. Example 1.7.8 integrates `ln x` with `dv = dx`. Examples 1.7.10 and 1.7.11
solve for `∫ eˣ sin x dx` after two trades. *Predict* both answers. The second is the book's
`½eˣ(sin x - cos x)`:

```scala mdoc:passthrough
lesson.show("integral(ln(x), x)", "integral(exp(x)*sin(x), x)",
            "expand derive(1/2*exp(x)*(sin(x) - cos(x)), x)")
```

What about a definite integral? Evaluate the antiderivative at both ends, as in
[CA 04B](../04b/). A definition with a parameter list, `G(x) := …`, is read at a point by `G(1)`.
*Predict* `∫₀¹ x·eˣ dx`:

```scala mdoc:passthrough
lesson.show("G(x) := x*exp(x) - exp(x)", "G(1)", "G(0)", "integral(x*exp(x), x, 0, 1)")
```

The exact value is `0 - (-1) = 1`. `integral` with limits gives the same `1`, because it too
evaluates the antiderivative at both ends.

**Your turn.**

1. *By hand, then check.* Compute `∫ x³eˣ dx`. How many trades does it take? (CLP-2, section
   1.7, exercise 10.)
2. *With the tool.* Compute `∫ e^(2x)·sin(3x) dx` with Leonardo, and check the answer by
   differentiating it. The link below opens the REPL with the integrand defined as `f`.
3. *Explain why.* In `∫ x·eˣ dx`, what integral does the trade `u = eˣ`, `dv = x dx` leave you
   with, and why is it a bad trade?

```scala mdoc:passthrough
lesson.prepare("f := exp(2*x)*sin(3*x)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The answer is `∫ x³eˣ dx = x³eˣ - 3x²eˣ + 6x·eˣ - 6eˣ + C`, after three trades. Each
trade takes `u` = the current power of `x` and `dv = eˣ dx`, and it lowers the power by one.
Leonardo's answer shows the three nested brackets. The derivative of the expanded form gives the
integrand back:

```scala mdoc:passthrough
lesson.show("integral(x^3*exp(x), x)",
            "expand derive(x^3*exp(x) - 3*x^2*exp(x) + 6*x*exp(x) - 6*exp(x), x)")
```

**2.** The answer is `∫ e^(2x)·sin(3x) dx = e^(2x)(2 sin(3x) - 3 cos(3x))/13 + C`. By hand it
takes the two trades of Example 1.7.11 and a solve for the unknown integral. Leonardo answers at
once. The check differentiates the answer as printed, not `integral(f, x)`:

```scala mdoc:passthrough
lesson.show("integral(f, x)", "expand derive(exp(2*x)*(2*sin(3*x) - 3*cos(3*x))/13, x)")
```

**3.** It leaves `∫ (x²/2)·eˣ dx`. With `u = eˣ` and `dv = x dx`, we get `v = x²/2` and
`du = eˣ dx`. So the trade gives `(x²/2)eˣ - ∫ (x²/2)eˣ dx`. The power of `x` went up from 1 to
2. The new integral is harder than the old one, and every further trade of the same kind makes it
worse. Differentiating `x` is what makes the polynomial disappear, so `x` must be `u`.

</details>

## Trigonometric integrals

**Read:** CLP-2, [section 1.8](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigint.html),
subsections 1.8.1 and 1.8.2. Study them before going on.

**Key idea.**

- `∫ sinᵐx cosⁿx dx` *with an odd power:* set one factor of the odd function aside for `du`. Turn
  the rest into the other function with `sin²x + cos²x = 1`, and substitute. An odd power of
  cosine takes `u = sin x`. An odd power of sine takes `u = cos x`.
- *Both powers even:* lower them with `cos²x = (1 + cos 2x)/2` and `sin²x = (1 - cos 2x)/2`.
- `∫ tanᵐx secⁿx dx`: with an even power of secant, set `sec²x` aside and take `u = tan x`. With
  an odd power of tangent and at least one secant, set `sec x tan x` aside and take `u = sec x`.
  The identity `tan²x = sec²x - 1` does the converting.
- Different methods can give answers that look unrelated, and both can still be right. Two
  antiderivatives of the same function differ by a constant.
- Leonardo often takes another route. It may use a reduction formula, or the substitution
  `t = tan(x/2)` of CLP-2's optional subsection 1.8.3, which gives long answers. `simplify` applies
  `sin²x + cos²x = 1`, but it cannot rewrite one form into the other. So compare Leonardo's answer
  with the book's at a point, not by sight.

**Worked example.** Let's take CLP-2's Example 1.8.6, which integrates `sin²x cos³x`. The power
of cosine is odd. So one `cos x` goes aside, `cos²x` becomes `1 - sin²x`, and `u = sin x` gives
`sin³x/3 - sin⁵x/5`. Here Leonardo goes through `t = tan(x/2)`, and its answer fills several
lines. So the block names it `C` without printing it. Do `C` and the book's answer `D` agree at
`x = 1/2`? *Predict* it:

```scala mdoc:passthrough
lesson.show("C := integral(sin(x)^2*cos(x)^3, x)", "D := 1/3*sin(x)^3 - 1/5*sin(x)^5",
            "x := 1/2", "C == D", "unset x", "expand derive(D, x)")
```

They agree to the working precision, which is what `==` reports
([R5](https://lycogrypho.github.io/Leonardo/lessons/r5.html)). The derivative of `D` comes back
as `sin²x cos x - sin⁴x cos x`. That is `sin²x cos x (1 - sin²x) = sin²x cos³x`. The last step
is the identity, and it is yours to make. Type `C` to see Leonardo's own answer.

What if both powers are even? Examples 1.8.7 and 1.8.10 answer it. The book's
`x/2 + sin(2x)/4` is Leonardo's answer below, since `sin 2x = 2 sin x cos x`. *Predict*
`∫₀^π cos²x dx` from it:

```scala mdoc:passthrough
lesson.show("integral(cos(x)^2, x)", "integral(cos(x)^2, x, 0, pi)")
```

At `π` the answer is `π/2`, since `sin π = 0`. At `0` it is `0`. So the integral is `π/2`, and
Leonardo's `1.5708` is that value in decimals.

Now tangent and secant. Example 1.8.14 finds `∫ sec⁴x dx = tan x + tan³x/3`. Leonardo answers
with a `sec²x` left in, and `sec²x = 1 + tan²x` turns it into the book's form. Examples 1.8.13
and 1.8.15 integrate `tan³x sec⁴x` in two ways. They get `A` and `B` below, which look unrelated.
*Predict* `A - B`:

```scala mdoc:passthrough
lesson.show("integral(sec(x)^4, x)",
            "A(x) := 1/6*sec(x)^6 - 1/4*sec(x)^4", "B(x) := 1/4*tan(x)^4 + 1/6*tan(x)^6",
            "A(0) - B(0)", "A(1) - B(1)")
```

The difference is `-1/12` at `0`. At `1` it is `-0.08333`, the same number in decimals. In fact
it is the same at every point. **`A` and `B` are antiderivatives of the same function, so they
differ by a constant.**

**Your turn.**

1. *By hand, then check.* Compute `∫ cos³x dx`, and compare your answer with Leonardo's.
   (CLP-2, section 1.8, exercise 4.)
2. *With the tool.* Compute `∫₀^(π/3) sin⁴x dx` exactly, and check it against Leonardo's
   definite integral.
   (CLP-2, section 1.8, exercise 8.)
3. *Explain why.* For `∫ sin³x cos x dx`, Leonardo answers `sin⁴x/4`, while the substitution
   `u = cos x` gives `-cos²x/2 + cos⁴x/4`. Which one is right? (APEX, Example 6.3.1.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The answer is `∫ cos³x dx = sin x - sin³x/3 + C`. The power is odd, so one `cos x` goes
aside. Then `cos²x = 1 - sin²x`, and `u = sin x` gives `∫ (1 - u²) du`. Leonardo's answer has a
`cos²x` left in, and it agrees with yours at a point. The derivative of yours is
`cos x (1 - sin²x)`:

```scala mdoc:passthrough
lesson.show("integral(cos(x)^3, x)", "K := integral(cos(x)^3, x)", "S := sin(x) - 1/3*sin(x)^3",
            "x := 1/2", "K == S", "unset x", "expand derive(S, x)")
```

**2.** The value is `∫₀^(π/3) sin⁴x dx = π/8 - 9√3/64 ≈ 0.14913`. Leonardo's antiderivative is a
reduction formula, `-sin³x cos x/4 + (3/4)(-sin x cos x/2 + x/2)`. At `π/3` we have `sin = √3/2`
and `cos = 1/2`, so it is `-3√3/64 - 3√3/32 + π/8`. At `0` it is `0`. The exact value and
Leonardo's definite integral agree:

```scala mdoc:passthrough
lesson.show("integral(sin(x)^4, x)", "integral(sin(x)^4, x, 0, pi/3)",
            "pi/8 - 9*3^(1/2)/64 == integral(sin(x)^4, x, 0, pi/3)")
```

**3.** Both are right. The two answers differ by the constant `1/4`. To see it, write
`sin⁴x = (1 - cos²x)² = 1 - 2cos²x + cos⁴x`. So `sin⁴x/4 = 1/4 - cos²x/2 + cos⁴x/4`. Their
difference is `1/4` at any point:

```scala mdoc:passthrough
lesson.show("integral(sin(x)^3*cos(x), x)", "R(x) := -cos(x)^2/2 + cos(x)^4/4",
            "sin(0)^4/4 - R(0)", "sin(1)^4/4 - R(1)")
```

</details>

## Where the habit fails

The habit is this: once you have an antiderivative, evaluate it at both ends. Does that always
work? CLP-2's Example 1.8.11 finds `∫ tan x dx = log|sec x| = -log|cos x|`, with an absolute
value. Leonardo answers `-ln(cos(x))`, without it, in the same way as it answers `ln(x)` for `∫ dx/x`. Where
`cos x < 0`, its logarithm is complex:

```scala mdoc:passthrough
lesson.show("integral(tan(x), x)", "T(x) := -ln(cos(x))", "T(2)", "T(3)", "T(3) - T(2)",
            "-ln(abs(cos(3))) + ln(abs(cos(2)))", "integral(tan(x), x, 2, 3)")
```

On `[2, 3]` the cosine stays negative. The two imaginary parts `-πi` cancel in the difference. The
book's form with the absolute value agrees with the definite integral. Now try `[1, 2]`:

```scala mdoc:passthrough
lesson.show("integral(tan(x), x, 1, 2)")
```

Leonardo declines, and it is right to. `tan x` has a vertical asymptote at `π/2 ≈ 1.571`, inside
`[1, 2]`. So this is an improper integral, and it diverges ([CA 06C](../06c/)). The antiderivative
at the ends would still give a number, a complex one, but that number would mean nothing. **Before
you evaluate at the ends, check that the integrand is continuous on the whole interval.**

## Recall

Close this page and write down, without looking:

1. the formula for integration by parts, and how to choose `u`;
2. what to do with `∫ sinᵐx cosⁿx dx` when a power is odd, and when both are even;
3. how to check an antiderivative in Leonardo, and why `derive(integral(f, x), x)` does not count.

<details markdown="1">
<summary>Compare with</summary>

1. The formula is `∫ u dv = uv - ∫ v du`. Choose `u` so that it gets simpler when differentiated,
   such as a polynomial or `ln x`. Choose `dv` so that you can integrate it. A good trade leaves an
   easier integral.
2. With an odd power, set one factor of that function aside for `du`. Convert the rest with
   `sin²x + cos²x = 1`, and substitute. With both powers even, lower them with the double-angle
   formulas.
3. Differentiate the answer itself, typed out or frozen with `consolidate`, and tidy it with
   `expand`. Where an identity is still needed, compare the two sides at a point with `==`.
   `derive(integral(f, x), x)` returns `f` by the fundamental theorem, without differentiating.

</details>

## Mixed practice

1. Compute `∫ x·e^(-x) dx`.
2. Compute `∫ 2x·e^(x² + 1) dx`. By parts, or by something simpler? (CLP-2, section 1.7,
   exercise 16.)
3. Compute `∫ tan²x dx`.
4. Compute `∫ sin³x dx`.
5. Compute `∫₁² x² ln x dx` exactly. (APEX, Example 6.2.16.)

Work them on paper first, then in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The answer is `-x·e^(-x) - e^(-x) + C`. Integrate by parts with `u = x` and
`dv = e^(-x) dx`, so `v = -e^(-x)`:

```scala mdoc:passthrough
lesson.show("integral(x*exp(-x), x)", "expand derive(-x*exp(-x) - exp(-x), x)")
```

**2.** The answer is `e^(x² + 1) + C`, by the substitution `u = x² + 1` of [CA 04B](../04b/).
Here `2x dx` is exactly `du`. Not every product needs parts.

```scala mdoc:passthrough
lesson.show("integral(2*x*exp(x^2 + 1), x)")
```

**3.** The answer is `tan x - x + C`. The reason is that `tan²x = sec²x - 1`, and `sec²x` is the
derivative of `tan x`.

```scala mdoc:passthrough
lesson.show("integral(tan(x)^2, x)")
```

**4.** The answer is `-cos x + cos³x/3 + C`. The power of sine is odd, so one `sin x` goes aside.
Then `sin²x = 1 - cos²x`, and `u = cos x`. Leonardo's form has a `sin²x` left in, and it agrees
with yours at a point:

```scala mdoc:passthrough
lesson.show("integral(sin(x)^3, x)", "V := integral(sin(x)^3, x)", "x := 1/2",
            "V == -cos(x) + cos(x)^3/3", "unset x")
```

**5.** The value is `(8/3) ln 2 - 7/9 ≈ 1.07061`. Integrate by parts with `u = ln x` and
`dv = x² dx`. The antiderivative is `x³ ln x/3 - x³/9`. At `2` it is `(8/3) ln 2 - 8/9`, and at
`1` it is `-1/9`. Leonardo's definite integral agrees:

```scala mdoc:passthrough
lesson.show("integral(x^2*ln(x), x)", "8/3*ln(2) - 7/9", "integral(x^2*ln(x), x, 1, 2)")
```

</details>

## More practice

Try CLP-2's exercises in
[subsection 1.7.2](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_intbyparts.html) (stage 2,
exercises 6 to 17) and
[subsection 1.8.4](https://personal.math.ubc.ca/~CLP/CLP2/clp_2_ic/sec_trigint.html) (stage 2,
exercises 4 to 22). Then try APEX's exercises at the end of
[6.2](https://opentext.uleth.ca/apex-calculus/sec_IBP.html) and
[6.3](https://opentext.uleth.ca/apex-calculus/sec_trigint.html).

## Next

[CA 06B](../06b/) integrates square roots of quadratics by a trigonometric substitution. That
substitution leads to the trigonometric integrals of this lesson. CA 06B also integrates rational
functions by partial fractions.

## Sources and licence

This lesson adapts Feldman, Rechnitzer and Yeager, *CLP-2 Integral Calculus* (University of
British Columbia, CC BY-NC-SA 4.0,
[personal.math.ubc.ca/~CLP](https://personal.math.ubc.ca/~CLP/)), and is shared under the same
licence. The worked examples and some exercises take their integrals from CLP-2: Examples 1.7.1,
1.7.6, 1.7.8, 1.7.10, 1.7.11, 1.8.6, 1.8.7, 1.8.10, 1.8.11, 1.8.13, 1.8.14 and 1.8.15, exercises
10 and 16 of section 1.7, and exercises 4 and 8 of section 1.8. Two exercises take their
integrals from Hartman et al., *APEX Calculus* (CC BY-NC 4.0,
[opentext.uleth.ca/apex-calculus](https://opentext.uleth.ca/apex-calculus/)), Examples 6.2.16 and
6.3.1. **Changes:** the integrals are computed and checked with Leonardo; Example 1.7.1 is also
evaluated on `[0, 1]`; Leonardo's answers are compared with the book's at a point; Example
1.8.11 is evaluated on two intervals; and the prose is this course's own. No passage of either
book is reproduced. The warm-up, the exercise on `e^(2x)·sin(3x)` and mixed practice 1, 3 and 4
are the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font License
1.1).

*Checked against Leonardo 3.9.0.*
