package ejercicio10;

public class Main {
    public static void main(String[] args) {
        Utilitarios.mostrarMensaje("--- SISTEMA DE GESTIÓN DE PEDIDOS - RESTAURANTE ---");

        int n = Utilitarios.leerEntero("¿Cuántos pedidos desea registrar?: ");

        String[] clientes = new String[n];
        String[] platos = new String[n];
        int[] cantidades = new int[n];
        double[] preciosUnitarios = new double[n];
        double[] totalesFinales = new double[n];

        Servicios.registrarPedidos(clientes, platos, cantidades, preciosUnitarios);

        Servicios.procesarPagos(cantidades, preciosUnitarios, totalesFinales);

        Utilitarios.mostrarReportePedidos(clientes, platos, totalesFinales);

        double ingresoTotal = Servicios.sumarIngresos(totalesFinales);
        Utilitarios.mostrarMensaje("\nINGRESO TOTAL DEL RESTAURANTE: $" + ingresoTotal);

        int indiceMayor = Servicios.obtenerIndiceMayorPedido(totalesFinales);
        Utilitarios.mostrarMensaje("\n--- PEDIDO DE MAYOR VALOR ---");
        Utilitarios.mostrarMensaje("Cliente: " + clientes[indiceMayor] + " | Total: $" + totalesFinales[indiceMayor]);
    }
}