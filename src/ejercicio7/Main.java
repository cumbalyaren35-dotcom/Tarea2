package ejercicio7;

public class Main {
    public static void main(String[] args) {
        Utilitarios.mostrarMensaje("--- SISTEMA DE CALIFICACIONES UNIVERSITARIAS ---");

        int nEstudiantes = Utilitarios.leerEntero("Ingrese la cantidad de estudiantes (N): ");
        final int MATERIAS = 8;

        double[][] notas = new double[nEstudiantes][MATERIAS];
        String[] codigos = new String[nEstudiantes];

        Servicios.registrarCalificaciones(codigos, notas);

        double[] promedioEstudiantes = Servicios.calcularPromedioPorEstudiante(notas);

        double[] promedioMaterias = Servicios.calcularPromedioPorMateria(notas);
        int[] aprobadosMateria = Servicios.contarPorEstado(notas, true);
        int[] reprobadosMateria = Servicios.contarPorEstado(notas, false);

        int indiceMejor = Servicios.obtenerIndiceMejorPromedio(promedioEstudiantes);

        Utilitarios.mostrarReporteEstudiantes(codigos, promedioEstudiantes);
        Utilitarios.mostrarReporteMaterias(promedioMaterias, aprobadosMateria, reprobadosMateria);

        Utilitarios.mostrarMensaje("\nESTUDIANTE CON MAYOR PROMEDIO:");
        Utilitarios.mostrarMensaje("Código: " + codigos[indiceMejor] + " - Promedio: " + promedioEstudiantes[indiceMejor]);
    }
}