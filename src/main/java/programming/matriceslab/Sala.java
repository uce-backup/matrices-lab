package programming.matriceslab;

/**
 * Partes B y C. Una sala de cine: una matriz de objetos Asiento, asientos[fila][numero].
 * En el código, las filas y los números van desde 0; en el código de cada Asiento ("F1-2"), desde 1.
 * No uses java.util, streams, clone(), System.arraycopy, try, catch ni throw.
 */
public class Sala {

    /** Cómo se dibuja cada asiento. */
    private static final String SIMBOLO_LIBRE = "L";
    private static final String SIMBOLO_OCUPADO = "X";
    private static final String SEPARADOR_ASIENTOS = " ";
    private static final String SEPARADOR_FILAS = "\n";
    /** Lo que devuelve buscarGrupo cuando no hay lugar. */
    private static final int SIN_GRUPO = -1;
    /** El grupo más pequeño que se puede pedir. */
    private static final int CANTIDAD_MINIMA_GRUPO = 1;
    /** Partes del código de un asiento: "F" + fila + "-" + número, contando desde 1. */
    private static final String PREFIJO_FILA = "F";
    private static final String SEPARADOR_CODIGO = "-";
    private static final int DESFASE_CODIGO = 1;

    // TODO: declara el atributo privado asientos (Asiento[][]).

    /** B1. Crea la matriz y cada Asiento, con su código (la fila 0, número 1, es "F1-2"). */
    public Sala(int cantidadFilas, int asientosPorFila) {
        // TODO
    }

    /** B2. true si lo reservó; false si ya estaba ocupado o si ese asiento no existe. */
    public boolean reservar(int fila, int numero) {
        return false; // TODO
    }

    /** B3. true si estaba ocupado y quedó libre; false si ya estaba libre o si no existe. */
    public boolean liberar(int fila, int numero) {
        return false; // TODO
    }

    /** B4. Cuántos asientos libres tiene la fila; 0 si la fila no existe. */
    public int contarLibres(int fila) {
        return 0; // TODO
    }

    /** B5. Un vector nuevo con los libres de cada fila. Reutiliza contarLibres. */
    public int[] contarLibresPorFila() {
        return null; // TODO
    }

    /**
     * B6. Una línea por fila, con "L" (libre) o "X" (ocupado): un espacio entre asientos y un salto de
     * línea entre filas, sin espacio ni salto al final. Devuelve el texto, no lo muestra.
     */
    public String dibujar() {
        return null; // TODO
    }

    /**
     * C. Busca la primera fila con esa cantidad de asientos libres juntos, reserva el primer grupo de esa
     * fila y devuelve la fila. Si no hay, o si la cantidad es menor que 1, devuelve SIN_GRUPO y no cambia nada.
     */
    public int buscarGrupo(int cantidad) {
        return 0; // TODO
    }
}
