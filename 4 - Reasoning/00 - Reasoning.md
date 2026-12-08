---
title: "Reasoning"
permalink: /reasoning/
nav_order: 6
has_children: true
---
# 4 - Reasoning

The **Reasoning** specialization treats logic as an algebra that can be computed. It includes
Binary Logic (BL), Ternary Logic (TL) and Fuzzy Logic (FL): one idea, generalised twice. Inside
Leonardo the three logics share a single set of rules, and the binary tables are the graded ones
restricted to true and false, so the path can show, course by course, which laws survive each
step.

It needs no other specialization, and it is the only path that can start with no calculus at
all. A degree of truth is not a degree of belief, so probability lives apart, in Uncertainty.

The courses are taken in order: BL, then TL, then FL.

**[BL - Binary Logic](../bl/)**

Propositional logic computed: every law is checked by its truth table, and every simplification
and normal form is checked the same way. Leonardo writes the table that would take a page by
hand.

* Course content:
  * Propositions and connectives
  * Truth tables
  * Equivalence and the algebraic laws
  * Simplification and normal forms
  * Validity and satisfiability
  * Bits, gates and number bases
* Reference textbooks:
  * Lehman, Leighton and Meyer, *Mathematics for Computer Science*, chapter 3
  * Doerr and Levasseur, *Applied Discrete Structures*, for bits and gates
  * Magnus, Button, Trueman and Zach, *forall x: Calgary*, for alternative presentations

**[TL - Ternary Logic](../tl/)**

A third truth value, `unknown`, and an exact account of what it costs: the same connectives,
with Kleene's tables.

* Course content:
  * Kleene's three-valued logic
  * Which classical laws fail, and why the excluded middle is the first casualty
  * The connectives as minimum and maximum
  * The symmetric `{-1, 0, 1}` encoding and its link to balanced ternary
* Reference textbooks:
  * Still being chosen: no open textbook covers many-valued logic at this level

**[FL - Fuzzy Logic](../fl/)**

Truth as a degree in `[0, 1]`, up to a complete small fuzzy controller.

* Course content:
  * Degrees of truth
  * Membership curves and hedges
  * The min-max, product and Łukasiewicz families of connectives
  * Rules, aggregation and defuzzification
* Reference textbooks:
  * Still being chosen: no open textbook covers fuzzy logic at this level
