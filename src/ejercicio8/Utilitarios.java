package ejercicio8;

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

    public static String leerCadena(String mensaje) {
        System.out.print(mensaje);
        return new Scanner(System.in).nextLine();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}