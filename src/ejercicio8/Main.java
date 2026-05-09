package ejercicio8;

public class Main {
    public static void main(String[] args) {
        Utilitarios.mostrarMensaje("--- EVALUACIÓN DE EFICIENCIA DE OPERARIOS ---");

        int n = Utilitarios.leerEntero("Ingrese la cantidad de operarios a evaluar: ");

        String[] codigos = new String[n];
        double[] horasAusencia = new double[n];
        int[] defectuosos = new int[n];
        int[] producidos = new int[n];
        int[] gradosEficiencia = new int[n];

        for (int i = 0; i < n; i++) {
            Utilitarios.mostrarMensaje("\nRegistro del Operario " + (i + 1) + ":");
            codigos[i] = Utilitarios.leerCadena("Código: ");
            horasAusencia[i] = Utilitarios.leerDouble("Horas de ausencia: ");
            defectuosos[i] = Utilitarios.leerEntero("Pupitres defectuosos: ");
            producidos[i] = Utilitarios.leerEntero("Pupitres producidos: ");

            gradosEficiencia[i] = Servicios.calcularGradoEficiencia(horasAusencia[i], defectuosos[i], producidos[i]);
        }

        Utilitarios.mostrarMensaje("\n======= REPORTE DE EFICIENCIA =======");
        for (int i = 0; i < n; i++) {
            Servicios.imprimirInformaciónTrabajador(codigos[i], horasAusencia[i], defectuosos[i], producidos[i], gradosEficiencia[i]);
        }
    }
}