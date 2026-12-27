package utils

import algorithms.PolynomialMultiplierSolver

import java.io.*

class TestDataGenerator:
  val sizes = List(10000, 100000, 1000000)

  private def writeToFile(fileName: String, content: String): Unit =
    val file = new File(s"./src/test/resources/$fileName")
    file.getParentFile.mkdirs()
    if !file.exists() then
      val pw = new PrintWriter(file)
      try pw.write(content)
      finally pw.close()

  def generateAllXOR(): Unit =
    sizes.foreach(size => generateXORTestData(size))

  private def generateXORTestData(size: Int): Unit =
    val numbers = size match
      case 10000 =>
        (0 until size).toList
      case 100000 =>
        (0 until size).map(_ * 2).toList
      case 1000000 =>
        (0 until size).map(i => Int.MaxValue - i).toList

    val inputContent = numbers.mkString(" ")
    writeToFile(s"xor/xor_input_${size}.txt", inputContent)

  def generateSubmatrixTestData(): Unit =
    List(10, 100, 1000).foreach(size => generateSubmatrix(size))

  private def generateSubmatrix(size: Int): Unit =
    val random = new scala.util.Random()
    val matrix = List.fill(size, size)(random.between(-100, 100))
    val content = matrix.map(_.mkString(" ")).mkString("\n")
    writeToFile(s"submatrix/submatrix_input_$size.txt", content)


  def generatePolynomialTestData(): Unit =
    List(100, 1000, 5000).foreach(size => generatePolynomial(size))

  private def generatePolynomial(size: Int): Unit =
    val random = new scala.util.Random()
    val A = List.fill(size)(random.between(-10, 10))
    val B = List.fill(size)(random.between(-10, 10))

    val solver = new PolynomialMultiplierSolver()
    val result = solver.multiplyPolynomials(A, B)

    val inputContent = A.mkString(" ") + "\n" + B.mkString(" ")
    val outputContent = result.mkString(" ")

    writeToFile(s"polynomial/poly_input_$size.txt", inputContent)
    writeToFile(s"polynomial/poly_output_$size.txt", outputContent)