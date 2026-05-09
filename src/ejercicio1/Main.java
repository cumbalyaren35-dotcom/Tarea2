package ejercicio1;

public class Main {
    public static void main(String[] args) {
        Utilitarios.mostrarMensaje("--- SISTEMA DE REGISTRO DE REPROBADOS ---");

        int n = Utilitarios.leerEntero("Ingrese la cantidad de estudiantes a registrar (N): ");

        String[] mate = new String[n];
        String[] ingles = new String[n];

        Utilitarios.mostrarMensaje("\nRegistro de cédulas para MATEMÁTICA:");
        Servicios.llenarDatos(mate);

        Utilitarios.mostrarMensaje("\nRegistro de cédulas para INGLÉS:");
        Servicios.llenarDatos(ingles);

        String[] reprobadosAmbas = Servicios.obtenerReprobadosAmbas(mate, ingles);

        Utilitarios.mostrarMensaje("\n======= RESULTADOS FINALES =======");
        Utilitarios.imprimirVector("Estudiantes Reprobados MATEMÁTICA:", mate);
        Utilitarios.imprimirVector("Estudiantes Reprobados INGLÉS:", ingles);
        Utilitarios.imprimirVector("Estudiantes Reprobados en AMBAS:", reprobadosAmbas);
    }
}