import algorithms.MaxXORSolver
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.BeforeAndAfter


class MaxXORSolverUnitTest extends AnyFunSuite with BeforeAndAfter {
  var solver: MaxXORSolver = _
  before {
    solver = new MaxXORSolver()
  }
  test("two equal elements -> XOR 0 with that pair") {
    assert(solver.findMaxXORPair(List(7, 7)) == (0, (7, 7)))
  }

  test("two different elements -> correct XOR and pair") {
    assert(solver.findMaxXORPair(List(5, 9)) == (12, (5, 9)))
  }
  test("all elements equal -> XOR 0 with valid pair") {
    assert(solver.findMaxXORPair(List(7, 7, 7)) == (0, (7, 7)))
  }

  test("some elements repeated -> still finds best distinct pair") {
    assert(solver.findMaxXORPair(List(7, 7, 8, 8)) == (15, (7, 8)))
  }

  test("two consecutive numbers starting from 0") {
    assert(solver.findMaxXORPair(List(0, 1)) == (1, (0, 1)))
  }

  test("several consecutive numbers") {
    val result = solver.findMaxXORPair(List(0, 1, 2, 3, 4))
    assert(result._1 == 7 && result._2 == (3, 4))
  }

  test("classic unordered example") {
    assert(solver.findMaxXORPair(List(3, 10, 5, 25, 2, 8)) == (28, (5, 25)))
  }

  test("bigger toy list from example") {
    assert(solver.findMaxXORPair(List(14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70))._1 == 127)
  }

  test("list containing 0 and another number") {
    assert(solver.findMaxXORPair(List(0, 15)) == (15, (0, 15)))
  }

  test("powers of two -> XOR is their sum") {
    assert(solver.findMaxXORPair(List(8, 16)) == (24, (8, 16)))
  }
  test("listLengthAtLeast2") {
    assert(!solver.listLengthAtLeast2(Nil))
    assert(!solver.listLengthAtLeast2(List(1)))
    assert(solver.listLengthAtLeast2(List(1, 2)))
    assert(solver.listLengthAtLeast2(List(1, 2, 3)))
  }
  test("partition") {
    assert(solver.partition(Nil, 0, Nil, Nil) == (Nil, Nil))
    assert(solver.partition(List(1), 0, Nil, Nil) == (Nil, List(1)))
    assert(solver.partition(List(2), 1, Nil, Nil) == (Nil, List(2)))
    assert(solver.partition(List(1, 2, 3), 0, Nil, Nil) == (List(2), List(3, 1)))
    assert(solver.partition(List(1, 2, 3), 1, Nil, Nil) == (List(1), List(3, 2)))
    assert(solver.partition(List(1, 2, 3), 2, Nil, Nil) == (List(3, 2, 1), Nil))
  }
  test("getBaseCasePair") {
    assert(solver.getBaseCasePair(Nil) == (0, 0))
    assert(solver.getBaseCasePair(List(1)) == (1, 1))
    assert(solver.getBaseCasePair(List(1, 2)) == (1, 2))
    assert(solver.getBaseCasePair(List(1, 2, 3)) == (1, 2))
  }
  test("findOptimalPair") {
    assert(solver.findOptimalPair(List(0), List(1), 0) == (0, 1))
    assert(solver.findOptimalPair(List(2), List(1), 1) == (2, 1))
    assert(solver.findOptimalPair(List(2, 3), List(1, 0), 1) == (2, 1))
    assert(solver.findOptimalPair(List(4, 5), List(1, 0), 2) == (4, 1))
    assert(solver.findOptimalPair(List(4, 5), List(6, 7), 2) == (4, 7))
  }
  test("solve") {
    assert(solver.solve(Nil, 0) == (0, 0))
    assert(solver.solve(List(1), 0) == (1, 1))
    assert(solver.solve(List(1, 2), 1) == (1, 2))
    assert(solver.solve(List(1, 2, 3), 1) == (1, 2))
    assert(solver.solve(List(3, 10, 5, 25, 2, 8), 4) == (5, 25))
  }

}