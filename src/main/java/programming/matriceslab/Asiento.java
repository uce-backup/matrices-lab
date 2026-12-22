package programming.matriceslab;

/**
 * Un asiento de cine: su código (por ejemplo "F1-2") y si está ocupado. Ya está hecha: no la modifiques.
 */
public class Asiento {

    private final String codigo;
    private boolean ocupado;

    public Asiento(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    /** true si nadie lo ha reservado. */
    public boolean estaLibre() {
        return !ocupado;
    }

    /** Si estaba libre, lo ocupa y devuelve true; si ya estaba ocupado, devuelve false. */
    public boolean reservar() {
        if (ocupado) {
            return false;
        }
        ocupado = true;
        return true;
    }

    /** Deja el asiento libre. */
    public void liberar() {
        ocupado = false;
    }
}
