---
title: "BL 07B - Binary numbers"
permalink: /bl/07b/
nav_order: 8
parent: "BL - Binary Logic"
grand_parent: "Reasoning"
---

# BL 07B - Binary numbers

**Goal:** write a number in binary and in hexadecimal, read one back in decimal, and add two
binary numbers by hand, one full adder per column.

**Before you start**

- **Prerequisites:** [BL 07A](../07a/), its full adder above all, and [BL 06](../06/), a
  tautology read from a table, for the mixed practice.
- **Study first:** Doerr and Levasseur, *Applied Discrete Structures* (ADS),
  [section 1.4, Binary Representation of Positive Integers](https://discretemath.org/ads/s-binary_Representation_of_Positive_Integers.html).
- **Alternatives:** Wienand, *Computer Science from the Bottom Up*, chapter 2, on binary and
  hexadecimal.
- **Time:** one session of about 25 minutes, and twenty-five minutes for the warm-up, "Where the
  habit fails", the recall and the mixed practice.

**You will use:** the literals
[`0b` and `0x`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#base-conversion),
[`tobase`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#base-conversion),
[`rationalize`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#repl-session-commands), and
[`floor` and `mod`](https://lycogrypho.github.io/Leonardo/cheatsheet.html#integer-parts), all
new; and, as in every lesson of the course,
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

1. A half adder gets `a = 1` and `b = 1`. Which of its two lamps lights, and which number do the
   two lamps write? ([BL 07A](../07a/))
2. Write the sum and the carry out of a full adder as formulas of `a`, `b` and `cin`.
   ([BL 07A](../07a/))
3. Is `p and not p` satisfiable? ([BL 06](../06/))

<details markdown="1">
<summary>Answers</summary>

1. The carry lamp lights and the sum lamp stays dark: the sum `a xor b` is `0`, the carry
   `a and b` is `1`, and together they write `10`, two in binary.
2. The sum is `a xor b xor cin`, `1` when an odd number of the inputs are; the carry out is
   `(a and b) or (cin and (a xor b))`, `1` when at least two are.
3. No. On each of the two rows, `p` and `not p` have opposite values, so their `and` is `false`
   on both: the formula is unsatisfiable.

</details>

To check them in Leonardo, open the [browser REPL](https://lycogrypho.github.io/Leonardo/app/).

## Introduction

[BL 07A](../07a/) built a full adder: three bits in, a sum bit and a carry out. Put several in a
row, each passing its carry out to the one on its left, and the row adds whole numbers. This
lesson reads a row of bits the way that row of adders does: as a number in binary, the counting
of a machine with only two digits.

Think of a car's odometer whose wheels carry only the digits `0` and `1`. Each kilometre turns the
rightmost wheel one step. A wheel that turns past `1` falls back to `0` and pushes the wheel on
its left one step: that push is the **carry**. From `0111`, seven, one more kilometre sends every
`1` back to `0` and the push runs all the way to the fourth wheel: `1000`, eight. Each wheel
counts twice as much as the wheel on its right, and that is all a binary number is.

![Two panels. Left: a stick figure points at a car's odometer with four wheels showing 0 1 1 1, labelled 8, 4, 2 and 1 underneath, and says: 0111, that's 4 + 2 + 1, seven kilometres. Right: after one more kilometre the odometer shows 1 0 0 0, with curved arrows from each wheel to the wheel on its left; the figure says: one more, every 1 rolls back to 0 and pushes the next wheel, 1000, eight. The caption says that each wheel of a binary odometer shows only 0 or 1 and counts twice the wheel on its right; that a wheel turning past 1 falls back to 0 and pushes the next one a step, and that push is the carry; and that 0111 is 4 + 2 + 1 = 7, and one kilometre more sends the carry to the last wheel: 1000, eight.](BL%20-%2007B%20-%20Comic.svg)

The lesson has one cycle, **binary numbers**: a number written in base 2 and in base 16, read
back in decimal, and two binary numbers added with a full adder per column. "Where the habit
fails" then shows two habits of ordinary arithmetic that break on bits.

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
- Two binary numbers add column by column from the right, and each column is a full adder
  ([BL 07A](../07a/)): its carry out is the next column's carry in.
- The usual trap: the digits alone do not say the number. `10` is ten in decimal, two in binary
  and sixteen in hexadecimal.

**Worked example.** First switch on the two settings every page of this course starts with:
exact arithmetic ([Leonardo R8](https://lycogrypho.github.io/Leonardo/lessons/r8.html)) and the
stacked display ([R6](https://lycogrypho.github.io/Leonardo/lessons/r6.html)), which also writes a
formula with only the brackets it needs.

```scala mdoc:passthrough
lesson.show("exact on", "pretty on")
```

ADS Example 1.4.1 converts `41`: `41 = 2·20 + 1`, `20 = 2·10 + 0`,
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

1. what each bit of a binary number weighs, and how to read a binary number in decimal;
2. how to write a number in binary, and in hexadecimal;
3. how to add two binary numbers.

<details markdown="1">
<summary>Compare with</summary>

1. From the right, `1`, `2`, `4`, `8`, and so on: each bit weighs twice the bit on its right. The
   number is the sum of the weights of the bits that are `1`: `101001` is `32 + 8 + 1 = 41`.
2. Divide by `2` repeatedly and read the remainders from the last. For hexadecimal, split the
   bits into groups of four from the right and write each group as one digit, `0` to `9` and `A`
   to `F`.
3. Column by column from the right, with a full adder per column, passing each carry out to the
   next column; the last carry out becomes a new leftmost digit.

</details>

## Mixed practice

1. Add `1101 + 0111` in binary by hand, with a full adder per column, and check the result with
   Leonardo.
2. Which number is `0xFF`, and how is it written in binary?
3. In exercise 1, the second column from the right adds `a = 0`, `b = 1` and the carry
   `cin = 1` from the first column. Define the full adder of [BL 07A](../07a/), bind those inputs,
   and read its sum and its carry out.
4. Is `(a xor b) or (a iff b)` a tautology? Compare the columns of XOR and of equivalence in the
   table of gates of [BL 07A](../07a/).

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

**2.** `255`, which is `11111111`: each `F` is fifteen, the four bits `1111`. Eight bits, a
byte, hold at most `2⁸ - 1 = 255`.

```scala mdoc:passthrough
lesson.show("rationalize(0xFF)", "tobase(255, 2)")
```

**3.** The sum is `0` and the carry out `1`: `0 + 1 + 1 = 2`, which is `10` in binary, as the
second column of exercise 1 found. The inputs come from the second bits from the right of `1101`
and `0111`, and from the carry out of the first column.

```scala mdoc:passthrough
lesson.show("s := a xor b xor cin", "cout := (a and b) or (cin and (a xor b))", "a := false", "b := true",
            "cin := true", "s", "cout", "unset a", "unset b", "unset cin")
```

**4.** Yes: every row is `true` ([BL 06](../06/)). The column of XOR is `0110` and that of
equivalence `1001`: each is the other negated, so on every row exactly one of the two is `true`.

```scala mdoc:passthrough
lesson.show("truth (a xor b) or (a iff b)")
```

</details>

## More practice

ADS's exercises at the end of
[section 1.4](https://discretemath.org/ads/s-binary_Representation_of_Positive_Integers.html),
exercises 2, 4, 5 and 6.

## Next

BL ends here, and the Reasoning path goes on with [TL](../../tl/). Its truth values widen from two
to three, `false`, `unknown` and `true`, and the laws of this course are checked again, to see
which of them survive.

## Sources and licence

This lesson adapts Doerr and Levasseur, *Applied Discrete Structures* (CC BY-NC-SA 3.0,
[discretemath.org](https://discretemath.org/)), and is shared under CC BY-NC-SA 4.0, which that
licence allows. Its worked examples and some exercises come from the book: Example 1.4.1 and
Algorithm 1.4.2, and exercises 1(d), 3(d) and 7 of section 1.4.
**Changes:** the computations are done with Leonardo where the book uses Sage; the binary
additions are the course's own; and the prose is this course's own. No passage of the book is
reproduced. The warm-up is the course's own. The comic is the course's own, set in Comic Neue
(SIL Open Font License 1.1).

*Checked against Leonardo 3.9.0.*
