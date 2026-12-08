---
title: "BL 07 - Bits, gates and number bases"
permalink: /bl/07/
nav_order: 7
parent: "BL - Binary Logic"
grand_parent: "Reasoning"
---

# BL 07 - Bits, gates and number bases

**Goal:** read a truth value as a bit, build a circuit that adds bits from `xor`, `and` and `or`,
build the other connectives from NAND alone, and write a number in binary and add two binary
numbers by hand.

**Before you start**

- **Prerequisites:** [BL 01](../01/) to [BL 06](../06/). This lesson leans most on
  [BL 03](../03/), equivalence checked with `equivalent`, and on [BL 06](../06/), validity
  and satisfiability read from a table.
- **Study first:** Doerr and Levasseur, *Applied Discrete Structures* (ADS),
  [section 1.4, Binary Representation of Positive Integers](https://discretemath.org/ads/s-binary_Representation_of_Positive_Integers.html),
  [section 13.6, Boolean Expressions](https://discretemath.org/ads/s-boolean-expressions.html),
  [section 13.7, A Brief Introduction to Switching Theory and Logic Design](https://discretemath.org/ads/s-logic-design.html),
  and subsection 3.3.4, A Universal Operation, of
  [section 3.3, Equivalence and Implication](https://discretemath.org/ads/s-equivalence-implication.html).
- **Alternatives:** Magnus, Button, Trueman and Zach, *forall x: Calgary*,
  [chapter 46, Functional completeness](https://forallx.openlogicproject.org/html/Ch46.html), for
  NAND and NOR. For the bit itself, Penfield, *Information and Entropy* (MIT OpenCourseWare
  6.050J), sections 1.1, 1.2 and 2.6.
- **Time:** three sessions of about 25 minutes, and fifteen minutes for the warm-up, "Where the
  habit fails", the recall and the mixed practice.

**You will use:** the literals
[`0b` and `0x`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#base-conversion),
[`tobase`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#base-conversion),
[`rationalize`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands), and
[`floor` and `mod`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#integer-parts), all
new; [`equivalent`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#connectives), as in
[BL 03](../03/); and, as in every lesson of the course,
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

Answer on paper before opening the answers.

1. The result column of a formula's truth table reads `true`, `false`, `true`, `true`. Is the
   formula a tautology? Is it satisfiable? ([BL 06](../06/))
2. Is `(p implies q) or (q implies p)` a tautology? ([BL 06](../06/))
3. Which line checks in Leonardo that `not (p or q)` and `not p and not q` are equivalent, and
   what does its table show when they are? ([BL 03](../03/))

<details markdown="1">
<summary>Answers</summary>

1. Satisfiable, but not a tautology: one row is `true`, which is enough for satisfiable, and one
   row is `false`, which rules out a tautology.
2. Yes. A row that makes `p implies q` false has `p` true and `q` false, and on that row
   `q implies p` is true. So no row makes both disjuncts false, and every row is `true`.
3. `equivalent(not (p or q), not p and not q)`, which answers `true`. The table of their `xor`
   would be `false` on every row: it is `true` only where the two formulas differ.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

Every formula of this course has been a function from truth values to a truth value. Write `1`
for `true` and `0` for `false`, and the same formula is a function from bits to a bit: a
**gate**. Wire gates together and you have a circuit, and a big enough circuit is a computer.
This lesson builds the smallest useful one, a circuit that adds, and then writes numbers the way
that circuit sees them: in binary.

Think of a bit as a switch. Closed, current flows: `1`, `true`. Open, it does not: `0`, `false`.
Two switches in a row light a lamp only when both are closed, which is `and`; side by side, when
either is, which is `or`. A circuit that adds two bits needs two lamps, because one plus one is
two, and two in binary is `10`: the units lamp stays dark and the lamp for the next column, the
**carry**, lights.

![Two panels. Left: a stick figure points at a circuit with a battery, two switches in series labelled a and b, and a lamp; switch a is closed, switch b is open, and the lamp is dark. The figure says that b is open, so the lamp is dark: in series, that is a and b. Right: a box labelled half adder has two input switches, a = 1 and b = 1, and two lamps, sum and carry; the sum lamp is dark and the carry lamp is lit. One figure asks whether one plus one leaves the sum lamp dark; the other answers that the carry is lit, and 1 + 1 is 10 in binary.](BL%20-%2007%20-%20Comic.svg)

The lesson has three cycles: **bits and gates**, with the sixteen functions of two inputs and
NAND, which builds all the others; **adding bits**, with the half adder and the full adder; and
**binary numbers**, where the full adder adds two numbers column by column.

## Bits and gates

**Read:** ADS, [section 13.7](https://discretemath.org/ads/s-logic-design.html) up to its
exercises, Example 13.6.2 in
[section 13.6](https://discretemath.org/ads/s-boolean-expressions.html), and subsection 3.3.4 of
[section 3.3](https://discretemath.org/ads/s-equivalence-implication.html). Study them before
going on.

**Key idea.**

- A **bit** is a truth value written as a digit: `1` is `true`, `0` is `false`. A **gate** is a
  formula read as a circuit: bits in, one bit out.
- Switches in series realise `and`, switches in parallel realise `or` (ADS, Figures 13.7.4 and
  13.7.5). ADS writes them `x₁·x₂` and `x₁ + x₂`.
- A gate with two inputs has four input rows, and each row can give `0` or `1`, so there are
  `2⁴ = 16` such functions (ADS, Example 13.6.2). With `n` inputs there are `2^(2ⁿ)`.
- **NAND**, `not (a and b)`, is ADS's Sheffer stroke `p | q` (Definition 3.3.14). It is
  **universal**: `not`, `and` and `or`, and so every gate, can be built from NAND alone.
- The usual trap: sixteen functions, but endlessly many formulas. Two formulas with the same
  column are the same gate, and `equivalent` tells you so.

The familiar gates, with the result column read top to bottom in the order Leonardo prints the
rows, `(a, b)` = `00`, `01`, `10`, `11`:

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

**Worked example.** First switch on the two settings every page of this course starts with:
exact arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)) and the
stacked display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)), which also writes a
formula with only the brackets it needs.

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

Four gates of the table. *Predict* each column before you open the block.

```scala mdoc:passthrough
lesson.show("truth a and b", "truth a or b", "truth a xor b", "truth not (a and b)")
```

Read `true` as a lit lamp: AND lights on the last row only, NAND on every row but the last.

Now NAND alone. Fed the same input twice, NAND is `not`: `not (a and a)` is `not a`. Feeding a
NAND's output into both inputs of a second one undoes the outer `not` and leaves `and`. Feeding
the two negations into a third gives `or`, by De Morgan. Each is checked against the connective it
replaces with `equivalent`, as in [BL 03](../03/): `true` means the two are the same gate. A name
defined by a formula is replaced by that formula wherever it appears
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), so `n` below is a NAND gate that
can be wired twice. *Predict* the three answers.

```scala mdoc:passthrough
lesson.show("equivalent(not (a and a), not a)", "n := not (a and b)", "equivalent(not (n and n), a and b)",
            "na := not (a and a)", "nb := not (b and b)", "equivalent(not (na and nb), a or b)")
```

All three are `true`, so the NAND circuits are `not`, `and` and `or`: the names stand for gates,
not for values.

**Your turn.**

1. *By hand, then check.* Write the truth table of NOR, `not (a or b)`, and find its column. It is
   one of the six columns missing from the table above.
2. *With the tool.* NOR is universal too (forall x, section 46.1). Build `not a` and `a and b`
   from NOR alone, and check each against the connective it replaces.
3. *Explain why.* How many different gates with three inputs are there? (ADS, section 13.6,
   exercise 2(d).)

They need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** The column is `1000`: NOR is `true` only when both inputs are `false`, the negation of the
OR column `0111`.

```scala mdoc:passthrough
lesson.show("truth not (a or b)")
```

**2.** `not a` is `not (a or a)`, and `a and b` is the NOR of `not a` and `not b`, both made
from NOR. The second is De Morgan again: `not (not a or not b)` is `a and b`. `equivalent`
answers `true` for both:

```scala mdoc:passthrough
lesson.show("equivalent(not (a or a), not a)", "ma := not (a or a)", "mb := not (b or b)",
            "equivalent(not (ma or mb), a and b)")
```

**3.** `256`. Three inputs give `2³ = 8` rows, and each row can give `0` or `1` independently,
so there are `2⁸` columns:

```scala mdoc:passthrough
lesson.show("2^(2^3)")
```

</details>

## Adding bits

**Read:** ADS, Example 13.7.17 and Figure 13.7.19 in
[section 13.7](https://discretemath.org/ads/s-logic-design.html), which go from a table of
outputs to a circuit. ADS builds no adder; this cycle builds one from the gates of that section.
Study them before going on.

**Key idea.**

- Two bits add up to `0`, `1` or `2`, which takes two binary digits: `0 + 0 = 00`,
  `0 + 1 = 1 + 0 = 01`, `1 + 1 = 10`. The units digit is `a xor b`, the **sum**; the twos digit
  is `a and b`, the **carry**. That pair of gates is a **half adder**.
- A column of a longer addition adds three bits: `a`, `b` and the carry from the column to its
  right, `cin`. The **full adder** gives the sum `a xor b xor cin`, which is `1` when an odd
  number of the inputs are, and the carry out `(a and b) or (cin and (a xor b))`, which is `1`
  when at least two are.
- The full adder is two half adders and an `or`: the first adds `a` and `b`, the second adds
  `cin` to their sum, and either may produce the carry.
- With three inputs, a table has `2³ = 8` rows.
- The usual trap: `or` is not addition. It loses the carry (see "Where the habit fails").

**Worked example.** One plus one, through a half adder: bind both inputs to `true`, read the sum
and the carry, and free the names again with `unset`
([R3](https://lycogrypho.github.io/Leonardo/lessons/r3.html)), so that later formulas stay
symbolic ([R2](https://lycogrypho.github.io/Leonardo/lessons/r2.html)). *Predict* the two
answers.

```scala mdoc:passthrough
lesson.show("a := true", "b := true", "a xor b", "a and b", "unset a", "unset b")
```

The sum is `0` and the carry is `1`: the answer is `10`, two in binary.

Now the full adder, as two named formulas, `s` for the sum and `cout` for the carry out. The
columns come in alphabetical order, `a`, `b`, `cin`. *Predict* each column from the row's count of
`true` inputs before you open the block.

```scala mdoc:passthrough
lesson.show("s := a xor b xor cin", "cout := (a and b) or (cin and (a xor b))", "truth s", "truth cout")
```

Leonardo groups `a xor b xor cin` from the left; `xor` is associative, so the grouping does not
change the gate. Read each row as an addition. The row `true false true` is `1 + 0 + 1 = 2`,
which is `10` in binary: the sum is `false` and the carry `true`. The same row, by binding the
inputs:

```scala mdoc:passthrough
lesson.show("a := true", "b := false", "cin := true", "s", "cout", "unset a", "unset b", "unset cin")
```

**Your turn.**

1. *By hand, then check.* What are the sum and the carry out of a full adder when all three
   inputs are `1`? Which number do they write?
2. *With the tool.* Show that the carry out is the **majority** of the three inputs: it is `1`
   exactly when at least two of `a`, `b`, `cin` are, which is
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

**1.** Both are `1`, and they write `11`, three in binary: `1 + 1 + 1 = 3`. Three inputs are
`true`, an odd number, so the sum is `1`; at least two are, so the carry is `1`.

```scala mdoc:passthrough
lesson.show("a := true", "b := true", "cin := true", "s", "cout", "unset a", "unset b", "unset cin")
```

**2.** The two formulas are equivalent: `equivalent` answers `true`. When
`a` and `b` are both `1`, both formulas are `1`. Otherwise at most one of them is `1`, and both
formulas are `1` exactly when one of them is and `cin` is too: `cin and (a xor b)` says it once,
`(a and cin) or (b and cin)` says it in two pieces.

```scala mdoc:passthrough
lesson.show("equivalent(cout, (a and b) or (a and cin) or (b and cin))")
```

**3.** `or` is `1` as soon as one input is, and stays `1` for two inputs, where the sum digit
must be `0` because the two ones went into the carry. The `xor` of the two formulas is `true`
exactly on the three rows with two inputs `true`:

```scala mdoc:passthrough
lesson.show("truth s xor (a or b or cin)")
```

On the row with all three `true` they agree, because the sum digit of `3 = 11` is `1` again.

</details>

## Binary numbers

**Read:** ADS, [section 1.4](https://discretemath.org/ads/s-binary_Representation_of_Positive_Integers.html).
Study it before going on.

**Key idea.**

- A row of bits is a number. The rightmost bit counts `1`, the next `2`, then `4`, `8`, and so on:
  `101001` in binary is `32 + 8 + 1 = 41`.
- To write `n` in binary, divide by `2` again and again. The remainders, read from the last to the
  first, are the bits (ADS, Example 1.4.1 and Algorithm 1.4.2).
- **Hexadecimal** is base 16, with the digits `0` to `9` and `A` to `F`. Each hexadecimal digit is
  four bits, so a binary number converts by groups of four from the right.
- Two binary numbers add column by column from the right, and each column is a full adder: its
  carry out is the next column's carry in.
- The usual trap: the digits alone do not say the number. `10` is ten in decimal, two in binary
  and sixteen in hexadecimal.

**Worked example.** ADS Example 1.4.1 converts `41`: `41 = 2·20 + 1`, `20 = 2·10 + 0`,
`10 = 2·5 + 0`, `5 = 2·2 + 1`, `2 = 2·1 + 0`, `1 = 2·0 + 1`. Read upwards, the remainders give
`101001`. Each step is a quotient and a remainder: `floor(41/2)` is the quotient and
`mod(41, 2)` the remainder, and the next step starts from the quotient:

```scala mdoc:passthrough
lesson.show("floor(41/2)", "mod(41, 2)", "floor(20/2)", "mod(20, 2)")
```

In Leonardo a binary number is typed with the prefix `0b`, and `tobase(n, b)` writes `n` in base
`b`, all the steps at once. *Predict* the last three answers.

```scala mdoc:passthrough
lesson.show("0b101001", "rationalize(0b101001)", "41 == 0b101001", "tobase(41, 2)", "tobase(41, 16)",
            "tobase(41, 3)")
```

A binary number comes back in binary, because Leonardo keeps the base on the value;
`rationalize` writes it in decimal, and `==` confirms that it is `41`. In hexadecimal,
`101001` splits from the right as `10 1001`, that is `0010 1001`, the digits `2` and `9`: `0x29`.
Base 3 has no prefix of its own, so its answer is the call itself; by hand, `41` is `1112` in
base 3, since `27 + 9 + 3 + 2 = 41`.

Now an addition, `1011 + 0110`, that is `11 + 6`, worked by hand with a full adder per column:

| Column, from the right | `a` | `b` | `cin` | sum | carry out |
|---|---|---|---|---|---|
| 1 | 1 | 0 | 0 | 1 | 0 |
| 2 | 1 | 1 | 0 | 0 | 1 |
| 3 | 0 | 1 | 1 | 0 | 1 |
| 4 | 1 | 0 | 1 | 0 | 1 |

Each line is a row of the full adder's table. The last carry out becomes a fifth digit, so the sum
is `10001`, which is `16 + 1 = 17`. *Predict* what Leonardo answers for the second number alone
and for the sum of the two literals.

```scala mdoc:passthrough
lesson.show("0b0110", "0b1011 + 0b0110", "tobase(0b1011 + 0b0110, 2)")
```

The leading zero only lines up the columns, and Leonardo drops it: `0b0110` comes back as
`0b110`, the same six. Arithmetic on binary literals is done in decimal, and the sum comes back
as the decimal `17`; `tobase` writes it in binary again, `0b10001`, as the table found.

**Your turn.**

1. *By hand, then check.* Write `100` in binary. (ADS, section 1.4, exercise 1(d).)
2. *With the tool.* Which number is `10011110000` in binary, and how is it written in
   hexadecimal? (ADS, section 1.4, exercise 3(d).)
3. *Explain why.* A binary number that ends in two zeros is a multiple of `4`. Why? What does a
   binary number ending in `k` zeros divide by? (ADS, section 1.4, exercise 7.)

They need only the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

<details markdown="1">
<summary>Solutions</summary>

**1.** `1100100`, which is `64 + 32 + 4`. Dividing by `2`: `100`, `50`, `25`, `12`, `6`, `3`, `1`
leave the remainders `0`, `0`, `1`, `0`, `0`, `1`, `1`, read upwards from the last.

```scala mdoc:passthrough
lesson.show("tobase(100, 2)")
```

**2.** It is `1264`, and `0x4F0` in hexadecimal. In groups of four from the right the bits are
`100 1111 0000`, the digits `4`, `F` (fifteen) and `0`, and `4·256 + 15·16 = 1264`.

```scala mdoc:passthrough
lesson.show("rationalize(0b10011110000)", "tobase(0b10011110000, 16)")
```

**3.** By `2ᵏ`. The bits weigh `1`, `2`, `4`, `8`, and so on. When the last two are `0`, every bit
left weighs `4` or more, and each of those weights is a multiple of `4`; with `k` zeros at the
end, every weight left is a multiple of `2ᵏ`. Seen the other way, multiplying by `4` shifts the
bits two places to the left: `41` is `101001`, and `4·41 = 164` is `10100100`.

```scala mdoc:passthrough
lesson.show("tobase(4*41, 2)")
```

</details>

## Where the habit fails

Two habits from ordinary arithmetic break on bits. ADS 13.7 writes `or` as `x₁ + x₂`, and in
that notation `1 + 1 = 1`: one lit lamp, and nothing carried. In arithmetic `1 + 1` is two, `10`
in binary, and only the pair of gates `xor` and `and` computes it. The second habit is Leonardo's:
`+` on two binary literals does not answer in binary. *Predict* the three answers.

```scala mdoc:passthrough
lesson.show("true or true", "0b1 + 0b1", "tobase(0b1 + 0b1, 2)")
```

`true or true` is `true`, the lamp without the carry. `0b1 + 0b1` is the decimal `2`: the base
tag is kept on what you type and on what `tobase` returns, never on the result of arithmetic.
Only `tobase` writes the sum as `0b10`.

## Recall

Close this page and write down, without looking:

1. how many gates with two inputs there are, and why;
2. the outputs of a half adder and of a full adder, as formulas;
3. how NAND alone gives `not`, `and` and `or`;
4. how to write a number in binary, and how to add two binary numbers.

<details markdown="1">
<summary>Compare with</summary>

1. Sixteen: two inputs give four rows, each row gives `0` or `1`, so there are `2⁴` columns. With
   `n` inputs there are `2^(2ⁿ)`.
2. Half adder: sum `a xor b`, carry `a and b`. Full adder: sum `a xor b xor cin`, carry out
   `(a and b) or (cin and (a xor b))`, the majority of the three inputs.
3. `not a` is `not (a and a)`; `a and b` is NAND applied to two copies of `not (a and b)`;
   `a or b` is NAND applied to `not a` and `not b`.
4. Divide by `2` repeatedly and read the remainders from the last; add column by column from the
   right with a full adder, passing each carry out to the next column.

</details>

## Mixed practice

1. Add `1101 + 0111` in binary by hand, with a full adder per column, and check the result with
   Leonardo.
2. Is the half adder's sum `a xor b` equivalent to `(a or b) and not (a and b)`?
3. Is `(a xor b) and (a and b)` satisfiable? What does the answer say about the two lamps of a
   half adder?
4. Which number is `0xFF`, and how is it written in binary?
5. An adder for two numbers of four bits each has eight input bits. How many rows does its truth
   table have?

Work them in the [browser REPL](https://lycogrypho.github.io/Leonardo/app/), on paper where the
numbers are small.

<details markdown="1">
<summary>Solutions</summary>

**1.** The sum is `10100`, which is `20 = 13 + 7`. From the right, the columns add `1 + 1 + 0`
(sum `0`, carry `1`), `0 + 1 + 1` (sum `0`, carry `1`), `1 + 1 + 1` (sum `1`, carry `1`) and
`1 + 0 + 1` (sum `0`, carry `1`), and the last carry is the fifth digit.

```scala mdoc:passthrough
lesson.show("tobase(0b1101 + 0b0111, 2)")
```

**2.** Yes: `equivalent` answers `true` ([BL 03](../03/)). The second formula
reads "one or the other, but not both", and it builds XOR from AND, OR and NOT, as ADS section
13.7, exercise 7 asks.

```scala mdoc:passthrough
lesson.show("equivalent(a xor b, (a or b) and not (a and b))")
```

**3.** No: every row is `false`, so the formula is unsatisfiable ([BL 06](../06/)). The carry
needs both inputs at `1`, and then the sum is `0`: the two lamps of a half adder are never lit
together.

```scala mdoc:passthrough
lesson.show("truth (a xor b) and (a and b)")
```

**4.** `255`, which is `11111111`: each `F` is fifteen, the four bits `1111`. Eight bits, a
byte, hold at most `2⁸ - 1 = 255`.

```scala mdoc:passthrough
lesson.show("rationalize(0xFF)", "tobase(255, 2)")
```

**5.** `256`. Every input doubles the number of rows ([BL 06](../06/)), so eight inputs give
`2⁸`. Leonardo prints tables of up to sixteen names, so it can write this one.

```scala mdoc:passthrough
lesson.show("2^8")
```

</details>

## More practice

ADS's exercises at the end of
[section 1.4](https://discretemath.org/ads/s-binary_Representation_of_Positive_Integers.html),
exercises 2, 4, 5 and 6; of
[section 3.3](https://discretemath.org/ads/s-equivalence-implication.html), exercise 8, which
builds `not`, `and` and `or` from the Sheffer stroke; of
[section 13.6](https://discretemath.org/ads/s-boolean-expressions.html), exercise 1(a) and (b),
the sixteen functions of two inputs; and of
[section 13.7](https://discretemath.org/ads/s-logic-design.html), exercise 7, an XOR circuit from
AND, OR and NOT gates.

## Next

BL ends here, and the Reasoning path goes on with [TL](../../tl/). Its truth values widen from two
to three, `false`, `unknown` and `true`, and the laws of this course are checked again, to see
which of them survive.

## Sources and licence

This lesson adapts Doerr and Levasseur, *Applied Discrete Structures* (CC BY-NC-SA 3.0,
[discretemath.org](https://discretemath.org/)), and is shared under CC BY-NC-SA 4.0, which that
licence allows. Its worked examples and some exercises come from the book: Example 1.4.1 and
Algorithm 1.4.2, Definition 3.3.14, Example 13.6.2, Figures 13.7.4 and 13.7.5, exercises 1(d),
3(d) and 7 of section 1.4, exercise 2(d) of section 13.6, and exercises 7 and 8 of section 13.7.
The constructions of `not` and `and` from NOR come from Magnus, Button, Trueman and Zach,
*forall x: Calgary* (CC BY 4.0,
[forallx.openlogicproject.org](https://forallx.openlogicproject.org/)), section 46.1.
**Changes:** the computations are done with Leonardo where the book uses Sage; the half adder,
the full adder and the binary additions are the course's own; and the prose is this course's
own. No passage of either book is reproduced. The warm-up is the course's own. The comic is the
course's own, set in Comic Neue (SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
