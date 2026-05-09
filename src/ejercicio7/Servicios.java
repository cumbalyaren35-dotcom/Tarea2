package ejercicio7;

public class Servicios {

    public static void registrarCalificaciones(String[] codigos, double[][] notas) {
        for (int i = 0; i < codigos.length; i++) {
            codigos[i] = Utilitarios.leerCadena("\nCódigo del estudiante " + (i + 1) + ": ");
            for (int j = 0; j < notas[0].length; j++) {
                notas[i][j] = Utilitarios.leerDouble("Calificación Materia " + (j + 1) + ": ");
            }
        }
    }

    public static double[] calcularPromedioPorEstudiante(double[][] notas) {
        double[] promedios = new double[notas.length];
        for (int i = 0; i < notas.length; i++) {
            double suma = 0;
            for (int j = 0; j < notas[0].length; j++) {
                suma += notas[i][j];
            }
            promedios[i] = suma / notas[0].length;
        }
        return promedios;
    }

    public static double[] calcularPromedioPorMateria(double[][] notas) {
        double[] promedios = new double[notas[0].length];
        for (int j = 0; j < notas[0].length; j++) {
            double suma = 0;
            for (int i = 0; i < notas.length; i++) {
                suma += notas[i][j];
            }
            promedios[j] = suma / notas.length;
        }
        return promedios;
    }

    public static int obtenerIndiceMejorPromedio(double[] promedios) {
        int mejor = 0;
        for (int i = 1; i < promedios.length; i++) {
            if (promedios[i] > promedios[mejor]) {
                mejor = i;
            }
        }
        return mejor;
    }

    public static int[] contarPorEstado(double[][] notas, boolean aprobado) {
        int[] resultados = new int[notas[0].length];
        for (int j = 0; j < notas[0].length; j++) {
            int contador = 0;
            for (int i = 0; i < notas.length; i++) {
                if (aprobado && notas[i][j] >= 7 && notas[i][j] <= 10) contador++;
                else if (!aprobado && notas[i][j] < 7) contador++;
            }
            resultados[j] = contador;
        }
        return resultados;
    }
}