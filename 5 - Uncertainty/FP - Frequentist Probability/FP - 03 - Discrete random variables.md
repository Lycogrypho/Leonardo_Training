---
title: "FP 03 - Discrete random variables"
permalink: /fp/03/
nav_order: 4
parent: "FP - Frequentist Probability"
grand_parent: "Uncertainty"
---

# FP 03 - Discrete random variables

**Goal:** after this lesson you can write down the distribution of a random variable that takes
finitely many values, find probabilities from it, and compute its expected value, variance and
standard deviation as finite sums.

**Before you start**

- **Prerequisites:** [FP 02A](../02a/) for conditional probability and contingency tables as
  matrices, [FP 02B](../02b/) for the law of total probability, and [FP 01](../01/) for the probability rules and counting. You also need the `Σ`
  notation for a finite sum. If it is new to you, [CA 07A](../../ca/07a/) introduces it together
  with `sum`.
- **Study first:** Siegrist, *Probability, Mathematical Statistics, and Stochastic Processes*:
  - [section 2.2, Discrete Distributions](https://www.randomservices.org/random/dist/Discrete.html):
    read "Definitions and Basic Properties", then "Simple Discrete Distributions" and "Coins and
    Dice" in the examples. Skip the "Details" proofs, and the parts on the hypergeometric,
    Bernoulli and Poisson models: FP 04 and FP 05 cover them.
  - [section 3.1, Definitions and Basic Properties](https://www.randomservices.org/random/expect/Properties.html):
    read "Definitions", "Interpretation", the "Change of Variables Theorem" and "Linearity" for
    the discrete case, and the "Dice" examples. Skip the proofs, "Extensions" and every
    continuous distribution.
  - [section 3.3, Variance](https://www.randomservices.org/random/expect/Variance.html): read
    "Definitions and Interpretations", "Properties" up to the linear transformation, then
    "Indicator Variables" and "Dice". Skip the opening paragraph on probability spaces,
    Chebyshev's inequality, the standard score and every continuous distribution.
- **Alternatives:** Lane's *Online Statistics Education* has no section on this topic. Illowsky
  and Dean, OpenStax *Introductory Statistics 2e*, chapter 4, is a gentler further reading.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded) to
add up the terms of a distribution, and
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms) to
list them; a definition with a parameter,
[`f(s) := ...`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment), for a density
given by a formula; and
[`transpose`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations) with
[`at`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indexing-decomposition-results), met
in [FP 02A](../02a/), for a density written as a row.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. A survey of 100 commuters gives the table `T = [[15, 25], [5, 55]]`. The rows are "takes the
   bus" and "does not", and the columns are "late" and "on time". What is the probability that a
   commuter is late, given that they take the bus? ([FP 02A](../02a/))
2. In the same table, are "late" and "takes the bus" independent? ([FP 02A](../02a/))
3. A factory's two lines make 60% and 40% of its bolts, and 1% and 5% of their bolts are faulty.
   A bolt is faulty. What is the probability that line 2 made it? ([FP 02B](../02b/))
4. You roll a fair die four times. What is the probability of at least one six?
   ([FP 01](../01/))

<details markdown="1">
<summary>Answers</summary>

1. The probability is `3/8`. The bus row holds 40 commuters, and 15 of them are late, so
   `P(late | bus) = 15/40`. In Leonardo that is `at(T, 1, 1)/40`.
2. No. Overall, 20 of the 100 commuters are late, so `P(late) = 1/5`. Taking the bus changes that
   to `3/8`. The column totals come from `[[1, 1]] * T`, which gives `[[20, 80]]`.
3. The probability is `10/13`. By the law of total probability,
   `P(faulty) = 3/5·1/100 + 2/5·1/20 = 13/500`. Bayes' theorem divides line 2's term,
   `2/5·1/20 = 1/50`, by that total.
4. The probability is `1 - (5/6)^4 = 671/1296`, by the complement rule.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What do you expect to score when you roll a die? No single roll answers that. A roll gives 1, 2,
... or 6, and you cannot say which. What you can say is how often each score turns up in the long
run. A number that depends on the outcome of an experiment is a *random variable*. The list of its
values, each with its probability, is its *distribution*. This lesson works with random variables
that take finitely many values: a score, a count, a win or a loss.

Two numbers summarise a distribution. The *expected value* says where its centre is. The
*variance* says how far the values spread around that centre. Both are finite sums here, so
Leonardo computes them exactly.

Think of a plank on a pivot. Put a weight at each value the variable can take, as heavy as the
probability of that value. The expected value is the point where the plank balances. It need not
be under any weight: a fair die balances at `7/2`, a score no face shows.

Now move some weight from the middle out to the ends. The plank can still balance at the same point, but its weight now sits
further from the pivot. That distance is what the variance measures. The weights are the
probabilities, the pivot is the expected value, and how far the weight sits from the pivot is the
variance.

![Two panels. Left: a plank lies on a triangular pivot, with six equal blocks on it, numbered 1 to 6. The pivot sits between blocks 3 and 4, marked 7/2. A stick figure points at the plank and says: a fair die, equal weights; it balances at 7/2, where no face lands. Right: the same plank with tall blocks at 1 and 6 and short ones in the middle, balancing at the same point. The figure says: an ace-six flat die; same balance point, but the weight sits further out. The caption says that the mean is the balance point of the weights f(x), that both dice balance at 7/2, and that the variance measures how far out the weight sits: 35/12 for the fair die, 15/4 for the flat one.](FP%20-%2003%20-%20Comic.svg)

The lesson has two cycles. The first describes a distribution and reads probabilities from it.
The second computes the expected value, the variance and the standard deviation. Then "Where the
habit fails" shows that the expected value of a function is not the function of the expected
value.

## Distributions on a finite set

**Read:** Siegrist,
[section 2.2](https://www.randomservices.org/random/dist/Discrete.html), "Definitions and Basic
Properties", then "Simple Discrete Distributions" and "Coins and Dice". Study them before going
on.

**Key idea.**

- A *random variable* `X` gives a number for each outcome of an experiment. It is *discrete* when
  its values can be listed. In this lesson the list is finite.
- Its *probability density function* is `f(x) = P(X = x)`, one probability for each value.
  Siegrist uses this name for discrete variables too. Many books call it the *probability mass
  function*.
- Every density has `f(x) ≥ 0` for each value, and the values of `f` add up to 1.
- The probability of a set of values is the sum of `f` over that set:
  `P(X ∈ A) = Σ f(x)` for `x` in `A`.
- A function `g ≥ 0` with a positive sum becomes a density once you divide it by that sum. This
  step is called *normalising* `g`.
- **The usual trap: the values of `f` must add up to 1 *and* each must be at least 0.** One check
  without the other is not enough.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes
answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

You roll two fair dice, and `S` is their sum. Siegrist's "Coins and Dice" asks for its density.
The 36 outcomes are equally likely. The sum 7 comes from 6 of them, and each step away from 7
loses one outcome. So `f(s) = (6 - |s - 7|)/36` for `s` from 2 to 12. *Predict* `f(2)`, `f(7)` and
the probability that the sum is at least 10. Then let's check. `f(s) :=` defines the density as a
function of `s` ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). `tabulate` lists
its eleven values, and `sum` adds them up:

```scala mdoc:passthrough
lesson.show("f(s) := (6 - abs(s - 7))/36", "tabulate(f(s), s, 2, 12)", "sum(f(s), s, 2, 12)",
            "sum(f(s), s, 10, 12)")
```

Why does `f(3)` print as `1/18` and not `2/36`? Leonardo reduces every fraction. The values are
positive and add up to 1, so `f` is a density. The sum is at least 10 with probability `1/6`: that is 3, 2 and 1
outcomes out of 36.

Now a density given only up to a constant. Siegrist's first exercise in "Simple Discrete
Distributions" takes `g(n) = n(10 - n)` for `n` from 1 to 9. *Predict* the mode, the value with
the largest probability. To make `g` a density, we divide it by its sum. Then we read
`P(3 ≤ N ≤ 6)` as a sum over 3, 4, 5 and 6:

```scala mdoc:passthrough
lesson.show("sum(n*(10 - n), n, 1, 9)", "tabulate(n*(10 - n)/165, n, 1, 9)",
            "sum(n*(10 - n)/165, n, 3, 6)")
```

The sum of `g` is 165, so `f(n) = n(10 - n)/165`. The largest value, `5/33`, sits at `n = 5`, the
mode. **A probability of several values is the sum of their densities:** here
`P(3 ≤ N ≤ 6) = 94/165`, as in Siegrist.

**Your turn.**

1. *By hand, then check.* You roll two fair dice, and `M` is the larger score. Find its density.
   Then find `P(M ≥ 5)`. (Siegrist 2.2, "Coins and Dice".)
2. *With the tool.* Normalise `g(n) = n²(10 - n)` for `n` from 1 to 10. Find the mode and
   `P(3 ≤ N ≤ 6)`. (Siegrist 2.2, the second exercise of "Simple Discrete Distributions".)
3. *Explain why.* A friend proposes `f(x) = (x - 2)/5` for `x` from 1 to 5 as a density, because
   its values add up to 1. Is it one?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The density is `f(m) = (2m - 1)/36` for `m` from 1 to 6, and `P(M ≥ 5) = 5/9`. The larger
score is at most `m` in `m²` of the 36 outcomes, when both dice are at most `m`. It is at most
`m - 1` in `(m - 1)²` of them. So it equals `m` in `m² - (m - 1)² = 2m - 1` outcomes. Then
`P(M ≥ 5) = (9 + 11)/36`:

```scala mdoc:passthrough
lesson.show("tabulate((2*m - 1)/36, m, 1, 6)", "sum((2*m - 1)/36, m, 1, 6)",
            "sum((2*m - 1)/36, m, 5, 6)")
```

**2.** The density is `f(n) = n²(10 - n)/825`, the mode is 7, and `P(3 ≤ N ≤ 6) = 428/825`. The
sum of `g` is 825. The largest entry of the row is `49/275`, the seventh. The last entry is 0,
because `g(10) = 0`:

```scala mdoc:passthrough
lesson.show("sum(n^2*(10 - n), n, 1, 10)", "tabulate(n^2*(10 - n)/825, n, 1, 10)",
            "sum(n^2*(10 - n)/825, n, 3, 6)")
```

**3.** No. Its values do add up to 1, but `f(1) = -1/5` is negative, and no probability is
negative. Both conditions are needed:

```scala mdoc:passthrough
lesson.show("tabulate((x - 2)/5, x, 1, 5)", "sum((x - 2)/5, x, 1, 5)")
```

</details>

## Expected value and variance

**Read:** Siegrist,
[section 3.1](https://www.randomservices.org/random/expect/Properties.html), "Definitions",
"Interpretation", the "Change of Variables Theorem" and the "Dice" examples; then
[section 3.3](https://www.randomservices.org/random/expect/Variance.html), "Definitions and
Interpretations", "Properties" up to the linear transformation, and "Dice". Study them before
going on.

**Key idea.**

- The *expected value*, or *mean*, of `X` is `E(X) = Σ x·f(x)`, summed over the values of `X`. It
  is the balance point of the distribution, and the long-run average of many observations.
- To find the expected value of `r(X)`, weight `r(x)` by `f(x)`: `E(r(X)) = Σ r(x)·f(x)`. Siegrist
  calls this the change of variables theorem.
- The *variance* is the expected squared distance from the mean, `var(X) = E((X - μ)²)`, where
  `μ = E(X)`. The *standard deviation* is its square root, `sd(X) = √var(X)`, in the units of `X`.
- A shortcut gives the same number: `var(X) = E(X²) - μ²`.
- Shifting `X` by `b` does not change the variance. Scaling `X` by `a` multiplies the variance by
  `a²`: `var(aX + b) = a²·var(X)`.
- The usual trap: the mean need not be a value that `X` can take.

**Worked example.** Let's take a fair die. Its values form the row `V` and its density the row `F`.
The mean `Σ x·f(x)` multiplies each value by its probability and adds. That is the row `V` times
the column `F` turned upright, `V * transpose(F)`. `sum` writes the same thing out term by term.
Here the value on face `k` is `k` itself, so `k` stands for both the face and its value. *Predict*
the mean:

```scala mdoc:passthrough
lesson.show("V := [[1, 2, 3, 4, 5, 6]]", "F := [[1/6, 1/6, 1/6, 1/6, 1/6, 1/6]]",
            "V * transpose(F)", "sum(k*at(F, 1, k), k, 1, 6)")
```

Why is the first answer in double brackets? A row times a column is a 1 × 1 matrix, and Leonardo
prints it as one. The `sum` gives the plain number. Both say `7/2`, and no face of the die shows
3.5.

Now the spread. The variance weights each squared distance from `7/2` by its probability. The
shortcut `E(X²) - μ²` must agree. The standard deviation is the square root:

```scala mdoc:passthrough
lesson.show("sum((k - 7/2)^2*at(F, 1, k), k, 1, 6)", "sum(k^2*at(F, 1, k), k, 1, 6) - (7/2)^2",
            "√(35/12)")
```

The variance is `35/12`, by both routes. The standard deviation is `√105/6`, about 1.71. Leonardo
keeps the square root exact and writes it in its simplest form.

Now change the die. Siegrist's "Dice" examples use an *ace-six flat* die. Faces 1 and 6 each come
up with probability `1/4`, and the other four with `1/8` each. *Predict* its mean, and whether its
variance is larger or smaller than the fair die's:

```scala mdoc:passthrough
lesson.show("A := [[1/4, 1/8, 1/8, 1/8, 1/8, 1/4]]", "V * transpose(A)",
            "sum((k - 7/2)^2*at(A, 1, k), k, 1, 6)", "√(15/4)")
```

The mean is still `7/2`, because the density is symmetric about it. The variance grows from
`35/12` to `15/4`, and the standard deviation from about 1.71 to `√15/2`, about 1.94. **Two
distributions can share their mean and still differ in spread, and the variance tells them
apart.** In the comic, this is the second plank: the same pivot, with the weight moved out to the
ends.

**Your turn.**

1. *By hand, then check.* A game pays you `X` euros. You lose 1 with probability `6/10`, win 1
   with probability `3/10` and win 5 with probability `1/10`. Find `E(X)`, `var(X)` and `sd(X)`.
   The rows `W` and `Q` hold the values and their probabilities.
2. *With the tool.* A *two-five flat* die gives faces 2 and 5 probability `1/4` each, and the
   others `1/8`. A *three-four flat* die does the same with faces 3 and 4. Their densities are the
   rows `B` and `C`. Find the mean and the variance of each. Then order the four dice of this
   cycle from the least spread to the most. (Siegrist 3.3, "Dice".)
3. *Explain why.* Renumber a fair die 11 to 16. Then renumber it 2, 4, ..., 12. *Predict* the
   mean and the variance of each, without computing them. Then check.

The exercises open with `W`, `Q`, `B` and `C` loaded:

```scala mdoc:passthrough
lesson.prepare("W := [[-1, 1, 5]]", "Q := [[6/10, 3/10, 1/10]]",
               "B := [[1/8, 1/4, 1/8, 1/8, 1/4, 1/8]]", "C := [[1/8, 1/8, 1/4, 1/4, 1/8, 1/8]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The mean is `1/5`, the variance `84/25` and the standard deviation `2√21/5`, about 1.83.
By hand, `E(X) = -6/10 + 3/10 + 5/10 = 1/5`. The shortcut needs `E(X²) = 6/10 + 3/10 + 25/10`,
which is `17/5`. So `var(X) = 17/5 - 1/25 = 84/25`. Leonardo uses the definition and agrees:

```scala mdoc:passthrough
lesson.show("W * transpose(Q)", "sum((at(W, 1, k) - 1/5)^2*at(Q, 1, k), k, 1, 3)", "√(84/25)")
```

The game pays 20 cents a round on average. A single round, though, swings by almost two euros.

**2.** All four dice have mean `7/2`. The variances are `11/4` for the two-five die and `9/4` for
the three-four die. From the least spread to the most, the order is three-four `9/4`, two-five
`11/4`, fair `35/12` and ace-six `15/4`:

```scala mdoc:passthrough
lesson.show("V * transpose(B)", "V * transpose(C)", "sum((k - 7/2)^2*at(B, 1, k), k, 1, 6)",
            "sum((k - 7/2)^2*at(C, 1, k), k, 1, 6)")
```

The closer the extra weight sits to the centre, the smaller the variance.

**3.** The die numbered 11 to 16 has mean `27/2` and variance `35/12`. The die numbered 2 to 12
has mean 7 and variance `35/3`. Adding 10 moves every value and the mean together, so the
distances to the mean do not change. Doubling doubles every distance, and squaring a doubled
distance gives four times as much, so the variance becomes `4·35/12`:

```scala mdoc:passthrough
lesson.show("sum((k + 10)*at(F, 1, k), k, 1, 6)", "sum((k + 10 - 27/2)^2*at(F, 1, k), k, 1, 6)",
            "sum(2*k*at(F, 1, k), k, 1, 6)", "sum((2*k - 7)^2*at(F, 1, k), k, 1, 6)")
```

</details>

## Where the habit fails

The habit is to compute the mean first and then feed it to whatever formula comes next. To find
`E(1/X)`, it takes `1/E(X)`. To find `E(X²)`, it takes `E(X)²`. Is that safe? Siegrist's
"Additional Exercises" in section 3.1 give `N` the density `f(n) = n²(5 - n)/50` for `n` from 1
to 4. *Predict* whether `E(1/N)` equals `1/E(N)`:

```scala mdoc:passthrough
lesson.show("h(n) := n^2*(5 - n)/50", "tabulate(h(n), n, 1, 4)", "sum(n*h(n), n, 1, 4)",
            "sum(h(n)/n, n, 1, 4)", "1/sum(n*h(n), n, 1, 4)")
```

The mean is `E(N) = 73/25`. The expected value of `1/N` is `2/5`, but `1/E(N)` is `25/73`. They
differ. Now the squares:

```scala mdoc:passthrough
lesson.show("sum(n^2*h(n), n, 1, 4)", "sum(n*h(n), n, 1, 4)^2",
            "sum(n^2*h(n), n, 1, 4) - sum(n*h(n), n, 1, 4)^2")
```

`E(N²) = 47/5`, while `E(N)² = 5329/625`. **The expected value of a function is the weighted sum of the
function's values, not the function of the mean.** The two agree when the
function is a straight line, `aX + b`, and in general nowhere else. The gap between `E(N²)` and
`E(N)²` is no accident: it is the variance, `546/625`. A variance is never negative, so `E(X²)` is
never below `E(X)²`.

## Recall

Close this page and write down, without looking:

1. the two conditions a density must meet, and how to find the probability of a set of values;
2. the formulas for the expected value, the variance and the standard deviation, and the
   shortcut for the variance;
3. what happens to the mean and the variance when `X` is shifted or scaled, and what goes wrong
   with `E(1/X)`.

<details markdown="1">
<summary>Compare with</summary>

1. Each `f(x) ≥ 0`, and the values of `f` add up to 1. The probability of a set of values is the
   sum of `f` over the set.
2. `E(X) = Σ x·f(x)`, `var(X) = Σ (x - μ)²·f(x)` and `sd(X) = √var(X)`. The shortcut is
   `var(X) = E(X²) - μ²`. In Leonardo, a mean is a row of values times the column of
   probabilities, or a `sum`.
3. `E(aX + b) = a·E(X) + b` and `var(aX + b) = a²·var(X)`. For a function that is not a straight
   line, `E(r(X))` is `Σ r(x)·f(x)`, which in general differs from `r(E(X))`: `E(1/X)` is not
   `1/E(X)`.

</details>

## Mixed practice

1. A fair coin is tossed. On tails you roll a fair die, and on heads the ace-six flat die. Find the
   density of the score, its mean and its variance. Check that the density adds up to 1.
   (Siegrist 2.2, the coin-die experiment in "Coins and Dice".)
2. Find the expected value of the larger score `M` of two fair dice, from the density you found
   in the first cycle. (Siegrist 3.1, "Dice".)
3. From [FP 01](../01/): you draw two cards from a standard deck. Let `K` be the number of aces.
   Find its density by counting, and its mean.
4. A game costs 4 euros, and it pays the score of one die in euros. Find the expected net gain
   with the fair die and with the ace-six flat die. Which die would a cautious player choose, and
   why?

The exercises open with the dice of this lesson loaded, `V`, `F` and `A`:

```scala mdoc:passthrough
lesson.prepare("V := [[1, 2, 3, 4, 5, 6]]", "F := [[1/6, 1/6, 1/6, 1/6, 1/6, 1/6]]",
               "A := [[1/4, 1/8, 1/8, 1/8, 1/8, 1/4]]")
```

Where the numbers are small, work them on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** The density is `5/24` for faces 1 and 6 and `7/48` for each of the other four. The mean is
`7/2`, and the variance `10/3`. By the law of total probability from [FP 02B](../02b/), each face
has probability `(1/2)·(fair) + (1/2)·(flat)`, so the density is the average of the rows `F` and
`A`. Let's call it `Z`:

```scala mdoc:passthrough
lesson.show("Z := (F + A)/2", "V * transpose(Z)", "sum((k - 7/2)^2*at(Z, 1, k), k, 1, 6)")
```

The values add up to 1: `2·5/24 + 4·7/48 = 10/24 + 14/24`. Siegrist prints `7/24` for the middle
faces, and this check shows why it must be `7/48`. Both dice have mean `7/2`, so the variance of
the mixture is the average of `35/12` and `15/4`.

**2.** The expected larger score is `161/36`, about 4.47. It is `Σ m·(2m - 1)/36` for `m` from 1
to 6:

```scala mdoc:passthrough
lesson.show("sum(m*(2*m - 1)/36, m, 1, 6)")
```

**3.** The density is `188/221`, `32/221` and `1/221` for 0, 1 and 2 aces, and the mean is
`2/13`. There are `binom(52, 2)` hands. A hand with `k` aces takes `k` of the 4 aces and `2 - k`
of the 48 other cards:

```scala mdoc:passthrough
lesson.show("tabulate(binom(4, k)*binom(48, 2 - k)/binom(52, 2), k, 0, 2)",
            "sum(k*binom(4, k)*binom(48, 2 - k)/binom(52, 2), k, 0, 2)")
```

The mean is two cards times `1/13`, the chance that one card is an ace.

**4.** The expected net gain is `-1/2` euro a game with either die. The net gain is `X - 4`, so its
mean is `7/2 - 4`:

```scala mdoc:passthrough
lesson.show("sum((k - 4)*at(F, 1, k), k, 1, 6)", "sum((k - 4)*at(A, 1, k), k, 1, 6)")
```

A cautious player picks the fair die. The long-run loss is the same, but the fair die has the
smaller variance, `35/12` against `15/4`, so its results swing less from game to game.

</details>

## More practice

Try Siegrist's exercises on finite distributions in
[section 2.2](https://www.randomservices.org/random/dist/Discrete.html), "Simple Discrete
Distributions" and "Coins and Dice"; in
[section 3.1](https://www.randomservices.org/random/expect/Properties.html), "Dice" and
"Additional Exercises"; and in
[section 3.3](https://www.randomservices.org/random/expect/Variance.html), "Indicator Variables"
and "Dice". Each answer sits right below its exercise.

## Next

FP 04 meets the first named distributions. The number of successes in `n` independent trials has
a density built from `binom`, as in mixed practice 3, and its mean comes from the same finite sum
you used here.

## Sources and licence

This lesson adapts Kyle Siegrist, *Probability, Mathematical Statistics, and Stochastic
Processes* (University of Alabama in Huntsville,
[www.randomservices.org/random](https://www.randomservices.org/random/)), licensed under
[CC BY 2.0](https://creativecommons.org/licenses/by/2.0/). The worked examples and several
exercises follow Siegrist's: the sum and the maximum of two dice and the coin-die experiment
(section 2.2, "Coins and Dice"), the normalised densities of "Simple Discrete Distributions"
(section 2.2), the fair and flat dice (sections 3.1 and 3.3, "Dice"), and the density
`n²(5 - n)/50` (section 3.1, "Additional Exercises"). **Changes:** the computations are done
with Leonardo, and the prose is this course's own; no passage of the book is reproduced. The
warm-up, your-turn exercises 3 of the first cycle and 1 and 3 of the second, mixed practice 3
and 4, and all solutions are the course's own. The course's gentler reading, Online Statistics
Education: A Multimedia Course of Study (http://onlinestatbook.com/), public domain, has no
section on this topic. The comic is the course's own, set in Comic Neue (SIL Open Font License
1.1).

*Checked against Leonardo 3.9.0.*
