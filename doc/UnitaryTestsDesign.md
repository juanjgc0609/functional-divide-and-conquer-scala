# Diseño de Tests Unitarios

## Configuración de los Escenarios

| Name | Class | Scenario |
|------|-------|----------|
| setup1() | MaxSubmatrixSolverUnitTest | solver = new MaxSubmatrixSolver() |
| setup2() | MaxXORSolverUnitTest | solver = new MaxXORSolver() |
| setup3() | PolynomialMultiplierSolverUnitTest | solver = new PolynomialMultiplierSolver() |

---

## Diseño de Casos de Prueba

### MaxSubmatrixSolver Tests

#### Test's Goal: Verify that an empty matrix returns 0 as the maximum submatrix sum

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = Nil | The algorithm returns 0 for an empty matrix<br>`result == 0` |

#### Test's Goal: Verify that a single positive element returns that element as the maximum sum

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(5)) | The algorithm returns the single positive value<br>`result == 5` |

#### Test's Goal: Verify that a single negative element returns that element as the maximum sum

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(-3)) | The algorithm returns the single negative value<br>`result == -3` |

#### Test's Goal: Verify that a 2x2 matrix with all positive elements returns the sum of all elements

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(1, 2), List(3, 4)) | The algorithm returns the total sum of all positive elements<br>`result == 10` |

#### Test's Goal: Verify that the algorithm finds the optimal submatrix in a 2x2 matrix with mixed values

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(-1, 2), List(3, -4)) | The algorithm identifies the optimal submatrix containing only element 3<br>`result == 3` |

#### Test's Goal: Verify the classic maximum subarray problem extended to 2D

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(1, 2, -1), List(-4, -3, 1), List(2, 1, -5)) | The algorithm finds the maximum sum submatrix<br>`result == 3` |

#### Test's Goal: Verify that when all elements are negative, the algorithm returns the largest (least negative) element

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(-5, -2), List(-3, -1)) | The algorithm returns the least negative value<br>`result == -1` |

#### Test's Goal: Verify maximum subarray problem in a single row matrix

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(1, -3, 2, 1, -1)) | The algorithm finds the maximum contiguous sum in the row<br>`result == 3` |

#### Test's Goal: Verify maximum subarray problem in a single column matrix

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(1), List(-3), List(2), List(1), List(-1)) | The algorithm finds the maximum contiguous sum in the column<br>`result == 3` |

#### Test's Goal: Verify that a matrix with all zeros returns 0

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(0, 0, 0), List(0, 0, 0), List(0, 0, 0)) | The algorithm returns 0 for a zero matrix<br>`result == 0` |

#### Test's Goal: Verify that the algorithm identifies a clear optimal block within a matrix

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(-1, -1, -1), List(-1, 5, 5), List(-1, 5, 5)) | The algorithm identifies the 2x2 block of 5s<br>`result == 20` |

#### Test's Goal: Verify the algorithm with a LeetCode-style complex example

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxSubmatrixSolver | findMaxSubmatrixSum() | setup1() | matrix = List(List(1, 2, -1, -4, -20), List(-8, -3, 4, 2, 1), List(3, 8, 10, 1, 3), List(-4, -1, 1, 7, -6)) | The algorithm finds a submatrix with sum at least 29<br>`result >= 29` |

---

### MaxXORSolver Tests

#### Test's Goal: Verify that two equal elements produce XOR 0

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = List(7, 7) | The algorithm returns XOR value 0 with the pair (7, 7)<br>`result == (0, (7, 7))` |

#### Test's Goal: Verify that two different elements produce the correct XOR value and pair

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = List(5, 9) | The algorithm returns XOR value 12 with the pair (5, 9)<br>`result == (12, (5, 9))` |

#### Test's Goal: Verify that when all elements are equal, XOR is 0 with a valid pair

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = List(7, 7, 7) | The algorithm returns XOR value 0 with pair (7, 7)<br>`result == (0, (7, 7))` |

#### Test's Goal: Verify that with repeated elements, the algorithm finds the best distinct pair

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = List(7, 7, 8, 8) | The algorithm finds the maximum XOR between distinct values<br>`result == (15, (7, 8))` |

#### Test's Goal: Verify XOR of two consecutive numbers starting from 0

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = List(0, 1) | The algorithm returns XOR value 1<br>`result == (1, (0, 1))` |

#### Test's Goal: Verify the algorithm finds maximum XOR in several consecutive numbers

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = List(0, 1, 2, 3, 4) | The algorithm finds the pair with maximum XOR<br>`result._1 == 7 && result._2 == (3, 4)` |

#### Test's Goal: Verify the classic unordered example for maximum XOR

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = List(3, 10, 5, 25, 2, 8) | The algorithm identifies the optimal pair<br>`result == (28, (5, 25))` |

#### Test's Goal: Verify the algorithm with a bigger toy list from LeetCode

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = List(14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70) | The algorithm finds maximum XOR value of 127<br>`result._1 == 127` |

#### Test's Goal: Verify XOR when list contains 0 and another number

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = List(0, 15) | The algorithm returns XOR of 0 and 15<br>`result == (15, (0, 15))` |

#### Test's Goal: Verify that XOR of powers of two equals their sum

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = List(8, 16) | The algorithm returns XOR value equal to sum<br>`result == (24, (8, 16))` |

#### Test's Goal: Verify that listLengthAtLeast2 correctly validates list length

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | listLengthAtLeast2() | setup2() | Nil, List(1), List(1, 2), List(1, 2, 3) | Returns false for lists with < 2 elements, true otherwise<br>`false, false, true, true` |

#### Test's Goal: Verify the partition function correctly splits lists based on bit position

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | partition() | setup2() | Various lists and bit positions | Correctly partitions elements into two groups<br>Multiple assertions verify partitioning logic |

#### Test's Goal: Verify getBaseCasePair handles edge cases correctly

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | getBaseCasePair() | setup2() | Nil, List(1), List(1, 2), List(1, 2, 3) | Returns appropriate base case pairs<br>Various assertions for different inputs |

#### Test's Goal: Verify findOptimalPair finds the best XOR pair from two partitioned lists

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findOptimalPair() | setup2() | Two partitioned lists and bit position | Returns the optimal pair with maximum XOR<br>Multiple assertions for various inputs |

#### Test's Goal: Verify solve function with various inputs

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | solve() | setup2() | Lists of varying sizes and a bit position | Returns the optimal pair for maximum XOR<br>Multiple test cases verified |

#### Test's Goal: Verify performance with large input (10 million elements)

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| MaxXORSolver | findMaxXORPair() | setup2() | list = (0 to 10000000).toList | The algorithm efficiently handles large input and finds correct maximum XOR<br>`result._1 == 16777215 && result._1 == (result._2._1 ^ result._2._2)` |

---

### PolynomialMultiplierSolver Tests

#### Test's Goal: Verify multiplication of two constant polynomials

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| PolynomialMultiplierSolver | multiplyPolynomials() | setup3() | poly1 = List(3), poly2 = List(5) | The algorithm multiplies two constants correctly<br>`result == List(15)` |

#### Test's Goal: Verify that multiplying by an empty polynomial returns Nil

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| PolynomialMultiplierSolver | multiplyPolynomials() | setup3() | poly1 = List(1, 2, 3), poly2 = Nil | The algorithm returns Nil when one polynomial is empty<br>`result == Nil` |

#### Test's Goal: Verify multiplication with negative coefficients

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| PolynomialMultiplierSolver | multiplyPolynomials() | setup3() | poly1 = List(1, -1), poly2 = List(1, 1) | The algorithm correctly handles negative coefficients<br>`result == List(1, 0, -1)` |

#### Test's Goal: Verify multiplication of linear polynomials

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| PolynomialMultiplierSolver | multiplyPolynomials() | setup3() | poly1 = List(1, 1), poly2 = List(2, 1) | The algorithm multiplies linear polynomials correctly<br>`result == List(2, 3, 1)` |

#### Test's Goal: Verify multiplication of polynomials with mixed signs

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| PolynomialMultiplierSolver | multiplyPolynomials() | setup3() | poly1 = List(2, -3), poly2 = List(-1, 1) | The algorithm handles mixed positive and negative coefficients<br>`result == List(-2, 5, -3)` |

#### Test's Goal: Verify Karatsuba algorithm indirectly via multiplyPolynomials

| Class | Method | Scenario | Input Values | Expected Result |
|-------|--------|----------|--------------|-----------------|
| PolynomialMultiplierSolver | multiplyPolynomials() | setup3() | poly1 = List(1, 1), poly2 = List(1, 1) | The algorithm uses Karatsuba multiplication correctly<br>`result == List(1, 2, 1)` |

#### Link Resources: https://drive.google.com/drive/folders/1XLA2xrehbeXCjWNLu9az4ioaIbfjHhYB?usp=drive_link