---
title: "BL 06 - Validity and satisfiability"
permalink: /bl/06/
nav_order: 6
parent: "BL - Binary Logic"
grand_parent: "Reasoning"
---

# BL 06 - Validity and satisfiability

**Goal:** after this lesson you can decide from a truth table whether a formula is a tautology,
satisfiable or unsatisfiable, test an argument as one implication, and say why the table stops
being a practical test when a formula has many names.

**Before you start**

- **Prerequisites:** [BL 03](../03/), for equivalence and the truth table of an `xor`, and
  [BL 05](../05/), for normal forms.
- **Study first:** Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MCS),
  [section 3.3, Equivalence and Validity](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.03%3A_Equivalence_and_Validity),
  and [section 3.5, The SAT Problem](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.05%3A_The_SAT_Problem).
- **Alternatives:** Magnus, Button, Trueman and Zach, *forall x: Calgary*,
  [chapter 12, Semantic concepts](https://forallx.openlogicproject.org/html/Ch12.html), is the main
  alternative, and it also treats arguments. Section 11.2 of
  [chapter 11](https://forallx.openlogicproject.org/html/Ch11.html) explains the size of a complete
  table. Doerr and Levasseur, *Applied Discrete Structures* (ADS), covers the same ground in
  [section 3.3, Equivalence and Implication](https://discretemath.org/ads/s-equivalence-implication.html),
  subsections 3.3.1 to 3.3.3.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:** no new command.
[`truth`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#simplification--truth-tables) is
the instrument throughout.
[`implies`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives) turns an argument
into one formula, and [`:=` and `unset`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment)
evaluate a formula on one row.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. A formula over `p` and `q` is false only on the row `p` true, `q` false. Write its full CNF
   and its full DNF. (BL 05.)
2. `dnf` turned `(p or q) and (not p or r)` into three `and`-terms, though two are enough. Is
   its answer wrong? (BL 05.)
3. How do you test in Leonardo whether `not (p and q)` and `not p or not q` are equivalent, and
   what does the table show? (BL 03.)

<details markdown="1">
<summary>Answers</summary>

1. The full CNF is `not p or q`: one term for the one false row, with its literals flipped. The
   full DNF is `(not p and not q) or (not p and q) or (p and q)`, with one term for each true
   row. Both are `p implies q`.
2. No. The answer is equivalent to the formula, and that is all that `dnf` promises. Its answer
   is not always the shortest form. Here the third term is redundant.
3. `equivalent(not (p and q), not p or not q)` answers `true`, and the table of their `xor` is
   `false` on every row. This is De Morgan's law.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

You can ask two questions of any formula. Is it true whatever its names stand for? And can it be
true at all? A formula that passes the first test is a law of logic, and the same test decides
whether an argument is valid. The second question asks whether a list of requirements can all be
met at once: a timetable, a circuit, a set of specifications. You read both answers off the truth
table, and both get hard when the table gets large.

Think of the truth table as a hotel, with one room for each row. A formula switches the light on
in the rooms where it is true. An inspector goes from room to room. If every room is lit, the
formula is a *tautology*. One lit room is enough for the formula to be *satisfiable*. If the whole
hotel is dark, the formula is *unsatisfiable*. An argument fails if a single room has every
premise lit and the conclusion dark. Every new name adds a wing as big as the whole hotel, so the
inspector's round doubles each time.

![Two panels. Left: a stick-figure inspector with a torch and a clipboard stands in front of a small hotel with eight doors, all lit, and says: eight rooms, all lit, it is a tautology. Right: the inspector looks up at a hotel tower with rows and rows of windows; a sign reads ten names, 1024 rooms; the inspector says: and one dark room would spoil it. The caption says that every row of the table is a room; a tautology is lit in every room, a satisfiable formula in at least one; an argument fails if one room has every premise lit and the conclusion dark; and each new name doubles the hotel.](BL%20-%2006%20-%20Comic.svg)

The lesson has two cycles. The first covers tautologies and satisfiable formulas. The second
covers arguments, which we test as one implication. A last section counts the rooms.

## Tautologies and satisfiable formulas

**Read:** MCS,
[section 3.3](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.03%3A_Equivalence_and_Validity),
the subsection "Validity and Satisfiability". Study it before going on.

**Key idea.**

- A formula is a *tautology* when it is true on every row of its truth table. MCS calls it
  *valid*. A formula is *satisfiable* when it is true on at least one row. It is *unsatisfiable*,
  or a contradiction, when it is true on none.
- Leonardo has no command for either question. You print the table and read the result column.
- `f` is a tautology exactly when `not f` is unsatisfiable. `f` is satisfiable exactly when
  `not f` is not a tautology.
- `f` and `g` are equivalent exactly when `f xor g` is unsatisfiable. Then the table of `f xor g`
  is `false` on every row, which is the test of BL 03 that `equivalent` makes. MCS says the same
  with its biconditional: `f` and `g` are equivalent when `f iff g` is valid.
- **The usual trap: "not a tautology" does not mean "unsatisfiable".** Most formulas are neither.
  They are true on some rows and false on others.

**Worked example.** First, switch on the two settings that every page of this course starts
with. One is exact arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).
The other is the stacked display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)),
which also writes a formula with only the brackets it needs.

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

What does a formula look like when it is true on every row? MCS names `P or not P` as the
simplest valid formula. It also states that implication is transitive, with a valid formula in
three names. *Predict* both result columns.

```scala mdoc:passthrough
lesson.show("truth p or not p", "truth ((p implies q) and (q implies r)) implies (p implies r)")
```

Every row is `true` in both tables, so both formulas are tautologies.

Now a formula that is not always true. MCS section 3.5 asks whether a formula of four `or`-terms
joined by `and` is satisfiable. *Predict* on which rows it is true. `:=` names the formula
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), and the header of its table shows
the name. The part to read is the result column, on the right.

```scala mdoc:passthrough
lesson.show("f := (p or q or r) and (not p or not q) and (not p or not r) and (not r or not q)",
            "truth f")
```

It is satisfiable, on three rows of eight. The first term asks for at least one true name. The
other three forbid two true names at once. So on every true row, exactly one name is true.

Can a formula have no true row at all? Adding `not p` and `not q` to `p or q`, as in ADS Example
3.3.5, leaves no row. Negating the transitivity tautology also leaves none:

```scala mdoc:passthrough
lesson.show("truth (p or q) and not p and not q",
            "truth not (((p implies q) and (q implies r)) implies (p implies r))")
```

We read equivalence from the table in the same way. MCS section 3.3 compares an implication with
its contrapositive and with its converse. *Predict* the table of `f iff g` and that of `f xor h`:

```scala mdoc:passthrough
lesson.show("f := p implies q", "g := not q implies not p", "h := q implies p",
            "truth f iff g", "truth f xor h")
```

`f iff g` is a tautology, so the contrapositive is equivalent to the implication. `f xor h` is
satisfiable. Its two true rows are exactly the rows where the implication and its converse
disagree.

**Your turn.**

1. *By hand, then check.* Is `q implies (p or q)` a tautology? (ADS, Example 3.3.3.)
2. *With the tool.* Classify `f = (p implies q) and (p implies not q)`,
   `g = (p implies q) and p and not q` and `h = (p and q) or not p or not q`. Is each a
   tautology, a satisfiable formula that is not a tautology, or an unsatisfiable formula?
3. *Explain why.* If `f` is satisfiable, must `not f` be unsatisfiable? Give an example.

Exercises 1 and 3 need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
Exercise 2 opens with the three formulas defined:

```scala mdoc:passthrough
lesson.prepare("f := (p implies q) and (p implies not q)", "g := (p implies q) and p and not q",
               "h := (p and q) or not p or not q")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** Yes. An implication is false only when its premise is true and its conclusion is false.
Here the premise is `q`, and `q` true makes `p or q` true:

```scala mdoc:passthrough
lesson.show("truth q implies (p or q)")
```

**2.** `f` is satisfiable but not a tautology, `g` is unsatisfiable, and `h` is a tautology.
`f` is true exactly when `p` is false: with `p` true, it would need both `q` and `not q`. `g`
asks for `p` and `p implies q`, which together give `q`. But `g` also asks for `not q`. By De
Morgan's law, `h` is `(p and q) or not (p and q)`: a formula or its negation.

```scala mdoc:passthrough
lesson.show("truth f", "truth g", "truth h")
```

**3.** No. `p` is satisfiable, and so is `not p`. What does hold is the statement of the key
idea: `f` is satisfiable exactly when `not f` is not a tautology. A formula and its negation are
both satisfiable whenever the formula is true on some rows and false on others.

</details>

## Arguments

**Read:** forall x, [chapter 12](https://forallx.openlogicproject.org/html/Ch12.html), sections
12.4 to 12.6. MCS has no section on arguments, so for them we follow forall x. Study these
sections before going on.

**Key idea.**

- An *argument* is a list of premises and a conclusion. It is *valid* when no row makes every
  premise true and the conclusion false. A row that does is a *counterexample*.
- **So an argument is valid exactly when `(premises joined by and) implies conclusion` is a
  tautology.** The false rows of that implication are precisely the counterexamples. forall x
  12.6 states this for one premise. Joining the premises by `and` makes them one.
- Validity is about form, not about whether the premises are true. When the premises can never be
  true together, no row is a counterexample. Then the argument is valid whatever its conclusion.
- The usual trap is to read an implication backwards. From `p implies q` and `q`, nothing follows
  about `p`.

**Worked example.** Here are two arguments with the premise `p implies q`. *Modus ponens* adds
the premise `p` and concludes `q`. *Affirming the consequent* adds `q` and concludes `p`.
*Predict* which one has a counterexample.

```scala mdoc:passthrough
lesson.show("truth (p and (p implies q)) implies q", "truth (q and (p implies q)) implies p")
```

Modus ponens is valid. Affirming the consequent is not: the row `p` false, `q` true is a
counterexample. Let's look at that row on its own. Binding the names evaluates the formulas on
that one row, as in BL 01. Then `unset` frees the names again, so that later formulas stay
symbolic ([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)):

```scala mdoc:passthrough
lesson.show("p := false", "q := true", "q and (p implies q)", "p",
            "(q and (p implies q)) implies p", "unset p", "unset q")
```

Both premises are true, and the conclusion is false. In words: if it rains, the street is wet.
The street is wet, yet it need not have rained.

A valid argument from forall x 12.4 has the premises `not L implies (J or L)` and `not L`, and
they entail `J`. We write `p` for `L` and `q` for `J`:

```scala mdoc:passthrough
lesson.show("truth ((not p implies (q or p)) and not p) implies q")
```

Why are there no brackets around `not p`? `not` binds tighter than `implies`, so
`not p implies (q or p)` needs no more brackets.

**Your turn.**

1. *By hand, then check.* *Modus tollens* has the premises `p implies q` and `not q`, and the
   conclusion `not p`. Is it valid?
2. *With the tool.* `h` is the `and` of the premises `p or q`, `p implies r` and `q implies r`.
   Is the argument from them to `r` valid? Is the argument from them to `p` valid? Give any
   counterexample.
3. *Explain why.* An argument has the premises `p` and `not p`. Why is it valid whatever its
   conclusion?

Exercises 1 and 3 need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
Exercise 2 opens with `h` defined:

```scala mdoc:passthrough
lesson.prepare("h := (p or q) and (p implies r) and (q implies r)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** Yes. A counterexample would need `not p` false, so `p` true. Then `p implies q` makes `q`
true, which contradicts the premise `not q`:

```scala mdoc:passthrough
lesson.show("truth ((p implies q) and not q) implies not p")
```

**2.** The argument to `r` is valid, and the argument to `p` is not. The row `p` false, `q` true,
`r` true is a counterexample. The first argument is reasoning by cases: either `p` or `q` holds,
and each leads to `r`. The second fails because the case `q` reaches `r` without `p`.

```scala mdoc:passthrough
lesson.show("truth h implies r", "truth h implies p")
```

**3.** `p and not p` is false on every row. So no row makes both premises true, and no row can be
a counterexample. An implication with a false premise is true, so the table is all `true` for
any conclusion. Here the conclusion is `q`:

```scala mdoc:passthrough
lesson.show("truth (p and not p) implies q")
```

</details>

## Where the habit fails

The habit of this course is to print the table and read it. How long can that habit last?
**Read:** MCS,
[section 3.5](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.05%3A_The_SAT_Problem),
which shows why it cannot last.

Each name can be `true` or `false`, so each new name doubles the rows: `n` names give `2ⁿ`. Three
names give 8 rows, and four give 16. Ten names give 1024. Sixteen names, the most that `truth`
accepts, give 65 536. A hundred names give about `1.3 × 10³⁰` rows. At a billion rows a second,
checking them would take about three thousand times the age of the universe.

Here is a table with four names, already 16 rows long. *Predict* how many rows are true.

```scala mdoc:passthrough
lesson.show("truth (p or q) and (r or s) and not (p and r) and not (q and s)")
```

Two rows of sixteen are true. **The two questions of this lesson are not equally hard.**
To show that a formula is satisfiable, one row is enough. Anyone can check that row by binding the
names:

```scala mdoc:passthrough
lesson.show("p := false", "q := true", "r := true", "s := false",
            "(p or q) and (r or s) and not (p and r) and not (q and s)",
            "unset p", "unset q", "unset r", "unset s")
```

What about showing that a formula is unsatisfiable, or a tautology? Then you must check every
row, or find some cleverer argument. Deciding satisfiability is the *SAT problem*. Programs called
SAT solvers find a true row of formulas with millions of names. Yet nobody knows a method that is
fast on every formula. Whether one exists is the P versus NP question, which MCS section 3.5
describes. A formula is a tautology exactly when its negation is unsatisfiable, so validity is
exactly as hard.

## Recall

Close this page and write down, without looking:

1. what a tautology, a satisfiable formula and an unsatisfiable formula are, read off a table;
2. how satisfiability tests equivalence;
3. when an argument is valid, and how to test it with one formula;
4. why a truth table stops being a practical test as the names grow.

<details markdown="1">
<summary>Compare with</summary>

1. A tautology is `true` on every row, a satisfiable formula on at least one, and an
   unsatisfiable formula on none.
2. `f` and `g` are equivalent exactly when `f xor g` is unsatisfiable. In other words, they are
   equivalent when `f iff g` is a tautology.
3. An argument is valid when no row makes every premise true and the conclusion false. In other
   words, it is valid when `(premises joined by and) implies conclusion` is a tautology. A false
   row of that implication is a counterexample.
4. Each name doubles the rows, so `n` names give `2ⁿ`. One true row proves satisfiability, but
   unsatisfiability and validity need every row.

</details>

## Mixed practice

1. Is `(p implies q) or (q implies p)` a tautology, satisfiable but not a tautology, or
   unsatisfiable?
2. Is the argument with premises `p implies q`, `q implies r` and `not r`, and conclusion
   `not p`, valid?
3. Are `p implies (q implies r)` and `(p and q) implies r` equivalent? Test it by
   satisfiability.
4. MCS notes that a system can meet a set of specifications only if the `and` of the
   specifications is satisfiable. Can `p implies q`, `q implies not r`, `r or p` and `not q` all
   hold at once? How?
5. Why is a formula unsatisfiable exactly when its full DNF has no terms, and a tautology
   exactly when its full CNF has none? (BL 05.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), and on paper where
the tables are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** It is a tautology. If `q` is true, the first implication is true. If `q` is false, the
second one is true. Material implication does not ask whether the two statements have anything to
do with each other.

```scala mdoc:passthrough
lesson.show("truth (p implies q) or (q implies p)")
```

**2.** It is valid. `not r` and `q implies r` rule out `q`, and then `p implies q` rules out `p`.
This is modus tollens, used twice.

```scala mdoc:passthrough
lesson.show("truth ((p implies q) and (q implies r) and not r) implies not p")
```

**3.** Yes. Both are false on the single row `p` true, `q` true, `r` false, so their `xor` is
unsatisfiable:

```scala mdoc:passthrough
lesson.show("f := p implies (q implies r)", "g := (p and q) implies r", "truth f xor g")
```

**4.** Yes, in exactly one way: `p` false, `q` false, `r` true. `not q` and `p implies q` force
`p` false. Then `r or p` forces `r` true. Finally, `q implies not r` holds because `q` is false.

```scala mdoc:passthrough
lesson.show("truth (p implies q) and (q implies not r) and (r or p) and not q")
```

**5.** The full DNF has one term for each true row. So it has no terms exactly when there is no
true row, that is, when the formula is unsatisfiable. The full CNF has one term for each false
row. So it has none exactly when there is no false row, and then the formula is a tautology. That
is why `dnf(p and not p)` answered `false` and `cnf(p or not p)` answered `true` in BL 05.

</details>

## More practice

- forall x, [chapter 12](https://forallx.openlogicproject.org/html/Ch12.html), practice
  exercises. Exercises D, items 1 to 6, are on tautologies and contradictions. Exercises G, items
  1 to 5, are on joint satisfiability: join the sentences by `and`. Exercises C, items 1 to 5, and
  I, items 1 to 4, are on the validity of arguments. Write each `↔` as `iff`.
- ADS, [section 3.3](https://discretemath.org/ads/s-equivalence-implication.html), exercises 3
  and 7.

## Next

[BL 07A](../07a/) moves from formulas on paper to formulas in hardware. It covers bits, the gates
that compute the connectives, and the circuits that add bits. There you will describe gates with
the words of this lesson: tautology, satisfiable and unsatisfiable.

## Sources and licence

This lesson adapts Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MIT;
[LibreTexts edition](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29),
CC BY-NC-SA 4.0), and is shared under the same licence. Its worked examples take some formulas
from section 3.3: the valid formula `P or not P`, the transitivity of implication, and the
implication compared with its contrapositive and its converse. They take the formula of four
`or`-terms from section 3.5. Mixed practice 4 follows the remark on specifications in section
3.3. The contradiction of Example 3.3.5 and the tautology of exercise 1 in the first cycle
(Example 3.3.3) come from Doerr and Levasseur, *Applied Discrete Structures* (CC BY-NC-SA 3.0,
[discretemath.org](https://discretemath.org/ads/)). The entailment of section 12.4 comes from
Magnus, Button, Trueman and Zach, *forall x: Calgary* (CC BY 4.0,
[forallx.openlogicproject.org](https://forallx.openlogicproject.org/)). **Changes:** the
variables are renamed `p`, `q`, `r`, and the computations are done with Leonardo. The treatment
of arguments as one implication, the row counts and the four-name example are the course's own,
and so is the prose. No passage of any book is reproduced. The warm-up and the remaining
exercises are the course's own. The comic is the course's own, set in Comic Neue (SIL Open Font
License 1.1).

*Checked against Leonardo 3.9.0.*
