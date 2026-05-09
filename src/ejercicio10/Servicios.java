package ejercicio10;

public class Servicios {

    public static void registrarPedidos(String[] c, String[] p, int[] cant, double[] prec) {
        for (int i = 0; i < c.length; i++) {
            System.out.println("\nPedido " + (i + 1) + ":");
            c[i] = Utilitarios.leerCadena("Nombre del cliente: ");
            p[i] = Utilitarios.leerCadena("Plato solicitado: ");
            cant[i] = Utilitarios.leerEntero("Cantidad: ");
            prec[i] = Utilitarios.leerDouble("Precio Unitario: ");
        }
    }

    public static void procesarPagos(int[] cant, double[] prec, double[] totales) {
        for (int i = 0; i < cant.length; i++) {
            double subtotal = cant[i] * prec[i];

            if (subtotal > 50) {
                totales[i] = subtotal * 0.90;
            } else {
                totales[i] = subtotal;
            }
        }
    }

    public static double sumarIngresos(double[] totales) {
        double suma = 0;
        for (double t : totales) {
            suma += t;
        }
        return suma;
    }

    public static int obtenerIndiceMayorPedido(double[] totales) {
        int indiceMax = 0;
        for (int i = 1; i < totales.length; i++) {
            if (totales[i] > totales[indiceMax]) {
                indiceMax = i;
            }
        }
        return indiceMax;
    }
}