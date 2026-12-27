# Análisis de Complejidad del Algoritmo Max XOR Pair

## Análisis de Funciones Auxiliares

Iniciamos caracterizando la complejidad de las funciones auxiliares que serán invocadas durante la ejecución principal.

La función listLengthAtLeast2 es tail-recursive sobre la estructura de list. En el peor caso recorre hasta 2 elementos antes de retornar true, o recorre toda la lista si contiene menos de 2 elementos. Por tanto, T_length(n) = O(min(n, 2)) = O(1) para cualquier lista de tamaño n, dado que el resultado se determina en tiempo constante acotado.

La función getBaseCasePair aplica pattern matching sobre list y retorna inmediatamente según el caso. Para Nil retorna (0, 0), para lista unitaria retorna (head, head), y para lista con al menos dos elementos retorna (head, tail.head). Todas estas operaciones son O(1), por tanto T_base(n) = O(1).

La función partition(list, bit, zeros, ones) es tail-recursive y procesa cada elemento de list exactamente una vez. Para cada elemento head, evalúa la condición (head & (1 << bit)) == 0 en tiempo O(1) y realiza la operación de cons (::) también en O(1). Por inducción sobre |list|, procesa n elementos con trabajo constante por elemento, resultando en T_partition(n) = O(n).

## Análisis de findOptimalPair

La función findOptimalPair(zeros, ones, bit) opera sobre dos listas disjuntas zeros y ones cuya unión tiene tamaño n. Para un valor fijo de bit, ejecuta partition(zeros, bit, Nil, Nil) con costo O(|zeros|) y partition(ones, bit, Nil, Nil) con costo O(|ones|). Dado que |zeros| + |ones| = n, el costo total de las particiones es O(n).

Luego evalúa condiciones sobre las particiones resultantes y realiza una llamada recursiva con bit - 1. La recursión tiene profundidad máxima bit + 1, ya que en cada nivel bit se decrementa en 1 hasta alcanzar bit < 0. Para un bit inicial k, la profundidad es k + 1 niveles.

En cada nivel de recursión, el trabajo realizado consiste en dos llamadas a partition sobre subconjuntos de la lista original. Las particiones en cada nivel procesan colectivamente todos los elementos presentes en zeros y ones en ese nivel. Sin embargo, la estructura del algoritmo mantiene zeros ∪ ones constante durante la recursión de findOptimalPair, por tanto en cada nivel se procesan exactamente n elementos.

La recurrencia para findOptimalPair con bit inicial k y tamaño n es:

T_optimal(n, k) = O(n) + T_optimal(n, k-1)

con condición base T_optimal(n, -1) = O(1).

Resolviendo esta recurrencia por sustitución:

T_optimal(n, k) = O(n) + O(n) + T_optimal(n, k-2)
= 2·O(n) + T_optimal(n, k-2)
= ...
= (k+1)·O(n) + O(1)
= O(k·n)

Para k = 30, tenemos T_optimal(n, 30) = O(30n) = O(n log C) donde C = 2³¹ es el rango de valores representables con 31 bits, ya que log₂(C) = 31.

## Análisis de solve

La función solve(list, bit) es tail-recursive sobre el parámetro bit. Para cada invocación con bit ≥ 0, ejecuta:

- listLengthAtLeast2(list) con costo O(1)
- partition(list, bit, Nil, Nil) con costo O(n)
- Pattern matching sobre el resultado de partition con costo O(1)

Según el resultado de la partición, solve toma una de cuatro acciones:

**Caso 1:** (Nil, Nil) ejecuta getBaseCasePair(list) con costo O(1), terminando la recursión.

**Caso 2:** (Nil, ones) ejecuta solve(ones, bit - 1) recursivamente. Aquí |ones| ≤ n y bit se decrementa.

**Caso 3:** (zeros, Nil) ejecuta solve(zeros, bit - 1) recursivamente. Aquí |zeros| ≤ n y bit se decrementa.

**Caso 4:** (zeros, ones) ejecuta findOptimalPair(zeros, ones, bit - 1). Aquí |zeros| + |ones| = n.

Para analizar la complejidad total, observamos que solve desciende a lo largo de los bits desde bit = 30 hasta encontrar una partición no trivial donde ambos zeros y ones son no vacíos. En cada nivel de bit donde la partición es trivial (Casos 2 o 3), ejecuta partition con costo O(n) y continúa recursivamente con bit - 1.

Sea b = log₂(C) el número de bits considerados. En el peor caso, solve ejecuta partition en cada nivel de bit hasta alcanzar el Caso 4. Una vez en el Caso 4, transfiere control a findOptimalPair que procesa los bits restantes. Por tanto, el número total de llamadas a partition está acotado por la profundidad de bits b.

Ahora bien, en cada llamada a partition se procesan todos los elementos de la lista actual. En los Casos 2 y 3, la lista puede reducirse, pero el análisis del peor caso considera que la reducción es mínima. En el Caso 4, findOptimalPair procesa la lista completa de tamaño n en cada nivel recursivo.

La recurrencia para solve en el peor caso es:

T_solve(n, b) = O(n) + max{T_solve(n', b-1), T_optimal(n, b-1)}

donde n' ≤ n. En el peor caso donde todas las llamadas procesan listas de tamaño Θ(n) hasta alcanzar findOptimalPair, y luego findOptimalPair procesa todos los bits restantes, el costo total es:

T_solve(n, b) = O(n·b) = O(n log C)

Esto se debe a que cada nivel de bit requiere procesar la lista mediante partition, y hay O(log C) niveles de bits.

## Aplicación del Teorema Maestro

Aunque la recursión no tiene la forma estándar del teorema maestro debido a que opera sobre dos parámetros (tamaño de lista y posición de bit), podemos interpretar la estructura algorítmica en términos de profundidad de recursión. La función solve desciende O(log C) niveles procesando O(n) elementos por nivel, resultando en complejidad O(n log C).

La recursión no subdivide el problema en subproblemas independientes de tamaño proporcional como en divide-and-conquer clásico. En cambio, procesa secuencialmente los bits mientras mantiene subconjuntos de la lista. El costo acumulado proviene de ejecutar partition O(log C) veces, cada una con costo O(n).

## Análisis de findMaxXORPair

La función findMaxXORPair(nums) invoca solve(nums, 30) y luego aplica una transformación pattern matching sobre el resultado, calculando x ^ y en tiempo O(1). Por tanto:

T_findMaxXORPair(n) = T_solve(n, log C) + O(1) = O(n log C) + O(1) = O(n log C)

# Análisis de Complejidad del Algoritmo Maximum Submatrix Sum

## Análisis de Funciones Auxiliares

Iniciamos caracterizando la complejidad de las funciones auxiliares que serán invocadas durante la ejecución principal.

La función getMatrixSize(matrix, acc) es tail-recursive y recorre todas las filas de matrix exactamente una vez, incrementando acc en cada paso. Por tanto, T_matrixSize(m) = O(m).

La función getListSize(list, acc) es tail-recursive y recorre todos los elementos de list exactamente una vez. Por tanto, T_listSize(n) = O(n).

La función buildZeroList(size, acc) es tail-recursive y construye una lista de size ceros mediante operaciones de cons en tiempo constante. Por tanto, T_buildZero(n) = O(n).

La función getRow(matrix, rowIndex) es tail-recursive y recorre matrix hasta encontrar la fila en posición rowIndex. En el peor caso recorre rowIndex + 1 filas, resultando en T_getRow(k) = O(k) donde k es el índice de la fila solicitada.

La función addRowToCompressed(row, compressed, acc) es tail-recursive y procesa cada par de elementos simultáneamente, realizando suma y cons en cada paso, finalizando con acc.reverse. Por tanto, T_addRow(n) = O(n).

La función findMaxSubarraySum(arr) implementa el algoritmo de Kadane mediante kadaneAlgorithm. Para lista vacía retorna 0 en O(1). Para lista no vacía, kadaneAlgorithm es tail-recursive y procesa cada elemento exactamente una vez. Por tanto, T_kadane(n) = O(n).

## Análisis de findMaxSumForEndRow

La función findMaxSumForEndRow(matrix, startRow, currentEndRow, cols, rows, compressed, best) es tail-recursive sobre currentEndRow, iterando desde startRow hasta rows - 1.

Para cada valor de currentEndRow, ejecuta:

1. getRow(matrix, currentEndRow) con costo O(currentEndRow)
2. addRowToCompressed(currentRow, compressed, Nil) con costo O(n)
3. findMaxSubarraySum(newCompressed) con costo O(n)

El costo por iteración para currentEndRow = k es O(k + n).

Para una invocación con startRow fijo, currentEndRow varía desde startRow hasta rows - 1. El costo total es:

T_forEndRow = Σ(k = startRow hasta rows-1) O(k + n)
= Σ(k = startRow hasta rows-1) O(k) + (rows - startRow) · O(n)
= O(Σ(k = startRow hasta rows-1) k) + O((rows - startRow) · n)

La suma de índices es:

Σ(k = startRow hasta rows-1) k = Σ(k = startRow hasta m-1) k = (m-1)m/2 - (startRow-1)startRow/2

En el peor caso donde startRow = 0:

Σ(k = 0 hasta m-1) k = (m-1)m/2 = O(m²)

Por tanto, T_forEndRow(m, n) = O(m²) + O(m·n) = O(m² + m·n).

## Análisis de findMaxSumRecursive

La función findMaxSumRecursive(matrix, startRow, cols, rows, best) es tail-recursive sobre startRow, iterando desde 0 hasta rows - 1.

Para cada valor de startRow, ejecuta:

1. buildZeroList(cols, Nil) con costo O(n)
2. findMaxSumForEndRow con costo O(m² + m·n)

Ahora bien, el costo de findMaxSumForEndRow no es constante para cada startRow. Cuando startRow = 0, el costo es O(m² + m·n). Cuando startRow = 1, el costo es menor pues currentEndRow va de 1 a m-1.

Para precisión, analizamos el costo acumulado de todas las llamadas a getRow durante toda la ejecución.

Cada par (startRow, currentEndRow) donde 0 ≤ startRow ≤ currentEndRow < m requiere una llamada a getRow(matrix, currentEndRow) con costo O(currentEndRow).

El número de pares es:

Σ(startRow = 0 hasta m-1) Σ(currentEndRow = startRow hasta m-1) 1 = Σ(startRow = 0 hasta m-1) (m - startRow) = m(m+1)/2 = O(m²)

El costo total de todas las llamadas a getRow es:

Σ(startRow = 0 hasta m-1) Σ(currentEndRow = startRow hasta m-1) O(currentEndRow)
= Σ(startRow = 0 hasta m-1) O(Σ(k = startRow hasta m-1) k)

Para cada startRow, la suma interna es:

Σ(k = startRow hasta m-1) k = (m-1 + startRow)(m - startRow)/2

Sumando sobre todos los startRow:

Σ(startRow = 0 hasta m-1) (m-1 + startRow)(m - startRow)/2

Esta es una suma de productos que resulta en O(m³).

Alternativamente, contamos cuántas veces se accede a cada fila rowIndex. La fila rowIndex se accede cuando currentEndRow = rowIndex, lo cual ocurre para todos los startRow ≤ rowIndex. Por tanto, la fila rowIndex se accede (rowIndex + 1) veces, cada una con costo O(rowIndex).

El costo total de getRow es:

Σ(rowIndex = 0 hasta m-1) (rowIndex + 1) · O(rowIndex) = Σ(i = 0 hasta m-1) O(i²) = O(m³)

Adicionalmente, las operaciones de addRowToCompressed y findMaxSubarraySum se ejecutan O(m²) veces (una por cada par de filas), cada una con costo O(n), contribuyendo O(m²·n).

Por tanto:

T_recursive(m, n) = O(m³) + O(m²·n) = O(m³ + m²·n)

## Análisis de findMaxSubmatrixSum

La función findMaxSubmatrixSum(matrix) ejecuta:

1. getMatrixSize(matrix, 0) con costo O(m)
2. getListSize(head, 0) con costo O(n)
3. findMaxSumRecursive con costo O(m³ + m²·n)

Por tanto:

T_findMax(m, n) = O(m) + O(n) + O(m³ + m²·n) = O(m³ + m²·n)

# Análisis de Complejidad del Algoritmo Polynomial Multiplication

## Análisis de Funciones Auxiliares

Iniciamos caracterizando la complejidad de las funciones auxiliares que serán invocadas durante la ejecución principal.

La función getLength(list, acc) es tail-recursive y recorre todos los elementos de list exactamente una vez, incrementando acc en cada paso. Por inducción sobre |list|, procesa n elementos con trabajo constante O(1) por elemento, resultando en T_length(n) = O(n).

La función reverseList(list, acc) es tail-recursive y procesa cada elemento de list exactamente una vez mediante operaciones de cons en tiempo constante. Por tanto, T_reverse(n) = O(n).

La función divide(list, n, acc, count) es tail-recursive y recorre list hasta acumular n elementos en acc, momento en el cual retorna (reverseList(acc, Nil), list). El recorrido procesa n elementos y la inversión toma O(n), resultando en T_divide(n) = O(n).

La función addPolynomials(p1, p2, acc) es tail-recursive y procesa cada elemento de p1 y p2 exactamente una vez. En cada paso realiza operaciones constantes de suma y cons. Al finalizar, invoca reverseList sobre el acumulador. Si |p1| = m y |p2| = k, el costo es O(m + k) para el procesamiento más O(max(m, k)) para la inversión, resultando en T_add(m, k) = O(m + k).

La función subtractPolynomials(p1, p2, acc) tiene estructura idéntica a addPolynomials, realizando resta en lugar de suma. Por tanto, T_subtract(m, k) = O(m + k).

La función shiftPolynomial(poly, shift, zeros) es tail-recursive sobre shift. En cada iteración acumula un 0 en zeros hasta que shift = 0, momento en el cual invoca appendLists(zeros, poly, Nil). El costo de acumular shift ceros es O(shift), y appendLists procesa |zeros| + |poly| = shift + n elementos más la inversión final, resultando en T_shift(n, s) = O(s + n).

La función appendLists(list1, list2, acc) es tail-recursive y procesa todos los elementos de list1 y list2 exactamente una vez, finalizando con reverseList. Por tanto, T_append(m, k) = O(m + k).

La función multiplySimple(A, B) aplica pattern matching y retorna inmediatamente con costo T_simple = O(1).

## Análisis de combineResults y addThreeShifted

La función combineResults(z0, z2, z1temp, n) ejecuta dos llamadas a subtractPolynomials y una llamada a addThreeShifted. Si los polinomios z0, z2, z1temp tienen tamaños O(n), las restas toman O(n) cada una. Luego addThreeShifted realiza dos desplazamientos y tres sumas.

La función addThreeShifted(p1, p2, p3, shift1, shift2) ejecuta shiftPolynomial(p1, shift1, Nil) con costo O(shift1 + |p1|), luego shiftPolynomial(p2, shift2, Nil) con costo O(shift2 + |p2|), y finalmente dos llamadas a addPolynomials. Dado que shift1 = n y shift2 = n/2, y los polinomios tienen tamaño O(n), el costo total de addThreeShifted es O(n + n/2 + n) = O(n).

Por tanto, T_combine(n) = O(n) + O(n) + O(n) = O(n).

## Análisis de karatsuba

La función karatsuba(A, B) implementa el algoritmo de Karatsuba para multiplicación de polinomios. Para polinomios de tamaño n, el caso base ocurre cuando n ≤ 1, ejecutando multiplySimple con costo O(1).

Para n > 1, karatsuba ejecuta:

1. getLength(A, 0) con costo O(n)
2. divide(A, n/2, Nil, 0) con costo O(n)
3. divide(B, n/2, Nil, 0) con costo O(n)
4. Tres llamadas recursivas a karatsuba:
    - karatsuba(low1, low2) con listas de tamaño n/2
    - karatsuba(high1, high2) con listas de tamaño n/2
    - karatsuba(addPolynomials(low1, high1, Nil), addPolynomials(low2, high2, Nil)) con listas de tamaño n/2
5. combineResults con costo O(n)

Las operaciones addPolynomials antes de la tercera llamada recursiva toman O(n/2) + O(n/2) = O(n).

Por tanto, la recurrencia para karatsuba es:

T(n) = 3T(n/2) + O(n) + O(n) + O(n) = 3T(n/2) + O(n)

con condición base T(1) = O(1).

## Aplicación del Teorema Maestro

La recurrencia T(n) = 3T(n/2) + O(n) tiene la forma del Teorema Maestro:

T(n) = aT(n/b) + f(n)

donde a = 3, b = 2, y f(n) = O(n).

Calculamos n^(log_b a) = n^(log_2 3) ≈ n^1.585.

Comparamos f(n) = O(n) con n^(log_2 3):

- f(n) = O(n) = O(n^1)
- n^(log_2 3) ≈ n^1.585

Dado que f(n) = O(n^c) donde c = 1 < log_2 3 ≈ 1.585, estamos en el Caso 1 del Teorema Maestro.

El Caso 1 establece que si f(n) = O(n^c) donde c < log_b a, entonces:

T(n) = Θ(n^(log_b a))

Por tanto:

T(n) = Θ(n^(log_2 3)) ≈ Θ(n^1.585)

Esto es asintóticamente mejor que la multiplicación naive de polinomios que requiere O(n²).

## Análisis de multiplyPolynomials

La función multiplyPolynomials(A, B) aplica pattern matching sobre A y B. Si alguna es Nil, retorna Nil en O(1). Si ambas son no vacías, invoca karatsuba(A, B).

Por tanto:

T_multiply(n) = T_karatsuba(n) = Θ(n^(log_2 3))
