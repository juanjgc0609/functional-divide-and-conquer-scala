package algorithms

import scala.annotation.tailrec

class MaxXORSolver extends MaxXOR:
  def findMaxXORPair(nums: List[Int]): (Int, (Int, Int)) =
    solve(nums, 30) match
      case (x, y) => (x ^ y, (x, y))


  @tailrec
  final def solve(list: List[Int], bit: Int): (Int, Int) =
    if (bit < 0 || !listLengthAtLeast2(list)) getBaseCasePair(list)
    else
      partition(list, bit, Nil, Nil) match
        case (Nil, Nil) => getBaseCasePair(list)
        case (Nil, ones) => solve(ones, bit - 1)
        case (zeros, Nil) => solve(zeros, bit - 1)
        case (zeros, ones) => findOptimalPair(zeros, ones, bit - 1)

  @tailrec
  final def findOptimalPair(zeros: List[Int], ones: List[Int], bit: Int): (Int, Int) =
    if (bit < 0) (zeros.head, ones.head)
    else
      partition(zeros, bit, Nil, Nil) match
        case (zerosWithCurrentBit0, zerosWithCurrentBit1) =>
          partition(ones, bit, Nil, Nil) match
            case (onesWithCurrentBit0, onesWithCurrentBit1) =>
              if (zerosWithCurrentBit0 != Nil && onesWithCurrentBit1 != Nil)
                findOptimalPair(zerosWithCurrentBit0, onesWithCurrentBit1, bit - 1)
              else if (zerosWithCurrentBit1 != Nil && onesWithCurrentBit0 != Nil)
                findOptimalPair(zerosWithCurrentBit1, onesWithCurrentBit0, bit - 1)
              else
                findOptimalPair(zeros, ones, bit - 1)


  @tailrec
  final def partition(list: List[Int], bit: Int, zeros: List[Int], ones: List[Int]): (List[Int], List[Int]) =
    list match
      case Nil => (zeros, ones)
      case head :: tail =>
        if ((head & (1 << bit)) == 0) partition(tail, bit, head :: zeros, ones)
        else partition(tail, bit, zeros, head :: ones)

  def getBaseCasePair(list: List[Int]): (Int, Int) =
    list match
      case Nil => (0, 0)
      case head :: Nil => (head, head)
      case head :: tail => (head, tail.head)

  @tailrec
  final def listLengthAtLeast2(list: List[Int], acc: Int = 0): Boolean =
    if (acc >= 2) true
    else
      list match
        case Nil => false
        case head :: tl => listLengthAtLeast2(tl, acc + 1)