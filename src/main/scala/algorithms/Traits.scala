package algorithms

trait DivideAndConquer

trait MaxXOR extends DivideAndConquer:
  def findMaxXORPair(numbers: List[Int]): (Int, (Int, Int))

  def solve(list: List[Int], bit: Int): (Int, Int)

  def findOptimalPair(zeros: List[Int], ones: List[Int], bit: Int): (Int, Int)

  def partition(list: List[Int], bit: Int, zeros: List[Int], ones: List[Int]): (List[Int], List[Int])

  def getBaseCasePair(list: List[Int]): (Int, Int)

  def listLengthAtLeast2(list: List[Int], acc: Int = 0): Boolean


trait MaxSubmatrix extends DivideAndConquer:
  def findMaxSubmatrixSum(matrix: List[List[Int]]): Int

  def getMatrixSize(matrix: List[List[Int]], acc: Int): Int

  def getListSize(list: List[Int], acc: Int): Int

  def buildZeroList(size: Int, acc: List[Int]): List[Int]

  def findMaxSumRecursive(matrix: List[List[Int]], startRow: Int, cols: Int, rows: Int, best: Int): Int

  def findMaxSumForEndRow(matrix: List[List[Int]], startRow: Int, currentEndRow: Int, cols: Int, rows: Int, compressed: List[Int], best: Int): Int

  def addRowToCompressed(row: List[Int], compressed: List[Int], acc: List[Int]): List[Int]

  def getRow(matrix: List[List[Int]], rowIndex: Int): List[Int]

  def findMaxSubarraySum(arr: List[Int]): Int

  def kadaneAlgorithm(arr: List[Int], maxSoFar: Int, maxEndingHere: Int): Int


trait PolynomialMultiplier extends DivideAndConquer:
  def multiplyPolynomials(poly1: List[Int], poly2: List[Int]): List[Int]

  def karatsuba(A: List[Int], B: List[Int]): List[Int]

  def combineResults(z0: List[Int], z2: List[Int], z1temp: List[Int], n: Int): List[Int]

  def addThreeShifted(p1: List[Int], p2: List[Int], p3: List[Int], shift1: Int, shift2: Int): List[Int]

  def getLength(list: List[Int], acc: Int): Int

  def divide(list: List[Int], n: Int, acc: List[Int], count: Int): (List[Int], List[Int])

  def multiplySimple(A: List[Int], B: List[Int]): List[Int]

  def addPolynomials(p1: List[Int], p2: List[Int], acc: List[Int]): List[Int]

  def subtractPolynomials(p1: List[Int], p2: List[Int], acc: List[Int]): List[Int]

  def shiftPolynomial(poly: List[Int], shift: Int, acc: List[Int]): List[Int]

  def appendLists(list1: List[Int], list2: List[Int], acc: List[Int]): List[Int]

  def reverseList(list: List[Int], acc: List[Int]): List[Int]
