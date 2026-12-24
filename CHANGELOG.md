# Changelog

The course site's history for its readers: one section per deploy to `grypho.it/courses/`. A
section says what a returning reader needs to find their place: the courses and lessons added,
split, re-lettered or removed, and the Leonardo release the lessons are checked against. A
re-lettering changes a lesson's address, so it is always listed here.

The per-issue record (every decision, what was rejected and why) is kept by the maintainers and
is not published. **This file answers "what changed since I last read?"**

A deploy turns `## Unreleased` into `## <date>`. Every change a reader will see adds its line
under `## Unreleased` in the same commit.

## Unreleased

Nothing is deployed yet. The first deploy publishes everything below.

**The site.** The catalogue lists twelve courses in five specializations (Foundations, Dynamics,
Signals and Control, Reasoning, Uncertainty), plus Developing Leonardo, and comes with a study
guide. Every answer shown in a lesson comes from a real Leonardo session run when the site is
built, and each transcript has a link that reopens that session in the browser REPL.

**Lessons.** Each lesson takes about an hour and follows one structure: a warm-up, short
cycles of reading, a worked example and exercises, then recall and mixed practice. The prose
explains the way a teacher would out loud: one idea per sentence, the example before the name.

- **LA - Linear Algebra:** 20 lessons, LA 01A to LA 10.
- **CA - Calculus:** 39 parts, CA 01A to CA 11F, a computational companion to *CLP Calculus*.
- **BL - Binary Logic:** 8 parts, BL 01 to BL 07B.
- **NM - Numerical Methods:** 3 lessons so far, NM 03 (cancellation in the variance), NM 07
  (interval arithmetic) and NM 13 (Monte Carlo); the others follow.
- **CT - Control Theory:** 3 lessons so far, CT 07 (root locus) and CT 09A (sampled-data
  control: the zero-order hold), companions to Iqbal's *Introduction to Control Systems*, and
  CT 12A (LQR and the Kalman gain); the others follow.
- **FP - Frequentist Probability:** 6 parts so far, FP 01 to FP 03 (probability rules,
  conditional probability and Bayes' theorem, discrete random variables), FP 07 (the normal
  distribution) and FP 09 (the central limit theorem), companions to Siegrist's *Probability,
  Mathematical Statistics, and Stochastic Processes*; the others follow.
- **Syllabus only so far:** DE, ST, TL, FL, BP, SI and DL.

**Leonardo.** Every lesson is checked against Leonardo 3.9.0.
