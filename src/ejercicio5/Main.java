package ejercicio5;

public class Main {
    public static void main(String[] args) {
        Utilitarios.mostrarMensaje("--- SISTEMA DE VENTAS POR SUCURSAL ---");

        int nArticulos = Utilitarios.leerEntero("Ingrese el número de artículos (N): ");
        int mSucursales = Utilitarios.leerEntero("Ingrese el número de sucursales (M): ");

        double[][] precios = new double[nArticulos][mSucursales];
        int[][] cantidades = new int[nArticulos][mSucursales];

        Utilitarios.mostrarMensaje("\n--- Registro de Precios por Sucursal ---");
        Servicios.llenarPrecios(precios);

        Utilitarios.mostrarMensaje("\n--- Registro de Cantidades Vendidas ---");
        Servicios.llenarCantidades(cantidades);

        Utilitarios.mostrarMensaje("\n======= REPORTES DE VENTAS =======");

        double[] ventasArticulos = Servicios.calcularVentasPorArticulo(precios, cantidades);
        Utilitarios.mostrarReporteLineal("Ventas Totales por Artículo:", ventasArticulos);

        double[] ventasSucursales = Servicios.calcularVentasPorSucursal(precios, cantidades);
        Utilitarios.mostrarReporteLineal("Ventas Totales por Sucursal:", ventasSucursales);
    }
}