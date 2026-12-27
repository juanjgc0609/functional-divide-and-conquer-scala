# Problema 1

# Demostración por Inducción Estructural Max XOR Pair

**Proposición:** P(list, bit) = "El algoritmo solve(list, bit) encuentra correctamente el par de números (x, y) que maximiza la operación XOR en la lista list considerando los bits desde la posición bit hasta la posición 0"

Definimos P como la propiedad que establece que para cualquier lista de enteros list y cualquier posición de bit bit, la función solve retorna una tupla (x, y) donde x ⊕ y = max{a ⊕ b | a, b ∈ list, a ≠ b} cuando |list| ≥ 2, y maneja apropiadamente los casos base cuando |list| < 2. La función findMaxXORPair(nums) aplica solve(nums, 30) y transforma el resultado según (x, y) => (x ^ y, (x, y)).

## Paso Base

Para bit < 0 o cuando listLengthAtLeast2(list) = false, analizamos la estructura de list.

Si list = Nil, solve aplica getBaseCasePair(Nil) = (0, 0). En findMaxXORPair, esto produce (0 ^ 0, (0, 0)) = (0, (0, 0)). Esto es correcto pues no existen elementos para formar pares.

Si list = [a], solve aplica getBaseCasePair([a]) = (a, a). En findMaxXORPair, esto produce (a ^ a, (a, a)) = (0, (a, a)). Este caso base es correcto cuando no hay suficientes elementos distintos.

Si list = [a, b], solve aplica getBaseCasePair([a, b]) = (a, b). En findMaxXORPair, esto produce (a ^ b, (a, b)). Esto es correcto pues a ⊕ b es el único XOR posible entre elementos distintos de la lista.

Para |list| ≥ 2 y bit < 0, solve aplica getBaseCasePair que retorna (list.head, list.tail.head). La aplicación en findMaxXORPair produce el XOR correspondiente.

Por lo tanto se cumple el paso base ya que getBaseCasePair maneja correctamente todos los casos posibles de la estructura de list cuando no es posible continuar la recursión.

Con esto terminamos la primera parte de la prueba.

## Paso Recursivo

Supongamos que P(L, k) se cumple para cualquier lista L y cualquier k < bit. Esto significa que solve(L, k) retorna el par (x, y) tal que x ⊕ y es máximo considerando los bits desde la posición k hacia abajo.

Para bit ≥ 0 y list con listLengthAtLeast2(list) = true, solve ejecuta partition(list, bit, Nil, Nil) donde se divide list en zeros = {n ∈ list | bit(n, bit) = 0} y ones = {n ∈ list | bit(n, bit) = 1}. Por definición de partition, zeros ∪ ones = list y zeros ∩ ones = ∅.

El algoritmo solve resuelve cuatro subcasos según la estructura resultante de la partición:

**Subcaso 1:** zeros = Nil ∧ ones = Nil. Esto implica list = Nil, contradiciendo listLengthAtLeast2(list) = true, por tanto solve ejecuta getBaseCasePair(list) como medida de seguridad.

**Subcaso 2:** zeros = Nil ∧ ones ≠ Nil. Todos los elementos tienen bit 1 en posición bit, por tanto solve(ones, bit - 1) encuentra el par óptimo. Por hipótesis inductiva, este resultado es correcto pues ones ⊆ list y bit - 1 < bit.

**Subcaso 3:** zeros ≠ Nil ∧ ones = Nil. Todos los elementos tienen bit 0 en posición bit, por tanto solve(zeros, bit - 1) encuentra el par óptimo. Por hipótesis inductiva, este resultado es correcto pues zeros ⊆ list y bit - 1 < bit.

**Subcaso 4:** zeros ≠ Nil ∧ ones ≠ Nil. solve ejecuta findOptimalPair(zeros, ones, bit - 1).

Para el análisis de findOptimalPair(zeros, ones, bit), si x ∈ zeros e y ∈ ones, entonces bit(x, bit) = 0 y bit(y, bit) = 1. Por tanto, x ⊕ y tiene bit 1 en posición bit, contribuyendo con 2^bit al resultado. Cualquier par dentro del mismo grupo contribuye con 0 en esta posición.

La función findOptimalPair busca recursivamente el par óptimo entre grupos, aplicando partition en zeros y ones para las posiciones de bit menores. En cada nivel recursivo, mantiene elementos de grupos opuestos para maximizar el XOR en la posición más significativa disponible. Específicamente, busca combinaciones donde zerosWithCurrentBit0 ≠ Nil ∧ onesWithCurrentBit1 ≠ Nil o zerosWithCurrentBit1 ≠ Nil ∧ onesWithCurrentBit0 ≠ Nil para maximizar el bit actual.

Cuando findOptimalPair alcanza bit < 0, retorna (zeros.head, ones.head), garantizando que los elementos provienen de grupos diferentes y por tanto tienen XOR máximo en la posición original de separación.

solve retorna el resultado de findOptimalPair en el Subcaso 4, que es correcto porque todo par óptimo global debe provenir de grupos diferentes cuando la partición es no trivial, ya que 2^bit > ∑(i=0 to bit-1) 2^i.

Esto prueba el paso recursivo porque partition identifica correctamente cuándo el par óptimo debe provenir de grupos diferentes, la hipótesis inductiva garantiza la correctitud de las llamadas recursivas a solve, y findOptimalPair encuentra el par óptimo inter-grupos maximizando el bit más significativo disponible.

Con esto se termina la última parte de la prueba.

Por todo lo anterior se demuestra por inducción estructural que solve(list, bit) encuentra correctamente el par óptimo, y en consecuencia findMaxXORPair(nums) retorna correctamente (maxXor, (x, y)) donde maxXor = x ^ y es el XOR máximo posible en nums, aplicando el match case sobre el resultado de solve(nums, 30).

# Problema 2

# Demostración por Inducción Estructural de MaxSubmatrix Sum

**Proposición:** P(matrix) = "El algoritmo findMaxSubmatrixSum(matrix) encuentra correctamente la suma máxima de cualquier submatriz contigua en matrix"

Definimos P como la propiedad que establece que para cualquier matriz de enteros matrix representada como List[List[Int]], la función findMaxSubmatrixSum retorna el valor máximo de la suma de todos los elementos en cualquier submatriz rectangular contigua de matrix. Una submatriz queda determinada por las coordenadas (r₁, c₁, r₂, c₂) donde 0 ≤ r₁ ≤ r₂ < m y 0 ≤ c₁ ≤ c₂ < n.

## Paso Base

Para matrix = Nil, findMaxSubmatrixSum aplica pattern matching y retorna 0. Esto es correcto pues una matriz vacía no contiene elementos para formar submatrices.

Para matrix = [[a]], una matriz unitaria, getMatrixSize retorna rows = 1 y getListSize retorna cols = 1. Luego findMaxSumRecursive(matrix, 0, 1, 1, Int.MinValue) ejecuta con startRow = 0 < rows. La función buildZeroList(1, Nil) genera [0], y findMaxSumForEndRow con currentEndRow = 0 ejecuta getRow(matrix, 0) que retorna [a]. La función addRowToCompressed([a], [0], Nil) calcula [a], y findMaxSubarraySum([a]) invoca kadaneAlgorithm(Nil, a, a) que retorna inmediatamente a. Dado que a > Int.MinValue, best se actualiza a a. Luego currentEndRow + 1 = 1 ≥ rows, por tanto findMaxSumForEndRow retorna a. Posteriormente findMaxSumRecursive con startRow + 1 = 1 ≥ rows retorna a. Este es el único valor posible y por tanto correcto.

Para matrix = [[a, b]], getMatrixSize retorna rows = 1 y getListSize retorna cols = 2. Luego buildZeroList(2, Nil) genera [0, 0], y getRow(matrix, 0) retorna [a, b]. La función addRowToCompressed calcula [a, b], y findMaxSubarraySum([a, b]) aplica kadaneAlgorithm que evalúa todas las subsecuencias: [a], [b], [a,b], retornando max(a, b, a+b). Esto es correcto pues evalúa todas las submatrices posibles de una fila con dos columnas.

Por lo tanto se cumple el paso base ya que los casos triviales de matrices vacías o de dimensión mínima son manejados correctamente por los casos base de las funciones auxiliares.

Con esto terminamos la primera parte de la prueba.

## Paso Recursivo

Supongamos que P(M) se cumple para cualquier matriz M de dimensiones menores o iguales a matrix, y que todas las funciones auxiliares operan correctamente según sus especificaciones. Para matrix con m filas y n columnas donde m ≥ 1 ∧ n ≥ 1, demostramos que el algoritmo encuentra correctamente la suma máxima.

El algoritmo inicia ejecutando getMatrixSize(matrix, 0) y getListSize(head, 0) que calculan correctamente rows = m y cols = n mediante recursión tail-recursive que cuenta los elementos. Por inducción sobre la estructura de listas, estas funciones retornan los tamaños correctos.

Luego invoca findMaxSumRecursive(matrix, 0, cols, rows, Int.MinValue) que es tail-recursive sobre startRow ∈ [0, m-1]. La función mantiene el invariante que best contiene max{Σ submatrix[r,c] | r₁ < startRow, r₁ ≤ r₂ < m, 0 ≤ c₁ ≤ c₂ < n}, es decir, el máximo de todas las submatrices cuya fila inicial es menor que startRow.

Para cada valor de startRow fijo, la función ejecuta buildZeroList(cols, Nil) que genera una lista de n ceros mediante recursión tail-recursive. Por inducción sobre size, buildZeroList construye correctamente [0, 0, ..., 0] de longitud n. Esta lista initialCompressed representa la suma acumulada de filas desde startRow hasta currentEndRow - 1, inicializada en ceros antes de procesar la primera fila.

Posteriormente invoca findMaxSumForEndRow(matrix, startRow, startRow, cols, rows, initialCompressed, best) que es tail-recursive sobre currentEndRow ∈ [startRow, m-1]. Esta función mantiene el invariante que compressed contiene [Σ(r=startRow hasta currentEndRow-1) matrix[r][c] | c ∈ [0, n-1]], y best contiene el máximo de todas las submatrices con r₁ = startRow y r₂ < currentEndRow ya procesadas.

Para cada valor de currentEndRow, la función ejecuta getRow(matrix, currentEndRow) que es tail-recursive sobre matrix. Por inducción sobre la estructura de matrix, getRow retorna correctamente la fila en posición currentEndRow. Si currentEndRow = 0, retorna head. Si currentEndRow > 0, recursivamente busca en tail con rowIndex - 1 hasta alcanzar rowIndex = 0.

Luego ejecuta addRowToCompressed(currentRow, compressed, Nil) que es tail-recursive sobre los pares (row, compressed). Esta función procesa simultáneamente ambas listas, acumulando r + c en acc para cada par de elementos correspondientes. Por inducción sobre |row|, addRowToCompressed calcula correctamente [compressed[i] + currentRow[i] | i ∈ [0, n-1]], finalizando con acc.reverse para mantener el orden correcto. El resultado newCompressed representa Σ(r=startRow hasta currentEndRow) matrix[r][c] para cada columna c.

Sobre newCompressed, la función aplica findMaxSubarraySum que para lista no vacía invoca kadaneAlgorithm(tail, head, head). El algoritmo kadaneAlgorithm es tail-recursive sobre arr, manteniendo dos invariantes: maxEndingHere representa la suma máxima del subarray que termina en la posición actual, y maxSoFar representa la suma máxima encontrada globalmente hasta el momento. En cada iteración, actualiza maxEndingHere mediante la decisión max(head, maxEndingHere + head), que determina si iniciar un nuevo subarray o extender el actual. Simultáneamente actualiza maxSoFar = max(maxSoFar, maxEndingHere) cuando corresponde. Por inducción sobre |arr|, kadaneAlgorithm retorna correctamente max{Σ(i=j hasta k) arr[i] | 0 ≤ j ≤ k < n}.

El valor max1D obtenido representa max{Σ matrix[r][c] | startRow ≤ r ≤ currentEndRow, c₁ ≤ c ≤ c₂} para algún rango óptimo de columnas [c₁, c₂]. La función findMaxSumForEndRow compara max1D > best y actualiza best = max1D solo cuando encuentra una suma superior. Esta comparación mantiene el invariante que best contiene el máximo entre el valor previo y max1D. Luego continúa recursivamente con currentEndRow + 1 y newCompressed, lo que permite acumular incrementalmente las filas sin recalcular desde cero.

Cuando currentEndRow ≥ rows, findMaxSumForEndRow retorna updatedBest que satisface updatedBest = max{Σ submatrix[r,c] | r₁ = startRow, startRow ≤ r₂ < m, 0 ≤ c₁ ≤ c₂ < n}. Este valor representa el máximo de todas las submatrices que comienzan en la fila startRow.

La función findMaxSumRecursive actualiza best mediante la comparación implícita en findMaxSumForEndRow que ya incorporó max1D cuando era superior. Luego continúa con startRow + 1. Cuando startRow ≥ rows, retorna best que en este punto contiene max{Σ submatrix[r,c] | 0 ≤ r₁ ≤ r₂ < m, 0 ≤ c₁ ≤ c₂ < n}.

La correctitud se fundamenta en que la iteración sobre todos los valores de startRow ∈ [0, m-1] garantiza cobertura de todas las posibles filas iniciales, y para cada startRow la iteración sobre currentEndRow ∈ [startRow, m-1] garantiza cobertura de todas las filas finales válidas. Por tanto, se consideran todos los pares (r₁, r₂) donde 0 ≤ r₁ ≤ r₂ < m. Para cada par de filas, la compresión mediante addRowToCompressed calcula correctamente las sumas columnares, transformando el problema bidimensional en unidimensional. El algoritmo de Kadane encuentra el rango óptimo de columnas [c₁, c₂] para cada rango de filas, y las comparaciones acumulativas mediante best garantizan que se retiene el máximo global.

Esto prueba el paso recursivo porque getMatrixSize y getListSize calculan correctamente las dimensiones mediante inducción sobre listas, buildZeroList inicializa correctamente la lista de ceros, getRow accede correctamente a cada fila mediante recursión sobre la estructura de matrix, addRowToCompressed calcula correctamente la suma acumulada de filas por inducción sobre pares de listas, kadaneAlgorithm encuentra el subarray máximo por inducción sobre la longitud del array, la iteración tail-recursive sobre startRow y currentEndRow garantiza cobertura completa de todos los pares de filas, y la actualización de best mediante comparaciones mantiene el invariante de maximización global.

Con esto se termina la última parte de la prueba.

Por todo lo anterior se demuestra por inducción estructural que findMaxSubmatrixSum(matrix) encuentra correctamente la suma máxima de cualquier submatriz contigua. El algoritmo combina iteración sobre pares de filas con compresión incremental mediante suma acumulada y aplicación del algoritmo de Kadane para reducir el problema bidimensional a unidimensional, garantizando correctitud mediante invariantes preservados en cada nivel de recursión tail-recursive y cobertura completa del espacio de todas las submatrices posibles.
# Problema 3

# Demostración por Inducción Estructural de Polynomial Multiplication

**Proposición:** P(A, B) = "El algoritmo multiplyPolynomials(A, B) calcula correctamente el producto de los polinomios representados por las listas A y B"

Definimos P como la propiedad que establece que para cualesquiera listas de enteros A y B que representan polinomios mediante sus coeficientes, la función multiplyPolynomials retorna una lista que representa el polinomio producto A(x) · B(x). Un polinomio A = [a₀, a₁, ..., aₙ] representa A(x) = a₀ + a₁x + ... + aₙxⁿ, y el producto C = A · B satisface C(x) = Σᵢ Σⱼ aᵢbⱼxⁱ⁺ʲ.

## Paso Base

Para A = Nil, multiplyPolynomials aplica pattern matching y retorna Nil. Esto es correcto pues el polinomio nulo multiplicado por cualquier polinomio resulta en el polinomio nulo.

Para B = Nil con A ≠ Nil, el pattern matching interno retorna Nil. Esto es correcto por la conmutatividad de la multiplicación polinomial.

Para A = [a] y B = [b], ambas listas unitarias, karatsuba evalúa getLength(A, 0) = 1 ≤ 1, por tanto ejecuta multiplySimple(A, B). Esta función aplica pattern matching obteniendo A = a :: Nil y B = b :: Nil, retornando List(a * b) = [a·b]. Esto es correcto pues el producto de dos monomios de grado 0 es (a)(b) = a·b.

Para A = [a₀, a₁] y B = [b₀], karatsuba evalúa n = 2 > 1, pero al dividir B con n/2 = 1 obtiene (low2, high2) = ([b₀], Nil). Las llamadas recursivas incluyen karatsuba(high1, high2) donde high2 = Nil, reduciendo eventualmente a multiplySimple que maneja correctamente el caso con lista vacía retornando Nil cuando corresponde, o procesando la multiplicación término a término.

Por lo tanto se cumple el paso base ya que multiplySimple maneja correctamente los casos triviales de listas vacías o unitarias, estableciendo los fundamentos para la recursión.

Con esto terminamos la primera parte de la prueba.

## Paso Recursivo

Supongamos que P(A', B') se cumple para cualesquiera polinomios A', B' donde |A'| < |A| ∨ |B'| < |B|. Por hipótesis inductiva, karatsuba(A', B') retorna correctamente el producto A'(x) · B'(x).

Para A y B con n = getLength(A, 0) donde n > 1, karatsuba ejecuta divide(A, n/2, Nil, 0) que particiona A en (low1, high1) donde low1 contiene los primeros n/2 elementos y high1 contiene los restantes. La función divide es tail-recursive sobre A acumulando elementos en acc hasta que count = n/2, momento en el cual retorna (reverseList(acc, Nil), list) donde list es el resto de A. Por construcción, low1 representa los coeficientes de menor grado y high1 los de mayor grado, satisfaciendo A(x) = low1(x) + xⁿ/² · high1(x).

Análogamente, divide(B, n/2, Nil, 0) produce (low2, high2) donde B(x) = low2(x) + xⁿ/² · high2(x).

El producto A(x) · B(x) = (low1(x) + xⁿ/² · high1(x))(low2(x) + xⁿ/² · high2(x)) se expande como:

A(x) · B(x) = low1(x)·low2(x) + xⁿ/²(low1(x)·high2(x) + high1(x)·low2(x)) + xⁿ·high1(x)·high2(x)

El algoritmo de Karatsuba reduce las multiplicaciones necesarias mediante la identidad:

low1·high2 + high1·low2 = (low1 + high1)(low2 + high2) - low1·low2 - high1·high2

Definiendo z0 = karatsuba(low1, low2), z2 = karatsuba(high1, high2), y z1temp = karatsuba(addPolynomials(low1, high1, Nil), addPolynomials(low2, high2, Nil)), el algoritmo calcula estas tres multiplicaciones recursivas. Por hipótesis inductiva, cada llamada recursiva es correcta ya que |low1|, |high1| < |A| y |low2|, |high2| < |B|.

La función addPolynomials(p1, p2, Nil) es tail-recursive y calcula la suma de polinomios término a término. Para cada par de coeficientes (h1, h2) en las mismas posiciones, acumula h1 + h2 en acc. Cuando una lista se agota, continúa con los términos restantes de la otra lista. Por inducción sobre |p1| + |p2|, addPolynomials retorna correctamente [c₀, c₁, ...] donde cᵢ = aᵢ + bᵢ, representando (p1 + p2)(x).

La función combineResults ejecuta subtractPolynomials(z1temp, z0, Nil) para obtener temp1, luego subtractPolynomials(temp1, z2, Nil) para obtener z1. La función subtractPolynomials es tail-recursive análoga a addPolynomials, pero acumula h1 - h2. Por inducción sobre las listas, subtractPolynomials calcula correctamente la diferencia de polinomios. Por tanto, z1 = z1temp - z0 - z2 = (low1 + high1)(low2 + high2) - low1·low2 - high1·high2, que por la identidad de Karatsuba equivale a low1·high2 + high1·low2.

Finalmente, combineResults invoca addThreeShifted(z2, z1, z0, n, n/2) que debe computar z2·xⁿ + z1·xⁿ/² + z0. La función shiftPolynomial(poly, shift, Nil) es tail-recursive y construye zeros acumulando shift ceros. Cuando shift = 0, ejecuta appendLists(zeros, poly, Nil) que concatena las listas. Por inducción sobre shift, shiftPolynomial retorna correctamente [0, 0, ..., 0, p₀, p₁, ...] con shift ceros iniciales, representando poly(x)·xˢʰⁱᶠᵗ.

La función appendLists es tail-recursive y procesa primero todos los elementos de list1 acumulándolos en acc, luego procesa list2. Por inducción sobre |list1| + |list2|, appendLists retorna reverseList(acc, Nil) que contiene la concatenación correcta. La función reverseList es tail-recursive estándar y por inducción sobre |list| invierte correctamente la lista acumulada.

Por tanto, addThreeShifted calcula s1 = shiftPolynomial(z2, n, Nil), s2 = shiftPolynomials(z1, n/2, Nil), luego addPolynomials(s1, s2, Nil) para obtener temp, y finalmente addPolynomials(temp, z0, Nil). Esto produce s1 + s2 + z0 = z2·xⁿ + z1·xⁿ/² + z0, que es exactamente A(x) · B(x) según la expansión del producto.

Esto prueba el paso recursivo porque divide particiona correctamente los polinomios preservando su representación, las operaciones addPolynomials y subtractPolynomials calculan correctamente suma y resta de polinomios por inducción sobre sus longitudes, shiftPolynomial y appendLists implementan correctamente la multiplicación por potencias de x y concatenación, la hipótesis inductiva garantiza que las tres multiplicaciones recursivas z0, z1temp, z2 son correctas, y combineResults junto con addThreeShifted reconstruyen el producto final aplicando la identidad de Karatsuba y las operaciones de desplazamiento apropiadas.

Con esto se termina la última parte de la prueba.

Por todo lo anterior se demuestra por inducción estructural que multiplyPolynomials(A, B) calcula correctamente el producto de polinomios. El algoritmo implementa el método de Karatsuba dividiendo los polinomios recursivamente, reduciendo el número de multiplicaciones mediante la identidad algebraica, y reconstruyendo el resultado mediante operaciones de suma, resta y desplazamiento de coeficientes, garantizando correctitud por la hipótesis inductiva sobre subproblemas de menor tamaño y la correctitud de las operaciones auxiliares tail-recursive.