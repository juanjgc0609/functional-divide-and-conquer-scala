import algorithms.PolynomialMultiplierSolver
import org.scalatest.funsuite.AnyFunSuite

import scala.util.Random

/** Checks Karatsuba against the definition of the product, not against its own output. */
class KaratsubaCorrectnessTest extends AnyFunSuite:
  private val solver = PolynomialMultiplierSolver()

  private def schoolbook(a: List[Int], b: List[Int]): List[Int] =
    val result = new Array[Int](a.length + b.length - 1)
    for (x, i) <- a.zipWithIndex; (y, j) <- b.zipWithIndex do result(i + j) += x * y
    result.toList

  test("odd length: (1 + x + x^2)^2") {
    assert(solver.multiplyPolynomials(List(1, 1, 1), List(1, 1, 1)) == List(1, 2, 3, 2, 1))
  }

  test("matches the definition for every pair of small sizes") {
    val random = Random(7)
    for sizeA <- 1 to 17; sizeB <- 1 to 17 do
      val a = List.fill(sizeA)(random.nextInt())
      val b = List.fill(sizeB)(random.nextInt())
      assert(solver.multiplyPolynomials(a, b) == schoolbook(a, b), s"sizes $sizeA and $sizeB")
  }
