package experiments

import algorithms.{FFTPolynomialMultiplier, PolynomialMultiplierSolver}

import scala.util.Random

/** Compares Karatsuba and FFT. Run with: sbt "runMain experiments.polynomialBenchmark" */
@main def polynomialBenchmark(): Unit =
  val random = Random(2025)
  val karatsuba = PolynomialMultiplierSolver()
  val fft = FFTPolynomialMultiplier()

  println("| n | Karatsuba (ms) | FFT (ms) |")
  println("|---|---|---|")
  List(256, 1024, 4096, 16384).foreach { n =>
    val a = List.fill(n)(random.between(-1000, 1000))
    val b = List.fill(n)(random.between(-1000, 1000))
    val karatsubaTime = medianMillis(karatsuba.multiplyPolynomials(a, b))
    val fftTime = medianMillis(fft.multiplyPolynomials(a, b))
    println(f"| $n | $karatsubaTime%.1f | $fftTime%.1f |")
  }

private def medianMillis(operation: => Any): Double =
  (1 to 3).foreach(_ => operation) // warm-up
  val times = List.fill(5) {
    val start = System.nanoTime()
    operation
    (System.nanoTime() - start) / 1e6
  }
  times.sorted.apply(2)
