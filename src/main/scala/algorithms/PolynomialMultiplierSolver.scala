package algorithms
import scala.annotation.tailrec

class PolynomialMultiplierSolver extends PolynomialMultiplier:

  def multiplyPolynomials(A: List[Int], B: List[Int]): List[Int] =
    A match
      case Nil => Nil
      case head :: tail =>
        B match
          case Nil => Nil
          case bHead :: bTail =>
            // Shifting can leave zeros past the degree of the product when the lengths differ
            divide(karatsuba(A, B), getLength(A, 0) + getLength(B, 0) - 1, Nil, 0) match
              case (product, zeros) => product

  final def karatsuba(A: List[Int], B: List[Int]): List[Int] =
    getLength(A, 0) match
      case n if n <= 1 =>
        multiplySimple(A, B)
      case n =>
        divide(A, n / 2, Nil, 0) match
          case (low1, high1) =>
            divide(B, n / 2, Nil, 0) match
              case (low2, high2) =>
                combineResults(
                  karatsuba(low1, low2),
                  karatsuba(high1, high2),
                  karatsuba(addPolynomials(low1, high1, Nil), addPolynomials(low2, high2, Nil)),
                  n
                )

  final def multiplySimple(A: List[Int], B: List[Int]): List[Int] =
    A match
      case Nil => Nil
      case aHead :: aTail =>
        B match
          case Nil => Nil
          case bHead :: bTail =>
            multiplyByEachTerm(A, B, 0, Nil)

  @tailrec
  final def multiplyByEachTerm(A: List[Int], B: List[Int], shift: Int, acc: List[Int]): List[Int] =
    B match
      case Nil => acc
      case bHead :: bTail =>
        shiftPolynomial(multiplyByScalar(A, bHead, Nil), shift, Nil) match
          case shifted =>
            addPolynomials(acc, shifted, Nil) match
              case newAcc =>
                multiplyByEachTerm(A, bTail, shift + 1, newAcc)

  @tailrec
  final def multiplyByScalar(list: List[Int], scalar: Int, acc: List[Int]): List[Int] =
    list match
      case Nil => reverseList(acc, Nil)
      case head :: tail =>
        multiplyByScalar(tail, scalar, (head * scalar) :: acc)

  final def combineResults(z0: List[Int], z2: List[Int], z1temp: List[Int], n: Int): List[Int] =
    subtractPolynomials(z1temp, z0, Nil) match
      case temp1 =>
        subtractPolynomials(temp1, z2, Nil) match
          case z1 =>
            // z2 is shifted twice the split point, which is n - 1 when n is odd
            addThreeShifted(z2, z1, z0, 2 * (n / 2), n / 2)

  final def addThreeShifted(p1: List[Int], p2: List[Int], p3: List[Int], shift1: Int, shift2: Int): List[Int] =
    shiftPolynomial(p1, shift1, Nil) match
      case s1 =>
        shiftPolynomial(p2, shift2, Nil) match
          case s2 =>
            addPolynomials(s1, s2, Nil) match
              case temp => addPolynomials(temp, p3, Nil)

  @tailrec
  final def getLength(list: List[Int], acc: Int): Int =
    list match
      case Nil => acc
      case head :: tail => getLength(tail, acc + 1)

  @tailrec
  final def divide(list: List[Int], n: Int, acc: List[Int], count: Int): (List[Int], List[Int]) =
    list match
      case Nil => (reverseList(acc, Nil), Nil)
      case head :: tail =>
        if count < n then
          divide(tail, n, head :: acc, count + 1)
        else
          (reverseList(acc, Nil), list)

  @tailrec
  final def addPolynomials(p1: List[Int], p2: List[Int], acc: List[Int]): List[Int] =
    p1 match
      case Nil =>
        p2 match
          case Nil => reverseList(acc, Nil)
          case h2 :: t2 => addPolynomials(Nil, t2, h2 :: acc)
      case h1 :: t1 =>
        p2 match
          case Nil => addPolynomials(t1, Nil, h1 :: acc)
          case h2 :: t2 => addPolynomials(t1, t2, (h1 + h2) :: acc)

  @tailrec
  final def subtractPolynomials(p1: List[Int], p2: List[Int], acc: List[Int]): List[Int] =
    p1 match
      case Nil =>
        p2 match
          case Nil => reverseList(acc, Nil)
          case h2 :: t2 => subtractPolynomials(Nil, t2, (-h2) :: acc)
      case h1 :: t1 =>
        p2 match
          case Nil => subtractPolynomials(t1, Nil, h1 :: acc)
          case h2 :: t2 => subtractPolynomials(t1, t2, (h1 - h2) :: acc)

  @tailrec
  final def shiftPolynomial(poly: List[Int], shift: Int, zeros: List[Int]): List[Int] =
    if shift == 0 then
      appendLists(zeros, poly, Nil)
    else
      shiftPolynomial(poly, shift - 1, 0 :: zeros)

  @tailrec
  final def appendLists(list1: List[Int], list2: List[Int], acc: List[Int]): List[Int] =
    list1 match
      case Nil =>
        list2 match
          case Nil => reverseList(acc, Nil)
          case h2 :: t2 => appendLists(Nil, t2, h2 :: acc)
      case h1 :: t1 => appendLists(t1, list2, h1 :: acc)

  @tailrec
  final def reverseList(list: List[Int], acc: List[Int]): List[Int] =
    list match
      case Nil => acc
      case head :: tail => reverseList(tail, head :: acc)