package ejercicio2;

public class Main {
    public static void main(String[] args) {

        int[] vectorOriginal = Servicios.generarAleatorios(20, 1, 50);

        Utilitarios.mostrarMensaje("--- PROCESAMIENTO DE VECTORES ALEATORIOS ---");
        Utilitarios.imprimirVector("Vector Original (20 elementos):", vectorOriginal);

        int numeroBusqueda = Utilitarios.leerEntero("\nIngrese un número para buscar su posición: ");
        int posicion = Servicios.buscarPosicion(vectorOriginal, numeroBusqueda);

        if (posicion != -1) {
            Utilitarios.mostrarMensaje("El número se encuentra en la posición (índice): " + posicion);
        } else {
            Utilitarios.mostrarMensaje("El número no se encuentra en el vector.");
        }

        int[] vectorImpares = Servicios.obtenerElementosIndicesImpares(vectorOriginal);
        Utilitarios.imprimirVector("\nVector resultante (elementos en índices impares):", vectorImpares);

        int mayoresA20 = Servicios.contarMayores(vectorImpares, 20);
        Utilitarios.mostrarMensaje("\nCantidad de elementos mayores a 20 en el segundo vector: " + mayoresA20);
    }
}