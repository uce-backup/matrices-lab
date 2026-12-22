package programming.matriceslab;

/**
 * Parte A. Estadísticas de una matriz de notas (double[][]), con métodos static y ciclos escritos a mano.
 * notas[estudiante][prueba]: cada fila es un estudiante y cada columna, una prueba.
 * La matriz nunca es null, tiene al menos una fila y una columna, y todas las filas miden lo mismo.
 * Ningún método modifica la matriz.
 * No uses java.util, streams, clone(), System.arraycopy, try, catch ni throw.
 */
public class EstadisticasNotas {

    /** A1. Promedio de las notas de un estudiante (una fila). */
    public static double calcularPromedioEstudiante(double[][] notas, int estudiante) {
        return 0; // TODO
    }

    /** A2. Promedio de las notas de una prueba (una columna). */
    public static double calcularPromedioPrueba(double[][] notas, int prueba) {
        return 0; // TODO
    }

    /** A3. Un vector nuevo con el promedio de cada estudiante. Reutiliza calcularPromedioEstudiante. */
    public static double[] calcularPromediosPorEstudiante(double[][] notas) {
        return null; // TODO
    }

    /** A4. La fila del estudiante de mayor promedio; en un empate gana el primero. */
    public static int buscarMejorEstudiante(double[][] notas) {
        return 0; // TODO
    }
}
