package ejercicio9;

import java.util.Scanner;

public class Utilitarios {
    public static void mostrarMenu() {
        System.out.println("\n1. Ver Alertas de Stock");
        System.out.println("2. Valor Total del Inventario");
        System.out.println("3. Registrar Venta");
        System.out.println("4. Reporte General");
        System.out.println("5. Salir");
    }

    public static int leerEntero(String m) { System.out.print(m); return new Scanner(System.in).nextInt(); }
    public static double leerDouble(String m) { System.out.print(m); return new Scanner(System.in).nextDouble(); }
    public static String leerCadena(String m) { System.out.print(m); return new Scanner(System.in).nextLine(); }
    public static void mostrarMensaje(String m) { System.out.println(m); }
}