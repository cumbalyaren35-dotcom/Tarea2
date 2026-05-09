package ejercicio4;

import java.util.Scanner;

public class Utilitarios {
    public static void mostrarMenuOperaciones() {
        System.out.println("\n1. Sumar\n2. Restar\n3. Multiplicar\n4. Trasponer\n5. Salir");
    }

    public static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        return new Scanner(System.in).nextInt();
    }

    public static void imprimirMatriz(String titulo, int[][] matriz) {
        System.out.println(titulo);
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}