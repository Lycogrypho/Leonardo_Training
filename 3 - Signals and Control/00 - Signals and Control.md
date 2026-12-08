---
title: "Signals and Control"
permalink: /signals-and-control/
nav_order: 5
has_children: true
---
# 3 - Signals and Control

The **Signals and Control** specialization first learns to describe a signal and a system, in
time and in frequency, and then to make a system behave by feedback. It includes Signal Theory
(ST) and Control Theory (CT).

It builds on Dynamics: the Laplace transform and the linear systems of DE return here as
transfer functions and state space. It is the specialization the library covers most fully.

The courses are taken in order: ST, then CT, which also needs DE.

**[ST - Signal Theory](../st/)**

Transforms are long computations with short answers, and Leonardo does the long part: the lesson
spends its time reading the answer, a spectrum, a pole or a frequency response.

* Course content:
  * Continuous-time signals and systems
  * Fourier series, and the Fourier and Laplace transforms with their inverses
  * Transfer functions, and frequency response read from Bode and Nyquist diagrams
  * Sampling, the one-sided z-transform and difference equations
  * Discrete-time Fourier analysis: the discrete Fourier transform, convolution and the DTFT
* Reference textbooks:
  * Baraniuk et al., *Signals and Systems*
  * Iqbal, *Introduction to Control Systems*, for Bode and Nyquist diagrams and for
    discretisation

**[CT - Control Theory](../ct/)**

Control design is a loop of trying a controller and reading how the system answers. The course
runs that loop at the prompt, from the classical methods to the modern ones.

* Course content:
  * Transfer functions and their interconnection
  * Poles, zeros and stability; step and impulse responses; steady-state error
  * PID structures and the root locus
  * Bode and Nyquist analysis
  * Sampled-data control
  * State space, pole placement, LQR and the Kalman filter
  * MPC prediction matrices and ARX system identification
* Reference textbooks:
  * Iqbal, *Introduction to Control Systems*
