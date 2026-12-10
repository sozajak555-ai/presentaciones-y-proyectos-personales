---
titulo: Trabajo de Investigación - Sistemas Numéricos y Representación de Datos
curso: BTI01 — Introducción a las Tecnologías Digitales
profesor: Ing. Jonnathan Mesén Arguedas, Lic.
fecha: Diciembre, 2026
---
# Introducción
Toda la información que procesa una computadora, como textos, imágenes, sonidos o instrucciones de un programa, termina representada como números. Una computadora no "entiende" letras ni colores: trabaja con señales eléctricas que solo pueden estar en dos estados. Por eso es necesario conocer los sistemas numéricos que se usan en computación y la forma en que se pasa de uno a otro (Floyd, 2015).

En este trabajo se explica el sistema binario y sus cuatro operaciones básicas, las conversiones entre binario, octal, decimal y hexadecimal, y el complemento a la base, que es la técnica que usan los procesadores para representar números negativos y restar. Después se describen los sistemas octal y hexadecimal con ejemplos de suma y resta, y se cierra con los códigos ASCII y EBCDIC, que definen qué número le corresponde a cada carácter. Cada tema incluye al menos un ejemplo desarrollado paso a paso.

# Parte I: Sistema binario y conversiones

## ¿Qué es el sistema binario y por qué se usa en computación?
El sistema binario es un sistema de numeración posicional en base 2. Solo usa dos dígitos, el 0 y el 1, llamados *bits* (de *binary digit*). Igual que en el sistema decimal, el valor de cada dígito depende de su posición, pero aquí cada posición vale una potencia de 2: 1, 2, 4, 8, 16, 32, y así sucesivamente, de derecha a izquierda (Mano & Ciletti, 2013).

Se usa en computación porque los circuitos electrónicos trabajan de forma natural con dos estados: hay voltaje o no lo hay, un transistor conduce o no conduce. Distinguir solo dos niveles es mucho más confiable y barato que distinguir diez, y además el ruido eléctrico difícilmente convierte un 0 en un 1. Por eso toda la memoria, los registros y las operaciones del procesador se construyen sobre bits, que se agrupan en bytes de 8 bits (Tanenbaum & Austin, 2013).

Tabla: Valor posicional de los dígitos en el número binario 101101
| Posición | 5 | 4 | 3 | 2 | 1 | 0 |
|---|---|---|---|---|---|---|
| Potencia de 2 | 2⁵ = 32 | 2⁴ = 16 | 2³ = 8 | 2² = 4 | 2¹ = 2 | 2⁰ = 1 |
| Dígito | 1 | 0 | 1 | 1 | 0 | 1 |
| Aporte | 32 | 0 | 8 | 4 | 0 | 1 |

Nota. Elaboración propia. La suma de los aportes da 45, así que 101101₂ = 45₁₀.

## Operaciones binarias
Las operaciones en binario siguen la misma lógica que en decimal, solo que "se llega" al siguiente orden mucho más rápido: en decimal se lleva 1 al pasar de 9, y en binario se lleva 1 al pasar de 1 (Floyd, 2015).

### Suma
Se suma columna por columna de derecha a izquierda con cuatro reglas: 0 + 0 = 0; 0 + 1 = 1; 1 + 1 = 10 (se escribe 0 y se lleva 1); 1 + 1 + 1 = 11 (se escribe 1 y se lleva 1).

**Ejemplo:** 1011₂ (11) + 0110₂ (6).

Tabla: Suma binaria 1011 + 0110
| | Bit 4 | Bit 3 | Bit 2 | Bit 1 | Bit 0 |
|---|---|---|---|---|---|
| Acarreo | 1 | 1 | 1 | | |
| Primer número | | 1 | 0 | 1 | 1 |
| Segundo número | | 0 | 1 | 1 | 0 |
| Resultado | 1 | 0 | 0 | 0 | 1 |

Nota. Elaboración propia. Resultado: 10001₂ = 17₁₀, que coincide con 11 + 6.

### Resta
Se resta columna por columna con estas reglas: 0 − 0 = 0; 1 − 0 = 1; 1 − 1 = 0; 0 − 1 = 1 pidiendo prestado 1 a la columna de la izquierda (ese préstamo vale 2 en la columna actual).

**Ejemplo:** 1101₂ (13) − 0110₂ (6). En el bit 1 se hace 0 − 1, así que se pide prestado al bit 2, que queda en 0; en el bit 2 se hace 0 − 1 y se pide prestado al bit 3, que queda en 0; en el bit 3 queda 0 − 0 = 0.

Tabla: Resta binaria 1101 − 0110
| | Bit 3 | Bit 2 | Bit 1 | Bit 0 |
|---|---|---|---|---|
| Minuendo | 1 | 1 | 0 | 1 |
| Sustraendo | 0 | 1 | 1 | 0 |
| Préstamo | 1 | 1 | | |
| Resultado | 0 | 1 | 1 | 1 |

Nota. Elaboración propia. Resultado: 0111₂ = 7₁₀, que coincide con 13 − 6.

### Multiplicación
Es la más sencilla, porque solo se multiplica por 0 (da 0) o por 1 (da el mismo número). Se hace igual que a mano en decimal: un producto parcial por cada bit del multiplicador, corriendo cada uno una posición a la izquierda, y al final se suman.

**Ejemplo:** 101₂ (5) × 11₂ (3).
- Primer bit del multiplicador (1): 101
- Segundo bit del multiplicador (1), corrido una posición: 1010
- Suma de los productos parciales: 101 + 1010 = 1111₂ = 15₁₀

### División
Funciona como la división larga en decimal: se toman bits del dividendo de izquierda a derecha hasta que el grupo sea mayor o igual que el divisor; entonces se escribe 1 en el cociente y se resta. Si el grupo es menor, se escribe 0 y se baja el siguiente bit.

**Ejemplo:** 1100₂ (12) ÷ 11₂ (3).
- **Paso 1:** Se toma 11 (los dos primeros bits): 11 ≥ 11, cociente 1, resto 0.
- **Paso 2:** Se baja el siguiente bit, 0: 0 < 11, cociente 0.
- **Paso 3:** Se baja el último bit, 0: 00 < 11, cociente 0.
- **Paso 4:** Cociente: 100₂ = 4₁₀; residuo: 0. Coincide con 12 ÷ 3 = 4.

## Conversiones entre sistemas
Las conversiones permiten pasar un mismo valor de una base a otra. Entre binario, octal y hexadecimal son muy rápidas, porque 8 = 2³ y 16 = 2⁴: cada dígito octal equivale exactamente a 3 bits y cada dígito hexadecimal a 4 bits (Mano & Ciletti, 2013).

### De binario a octal y de octal a binario
**Binario a octal:** se separa el número en grupos de 3 bits, empezando por la derecha (si falta, se completa con ceros a la izquierda), y cada grupo se cambia por su dígito octal.

Ejemplo: 110101₂ → 110 | 101 → 6 | 5 → **65₈**.

**Octal a binario:** cada dígito octal se reemplaza por sus 3 bits.

Ejemplo: 47₈ → 4 = 100, 7 = 111 → **100111₂** (en decimal, 39).

### De binario a decimal y de decimal a binario
**Binario a decimal:** se multiplica cada bit por la potencia de 2 de su posición y se suman los resultados.

Ejemplo: 101101₂ = 1·32 + 0·16 + 1·8 + 1·4 + 0·2 + 1·1 = **45₁₀**.

**Decimal a binario:** se divide el número entre 2 repetidas veces y se anotan los residuos. El resultado se lee de abajo hacia arriba, desde el último residuo hasta el primero.

Tabla: Conversión de 25 decimal a binario por divisiones sucesivas
| División | Cociente | Residuo |
|---|---|---|
| 25 ÷ 2 | 12 | 1 |
| 12 ÷ 2 | 6 | 0 |
| 6 ÷ 2 | 3 | 0 |
| 3 ÷ 2 | 1 | 1 |
| 1 ÷ 2 | 0 | 1 |

Nota. Elaboración propia. Leyendo los residuos de abajo hacia arriba: 25₁₀ = 11001₂.

### De binario a hexadecimal y de hexadecimal a binario
El sistema hexadecimal usa los dígitos 0–9 y las letras A–F, donde A = 10, B = 11, C = 12, D = 13, E = 14 y F = 15.

**Binario a hexadecimal:** se separa en grupos de 4 bits desde la derecha y cada grupo se cambia por su dígito hexadecimal.

Ejemplo: 11010110₂ → 1101 | 0110 → D | 6 → **D6₁₆** (en decimal, 214).

**Hexadecimal a binario:** cada dígito se reemplaza por sus 4 bits.

Ejemplo: 3F₁₆ → 3 = 0011, F = 1111 → 00111111₂ = **111111₂** (en decimal, 63).

Tabla: Equivalencias entre decimal, binario, octal y hexadecimal (0 a 15)
| Decimal | Binario | Octal | Hexadecimal |
|---|---|---|---|
| 0 | 0000 | 0 | 0 |
| 1 | 0001 | 1 | 1 |
| 2 | 0010 | 2 | 2 |
| 3 | 0011 | 3 | 3 |
| 4 | 0100 | 4 | 4 |
| 5 | 0101 | 5 | 5 |
| 6 | 0110 | 6 | 6 |
| 7 | 0111 | 7 | 7 |
| 8 | 1000 | 10 | 8 |
| 9 | 1001 | 11 | 9 |
| 10 | 1010 | 12 | A |
| 11 | 1011 | 13 | B |
| 12 | 1100 | 14 | C |
| 13 | 1101 | 15 | D |
| 14 | 1110 | 16 | E |
| 15 | 1111 | 17 | F |

Nota. Elaboración propia con base en Floyd (2015).

### Complemento a la base en binario
El complemento a la base de un número N de n dígitos en base r se define como rⁿ − N. En binario (r = 2) se llama **complemento a 2**. También existe el complemento a la base menos uno, que en binario es el **complemento a 1** y consiste simplemente en invertir todos los bits (Mano & Ciletti, 2013).

En la práctica, el complemento a 2 de un número binario se obtiene en dos pasos: se invierten todos los bits (complemento a 1) y luego se le suma 1.

**¿Para qué se usa?** Para dos cosas muy relacionadas:
- **Representar números negativos.** Casi todas las computadoras actuales guardan los enteros con signo en complemento a 2: si el bit de la izquierda es 1, el número es negativo (Patterson & Hennessy, 2014).
- **Restar sumando.** Restar B es lo mismo que sumar el complemento a 2 de B. Así el procesador no necesita un circuito aparte para restar: usa el mismo sumador.

**Ejemplo con 8 bits:** calcular 13 − 6.
- **Paso 1:** Se escribe 6 en binario: 00000110.
- **Paso 2:** Se invierten los bits (complemento a 1): 11111001.
- **Paso 3:** Se suma 1 (complemento a 2): 11111010. Esto representa −6. Se comprueba con la fórmula: 2⁸ − 6 = 250, y 250₁₀ = 11111010₂.
- **Paso 4:** Se suma 13 (00001101) + 11111010 = 1 00000111.
- **Paso 5:** Se descarta el acarreo que sobra a la izquierda (el noveno bit) y queda 00000111₂ = **7₁₀**, que es el resultado correcto de 13 − 6.

# Parte II: Sistema octal, hexadecimal y representación de datos

## Sistema octal
El sistema octal es un sistema posicional en base 8 que usa los dígitos del 0 al 7. Cada posición vale una potencia de 8 (1, 8, 64, 512…). Su utilidad está en que cada dígito octal equivale a exactamente 3 bits, por lo que sirve como una forma corta de escribir números binarios. Se usó mucho en computadoras antiguas y todavía aparece, por ejemplo, en los permisos de archivos de Linux y Unix, como en el comando chmod 755 (Tanenbaum & Austin, 2013).

### Ejemplo de suma octal
57₈ + 26₈:
- **Paso 1:** Columna de las unidades: 7 + 6 = 13 en decimal. Como 13 = 1·8 + 5, se escribe 5 y se lleva 1.
- **Paso 2:** Columna de los ochos: 5 + 2 + 1 (acarreo) = 8 en decimal. Como 8 = 1·8 + 0, se escribe 0 y se lleva 1.
- **Paso 3:** El acarreo final pasa a la siguiente columna: 1.
- **Paso 4:** Resultado: **105₈**. Comprobación en decimal: 57₈ = 47 y 26₈ = 22; 47 + 22 = 69, y 105₈ = 64 + 0 + 5 = 69.

### Ejemplo de resta octal
63₈ − 25₈:
- **Paso 1:** Columna de las unidades: 3 − 5 no se puede, así que se pide prestado a la izquierda. El préstamo vale 8, de modo que 3 + 8 = 11 y 11 − 5 = 6.
- **Paso 2:** Columna de los ochos: el 6 quedó en 5 por el préstamo; 5 − 2 = 3.
- **Paso 3:** Resultado: **36₈**. Comprobación en decimal: 63₈ = 51 y 25₈ = 21; 51 − 21 = 30, y 36₈ = 24 + 6 = 30.

## Sistema hexadecimal
El sistema hexadecimal es un sistema posicional en base 16. Usa 16 símbolos: los dígitos del 0 al 9 y las letras de la A a la F, que valen de 10 a 15. Cada dígito hexadecimal equivale a 4 bits, así que un byte completo se escribe con solo dos dígitos (por ejemplo, 11111111₂ = FF₁₆). Por eso es el sistema que más se usa hoy para mostrar datos binarios de forma legible: direcciones de memoria, colores en páginas web (#FF0000 es rojo), direcciones MAC y códigos de caracteres (Floyd, 2015).

### Ejemplo de suma hexadecimal
1B₁₆ + 9C₁₆:
- **Paso 1:** Columna de las unidades: B + C = 11 + 12 = 23 en decimal. Como 23 = 1·16 + 7, se escribe 7 y se lleva 1.
- **Paso 2:** Columna de los dieciséis: 1 + 9 + 1 (acarreo) = 11 en decimal, que en hexadecimal es B.
- **Paso 3:** Resultado: **B7₁₆**. Comprobación en decimal: 1B₁₆ = 27 y 9C₁₆ = 156; 27 + 156 = 183, y B7₁₆ = 11·16 + 7 = 183.

### Ejemplo de resta hexadecimal
A4₁₆ − 3C₁₆:
- **Paso 1:** Columna de las unidades: 4 − C (12) no se puede, así que se pide prestado. El préstamo vale 16: 4 + 16 = 20 y 20 − 12 = 8.
- **Paso 2:** Columna de los dieciséis: la A (10) quedó en 9 por el préstamo; 9 − 3 = 6.
- **Paso 3:** Resultado: **68₁₆**. Comprobación en decimal: A4₁₆ = 164 y 3C₁₆ = 60; 164 − 60 = 104, y 68₁₆ = 6·16 + 8 = 104.

## Códigos ASCII y EBCDIC
Para guardar texto, la computadora necesita un acuerdo que diga qué número corresponde a cada letra, dígito o símbolo. Ese acuerdo se llama código de caracteres. Los dos códigos clásicos son ASCII y EBCDIC (Mackenzie, 1980).

### Definición de cada código
**ASCII** (*American Standard Code for Information Interchange*) es un código de 7 bits publicado en 1963 por la American Standards Association. Define 128 caracteres: letras mayúsculas y minúsculas, dígitos, signos de puntuación y caracteres de control como el salto de línea. Se adoptó como el formato estándar para intercambiar texto entre redes (Cerf, 1969) y es la base de los códigos actuales: los primeros 128 caracteres de Unicode y UTF-8 son exactamente los de ASCII.

**EBCDIC** (*Extended Binary Coded Decimal Interchange Code*) es un código de 8 bits creado por IBM a mediados de los años sesenta para su familia de computadoras System/360. Tiene 256 posiciones y proviene de los códigos de las tarjetas perforadas, por eso sus letras no son consecutivas (entre la I y la J, por ejemplo, hay un salto). Hoy se sigue usando en los *mainframes* de IBM (Mackenzie, 1980).

Tabla: Comparación general entre ASCII y EBCDIC
| Característica | ASCII | EBCDIC |
|---|---|---|
| Creador | American Standards Association (hoy ANSI) | IBM |
| Año | 1963 | 1964, con el System/360 |
| Bits por carácter | 7 (128 caracteres) | 8 (256 posiciones) |
| Letras | Consecutivas (A–Z seguidas) | En bloques, con saltos |
| Uso actual | Base de Unicode y UTF-8; casi todos los equipos | *Mainframes* IBM |

Nota. Elaboración propia con base en Mackenzie (1980) y Cerf (1969).

### Tabla de caracteres en ASCII y EBCDIC
La siguiente tabla muestra el mismo carácter con su código en cada sistema. Se ve que un mismo byte significa cosas distintas según el código: por ejemplo, 41₁₆ es la letra "A" en ASCII, pero en EBCDIC es un espacio en blanco.

Tabla: Representación de caracteres en ASCII y EBCDIC
| Carácter | ASCII (decimal) | ASCII (hex) | ASCII (binario) | EBCDIC (hex) | EBCDIC (binario) |
|---|---|---|---|---|---|
| A | 65 | 41 | 0100 0001 | C1 | 1100 0001 |
| Z | 90 | 5A | 0101 1010 | E9 | 1110 1001 |
| a | 97 | 61 | 0110 0001 | 81 | 1000 0001 |
| 0 | 48 | 30 | 0011 0000 | F0 | 1111 0000 |
| 9 | 57 | 39 | 0011 1001 | F9 | 1111 1001 |
| Espacio | 32 | 20 | 0010 0000 | 40 | 0100 0000 |
| . (punto) | 46 | 2E | 0010 1110 | 4B | 0100 1011 |

Nota. Elaboración propia con base en Mackenzie (1980). El binario de ASCII se muestra en 8 bits con un 0 a la izquierda.

### Importancia de representar correctamente los datos
Representar bien los datos es lo que permite que la información signifique lo mismo para todos los equipos y programas que la usan. Si un sistema guarda un texto en EBCDIC y otro lo lee como si fuera ASCII, el resultado es una serie de símbolos sin sentido, aunque los bits sean exactamente los mismos. Lo mismo pasa con los números: el byte 11111010 vale 250 si se interpreta sin signo, pero −6 si se interpreta en complemento a 2 (Patterson & Hennessy, 2014).

Una representación correcta es importante por varias razones:
- **Compatibilidad:** los estándares permiten que equipos de distintos fabricantes intercambien archivos y se comuniquen por una red (Cerf, 1969).
- **Exactitud en los cálculos:** usar el tamaño y el formato adecuados evita desbordamientos (*overflow*) y errores de signo en las operaciones.
- **Integridad de la información:** un dato mal interpretado puede producir nombres con caracteres extraños, montos equivocados o archivos dañados.
- **Eficiencia:** elegir bien la representación ahorra memoria y espacio de almacenamiento.

# Conclusión
Con esta investigación quedó claro que el sistema binario no es una elección arbitraria, sino la consecuencia directa de cómo funcionan los circuitos electrónicos: dos estados se distinguen con facilidad y con pocos errores. A partir de ahí, las operaciones binarias resultan sencillas porque siguen las mismas reglas que en decimal, y el complemento a 2 muestra por qué el procesador puede restar usando solamente un sumador.

También se comprobó que los sistemas octal y hexadecimal son, en el fondo, formas abreviadas de escribir binario, ya que cada dígito equivale a 3 o a 4 bits. Esto hace que las conversiones entre ellos sean casi inmediatas y explica por qué el hexadecimal aparece en tantos lugares de la informática actual. Por último, la comparación entre ASCII y EBCDIC dejó ver que un mismo conjunto de bits puede significar cosas distintas según el código que se use, y que los estándares de representación son los que hacen posible que los sistemas digitales se entiendan entre sí.

# Referencias
Cerf, V. (1969). *ASCII format for network interchange* (RFC 20). Internet Engineering Task Force. https://doi.org/10.17487/RFC0020
Floyd, T. L. (2015). *Digital fundamentals* (11th ed.). Pearson.
Mackenzie, C. E. (1980). *Coded character sets: History and development*. Addison-Wesley.
Mano, M. M., & Ciletti, M. D. (2013). *Digital design* (5th ed.). Pearson.
Patterson, D. A., & Hennessy, J. L. (2014). *Computer organization and design: The hardware/software interface* (5th ed.). Morgan Kaufmann.
Tanenbaum, A. S., & Austin, T. (2013). *Structured computer organization* (6th ed.). Pearson.
