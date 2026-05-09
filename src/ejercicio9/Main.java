package ejercicio9;

public class Main {
    public static void main(String[] args) {
        Utilitarios.mostrarMensaje("--- SISTEMA DE CONTROL DE INVENTARIO - FARMACIA ---");

        int n = Utilitarios.leerEntero("¿Cuántos medicamentos desea registrar inicialmente?: ");

        String[] nombres = new String[n];
        int[] stockActual = new int[n];
        int[] stockMinimo = new int[n];
        double[] precios = new double[n];

        Servicios.registrarMedicamentos(nombres, stockActual, stockMinimo, precios);

        int opcion;
        do {
            Utilitarios.mostrarMenu();
            opcion = Utilitarios.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    Servicios.mostrarAlertasStock(nombres, stockActual, stockMinimo);
                    break;
                case 2:
                    double total = Servicios.calcularValorInventario(stockActual, precios);
                    Utilitarios.mostrarMensaje("El valor total del inventario es: $" + total);
                    break;
                case 3:
                    String buscar = Utilitarios.leerCadena("Ingrese el nombre del medicamento vendido: ");
                    int cantidad = Utilitarios.leerEntero("Cantidad vendida: ");
                    Servicios.actualizarVenta(nombres, stockActual, buscar, cantidad);
                    break;
                case 4:
                    Servicios.mostrarReporteGeneral(nombres, stockActual, stockMinimo, precios);
                    break;
            }
        } while (opcion != 5);
    }
}