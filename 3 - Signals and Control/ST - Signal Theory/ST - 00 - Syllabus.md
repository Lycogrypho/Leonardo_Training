# ST - Signal Theory: preliminary syllabus

*Preliminary, 2026-10-17. The lesson list and its readings are planned; no lesson is written.
Lessons 10 and 11 use `dft`, `idft` and `conv` (F_0137), available from the release after 3.8.2.
Lesson 03 waits on F_0141: `fourier` currently answers the transform of a signal's causal part.*

## Purpose

Signals and linear time-invariant systems through their transforms: what each transform turns
a problem into, computed and read back.

## Prerequisites

**DE** (and through it **CA**). Complex numbers are assumed.

## Base texts

- Baraniuk et al., *Signals and Systems* (Rice University; LibreTexts, CC BY 3.0, attribution
  only), for lessons 01-05 and 07-11.
- Iqbal, *Introduction to Control Systems* (LibreTexts, CC BY-NC-SA 4.0), for what Baraniuk lacks:
  Bode and Nyquist diagrams (lesson 06) and discretisation (lesson 07).

**Baraniuk defines the Laplace and z-transforms bilaterally (§11.1, §12.1); Leonardo's are
one-sided.** Lessons 04 and 08 say so at the start and work with causal signals.

## Lessons

| # | Lesson | Reading | Computed with Leonardo |
|---|---|---|---|
| 01 | Signals and complex exponentials | Baraniuk Ch 1 (§1.1-1.4, 1.6, 1.8) | complex arithmetic, `exp(i*w*t)`, `plot` |
| 02 | Fourier series | Baraniuk §6.1-6.4, 6.6-6.7 | `fourierSeries`, partial sums plotted, the Gibbs overshoot |
| 03 | The Fourier transform | Baraniuk §8.1-8.5 | `fourier`, once F_0141 is settled |
| 04 | The Laplace transform | Baraniuk §11.1-11.4, 11.7-11.8 | `laplace`, `invlaplace`, partial fractions |
| 05 | Linear time-invariant systems | Baraniuk Ch 2, §3.1-3.8, §11.5 | convolution as an integral, `step(G, s, t)`, `impulse`, `tfpoles`, `tfzeros` |
| 06 | Frequency response | Baraniuk §11.5, 11.8; Iqbal §2.5, §6.1 | `bode` and `nyquist` in the browser REPL |
| 07 | Sampling and discretisation | Baraniuk §10.1-10.6; Iqbal §7.1-7.2, §7.6 | sampled plots and aliasing, `c2d` with its methods compared |
| 08 | The z-transform | Baraniuk §12.1-12.5, 12.7 | `ztrans`, `invztrans` |
| 09 | Difference equations and discrete systems | Baraniuk Ch 4, §12.8 | `dlsim`, `isStableDiscrete`, `conv` |
| 10 | Discrete-time Fourier series and transform | Baraniuk Ch 7, Ch 9 | the DTFT as `ztrans` at `z := exp(i*w)`; `dft` of one period |
| 11 | The discrete Fourier transform | Baraniuk Ch 13 (13.1), §10.7 | `dft`, `idft`, Parseval, the DFT of a convolution |

## Outside the course

- The FFT as an algorithm (Baraniuk §13.2-13.3): `dft` is the direct sum.
- Regions of convergence and the two-sided transforms (Baraniuk §11.6, §12.6).
- Filter design (Butterworth, Chebyshev): their transfer functions can be evaluated, not designed.

## Supplementary readings

- Johnson, *Electrical Engineering* (Rice, CC BY 1.0), Ch 2, 4, 5: circuits as signals and
  systems.
- Hallauer, *Introduction to Linear Time-Invariant Dynamic Systems* (CC BY-NC 4.0), Ch 4, 6, 8,
  10: convolution and frequency response in mechanical examples.
- Bolstad and Dickerson, *Open Signals and Systems Laboratory Exercises* (CC BY-NC 4.0): lab
  ideas for lessons 02, 09 and 11.

## Open questions

- F_0141: whether `fourier` becomes the two-sided transform, which lesson 03 needs.
