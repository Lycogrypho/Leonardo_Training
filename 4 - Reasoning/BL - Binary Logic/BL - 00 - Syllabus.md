---
title: "BL - Binary Logic"
permalink: /bl/
parent: "Reasoning"
nav_order: 1
has_children: true
---
# BL - Binary Logic: syllabus

## Purpose

Propositional logic as an algebra, computed. Every law is checked by its truth table, and every
simplification and normal form is checked the same way. BL opens the Reasoning path: **TL** and
**FL** then widen its two truth values to three and to a whole interval, and the path shows which
laws survive each step.

The book explains and proves; the lessons compute. A truth table settles a question about a small
formula at once, and Leonardo writes the table that would take a page by hand.

## Prerequisites

None, neither another course nor experience with Leonardo. The first lesson points to Leonardo's
five-minute start.

## Base texts

- Lehman, Leighton and Meyer, [*Mathematics for Computer
  Science*](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29)
  (MIT; LibreTexts edition, CC BY-NC-SA 4.0), chapter 3, *Logical Formulas*: the primary book for
  lessons 01 to 06. The lessons link it at section level. Its online edition carries no problems,
  so the exercises for further practice come from the two books below.
- Doerr and Levasseur, [*Applied Discrete Structures*](https://discretemath.org/ads/index-ads.html)
  (CC BY-NC-SA 3.0): the primary book for lessons 07A (sections 13.6 and 13.7) and 07B (section 1.4), and chapter 3,
  *Logic*, for alternative presentations and exercises.
- Magnus, Button, Trueman and Zach, [*forall x: Calgary*](https://forallx.openlogicproject.org/)
  (CC BY 4.0), for alternative presentations and exercises on truth tables, the semantic concepts
  and normal forms.

Cited as readings only: Penfield, *Information and Entropy* (MIT OpenCourseWare 6.050J, CC
BY-NC-SA 4.0), sections 1.1, 1.2 and 2.6, for lessons 07A and 07B; Wienand, *Computer Science from the
Bottom Up* (CC BY-SA 3.0), chapter 2, on binary and hexadecimal; and OpenStax *Contemporary
Mathematics*, chapter 2, an easier first reading for lessons 01 to 03 (it calls a tautology
"valid").

## Lessons

Each lesson takes about an hour.

| # | Lesson | Reading | Computed with Leonardo |
|---|---|---|---|
| 01 | Propositions and connectives | MCS [3.1](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.01%3A_Propositions_from_Propositions) | `and`, `or`, `not`, `implies`, `iff`, `xor`, `true`, `false`; a formula evaluated by binding its variables |
| 02 | Truth tables | MCS [3.1](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.01%3A_Propositions_from_Propositions)-[3.2](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.02%3A_Propositional_Logic_in_Computer_Programs) | `truth`; the condition of a program as a formula |
| 03 | Equivalence and the algebraic laws | MCS [3.3](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.03%3A_Equivalence_and_Validity)-[3.4](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions) | two formulas compared with `equivalent`, and by the truth table of their `xor` to see where they differ; the laws checked one by one |
| 04 | Simplification | MCS [3.4](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions) | `simplify` and what it does on its own; the other steps by the laws, each checked by `equivalent` |
| 05 | Normal forms | MCS [3.4](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.04%3A_The_Algebra_of_Propositions) | `cnf`, `dnf`, each checked by `equivalent`; a disjunctive form read off a truth table |
| 06 | Validity and satisfiability | MCS [3.3](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.03%3A_Equivalence_and_Validity), [3.5](https://eng.libretexts.org/Bookshelves/Computer_Science/Programming_and_Computation_Fundamentals/Mathematics_for_Computer_Science_%28Lehman_Leighton_and_Meyer%29/01%3A_Proofs/03%3A_Logical_Formulas/3.05%3A_The_SAT_Problem) | validity and satisfiability read from a truth table; an argument as one implication; why a table doubles with every variable |
| 07A | Bits, gates and adders | ADS [13.6](https://discretemath.org/ads/s-boolean-expressions.html)-[13.7](https://discretemath.org/ads/s-logic-design.html) | the sixteen functions of two inputs, the half adder and the full adder from `xor` and `and`, NAND alone |
| 07B | Binary numbers | ADS [1.4](https://discretemath.org/ads/s-binary_Representation_of_Positive_Integers.html) | `tobase` and the `0b` and `0x` literals |

## Outside the course

- Predicate logic and quantifiers (MCS 3.6), sets and Venn diagrams: Leonardo has none of them.
- Proofs: the book carries them.
- Minimal two-level forms (Karnaugh maps, the Quine-McCluskey method): the methods are not taught,
  though Leonardo's `mindnf` and `mincnf` compute such forms.
- Signed binary and two's complement: `tobase` converts non-negative integers only.
