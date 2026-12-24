---
title: "FP 01 - Probability rules"
permalink: /fp/01/
nav_order: 1
parent: "FP - Frequentist Probability"
grand_parent: "Uncertainty"
---

# FP 01 - Probability rules

**Goal:** after this lesson you can find the probability of an event by counting equally likely
outcomes, combine events with the complement rule and the inclusion-exclusion rule, and count
arrangements and selections with `fact` and `binom`.

**Before you start**

- **Prerequisites:** none. You need neither another course nor any experience with Leonardo.
  The course [CA](../../ca/) is suggested for the later lessons, but this one needs only
  fractions.
- **Study first:** Kyle Siegrist, *Probability, Mathematical Statistics, and Stochastic
  Processes*, [section 1.3, Probability Measures](https://www.randomservices.org/random/prob/Probability.html),
  and [section 0.8, Combinatorial Structures](https://www.randomservices.org/random/foundations/Structures.html).
  Each cycle below says which parts to read and which to skip.
- **Alternatives:** David M. Lane, *Online Statistics Education*,
  [5.2 Basic Concepts](https://onlinestatbook.com/2/probability/basic.html) and
  [5.5 Permutations and Combinations](https://onlinestatbook.com/2/probability/permutations.html).
  Lane is gentler than Siegrist. If Siegrist's notation stops you, read Lane first.
- **New to these courses?** Read [How to study with these courses](../../how-to-study/). If you
  have never used Leonardo, start with its
  [five-minute start, R1](https://lycogrypho.github.io/Leonardo/lessons/r1.html). It opens the
  browser REPL where every computation on this page runs, and there is nothing to install.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:**
[`fact`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#special-functions) and
[`binom`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#numeric-sequences) for counting;
[`tabulate`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#tabulate--a-row-of-terms) for
a row of values and
[`sum`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#sum--product--the-terms-folded) for
a total; naming with [`:=`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment) and
[`unset`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

This is the course's first lesson, so the warm-up reaches back to what you already bring with you.
Answer on paper before you open the answers.

1. Write `12/36` in lowest terms. Then add `1/3 + 1/4`.
2. A café offers 3 sandwiches and 4 drinks. How many different lunches of one sandwich and one
   drink can you order?
3. A bag holds 3 red marbles and 5 blue ones. You take one without looking. What share of the
   marbles is red? What share is not red?

<details markdown="1">
<summary>Answers</summary>

1. `12/36 = 1/3`, dividing both by 12. The sum is `7/12`, because `1/3 = 4/12` and `1/4 = 3/12`.
2. There are `3 × 4 = 12` lunches. Each of the 3 sandwiches goes with each of the 4 drinks.
3. The red share is `3/8`, and the share that is not red is `5/8`. The two shares add up to 1,
   because every marble is either red or not red.

</details>

In this course you compute such fractions in Leonardo. To try them, open the
[browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What does it mean that a die shows a six "with probability `1/6`"? Throw it many times, and about
one throw in six shows a six. Probability is that long-run share. When every outcome is as likely
as every other, we do not need to throw anything: we count. The share of outcomes where an event
happens is its probability. So most of this lesson is careful counting. The rules tell you how to
count once, and only once.

Think of a party with 36 guests and a doorkeeper with a clipboard. Some guests wear a badge A,
some a badge B, and a few wear both. The doorkeeper counts 12 badges A and 5 badges B, and
concludes that 17 guests wear a badge. A friend points at the two guests who wear both: they were
counted twice. So only 15 guests wear a badge. The guests are the outcomes, each badge is an event,
and the share of guests with a badge is the probability of "A or B". This is the inclusion-exclusion
rule.

![Two panels. Left: a doorkeeper with a clipboard stands beside a sign that reads party: 36 guests, in front of five guests; each guest wears a badge A, a badge B, or both. The doorkeeper says: badge A, 12; badge B, 5; that makes 17 guests. Right: a friend points at two guests who wear both badges and says: these two wear both badges, you counted them twice. The doorkeeper answers: so 12 + 5 - 2 = 15 guests. The caption says to count each guest once, however many badges the guest wears; the guests are the 36 outcomes of two dice and each badge is an event; so P(A or B) = P(A) + P(B) - P(A and B) = 12/36 + 5/36 - 2/36 = 15/36.](FP%20-%2001%20-%20Comic.svg)

The lesson has two cycles. The first covers events and the rules that combine them. The second
covers counting: arrangements, where the order matters, and selections, where it does not. Then
"Where the habit fails" shows a coincidence that is far more likely than it feels.

## Events and the rules of probability

**Read:** Siegrist,
[section 1.3](https://www.randomservices.org/random/prob/Probability.html). In "Definitions and
Interpretations", read the definition of a probability measure and the law of large numbers. In
"Constructions", read "Discrete Distributions" up to the discrete uniform distribution. In "Rules
of Probability", read "Basic Rules" and "The Inclusion-Exclusion Rule" for two and three events.
Skip the proofs, the remarks on measure theory and "Continuous Distributions". Then look at the
exercises under "Dice" and "Coins". Study them before going on.

**Key idea.**

- An *event* is a set of outcomes. When the outcomes are finitely many and equally likely,
  `P(A)` is the number of outcomes in `A` divided by the number of all outcomes. Siegrist calls
  this the discrete uniform distribution.
- Every probability lies between 0 and 1, and the set of all outcomes has probability 1.
- The *complement rule*: `P(not A) = 1 - P(A)`. It is the shortcut for "at least one".
- The *inclusion-exclusion rule* for two events: `P(A or B) = P(A) + P(B) - P(A and B)`.
- The *difference rule*: `P(B and not A) = P(B) - P(A and B)`.
- Siegrist writes `A ∪ B` for "A or B", `A ∩ B` for "A and B", `Aᶜ` for "not A", and `B \ A` for
  "B and not A". "Or" always means at least one of the two, both included.
- **The usual trap: `P(A) + P(B)` counts the outcomes in both events twice.** Adding is right only
  when `A` and `B` cannot happen together.

**Worked example.** First, switch on the two settings that every page of this course starts
with. Exact arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes
answers with the fewest brackets ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's take Siegrist's first exercise under "Dice". You throw two fair dice. `A` is "the first die
shows less than 3", and `B` is "the sum is 6". The 36 outcomes are equally likely. The table gives
the sum for each of them, with the first die down the side and the second across the top:

| | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| **1** | 2 | 3 | 4 | 5 | **6** | 7 |
| **2** | 3 | 4 | 5 | **6** | 7 | 8 |
| **3** | 4 | 5 | **6** | 7 | 8 | 9 |
| **4** | 5 | **6** | 7 | 8 | 9 | 10 |
| **5** | **6** | 7 | 8 | 9 | 10 | 11 |
| **6** | 7 | 8 | 9 | 10 | 11 | 12 |

`A` is the first two rows, 12 outcomes. `B` is the five sixes in bold. Two of the sixes lie in the
first two rows, so `A and B` has 2 outcomes. *Predict* `P(A or B)` and `P(B and not A)`. Then we
name the three probabilities with `:=`
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)) and combine them:

```scala mdoc:passthrough
lesson.show("pA := 12/36", "pB := 5/36", "pAB := 2/36", "pA + pB - pAB", "pB - pAB",
            "unset pA", "unset pB", "unset pAB")
```

Notice that Leonardo reduces each fraction as you bind it: `12/36` becomes `1/3`. The answer
`5/12` is `15/36`, the 15 outcomes you can count in the table. The answer `1/12` is `3/36`: the
three sixes below the second row. At the end, `unset` takes the names away again.

Now the complement. Lane asks for the chance of at least one 1 in three throws of a die. "At least
one" covers many cases: one 1, two 1s, three 1s. Its complement is a single case, "no 1 at all".
Each throw misses the 1 with probability `5/6`, and the three throws do not affect each other.
*Predict* the answer before you open the block.

```scala mdoc:passthrough
lesson.show("(5/6)^3", "1 - (5/6)^3")
```

Three throws miss the 1 with probability `125/216`. So at least one 1 comes up with probability
`91/216`, a little less than one half.

**Your turn.**

1. *By hand, then check.* `P(A) = 1/3`, `P(B) = 1/4` and `P(A and B) = 1/10`. Find
   `P(A or B)`, `P(A and not B)` and `P(neither A nor B)`. (Siegrist 1.3, the first exercise under
   "Probability Rules".)
2. *With the tool.* You throw a die `k` times. Find the probability of at least one 6 for `k`
   from 1 to 6, in one row. From how many throws on is a 6 more likely than not?
3. *Explain why.* Why is `P(A or B)` never larger than `P(A) + P(B)`? When are the two equal?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The answers are `29/60`, `7/30` and `31/60`. Inclusion-exclusion gives
`1/3 + 1/4 - 1/10`. The difference rule gives `1/3 - 1/10`. "Neither" is the complement of
"A or B", so it is `1 - 29/60`.

```scala mdoc:passthrough
lesson.show("1/3 + 1/4 - 1/10", "1/3 - 1/10", "1 - (1/3 + 1/4 - 1/10)")
```

**2.** From four throws on. The probability of no 6 in `k` throws is `(5/6)^k`, so the complement
rule gives `1 - (5/6)^k`. `tabulate` writes the six values in a row:

```scala mdoc:passthrough
lesson.show("tabulate(1 - (5/6)^k, k, 1, 6)")
```

Three throws give `91/216`, below one half, since half of 216 is 108. Four throws give
`671/1296`, above one half, since half of 1296 is 648.

**3.** The rule subtracts `P(A and B)`, and a probability is never negative. So
`P(A or B) ≤ P(A) + P(B)`. The two are equal exactly when `P(A and B) = 0`. With finitely many
equally likely outcomes, that means `A` and `B` share no outcome: they cannot happen together. In
the dice example, `P(A) + P(B) = 17/36`, while `P(A or B) = 15/36`. The gap is the two shared
outcomes.

</details>

## Counting arrangements and selections

**Read:** Siegrist,
[section 0.8](https://www.randomservices.org/random/foundations/Structures.html). Read
"Permutations" and "Combinations", the first properties under "Properties of Binomial
Coefficients" (symmetry and Pascal's rule), and the table that closes "Samples". Skip the
generalised permutations and binomial coefficients for real `n`, the identities after Pascal's
rule, and "Multinomial Coefficients". Then look at the exercises under "Arrangements",
"Committees" and "Cards". Study them before going on.

**Key idea.**

- The *multiplication principle*: a choice made in two steps, with `m` ways for the first and
  `n` ways for the second, can be made in `m·n` ways. The café of the warm-up is an example.
- An ordered choice of `k` objects out of `n`, without repeats, is a *permutation*. There are
  `n(n - 1)···(n - k + 1)` of them, which is `fact(n)/fact(n - k)`. Siegrist writes `n⁽ᵏ⁾`.
- An unordered choice of `k` objects out of `n` is a *combination*. There are
  `binom(n, k) = fact(n)/(fact(k)·fact(n - k))` of them. Siegrist writes `C(n, k)`, or `n` over
  `k` in brackets.
- Each combination can be put in order in `fact(k)` ways. That is why the combinations are the
  permutations divided by `fact(k)`.
- For a probability, count the favourable outcomes and all the outcomes in the same way: both
  ordered, or both unordered.
- **The usual trap: before you count, ask whether the order matters.** Lane's candies show the
  difference.

**Worked example.** Lane picks two of four candies, one red, one yellow, one green and one brown.
If the order of picking matters, how many ways are there? And if it does not? *Predict* both.

```scala mdoc:passthrough
lesson.show("fact(4)/fact(2)", "binom(4, 2)")
```

There are 12 ordered picks and 6 unordered ones. Each pair, such as red and green, appears twice
among the ordered picks: red first, or green first.

Siegrist's first exercise under "Arrangements" is a race with 10 horses. How many ways are there
to fill the first three places? Now drop the order: how many sets of three horses can take the
first three places? *Predict* both, and how they are related.

```scala mdoc:passthrough
lesson.show("fact(10)/fact(7)", "binom(10, 3)", "fact(3)")
```

There are 720 ways to fill the places, `10 · 9 · 8`. There are 120 sets of three horses. Each set
finishes in `fact(3) = 6` orders, and `120 · 6 = 720`.

Now a probability. Siegrist's first exercise under "Committees" takes a club of 20 members, 12
women and 8 men, and forms a committee of 6. Suppose the committee is chosen at random, so every
set of 6 members is equally likely. What is the chance that it has 4 women and 2 men? The
favourable committees are a choice of 4 women out of 12 and, for each of them, a choice of 2 men
out of 8. *Predict* whether the chance is more or less than one half.

```scala mdoc:passthrough
lesson.show("binom(20, 6)", "binom(12, 4)*binom(8, 2)", "binom(12, 4)*binom(8, 2)/binom(20, 6)")
```

There are 38760 committees, and 13860 of them have 4 women and 2 men. The probability is
`231/646`, a little more than a third. Both counts are unordered, so they match.

**Your turn.**

1. *By hand, then check.* You toss a fair coin 10 times. What is the probability of exactly 4
   heads? (Siegrist 0.8, the third exercise under "Dice and Coins", counts the sequences.)
2. *With the tool.* In the same 10 tosses, what is the probability of at least 8 heads? Use `sum`,
   which adds a term for each value of `k`: `sum(term, k, from, to)`.
3. *Explain why.* `binom(20, 6)` and `binom(20, 14)` are equal. Explain why without computing
   either of them.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The probability is `105/512`. The 10 tosses have `2^10 = 1024` equally likely sequences. A
sequence with exactly 4 heads is fixed by the places of its 4 heads. So there are `binom(10, 4)`
of them, which is 210. Then `210/1024 = 105/512`.

```scala mdoc:passthrough
lesson.show("binom(10, 4)/2^10")
```

**2.** The probability is `7/128`. At least 8 heads means 8, 9 or 10 heads. These three events
cannot happen together, so their counts add: `binom(10, 8) + binom(10, 9) + binom(10, 10)`, which
is 56.

```scala mdoc:passthrough
lesson.show("sum(binom(10, k), k, 8, 10)", "sum(binom(10, k), k, 8, 10)/2^10")
```

**3.** Choosing the 6 members who sit on the committee is the same as choosing the 14 who do not.
Each choice of 6 leaves exactly one set of 14 behind, and each set of 14 leaves one set of 6. So
the two counts match. This is Siegrist's symmetry property, `C(n, k) = C(n, n - k)`.

```scala mdoc:passthrough
lesson.show("binom(20, 6)", "binom(20, 14)")
```

</details>

## Where the habit fails

How many people must be in a room before two of them are likely to share a birth month? There are
12 months, so the habit says: about half of 12, or more. Let's check, under Siegrist's model for
his "Birthdays" exercises: every month is equally likely, and the people are unrelated.

The complement is easier, as in the first cycle. For `k` people to have `k` different months, the
first can have any of 12 months, the second any of the other 11, and so on. That gives
`fact(12)/fact(12 - k)` ordered choices out of `12^k`. *Predict* the probability of a shared
month for 2 to 6 people.

```scala mdoc:passthrough
lesson.show("tabulate(1 - fact(12)/(fact(12 - k)*12^k), k, 2, 6)", "binom(5, 2)")
```

**With only five people, a shared birth month is more likely than not: `89/144` is above one
half.** Four people already give `41/96`, close to one half. Why does the habit fail? It thinks of
one person's month against the others. But a match can happen in any pair, and five people form
`binom(5, 2) = 10` pairs. The same happens with birthdays. Lane's "Birthday Problem" finds a shared
birthday more likely than not among 25 people, far fewer than 365.

## Recall

Close this page and write down, without looking:

1. how to find a probability by counting, and what the counting needs;
2. the complement rule and the inclusion-exclusion rule, and when you may add probabilities;
3. when you count with `fact(n)/fact(n - k)`, and when with `binom(n, k)`.

<details markdown="1">
<summary>Compare with</summary>

1. When the outcomes are finitely many and equally likely, `P(A)` is the number of outcomes in `A`
   divided by the number of all outcomes. Without equally likely outcomes, the count gives no
   probability.
2. `P(not A) = 1 - P(A)`, the shortcut for "at least one".
   `P(A or B) = P(A) + P(B) - P(A and B)`. You may add `P(A) + P(B)` only when `A` and `B` cannot
   happen together.
3. `fact(n)/fact(n - k)` counts ordered choices of `k` out of `n`. `binom(n, k)` counts unordered
   ones, and it is the ordered count divided by `fact(k)`. Count the favourable and the possible
   outcomes in the same way.

</details>

## Mixed practice

1. A poker hand is 5 cards out of 52, all hands equally likely. A *full house* is three cards of
   one rank and two of another. Find the probability of a full house. (Siegrist 0.8, the first
   exercise under "Cards", counts the hands.)
2. A friend says: "Throw a die six times, and a 6 is certain, because `6 × 1/6 = 1`." Find the
   true probability of at least one 6, and say what went wrong.
3. A shipment has 12 good items and 8 defective ones. You test 5 of them, chosen at random. What
   is the probability that exactly 3 are good? (Siegrist 0.8, the first exercise under "Samples",
   counts the samples.)
4. A licence tag has two letters followed by five digits. A tag is made at random. What is the
   probability that its characters are all different? (Siegrist 0.8, "Code Words".)
5. `P(A and not B) = 1/6`, `P(B and not A) = 1/4` and `P(A and B) = 1/12`. Find `P(A)`, `P(B)` and
   `P(A or B)`. (Siegrist 1.3, the third exercise under "Probability Rules".)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, work them on paper.

<details markdown="1">
<summary>Solutions</summary>

**1.** The probability is `6/4165`, about 1 hand in 700. Choose the rank of the three cards in 13
ways, and three of its four suits in `binom(4, 3)` ways. Then choose the rank of the pair among
the other 12, and two of its suits in `binom(4, 2)` ways. That makes 3744 hands out of
`binom(52, 5)`.

```scala mdoc:passthrough
lesson.show("13*binom(4, 3)*12*binom(4, 2)", "13*binom(4, 3)*12*binom(4, 2)/binom(52, 5)")
```

**2.** The probability is `31031/46656`, about two in three, not 1. Adding `1/6` six times counts
the sequences with two or more 6s more than once. Those events overlap, so the sum is too large.
The complement rule counts each sequence once:

```scala mdoc:passthrough
lesson.show("1 - (5/6)^6")
```

**3.** The probability is `385/969`. Choose 3 good items out of 12 and 2 defective ones out of 8,
out of all the ways to choose 5 items out of 20. It is the committee of the worked example with
other numbers.

```scala mdoc:passthrough
lesson.show("binom(12, 3)*binom(8, 2)/binom(20, 5)")
```

**4.** The probability is `189/650`, a little less than 3 in 10. All tags number
`26 · 26 · 10⁵`, by the multiplication principle. Tags with different characters number
`26 · 25` for the letters times `10 · 9 · 8 · 7 · 6` for the digits.

```scala mdoc:passthrough
lesson.show("26^2*10^5", "26*25*10*9*8*7*6", "26*25*10*9*8*7*6/(26^2*10^5)")
```

**5.** The answers are `1/4`, `1/3` and `1/2`. `A` splits into "A and not B" and "A and B", which
cannot happen together, so their probabilities add. The same holds for `B`. "A or B" splits into
all three pieces.

```scala mdoc:passthrough
lesson.show("1/6 + 1/12", "1/4 + 1/12", "1/6 + 1/4 + 1/12")
```

</details>

## More practice

Try Siegrist's exercises in
[section 1.3](https://www.randomservices.org/random/prob/Probability.html) under "Probability
Rules", "Coins", "Dice" and "Cards", and in
[section 0.8](https://www.randomservices.org/random/foundations/Structures.html) under
"Arrangements", "Committees", "Cards" and "Dice and Coins". Siegrist gives the answer with each
exercise. Compute each one in Leonardo with `exact on`, and compare.

## Next

[FP 02A](../02a/) asks what happens to a probability once you learn something. Lane draws two aces
from a deck without putting the first back. The first ace changes the chance of the second, and
the rules of this lesson need one more: conditional probability. FP 02A also turns a table of counts
into probabilities, as this lesson's dice table did.

## Sources and licence

This lesson adapts Kyle Siegrist, *Probability, Mathematical Statistics, and Stochastic Processes*
(University of Alabama in Huntsville, [randomservices.org/random](https://www.randomservices.org/random/)),
sections 1.3 and 0.8, under the
[Creative Commons Attribution 2.0 licence](https://creativecommons.org/licenses/by/2.0/). The worked
examples and some exercises take their numbers from Siegrist's exercises: in section 1.3, "Dice",
"Probability Rules" and "Birthdays"; in section 0.8, "Arrangements", "Committees", "Dice and
Coins", "Cards", "Samples" and "Code Words". **Changes:** the computations are done with Leonardo,
the committee and the shipment are turned into probabilities, the birth-month exercise is extended
from four people to six, and the prose is this course's own; no passage of the book is reproduced. Lane's candies,
three throws and birthday problem come from Online Statistics Education: A Multimedia Course of
Study (http://onlinestatbook.com/), public domain. The warm-up, exercise 3 of each cycle, mixed
practice 2 and the solutions are the course's own. The comic is the course's own, set in Comic Neue
(SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
