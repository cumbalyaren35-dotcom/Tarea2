package ejercicio8;

public class Servicios {

    public static int calcularGradoEficiencia(double horas, int defectuosos, int producidos) {

        boolean c1 = horas <= 3;
        boolean c2 = defectuosos < 300;
        boolean c3 = producidos > 10000;

        if (c1 && c2 && c3) return 20;
        if (c2 && c3) return 15;
        if (c1 && c3) return 13;
        if (c1 && c2) return 12;
        if (c3) return 9;
        if (c2) return 8;
        if (c1) return 7;

        return 5;
    }

    public static void imprimirInformaciónTrabajador(String cod, double h, int d, int p, int grado) {
        System.out.println("-------------------------------------------");
        System.out.println("Código Operario: " + cod);
        System.out.println("Ausencia: " + h + "h | Defectuosos: " + d + " | Producidos: " + p);
        System.out.println("GRADO DE EFICIENCIA: " + grado);
    }
}