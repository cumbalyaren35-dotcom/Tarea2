package ejercicio3;

public class Servicios {

    public static void registrarEmpleados(String[] codigos, String[] nombres) {
        for (int i = 0; i < codigos.length; i++) {
            System.out.println("\nEmpleado " + (i + 1) + ":");
            codigos[i] = Utilitarios.leerCadena("Código: ");
            nombres[i] = Utilitarios.leerCadena("Nombre: ");
        }
    }

    public static int buscarEmpleado(String[] codigos, String codigoBuscado) {
        for (int i = 0; i < codigos.length; i++) {
            if (codigos[i].equalsIgnoreCase(codigoBuscado)) {
                return i;
            }
        }
        return -1;
    }
}