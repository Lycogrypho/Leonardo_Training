---
title: "BL 05 - Normal forms"
permalink: /bl/05/
nav_order: 5
parent: "BL - Binary Logic"
grand_parent: "Reasoning"
---

# BL 05 - Normal forms

**Goal:** after this lesson you can rewrite any formula as an `or` of `and`-terms or as an `and`
of `or`-terms, from its truth table, by the laws and with `dnf` and `cnf`, and check every answer
with `equivalent`.

**Before you start**

- **Prerequisites:** [BL 03](../03/), for the laws and for testing equivalence with
  `equivalent`, and [BL 04](../04/), for `simplify`.
- **Study first:** Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MCS),
  [section 3.4, The Algebra of Propositions](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions).
  Read the subsection "Propositions in Normal Form". In "Proving Equivalences", read the
  conversion of equation (3.4.10) to disjunctive form.
- **Alternatives:** Doerr and Levasseur, *Applied Discrete Structures* (ADS),
  [section 13.6, Boolean Expressions](https://discretemath.org/ads/s-boolean-expressions.html).
  ADS calls the full disjunctive form the minterm normal form (Definitions 13.6.3 and 13.6.4,
  Example 13.6.10). Magnus, Button, Trueman and Zach, *forall x: Calgary*,
  [chapter 45, Normal forms](https://forallx.openlogicproject.org/html/Ch45.html).
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen minutes for the warm-up, the recall and the mixed practice.

**You will use:** [`dnf` and `cnf`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives),
which are new in this lesson. You also use
[`truth`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#simplification--truth-tables),
and [`equivalent`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives) to check
every answer as in BL 03. From BL 04 comes
[`simplify`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#simplification--truth-tables).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. What does `simplify` answer for `p or (p and q)`? And for `not (p and q)`? (BL 04.)
2. Which law rewrites `not (p and q)`, and what does it give? (BL 03.)
3. How do you check in Leonardo that `p implies q` and `not q implies not p` are equivalent, and
   what must the table show? (BL 03.)

<details markdown="1">
<summary>Answers</summary>

1. `p` for the first, by absorption. The second comes back as written, because `simplify` does
   not apply De Morgan's law where it adds `not`s.
2. De Morgan's law for `and`. It makes `not (p and q)` equivalent to `not p or not q`.
3. `equivalent(p implies q, not q implies not p)` answers `true`, and the table of their `xor` is
   `false` on every row. An implication is equivalent to its contrapositive.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

How do you compare two formulas that are written very differently? One formula can be written in
endlessly many equivalent ways. A *normal form* is a standard shape that every formula can be
brought to. Once two formulas have the same shape, you can put them side by side.

There are two normal forms. An `or` of `and`-terms is the *disjunctive* form, and an `and` of
`or`-terms is the *conjunctive* form. The first lists the ways the formula can be true. The second
lists conditions that must all hold. That is the shape the satisfiability methods of
[BL 06](../06/) start from. Read as a circuit of the gates of [BL 07A](../07a/), either form has
only two layers: `and` gates feeding one `or` gate, or `or` gates feeding one `and` gate.

Think of a formula as a mail filter. Each row of its truth table is a message that arrives with
one particular choice of `true` and `false`. The full disjunctive form is an *allowlist*. It has
one line for each row that gets through, and a message that matches any line is delivered. The
full conjunctive form is a *blocklist*. It has one rule for each row that stays out, and a message
is delivered only if no rule stops it. The two lists differ in length, never in which messages
reach the inbox. In the same way, the two forms differ in length, never in their truth table.

![Two panels. Left: a stick-figure mail clerk beside a mailbox labelled inbox holds a card headed allow, with the lines p, q, r; p, q, not r; and p, not q, r; an envelope waits beside the clerk, who says that a message matching any one line gets through. Right: the same clerk points at a board headed block, with the lines p, not q, not r; not p, q, r; not p, q, not r; and more; an envelope lies below it, and the clerk says that a message matching a line there stays out. The caption says that the full DNF is an allowlist, one line for each true row; the full CNF is a blocklist, one clause for each false row; and the two lists differ in length, never in which messages arrive.](BL%20-%2005%20-%20Comic.svg)

The lesson has two cycles. The first reads normal forms off a truth table. The second reaches them
by the laws, which `dnf` and `cnf` carry out. A last section shows that the answers of `dnf` and
`cnf` are correct but not always the shortest.

## Normal forms from a truth table

**Read:** MCS,
[section 3.4](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions),
the subsection "Propositions in Normal Form". Study it before going on.

**Key idea.**

- A *literal* is a name or its negation: `p`, `not q`. A disjunctive form is an `or` of
  `and`-terms of literals. A conjunctive form is an `and` of `or`-terms of literals.
- MCS keeps the words "disjunctive normal form" for a disjunctive form in which every `and`-term
  contains every name. This course calls that the *full DNF*, and the matching conjunctive one the
  *full CNF*. Plain DNF and CNF, as in Leonardo, mean any disjunctive or conjunctive form.
- Each true row gives the `and`-term that is true on that row alone. The term has the name where
  the row has `true`, and `not` the name where it has `false`. The `or` of these terms is the full
  DNF.
- Each false row gives the `or`-term that is false on that row alone, with every literal flipped.
  For example, the row with `p` true and `q` false gives `not p or q`. The `and` of these terms is
  the full CNF. So every formula has both forms (MCS, Theorem 3.4.3).
- **The usual trap is to build the CNF's terms from the false rows without flipping the
  literals.** Note also the order of the rows. MCS lists them from all `true` down, and Leonardo
  from all `false` up. They are the same rows, in the opposite order.

**Worked example.** First, switch on the two settings that every page of this course starts
with. One is exact arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).
The other is the stacked display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)),
which also writes a formula with only the brackets it needs.

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start from MCS's running example, equation (3.4.2), `A and (B or C)`. Here we write it with
`p`, `q` and `r`. On which rows is it true? *Predict* them before you open the block.

```scala mdoc:passthrough
lesson.show("truth p and (q or r)")
```

Three rows are true: the last three here, and the first three in MCS. Each gives one `and`-term,
and their `or` is the full DNF of MCS equation (3.4.3). A formula over unbound names stays a
formula ([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)), so you can give it a name
with `:=` ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). Then `equivalent`
checks the two, as in BL 03:

```scala mdoc:passthrough
lesson.show("f := p and (q or r)", "g := (p and not q and r) or (p and q and not r) or (p and q and r)",
            "equivalent(f, g)")
```

The full DNF is equivalent to `f`. What about the five false rows? They give the full CNF that
MCS writes a little further on. For instance, the row with `p` true and `q` and `r` false gives
`not p or q or r`:

```scala mdoc:passthrough
lesson.show("h := (p or q or r) and (p or q or not r) and (p or not q or r) and (p or not q or not r) and (not p or q or r)",
            "equivalent(f, h)")
```

One form has three terms and the other has five, yet they are the same formula. They are the
allowlist and the blocklist of the same filter.

**Your turn.**

1. *By hand, then check.* Write the full DNF of `p xor q` from its truth table, and check it with
   `equivalent`.
2. *With the tool.* Print the truth table of `f = (p implies q) and (q implies r)`, write its
   full DNF and its full CNF, and check both.
3. *Explain why.* A formula over three names is true on exactly three rows. How many terms does
   its full DNF have, and how many does its full CNF have? Why must the two numbers add up to
   eight?

Exercises 1 and 3 need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
Exercise 2 opens with `f` defined:

```scala mdoc:passthrough
lesson.prepare("f := (p implies q) and (q implies r)")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The full DNF is `(p and not q) or (not p and q)`. `p xor q` is true on two rows: `p` true
with `q` false, and the reverse. Each row gives one term:

```scala mdoc:passthrough
lesson.show("truth p xor q", "equivalent(p xor q, (p and not q) or (not p and q))")
```

**2.** Both forms have four terms. The true rows are `false false false`, `false false true`,
`false true true` and `true true true`, and they give the full DNF. The other four rows are false.
Each of them gives one `or`-term with its literals flipped:

```scala mdoc:passthrough
lesson.show("truth f",
            "g := (not p and not q and not r) or (not p and not q and r) or (not p and q and r) or (p and q and r)",
            "equivalent(f, g)",
            "h := (p or not q or r) and (not p or q or r) and (not p or q or not r) and (not p or not q or r)",
            "equivalent(f, h)")
```

**3.** The full DNF has three terms and the full CNF has five. Three names give `2 × 2 × 2 = 8`
rows. Each row is either true, and gives a term of the DNF, or false, and gives a term of the
CNF, never both. A formula true on every row has a full DNF of eight terms, and no false row to
build a CNF term from.

</details>

## Normal forms by the laws, and with `dnf` and `cnf`

**Read:** MCS,
[section 3.4](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions),
the subsection "Proving Equivalences", in particular the conversion of (3.4.10) and
Theorem 3.4.4. Study it before going on.

**Key idea.**

- Three steps bring any formula to a normal form without its truth table (MCS, Theorem 3.4.4).
  First, remove `implies` and `xor`: `p implies q` is `not p or q`, and `p xor q` is
  `(p and not q) or (not p and q)`. Second, push every `not` down to the names, by De Morgan's
  laws and double negation. Last, distribute: `and` over `or` for a DNF, `or` over `and` for a
  CNF.
- The result is usually not full. A term without `r` becomes full if you `and` it with
  `r or not r` and distribute once more. That is what MCS does at the end.
- `dnf(f)` and `cnf(f)` carry out the three steps. Their answers are equivalent to `f`, so
  `equivalent(f, dnf(f))` and `equivalent(f, cnf(f))` are `true`. But the answers are neither
  full nor always the shortest.
- **The usual trap: distributing multiplies terms.** An `and` of `n` two-literal `or`-terms
  becomes an `or` of `2ⁿ` `and`-terms.

**Worked example.** MCS converts equation (3.4.10), `not ((A and B) or (A and C))`, by hand.
De Morgan's law for `or`, and then for `and`, gives `(not p or not q) and (not p or not r)`. This
is equation (3.4.11), and it is already a CNF. Distributing and removing the repeated `not p`
gives `not p or (not q and not p) or (not p and not r) or (not q and not r)`, equation (3.4.12).
*Predict* what `dnf` and `cnf` answer.

```scala mdoc:passthrough
lesson.show("f := not ((p and q) or (p and r))", "dnf(f)", "cnf(f)")
```

`cnf` gives (3.4.11) exactly. `dnf` gives the four terms of (3.4.12), in another order. Do you
have to type these answers again to check them? No: `equivalent` accepts the calls themselves, so
it checks each answer against `f` directly:

```scala mdoc:passthrough
lesson.show("equivalent(f, dnf(f))", "equivalent(f, cnf(f))")
```

Four terms are more than we need. Every term that contains `not p` is absorbed by the term
`not p` itself. Absorption is a step that `simplify` takes on its own (BL 04):

```scala mdoc:passthrough
lesson.show("simplify dnf(f)")
```

MCS goes the other way, and pads every term to all three names. Its final sorted DNF has five
terms. Why five? They are the five false rows of `p and (q or r)` from the first cycle. Formula
(3.4.10) is the negation of (3.4.1), and (3.4.1) is equivalent to (3.4.2) by the distributive
law, MCS Theorem 3.4.1. The true rows of a negation are the false rows of the formula.

**Your turn.**

1. *By hand, then check.* Bring `p implies (q and r)` to a CNF by the three steps, and check your
   answer with `equivalent`.
2. *With the tool.* Find `dnf` and `cnf` of `f = (p implies q) implies r`, and check each with
   `equivalent`. Then obtain the DNF by hand from the three steps.
3. *Explain why.* `cnf((p and q) or (r and s))` has four `or`-terms. Why four? How many would an
   `or` of three `and`-pairs over six different names give?

Exercises 1 and 3 need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).
Exercise 2 opens with `f` defined:

```scala mdoc:passthrough
lesson.prepare("f := (p implies q) implies r")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The CNF is `(not p or q) and (not p or r)`. Removing `implies` gives
`not p or (q and r)`. There is no `not` to push. Distributing `or` over `and` (MCS,
Theorem 3.4.2) gives the two terms. `cnf` agrees:

```scala mdoc:passthrough
lesson.show("cnf(p implies (q and r))", "equivalent(p implies (q and r), (not p or q) and (not p or r))")
```

**2.** The DNF is `(p and not q) or r`, and the CNF is `(p or r) and (not q or r)`. By hand,
removing both `implies` gives `not (not p or q) or r`. De Morgan's law and double negation turn
`not (not p or q)` into `p and not q`, and the result is already a DNF. Distributing `or` over
`and` in it gives the CNF.

```scala mdoc:passthrough
lesson.show("dnf(f)", "cnf(f)", "equivalent(f, dnf(f))", "equivalent(f, cnf(f))")
```

**3.** Each term of the CNF takes one literal from each `and`-pair. Two choices from the first
pair times two from the second make four: `(p or r)`, `(p or s)`, `(q or r)` and `(q or s)`.
Three pairs over six names give `2 × 2 × 2 = 8` terms. Distribution multiplies, as
`(a + b)(c + d)` does in arithmetic:

```scala mdoc:passthrough
lesson.show("cnf((p and q) or (r and s))")
```

</details>

## Where the habit fails

An answer computed by a machine looks final, and it is tempting to take it as the simplest. But
`dnf` does not look for the shortest form. *Predict* how many terms the DNF of
`(p or q) and (not p or r)` needs.

```scala mdoc:passthrough
lesson.show("f := (p or q) and (not p or r)", "dnf(f)", "simplify dnf(f)",
            "g := (p and r) or (q and not p)", "equivalent(f, g)")
```

Two terms are enough. The third, `q and r`, is redundant. Take a row where `q` and `r` are both
true. Either `p` is true, and then `p and r` holds, or `p` is false, and then `q and not p` holds.
A term made this way from two others is called their *consensus*. `simplify` has no rule that
removes it. The full DNF read off the table is longer still:

```scala mdoc:passthrough
lesson.show("truth f",
            "h := (not p and q and not r) or (not p and q and r) or (p and not q and r) or (p and q and r)",
            "equivalent(h, dnf(f))")
```

Four terms, then three, then two, and the same formula each time. **A normal form fixes the
shape, not the length.** Methods that find the shortest two-layer form, such as Karnaugh maps,
lie outside this course.

## Recall

Close this page and write down, without looking:

1. what a disjunctive form and a conjunctive form are, and what makes one full;
2. how to read the full DNF and the full CNF off a truth table;
3. the three steps that bring a formula to a normal form by the laws;
4. what an answer of `dnf` or `cnf` guarantees, and what it does not.

<details markdown="1">
<summary>Compare with</summary>

1. A disjunctive form is an `or` of `and`-terms of literals. A conjunctive form is an `and` of
   `or`-terms of literals. A form is full when every term contains every name.
2. For the full DNF, write one `and`-term for each true row, with each name plain where the row
   has `true` and negated where it has `false`, and join them all by `or`. For the full CNF, write
   one `or`-term for each false row, with the literals flipped, and join them all by `and`.
3. Remove `implies` and `xor`. Push `not` down to the names by De Morgan's laws and double
   negation. Distribute `and` over `or` for a DNF, or `or` over `and` for a CNF.
4. The answer is equivalent to the formula, as `equivalent` confirms. It need not be full, and it
   need not be the shortest form.

</details>

## Mixed practice

1. Write the full DNF of `not (p and q)` from its truth table. Which shorter form from BL 03 is
   it equivalent to?
2. Bring `(p and q) or not r` to a CNF by distributing, and check it with `cnf`.
3. Is `(p or q) and (not p or not q)` a CNF? Which single connective of BL 01 is it equivalent
   to? Check it.
4. What do `dnf(p and not p)` and `cnf(p or not p)` answer? Why can the full DNF of
   `p and not p` not be read off its truth table?
5. `(p and q) or (p and not q)` is a full DNF. Which laws reduce it to `p`, and does `simplify`
   apply them? (BL 04.)

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), and on paper too
where the tables are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The full DNF is `(not p and not q) or (not p and q) or (p and not q)`, with one term for
each of the three true rows. By De Morgan's law, it is equivalent to `not p or not q`.

```scala mdoc:passthrough
lesson.show("truth not (p and q)", "g := (not p and not q) or (not p and q) or (p and not q)",
            "equivalent(not (p and q), g)")
```

**2.** The CNF is `(p or not r) and (q or not r)`. There is nothing to remove and no `not` to
push, so only the last step is left. You distribute `or not r` over both sides of `p and q`
(MCS, Theorem 3.4.2).

```scala mdoc:passthrough
lesson.show("cnf((p and q) or not r)")
```

**3.** Yes, and it is equivalent to `p xor q`. It says that at least one of the two is true, and
not both. `cnf(p xor q)` gives the same two terms, with the literals of the second in the other
order.

```scala mdoc:passthrough
lesson.show("equivalent((p or q) and (not p or not q), p xor q)", "cnf(p xor q)")
```

**4.** They answer `false` and `true`. `p and not p` has no true row, so there is no term to read
off. The `or` of no terms is taken to be `false`, and `false` is the answer. In the same way,
`p or not p` has no false row, and its CNF is `true`.

```scala mdoc:passthrough
lesson.show("dnf(p and not p)", "cnf(p or not p)")
```

**5.** The distributive law turns it into `p and (q or not q)`. Complement turns `q or not q`
into `true`, and identity turns `p and true` into `p`. `simplify` takes these steps as one, the
combining step of BL 04, and answers `p`:

```scala mdoc:passthrough
lesson.show("simplify (p and q) or (p and not q)")
```

</details>

## More practice

- forall x, [chapter 45](https://forallx.openlogicproject.org/html/Ch45.html), practice exercises
  A, items 1 to 6. Write each `↔` as `iff`.
- ADS, [section 13.6](https://discretemath.org/ads/s-boolean-expressions.html), exercise 1(c) and
  exercise 2.

## Next

[BL 06](../06/) reads a truth table for two other questions: is a formula true on every row, and
is it true on any row? It also shows why the table stops being an answer when there are many
names. The conjunctive form you built in this lesson is the shape its methods start from.

## Sources and licence

This lesson adapts Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MIT;
[LibreTexts edition](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29),
CC BY-NC-SA 4.0), and is shared under the same licence. Its worked examples take their formulas
from section 3.4: equations (3.4.2) and (3.4.3), the conjunctive form read off the false rows,
and the conversion of equation (3.4.10) through (3.4.11) and (3.4.12). The exercises for further
practice are cited from Magnus, Button, Trueman and Zach, *forall x: Calgary* (CC BY 4.0,
[forallx.openlogicproject.org](https://forallx.openlogicproject.org/)), and Doerr and Levasseur,
*Applied Discrete Structures* (CC BY-NC-SA 3.0, [discretemath.org](https://discretemath.org/ads/)).
**Changes:** the variables `A`, `B`, `C` are written `p`, `q`, `r`. The computations and the
checks are done with Leonardo. The comparison with `dnf`, `cnf` and `simplify`, and the redundant
consensus term, are the course's own, and so is the prose. No passage of any book is reproduced.
The warm-up and the exercises are the course's own. The comic is the course's own, set in Comic
Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
