package programming.matriceslab;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas visibles de las partes B y C. No las modifiques: el docente califica con estas y con otras
 * pruebas adicionales. Todas usan una sala de 2 filas por 4 asientos.
 */
class SalaTest {

    private static final int CANTIDAD_FILAS = 2;
    private static final int ASIENTOS_POR_FILA = 4;

    private final Sala sala = new Sala(CANTIDAD_FILAS, ASIENTOS_POR_FILA);

    @Test
    @DisplayName("B1. Una sala nueva tiene todos los asientos libres")
    void salaNueva() {
        assertEquals(4, sala.contarLibres(0));
        assertEquals(4, sala.contarLibres(1));
        assertEquals("L L L L\nL L L L", sala.dibujar());
    }

    @Test
    @DisplayName("B2. Reservar dos veces el mismo asiento: true y después false")
    void reservarDosVeces() {
        assertTrue(sala.reservar(0, 1));
        assertFalse(sala.reservar(0, 1));
    }

    @Test
    @DisplayName("B2. El último asiento existe; fuera de la sala no se reserva nada")
    void reservarAsientoQueNoExiste() {
        assertTrue(sala.reservar(1, 3));
        assertFalse(sala.reservar(2, 0));
        assertFalse(sala.reservar(0, 4));
        assertFalse(sala.reservar(-1, 0));
        assertFalse(sala.reservar(0, -1));
    }

    @Test
    @DisplayName("B3. liberar: true solo si el asiento estaba ocupado")
    void liberar() {
        assertTrue(sala.reservar(0, 1));
        assertFalse(sala.liberar(0, 2));
        assertTrue(sala.liberar(0, 1));
        assertFalse(sala.liberar(0, 1));
        assertFalse(sala.liberar(2, 0));
        assertTrue(sala.reservar(0, 1));
    }

    @Test
    @DisplayName("B4. contarLibres cuenta los libres de una fila; 0 si la fila no existe")
    void contarLibres() {
        assertEquals(4, sala.contarLibres(0));
        assertTrue(sala.reservar(0, 1));
        assertEquals(3, sala.contarLibres(0));
        assertEquals(0, sala.contarLibres(2));
        assertEquals(0, sala.contarLibres(-1));
    }

    @Test
    @DisplayName("B5. contarLibresPorFila devuelve {3, 4}")
    void contarLibresPorFila() {
        sala.reservar(0, 1);
        assertArrayEquals(new int[] {3, 4}, sala.contarLibresPorFila());
    }

    @Test
    @DisplayName("B6. dibujar muestra L o X, sin espacios ni saltos al final")
    void dibujar() {
        sala.reservar(0, 1);
        assertEquals("L X L L\nL L L L", sala.dibujar());
    }

    @Test
    @DisplayName("C. buscarGrupo(3) salta la fila 0 y reserva tres asientos juntos en la fila 1")
    void buscarGrupo() {
        sala.reservar(0, 1);
        assertEquals(1, sala.buscarGrupo(3));
        assertEquals("L X L L\nX X X L", sala.dibujar());
    }

    @Test
    @DisplayName("C. buscarGrupo sin lugar devuelve -1 y no cambia nada")
    void buscarGrupoSinLugar() {
        sala.reservar(0, 1);
        sala.reservar(1, 2);
        assertEquals(-1, sala.buscarGrupo(3));
        assertEquals("L X L L\nL L X L", sala.dibujar());
    }
}
