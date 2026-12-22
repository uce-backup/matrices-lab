package programming.matriceslab;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas visibles de la parte A. No las modifiques: el docente califica con estas y con otras
 * pruebas adicionales.
 */
class EstadisticasNotasTest {

    private static final double DELTA = 1e-9;

    private final double[][] notas = {{8.0, 7.0, 9.0, 6.0}, {6.0, 8.0, 5.0, 9.0}, {10.0, 8.0, 9.0, 9.0}};

    @Test
    @DisplayName("A1. El promedio del estudiante 1 es 7.0 y el del estudiante 0 es 7.5")
    void calcularPromedioEstudiante() {
        assertEquals(7.0, EstadisticasNotas.calcularPromedioEstudiante(notas, 1), DELTA);
        assertEquals(7.5, EstadisticasNotas.calcularPromedioEstudiante(notas, 0), DELTA);
    }

    @Test
    @DisplayName("A2. El promedio de la prueba 1 es 7.666... y el de la prueba 0 es 8.0")
    void calcularPromedioPrueba() {
        assertEquals(23.0 / 3, EstadisticasNotas.calcularPromedioPrueba(notas, 1), DELTA);
        assertEquals(8.0, EstadisticasNotas.calcularPromedioPrueba(notas, 0), DELTA);
    }

    @Test
    @DisplayName("A3. Los promedios por estudiante son 7.5, 7.0 y 9.0")
    void calcularPromediosPorEstudiante() {
        assertArrayEquals(new double[] {7.5, 7.0, 9.0},
                EstadisticasNotas.calcularPromediosPorEstudiante(notas), DELTA);
    }

    @Test
    @DisplayName("A4. El mejor estudiante de la clase es el 2")
    void buscarMejorEstudiante() {
        assertEquals(2, EstadisticasNotas.buscarMejorEstudiante(notas));
    }

    @Test
    @DisplayName("A4. Empate: gana el primero; también con una sola fila o si el mejor es el primero")
    void buscarMejorEstudianteEnLosBordes() {
        assertEquals(2, EstadisticasNotas.buscarMejorEstudiante(notas));
        assertEquals(0, EstadisticasNotas.buscarMejorEstudiante(new double[][] {{8.0, 6.0}, {7.0, 7.0}}));
        assertEquals(0, EstadisticasNotas.buscarMejorEstudiante(new double[][] {{5.0, 9.0}}));
        assertEquals(0, EstadisticasNotas.buscarMejorEstudiante(new double[][] {{9.0, 9.0}, {6.0, 8.0}}));
    }
}
