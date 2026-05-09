package ejercicio2;

import java.util.Scanner;

public class Utilitarios {

    public static int leerEntero(String mensaje) {
        Scanner sc = new Scanner(System.in);
        System.out.print(mensaje);
        return sc.nextInt();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void imprimirVector(String titulo, int[] vector) {
        System.out.println(titulo);
        System.out.print("[ ");
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i] + (i == vector.length - 1 ? "" : ", "));
        }
        System.out.println(" ]");
    }
}