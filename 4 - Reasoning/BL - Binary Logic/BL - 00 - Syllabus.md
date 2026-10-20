# BL - Binary Logic: preliminary syllabus

*Preliminary, 2026-10-17. The lesson list and its readings are planned; no lesson is written.
Lesson 05 uses `cnf`/`dnf` (F_0133), available from the release after 3.8.2.*

## Purpose

Propositional logic as an algebra, computed: every law checked by its truth table, and every
simplification checked by the same. The first step of the Reasoning path, which **TL** and
**FL** then generalise.

## Prerequisites

None.

## Base text

Lehman, Leighton and Meyer, *Mathematics for Computer Science* (MIT and Google; LibreTexts, CC
BY-NC-SA 4.0), chapter 3, *Logical Formulas*: connectives with their truth tables, equivalence
and validity, the algebra of propositions with CNF and DNF, and satisfiability. Lesson 07 reads
Penfield, *Information and Entropy* (MIT, CC BY-NC-SA 4.0), §1.1-1.2 and §2.6.

The book proves; the companion checks. Its proof chapters and its predicate formulas (§3.6) are
outside this course.

## Lessons

| # | Lesson | Reading | Computed with Leonardo |
|---|---|---|---|
| 01 | Propositions and connectives | MCS §3.1 | `and`, `or`, `not`, `implies`, `xor`, `true`, `false` |
| 02 | Truth tables | MCS §3.1, §3.3 | the `truth` command |
| 03 | Equivalence and the algebraic laws | MCS §3.3-3.4 | two formulas compared by their truth tables |
| 04 | Simplification | MCS §3.4 | `simplify` on logical expressions, checked by `truth` |
| 05 | Normal forms | MCS §3.4 | `cnf`, `dnf`, each checked by `truth` |
| 06 | Validity and satisfiability | MCS §3.3, §3.5 | a formula tested for validity and satisfiability by its truth table; an argument as one implication |
| 07 | Bits, gates and number bases | Penfield §1.1-1.2, §2.6 | the sixteen two-argument functions, `xor` and the half-adder, `tobase`, `0b` literals |

## Outside the course

- Predicate logic and quantifiers (MCS §3.6), sets and Venn diagrams: Leonardo has none of them.
- Proofs: the book carries them.

## Supplementary readings

- Wienand, *Computer Science from the Bottom Up* (CC BY-SA 3.0), Ch 2: binary, hexadecimal and
  two's-complement representation, for lesson 07.
- OpenStax *Contemporary Mathematics*, Ch 2: an easier first reading for lessons 01-03, for
  readers who want one (it calls a tautology "valid").
