import algorithms.MaxXORSolver
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.BeforeAndAfter
import utils.{FileReader, TestDataGenerator}


class MaxXORSolverTest extends AnyFunSuite with BeforeAndAfter:
  var solver: MaxXORSolver = _
  var fileTest: FileReader = _
  before {
    fileTest = new FileReader()
    solver = new MaxXORSolver()
    TestDataGenerator().generateAllXOR()
  }


  def validateXORResult(nums: List[Int], result: (Int, (Int, Int))): Unit =
    val (maxXor, (x, y)) = result
    assert(nums.contains(x), s"First element of the pair $x is not in the input list")
    assert(nums.contains(y), s"Second element of the pair $y is not in the input list")
    assert((x ^ y) == maxXor, s"The XOR of the pair ($x, $y) does not equal the reported maximum XOR $maxXor")

  test("small input XOR power sequential") {
    val input = fileTest.readXORTestResource("xor/xor_input_10000.txt")
    val result = solver.findMaxXORPair(input)
    validateXORResult(input, result)
  }

  test("medium input XOR power of 2") {
    val input = fileTest.readXORTestResource("xor/xor_input_100000.txt")
    val result = solver.findMaxXORPair(input)
    validateXORResult(input, result)
  }

  test("large input XOR descending") {
    val input = fileTest.readXORTestResource("xor/xor_input_1000000.txt")
    val result = solver.findMaxXORPair(input)
    validateXORResult(input, result)
  }