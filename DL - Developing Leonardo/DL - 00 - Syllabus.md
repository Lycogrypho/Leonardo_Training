---
title: "DL - Developing Leonardo"
permalink: /dl/
nav_order: 8
---
# DL - Developing Leonardo: preliminary syllabus

## Purpose

For programmers who want to change the library, or who want to see library design worked
through in a real computer algebra system. The working framing is "library design, worked in a
CAS". It is not decided whether the course is that, or a narrower guide for Leonardo's
contributors.

## Prerequisites

Scala 3 and sbt; no mathematics beyond what each lesson's example needs.

## Base text

None. The material is Leonardo's own source tree, its developer guide and its design record.
Unlike every other course, this one works against the source tree, not a published release.

## Lessons

| # | Lesson | Material |
|---|---|---|
| 01 | The shape of the library | packages, the layering that keeps `core` free of every domain |
| 02 | Two evaluation results | `eval` returning a value or a symbolic expression, and the give-up convention |
| 03 | Adding a node | a function from grammar to evaluation, derivative and printing |
| 04 | Adding a value type without breaking anything | the widening `_Number` extractor and the exact tier |
| 05 | Declining rather than guessing | refusal as design: domain notes, certificates, budgets |
| 06 | Numerical conditioning in code | the conditioning rule and its table of past defects |
| 07 | Binary compatibility | MiMa, overloads instead of defaulted parameters, traits instead of abstract members |
| 08 | One code base, two platforms | the Scala.js build, number rendering, stack depth, regex portability |
| 09 | Guards and tests | the repository guards and the test conventions |

## Open questions

- The framing: "library design, worked in a CAS", or a narrower guide for contributors.
- It starts once the first course's lessons have set the format.
