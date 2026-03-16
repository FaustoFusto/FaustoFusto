
public class EmpleadoValidador {
    public static boolean validarNombre(String nombre) {
        if (nombre == null) return false;
        String trimmed = nombre.trim();
        if (trimmed.isEmpty()) return false;
        String[] partes = trimmed.split("\\s+");
        return partes.length >= 2;
    }

    public static boolean validarCargo(CargosProfesionales cargos, String puesto) {
        if (puesto == null) return false;
        return cargos != null && cargos.esValido(puesto);
    }

    public static boolean validarSalario(Double salario, double convenioMinimo) {
        if (salario == null) return false;
        if (salario.isNaN() || salario.isInfinite()) return false;
        if (salario < 0) return false;
        return salario >= convenioMinimo;
    }
}

