---
title: "FP 02A - Conditional probability and independence"
permalink: /fp/02a/
nav_order: 2
parent: "FP - Frequentist Probability"
grand_parent: "Uncertainty"
---

# FP 02A - Conditional probability and independence

**Goal:** after this lesson you can read a conditional probability off a table of counts, and test
two events for independence.

**Before you start**

- **Prerequisites:** [FP 01](../01/) for the probability rules: complements, the addition rule,
  equally likely outcomes and counting with `binom`.
- **Study first:** Kyle Siegrist, *Probability, Mathematical Statistics, and Stochastic
  Processes*, [section 1.4, Conditional Probability](https://www.randomservices.org/random/prob/Conditional.html)
  and [section 1.5, Independence](https://www.randomservices.org/random/prob/Independence.html).
  Each cycle below names the parts to read and the parts to skip.
- **Alternatives:** Lane, *Online Statistics Education*,
  [5.2 Basic Concepts](https://onlinestatbook.com/2/probability/basic.html), the parts on
  independent events and on conditional probabilities. It is gentler than Siegrist and needs no
  calculus.
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:** tables as matrix literals such as
[`[[36, 264], [44, 656]]`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#literals), read
one cell at a time with
[`at`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#indexing-decomposition-results);
and the matrix product [`*`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#operations),
which adds up rows and columns.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers. All three questions come from [FP 01](../01/).

1. You roll two fair dice. What is the probability that the sum is 7?
2. Two events have `P(A) = 2/5`, `P(B) = 1/4` and `P(A ∩ B) = 1/10`. What is the probability
   that at least one of them happens? And that neither happens?
3. You are dealt five cards from a well-shuffled deck of 52. What is the probability that you get
   at least one ace?

<details markdown="1">
<summary>Answers</summary>

1. The probability is `1/6`. The 36 ordered outcomes are equally likely, and six of them add up to
   7: `(1, 6)`, `(2, 5)`, and so on up to `(6, 1)`.
2. At least one happens with probability `11/20`, by the addition rule:
   `2/5 + 1/4 - 1/10`. Neither happens with the complement, `9/20`.
3. The probability is `18472/54145`, about 0.34. Count the complement first: a hand with no ace
   takes its five cards from the 48 others, so `P(no ace) = binom(48, 5)/binom(52, 5)`. Then
   subtract it from 1.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Does knowing one thing change the odds of another? A doctor knows that a patient smokes. A factory
knows which line made a faulty chip. A patient knows that a test came back positive. Each of them
has a piece of information, and each wants the probability of something else *given* that
information. That is a *conditional probability*. It is one of the most used ideas in applied
probability, and also one of the most often turned around by mistake.

Think of the population as a building with one room for each group. To condition on "smoker" is
to walk into the smokers' room, close the door, and count only the people inside. The room's
headcount becomes the denominator. To condition on "has the disease" is to walk into a different
room, with a different headcount. The same people can stand in both rooms, but the two fractions
differ, because the rooms differ. In a table of counts, each room is a row or a column, and its
total is the denominator.

![Two panels. Left: a stick figure stands outside a room whose plaque reads Smokers: 300. Five people inside hold cigarettes, and one of them coughs. The figure says: in the smokers' room I count only the 300 people inside; 36 have COPD, 36 out of 300. Right: the same figure stands outside a room whose plaque reads COPD: 80. Five people inside, two of them with cigarettes. The figure says: in the COPD room I count only the 80 people inside; 36 smoke, 36 out of 80. The caption says that P(A | B) counts inside the room of B only, and that the room's headcount is the denominator; the same 36 people stand in both rooms, but the rooms hold 300 and 80 people, so P(COPD | smoker) is 36/300 and P(smoker | COPD) is 36/80.](FP%20-%2002A%20-%20Comic.svg)

The lesson has two cycles. The first reads a conditional probability off a table. The second asks
when the condition changes nothing, which is independence. [FP 02B](../02b/) then turns a
conditional probability around, with the law of total probability and Bayes' theorem.

## Conditional probability from a table

**Read:** Siegrist,
[section 1.4](https://www.randomservices.org/random/prob/Conditional.html). Read "The Basic
Definition" and "The Law of Large Numbers", and skip "Conditional Distributions". In "Basic
Theory", read the statements under "Preliminary Results", "Correlation" and "The Multiplication
Rule", and skip their proofs. Then work through the examples under "Basic Rules" and "Simple
Populations". Study them before going on.

**Key idea.**

- The probability of `A` given `B` is `P(A | B) = P(A ∩ B)/P(B)`, defined when `P(B) > 0`.
- In a table of counts, `P(A | B)` is the count in the cell of `A` and `B`, divided by the total
  of `B`'s row or column. The grand total plays no part.
- Turned around, the definition gives the *multiplication rule*: `P(A ∩ B) = P(B)·P(A | B)`.
- The usual trap: `P(A | B)` and `P(B | A)` share the numerator, `P(A ∩ B)`, but not the
  denominator. In general they are different numbers.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes
answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Siegrist's "Simple Populations" example has a population where 30% of the people smoke and 8%
have COPD, a chronic lung disease. Among the smokers, 12% have COPD. Let's picture 1000 people.
Then 300 smoke, and 12% of them, 36 people, have COPD. Of the 80 people with COPD, the other 44
do not smoke. A *contingency table* holds these counts. Its rows are "smokes" and "does not
smoke", and its columns are "COPD" and "no COPD".

In Leonardo a table is a matrix, named with `:=`
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). Multiplying it by a column of ones
adds up each row. A row of ones in front adds up each column. R6 covers matrices too.

```scala mdoc:passthrough
lesson.show("T := [[36, 264], [44, 656]]", "T * [[1], [1]]", "[[1, 1]] * T")
```

The row totals are the two rooms "smokes" (300) and "does not smoke" (700). The column totals
are the rooms "COPD" (80) and "no COPD" (920). Now *predict*: which is larger, the probability
that a smoker has COPD, or the probability that a COPD patient smokes? `at(T, 1, 1)` reads the
cell in row 1 and column 1, the 36 people who are in both rooms.

```scala mdoc:passthrough
lesson.show("at(T, 1, 1)/(at(T, 1, 1) + at(T, 1, 2))", "at(T, 1, 1)/(at(T, 1, 1) + at(T, 2, 1))")
```

The first line divides by the smokers' row, so `P(COPD | smoker) = 3/25`, the 12% we started
from. The second divides by the COPD column, so `P(smoker | COPD) = 9/20`. That is 45%, as in
Siegrist. **The same 36 people make both numerators, but the denominators are different rooms.**

A whole row divided by its total gives the probabilities inside that room. The row `[[1, 0]]`
picks the smokers' row, and dividing by 300 turns its counts into fractions. Last, the
multiplication rule rebuilds the share of the population in both rooms. It multiplies
`P(smoker) = 3/10` by `P(COPD | smoker) = 3/25`, and the table agrees:

```scala mdoc:passthrough
lesson.show("[[1, 0]] * T / 300", "3/10 * 3/25", "at(T, 1, 1)/1000")
```

Inside the smokers' room the two fractions add up to 1, as probabilities must. A conditional
probability obeys every rule of [FP 01](../01/), within its room. The share of people who smoke and
have COPD is `9/250`, that is 3.6%.

**Your turn.**

1. *By hand, then check.* You roll two fair dice, and someone tells you that the sum is 5. What is
   the probability that the first die shows 3? (Siegrist, section 1.4, "Dice and Coins".)
2. *With the tool.* A school surveys its 400 students on how they come in and whether they were
   late that day. The rows are bike, bus and car; the columns are "late" and "on time". The
   counts are `[[6, 94], [24, 136], [10, 130]]`. Find `P(late | bus)` and `P(bus | late)`.
   Which way of coming in has the most late students, in proportion?
3. *Explain why.* For two events with `P(A ∩ B) > 0`, when is `P(A | B)` equal to `P(B | A)`?

Work exercise 1 in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Exercise 2
opens with the table already loaded as `G`:

```scala mdoc:passthrough
lesson.prepare("G := [[6, 94], [24, 136], [10, 130]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The probability is `1/4`. Knowing the sum is 5 sends you into a room of four equally
likely outcomes: `(1, 4)`, `(2, 3)`, `(3, 2)` and `(4, 1)`. One of them has a 3 first. With the
definition, `P(first is 3 and sum is 5) = 1/36` and `P(sum is 5) = 4/36`:

```scala mdoc:passthrough
lesson.show("(1/36)/(4/36)")
```

Without the information, the first die shows 3 with probability `1/6`. So the information made it
more likely.

**2.** `P(late | bus) = 3/20` and `P(bus | late) = 3/5`. The row totals are the three rooms by
transport, and the column totals give 40 late students. The 24 late bus riders sit in row 2 and
column 1:

```scala mdoc:passthrough
lesson.show("G * [[1], [1]]", "[[1, 1, 1]] * G", "at(G, 2, 1)/160", "at(G, 2, 1)/40")
```

The bus has the most late students in proportion: `24/160 = 3/20`, against `6/100` for the bike
and `10/140 = 1/14` for the car. Bus riders are also most of the late students, `3/5`. The two
numbers answer different questions.

**3.** They are equal exactly when `P(A) = P(B)`. Both fractions have the numerator
`P(A ∩ B)`. The first divides by `P(B)` and the second by `P(A)`. Two fractions with the same
non-zero numerator are equal only when their denominators are. In the picture of rooms, the two
rooms must have the same headcount.

</details>

## Independence

**Read:** Siegrist,
[section 1.5](https://www.randomservices.org/random/prob/Independence.html). In "Basic Theory",
read "Independence of Two Events" and "General Independence of Events" up to the multiplication
rule, without the proofs. Skip "Independence of Random Variables" and "Conditional
Independence" for now. Then work through the examples under "Simple Populations", "Cards" and the
first part of "Dice". Study them before going on.

**Key idea.**

- `A` and `B` are *independent* when `P(A ∩ B) = P(A)·P(B)`. When `P(B) > 0`, this is the same as
  `P(A | B) = P(A)`: walking into `B`'s room does not change the share of `A`.
- If `A` and `B` are independent, so are `A` and the complement of `B`, and the two complements.
- In a table, independence means every cell equals its row total times its column total, divided
  by the grand total. Leonardo builds that whole table at once: the column of row totals times the
  row of column totals, divided by the grand total.
- The usual trap: *disjoint* is not *independent*. Two disjoint events with positive probability
  are never independent, because knowing one happened rules the other out.

**Worked example.** Siegrist's "Simple Populations" example in section 1.4 has a company with 200
employees: 120 women and 80 men. Of the women, 30 are managers; of the men, 20 are. Is a woman
more likely to be a manager than an employee picked at random? *Predict* before you compute.

```scala mdoc:passthrough
lesson.show("W := [[30, 90], [20, 60]]", "W * [[1], [1]]", "[[1, 1]] * W", "at(W, 1, 1)/120",
            "50/200")
```

Both answers are `1/4`. Walking into the women's room leaves the share of managers where it was,
so "woman" and "manager" are independent. The table test says the same thing in one line. It
multiplies the column of row totals by the row of column totals, and divides by the 200
employees. If the events are independent, it gives back `W` itself:

```scala mdoc:passthrough
lesson.show("(W * [[1], [1]]) * ([[1, 1]] * W) / 200")
```

It does. Now apply the same test to the smoking table `T` of the first cycle:

```scala mdoc:passthrough
lesson.show("(T * [[1], [1]]) * ([[1, 1]] * T) / 1000")
```

If smoking and COPD were independent, 24 of the 1000 people would be smokers with COPD. The table
has 36. **More people sit in the shared cell than independence predicts, so the events are
dependent, and positively correlated.** Siegrist calls two events *positively correlated* when
`P(A ∩ B) > P(A)·P(B)`.

**Your turn.**

1. *By hand, then check.* Roll two fair dice. Is "the first die shows 3" independent of "the sum
   is 7"? And of "the sum is 5"? (Siegrist, section 1.4, "Dice and Coins".)
2. *With the tool.* A farm sorts 2000 peaches by orchard and by size. The four orchards gave 400,
   600, 300 and 700 peaches. By size, 400 are small, 1000 medium and 600 large. Fill in the
   table of counts so that orchard and size are independent, and check that its rows add up to
   the orchard totals. (Modelled on Siegrist, section 1.5, "Simple Populations".)
3. *Explain why.* Two events each have a positive probability and cannot happen together. Why
   can they not be independent?

Work exercise 1 in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Exercise 2
opens with the orchard totals loaded as the column `R` and the size totals as the row `K`:

```scala mdoc:passthrough
lesson.prepare("R := [[400], [600], [300], [700]]", "K := [[400, 1000, 600]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** "First die shows 3" is independent of "the sum is 7", but not of "the sum is 5". The
events "first is 3" and "sum is 7" each have probability `1/6`. Both happen only at `(3, 4)`,
with probability `1/36`. That is the product of `1/6` and `1/6`. The sum is 5 with probability
`4/36 = 1/9`, and both happen only at `(3, 2)`, again with probability `1/36`. But the product is
`1/54`:

```scala mdoc:passthrough
lesson.show("1/6 * 1/6", "1/6 * 1/9")
```

Since `1/36` is larger than `1/54`, the two events are positively correlated, as the first
cycle's exercise 1 found.

**2.** Each cell is its orchard total times its size total, divided by 2000. The column `R` times
the row `K` builds every product at once:

```scala mdoc:passthrough
lesson.show("R * K / 2000", "R * K / 2000 * [[1], [1], [1]]")
```

The first orchard, for example, has `400·400/2000 = 80` small peaches. Each row repeats the
proportions 1 : 2.5 : 1.5 of the size totals. That is what independence means: knowing the
orchard does not change the share of each size.

**3.** If `A` and `B` cannot happen together, `P(A ∩ B) = 0`. But `P(A)·P(B)` is positive, since
both factors are. So the product rule fails. In words: once you know `A` happened, `B` is
impossible. The information changed `B`'s probability from positive to zero, so the two events
depend on each other.

</details>

## Recall

Close this page and write down, without looking:

1. the definition of `P(A | B)`, and how to read it off a table of counts;
2. what independence means, in symbols and on a table, and why disjoint is not independent.

<details markdown="1">
<summary>Compare with</summary>

1. `P(A | B) = P(A ∩ B)/P(B)`, for `P(B) > 0`. On a table, divide the cell of `A` and `B` by the
   total of `B`'s row or column, never by the grand total. `P(A | B)` and `P(B | A)` share the
   numerator but not the denominator.
2. `A` and `B` are independent when `P(A ∩ B) = P(A)·P(B)`, that is, when `P(A | B) = P(A)`. On a
   table, every cell equals its row total times its column total over the grand total. Disjoint
   events with positive probability are never independent.

</details>

## Mixed practice

1. Two events have `P(A) = 1/3`, `P(B) = 1/4` and `P(A ∩ B) = 1/10`. Find `P(A | B)`,
   `P(B | A)`, and the probability that `A` does not happen given that `B` does not happen.
   (Siegrist, section 1.4, "Basic Rules".)
2. You are dealt five cards from a well-shuffled deck. Given that all five are red, what is the
   probability that all five are hearts?
3. Two cards are dealt from a well-shuffled deck. Given that the first is a queen, what is the
   probability that the second is a queen too? Are the two events independent?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, work them on paper first.

<details markdown="1">
<summary>Solutions</summary>

**1.** `P(A | B) = 2/5`, `P(B | A) = 3/10`, and the third probability is `31/45`. The first two
divide `1/10` by `P(B)` and by `P(A)`. For the third, "neither happens" is the complement of
`A ∪ B`, whose probability comes from the addition rule of [FP 01](../01/). Divide it by
`P(not B) = 3/4`:

```scala mdoc:passthrough
lesson.show("(1/10)/(1/4)", "(1/10)/(1/3)", "(1 - (1/3 + 1/4 - 1/10))/(1 - 1/4)")
```

**2.** The probability is `9/460`. Every all-hearts hand is also all red, so the intersection is
the all-hearts event. Both probabilities have the same denominator `binom(52, 5)`, which cancels.
What is left is the number of five-heart hands over the number of five-red hands, as in
[FP 01](../01/):

```scala mdoc:passthrough
lesson.show("binom(13, 5)/binom(26, 5)")
```

**3.** The probability is `1/17`, and the events are not independent. After a queen, 3 queens are
left among 51 cards:

```scala mdoc:passthrough
lesson.show("3/51")
```

Without the information, the second card is a queen with probability `1/13`, like any card. Since
`1/17` is less than `1/13`, the events are negatively correlated.

</details>

## More practice

Try Siegrist's exercises in
[section 1.4](https://www.randomservices.org/random/prob/Conditional.html) under "Simple
Populations" and "Cards", and in
[section 1.5](https://www.randomservices.org/random/prob/Independence.html) under "Basic Rules",
"Coins" and "Reliability". Each exercise shows its answer below it.

## Next

[FP 02B](../02b/) turns a conditional probability around. It splits a population into groups, adds
up what each group contributes, and then reads the table down a column instead of along a row:
that is Bayes' theorem.

## Sources and licence

This lesson adapts Kyle Siegrist, *Probability, Mathematical Statistics, and Stochastic Processes*
(University of Alabama in Huntsville, [randomservices.org/random](https://www.randomservices.org/random/)),
sections 1.4 and 1.5, under the
[Creative Commons Attribution 2.0 licence](https://creativecommons.org/licenses/by/2.0/). The
worked examples and most exercises take their numbers from Siegrist's examples: smoking and COPD
and the employees of section 1.4, and the dice, the basic rules and the cards of sections 1.4 and
1.5. The peach exercise is modelled on section 1.5. **Changes:** percentages are turned into
tables of counts, every computation is done with Leonardo, and the prose is this course's own; no
passage of the book is reproduced. The alternative reading is Online Statistics Education: A
Multimedia Course of Study (http://onlinestatbook.com/), Rice University, public domain. The
warm-up, the school survey, the five red cards and the solutions are the course's own. The comic
is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
