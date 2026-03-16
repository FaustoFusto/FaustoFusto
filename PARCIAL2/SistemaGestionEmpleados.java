import java.util.Scanner;

public class SistemaGestionEmpleados {
    public static void main(String[] args) {
        Empleados gestion = new Empleados(3);

        // Dar de alta los tres empleados del ejemplo
        gestion.darAltaEmpleado("Juan", "Desarrollador", 50000);
        gestion.darAltaEmpleado("María", "Diseñadora", 45000);
        gestion.darAltaEmpleado("Pedro", "Gerente", 60000);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduzca el porcentaje de aumento de salario: ");
        double porcentaje = scanner.nextDouble();

        gestion.aumentarSalario(porcentaje);
        gestion.mostrarListado();

        scanner.close();
    }
}
