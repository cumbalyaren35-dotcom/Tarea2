package ejercicio9;

public class Servicios {

    public static void registrarMedicamentos(String[] nom, int[] act, int[] min, double[] pre) {
        for (int i = 0; i < nom.length; i++) {
            System.out.println("\nMedicamento " + (i + 1) + ":");
            nom[i] = Utilitarios.leerCadena("Nombre: ");
            act[i] = Utilitarios.leerEntero("Stock Actual: ");
            min[i] = Utilitarios.leerEntero("Stock Mínimo: ");
            pre[i] = Utilitarios.leerDouble("Precio Unitario: ");
        }
    }

    public static void mostrarAlertasStock(String[] nom, int[] act, int[] min) {
        System.out.println("\n--- MEDICAMENTOS BAJO EL MÍNIMO ---");
        boolean hayAlertas = false;
        for (int i = 0; i < nom.length; i++) {
            if (act[i] < min[i]) {
                System.out.println("- " + nom[i] + " (Actual: " + act[i] + " / Mín: " + min[i] + ")");
                hayAlertas = true;
            }
        }
        if (!hayAlertas) System.out.println("Todo el stock se encuentra en niveles normales.");
    }

    public static double calcularValorInventario(int[] act, double[] pre) {
        double acumulado = 0;
        for (int i = 0; i < act.length; i++) {
            acumulado += act[i] * pre[i];
        }
        return acumulado;
    }

    public static void actualizarVenta(String[] nom, int[] act, String buscar, int cant) {
        for (int i = 0; i < nom.length; i++) {
            if (nom[i].equalsIgnoreCase(buscar)) {
                if (act[i] >= cant) {
                    act[i] -= cant;
                    Utilitarios.mostrarMensaje("Venta realizada. Nuevo stock de " + nom[i] + ": " + act[i]);
                } else {
                    Utilitarios.mostrarMensaje("Error: Stock insuficiente para realizar la venta.");
                }
                return;
            }
        }
        Utilitarios.mostrarMensaje("Medicamento no encontrado.");
    }

    public static void mostrarReporteGeneral(String[] nom, int[] act, int[] min, double[] pre) {
        System.out.println("\n======= REPORTE GENERAL DE INVENTARIO =======");
        System.out.println("Nombre\t\tStock\tMínimo\tPrecio");
        for (int i = 0; i < nom.length; i++) {
            System.out.println(nom[i] + "\t\t" + act[i] + "\t" + min[i] + "\t$" + pre[i]);
        }
    }
}