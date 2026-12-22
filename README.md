# Laboratorio: matrices de primitivos y de objetos

En este laboratorio resuelves dos problemas con arreglos de dos dimensiones (matrices). El primero es **las notas de un
curso**, con una matriz de primitivos (`double[][]`). El segundo es **una sala de cine**, con una matriz de objetos
(`Asiento[][]`). En la última parte buscas asientos libres juntos para un grupo.

## Objetivos

- Recorrer una matriz por filas y por columnas para sumar, promediar y buscar el mayor.
- Pasar una matriz a un método y devolver un vector nuevo, sin modificar la matriz.
- Crear una matriz de objetos, con cada objeto de cada casillero.
- Evitar los errores típicos: confundir filas con columnas, índice fuera de la matriz y casillero en `null`.

## Qué contiene el proyecto

```text
matrices-lab/
├── README.md     este enunciado
├── pom.xml       configuración de Maven
└── src/
    ├── main/java/programming/matriceslab/EstadisticasNotas.java  métodos sobre un double[][] (parte A)
    ├── main/java/programming/matriceslab/Asiento.java            un asiento de cine (ya está hecha)
    ├── main/java/programming/matriceslab/Sala.java               una sala con un Asiento[][] (partes B y C)
    ├── main/java/programming/matriceslab/MatricesApp.java        programa que usa todo (ya está hecho)
    └── test/java/programming/matriceslab/                        pruebas visibles
        ├── EstadisticasNotasTest.java
        └── SalaTest.java
```

Completas `EstadisticasNotas` y `Sala`: declaras el atributo privado de `Sala` y escribes el cuerpo del constructor y
de los métodos marcados con `// TODO`. Puedes agregar métodos privados auxiliares. `Asiento` y `MatricesApp` ya están
hechos. No cambies las pruebas, ni `Asiento`, ni `MatricesApp`, ni los nombres, los parámetros o el tipo de retorno de
los métodos: el docente califica con estas pruebas y con otras adicionales.

## Cómo trabajar

El laboratorio se hace en **dos talleres**: en el primero, la parte A; en el segundo, las partes B y C.

1. Abre el proyecto desde el `pom.xml` y ejecuta las pruebas con `mvn test`: al inicio fallan todas.
2. Puedes ejecutar un solo grupo de pruebas: `mvn test -Dtest=EstadisticasNotasTest` (parte A) o
   `mvn test -Dtest=SalaTest` (partes B y C). Mientras `Sala` no esté completa, sus pruebas siguen en rojo: es lo
   esperado.
3. Antes de programar, dibuja la matriz en papel y escribe el resultado que esperas.
4. Completa las partes en orden: A, B y C. Después de cada método, ejecuta las pruebas y mira cuál pasó a verde.
5. Al final, ejecuta `MatricesApp` (`mvn compile exec:java`) y compara con la salida del final de este enunciado.

### La matriz de notas, en papel

Cada **fila** es un estudiante y cada **columna**, una prueba: `notas[estudiante][prueba]`. Los promedios de los
márgenes no se guardan en la matriz: se calculan.

| | prueba 0 | prueba 1 | prueba 2 | prueba 3 | promedio del estudiante |
|---|---|---|---|---|---|
| **estudiante 0** | 8.0 | 7.0 | 9.0 | 6.0 | *7.5* |
| **estudiante 1** | 6.0 | 8.0 | 5.0 | 9.0 | *7.0* |
| **estudiante 2** | 10.0 | 8.0 | 9.0 | 9.0 | *9.0* |
| **promedio de la prueba** | *8.0* | *7.67* | *7.67* | *8.0* | |

En Java: `{{8.0, 7.0, 9.0, 6.0}, {6.0, 8.0, 5.0, 9.0}, {10.0, 8.0, 9.0, 9.0}}`.

### La sala, en papel

Una sala de 2 filas por 4 asientos, con el código de cada uno:

| fila ↓ · número → | 0 | 1 | 2 | 3 |
|---|---|---|---|---|
| **0** | F1-1 | F1-2 | F1-3 | F1-4 |
| **1** | F2-1 | F2-2 | F2-3 | F2-4 |

En el código Java, las filas y los números van **desde 0**. El código que ven las personas (`"F1-2"`) va **desde 1**.
Cada casillero guarda un **objeto** `Asiento`, no un número.

## Lo que no puedes usar

Este laboratorio es para aprender cómo se hace a mano. En `EstadisticasNotas` y en `Sala` **no uses**:

- `java.util` (`Arrays`, `ArrayList` ni ninguna otra colección);
- streams;
- `clone()` ni `System.arraycopy`;
- `try`, `catch` ni `throw`: los casos inválidos se resuelven con valores de retorno (siguiente sección).

Solo matrices, vectores, ciclos (`for`, `while`) y `if`.

## Casos inválidos: qué devuelve cada método

En la **parte A no hay casos inválidos**: la matriz nunca es `null`, tiene al menos una fila y una columna, todas las
filas miden lo mismo, y los índices `estudiante` y `prueba` que recibe un método siempre existen.

En `Sala`, las dos cantidades del constructor siempre son 1 o más. Ningún método debe lanzar
`ArrayIndexOutOfBoundsException` ni `NullPointerException`:

| Situación | Qué devuelve |
|---|---|
| `reservar` un asiento que ya está ocupado | `false` |
| `reservar` o `liberar` un asiento que no existe (índice negativo o fuera de la sala) | `false` |
| `liberar` un asiento que ya está libre | `false` |
| `contarLibres` de una fila que no existe | `0` |
| `buscarGrupo` sin ninguna fila con lugar | `-1` y no cambia nada |
| `buscarGrupo` con una cantidad menor que 1 | `-1` y no cambia nada |

## Parte A ★: estadísticas de las notas (`EstadisticasNotas`)

Solo métodos `public static` que reciben la matriz; la clase no tiene atributos y ningún método modifica la matriz.

| Método | Devuelve | Ejemplo con la matriz de arriba |
|---|---|---|
| `calcularPromedioEstudiante(notas, estudiante)` | el promedio de una fila | estudiante 1 → `7.0` |
| `calcularPromedioPrueba(notas, prueba)` | el promedio de una columna | prueba 1 → `7.666…` |
| `calcularPromediosPorEstudiante(notas)` | un vector **nuevo** con un promedio por fila (reutiliza `calcularPromedioEstudiante`) | `{7.5, 7.0, 9.0}` |
| `buscarMejorEstudiante(notas)` | el índice de la fila de mayor promedio; en un empate gana el primero | `2` |

## Parte B ★★: la sala de cine (`Sala`)

`Sala` tiene un atributo privado `Asiento[][] asientos`. Cada `Asiento` ya sabe `estaLibre()`, `reservar()`,
`liberar()` y `getCodigo()`.

| Método | Devuelve | Ejemplo con `new Sala(2, 4)` |
|---|---|---|
| `Sala(cantidadFilas, asientosPorFila)` | (constructor: crea la matriz y **cada** `Asiento`, con su código) | 8 asientos libres |
| `reservar(fila, numero)` | `true` si lo reservó; `false` si ya estaba ocupado o no existe | `reservar(0, 1)` → `true`; otra vez → `false` |
| `liberar(fila, numero)` | `true` si estaba ocupado y quedó libre; `false` si no | `liberar(0, 2)` → `false` |
| `contarLibres(fila)` | los asientos libres de una fila | `contarLibres(0)` → `3` |
| `contarLibresPorFila()` | un vector **nuevo** con los libres de cada fila (reutiliza `contarLibres`) | `{3, 4}` |
| `dibujar()` | un `String` (no lo muestra): una línea por fila, `L` libre y `X` ocupado | `"L X L L\nL L L L"` |

Los ejemplos van uno tras otro: desde `contarLibres`, el asiento de la fila 0, número 1, está ocupado. En `dibujar()`
va un espacio entre asientos y un salto de línea (`"\n"`) entre filas, **sin espacio ni salto al final**.

## Parte C ★★★: reto, buscar un grupo (`Sala`)

| Método | Devuelve | Ejemplo |
|---|---|---|
| `buscarGrupo(cantidad)` | busca la primera fila con `cantidad` asientos libres **juntos**, reserva el primer grupo de esa fila (el de más a la izquierda) y devuelve la fila; `-1` si no hay | `buscarGrupo(3)` → `1` |

```text
antes:    L X L L          después:    L X L L
          L L L L                      X X X L
```

La fila 0 tiene 3 libres, pero no juntos; por eso el grupo queda en la fila 1. Reserva **solo después** de encontrar el
grupo completo.

## Pistas

- **Filas y columnas:** `notas.length` es la cantidad de filas (estudiantes); `notas[fila].length`, la de columnas
  (pruebas).
- **Promedio de una prueba:** la columna queda fija y se mueve la fila. Se divide entre los **estudiantes**
  (`notas.length`), no entre las pruebas.
- **Acumuladores y contadores:** dales su valor inicial (0) **antes** del ciclo.
- **`NullPointerException` en `Sala`:** `new Asiento[filas][asientos]` solo crea los **casilleros**, todos en `null`.
  Falta crear cada `Asiento` con `new`, con dos ciclos.
- **`ArrayIndexOutOfBoundsException`:** antes de acceder a `asientos[fila][numero]`, comprueba que ese asiento existe.
  El último índice válido es `length - 1`. Un método privado que responda si existe te sirve en varios métodos.
- **`dibujar()`:** el separador va **entre** dos elementos; agrégalo antes de cada uno menos del primero.
- **`buscarGrupo`:** lleva un contador de libres seguidos; súbelo con cada libre y **vuélvelo a 0** con cada ocupado.
  En cada fila empieza de nuevo.
- Usa las constantes que ya están al inicio de `Sala` en lugar de escribir los valores sueltos.

## Salida esperada de `MatricesApp`

```text
Promedio del estudiante 1: 7.0
Promedio de la prueba 0: 8.0
Promedio de la prueba 1: 7.666666666666667
Promedios por estudiante: 7.5 7.0 9.0
Mejor estudiante: 2
reservar(0, 1): true
reservar(0, 1) otra vez: false
reservar(2, 0): false
contarLibres(0): 3
buscarGrupo(3): 1
La sala:
L X L L
X X X L
```

Mientras falten métodos, `MatricesApp` puede mostrar valores que no son o detenerse con `NullPointerException`: el
mensaje dice en qué línea hay un `null` que todavía no manejas.

## Entrega

Entrega el proyecto completo, sin la carpeta `target/`, según indique tu docente. Antes de entregar, comprueba que
el proyecto compila, que `mvn test` pasa y que no usaste ninguna de las herramientas prohibidas.
