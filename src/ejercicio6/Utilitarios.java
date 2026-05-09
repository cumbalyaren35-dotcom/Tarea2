package ejercicio6;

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

    public static void mostrarReporteVentas(String titulo, double[] datos, String etiqueta) {
        System.out.println("\n" + titulo);
        for (int i = 0; i < datos.length; i++) {
            System.out.printf("%s %d: $%.2f\n", etiqueta, (i + 1), datos[i]);
        }
    }
}