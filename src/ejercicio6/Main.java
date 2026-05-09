package ejercicio6;

public class Main {
    public static void main(String[] args) {
        Utilitarios.mostrarMensaje("--- CONSOLIDADO DE VENTAS HISTÓRICAS ---");

        int nVendedores = Utilitarios.leerEntero("Ingrese la cantidad de vendedores (N): ");
        int mAños = Utilitarios.leerEntero("Ingrese la cantidad de años de operación (M): ");

        double[][] matrizVentas = new double[nVendedores][mAños];

        Servicios.registrarVentas(matrizVentas);

        double[] totalPorVendedor = Servicios.calcularTotalPorVendedor(matrizVentas);
        double[] totalPorAño = Servicios.calcularTotalPorAño(matrizVentas);
        double totalEmpresa = Servicios.calcularTotalEmpresa(totalPorVendedor);

        Utilitarios.mostrarMensaje("\n======= REPORTES CONSOLIDADOS =======");
        Utilitarios.mostrarReporteVentas("Ventas Totales por Vendedor:", totalPorVendedor, "Vendedor");
        Utilitarios.mostrarReporteVentas("Ventas Totales por Año:", totalPorAño, "Año");
        Utilitarios.mostrarMensaje("\nTOTAL GENERAL DE VENTAS DE LA EMPRESA: $" + totalEmpresa);
    }
}