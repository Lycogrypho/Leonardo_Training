# FL - Fuzzy Logic: preliminary syllabus

*Preliminary, 2026-10-17. The lesson list is planned; no lesson is written and no base text is
chosen.*

## Purpose

Truth as a degree in `[0, 1]`, the second generalisation of **BL**: membership curves, hedges,
families of connectives, and a complete small fuzzy controller.

## Prerequisites

**TL**.

## Base text

**Not chosen.** None of the books surveyed on 2026-10-17 covers fuzzy logic.

## Lessons

| # | Lesson | Computed with Leonardo |
|---|---|---|
| 01 | Degrees of truth | `truth(x)`, graded values with the connectives |
| 02 | Membership curves | `trimf`, `trapmf`, `gaussmf`, `sigmf`, and custom curves through `truth(...)` |
| 03 | Hedges | `very`, `somewhat` |
| 04 | Families of connectives | `logic minmax`, `logic product`, `logic lukasiewicz`; which laws each keeps |
| 05 | Rules and aggregation | rule bases as `or` of `and`s over membership curves |
| 06 | Defuzzification | `defuzz` with `centroid`, `mom` and `bisector` compared (F_0136, from the release after 3.8.2) |
| 07 | A fuzzy controller | a complete controller built from lessons 02 to 06 |

## Outside the course

- Fuzzy sets beyond membership functions (fuzzy relations, fuzzy arithmetic).
- Probability: a degree of membership is not a degree of belief; that is **FP** and **BP**.

## Open questions

- The base text (step 0).
