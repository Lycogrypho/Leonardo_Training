---
title: "FP 02B - Total probability and Bayes' theorem"
permalink: /fp/02b/
nav_order: 3
parent: "FP - Frequentist Probability"
grand_parent: "Uncertainty"
---

# FP 02B - Total probability and Bayes' theorem

**Goal:** after this lesson you can find the probability of an event from the groups that make up
a population, and turn a conditional probability around with Bayes' theorem, base rate included.

**Before you start**

- **Prerequisites:** [FP 02A](../02a/) for conditional probability read off a table of counts,
  and [FP 01](../01/) for the probability rules.
- **Study first:** Kyle Siegrist, *Probability, Mathematical Statistics, and Stochastic
  Processes*, [section 1.4, Conditional Probability](https://www.randomservices.org/random/prob/Conditional.html).
  The cycle below names the parts to read and the parts to skip.
- **Alternatives:** Lane, *Online Statistics Education*,
  [5.12 Base Rates](https://onlinestatbook.com/2/probability/base_rates.html). It is gentler than
  Siegrist and needs no calculus.
- **Time:** one session of about 25 minutes, ten minutes for "Where the habit fails", and fifteen
  minutes for the warm-up, the recall and the mixed practice.

**You will use:** tables as matrices, read with `at` and added up with `*`, as in
[FP 02A](../02a/); and a definition with a parameter,
[`post(p) := ...`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers. The first two questions come from
[FP 02A](../02a/), the third from [FP 01](../01/).

1. A table counts 100 commuters. The rows are "car" and "train", the columns "late" and "on
   time", and the counts are `[[30, 20], [10, 40]]`. Find `P(late | car)` and `P(car | late)`.
2. In the same table, are "car" and "late" independent?
3. You roll two fair dice. What is the probability that at least one of them shows a six?

<details markdown="1">
<summary>Answers</summary>

1. `P(late | car) = 3/5` and `P(car | late) = 3/4`. The car row holds 50 people and the late
   column 40. The 30 late drivers are in both, so divide 30 by 50, then by 40.
2. No. Overall, 40 of the 100 commuters are late, so `P(late) = 2/5`. Among drivers the share is
   `3/5`. Walking into the car room changed the share, so the events are dependent.
3. The probability is `11/36`. By the complement rule, it is 1 minus the chance that neither die
   shows a six: `1 - (5/6)·(5/6)`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

In [FP 02A](../02a/) a condition was a room you walk into. You counted only the people inside, and
the room's headcount was the denominator. Often, though, the information comes the other way round.
A factory knows how often each line makes a faulty chip, but a customer holds one faulty chip and
asks which line made it. A test is known to find a disease 99 times in 100, but a patient holds a
positive result and asks how likely it is that they are ill. The question is about a different
room from the one the data describe.

Bayes' theorem answers it. Build the table along the rows, one row per group, from what you know
about each group. Then walk into the room of the result, a column, and count inside it. The
surprise is how much the size of each group matters. When an illness is rare, the positive room is
filled mostly by healthy people, even if each healthy person rarely tests positive.

![Two panels. Left: a stick figure holds up a test slip marked with a plus sign, beside two rooms: a small one whose plaque reads Ill: 200, with one person inside holding a thermometer, and a large one whose plaque reads Healthy: 9800, with three people inside. The figure says: it finds 99 in 100 who are ill, and I tested positive; so I'm 99% sure to be ill? Right: the same figure stands outside a room whose plaque reads Positive: 1080. Six people are inside, and only one holds a thermometer. The figure says: in the positive room I count 1080 people, 198 ill and 882 not; only 198 out of 1080! The caption says that Bayes' theorem counts inside the room of the result, everyone who tested positive; the illness is rare, so the 9800 healthy people bring 882 false alarms while the 200 ill people bring 198; so P(ill | positive) is 198/1080, about 18%, and the base rate matters as much as the test.](FP%20-%2002B%20-%20Comic.svg)

The lesson has one cycle: it builds a table along its rows with the law of total probability, then
reads it down a column with Bayes' theorem. Then "Where the habit fails" shows why a positive
result from a very accurate test can still mean you are probably healthy.

## Total probability and Bayes' theorem

**Read:** Siegrist,
[section 1.4](https://www.randomservices.org/random/prob/Conditional.html), "Conditioning and
Bayes' Theorem" in "Basic Theory". Then work through the memory chip example under "Reliability"
and the first examples under "Diagnostic Testing". Skip the theorem there whose proof uses
derivatives. Lane's [5.12 Base Rates](https://onlinestatbook.com/2/probability/base_rates.html)
is a gentler reading of the same idea. Study them before going on.

**Key idea.**

- Split the population into groups `A₁, …, Aₙ` that do not overlap and cover everyone. Then the
  *law of total probability* says `P(B) = P(A₁)·P(B | A₁) + … + P(Aₙ)·P(B | Aₙ)`. Each term is
  the share of one group that lands in `B`.
- *Bayes' theorem* turns the condition around:
  `P(Aⱼ | B) = P(Aⱼ)·P(B | Aⱼ)/P(B)`. The numerator is one term of the sum, and the denominator is
  the whole sum.
- In a table, you know the rows' shares and each row's split. Bayes' theorem asks about a column,
  so read down the column instead of along the row.
- The usual trap: forgetting the prior, `P(Aⱼ)`. A group that rarely produces `B` can still give
  most of the cases of `B`, if the group is large.

**Worked example.** First switch on the two settings this course uses throughout. Exact
arithmetic keeps a fraction you type as a fraction
([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)). The pretty display writes
answers with the fewest brackets
([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)).

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Siegrist's "Reliability" example has a factory with three production lines for memory chips. Line
1 makes 50% of the chips, line 2 makes 30% and line 3 makes 20%. Of their chips, 4%, 5% and 1% are
defective. A chip turns out to be defective. Which line most probably made it? *Predict* before
you compute.

Picture 1000 chips. Line 1 makes 500, and 20 of them are defective. Line 2 makes 300, with 15
defective. Line 3 makes 200, with 2 defective. The rows are the lines, and the columns are
"defective" and "good". The table is named with `:=`
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)):

```scala mdoc:passthrough
lesson.show("M := [[20, 480], [15, 285], [2, 198]]", "[[1, 1, 1]] * M", "M * [[1], [0]] / 37")
```

The column totals give 37 defective chips in 1000, so `P(defective) = 37/1000`. That is the law of
total probability, counted. The column `[[1], [0]]` picks the "defective" column, and dividing
by its total 37 gives the three answers at once. A defective chip came from line 1 with
probability `20/37`, about 54%. Line 2 makes defective chips more often than line 1, but it
makes fewer chips, so it gets only `15/37`.

The formulas give the same numbers without the table. The first line is the law of total
probability, and the second is Bayes' theorem for line 1:

```scala mdoc:passthrough
lesson.show("1/2*1/25 + 3/10*1/20 + 1/5*1/100", "(1/2*1/25)/(37/1000)")
```

**Bayes' theorem is the table read down a column, after it was built along the rows.**

**Your turn.**

1. *By hand, then check.* A bag holds 12 coins. Five are fair, four land heads with probability
   `1/3`, and three have two heads. You draw a coin at random and toss it. What is the probability
   of heads? Given heads, what is the probability that the coin was fair? (Siegrist, section 1.4,
   "Bag of Coins".)
2. *With the tool.* A population is half men and half women. Colour blindness affects 10% of the
   men and 1% of the women. Picture 2000 people. The rows are "men" and "women", the columns are
   "colour-blind" and "not", and the counts are `[[100, 900], [10, 990]]`. Find
   `P(colour-blind)` and `P(man | colour-blind)`. (Siegrist, section 1.4, "Genetics".)
3. *Explain why.* Show that if `P(A | B) > P(A)`, then also `P(B | A) > P(B)`. Assume both
   events have positive probability.

Work exercise 1 in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Exercise 2
opens with the table already loaded as `C`:

```scala mdoc:passthrough
lesson.prepare("C := [[100, 900], [10, 990]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** Heads has probability `41/72`, and a fair coin given heads `15/41`. The three groups of
coins have shares `5/12`, `4/12` and `3/12`, and they give heads with probability `1/2`, `1/3`
and `1`. The law of total probability adds the three products, and Bayes' theorem divides the
fair coins' term by the total:

```scala mdoc:passthrough
lesson.show("5/12*1/2 + 4/12*1/3 + 3/12*1", "(5/12*1/2)/(41/72)")
```

The two-headed coins are only a quarter of the bag, yet given heads they are the likeliest coin:
`(3/12)/(41/72) = 18/41`.

**2.** `P(colour-blind) = 11/200`, that is 5.5%, and `P(man | colour-blind) = 10/11`, about 91%.
The column totals give 110 colour-blind people out of 2000. The men are 100 of them:

```scala mdoc:passthrough
lesson.show("[[1, 1]] * C", "at(C, 1, 1)/110", "110/2000")
```

**3.** Both inequalities say the same thing as `P(A ∩ B) > P(A)·P(B)`. Multiply
`P(A | B) > P(A)` by `P(B)`, which is positive: the left side becomes `P(A ∩ B)`, and the right
side `P(A)·P(B)`. Multiply `P(B | A) > P(B)` by `P(A)`, and you get the same inequality. So one
holds exactly when the other does. Siegrist states this in "Correlation": positive correlation
goes both ways.

</details>

## Where the habit fails

The habit is to trust an accurate test: if it is right 99% of the time, a positive result should
mean you are 99% likely to be ill. Lane's section 5.12 tests this habit. A test finds Disease X in
99% of the people who have it, and it clears 91% of the people who do not. Only 2% of the people
in your situation have the disease. You test positive. *Predict* the probability that you have it.

Picture 10 000 people. The 200 who are ill give 198 positive results and 2 negative ones. Of the
9800 who are healthy, 9% test positive, which makes 882 people. The other 8918 test negative. The
rows are "ill" and "healthy", and the columns are "positive" and "negative":

```scala mdoc:passthrough
lesson.show("D := [[198, 2], [882, 8918]]", "[[1, 1]] * D", "at(D, 1, 1)/1080")
```

The positive room holds 1080 people, and only 198 of them are ill. So the probability is `11/60`,
about 18%, not 99%. **When a condition is rare, most positive results come from the large healthy
group, even if each healthy person rarely tests positive.** The 2% is the *base rate*, the prior of
Bayes' theorem, and the habit forgets it.

How much does the base rate matter? Siegrist's "Diagnostic Testing" example takes a test that
finds the disease 99% of the time and clears 95% of the healthy. Let's define the probability of
disease given a positive result, as a function of the prior `p`, and try four priors:

```scala mdoc:passthrough
lesson.show("post(p) := 99/100*p/(99/100*p + 5/100*(1 - p))", "post(1/1000)", "post(1/100)",
            "post(1/5)", "post(1/2)")
```

The same test gives about 2% when one person in 1000 is ill, `1/6` when one in 100 is, about 83%
when one in five is, and about 95% when half are. The test did not change. Only the base rate
changed.

## Recall

Close this page and write down, without looking:

1. the law of total probability and Bayes' theorem, in symbols;
2. how to read Bayes' theorem off a table of counts;
3. why a positive result for a rare condition is weak evidence.

<details markdown="1">
<summary>Compare with</summary>

1. `P(B)` is the sum of `P(Aₖ)·P(B | Aₖ)` over groups `Aₖ` that split the population. Bayes'
   theorem divides one term of that sum by the whole sum: `P(Aⱼ | B) = P(Aⱼ)·P(B | Aⱼ)/P(B)`.
2. Build the table along the rows, one row per group, from each group's share and its split. Then
   read down the column of the result: the cell of the group, divided by the column total.
3. When the condition is rare, the healthy group is so large that its few false positives
   outnumber the true ones. The base rate, the prior, matters as much as the test.

</details>

## Mixed practice

1. Urn 1 holds 4 red and 6 green balls; urn 2 holds 7 red and 3 green. You pick an urn at random,
   then a ball from it. What is the probability that the ball is green? Given that it is green,
   what is the probability that it came from urn 1? (Siegrist, section 1.4, "Urn Models".)
2. A gym counts its 100 members by age, under 40 or not, and by when they train, morning or
   evening. The counts are `[[12, 18], [28, 42]]`. Are age and training time independent?
   ([FP 02A](../02a/).)
3. A channel sends 1 with probability `0.6` and 0 otherwise. A sent 1 is received as 1 with
   probability `0.8`, and a sent 0 is received as 0 with probability `0.9`. A 1 is received. What
   is the probability that a 1 was sent? (Siegrist, section 1.4, "Reliability".)
4. A family has three children. Each is a girl or a boy with probability `1/2`, independently of
   the others. Given that at least one is a girl, what is the probability that all three are
   girls? ([FP 01](../01/) and [FP 02A](../02a/).)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Where the numbers
are small, work them on paper first. Exercise 2 opens with the table already loaded as `H`:

```scala mdoc:passthrough
lesson.prepare("H := [[12, 18], [28, 42]]")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The ball is green with probability `9/20`, and it came from urn 1 with probability `2/3`.
Each urn has share `1/2`, and they give green with probability `6/10` and `3/10`:

```scala mdoc:passthrough
lesson.show("1/2*6/10 + 1/2*3/10", "(1/2*6/10)/(9/20)")
```

**2.** Yes, they are independent. The table test of [FP 02A](../02a/) multiplies the column of
row totals by the row of column totals and divides by the 100 members. It gives back `H` itself:

```scala mdoc:passthrough
lesson.show("(H * [[1], [1]]) * ([[1, 1]] * H) / 100")
```

Each row splits 2 : 3 between morning and evening, so knowing a member's age does not change the
share who train in the morning.

**3.** The probability is `12/13`. A 1 is received after a sent 1 with probability `0.6·0.8`, and
after a sent 0 with probability `0.4·0.1`. Their sum is `P(1 received)`, and Bayes' theorem
divides the first term by it:

```scala mdoc:passthrough
lesson.show("6/10*8/10 + 4/10*1/10", "(6/10*8/10)/(13/25)")
```

**4.** The probability is `1/7`. All three are girls with probability `(1/2)³ = 1/8`. At least one
is a girl with probability `1 - 1/8 = 7/8`, by the complement rule. The first event lies inside the
second, so the intersection is the first event:

```scala mdoc:passthrough
lesson.show("(1/8)/(7/8)")
```

</details>

## More practice

Try Siegrist's exercises in
[section 1.4](https://www.randomservices.org/random/prob/Conditional.html) under "Urn Models",
"Reliability" and "Diagnostic Testing". Each exercise shows its answer below it.

## Next

[FP 03](../03/) attaches a number to each outcome: a *random variable*. Its distribution is a table
of probabilities like the ones in this lesson, and its expectation is a weighted sum over that
table.

## Sources and licence

This lesson adapts Kyle Siegrist, *Probability, Mathematical Statistics, and Stochastic Processes*
(University of Alabama in Huntsville, [randomservices.org/random](https://www.randomservices.org/random/)),
section 1.4, under the
[Creative Commons Attribution 2.0 licence](https://creativecommons.org/licenses/by/2.0/). The
worked example and most exercises take their numbers from Siegrist's examples: the memory chips,
the bag of coins, colour blindness, the diagnostic test, the urns and the noisy channel.
**Changes:** percentages are turned into tables of counts, every computation is done with
Leonardo, and the prose is this course's own; no passage of the book is reproduced. The Disease X
example follows Online Statistics Education: A Multimedia Course of Study
(http://onlinestatbook.com/), Rice University, public domain, section 5.12. The warm-up, the gym
table, the three children and the solutions are the course's own. The comic is the course's own,
set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
