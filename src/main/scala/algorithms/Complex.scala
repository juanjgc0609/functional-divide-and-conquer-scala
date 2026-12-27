package algorithms

/** Immutable complex number, the value the FFT works with. */
final case class Complex(re: Double, im: Double):

  def +(other: Complex): Complex = Complex(re + other.re, im + other.im)

  def -(other: Complex): Complex = Complex(re - other.re, im - other.im)

  def *(other: Complex): Complex =
    Complex(re * other.re - im * other.im, re * other.im + im * other.re)

  def /(divisor: Double): Complex = Complex(re / divisor, im / divisor)

  /** Multiplies by the imaginary unit. */
  def timesI: Complex = Complex(-im, re)

object Complex:
  val Zero: Complex = Complex(0.0, 0.0)

  /** Point of the unit circle at the given angle, in radians. */
  def onUnitCircle(angle: Double): Complex = Complex(math.cos(angle), math.sin(angle))
