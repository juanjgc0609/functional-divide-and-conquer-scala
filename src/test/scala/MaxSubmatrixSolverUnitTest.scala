import algorithms.MaxSubmatrixSolver
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.BeforeAndAfter

class MaxSubmatrixSolverUnitTest extends AnyFunSuite with BeforeAndAfter:
  var solver: MaxSubmatrixSolver = _

  before:
    solver = new MaxSubmatrixSolver()

  test("empty matrix -> returns 0"):
    val result = solver.findMaxSubmatrixSum(Nil)
    assert(result == 0)

  test("single positive element"):
    val matrix = List(List(5))
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result == 5)

  test("single negative element"):
    val matrix = List(List(-3))
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result == -3)

  test("2x2 all positive matrix"):
    val matrix = List(
      List(1, 2),
      List(3, 4)
    )
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result == 10)

  test("2x2 with optimal submatrix"):
    val matrix = List(
      List(-1, 2),
      List(3, -4)
    )
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result == 3)

  test("classic maximum subarray in 2D"):
    val matrix = List(
      List(1, 2, -1),
      List(-4, -3, 1),
      List(2, 1, -5)
    )
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result == 3)

  test("all negative elements"):
    val matrix = List(
      List(-5, -2),
      List(-3, -1)
    )
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result == -1)

  test("single row maximum subarray"):
    val matrix = List(List(1, -3, 2, 1, -1))
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result == 3)

  test("single column maximum subarray"):
    val matrix = List(
      List(1),
      List(-3),
      List(2),
      List(1),
      List(-1)
    )
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result == 3)

  test("zero matrix"):
    val matrix = List(
      List(0, 0, 0),
      List(0, 0, 0),
      List(0, 0, 0)
    )
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result == 0)

  test("matrix with clear optimal block"):
    val matrix = List(
      List(-1, -1, -1),
      List(-1, 5, 5),
      List(-1, 5, 5)
    )
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result == 20)

  test("leetcode style example"):
    val matrix = List(
      List(1, 2, -1, -4, -20),
      List(-8, -3, 4, 2, 1),
      List(3, 8, 10, 1, 3),
      List(-4, -1, 1, 7, -6)
    )
    val result = solver.findMaxSubmatrixSum(matrix)
    assert(result >= 29)