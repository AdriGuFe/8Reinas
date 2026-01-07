public class Funciones {

    private static final String VERDE = "\u001B[42m";
    private static final String BLANCO = "\u001B[47m";
    private static final String NEGRO = "\u001B[40m";
    private static final String RESET = "\u001B[0m";

    private static int[][] tablero = new int[8][8];
    private static int soluciones = 0;

    public static void colocarReina(int fila, int solucionesPedidas) {
        if (soluciones < solucionesPedidas) {
            if (fila == 8) {
                soluciones++;
                mostrarSolucion();
            }
            for (int columna = 0; columna < 8; columna++) {
                if (esValida(fila, columna)) {
                    tablero[fila][columna] = 1;
                    colocarReina(fila + 1, solucionesPedidas);
                    tablero[fila][columna] = 0;
                }
            }
        }
    }

    public static boolean esValida(int fila, int columna) {
        for (int i = 0; i < fila; i++) {
            if (tablero[i][columna] == 1)
                return false;
        }
        for (int j = 1; fila - j >= 0 && columna - j >= 0; j++) {
            if (tablero[fila - j][columna - j] == 1)
                return false;
        }
        for (int j = 1; fila - j >= 0 && columna + j < 8; j++) {
            if (tablero[fila - j][columna + j] == 1)
                return false;
        }
        return true;
    }

    public static void mostrarSolucion() {
        System.out.println("Solución " + soluciones);
        System.out.println(VERDE + "                              " + RESET);

        for (int fila = 0; fila < 8; fila++) {
            System.out.print(VERDE + "   " + RESET);

            for (int columna = 0; columna < 8; columna++) {
                String fondo = ((fila + columna) % 2 == 0) ? BLANCO : NEGRO;

                if (tablero[fila][columna] == 1) {
                    System.out.print(fondo + " ■ " + RESET);
                } else {
                    System.out.print(fondo + "   " + RESET);
                }
            }

            System.out.println(VERDE + "   " + RESET);
        }
        System.out.println(VERDE + "                              " + RESET);
    }
}
