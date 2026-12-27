package utils

import scala.io.Source

class FileReader:

  def readXORTestResource(fileName: String): List[Int] =
    val path = s"src/test/resources/$fileName"
    val source = Source.fromFile(path)
    try source.mkString.split("\\s+").map(_.toInt).toList
    finally source.close()
    
  
  def readMatrix(fileName: String): List[List[Int]] =
    val path = s"src/test/resources/matrix/$fileName"
    val source = Source.fromFile(path)
    try source.getLines().toList.map(_.split("\\s+").map(_.toInt).toList)
    finally source.close()

  def readMatrixOutput(fileName: String): Int =
    val path = s"src/test/resources/matrix/$fileName"
    val source = Source.fromFile(path)
    try source.getLines().next().toInt
    finally source.close()

  def readSubmatrix(fileName: String): List[List[Int]] =
    val path = s"src/test/resources/submatrix/$fileName"
    val source = Source.fromFile(path)
    try source.getLines().toList.map(_.split("\\s+").map(_.toInt).toList)
    finally source.close()

  def readSubmatrixOutput(fileName: String): Int =
    val path = s"src/test/resources/submatrix/$fileName"
    val source = Source.fromFile(path)
    try source.getLines().next().toInt
    finally source.close()

  def readPolynomials(fileName: String): (List[Int], List[Int]) =
    val path = s"src/test/resources/polynomial/$fileName"
    val source = Source.fromFile(path)
    try
      val lines = source.getLines().toList
      val polyA = lines(0).split("\\s+").map(_.toInt).toList
      val polyB = lines(1).split("\\s+").map(_.toInt).toList
      (polyA, polyB)
    finally source.close()

  def readPolynomialOutput(fileName: String): List[Int] =
    val path = s"src/test/resources/polynomial/$fileName"
    val source = Source.fromFile(path)
    try source.getLines().next().split("\\s+").map(_.toInt).toList
    finally source.close()
