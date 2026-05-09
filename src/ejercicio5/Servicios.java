package ejercicio5;

public class Servicios {

    public static void llenarPrecios(double[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                matriz[i][j] = Utilitarios.leerDouble("Precio Artículo " + (i + 1) + " en Sucursal " + (j + 1) + ": ");
            }
        }
    }

    public static void llenarCantidades(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                matriz[i][j] = Utilitarios.leerEntero("Cantidad vendida Art. " + (i + 1) + " en Suc. " + (j + 1) + ": ");
            }
        }
    }

    // Calcula la suma de ventas de un artículo a través de todas las sucursales
    public static double[] calcularVentasPorArticulo(double[][] precios, int[][] cantidades) {
        double[] totales = new double[precios.length];
        for (int i = 0; i < precios.length; i++) {
            double sumaArticulo = 0;
            for (int j = 0; j < precios[0].length; j++) {
                sumaArticulo += precios[i][j] * cantidades[i][j];
            }
            totales[i] = sumaArticulo;
        }
        return totales;
    }

    // Calcula la suma de ventas de una sucursal sumando todos sus artículos
    public static double[] calcularVentasPorSucursal(double[][] precios, int[][] cantidades) {
        double[] totales = new double[precios[0].length];
        for (int j = 0; j < precios[0].length; j++) {
            double sumaSucursal = 0;
            for (int i = 0; i < precios.length; i++) {
                sumaSucursal += precios[i][j] * cantidades[i][j];
            }
            totales[j] = sumaSucursal;
        }
        return totales;
    }
}