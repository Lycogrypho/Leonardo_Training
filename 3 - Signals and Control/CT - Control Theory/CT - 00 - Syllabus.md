# CT - Control Theory: preliminary syllabus

*Preliminary, 2026-10-17. The lesson list and its readings are planned; no lesson is written.
The features marked in the last column (F_0134, F_0138-F_0140) were added on 2026-10-17 and reach
readers with the release after 3.8.2.*

## Purpose

Classical and state-space control, computed: every transfer function, pole, response and gain
in the textbook reproduced, and then pushed where a hand calculation stops.

## Prerequisites

**ST** and **DE**. **LA** helps from lesson 10.

## Base text

Iqbal, *Introduction to Control Systems* (University of Arkansas at Little Rock; LibreTexts, CC
BY-NC-SA 4.0), 225 pages, MATLAB-based. Its chapter mapping was checked against the PDF on
2026-10-17. **The book has worked examples but no exercises**, so every exercise in this course is
original. The LibreTexts PDF carries some rendering errors and three stray scratch pages in Ch 1.

## Lessons

| # | Lesson | Reading | Computed with Leonardo | Added by |
|---|---|---|---|---|
| 01 | Models and transfer functions | Iqbal Ch 1, §2.0 | `laplace` of a model, the transfer function as an ordinary ratio | |
| 02 | The feedback loop and block diagrams | Iqbal §3.0-3.1, §3.4, §1.6 | `series`, `parallel`, `feedback` (negative feedback), Mason's rule by hand | |
| 03 | Poles, zeros and stability | Iqbal §2.1, §2.3, §4.1 | `tfpoles`, `tfzeros`, `isStable`, the Routh table | F_0139 |
| 04 | Time response | Iqbal §2.2, §2.4-2.5, §4.2 | `step(G, s, t)`, `impulse`, overshoot and settling read off the response | |
| 05 | Steady-state error | Iqbal §4.3 (with §5.4, §6.3) | final values by `limit` | |
| 06 | Controller structures: P, PI, PD, PID | Iqbal Ch 3 | the closed loop for each structure, gains swept with `tabulate` | |
| 07 | Root locus | Iqbal Ch 5 | the locus drawn in the browser | F_0140 |
| 08 | Frequency-response design | Iqbal Ch 6 | `bode`, `nyquist`, gain and phase margins, lead and lag compensators | |
| 09 | Sampled-data control | Iqbal Ch 7 | `c2d` (zoh, tustin), `ztrans`, `isStableDiscrete`, `dlsim` | |
| 10 | State space | Iqbal Ch 8, §1.7 | `stateSpace`, `expm`, `eig`, controllability and observability, `linearize` | F_0134 |
| 11 | State feedback and pole placement | Iqbal Ch 9-10 | pole placement, tracking, discrete state feedback | F_0138 |
| 12 | Optimal control and estimation | beyond Iqbal | `dlqr`, `dare`, `kalmanGain`, `kalmanStep` | |
| 13 | Toward model predictive control | beyond Iqbal | `mpcMatrices`, `qp`, `arx` | |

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
- Lessons 12 and 13 still need a reading: none of the books surveyed covers LQR or the Kalman
  filter.

## Open questions

- Whether lessons 12 and 13 form a sequel course rather than the end of this one.
