package ejercicio7;

import java.util.Scanner;

public class Utilitarios {
    public static int leerEntero(String m) { System.out.print(m); return new Scanner(System.in).nextInt(); }
    public static double leerDouble(String m) { System.out.print(m); return new Scanner(System.in).nextDouble(); }
    public static String leerCadena(String m) { System.out.print(m); return new Scanner(System.in).nextLine(); }
    public static void mostrarMensaje(String m) { System.out.println(m); }

    public static void mostrarReporteEstudiantes(String[] codigos, double[] proms) {
        System.out.println("\n--- PROMEDIO POR ESTUDIANTE ---");
        for (int i = 0; i < codigos.length; i++) {
            System.out.printf("Estudiante %s: Promedio %.2f\n", codigos[i], proms[i]);
        }
    }

    public static void mostrarReporteMaterias(double[] proms, int[] apro, int[] repro) {
        System.out.println("\n--- REPORTE POR MATERIA ---");
        System.out.println("Materia\tProm\tAprob\tReprob");
        for (int j = 0; j < proms.length; j++) {
            System.out.printf("%d\t%.2f\t%d\t%d\n", (j + 1), proms[j], apro[j], repro[j]);
        }
    }
}