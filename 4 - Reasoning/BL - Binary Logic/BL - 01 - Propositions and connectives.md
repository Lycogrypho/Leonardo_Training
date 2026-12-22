---
title: "BL 01 - Propositions and connectives"
permalink: /bl/01/
nav_order: 1
parent: "BL - Binary Logic"
grand_parent: "Reasoning"
---

# BL 01 - Propositions and connectives

**Goal:** after this lesson you can tell a proposition from a sentence that is not one, build
compound propositions with `not`, `and`, `or`, `xor` and `implies`, and find the truth value of a
compound proposition from the values of its parts.

**Before you start**

- **Prerequisites:** none. You need neither another course nor any experience with Leonardo.
- **Study first:** Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MCS),
  [section 3.1, Propositions from Propositions](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.01%3A_Propositions_from_Propositions).
  Read all three parts: NOT, AND, and OR; IMPLIES; If and Only If.
- **Alternatives:** Doerr and Levasseur, *Applied Discrete Structures* (ADS),
  [section 3.1, Propositions and Logical Operators](https://discretemath.org/ads/s-propositions-logic-operators.html).
  Magnus, Button, Trueman and Zach, *forall x: Calgary*,
  [chapter 5, Connectives](https://forallx.openlogicproject.org/html/Ch5.html),
  [chapter 9, Characteristic truth tables](https://forallx.openlogicproject.org/html/Ch9.html), and
  [chapter 10, Truth-functional connectives](https://forallx.openlogicproject.org/html/Ch10.html).
  Chapter 10 discusses why `implies` is the best a two-valued logic can do for "if".
- **New to these courses?** Read [How to study with these courses](../../how-to-study/). If you
  have never used Leonardo, start with its
  [five-minute start, R1](https://lycogrypho.github.io/Leonardo/lessons/r1.html). It opens the
  browser REPL where every computation on this page runs, and there is nothing to install.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:** the connectives
[`not`, `and`, `or`, `xor`, `implies` and `iff`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives)
and the truth values `true` and `false`; naming with
[`:=`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment) and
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

1. Which of these sentences is true or false? (a) "Rome is the capital of France." (b) "Close
   the door." (c) "Is it raining?" (d) "7 is a prime number." (e) "`x + 1 = 3`."
2. A set menu offers "a main course with soup or salad". May you have both? A sign at a junction
   says "turn left or right". Can you do both?
3. A friend says: "If it rains tomorrow, I will bring your umbrella back." Tomorrow is sunny,
   and the umbrella stays at their home. Have they broken their word?

<details markdown="1">
<summary>Answers</summary>

1. Only (a) and (d). Sentence (a) is false, and (d) is true. Sentence (b) is an order and (c) is a
   question, so neither is true or false. Sentence (e) is true or false only once `x` has a value,
   so it is not a proposition yet.
2. Most restaurants mean one of the two, and at a junction you cannot do both. So the everyday
   "or" often means "one, not both". This lesson gives that reading a name of its own.
3. No. The promise was about a rainy day, and tomorrow was not one.

</details>

In this course you write such sentences in Leonardo. To try them, open the
[browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How can a computer decide whether a statement is true? Logic starts from statements that are
either true or false. It adds a few words that build bigger statements out of smaller ones: "not",
"and", "or", "if ... then". The truth of the bigger statement depends only on the truth of its
parts, never on what the parts are about. That is what makes logic computable. A condition in a
program, a circuit in a chip and a step in a proof are all statements of this kind, and this course
computes with them.

Think of a waiter who reads the menu as logic. The menu offers "soup or salad", and you ask for
both. He brings both, because his "or" excludes nothing. If the menu means only one of the two, it
must say so. A sign says "if you finish your soup, dessert is free". That promise binds him only
when you do finish your soup. If you leave it, he may bring dessert or not, and either way he has
kept his word. The menu's words are the connectives, and the waiter's reading is the one Leonardo
uses.

![Two panels. Left: a waiter carries a tray with a bowl of soup and a bowl of salad to a seated customer, under a menu board that reads: soup or salad. The customer asks for both, please, and the waiter answers: of course, or excludes nothing. Right: a sign reads: if you finish your soup, dessert is free. The customer, with a full bowl of soup and a slice of cake on the table, asks about dessert with the soup still full; the waiter answers that the promise holds, since it said nothing about soup left over.](BL%20-%2001%20-%20Comic.svg)

The lesson has two cycles. The first covers propositions, `not`, `and`, `or` and `xor`. The second
covers `implies` and the biconditional. A last section shows how Leonardo reads a formula that is
written without brackets.

## Propositions, `not`, `and`, `or` and `xor`

**Read:** MCS,
[section 3.1](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.01%3A_Propositions_from_Propositions),
the opening and the part "NOT, AND, and OR". Study them before going on.

**Key idea.**

- A *proposition* is a statement that is either true or false. A propositional variable, such as
  `p`, stands for a proposition. It takes only the values `true` and `false`.
- `not p` is true exactly when `p` is false. `p and q` is true exactly when both are true.
- `p or q` is true when at least one of them is true, and that includes both. This is the
  inclusive or.
- `p xor q`, the exclusive or, is true when exactly one of them is true.
- The value of a compound proposition depends only on the values of its parts.
- **The usual trap: the everyday "or" is often exclusive, but in mathematics `or` is inclusive.**
  When you mean the exclusive reading, write `xor`.

**Worked example.** First, switch on the two settings that every page of this course starts
with. One is exact arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).
The other is the stacked display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)),
which also writes a formula with only the brackets it needs.

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's take MCS's cake example. `p` is "you have cake" and `q` is "you have ice cream". While `p`
and `q` have no value, `p or q` stays a formula
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). Once you bind the names with `:=`
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), Leonardo evaluates it. Suppose you
have both. *Predict* the four answers before you open the block.

```scala mdoc:passthrough
lesson.show("p or q", "p := true", "q := true", "p and q", "p or q", "p xor q", "not p")
```

With both, `or` is true and `xor` is false. That is the whole difference between them. Now suppose
you have cake and no ice cream. At the end, `unset` takes the values away again, so that later
formulas see free names:

```scala mdoc:passthrough
lesson.show("q := false", "p and q", "p or q", "p xor q", "unset p", "unset q")
```

With exactly one of the two, `or` and `xor` agree. A statement about numbers is a proposition too,
like MCS's `2 + 3 = 5`. Leonardo answers a comparison of numbers with a truth value. The
connectives bind more loosely than `=` and `<`, so you need no brackets:

```scala mdoc:passthrough
lesson.show("2 + 3 = 5", "7 < 4", "2 + 3 = 5 and 7 < 4", "2 + 3 = 5 or 7 < 4")
```

**Your turn.**

1. *By hand, then check.* Let `p` be "2 ≤ 5", `q` be "8 is an even integer" and `r` be "11 is a
   prime number" (ADS 3.1, exercise 3). Find the truth values of `not p and q`, `p xor q` and
   `not (q or r)`.
2. *With the tool.* For `x = 7`, and then for `x = 12`, find `x > 5 and x < 10`,
   `x > 5 or x < 10` and `x > 5 xor x < 10`. For which of the two values do `or` and `xor`
   differ, and why?
3. *Explain why.* The waiter's menu means "soup or salad, not both". Write that with `and`, `or`
   and `not` only, without `xor`. Then explain why it agrees with `p xor q` in all four cases.
   (forall x writes it this way in section 5.3, and its chapter 5, practice exercises I, start
   from there.)

Exercises 2 and 3 need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
Exercise 1 opens with `p`, `q` and `r` bound to their values:

```scala mdoc:passthrough
lesson.prepare("p := true", "q := true", "r := true")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** All three are false. The three propositions are true, so `not p` is false, and so is
`not p and q`. `p xor q` is false because both parts are true. `q or r` is true, so its negation is
false.

```scala mdoc:passthrough
lesson.show("not p and q", "p xor q", "not (q or r)", "unset p", "unset q", "unset r")
```

**2.** They differ for `x = 7`, where `or` is true and `xor` is false. At 7 both comparisons are
true. That is the one case where the inclusive and the exclusive or disagree. At 12 only `x > 5` is
true, so `or` and `xor` are both true, and `and` is false.

```scala mdoc:passthrough
lesson.show("x := 7", "x > 5 and x < 10", "x > 5 or x < 10", "x > 5 xor x < 10",
            "x := 12", "x > 5 and x < 10", "x > 5 or x < 10", "x > 5 xor x < 10", "unset x")
```

**3.** The answer is `(p or q) and not (p and q)`: at least one, and not both. With both true, the
second part fails. With neither, the first part fails. With exactly one, both parts hold. A
definition with free names on the right follows later bindings
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), so one name `f` checks all four
cases. They give `false`, `true`, `false`, `true`, which is `p xor q` case by case.

```scala mdoc:passthrough
lesson.show("f := (p or q) and not (p and q)", "p := true", "q := true", "f", "q := false", "f",
            "p := false", "f", "q := true", "f", "unset p", "unset q", "unset f")
```

</details>

## `implies` and the biconditional

**Read:** MCS,
[section 3.1](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.01%3A_Propositions_from_Propositions),
the parts "IMPLIES" and "If and Only If". Study them before going on.

**Key idea.**

- **`p implies q` is false in exactly one case: `p` true and `q` false.** In the other three cases
  it is true. MCS calls it IMPLIES and writes → in symbols.
- So an implication with a false hypothesis is true, whatever `q` is. An implication with a true
  conclusion is true as well. The implication needs no link of cause or of meaning between `p`
  and `q`.
- The *biconditional*, MCS's IFF (↔), is true when `p` and `q` have the same value. Leonardo writes
  it `p iff q`. It says the same as `(p implies q) and (q implies p)`. It also says the same as
  `not (p xor q)`, because "the same value" is the opposite of "exactly one true".
- The usual trap: `p implies q` and `q implies p` are different propositions.

**Worked example.** When is an implication false? MCS's sentence "if the moon shines white, then
the moon is made of white cheddar" has a true hypothesis `p` and a false conclusion `q`. Its "if
pigs fly" example has a false hypothesis. A definition follows later bindings, so Leonardo reads
`f` below again after each new pair of values. *Predict* the four answers.

```scala mdoc:passthrough
lesson.show("f := p implies q", "p := true", "q := false", "f", "p := false", "f", "q := true", "f",
            "p := true", "f", "unset p", "unset q", "unset f")
```

The moon is the only `false`. With `p` false, the implication is true whatever `q` is: flying pigs
promise nothing.

Now the biconditional, on MCS's example: `x² - 4 ≥ 0` IFF `|x| ≥ 2`, which is true for every real
`x`. Here `p` and `q` name the two comparisons. They stay formulas until `x` has a value. *Predict*
`p iff q` at `x = 3`, at `x = 1` and at `x = -3`.

```scala mdoc:passthrough
lesson.show("p := x^2 - 4 >= 0", "q := abs(x) >= 2", "x := 3", "p iff q", "x := 1", "p iff q",
            "x := -3", "p iff q", "unset x", "unset p", "unset q")
```

At 3 and at -3 both comparisons are true. At 1 both are false. Either way they agree, so the
biconditional is true. Does that prove it for every `x`? No: trying values is not a proof. The
book gives the proof.

**Your turn.**

1. *By hand, then check.* Take ADS's `p`, `q` and `r` from the last cycle, all three true. Find
   `(p and q) implies r`, `p implies (not q or not r)` and `not q implies not p`. (ADS 3.1,
   exercise 3, items 3, 5 and 6.)
2. *With the tool.* `f` is `x > 2 implies x² > 4`, and `g` is its converse,
   `x² > 4 implies x > 2`. Evaluate both at `x = 3`, `x = 1` and `x = -3`. Which one fails, and
   where?
3. *Explain why.* MCS calls "if Goldbach's Conjecture is true, then `x² ≥ 0` for every real
   number `x`" true. Nobody knows whether the conjecture is true. Why is the implication true
   anyway?

Exercise 3 needs only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Exercises 1
and 2 open with `p`, `q` and `r` bound to `true`, and with `f` and `g` defined:

```scala mdoc:passthrough
lesson.prepare("p := true", "q := true", "r := true", "f := x > 2 implies x^2 > 4",
               "g := x^2 > 4 implies x > 2")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** True, false, true. `p and q` and `r` are true, so the first is true. `not q or not r` is
false, so the second has a true hypothesis and a false conclusion. `not q` is false, so the third
has a false hypothesis.

```scala mdoc:passthrough
lesson.show("(p and q) implies r", "p implies (not q or not r)", "not q implies not p",
            "unset p", "unset q", "unset r")
```

**2.** The converse `g` fails at `x = -3`, and `f` holds at all three values. At 3 both sides are
true, and at 1 both are false. At -3, `x² > 4` is true and `x > 2` is false. That is the one case
that makes an implication false. `f` is true for every `x`, because `x > 2` forces `x² > 4`. `g`
is not.

```scala mdoc:passthrough
lesson.show("x := 3", "f", "g", "x := 1", "f", "g", "x := -3", "f", "g", "unset x", "unset f",
            "unset g")
```

**3.** Its conclusion is true, and an implication with a true conclusion is true whatever its
hypothesis is. The only false case needs a false conclusion. Let's bind `q` to `true` and leave `p`
free. Leonardo answers `true` at once, because no value of `p` could change it.

```scala mdoc:passthrough
lesson.show("q := true", "p implies q", "unset q")
```

</details>

## Where the habit fails

In arithmetic you read `2 + 3·4` as `2 + (3·4)` without thinking. The connectives have an order
of their own. `not` binds tightest, then `and`, then `xor`, then `or`, then `implies`, and `iff`
binds loosest. A chain of `implies` groups to the right. A habit from speech gets this wrong: it
reads "not p and q" as "not both".

How can you see how Leonardo read a line? `pretty on` writes a formula with only the brackets it
needs, so it echoes these lines as you typed them. `pretty off` writes every bracket, and that
shows the reading. *Predict* each reading.

```scala mdoc:passthrough
lesson.show("pretty off", "not p and q", "p or q and r", "p implies q implies r", "p iff q implies r",
            "not (p and q)", "pretty on")
```

`not p and q` is `(not p) and q`, which is not `not (p and q)`. With `p` and `q` both false, the
two differ:

```scala mdoc:passthrough
lesson.show("p := false", "q := false", "not p and q", "not (p and q)", "unset p", "unset q")
```

**When you mean "not both", write the brackets.**

## Recall

Close this page and write down, without looking:

1. what a proposition is;
2. when `p or q`, `p xor q` and `p implies q` are false;
3. how to write the biconditional in Leonardo, and two formulas that say the same;
4. the order in which the connectives bind.

<details markdown="1">
<summary>Compare with</summary>

1. A statement that is either true or false.
2. `p or q` is false only when both are false. `p xor q` is false when both have the same value.
   `p implies q` is false only when `p` is true and `q` is false.
3. `p iff q`. It says the same as `(p implies q) and (q implies p)` and as `not (p xor q)`.
4. `not`, then `and`, `xor`, `or`, `implies`, and `iff` last. `implies` groups to the right.

</details>

## Mixed practice

1. "If 432,802 is a multiple of 4, then 432,802 is even." Name its two simple propositions, find
   their truth values, and decide whether the implication is true. (ADS 3.1, exercise 2, item 2.)
2. With `p` true and `q` false, evaluate "not both `p` and `q`" and "neither `p` nor `q`".
3. For which values of `p` and `q` is `p implies q` true and `q implies p` false?
4. Show that `(p implies q) implies p` is false whenever `p` is false, whatever `q` is.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
that is quicker.

<details markdown="1">
<summary>Solutions</summary>

**1.** The implication is true. `p` is "432,802 is a multiple of 4", which is false. `q` is
"432,802 is even", which is true. Exact division shows both: 432,802 / 4 is not a whole number,
and 432,802 / 2 is. A false hypothesis makes the implication true.

```scala mdoc:passthrough
lesson.show("432802/4", "432802/2", "p := false", "q := true", "p implies q", "unset p", "unset q")
```

**2.** "Not both" is true, and "neither" is false. "Not both" is `not (p and q)`, and `p and q` is
false. "Neither" is `not p and not q`, and `not p` is false.

```scala mdoc:passthrough
lesson.show("p := true", "q := false", "not (p and q)", "not p and not q", "unset p", "unset q")
```

**3.** Only for `p` false and `q` true. `q implies p` is false only when `q` is true and `p` is
false. There `p implies q` has a false hypothesis, so it is true.

```scala mdoc:passthrough
lesson.show("p := false", "q := true", "p implies q", "q implies p", "unset p", "unset q")
```

**4.** With `p` false, `p implies q` has a false hypothesis, so it is true. The outer implication
then has a true hypothesis and the false conclusion `p`, so it is false. Let's bind `p` to `false`
and leave `q` free. Leonardo answers `false`, and no value of `q` could change that:

```scala mdoc:passthrough
lesson.show("p := false", "(p implies q) implies p", "unset p")
```

</details>

## More practice

ADS's exercises at the end of
[section 3.1](https://discretemath.org/ads/s-propositions-logic-operators.html) (subsection
3.1.3), exercises 1 to 3. forall x,
[chapter 5](https://forallx.openlogicproject.org/html/Ch5.html), practice exercises A, C and E.

## Next

So far you have checked one combination of values at a time. [BL 02](../02/) lists every
combination at once, in a truth table, and Leonardo writes the whole table in one line.

## Sources and licence

This lesson adapts Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MIT;
[LibreTexts edition](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29),
CC BY-NC-SA 4.0), and is shared under the same licence. Its worked examples take their
propositions from section 3.1: the cake and the ice cream, the moon and the cheddar, the flying
pigs, `2 + 3 = 5`, `x² - 4 ≥ 0` IFF `|x| ≥ 2`, and, in an exercise, the implication about
Goldbach's Conjecture. Exercise 1 of each cycle and mixed practice 1 come from Doerr and
Levasseur, *Applied Discrete Structures* (CC BY-NC-SA 3.0,
[discretemath.org/ads](https://discretemath.org/ads/index-ads.html)), section 3.1, exercises 2
and 3. Exercise 3 of the first cycle comes from Magnus, Button, Trueman and Zach, *forall x:
Calgary* (CC BY 4.0, [forallx.openlogicproject.org](https://forallx.openlogicproject.org/)),
chapter 5: the exclusive or of section 5.3, on which practice exercises I build. **Changes:** the
computations are done with Leonardo; the ADS exercises ask for truth values only; the
biconditional is checked at chosen values of `x`; and the prose is this course's own. No passage
of any book is reproduced. The warm-up and the remaining exercises are the course's own. The comic
is the course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
