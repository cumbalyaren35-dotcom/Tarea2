package ejercicio1;

import java.util.Scanner;

public class Utilitarios {

    public static int leerEntero(String mensaje) {
        Scanner sc = new Scanner(System.in);
        System.out.print(mensaje);
        return sc.nextInt();
    }

    public static String leerCadena(String mensaje) {
        Scanner sc = new Scanner(System.in);
        System.out.print(mensaje);
        return sc.nextLine();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void imprimirVector(String titulo, String[] vector) {
        System.out.println(titulo);
        if (vector.length == 0) {
            System.out.println("[ No hay registros ]");
        } else {
            for (String elemento : vector) {
                System.out.print("[" + elemento + "] ");
            }
            System.out.println();
        }
    }
}