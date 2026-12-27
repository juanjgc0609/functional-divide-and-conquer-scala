package algorithms

import scala.annotation.tailrec

class MaxSubmatrixSolver extends MaxSubmatrix:

  def findMaxSubmatrixSum(matrix: List[List[Int]]): Int =
    matrix match
      case Nil => 0
      case head :: tail =>
        getMatrixSize(matrix, 0) match
          case rows =>
            getListSize(head, 0) match
              case cols =>
                findMaxSumRecursive(matrix, 0, cols, rows, Int.MinValue)

  @tailrec
  final def getMatrixSize(matrix: List[List[Int]], acc: Int): Int =
    matrix match
      case Nil => acc
      case head :: tail => getMatrixSize(tail, acc + 1)

  @tailrec
  final def getListSize(list: List[Int], acc: Int): Int =
    list match
      case Nil => acc
      case head :: tail => getListSize(tail, acc + 1)

  @tailrec
  final def buildZeroList(size: Int, acc: List[Int]): List[Int] =
    if (size <= 0)
      acc
    else
      buildZeroList(size - 1, 0 :: acc)

  @tailrec
  final def findMaxSumRecursive(matrix: List[List[Int]], startRow: Int, cols: Int, rows: Int, best: Int): Int =
    if (startRow >= rows)
      best
    else
      buildZeroList(cols, Nil) match
        case initialCompressed =>
          findMaxSumForEndRow(matrix, startRow, startRow, cols, rows, initialCompressed, best) match
            case updatedBest =>
              findMaxSumRecursive(matrix, startRow + 1, cols, rows, updatedBest)

  @tailrec
  final def findMaxSumForEndRow(matrix: List[List[Int]], startRow: Int, currentEndRow: Int, cols: Int, rows: Int, compressed: List[Int], best: Int): Int =
    if (currentEndRow >= rows)
      best
    else
      getRow(matrix, currentEndRow) match
        case currentRow =>
          addRowToCompressed(currentRow, compressed, Nil) match
            case newCompressed =>
              findMaxSubarraySum(newCompressed) match
                case max1D =>
                  findMaxSumForEndRow(
                    matrix,
                    startRow,
                    currentEndRow + 1,
                    cols,
                    rows,
                    newCompressed,
                    if (max1D > best) max1D else best
                  )

  @tailrec
  final def addRowToCompressed(row: List[Int], compressed: List[Int], acc: List[Int]): List[Int] =
    (row, compressed) match
      case (Nil, Nil) => acc.reverse
      case (r :: rs, c :: cs) => addRowToCompressed(rs, cs, (r + c) :: acc)
      case (Nil, c :: cs) => acc.reverse
      case (r :: rs, Nil) => acc.reverse

  @tailrec
  final def getRow(matrix: List[List[Int]], rowIndex: Int): List[Int] =
    matrix match
      case Nil => Nil
      case head :: tail =>
        if (rowIndex == 0)
          head
        else
          getRow(tail, rowIndex - 1)

  final def findMaxSubarraySum(arr: List[Int]): Int =
    arr match
      case Nil => 0
      case head :: tail => kadaneAlgorithm(tail, head, head)

  @tailrec
  final def kadaneAlgorithm(arr: List[Int], maxSoFar: Int, maxEndingHere: Int): Int =
    arr match
      case Nil => maxSoFar
      case head :: tail =>
        kadaneAlgorithm(
          tail,
          if (maxEndingHere + head > head)
            if (maxEndingHere + head > maxSoFar) maxEndingHere + head else maxSoFar
          else
            if (head > maxSoFar) head else maxSoFar,
          if (maxEndingHere + head > head) maxEndingHere + head else head
        )