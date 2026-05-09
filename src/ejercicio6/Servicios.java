package ejercicio6;

public class Servicios {

    public static void registrarVentas(double[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                matriz[i][j] = Utilitarios.leerDouble("Ventas Vendedor " + (i + 1) + " - Año " + (j + 1) + ": ");
            }
        }
    }

    // a. Total de ventas de cada vendedor (Suma de filas)
    public static double[] calcularTotalPorVendedor(double[][] matriz) {
        double[] totales = new double[matriz.length];
        for (int i = 0; i < matriz.length; i++) {
            double suma = 0;
            for (int j = 0; j < matriz[0].length; j++) {
                suma += matriz[i][j];
            }
            totales[i] = suma;
        }
        return totales;
    }

    // b. Total de ventas en cada año (Suma de columnas)
    public static double[] calcularTotalPorAño(double[][] matriz) {
        double[] totales = new double[matriz[0].length];
        for (int j = 0; j < matriz[0].length; j++) {
            double suma = 0;
            for (int i = 0; i < matriz.length; i++) {
                suma += matriz[i][j];
            }
            totales[j] = suma;
        }
        return totales;
    }

    // c. Total de ventas de la empresa (Suma de todos los elementos)
    public static double calcularTotalEmpresa(double[] totalesVendedores) {
        double granTotal = 0;
        for (double venta : totalesVendedores) {
            granTotal += venta;
        }
        return granTotal;
    }
}