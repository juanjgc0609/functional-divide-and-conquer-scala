package algorithms

import scala.annotation.tailrec

/** Multiplies integer polynomials with the Fast Fourier Transform in O(n log n).
  *
  * Polynomials are coefficient lists, lowest degree first, as in PolynomialMultiplierSolver.
  * Results follow Int arithmetic, so they wrap around modulo 2^32 exactly as Karatsuba does.
  *
  * Each coefficient is split as low + high * 2^16. Transforming the 16-bit halves keeps the
  * rounding error below 0.5, so every coefficient is recovered exactly.
  *
  * The transform works on immutable arrays instead of lists: it needs direct access to the
  * elements to be faster than Karatsuba in practice.
  */
class FFTPolynomialMultiplier extends DivideAndConquer:

  import FFTPolynomialMultiplier.*

  def multiplyPolynomials(a: List[Int], b: List[Int]): List[Int] =
    if a.isEmpty || b.isEmpty then Nil
    else
      val resultLength = a.length + b.length - 1
      require(
        resultLength <= MaxResultLength,
        s"The product has $resultLength coefficients; the maximum is $MaxResultLength"
      )
      multiplyTransformed(IArray.from(a), IArray.from(b), nextPowerOfTwo(resultLength, 1))
        .take(resultLength)
        .toList

  private def multiplyTransformed(a: IArray[Int], b: IArray[Int], size: Int): IArray[Int] =
    val aLow = fft(padded(a, lowHalf, size))
    val aHigh = fft(padded(a, highHalf, size))
    val bLow = fft(padded(b, lowHalf, size))
    val bHigh = fft(padded(b, highHalf, size))

    // low*low and the cross terms are both real, so one inverse transform recovers the two:
    // the first in the real part and the second in the imaginary part. high*high is a multiple
    // of 2^32 and vanishes in Int arithmetic.
    val packed = IArray.tabulate(size) { k =>
      aLow(k) * bLow(k) + (aLow(k) * bHigh(k) + aHigh(k) * bLow(k)).timesI
    }
    inverseFft(packed).map(value => (math.round(value.re) + (math.round(value.im) << HalfBits)).toInt)

  /** Discrete Fourier Transform. The number of values must be a power of two. */
  def fft(values: IArray[Complex]): IArray[Complex] = transform(values, -1.0)

  /** Inverse of fft. */
  def inverseFft(values: IArray[Complex]): IArray[Complex] =
    transform(values, 1.0).map(_ / values.length)

  private def transform(values: IArray[Complex], sign: Double): IArray[Complex] =
    val n = values.length
    require(n > 0 && (n & (n - 1)) == 0, s"The FFT needs a power of two number of values, got $n")
    val roots = IArray.tabulate(n / 2)(k => Complex.onUnitCircle(sign * 2.0 * math.Pi * k / n))
    cooleyTukey(values, roots, 0, 1, n)

  // Transforms the n values found at offset, offset + stride, offset + 2 * stride...
  // T(n) = 2T(n/2) + O(n)
  private def cooleyTukey(
      values: IArray[Complex],
      roots: IArray[Complex],
      offset: Int,
      stride: Int,
      n: Int
  ): IArray[Complex] =
    if n == 1 then IArray(values(offset))
    else
      val half = n / 2
      val evens = cooleyTukey(values, roots, offset, stride * 2, half)
      val odds = cooleyTukey(values, roots, offset + stride, stride * 2, half)
      val rotated = IArray.tabulate(half)(k => roots(k * stride) * odds(k))
      IArray.tabulate(n)(k => if k < half then evens(k) + rotated(k) else evens(k - half) - rotated(k - half))

  private def padded(coefficients: IArray[Int], half: Int => Double, size: Int): IArray[Complex] =
    IArray.tabulate(size)(k => if k < coefficients.length then Complex(half(coefficients(k)), 0.0) else Complex.Zero)

  // Signed 16-bit remainder, in [-2^15, 2^15)
  private def lowHalf(coefficient: Int): Double = coefficient.toShort.toDouble

  private def highHalf(coefficient: Int): Double =
    ((coefficient.toLong - coefficient.toShort) >> HalfBits).toDouble

  @tailrec
  private def nextPowerOfTwo(minimum: Int, candidate: Int): Int =
    if candidate >= minimum then candidate else nextPowerOfTwo(minimum, candidate * 2)

object FFTPolynomialMultiplier:
  /** Longest product accepted. The tests check exactness at this length with the largest halves. */
  val MaxResultLength: Int = 1 << 17

  private val HalfBits = 16
