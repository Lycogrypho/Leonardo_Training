---
title: "CT - Control Theory"
permalink: /ct/
parent: "Signals and Control"
nav_order: 2
has_children: true
---
# CT - Control Theory: preliminary syllabus

## Purpose

Classical and state-space control, computed: every transfer function, pole, response and gain
in the textbook reproduced, and then pushed where a hand calculation stops.

## Prerequisites

**ST** and **DE**. **LA** helps from lesson 10.

## Base text

Iqbal, *Introduction to Control Systems* (University of Arkansas at Little Rock; LibreTexts, CC
BY-NC-SA 4.0), 225 pages, MATLAB-based. **The book has worked examples but no exercises**, so
every exercise in this course is original.

## Lessons

| # | Lesson | Reading | Computed with Leonardo |
|---|---|---|---|
| 01 | Models and transfer functions | Iqbal Ch 1, §2.0 | `laplace` of a model, the transfer function as an ordinary ratio |
| 02 | The feedback loop and block diagrams | Iqbal §3.0-3.1, §3.4, §1.6 | `series`, `parallel`, `feedback` (negative feedback), Mason's rule by hand |
| 03 | Poles, zeros and stability | Iqbal §2.1, §2.3, §4.1 | `tfpoles`, `tfzeros`, `isStable`, the Routh table |
| 04 | Time response | Iqbal §2.2, §2.4-2.5, §4.2 | `step(G, s, t)`, `impulse`, overshoot and settling read off the response |
| 05 | Steady-state error | Iqbal §4.3 (with §5.4, §6.3) | final values by `limit` |
| 06 | Controller structures: P, PI, PD, PID | Iqbal Ch 3 | the closed loop for each structure, gains swept with `tabulate` |
| 07 | Root locus | Iqbal §5.1-5.2 | `rlocus` drawn in the browser, the closed-loop poles over a gain sweep, breakaway points by `solve`; the compensators of §5.3-5.5 in a later part |
| 08 | Frequency-response design | Iqbal Ch 6 | `bode`, `nyquist`, gain and phase margins, lead and lag compensators |
| 09A | Sampled-data control: the zero-order hold | Iqbal §7.2-7.4 | `c2d` (zoh), `dlsim`, `isStableDiscrete`, the critical gain against the sampling period |
| 09B | Sampled-data control: the z-transform and emulation | Iqbal §7.1, §7.5-7.7 | `ztrans`, `invztrans`, `c2d` (tustin and the other methods) |
| 10 | State space | Iqbal Ch 8, §1.7 | `stateSpace`, `expm`, `eig`, controllability and observability, `linearize` |
| 11 | State feedback and pole placement | Iqbal Ch 9-10 | pole placement, tracking, discrete state feedback |
| 12A | Optimal control and estimation: LQR and the Kalman gain | none | `dlqr`, `dare`, `dlyap`, `kalmanGain`, the closed loop by `dlsim` |
| 12B | Optimal control and estimation: the Kalman filter at work | none | `kalmanStep`, the filter run on measured data |
| 13 | Toward model predictive control | none | `mpcMatrices`, `qp`, `arx` |

## Outside the course

- PID tuning rules as tools (Ziegler-Nichols and the like): the closed loop is computed, tuning
  is reasoned.
- Robust and nonlinear control (a graduate sequel; Dahleh et al. below).

## Supplementary readings

- Hallauer, *Introduction to Linear Time-Invariant Dynamic Systems* (CC BY-NC 4.0), Ch 13-17: an
  alternative classical introduction.
- Roberge, *Operational Amplifiers* (MIT, CC BY-NC-SA 4.0), Ch 2-5, 13: feedback, Routh and
  compensation in amplifier design.
- Woolf et al., *Chemical Process Dynamics and Controls* (CC BY 3.0), Ch 9 and 12: PID practice,
  MIMO and MPC in process control.
- Dahleh, Dahleh and Verghese, *Dynamic Systems and Control* (MIT, CC BY-NC-SA 4.0), Ch 7-24: the
  graduate sequel (its Ch 25-30 are empty in the LibreTexts edition).
- Lessons 12 and 13 go beyond Iqbal and have no base text, as NM has none: no open textbook found
  so far covers LQR or the Kalman filter. Each lesson carries its own explanation.

## Open questions

None.
