---
title: "BL 04 - Simplification"
permalink: /bl/04/
nav_order: 4
parent: "BL - Binary Logic"
grand_parent: "Reasoning"
---

# BL 04 - Simplification

**Goal:** shorten a formula by a chain of algebraic laws, check every step with `equivalent`, and
know which steps Leonardo's `simplify` takes on its own.

**Before you start**

- **Prerequisites:** [BL 02](../02/) and [BL 03](../03/).
- **Study first:** Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MCS),
  [section 3.4, The Algebra of Propositions](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions),
  subsection *Proving Equivalences*: the list of equivalence axioms and the worked rewriting of
  (3.4.10) into (3.4.11) and (3.4.12).
- **Alternatives:** Doerr and Levasseur, *Applied Discrete Structures* (ADS),
  [3.4, The Laws of Logic](https://discretemath.org/ads/s-logic-laws.html), Table 3.4.3, and
  [13.7, A Brief Introduction to Switching Theory and Logic Design](https://discretemath.org/ads/s-logic-design.html),
  Example 13.7.14, where a circuit is simplified by the same laws in the notation of logic
  design.
- **Time:** two sessions of about 25 minutes, ten minutes for "Where the habit fails", and
  fifteen for the warm-up, the recall and the mixed practice.

**You will use:** [`simplify`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#simplification--truth-tables),
and, as in [BL 03](../03/),
[`equivalent`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives) to check each
step.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before opening the answers.

1. Which of `q implies p` and `not q implies not p` is equivalent to `p implies q`?
   ([BL 03](../03/))
2. The table of `f xor g` has exactly one `true` row. What does that row tell you about `f` and
   `g`? ([BL 03](../03/))
3. A shop gives free delivery to members whose order is over £50. With `p` for "is a member"
   and `q` for "the order is over £50", write the condition as a formula. ([BL 02](../02/))

<details markdown="1">
<summary>Answers</summary>

1. `not q implies not p`, the contrapositive. The converse, `q implies p`, is not equivalent.
2. That `f` and `g` are not equivalent: the row is a counterexample, an assignment that gives
   them different values.
3. `p and q`.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

A condition in a program, or a rule on a notice, often grows by patches: a case is added, then
another, until nobody can say at a glance what it allows. The laws of [BL 03](../03/) can shrink
it back. Each law replaces a piece of the formula by an equivalent piece, so the formula gets
shorter while its truth table stays the same. A shorter condition is easier to read, to test and
to get right, which is why MCS 3.2 replaces its program's condition by a simpler equivalent one.

Think of a copy editor shortening a shop's notice. She may cut any words she likes, on one
condition: no customer may get a different answer from the notice after the cut. The kinds of
customer are the rows of the truth table, and `equivalent`, which compares the notice before and
after a cut on every row, is her check that nobody's answer changed. Leonardo's `simplify` is an assistant who
makes the easy cuts alone; the cuts that need a choice are hers.

![Two panels at a shop's notice board. Left: a long notice headed Free delivery lists three cases, members over 50 pounds, members under 50 pounds with a code, and non-members with a code; a stick-figure editor with a red pen strikes out words and asks whether all eight kinds of customer still get the same answer. Right: the notice now reads Free delivery: members over 50 pounds, or anyone with a code; the editor says it is shorter and nobody's answer changed.](BL%20-%2004%20-%20Comic.svg)

The lesson has two cycles: **what `simplify` does on its own**, then **simplifying by hand**, a
chain of laws on the free-delivery rule, each step checked. A last section shows why cancelling,
an old habit from algebra, does not work here.

## What simplify does on its own

**Read:** MCS,
[section 3.4](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions),
subsection *Proving Equivalences*, the list of equivalence axioms. Study it before going on.

**Key idea.**

- `simplify` returns a formula equivalent to the one it is given, using only the laws that
  shorten at once:
  - constants: `p and true` is `p`, `p or false` is `p`, `p or true` is `true`, `p and false` is
    `false` (MCS: identity and zero);
  - double negation: `not not p` is `p` (3.4.7);
  - idempotence: `p or p` is `p`;
  - complement: `p and not p` is `false` (3.4.6), `p or not p` is `true`;
  - absorption: `p or (p and q)` is `p`, and `p and (p or q)` is `p`;
  - combining: `(p and q) or (p and not q)` is `p`, and `(p or q) and (p or not q)` is `p`;
  - De Morgan where it removes the `not`s: `not (not p and not q)` is `p or q`.
- It does not apply the distributive laws, nor De Morgan where the result has more `not`s, as
  for `not (p and q)`. Those steps may make a formula longer before it gets shorter, and choosing
  them is your part.
- The usual trap: a formula that comes back unchanged is not thereby as short as it can be.

**Worked example.** First switch on the two settings every page of this course starts with:
exact arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)) and the
stacked display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)), which also writes a
formula with only the brackets it needs.

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

*Predict* each answer before you open the block.

```scala mdoc:passthrough
lesson.show("simplify p and true", "simplify p or true", "simplify not not p", "simplify p or p",
            "simplify p and not p", "simplify p or (p and q)")
```

Now three formulas to which a law of [BL 03](../03/) applies. *Predict* which ones `simplify`
changes:

```scala mdoc:passthrough
lesson.show("simplify not (p and q)", "simplify p and (q or r)", "simplify (p and q) or (p and not q)")
```

The first two stay. De Morgan (3.4.8) applies to the first, and the distributive law (Theorem
3.4.1) to the second, though neither result would be shorter. The third becomes `p`: whether `q`
is true or false, one of the two terms is `p`, and `simplify` combines them. `equivalent`, the
test of BL 03, confirms it:

```scala mdoc:passthrough
lesson.show("equivalent((p and q) or (p and not q), p)")
```

**Your turn.**

1. *By hand, then check.* Predict what `simplify (p or false) and (q or not q)` gives, and name
   the law behind each part of the answer.
2. *With the tool.* Ask `simplify` for `not (not p and not q)`. Which two laws did it apply, and
   what is the result? Check it with `equivalent`.
3. *Explain why.* `simplify` leaves `not (p and q)` as it is. Why is that a reasonable choice for
   a command whose aim is a shorter formula?

All three need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** It gives `p`. `p or false` is `p` by identity; `q or not q` is `true` by complement; and
`p and true` is `p` by identity again.

```scala mdoc:passthrough
lesson.show("simplify (p or false) and (q or not q)")
```

**2.** `simplify` returns `p or q`, by De Morgan and double negation. De Morgan (3.4.8) turns
`not (not p and not q)` into `not not p or not not q`, and double negation (3.4.7) removes both
pairs of `not`. `equivalent` agrees:

```scala mdoc:passthrough
lesson.show("simplify not (not p and not q)", "equivalent(not (not p and not q), p or q)")
```

**3.** Because the other side of De Morgan is no shorter. `not (p and q)` has one `not` and two
letters; `not p or not q` has the same two letters and two `not`s. Neither form is simpler than
the other, so `simplify` has no reason to choose. When a form with every `not` pushed inward is
what you want, `cnf` produces it ([BL 05](../05/)).

</details>

## Simplifying by hand

**Read:** MCS,
[section 3.4](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions),
the rewriting of (3.4.10) by De Morgan and the distributive laws, and Theorem 3.4.5. Study them
before going on.

**Key idea.**

- A step replaces one piece of a formula by an equivalent piece, by one law. The whole formula
  keeps its truth table. A chain of such steps ends in a formula equivalent to the first one.
- Laws work in both directions. Read right to left, a distributive law takes a common factor out:
  `(p and q) or (p and r)` becomes `p and (q or r)`.
- A working order:
  - push every `not` inward, by De Morgan and double negation;
  - take common factors out, by the distributive laws;
  - let complement, identity and absorption remove what is left. `simplify` does this last part,
    and the De Morgan and combining steps it knows.
- Theorem 3.4.5 promises that the laws can reach any equivalent formula. It does not say how:
  finding a short chain takes trial and some insight.
- The usual trap: one wrong step changes the meaning silently, and every later step inherits the
  error. Check each step with `equivalent`, on the formula before and after it.

**Worked example.** A shop's checkout gives free delivery by a condition written in three
patches: members whose order is over £50, written as "not (not a member or not over £50)";
members under £50 who have a promotional code; and non-members with a code. With `p` for "is a
member", `q` for "the order is over £50" and `r` for "has a code", the condition is `f0`.
*Predict* what `simplify` makes of it.

```scala mdoc:passthrough
lesson.show("f0 := not (not p or not q) or (p and not q and r) or (not p and r)", "simplify f0")
```

It takes the first step and stops. So the editing goes on by hand, and each version gets a name.

*Step 1*, the one `simplify` took. De Morgan (3.4.9) turns `not (not p or not q)` into
`not not p and not not q`, and double negation (3.4.7) leaves `p and q`, the first patch as it
was meant:

```scala mdoc:passthrough
lesson.show("f1 := (p and q) or (p and not q and r) or (not p and r)", "equivalent(f0, f1)")
```

*Step 2.* The first two terms share the factor `p`. Theorem 3.4.1, read right to left, takes it
out:

```scala mdoc:passthrough
lesson.show("f2 := (p and (q or (not q and r))) or (not p and r)", "equivalent(f1, f2)")
```

*Step 3.* Inside the bracket, Theorem 3.4.2 turns `q or (not q and r)` into
`(q or not q) and (q or r)`. Now complement and identity remove `q or not q`, and that is a step
`simplify` takes on its own:

```scala mdoc:passthrough
lesson.show("simplify (p and ((q or not q) and (q or r))) or (not p and r)",
            "f3 := (p and (q or r)) or (not p and r)", "equivalent(f2, f3)")
```

*Step 4.* Theorem 3.4.1, left to right this time, gives
`(p and q) or (p and r) or (not p and r)`. The last two terms share `r` (commutativity lets it
stand on either side), so taking it out gives `(p and q) or ((p or not p) and r)`. `simplify`
finishes:

```scala mdoc:passthrough
lesson.show("simplify (p and q) or ((p or not p) and r)", "f4 := (p and q) or r", "equivalent(f3, f4)")
```

Every step kept the table, so `f4` is equivalent to `f0`. Seven letters and five `not`s became
three letters: free delivery for members over £50, or for anyone with a code. The two patches
for codes, one for members and one for non-members, were one rule all along.

**Your turn.**

1. *By hand, then check.* Simplify `(p or q) and (p or not q)` to a single letter, naming each
   law. Does `simplify` do it?
2. *With the tool.* MCS's formula (3.4.10), with `p`, `q`, `r` for its `A`, `B`, `C`, is
   `not ((p and q) or (p and r))`. Rewrite it into a formula with three letters, and check every
   step with `equivalent`.
3. *Explain why.* A step changes only one piece of a formula. Why does the whole formula keep its
   truth table?

Exercise 1 needs only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Exercise 2
opens with the formula defined as `g0`:

```scala mdoc:passthrough
lesson.prepare("g0 := not ((p and q) or (p and r))")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** The formula is `p`, and `simplify` finds it too. Theorem 3.4.2, read right to left, gives
`p or (q and not q)`; complement makes the bracket `false`; identity leaves `p`. This is the
combining step of the first cycle with `and` and `or` exchanged.

```scala mdoc:passthrough
lesson.show("simplify (p or q) and (p or not q)")
```

**2.** The result is `not p or (not q and not r)`. De Morgan (3.4.9) and then (3.4.8) give MCS's
(3.4.11), `(not p or not q) and (not p or not r)`; Theorem 3.4.2, right to left, takes out the
common `not p`. MCS goes on from (3.4.11) to a full disjunctive normal form, which is longer;
here the aim is the short form. Taking `p` out first, as `not (p and (q or r))`, reaches the
same result.

```scala mdoc:passthrough
lesson.show("g1 := (not p or not q) and (not p or not r)", "equivalent(g0, g1)",
            "g2 := not p or (not q and not r)", "equivalent(g1, g2)")
```

**3.** On any row, the value of the whole formula depends on the piece only through the piece's
value on that row. An equivalent piece has the same value on every row, so the whole formula
computes the same value on every row too.

</details>

## Where the habit fails

In arithmetic, `a + b = a + c` gives `b = c`: you cancel `a`. Logic has no such rule. MCS 3.2
replaces the program condition `x > 0 or (x <= 0 and y > 100)` by `x > 0 or y > 100`. With `p`
for `x > 0` and `q` for `y > 100`, that is the equivalence of `p or (not p and q)` with
`p or q`. Cancelling `p or` from both sides would make `not p and q` equivalent to `q`.
*Predict* both answers.

```scala mdoc:passthrough
lesson.show("equivalent(p or q, p or (not p and q))", "equivalent(q, not p and q)")
```

The first holds. The second fails, and its note names the row: `p` and `q` both true, where `q` is
true and `not p and q` is false. When `p` is true, `p or` makes both sides true whatever follows, so the
first equivalence says nothing about the rest on those rows. The same goes for `and` with
`false`: `p and q` and `p and r` agree whenever `p` is false, whatever `q` and `r` are.

## Recall

Close this page and write down, without looking:

1. the steps `simplify` takes on its own, and three it leaves to you;
2. why replacing a piece by an equivalent piece keeps the whole formula's table;
3. a working order for simplifying by hand;
4. why `p or q` equivalent to `p or r` does not make `q` equivalent to `r`.

<details markdown="1">
<summary>Compare with</summary>

1. On its own: constants, double negation, idempotence, complement, absorption, combining
   `(p and q) or (p and not q)` into `p`, and De Morgan where it removes the `not`s. Left to you:
   De Morgan where it adds `not`s, the distributive laws, and turning `p or (not p and q)` into
   `p or q`.
2. On every row the whole depends on the piece only through its value, and an equivalent piece
   has the same value on every row.
3. Push every `not` inward, take common factors out, then let `simplify` remove what complement,
   identity and absorption can. Check each step with `equivalent`.
4. On the rows where `p` is true both sides are true whatever `q` and `r` are, so there `q` and
   `r` may differ: `q` and `not p and q` are an example.

</details>

## Mixed practice

1. Simplify `(p and q) or (p and not q) or (not p and q)`.
2. Simplify `not (p implies q) or q`. Rewrite the implication first, as in [BL 03](../03/).
3. Is `p implies (q implies r)` equivalent to `(p and q) implies r`? ([BL 03](../03/))
4. What does `simplify p and (q or true)` give, and by which laws?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper first.

<details markdown="1">
<summary>Solutions</summary>

**1.** It is `p or q`. The first two terms combine into `p`, as in the first cycle, leaving
`p or (not p and q)`; Theorem 3.4.2 makes that `(p or not p) and (p or q)`, and complement and
identity leave `p or q`. `simplify` takes the first step and stops at `p or not p and q`;
`equivalent` checks the result:

```scala mdoc:passthrough
lesson.show("simplify (p and q) or (p and not q) or (not p and q)",
            "equivalent((p and q) or (p and not q) or (not p and q), p or q)")
```

**2.** It is `p or q`. `p implies q` is `not p or q`, so its negation is `p and not q` by De
Morgan and double negation. Then `(p and not q) or q` distributes into
`(p or q) and (not q or q)`, and complement and identity leave `p or q`.

```scala mdoc:passthrough
lesson.show("equivalent(not (p implies q) or q, p or q)")
```

**3.** Yes. Both are false only when `p` and `q` are true and `r` is false: the left side then
has a true hypothesis `p` and a false conclusion `q implies r`, and the right side a true
hypothesis `p and q` and a false conclusion `r`.

```scala mdoc:passthrough
lesson.show("equivalent(p implies (q implies r), (p and q) implies r)")
```

**4.** It gives `p`. `q or true` is `true` (the zero law, in its `or` form), and `p and true` is
`p` (identity).

```scala mdoc:passthrough
lesson.show("simplify p and (q or true)")
```

</details>

## More practice

ADS 3.3, [Equivalence and Implication](https://discretemath.org/ads/s-equivalence-implication.html),
exercise 2: part (b) asks for a different formula equivalent to the given one, and a shorter one
is the best answer. ADS 13.7,
[A Brief Introduction to Switching Theory and Logic Design](https://discretemath.org/ads/s-logic-design.html),
exercises 1 and 6, in the notation of logic design. Check each step with `equivalent`.

## Next

[BL 05](../05/) rewrites formulas in the other direction: into normal forms, which are often
longer but have a fixed shape, with `cnf` and `dnf`, and reads a disjunctive form straight off a
truth table.

## Sources and licence

This lesson adapts Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MIT;
LibreTexts edition, CC BY-NC-SA 4.0,
[eng.libretexts.org](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29)),
and is shared under the same licence. It uses the book's equivalence axioms and Theorems 3.4.1,
3.4.2 and 3.4.5, its formula (3.4.10) and the rewriting into (3.4.11), and the program condition
of section 3.2 with its equivalence of (3.2.1) and (3.2.2). The absorption law is listed in
Doerr and Levasseur, *Applied Discrete Structures* (CC BY-NC-SA 3.0,
[discretemath.org](https://discretemath.org/ads/)), Table 3.4.3. **Changes:** the computations
are done with Leonardo and every step is checked with `equivalent`; (3.4.10) is rewritten
into a short form where the book goes on to a normal form; the free-delivery rule and the other
exercises are the course's own, and so is the prose. No passage of either book is reproduced. The
warm-up and the mixed practice are the course's own. The comic is the course's own, set in Comic
Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
