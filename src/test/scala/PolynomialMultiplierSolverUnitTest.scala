import algorithms.PolynomialMultiplierSolver
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.BeforeAndAfter

class PolynomialMultiplierSolverUnitTest extends AnyFunSuite with BeforeAndAfter:
  var solver: PolynomialMultiplierSolver = _

  before {
    solver = new PolynomialMultiplierSolver()
  }

  test("multiply two constants") {
    val result = solver.multiplyPolynomials(List(3), List(5))
    assert(result == List(15))
  }

  test("multiply by empty polynomial returns Nil") {
    val result = solver.multiplyPolynomials(List(1, 2, 3), Nil)
    assert(result == Nil)
  }

  test("multiply with negative coefficients") {
    val result = solver.multiplyPolynomials(List(1, -1), List(1, 1))
    assert(result == List(1, 0, -1))
  }

  test("multiply linear polynomials") {
    val result = solver.multiplyPolynomials(List(1, 1), List(2, 1, 1))
    assert(result == List(2, 3, 2, 1))
  }

  test("multiply polynomials with mixed signs") {
    val result = solver.multiplyPolynomials(List(2, -3), List(-1, 1))
    assert(result == List(-2, 5, -3))
  }

  test("karatsuba indirect via multiplyPolynomials") {
    val result = solver.multiplyPolynomials(List(1,1), List(1,1))
    assert(result == List(1,2,1))
  }
