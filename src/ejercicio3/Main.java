package ejercicio3;

public class Main {
    public static void main(String[] args) {
        Utilitarios.mostrarMensaje("--- REGISTRO DE EMPLEADOS ---");

        int n = Utilitarios.leerEntero("Ingrese la cantidad de empleados a registrar: ");

        String[] codigos = new String[n];
        String[] nombres = new String[n];

        Servicios.registrarEmpleados(codigos, nombres);

        Utilitarios.mostrarMensaje("\n--- CONSULTA DE EMPLEADO ---");
        String codigoBuscar = Utilitarios.leerCadena("Ingrese el código del empleado a buscar: ");

        int posicion = Servicios.buscarEmpleado(codigos, codigoBuscar);

        if (posicion != -1) {
            Utilitarios.mostrarMensaje("Empleado encontrado: " + nombres[posicion]);
        } else {
            Utilitarios.mostrarMensaje("Error: El código ingresado no pertenece a ningún empleado.");
        }
    }
}