public class CargosProfesionales {
    private java.util.List<String> cargos;

    public CargosProfesionales() {
        cargos = new java.util.ArrayList<>();
        // Cargos por defecto (puedes añadir o quitar según necesites)
        cargos.add("Desarrollador");
        cargos.add("Diseñadora");
        cargos.add("Gerente");
    }

    // Añadir un cargo si no existe (opcional)
    public void agregarCargo(String cargo) {
        if (cargo == null || cargo.trim().isEmpty()) return;
        if (!cargos.contains(cargo)) cargos.add(cargo);
    }

    // Comprobar si un cargo es válido
    public boolean esValido(String cargo) {
        if (cargo == null) return false;
        return cargos.contains(cargo);
    }

    // Obtener la lista como array
    public String[] obtenerLista() {
        return cargos.toArray(new String[0]);
    }

    // Obtener cargo por índice (0-based), devuelve null si índice inválido
    public String obtenerPorIndice(int indice) {
        if (indice < 0 || indice >= cargos.size()) return null;
        return cargos.get(indice);
    }

    // Imprimir listado numerado (útil para mostrar al usuario)
    public void imprimirListado() {
        System.out.println("Cargos disponibles:");
        for (int i = 0; i < cargos.size(); i++) {
            System.out.println((i + 1) + ". " + cargos.get(i));
        }
    }
}
