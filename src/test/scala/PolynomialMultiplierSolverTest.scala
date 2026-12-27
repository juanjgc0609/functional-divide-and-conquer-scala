import algorithms.PolynomialMultiplierSolver
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.BeforeAndAfter
import utils.{FileReader, TestDataGenerator}

class PolynomialMultiplierSolverTest extends AnyFunSuite with BeforeAndAfter:
  var solver: PolynomialMultiplierSolver = _
  var fileTest: FileReader = _

  before {
    solver = new PolynomialMultiplierSolver()
    fileTest = new FileReader()
    TestDataGenerator().generatePolynomialTestData()
  }

  test("small input polynomial multiplication") {
    val input = fileTest.readPolynomials("poly_input_100.txt")
    val A = input._1
    val B = input._2
    val expected = fileTest.readPolynomialOutput("poly_output_100.txt")
    val result = solver.multiplyPolynomials(A, B)
    assert(result == expected)
  }



  test("medium input polynomial multiplication") {
    val input = fileTest.readPolynomials("poly_input_1000.txt")
    val A = input._1
    val B = input._2
    val expected = fileTest.readPolynomialOutput("poly_output_1000.txt")
    val result = solver.multiplyPolynomials(A, B)
    assert(result == expected)
  }

  test("large input polynomial multiplication") {
    val input = fileTest.readPolynomials("poly_input_5000.txt")
    val A = input._1
    val B = input._2
    val expected = fileTest.readPolynomialOutput("poly_output_5000.txt")
    val result = solver.multiplyPolynomials(A, B)
    assert(result == expected)
  }

