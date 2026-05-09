package ejercicio5;

import java.util.Scanner;

public class Utilitarios {

    public static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        return new Scanner(System.in).nextInt();
    }

    public static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        return new Scanner(System.in).nextDouble();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void mostrarReporteLineal(String titulo, double[] datos) {
        System.out.println("\n" + titulo);
        for (int i = 0; i < datos.length; i++) {
            System.out.printf("Índice %d: $%.2f\n", (i + 1), datos[i]);
        }
    }
}