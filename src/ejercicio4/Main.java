package ejercicio4;

public class Main {
    public static void main(String[] args) {
        Utilitarios.mostrarMensaje("--- OPERACIONES CON MATRICES ALEATORIAS ---");

        int filas = Utilitarios.leerEntero("Ingrese número de filas (M): ");
        int columnas = Utilitarios.leerEntero("Ingrese número de columnas (N): ");

        int[][] matrizA = Servicios.generarMatrizAleatoria(filas, columnas);
        int[][] matrizB = Servicios.generarMatrizAleatoria(filas, columnas);

        int opcion;
        do {
            Utilitarios.mostrarMenuOperaciones();
            opcion = Utilitarios.leerEntero("Seleccione una operación: ");

            switch (opcion) {
                case 1:
                    Utilitarios.imprimirMatriz("Matriz A:", matrizA);
                    Utilitarios.imprimirMatriz("Matriz B:", matrizB);
                    Utilitarios.imprimirMatriz("Resultado Suma:", Servicios.sumar(matrizA, matrizB));
                    break;
                case 2:
                    Utilitarios.imprimirMatriz("Resultado Resta (A - B):", Servicios.restar(matrizA, matrizB));
                    break;
                case 3:
                    int colB = Utilitarios.leerEntero("Para multiplicar (A x B), ingrese columnas para Matriz B: ");
                    int[][] matrizB_Mult = Servicios.generarMatrizAleatoria(columnas, colB);
                    Utilitarios.imprimirMatriz("Matriz B compatible:", matrizB_Mult);
                    Utilitarios.imprimirMatriz("Resultado Multiplicación:", Servicios.multiplicar(matrizA, matrizB_Mult));
                    break;
                case 4:
                    Utilitarios.imprimirMatriz("Matriz A Original:", matrizA);
                    Utilitarios.imprimirMatriz("Matriz A Traspuesta:", Servicios.trasponer(matrizA));
                    break;
            }
        } while (opcion != 5);
    }
}