import algorithms.{Complex, FFTPolynomialMultiplier, PolynomialMultiplierSolver}
import org.scalatest.funsuite.AnyFunSuite

import scala.util.Random

class FFTPolynomialMultiplierTest extends AnyFunSuite:
  private val fft = FFTPolynomialMultiplier()
  private val karatsuba = PolynomialMultiplierSolver()

  // Reference by definition, with Int overflow
  private def schoolbook(a: List[Int], b: List[Int]): List[Int] =
    val result = new Array[Int](a.length + b.length - 1)
    for (x, i) <- a.zipWithIndex; (y, j) <- b.zipWithIndex do result(i + j) += x * y
    result.toList

  private def randomPolynomial(random: Random, size: Int): List[Int] = List.fill(size)(random.nextInt())

  private def assertClose(actual: IArray[Complex], expected: IArray[Complex]): Unit =
    assert(actual.length == expected.length)
    actual.zip(expected).foreach { (x, y) =>
      assert(math.abs(x.re - y.re) < 1e-9 && math.abs(x.im - y.im) < 1e-9, s"$x is not close to $y")
    }

  test("complex arithmetic") {
    assert(Complex(1, 2) + Complex(3, -5) == Complex(4, -3))
    assert(Complex(1, 2) - Complex(3, -5) == Complex(-2, 7))
    assert(Complex(1, 2) * Complex(3, -5) == Complex(13, 1))
    assert(Complex(1, 2).timesI == Complex(-2, 1))
  }

  test("transform of a known signal") {
    val signal = IArray(1.0, 2.0, 3.0, 4.0).map(Complex(_, 0))
    assertClose(fft.fft(signal), IArray(Complex(10, 0), Complex(-2, 2), Complex(-2, 0), Complex(-2, -2)))
  }

  test("the inverse transform recovers the signal") {
    val random = Random(1)
    val signal = IArray.fill(64)(Complex(random.nextDouble(), random.nextDouble()))
    assertClose(fft.inverseFft(fft.fft(signal)), signal)
  }

  test("the transform rejects sizes that are not a power of two") {
    assertThrows[IllegalArgumentException](fft.fft(IArray.fill(3)(Complex.Zero)))
    assertThrows[IllegalArgumentException](fft.fft(IArray.empty[Complex]))
  }

  test("an empty polynomial gives an empty product") {
    assert(fft.multiplyPolynomials(Nil, List(1, 2)) == Nil)
    assert(fft.multiplyPolynomials(List(1, 2), Nil) == Nil)
  }

  test("small products") {
    assert(fft.multiplyPolynomials(List(3), List(5)) == List(15))
    assert(fft.multiplyPolynomials(List(1, -1), List(1, 1)) == List(1, 0, -1))
    assert(fft.multiplyPolynomials(List(1, 1), List(2, 1, 1)) == List(2, 3, 2, 1))
  }

  test("matches the definition for every pair of small sizes, including overflow") {
    val random = Random(2)
    for sizeA <- 1 to 17; sizeB <- 1 to 17 do
      val a = randomPolynomial(random, sizeA)
      val b = randomPolynomial(random, sizeB)
      assert(fft.multiplyPolynomials(a, b) == schoolbook(a, b), s"sizes $sizeA and $sizeB")
  }

  test("matches the definition for extreme coefficients") {
    val extremes = List(Int.MinValue, Int.MaxValue, -1, 0, 1, 32767, 32768, -32768, -32769)
    assert(fft.multiplyPolynomials(extremes, extremes.reverse) == schoolbook(extremes, extremes.reverse))
  }

  test("matches Karatsuba on large random polynomials") {
    val random = Random(3)
    List(1000, 1024, 5000).foreach { size =>
      val a = randomPolynomial(random, size)
      val b = randomPolynomial(random, size)
      assert(fft.multiplyPolynomials(a, b) == karatsuba.multiplyPolynomials(a, b), s"size $size")
    }
  }

  test("stays exact at the maximum length with the largest halves") {
    val size = FFTPolynomialMultiplier.MaxResultLength / 2
    // Both 16-bit halves of this coefficient are -2^15, the largest magnitude possible
    val coefficient = (-32768 << 16) + -32768
    val polynomial = List.fill(size)(coefficient)
    val square = coefficient * coefficient
    val expected = List.tabulate(2 * size - 1)(k => square * math.min(k + 1, 2 * size - 1 - k))
    assert(fft.multiplyPolynomials(polynomial, polynomial) == expected)
  }

  test("rejects products longer than the maximum") {
    val tooLong = List.fill(FFTPolynomialMultiplier.MaxResultLength)(1)
    assertThrows[IllegalArgumentException](fft.multiplyPolynomials(tooLong, List(1, 1)))
  }
