public class App {
    public static void main(String[] args) {
        System.out.println("Este programa resuelve el problema de las 8 reinas en un tablero de 8x8");
        System.out.print("Introduzca el número de soluciones que quieres conocer (Máximo 92): ");
        try {
            int solucionesPedidas = Integer.parseInt(System.console().readLine());
            while (solucionesPedidas < 0 || solucionesPedidas > 92) {
                System.out.println("Número de soluciones pedidas no válido");
                System.out.println("Introduzca un núemro válido de soluciones: ");
                solucionesPedidas = Integer.parseInt(System.console().readLine());
            }
            Funciones.colocarReina(0, solucionesPedidas);
        } catch (NumberFormatException e) {
            System.out.println("Error, entrada no válida");
        } catch (Exception e) {
            System.out.println("Error inesperado");
        }
    }
}
