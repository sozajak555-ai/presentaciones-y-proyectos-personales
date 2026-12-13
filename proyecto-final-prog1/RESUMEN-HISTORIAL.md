# Proyecto Final Prog I · Mi parte: Ventana Historial (Parte 5)

**Mi parte:** la Pantalla 3, Historial. Los demás (Acceso, Registro, Tablero, Carta, Jugador) son de mis compañeros.
**Repositorio del grupo:** `OxygenFN/ProyectoPROGA` (privado, Java with Ant, paquete `proyectoproga`).
**Material que se usa (solo este):** PDF del Proyecto Final, Guía Java Semanas 8–11 y Presentación Semana 12.

---

## 1. Dónde estoy trabajando

- Proyecto de prueba en NetBeans: **HistorialFinal** (Java with Ant).
- Paquete: **`proyectoproga`**, con `Historial.java` (JFrame Form) y `Jugador.java` (copia, solo para que compile).
- El paquete `historialfinal` lo creó NetBeans solo: no se usa, pero no se borra (F6 depende de él).
- Para probar: abrir `Historial.java` y presionar **Shift+F6**.

## 2. Avance

| # | Paso | Estado |
|---|------|--------|
| 1 | Dibujar la ventana y renombrar: `lblTitulo`, `tblTabla`, `lblMejor`, `btnVolver` | ✅ |
| 2 | Atributos + `import javax.swing.table.DefaultTableModel;` (Ctrl+Shift+I) | ✅ |
| 3 | Constructor con datos (recibe `jugador` y `usados`, prepara la tabla, llama `cargarTabla()`) | ⚠️ Falta `initComponents();` como primera línea |
| 4 | Método `cargarTabla()` | 👉 **Aquí voy**: falta el `Object[] fila` y el `addRow` dentro del `for`, y borrar el `String[] columnas` repetido |
| 5 | "Si no hay jugadores" + "mejor porcentaje" | Pendiente |
| 6 | Botón Volver: `this.dispose();` | Pendiente |
| 7 | `main` de prueba con jugadores falsos | Pendiente |

## 3. Cómo debe quedar lo hecho hasta ahora

```java
private Jugador[] jugador;
private int usados;
private DefaultTableModel modelo;

public Historial() {
    initComponents();
}

public Historial(Jugador[] jugador, int usados) {
    initComponents();                 // PRIMERO y una sola vez
    this.jugador = jugador;
    this.usados = usados;
    String[] columnas = {"Usuario", "Jugadas", "Ganadas", "%"};
    modelo = new DefaultTableModel(columnas, 0);
    tblTabla.setModel(modelo);
    cargarTabla();
}

private void cargarTabla() {
    modelo.setRowCount(0);
    for (int i = 0; i < usados; i++) {
        Object[] fila = {jugador[i].getUsuario(), jugador[i].getPartidasJugadas(),
                         jugador[i].getPartidasGanadas(), jugador[i].calcularPorcentaje()};
        modelo.addRow(fila);
    }
}
```

## 4. De dónde sale cada parte (material)

| Parte | Fuente |
|---|---|
| Atributos arriba | PDF pág. 4 "Dónde viven los objetos" · Guía Sem 11 › #2 › Paso 4 |
| Arreglo y contador sin `new` ni `= 0` | Guía Sem 10 › #2 Biblioteca › Paso 1 (`private Libro[] libros; private int usados;`) · Guía Sem 11 › #4 › Paso 1 (`private String usuario;`) |
| El tamaño `[20]` va en el `new`, no en el tipo | Semana 12, pág. 3 "Cómo se declara" |
| Constructor que recibe datos + `initComponents()` primero | Guía Sem 11 › #4 › Paso 1 "La ventana que recibe datos" |
| Recibir por constructor | PDF pág. 5 "Cómo pasar de una ventana a otra" |
| Preparar tabla (`columnas`, `DefaultTableModel`, `setModel`) | Guía Sem 11 › #2 › Paso 5 |
| `cargarTabla()` (`setRowCount(0)`, `for` hasta `usados`, `Object[] fila`, `addRow`) | Guía Sem 11 › #2 › Paso 6 |
| "tantos datos como columnas y en el mismo orden" | Guía › Qué significa cada cosa › Semana 11 (`addRow`) |
| Si no hay jugadores: `if (usados == 0) { ...; return; }` | PDF pág. 8 Parte 5 · patrón de Guía Sem 11 › #2 › Paso 7 (`if (usados == menu.length)`) |
| Mejor porcentaje (for + if que compara) | PDF pág. 8 Parte 5 · Guía Sem 10 › #2 › Paso 3 `buscarPorTitulo` (la guía no trae "buscar el mayor" exacto) |
| `lblMejor.setText(... String.format("%.2f", ...))` | Guía Sem 10 › #5 Calculadora IMC · Semana 12 pág. 9 |
| `this.dispose();` en Volver | Guía Sem 11 › #4 › Paso 2 |
| `main` de prueba | Guía Sem 11 › #4 › Paso 3 · Guía Sem 10 › #2 › Paso 4 · PDF pág. 5 |
| Por qué Historial necesita la clase Jugador | Semana 12 pág. 11 "las ventanas sí necesitan a Plato" |
| Un método normal lleva `{ }`; solo los `abstract` terminan en `;` | Semana 12 pág. 13 |

## 5. Ideas clave para la defensa

- `Jugador` guarda los datos de **una** persona; el arreglo `Jugador[] jugador` guarda a **todos**; `usados` dice **cuántos** hay; el Historial **no guarda nada**, solo **muestra**.
- `jugador.length` es el tamaño (20); `usados` es cuántos están ocupados. El `for` va hasta `usados` porque los demás espacios son `null`.
- No hago `new Jugador[20]` porque el arreglo **ya existe en Acceso**; lo recibo y uso `this.jugador = jugador` para apuntar **al mismo** arreglo (como los libros que comparten el mismo Autor, Guía Sem 10 › #1).
- `modelo` sí se crea en mi ventana (en el constructor), porque es de mi tabla.
- `setRowCount(0)` evita filas repetidas. `initComponents()` va primero porque antes la tabla no existe.
- El `100.0` en `calcularPorcentaje()`: entre `int` se botan los decimales (200/6 = 33); con `100.0` da 33.33.

## 6. Pendiente con mis compañeros (no es mi código)

1. **Jugador.java**: cambiar `partidasGanadas * 100 / partidasJugadas` por `* 100.0` (si no, sale 33.0 en vez de 33.3).
2. **Registro.java**: después de registrar, llamar a `acceso.setUsados(usados);` (si no, nadie puede iniciar sesión).
3. **Tablero.java**: constructor `Tablero(Jugador jugadorActual, Jugador[] jugador, int usados)` que los guarde como atributos.
4. **Acceso.java** línea 129: `new Tablero(encontrado, jugador, usados);` en vez de `new Tablero();`.
5. **Tablero**, botón "Ver historial": `new Historial(jugador, usados).setVisible(true);` (sin `dispose()`).
6. Otros detalles de Acceso: renombrar `jButton1` → `btnRegistrar`; contraseña como Password Field; quitar `< >` del título; mensaje "Usuario o contraseña incorrectos".
7. Semana 12 pide separar paquetes `modelo` (Jugador, Carta) y `vista` (ventanas). Es decisión del grupo; NetBeans arregla los `import` solo al arrastrar con Refactor.
8. Sacar `nbproject/private/` del repositorio (agregarlo al `.gitignore`).

## 7. Al terminar

Subir al repositorio del grupo **solo** `Historial.java` y `Historial.form` a `src/proyectoproga` (no `Jugador.java`, ellos ya lo tienen).
