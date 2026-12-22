---
title: "BL 03 - Equivalence and the algebraic laws"
permalink: /bl/03/
nav_order: 3
parent: "BL - Binary Logic"
grand_parent: "Reasoning"
---

# BL 03 - Equivalence and the algebraic laws

**Goal:** after this lesson you can decide whether two formulas are equivalent, with `equivalent`
and with the truth table of their `xor`, which explains the answer. You can check the algebraic
laws that way, and read a `true` row of that table as a counterexample.

**Before you start**

- **Prerequisites:** [BL 01](../01/) and [BL 02](../02/).
- **Study first:** Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MCS),
  [section 3.3, Equivalence and Validity](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.03%3A_Equivalence_and_Validity),
  subsection *Implications and Contrapositives*. Then read
  [section 3.4, The Algebra of Propositions](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions):
  Theorems 3.4.1 and 3.4.2 in *Propositions in Normal Form*, and the subsection *Proving
  Equivalences*.
- **Alternatives:** Doerr and Levasseur, *Applied Discrete Structures* (ADS),
  [3.3, Equivalence and Implication](https://discretemath.org/ads/s-equivalence-implication.html)
  and [3.4, The Laws of Logic](https://discretemath.org/ads/s-logic-laws.html). Its Table 3.4.3
  lists the laws side by side. Magnus, Button, Trueman and Zach, *forall x: Calgary*,
  [chapter 12, Semantic concepts](https://forallx.openlogicproject.org/html/Ch12.html), section
  12.2.
- **Time:** two sessions of about 25 minutes, ten minutes for the warm-up and the recall, and
  fifteen minutes for the mixed practice.

**You will use:** [`equivalent`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives)
to test two formulas, [`xor`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives)
to compare them and [`truth`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#simplification--truth-tables)
to print the comparison row by row. You will also use
[`iff`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives) for the biconditional,
and naming with [`:=`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment) to keep
the lines short.

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. `p` is false. What is `p implies q`, and does the answer depend on `q`? ([BL 01](../01/))
2. How many rows has the truth table of a formula in `p`, `q` and `r`? ([BL 02](../02/))
3. Write the truth table of `p and not q`. ([BL 02](../02/))

<details markdown="1">
<summary>Answers</summary>

1. It is `true`, whatever `q` is: an implication with a false hypothesis is true.
2. It has eight rows. Each of the three variables doubles the number of rows: `2 × 2 × 2`.
3. It is `true` on the row where `p` is true and `q` is false, and `false` on the other three.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Can two formulas look nothing alike and still say the same thing? Take `p implies q` and
`not q implies not p`. They share no symbol in the same place. Yet no situation makes one true and
the other false, so they are *equivalent*. Equivalence lets you replace one formula by another in
a proof, in a program condition or in a rule. The algebraic laws are a list of equivalences worth
knowing by heart, and this lesson checks each of them by its truth table.

Think of a spot-the-difference puzzle. Two pictures are the same only if you go over them spot by
spot and find nothing that tells them apart. One difference is enough to say that they are not
the same. Here the spots are the rows of the truth table, and the `xor` of the two formulas does
the looking. It is `true` exactly on the rows where the two formulas differ. A column of `false`
means that they are equivalent, and a single `true` row is a counterexample.

![Two panels, each a spot-the-difference puzzle with two framed columns of truth values. Left: the frames are labelled p implies q and not q implies not p, and both read T, T, F, T; a stick figure with a magnifying glass says that, row by row, she cannot find a single difference. Right: the frames are labelled p implies q and q implies p, reading T, T, F, T and T, F, T, T; rows 2 and 3 of the second frame are circled, and the figure says that rows 2 and 3 differ, so the converse is another claim.](BL%20-%2003%20-%20Comic.svg)

The lesson has two cycles. The first covers equivalence, with the contrapositive, the converse and
the biconditional. The second covers the algebraic laws, each checked by the same test, and one
plausible law that fails it.

## Equivalence, the contrapositive and the converse

**Read:** MCS,
[section 3.3](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.03%3A_Equivalence_and_Validity),
subsection *Implications and Contrapositives*. Study it before going on.

**Key idea.**

- Two formulas are *equivalent* when they have the same truth value on every row of the truth
  table over their variables.
- The *contrapositive* of `p implies q` is `not q implies not p`, and it is equivalent to
  `p implies q`. The *converse*, `q implies p`, is not.
- The *biconditional* (MCS writes IFF, ↔) is true when both sides have the same value. Leonardo
  writes it `p iff q`. It says the same as `(p implies q) and (q implies p)`. It also says the
  same as `not (p xor q)`, because `xor` (⊕) is true exactly when the sides differ.
- **So `f` and `g` are equivalent exactly when the table of `f xor g` is `false` on every row.**
  A row where it is `true` is a *counterexample*: an assignment that gives `f` and `g` different
  values.
- `equivalent(f, g)` makes that check over every row and answers `true` or `false`. When the
  answer is `false`, its note names one counterexample.
- The usual trap is to prove the converse instead of the claim. "If it rains, the street is wet"
  does not give "if the street is wet, it rained".

**Worked example.** First, switch on the two settings that every page of this course starts
with. One is exact arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).
The other is the stacked display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)),
which also writes a formula with only the brackets it needs.

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's take MCS's implication and its contrapositive, with `p` for "I am hungry" and `q` for "I am
grumpy". `:=` names a formula ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)). The
names stay symbolic, because `p` and `q` are unbound
([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). *Predict* the last column before
you open the block.

```scala mdoc:passthrough
lesson.show("f := p implies q", "g := not q implies not p", "truth f xor g")
```

Every row is `false`. No assignment tells `f` and `g` apart, so they are equivalent.
`equivalent(f, g)` makes the same check in one line.

Why not use `==`? It is the natural first try, but it does not do this job. Between two formulas
it is a parse error. Between two names it comes back unevaluated, because `==` compares values,
and a formula over unbound names has none:

```scala mdoc:passthrough
lesson.show("equivalent(f, g)", "(p implies q) == (not q implies not p)", "f == g")
```

Now the converse. *Predict* the answer of `equivalent`, and which rows of the table will be
`true`.

```scala mdoc:passthrough
lesson.show("h := q implies p", "equivalent(f, h)", "truth f xor h")
```

`equivalent` answers `false`, and its note names one counterexample. The table shows them all:
two rows are `true`. With `p` false and `q` true, `p implies q` is true, because its hypothesis is
false. But `q implies p` is false. With `p` true and `q` false, it is the other way round. The
converse is a different claim.

The biconditional is `iff`. Its table is `true` on the rows where the two sides agree. `equivalent`
confirms that the two longer ways of writing it say the same:

```scala mdoc:passthrough
lesson.show("truth p iff q", "equivalent(p iff q, (p implies q) and (q implies p))",
            "equivalent(p iff q, not (p xor q))")
```

**Your turn.**

1. *By hand, then check.* Write the truth tables of `p implies q` and `not p or q`. Are they
   equivalent?
2. *With the tool.* Is `not (p implies q)` equivalent to `not p implies not q`? Is `p or q`
   equivalent to `not p implies q`? Give a counterexample where there is one. (forall x,
   chapter 12, practice exercises F, items 2 and 3.)
3. *Explain why.* The *inverse* of `p implies q` is `not p implies not q`. Without a table,
   explain why the converse and the inverse must be equivalent to each other. (ADS 3.3,
   exercise 9.)

Exercise 1 needs only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Exercise 2
opens with `f := not (p implies q)`, `g := not p implies not q`, `h := p or q` and
`k := not p implies q` defined:

```scala mdoc:passthrough
lesson.prepare("f := not (p implies q)", "g := not p implies not q", "h := p or q",
               "k := not p implies q")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** Yes, they are equivalent. Both are `false` only on the row where `p` is true and `q` is
false, and `true` on the other three. So the `xor` is `false` everywhere. This is how MCS 3.4
rewrites an implication with `and`, `or` and `not` alone.

```scala mdoc:passthrough
lesson.show("truth (p implies q) xor (not p or q)")
```

**2.** The first pair is not equivalent, and the second pair is. In the first table the `xor` is
`true` on two rows. When `p` and `q` are both false, `not (p implies q)` is false and
`not p implies not q` is true. When both are true, it is the other way round. The second table is
`false` on every row.

```scala mdoc:passthrough
lesson.show("truth f xor g", "truth h xor k")
```

**3.** The inverse is the contrapositive of the converse. Take the converse, `q implies p`. Its
contrapositive is `not p implies not q`, which is the inverse. A formula and its contrapositive
are always equivalent, so the converse and the inverse are equivalent too. `equivalent` agrees:

```scala mdoc:passthrough
lesson.show("equivalent(q implies p, not p implies not q)")
```

</details>

## The algebraic laws

**Read:** MCS,
[section 3.4](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions),
Theorems 3.4.1 and 3.4.2 and the subsection *Proving Equivalences*. Study them before going on.

**Key idea.**

- Each law is an equivalence, true for every value of its letters. MCS lists the laws for `and`,
  and leaves most `or` versions to the reader. With `p`, `q`, `r`:
  - commutative and associative: `p and q` with `q and p` (3.4.4); `(p and q) and r` with
    `p and (q and r)` (3.4.5); the same for `or`;
  - distributive, in both directions: `p and (q or r)` with `(p and q) or (p and r)`
    (Theorem 3.4.1), and `p or (q and r)` with `(p or q) and (p or r)` (Theorem 3.4.2);
  - De Morgan: `not (p and q)` with `not p or not q` (3.4.8), and `not (p or q)` with
    `not p and not q` (3.4.9);
  - double negation: `not not p` with `p` (3.4.7);
  - identity: `p and true` with `p`, and `p or false` with `p`;
  - complement: `p and not p` with `false` (MCS: contradiction, (3.4.6)), and `p or not p` with
    `true` (MCS: validity for OR).
- **Theorem 3.4.5 says these laws are enough: any two equivalent formulas can be turned into each
  other by them.** Theorems 3.4.3 and 3.4.4, on normal forms, come in [BL 05](../05/).
- The usual trap: the second distributive law has no counterpart in ordinary arithmetic, because
  `a + b·c` is not `(a + b)·(a + c)`. So it looks wrong, and yet it is right. A wrong De Morgan,
  `not (p and q)` with `not p and not q`, looks right, and it is wrong.

**Worked example.** Does the second distributive law really hold? Let's check Theorem 3.4.2 with
three letters. *Predict* how many rows the table has, and what fills its last column.

```scala mdoc:passthrough
lesson.show("truth (p or (q and r)) xor ((p or q) and (p or r))")
```

There are eight rows, all `false`, so the law holds. De Morgan's two laws, (3.4.8) and (3.4.9),
pass the same test, and here `equivalent` makes it. Remember that `not` binds tighter than `and`,
so `not p and not q` means `(not p) and (not q)`.

```scala mdoc:passthrough
lesson.show("equivalent(not (p and q), not p or not q)", "equivalent(not (p or q), not p and not q)")
```

Now the wrong De Morgan. It pushes `not` inside and forgets to turn `and` into `or`. *Predict*
where it fails.

```scala mdoc:passthrough
lesson.show("truth not (p and q) xor (not p and not q)")
```

It fails on the two rows where `p` and `q` differ. Take `p` false and `q` true. Then `p and q` is
false, so `not (p and q)` is true. But `not p and not q` is false, because `not q` is false. One
such row is enough to reject the "law".

**Your turn.**

1. *By hand, then check.* Show with a four-row table that `p and (p or q)` is equivalent to
   `p`. (This is *absorption*: ADS 3.4, Table 3.4.3, which MCS does not list.)
2. *With the tool.* Does `implies` associate, like `and` and `or`? Compare
   `(p implies q) implies r` with `p implies (q implies r)`, and give a counterexample if there
   is one. (forall x, chapter 12, practice exercises F, item 4.)
3. *Explain why.* A friend checks the "law" that `p implies (q and r)` is equivalent to
   `(p implies q) and r`. The friend tries the row where all three letters are true, and both
   sides are true. Why does that prove nothing, and what would settle it?

Exercise 1 needs only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/). Exercises
2 and 3 open with `f := (p implies q) implies r`, `g := p implies (q implies r)`,
`h := p implies (q and r)` and `k := (p implies q) and r` defined:

```scala mdoc:passthrough
lesson.prepare("f := (p implies q) implies r", "g := p implies (q implies r)",
               "h := p implies (q and r)", "k := (p implies q) and r")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** They are equivalent. When `p` is true, `p or q` is true, and so is `p and (p or q)`. When
`p` is false, `p and (p or q)` is false. So on every row it equals `p`:

```scala mdoc:passthrough
lesson.show("truth (p and (p or q)) xor p")
```

**2.** No, `implies` does not associate. The `xor` is `true` on two rows, both with `p` and `r`
false. Take all three letters false. Then `p implies q` is true, so `(p implies q) implies r` is
`true implies false`, which is false. But `p implies (q implies r)` has a false hypothesis, so it
is true. That is why Leonardo groups `p implies q implies r` to the right, as
`p implies (q implies r)`.

```scala mdoc:passthrough
lesson.show("truth f xor g")
```

**3.** One row proves nothing, because two formulas can agree on some rows and still differ on
others. Equivalence needs every row. `equivalent(h, k)` checks them all and answers `false`. The
table of the `xor` shows two counterexamples, the rows with `p` and `r` false. There
`p implies (q and r)` has a false hypothesis and is true. But `(p implies q) and r` is false,
because `r` is false.

```scala mdoc:passthrough
lesson.show("equivalent(h, k)", "truth h xor k")
```

</details>

## Recall

Close this page and write down, without looking:

1. what it means for two formulas to be equivalent, and how Leonardo tests it;
2. which of the converse and the contrapositive is equivalent to an implication;
3. how to write the biconditional in Leonardo, and two formulas that say the same;
4. the two distributive laws and the two De Morgan laws;
5. how many rows it takes to reject a law, and how many to confirm one.

<details markdown="1">
<summary>Compare with</summary>

1. They have the same truth value on every row. `equivalent(f, g)` tests it, and the table of
   `f xor g` is then `false` everywhere. `==` cannot compare formulas.
2. The contrapositive, `not q implies not p`, is equivalent. The converse, `q implies p`, is not.
3. Write `p iff q`. It says the same as `(p implies q) and (q implies p)`, and as
   `not (p xor q)`.
4. `p and (q or r)` is `(p and q) or (p and r)`, and `p or (q and r)` is `(p or q) and (p or r)`.
   `not (p and q)` is `not p or not q`, and `not (p or q)` is `not p and not q`.
5. One row, a counterexample, rejects it. Confirming it takes every row of the table.

</details>

## Mixed practice

1. Is `p xor q` equivalent to `(p or q) and not (p and q)`?
2. Which of `p and not q`, `not p implies not q` and `not p or q` is equivalent to
   `not (p implies q)`?
3. Is `(p and q) implies r` equivalent to `(p implies r) and (q implies r)`? To
   `(p implies r) or (q implies r)`?
4. Bind `p` to true and `q` and `r` to false, and evaluate both sides of the first comparison in
   exercise 3 ([BL 01](../01/)). What does the result show? Unset the three names afterwards.

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), or on paper where
the tables are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** Yes. Both are true exactly when one of `p` and `q` is true and not both: "one or the
other, but not both".

```scala mdoc:passthrough
lesson.show("equivalent(p xor q, (p or q) and not (p and q))")
```

**2.** Only `p and not q` is. An implication is false only when its hypothesis is true and its
conclusion is false, so its negation is true exactly then. `not p implies not q` is the inverse,
and the first cycle already showed that it differs from `not (p implies q)`. Finally,
`not p or q` is `p implies q` itself, so it differs from its negation on every row.

```scala mdoc:passthrough
lesson.show("equivalent(not (p implies q), p and not q)")
```

**3.** The first is not equivalent, but the second is. `(p and q) implies r` fails only when `p`
and `q` are true and `r` is false. `(p implies r) and (q implies r)` fails as soon as one of `p`,
`q` is true with `r` false. So the first `xor` is `true` on the two rows where exactly one of
`p`, `q` is true and `r` is false. The `or` version fails only when both implications fail. That
is the same single row where the left side fails.

```scala mdoc:passthrough
lesson.show("truth ((p and q) implies r) xor ((p implies r) and (q implies r))",
            "truth ((p and q) implies r) xor ((p implies r) or (q implies r))")
```

**4.** The two sides differ: `true` and `false`. The assignment is one of the counterexample rows
of exercise 3, evaluated directly. `unset` frees the names again, so later formulas over them
stay symbolic.

```scala mdoc:passthrough
lesson.show("p := true", "q := false", "r := false", "(p and q) implies r",
            "(p implies r) and (q implies r)", "unset p", "unset q", "unset r")
```

</details>

## More practice

Try ADS 3.3, [Equivalence and Implication](https://discretemath.org/ads/s-equivalence-implication.html),
exercises 1, 3 and 6. In *forall x: Calgary*,
[chapter 12](https://forallx.openlogicproject.org/html/Ch12.html), try practice exercises E (items
1-5) and F (items 1 and 5). Use `p`, `q`, `r` for the book's letters, and write each ↔ as `iff`.
Check each answer with `equivalent`.

## Next

[BL 04](../04/) uses the laws of this lesson as rewriting steps. It makes a formula shorter
without changing its table, and it shows which steps Leonardo's `simplify` takes on its own.

## Sources and licence

This lesson adapts Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MIT;
LibreTexts edition, CC BY-NC-SA 4.0,
[eng.libretexts.org](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29)),
and is shared under the same licence. Its worked examples follow the book's section 3.3 (the
implication, its contrapositive, its converse and the biconditional) and section 3.4 (Theorems
3.4.1, 3.4.2 and 3.4.5, and the laws (3.4.4) to (3.4.9)). Exercise items 2, 3 and 4 of practice
exercises F, chapter 12, come from Magnus, Button, Trueman and Zach, *forall x: Calgary* (CC BY
4.0, [forallx.openlogicproject.org](https://forallx.openlogicproject.org/)). Exercise 9 of
section 3.3 and the absorption law of Table 3.4.3 come from Doerr and Levasseur, *Applied
Discrete Structures* (CC BY-NC-SA 3.0, [discretemath.org](https://discretemath.org/ads/)).
**Changes:** the truth tables are computed with Leonardo. Equivalence is tested with `equivalent`
and explained by the table of an `xor`. The wrong De Morgan, the friend's "law" and the rain
example are the course's own, and the prose is this course's own. No passage of any book is
reproduced. The warm-up and the mixed practice are the course's own. The comic is the course's
own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
