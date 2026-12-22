package programming.matriceslab;

/**
 * Programa que usa la matriz de notas y la sala de cine. Ya está completo: no lo modifiques.
 * Ejecútalo cuando completes las clases.
 */
public class MatricesApp {

    public static void main(String[] args) {
        final int CANTIDAD_FILAS = 2;
        final int ASIENTOS_POR_FILA = 4;
        final int TAMANO_GRUPO = 3;
        double[][] notas = {{8.0, 7.0, 9.0, 6.0}, {6.0, 8.0, 5.0, 9.0}, {10.0, 8.0, 9.0, 9.0}};

        // Parte A: una matriz de primitivos
        System.out.println("Promedio del estudiante 1: "
                + EstadisticasNotas.calcularPromedioEstudiante(notas, 1));
        System.out.println("Promedio de la prueba 0: " + EstadisticasNotas.calcularPromedioPrueba(notas, 0));
        System.out.println("Promedio de la prueba 1: " + EstadisticasNotas.calcularPromedioPrueba(notas, 1));
        System.out.print("Promedios por estudiante:");
        for (double promedio : EstadisticasNotas.calcularPromediosPorEstudiante(notas)) {
            System.out.print(" " + promedio);
        }
        System.out.println();
        System.out.println("Mejor estudiante: " + EstadisticasNotas.buscarMejorEstudiante(notas));

        // Partes B y C: una matriz de objetos
        Sala sala = new Sala(CANTIDAD_FILAS, ASIENTOS_POR_FILA);
        System.out.println("reservar(0, 1): " + sala.reservar(0, 1));
        System.out.println("reservar(0, 1) otra vez: " + sala.reservar(0, 1));
        System.out.println("reservar(2, 0): " + sala.reservar(2, 0));
        System.out.println("contarLibres(0): " + sala.contarLibres(0));
        System.out.println("buscarGrupo(3): " + sala.buscarGrupo(TAMANO_GRUPO));
        System.out.println("La sala:");
        System.out.println(sala.dibujar());
    }
}
