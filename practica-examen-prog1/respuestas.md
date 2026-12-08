---
titulo: Práctica de Examen - Ensayo para la Prueba 2
curso: INTI-LISBISOF 011SP — Programación I
profesor: [NOMBRE DEL PROFESOR]
fecha: Diciembre, 2026
indice: no
---
# Introducción
En este documento se responden las Partes I (Análisis) y II (Corrección de errores) de la práctica de examen de Programación I. Las preguntas cubren arreglos de objetos con contador de usados, matrices, herencia, polimorfismo, encapsulamiento y constructores. La Parte III se entrega aparte, como proyecto de NetBeans comprimido, con las clases Perro y Gato completas.

# Parte I: Análisis
## Pregunta 1
**a)** Imprime, en este orden:
@@2
@@3
**b)** La variable usados cuenta cuántas mascotas hay guardadas en este momento dentro del arreglo: subió a 3 al registrar las tres y bajó a 2 cuando se eliminó la primera. En cambio, Mascota.getTotal() devuelve el contador static, que cuenta cuántos objetos Mascota se han creado con new. Ese contador pertenece a la clase y no a un objeto; eliminar una mascota del arreglo no lo hace bajar, por eso sigue en 3.

**c)** En r[0] quedó **Michi**. El ciclo corrió los elementos una posición a la izquierda: r[0] tomó el valor de r[1] (Michi) y r[1] tomó el de r[2] (Rocky).

## Pregunta 2
**a)** m.length vale **3**, que es la cantidad de filas (sucursales).

**b)** m[0].length vale **4**, que es la cantidad de columnas de la fila 0 (días).

**c)** Encabezados de los dos ciclos:
@@for (int i = 0; i < m.length; i++) {          // filas
@@    for (int j = 0; j < m[i].length; j++) {   // columnas
@@        // m[i][j]
@@    }
@@}

## Pregunta 3
**a)** Imprime **2 nombres** (Michi y Rocky) antes de fallar.

**b)** Falla con **NullPointerException** en la **tercera vuelta** del ciclo, cuando i = 2. En r[2] hay null, y no se puede llamar getNombre() sobre null. El ciclo recorre r.length (5), que es la capacidad, y no la cantidad de datos.

**c)** Ciclo corregido, recorriendo solo hasta usados:
@@for (int i = 0; i < usados; i++) {
@@    System.out.println(r[i].getNombre());
@@}

## Pregunta 4
**a)** Imprime:
@@Firulais dice Guau
@@Michi dice Miau
@@Rocky dice Guau
**b)** Aunque el arreglo es de tipo Animal, cada posición guarda un objeto real distinto (un Perro o un Gato). Cuando toString() llama a sonido(), Java decide en tiempo de ejecución qué versión usar según el tipo real del objeto, no según el tipo de la variable. Por eso a un Perro le ejecuta el sonido() de Perro y a un Gato el de Gato.

**c)** Se llama **polimorfismo**, porque un mismo llamado (sonido()) se comporta distinto según el objeto. El mecanismo también se conoce como enlace dinámico.

## Pregunta 5
**a)** Se rompe el **encapsulamiento**, porque los atributos son public y cualquier clase puede modificarlos directamente, sin ningún control.

**b)** Línea que demuestra el problema:
@@p.precio = -5000;   // un precio negativo, y nadie lo impide
**c)** Los dos cambios son los siguientes:
1. Declarar los atributos como **private** (private String nombre; private double precio;).
2. Agregar **getters y setters**, con validación en el setter; por ejemplo, que setPrecio rechace valores negativos.

# Parte II: Corrección de errores
## Pregunta 6
**a)** Las líneas que están mal son las dos asignaciones del constructor:
@@nombre = nombre;
@@precio = precio;
**b)** El parámetro tiene el mismo nombre que el atributo, así que dentro del constructor "nombre" se refiere al parámetro. El programa se asigna el parámetro a sí mismo y nunca toca el atributo, que se queda con su valor por defecto: null para el String y 0.0 para el double. Por eso imprime "null cuesta 0.0".

**c)** Se usa this para referirse al atributo:
@@this.nombre = nombre;
@@this.precio = precio;

## Pregunta 7
**a)** La línea que está mal es la del promedio:
@@System.out.println(suma / (double) v[0].length);
**b)** La suma de la primera columna está bien (10 + 5 + 8 = 23), pero se divide entre v[0].length, que es la cantidad de **columnas** (4), cuando hay que dividir entre la cantidad de **filas** (3), que son los valores que se sumaron. El resultado es 23 / 4 = 5.75 en lugar de 23 / 3 = 7.67.

**c)** Línea corregida:
@@System.out.println(suma / (double) v.length);
**¿Por qué es más peligroso?** Porque no da ninguna señal de error: no lanza excepción y el resultado parece razonable, ya que 5.75 es un promedio creíble para esas ventas. En las preguntas 6 y 8 la salida es visiblemente rara (null, o un número por línea), pero aquí, si nadie supiera de antemano que el resultado correcto es 7.67, el dato equivocado se aceptaría como bueno y se usaría para tomar decisiones. Además, en una matriz cuadrada filas y columnas son iguales y el error no se notaría nunca.

## Pregunta 8
**a)** La línea que está mal es el salto de línea, que está dentro del ciclo de las columnas:
@@System.out.println();
**b)** Como el println() está dentro del for de j, el programa salta de línea después de cada número, y por eso salen los seis números uno debajo del otro.

**c)** La línea es la misma, pero se mueve fuera del ciclo interno, justo después de su llave de cierre, para que salte de línea al terminar cada fila:
@@for (int i = 0; i < m.length; i++) {
@@    for (int j = 0; j < m[0].length; j++) {
@@        System.out.print(m[i][j] + " ");
@@    }
@@    System.out.println();
@@}
