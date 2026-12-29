# Divide-and-Conquer Algorithms in Functional Scala

Four algorithms written in pure functional Scala 3 (immutable lists and arrays, recursion, no mutable state), each with a complexity analysis and tests:

| Problem | Solver | Time complexity |
|---|---|---|
| Maximum XOR of a pair | `MaxXORSolver`: recursive partition by bit, from the most significant down | O(n log C), C the value range |
| Maximum-sum submatrix | `MaxSubmatrixSolver`: row-pair compression followed by Kadane's algorithm | O(m³ + m²n) for an m×n matrix |
| Polynomial multiplication | `PolynomialMultiplierSolver`: Karatsuba | O(n^1.585) |
| Polynomial multiplication | `FFTPolynomialMultiplier`: Cooley-Tukey FFT with exact integer results | O(n log n) |

## Fast Fourier Transform vs. Karatsuba

The FFT multiplier pads both polynomials to a power of two, evaluates them at the roots of unity, multiplies pointwise and interpolates back. To keep integer products exact in double precision, every coefficient is split into two 16-bit halves before transforming; the tests check exact results up to 2^17 coefficients with the largest admissible halves. The derivation and the precision argument are in [`doc/FFT.md`](doc/FFT.md).

Median of five runs, two polynomials of n coefficients, JDK 21:

| n | Karatsuba (ms) | FFT (ms) |
|---|---|---|
| 256 | 4.3 | 1.0 |
| 1 024 | 13.6 | 4.8 |
| 4 096 | 126.8 | 7.3 |
| 16 384 | 1 136.9 | 41.3 |

## Running

Requires JDK 17 or later and [sbt](https://www.scala-sbt.org/).

```bash
sbt test                                       # unit and correctness tests
sbt "runMain experiments.polynomialBenchmark"  # Karatsuba vs. FFT timings
```

The Karatsuba correctness tests compare against the schoolbook product, not against Karatsuba itself, and cover polynomials of odd and of different lengths.

## Documentation

| File | Contents |
|---|---|
| `doc/Complexity.md` | Recurrence and cost of every function (Spanish) |
| `doc/CorrectnessAnalysis.md` | Correctness arguments by induction (Spanish) |
| `doc/UnitaryTestsDesign.md` | Test design (Spanish) |
| `doc/FFT.md` | FFT multiplier: algorithm, complexity, precision and timings (Spanish) |
| `doc/diagram.pdf` | Class diagram |

## Authors

Juan José Gordillo ([@juanjgc0609](https://github.com/juanjgc0609)), Stiven Valencia and Juan Manuel Ramírez.
