---
title: "Dynamics"
permalink: /dynamics/
nav_order: 4
has_children: true
---
# 2 - Dynamics

The **Dynamics** specialization is about how things change in time, and about what the computer
does to the numbers that describe the change. It includes Numerical Methods (NM) and
Differential Equations (DE): the second solves the equations of motion, the first says how far
the computed answer can be trusted.

It builds on Foundations: both courses need CA, and the systems of DE are solved with the
matrices of LA. It leads to Signals and Control, whose Control Theory course needs DE.

The two courses are independent of each other, and the learner can take them in any order once
CA is done.

**[NM - Numerical Methods](../nm/): what floating point does to your answers**

This is the one subject where nobody learns by doing the arithmetic by hand, so the computer
shortcuts nothing. Every lesson sets a computation that is algebraically right and numerically
wrong beside one that is right, and measures the difference. Leonardo's exact rational
arithmetic serves as the reference.

* Course content:
  * Rounding, cancellation and conditioning
  * Why the textbook formula is often the badly conditioned one, and its stable alternatives
  * Exact rational arithmetic as a reference
  * Interval arithmetic with guaranteed bounds
  * Root finding
  * Numerical integration
  * The accuracy of differential-equation steppers
* Reference textbooks:
  * None by design: no open text is about what floating point does to answers
  * Yano, Penn, Konidaris and Patera, *Math, Numerics, and Programming* (MIT), as recommended
    reading, with the numerical sections of OpenStax *Calculus*

**[DE - Differential Equations](../de/)**

A computational companion for ordinary differential equations: closed-form solutions checked by
substitution, numerical solutions checked by step doubling, and models read from both.

* Course content:
  * First-order initial-value problems: separable, logistic and linear
  * Second-order linear equations, with oscillations and circuits
  * The Laplace-transform method
  * Linear systems, solved exactly through the matrix exponential
  * Nonlinear systems in the phase plane, solved numerically
  * Outside its scope: partial differential equations, series solutions and stiff problems
* Reference textbooks:
  * OpenStax *Calculus*, volume 2, chapter 4, and volume 3, chapter 7
  * Hallauer, *Introduction to Linear Time-Invariant Dynamic Systems*, for the Laplace method
  * Woolf et al., *Chemical Process Dynamics and Controls*, for systems
