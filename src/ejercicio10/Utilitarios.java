package ejercicio10;

import java.util.Scanner;

public class Utilitarios {

    public static int leerEntero(String m) {
        System.out.print(m);
        return new Scanner(System.in).nextInt();
    }

    public static double leerDouble(String m) {
        System.out.print(m);
        return new Scanner(System.in).nextDouble();
    }

    public static String leerCadena(String m) {
        System.out.print(m);
        return new Scanner(System.in).nextLine();
    }

    public static void mostrarMensaje(String m) {
        System.out.println(m);
    }

    public static void mostrarReportePedidos(String[] cli, String[] pla, double[] tot) {
        System.out.println("\n======= DETALLE DE PEDIDOS PROCESADOS =======");
        System.out.println("Cliente\t\tPlato\t\tTotal (c/desc)");
        for (int i = 0; i < cli.length; i++) {
            System.out.printf("%s\t\t%s\t\t$%.2f\n", cli[i], pla[i], tot[i]);
        }
    }
}