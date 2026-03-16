public class Empleados {
    private Empleado[] lista;
    private int contador;

    public Empleados(int capacidad) {
        lista = new Empleado[capacidad];
        contador = 0;
    }

    // Dar de alta un empleado
    public void darAltaEmpleado(String nombre, String puesto, double salario) {
        if (contador >= lista.length) {
            System.out.println("No hay espacio para más empleados.");
            return;
        }
        lista[contador++] = new Empleado(nombre, puesto, salario);
    }

    // Aumentar salario usando getters/setters
    public void aumentarSalario(double porcentaje) {
        for (int i = 0; i < contador; i++) {
            Empleado e = lista[i];
            double nuevoSalario = e.getSalario() * (1 + porcentaje / 100);
            e.setSalario(nuevoSalario);
        }
    }

    // Mostrar listado
    public void mostrarListado() {
        System.out.println("Lista de Empleados:");
        for (int i = 0; i < contador; i++) {
            System.out.println(lista[i]);
        }
    }
}
