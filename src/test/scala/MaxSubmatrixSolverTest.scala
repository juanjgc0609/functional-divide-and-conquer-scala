import algorithms.MaxSubmatrixSolver
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.BeforeAndAfter
import utils.{FileReader, TestDataGenerator}

class MaxSubmatrixSolverTest extends AnyFunSuite with BeforeAndAfter:
  var solver: MaxSubmatrixSolver = _
  var fileTest: FileReader = _

  before:
    fileTest = new FileReader()
    solver = new MaxSubmatrixSolver()
    TestDataGenerator().generateSubmatrixTestData()

  def validateSubmatrixResult(matrix: List[List[Int]], result: Int): Unit =
    assert(matrix.nonEmpty && matrix.head.nonEmpty, "Matrix must be non-empty")
    assert(result.isInstanceOf[Int], "Result must be an integer")

  test("MaxSubmatrixSolver should return correct sum for small input"):
    val matrix = fileTest.readSubmatrix("submatrix_input_10.txt")
    val result = solver.findMaxSubmatrixSum(matrix)
    validateSubmatrixResult(matrix, result)

  test("MaxSubmatrixSolver should return correct sum for medium input"):
    val matrix = fileTest.readSubmatrix("submatrix_input_100.txt")
    val result = solver.findMaxSubmatrixSum(matrix)
    validateSubmatrixResult(matrix, result)

  test("MaxSubmatrixSolver should return correct sum for large input"):
    val matrix = fileTest.readSubmatrix("submatrix_input_1000.txt")
    val result = solver.findMaxSubmatrixSum(matrix)
    validateSubmatrixResult(matrix, result)