---
title: "BL 07A - Bits, gates and adders"
permalink: /bl/07a/
nav_order: 7
parent: "BL - Binary Logic"
grand_parent: "Reasoning"
---

# BL 07A - Bits, gates and adders

**Goal:** after this lesson you can read a truth value as a bit, build the other connectives from
NAND alone, and build a circuit that adds bits from `xor`, `and` and `or`.

**Before you start**

- **Prerequisites:** [BL 01](../01/) to [BL 06](../06/). This lesson leans most on
  [BL 03](../03/), for equivalence checked with `equivalent`, and on [BL 06](../06/), for
  validity and satisfiability read from a table.
- **Study first:** Doerr and Levasseur, *Applied Discrete Structures* (ADS),
  [section 13.6, Boolean Expressions](https://discretemath.org/ads/s-boolean-expressions.html),
  [section 13.7, A Brief Introduction to Switching Theory and Logic Design](https://discretemath.org/ads/s-logic-design.html),
  and subsection 3.3.4, A Universal Operation, of
  [section 3.3, Equivalence and Implication](https://discretemath.org/ads/s-equivalence-implication.html).
- **Alternatives:** Magnus, Button, Trueman and Zach, *forall x: Calgary*,
  [chapter 46, Functional completeness](https://forallx.openlogicproject.org/html/Ch46.html),
  covers NAND and NOR. For the bit itself, read Penfield, *Information and Entropy* (MIT
  OpenCourseWare 6.050J), sections 1.1, 1.2 and 2.6.
- **Time:** two sessions of about 25 minutes, and fifteen minutes for the warm-up, the recall and
  the mixed practice.

**You will use:** no command new to the course.
[`equivalent`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives), as in
[BL 03](../03/), tells you when two circuits are the same gate. As in every lesson of the course,
you also use
[`truth`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#simplification--truth-tables),
the [connectives](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives), and
[`:=` and `unset`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#assignment).

```scala mdoc:invisible
// BUILD-TIME SCAFFOLDING, NOT PART OF THE LESSON: every transcript below runs against a real
// REPL session when the site is built, so each answer is the library's own.
import it.grypho.courses.Lesson
val lesson = Lesson()
```

## Warm-up

Answer on paper before you open the answers.

1. The result column of a formula's truth table reads `true`, `false`, `true`, `true`. Is the
   formula a tautology? Is it satisfiable? ([BL 06](../06/))
2. Is `(p implies q) or (q implies p)` a tautology? ([BL 06](../06/))
3. Which line checks in Leonardo that `not (p or q)` and `not p and not q` are equivalent, and
   what does its table show when they are? ([BL 03](../03/))

<details markdown="1">
<summary>Answers</summary>

1. It is satisfiable, but not a tautology. One row is `true`, which is enough for satisfiable.
   One row is `false`, which rules out a tautology.
2. Yes. A row that makes `p implies q` false has `p` true and `q` false, and on that row
   `q implies p` is true. So no row makes both disjuncts false, and every row is `true`.
3. The line is `equivalent(not (p or q), not p and not q)`, and it answers `true`. The table of
   their `xor` would be `false` on every row, because that `xor` is `true` only where the two
   formulas differ.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

What does a formula have to do with a computer? Every formula of this course has been a function
from truth values to a truth value. Write `1` for `true` and `0` for `false`, and the same formula
becomes a function from bits to a bit: a *gate*. Wire gates together and you have a circuit. A big
enough circuit is a computer. This lesson builds the smallest useful circuit, one that adds. Then
[BL 07B](../07b/) writes numbers the way that circuit sees them: in binary.

Think of a bit as a switch. When the switch is closed, current flows: that is `1`, or `true`.
When it is open, no current flows: that is `0`, or `false`. Two switches in a row light a lamp
only when both are closed, and that is `and`. Two switches side by side light it when either is
closed, and that is `or`. The switches are the input bits, and the lamps are the output bits. A
circuit that adds two bits needs two lamps. One plus one is two, and two in binary is `10`. So the
units lamp stays dark, and the lamp for the next column, the *carry*, lights.

![Two panels. Left: a stick figure points at a circuit with a battery, two switches in series labelled a and b, and a lamp; switch a is closed, switch b is open, and the lamp is dark. The figure says that b is open, so the lamp is dark: in series, that is a and b. Right: a box labelled half adder has two input switches, a = 1 and b = 1, and two lamps, sum and carry; the sum lamp is dark and the carry lamp is lit. One figure asks whether one plus one leaves the sum lamp dark; the other answers that the carry is lit, and 1 + 1 is 10 in binary.](BL%20-%2007A%20-%20Comic.svg)

The lesson has two cycles. The first, bits and gates, covers the sixteen functions of two inputs,
and NAND, which builds all the others. The second, adding bits, builds the half adder and the full
adder.

## Bits and gates

**Read:** ADS, [section 13.7](https://discretemath.org/ads/s-logic-design.html) up to its
exercises, Example 13.6.2 in
[section 13.6](https://discretemath.org/ads/s-boolean-expressions.html), and subsection 3.3.4 of
[section 3.3](https://discretemath.org/ads/s-equivalence-implication.html). Study them before
going on.

**Key idea.**

- A *bit* is a truth value written as a digit: `1` is `true`, `0` is `false`. A *gate* is a
  formula read as a circuit: bits go in, and one bit comes out.
- Switches in series realise `and`, and switches in parallel realise `or` (ADS, Figures 13.7.4
  and 13.7.5). ADS writes them `x₁·x₂` and `x₁ + x₂`.
- A gate with two inputs has four input rows, and each row can give `0` or `1`. So there are
  `2⁴ = 16` such functions (ADS, Example 13.6.2). With `n` inputs there are `2^(2ⁿ)`.
- *NAND*, `not (a and b)`, is ADS's Sheffer stroke `p | q` (Definition 3.3.14). **NAND is
  universal: you can build `not`, `and` and `or`, and so every gate, from NAND alone.**
- The usual trap: there are sixteen functions, but infinitely many formulas. Two formulas with the
  same column are the same gate, and `equivalent` tells you so.

Which column belongs to which familiar gate? The table below reads each result column top to
bottom, in the order Leonardo prints the rows: `(a, b)` = `00`, `01`, `10`, `11`.

| Column | Formula | Name |
|---|---|---|
| `0001` | `a and b` | AND: switches in series |
| `0111` | `a or b` | OR: switches in parallel |
| `0110` | `a xor b` | XOR, exclusive or |
| `1101` | `a implies b` | implication |
| `1001` | `a iff b` | equivalence, MCS's ↔ |
| `1110` | `not (a and b)` | NAND |
| `0000`, `1111` | `false`, `true` | the constants |
| `0011`, `0101` | `a`, `b` | the inputs passed through |

**Worked example.** First, switch on the two settings that every page of this course starts
with. One is exact arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)).
The other is the stacked display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)),
which also writes a formula with only the brackets it needs.

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Let's start with four gates of the table. *Predict* each column before you open the block.

```scala mdoc:passthrough
lesson.show("truth a and b", "truth a or b", "truth a xor b", "truth not (a and b)")
```

Read `true` as a lit lamp. AND lights on the last row only, and NAND lights on every row but the
last.

Now let's build gates from NAND alone. Feed NAND the same input twice, and it is `not`:
`not (a and a)` is `not a`. Feed a NAND's output into both inputs of a second NAND, and the second
one undoes the outer `not`. What is left is `and`. Feed the two negations into a third NAND, and
you get `or`, by De Morgan's law. We check each circuit against the connective it replaces with
`equivalent`, as in [BL 03](../03/). The answer `true` means that the two are the same gate.

How can one name stand for a gate that we wire twice? A name defined by a formula is replaced by
that formula wherever it appears ([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)).
So `n` below is a NAND gate that can be wired twice. *Predict* the three answers.

```scala mdoc:passthrough
lesson.show("equivalent(not (a and a), not a)", "n := not (a and b)", "equivalent(not (n and n), a and b)",
            "na := not (a and a)", "nb := not (b and b)", "equivalent(not (na and nb), a or b)")
```

All three answers are `true`, so the NAND circuits are `not`, `and` and `or`. The names stand for
gates, not for values.

**Your turn.**

1. *By hand, then check.* Write the truth table of NOR, `not (a or b)`, and find its column. It is
   one of the six columns missing from the table above.
2. *With the tool.* NOR is universal too (forall x, section 46.1). Build `not a` and `a and b`
   from NOR alone, and check each against the connective it replaces.
3. *Explain why.* How many different gates with three inputs are there? (ADS, section 13.6,
   exercise 2(d).)

All three need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The column is `1000`. NOR is `true` only when both inputs are `false`, so its column is the
negation of the OR column `0111`.

```scala mdoc:passthrough
lesson.show("truth not (a or b)")
```

**2.** `not a` is `not (a or a)`. `a and b` is the NOR of `not a` and `not b`, both made from
NOR. This second construction is De Morgan's law again: `not (not a or not b)` is `a and b`.
`equivalent` answers `true` for both:

```scala mdoc:passthrough
lesson.show("equivalent(not (a or a), not a)", "ma := not (a or a)", "mb := not (b or b)",
            "equivalent(not (ma or mb), a and b)")
```

**3.** There are `256`. Three inputs give `2³ = 8` rows, and each row can give `0` or `1`
independently. So there are `2⁸` columns:

```scala mdoc:passthrough
lesson.show("2^(2^3)")
```

</details>

## Adding bits

**Read:** ADS, Example 13.7.17 and Figure 13.7.19 in
[section 13.7](https://discretemath.org/ads/s-logic-design.html). They go from a table of outputs
to a circuit. ADS builds no adder, so this cycle builds one from the gates of that section. Study
them before going on.

**Key idea.**

- Two bits add up to `0`, `1` or `2`, and that takes two binary digits: `0 + 0 = 00`,
  `0 + 1 = 1 + 0 = 01`, `1 + 1 = 10`. The units digit is `a xor b`, the *sum*. The twos digit is
  `a and b`, the *carry*. That pair of gates is a *half adder*.
- A column of a longer addition adds three bits: `a`, `b` and the carry from the column to its
  right, `cin`. The *full adder* gives two outputs. The sum is `a xor b xor cin`, which is `1`
  when an odd number of the inputs are `1`. The carry out is `(a and b) or (cin and (a xor b))`,
  which is `1` when at least two inputs are `1`.
- **The full adder is two half adders and an `or`.** The first half adder adds `a` and `b`. The
  second adds `cin` to their sum. Either of them may produce the carry.
- With three inputs, a table has `2³ = 8` rows.
- The usual trap: `or` is not addition. On two `1`s it gives `1` and loses the carry. The `and`
  of the half adder keeps that carry.

**Worked example.** What is one plus one, through a half adder? Bind both inputs to `true`, and
read the sum and the carry. Then free the names again with `unset`
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), so that later formulas stay
symbolic ([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). *Predict* the two
answers.

```scala mdoc:passthrough
lesson.show("a := true", "b := true", "a xor b", "a and b", "unset a", "unset b")
```

The sum is `0` and the carry is `1`. Together they write `10`, which is two in binary.

Now the full adder, as two named formulas: `s` for the sum and `cout` for the carry out. The
columns of the table come in alphabetical order: `a`, `b`, `cin`. Count the `true` inputs on each
row, and *predict* each column from that count before you open the block.

```scala mdoc:passthrough
lesson.show("s := a xor b xor cin", "cout := (a and b) or (cin and (a xor b))", "truth s", "truth cout")
```

You might wonder how Leonardo groups `a xor b xor cin`. It groups the formula from the left.
`xor` is associative, so the grouping does not change the gate. Now read each row as an addition.
The row `true false true` is `1 + 0 + 1 = 2`, which is `10` in binary. So the sum is `false` and
the carry is `true`. Here is the same row again, this time by binding the inputs:

```scala mdoc:passthrough
lesson.show("a := true", "b := false", "cin := true", "s", "cout", "unset a", "unset b", "unset cin")
```

**Your turn.**

1. *By hand, then check.* What are the sum and the carry out of a full adder when all three
   inputs are `1`? Which number do they write?
2. *With the tool.* Show that the carry out is the *majority* of the three inputs. It is `1`
   exactly when at least two of `a`, `b`, `cin` are `1`, which is
   `(a and b) or (a and cin) or (b and cin)`. (ADS, section 13.7, exercise 8, asks for a majority
   circuit.)
3. *Explain why.* Why can the full adder's sum not be `a or b or cin`? On which rows do the two
   differ?

The link opens the REPL with `s` and `cout` defined:

```scala mdoc:passthrough
lesson.prepare("s := a xor b xor cin", "cout := (a and b) or (cin and (a xor b))")
```

<details markdown="1">
<summary>Solutions</summary>

**1.** Both are `1`, and together they write `11`, which is three in binary: `1 + 1 + 1 = 3`.
Three inputs are `true`, an odd number, so the sum is `1`. At least two inputs are `true`, so the
carry is `1`.

```scala mdoc:passthrough
lesson.show("a := true", "b := true", "cin := true", "s", "cout", "unset a", "unset b", "unset cin")
```

**2.** The two formulas are equivalent: `equivalent` answers `true`. Why? When `a` and `b` are
both `1`, both formulas are `1`. Otherwise at most one of `a` and `b` is `1`. Then both formulas
are `1` exactly when one of them is `1` and `cin` is too. `cin and (a xor b)` says this once, and
`(a and cin) or (b and cin)` says it in two pieces.

```scala mdoc:passthrough
lesson.show("equivalent(cout, (a and b) or (a and cin) or (b and cin))")
```

**3.** `or` is `1` as soon as one input is `1`, and it stays `1` for two inputs. But with two
inputs at `1`, the sum digit must be `0`, because the two ones went into the carry. The `xor` of
the two formulas is `true` exactly on the three rows with two inputs `true`:

```scala mdoc:passthrough
lesson.show("truth s xor (a or b or cin)")
```

On the row with all three inputs `true`, the two formulas agree, because the sum digit of
`3 = 11` is `1` again.

</details>

## Recall

Close this page and write down, without looking:

1. how many gates with two inputs there are, and why;
2. how NAND alone gives `not`, `and` and `or`;
3. the outputs of a half adder and of a full adder, as formulas.

<details markdown="1">
<summary>Compare with</summary>

1. There are sixteen. Two inputs give four rows, and each row gives `0` or `1`, so there are
   `2⁴` columns. With `n` inputs there are `2^(2ⁿ)`.
2. `not a` is `not (a and a)`. `a and b` is NAND applied to two copies of `not (a and b)`.
   `a or b` is NAND applied to `not a` and `not b`.
3. The half adder has the sum `a xor b` and the carry `a and b`. The full adder has the sum
   `a xor b xor cin` and the carry out `(a and b) or (cin and (a xor b))`, which is the majority
   of the three inputs.

</details>

## Mixed practice

1. Is the half adder's sum `a xor b` equivalent to `(a or b) and not (a and b)`?
2. Is `(a xor b) and (a and b)` satisfiable? What does the answer say about the two lamps of a
   half adder?
3. Is `(a and b) implies (a or b)` a tautology? Read it as two gates: when the AND lamp is lit,
   what does the OR lamp do?
4. An adder for two numbers of four bits each has eight input bits. How many rows does its truth
   table have?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** Yes: `equivalent` answers `true` ([BL 03](../03/)). The second formula reads "one or the
other, but not both". It builds XOR from AND, OR and NOT, as ADS section 13.7, exercise 7 asks.

```scala mdoc:passthrough
lesson.show("equivalent(a xor b, (a or b) and not (a and b))")
```

**2.** No. Every row is `false`, so the formula is unsatisfiable ([BL 06](../06/)). The carry
needs both inputs at `1`, and then the sum is `0`. So the two lamps of a half adder are never lit
together.

```scala mdoc:passthrough
lesson.show("truth (a xor b) and (a and b)")
```

**3.** Yes: every row is `true` ([BL 06](../06/)). An implication is false only on a row where
its premise is true and its conclusion false. The one row that lights the AND lamp has both
inputs at `1`, and that row lights the OR lamp too.

```scala mdoc:passthrough
lesson.show("truth (a and b) implies (a or b)")
```

**4.** There are `256`. Every input doubles the number of rows ([BL 06](../06/)), so eight inputs
give `2⁸`. Leonardo prints tables of up to sixteen names, so it can write this one.

```scala mdoc:passthrough
lesson.show("2^8")
```

</details>

## More practice

Try ADS's exercises at the end of three sections. In
[section 3.3](https://discretemath.org/ads/s-equivalence-implication.html), exercise 8 builds
`not`, `and` and `or` from the Sheffer stroke. In
[section 13.6](https://discretemath.org/ads/s-boolean-expressions.html), exercise 1(a) and (b)
are about the sixteen functions of two inputs. In
[section 13.7](https://discretemath.org/ads/s-logic-design.html), exercise 7 asks for an XOR
circuit from AND, OR and NOT gates.

## Next

[BL 07B](../07b/) puts the full adder to work, and repeats it once for each column. A row of bits
is a number, written in binary. Two such numbers add column by column, with one full adder per
column, and each carry out goes to the column on its left.

## Sources and licence

This lesson adapts Doerr and Levasseur, *Applied Discrete Structures* (CC BY-NC-SA 3.0,
[discretemath.org](https://discretemath.org/)), and is shared under CC BY-NC-SA 4.0, which that
licence allows. Its worked examples and some exercises come from the book: Definition 3.3.14,
Example 13.6.2, Figures 13.7.4 and 13.7.5, exercise 2(d) of section 13.6, and exercises 7 and 8
of section 13.7. The constructions of `not` and `and` from NOR come from Magnus, Button, Trueman
and Zach, *forall x: Calgary* (CC BY 4.0,
[forallx.openlogicproject.org](https://forallx.openlogicproject.org/)), section 46.1.
**Changes:** the computations are done with Leonardo, where the book uses Sage. The half adder and
the full adder are the course's own, and so is the prose. No passage of either book is
reproduced. The warm-up is the course's own. The comic is the course's own, set in Comic Neue
(SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
