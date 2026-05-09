package ejercicio2;

import java.util.Random;

public class Servicios {

    public static int[] generarAleatorios(int tamano, int min, int max) {
        int[] vector = new int[tamano];
        Random rnd = new Random();
        for (int i = 0; i < tamano; i++) {
            vector[i] = rnd.nextInt(max - min + 1) + min;
        }
        return vector;
    }

    public static int buscarPosicion(int[] vector, int numero) {
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] == numero) {
                return i;
            }
        }
        return -1;
    }

    public static int[] obtenerElementosIndicesImpares(int[] vector) {
        int[] resultado = new int[vector.length / 2];
        int j = 0;
        for (int i = 1; i < vector.length; i += 2) {
            resultado[j] = vector[i];
            j++;
        }
        return resultado;
    }

    public static int contarMayores(int[] vector, int limite) {
        int contador = 0;
        for (int num : vector) {
            if (num > limite) {
                contador++;
            }
        }
        return contador;
    }
}