package ejercicio4;

import java.util.Random;

public class Servicios {

    public static int[][] generarMatrizAleatoria(int m, int n) {
        int[][] matriz = new int[m][n];
        Random rnd = new Random();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = rnd.nextInt(10); // Valores de 0 a 9
            }
        }
        return matriz;
    }

    public static int[][] sumar(int[][] a, int[][] b) {
        int m = a.length, n = a[0].length;
        int[][] res = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                res[i][j] = a[i][j] + b[i][j];
        return res;
    }

    public static int[][] restar(int[][] a, int[][] b) {
        int m = a.length, n = a[0].length;
        int[][] res = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                res[i][j] = a[i][j] - b[i][j];
        return res;
    }

    public static int[][] multiplicar(int[][] a, int[][] b) {
        int m = a.length, n = a[0].length, p = b[0].length;
        int[][] res = new int[m][p];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < p; j++)
                for (int k = 0; k < n; k++)
                    res[i][j] += a[i][k] * b[k][j];
        return res;
    }

    public static int[][] trasponer(int[][] a) {
        int m = a.length, n = a[0].length;
        int[][] res = new int[n][m];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                res[j][i] = a[i][j];
        return res;
    }
}