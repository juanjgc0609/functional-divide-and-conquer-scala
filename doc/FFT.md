# Multiplicación de polinomios con la transformada rápida de Fourier

`FFTPolynomialMultiplier` multiplica dos polinomios de coeficientes enteros en O(n log n). Karatsuba, en `PolynomialMultiplierSolver`, lo hace en O(n^1.585).

## Idea

1. Rellenar ambos polinomios con ceros hasta una potencia de 2, N, no menor que la longitud del producto.
2. Evaluarlos en las raíces N-ésimas de la unidad con la FFT.
3. Multiplicar punto a punto.
4. Volver a los coeficientes con la FFT inversa.

La FFT es la de Cooley-Tukey. Divide los valores en posiciones pares e impares, transforma cada mitad y las combina:

- X(k) = P(k) + w^k I(k)
- X(k + N/2) = P(k) - w^k I(k)

## Complejidad

La división produce dos subproblemas de tamaño N/2 y la combinación cuesta O(N):

T(N) = 2T(N/2) + O(N)

Por el teorema maestro, con a = 2, b = 2 y f(N) = Θ(N), T(N) = Θ(N log N). El producto usa cuatro transformadas directas y una inversa, un número constante, así que su costo total también es Θ(N log N).

## Precisión

La FFT trabaja con `Double`. Si se transformaran los coeficientes completos, los productos de números de 32 bits superarían los 53 bits exactos de `Double`. Por eso cada coeficiente se separa como `bajo + alto * 2^16`, con mitades de 16 bits. El producto de las mitades altas es múltiplo de 2^32 y desaparece en la aritmética de `Int`.

Las pruebas comprueban el resultado exacto con la mayor longitud admitida (2^17 coeficientes) y las mitades más grandes posibles. Para productos más largos el método lanza una excepción.

## Tiempos medidos

Mediana de cinco ejecuciones, dos polinomios de n coeficientes, JDK 21, 26 de diciembre de 2026:

| n | Karatsuba (ms) | FFT (ms) |
|---|---|---|
| 256 | 4,3 | 1,0 |
| 1024 | 13,6 | 4,8 |
| 4096 | 126,8 | 7,3 |
| 16384 | 1136,9 | 41,3 |

Para repetirlos: `sbt "runMain experiments.polynomialBenchmark"`.
