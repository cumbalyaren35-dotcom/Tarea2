package ejercicio1;

public class Servicios {

    public static void llenarDatos(String[] vector) {
        for (int i = 0; i < vector.length; i++) {
            vector[i] = Utilitarios.leerCadena("Cédula estudiante " + (i + 1) + ": ");
        }
    }

    public static String[] obtenerReprobadosAmbas(String[] v1, String[] v2) {
        int contador = 0;
        for (String c1 : v1) {
            for (String c2 : v2) {
                if (c1.equalsIgnoreCase(c2)) {
                    contador++;
                }
            }
        }

        String[] resultado = new String[contador];
        int idx = 0;
        for (String c1 : v1) {
            for (String c2 : v2) {
                if (c1.equalsIgnoreCase(c2)) {
                    resultado[idx] = c1;
                    idx++;
                }
            }
        }
        return resultado;
    }
}