import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoValidadorTest {

    private CargosProfesionales cargos;
    private static final double CONVENIO = 10000.0;

    @BeforeEach
    void setup() {
        cargos = new CargosProfesionales();
    }

    // Casos válidos (V1-V5)
    @Test
    void V1_nombreValido_cargoValido_salarioConvenio() {
        assertTrue(EmpleadoValidador.validarNombre("Juan Pérez"));
        assertTrue(EmpleadoValidador.validarCargo(cargos, Constantes.CARGO_DESARROLLADOR));
        assertTrue(EmpleadoValidador.validarSalario(CONVENIO, CONVENIO));
    }

    @Test
    void V2_nombreValido_cargoValido_salarioSuperior() {
        assertTrue(EmpleadoValidador.validarNombre("María López"));
        assertTrue(EmpleadoValidador.validarCargo(cargos, Constantes.CARGO_DISENADORA));
        assertTrue(EmpleadoValidador.validarSalario(CONVENIO + 100.0, CONVENIO));
    }

    @Test
    void V3_nombreTresPalabras_cargoValido_salarioDobleConvenio() {
        assertTrue(EmpleadoValidador.validarNombre("Ana María Gómez"));
        assertTrue(EmpleadoValidador.validarCargo(cargos, Constantes.CARGO_GERENTE));
        assertTrue(EmpleadoValidador.validarSalario(CONVENIO * 2, CONVENIO));
    }

    @Test
    void V4_nombreFrontera_dosPalabras_cargoValido() {
        assertTrue(EmpleadoValidador.validarNombre("A B"));
        assertTrue(EmpleadoValidador.validarCargo(cargos, Constantes.CARGO_DESARROLLADOR));
        assertTrue(EmpleadoValidador.validarSalario(CONVENIO, CONVENIO));
    }

    @Test
    void V5_ultimoCargoLista_valido() {
        String[] lista = cargos.obtenerLista();
        assertTrue(lista.length > 0);
        String ultimo = lista[lista.length - 1];
        assertTrue(EmpleadoValidador.validarCargo(cargos, ultimo));
        assertTrue(EmpleadoValidador.validarNombre("José Díaz"));
        assertTrue(EmpleadoValidador.validarSalario(CONVENIO, CONVENIO));
    }

    // Casos no válidos (N1-N10)
    @Test
    void N1_nombreVacio() {
        assertFalse(EmpleadoValidador.validarNombre(""));
    }

    @Test
    void N2_nombreUnaPalabra() {
        assertFalse(EmpleadoValidador.validarNombre("Juan"));
    }

    @Test
    void N3_nombreSoloEspacios() {
        assertFalse(EmpleadoValidador.validarNombre("   "));
    }

    @Test
    void N4_puestoNoListado() {
        assertFalse(EmpleadoValidador.validarCargo(cargos, "Dev"));
    }

    @Test
    void N5_puestoNulo() {
        assertFalse(EmpleadoValidador.validarCargo(cargos, null));
    }

    @Test
    void N6_salarioNegativo() {
        assertFalse(EmpleadoValidador.validarSalario(-1.0, CONVENIO));
    }

    @Test
    void N7_salarioPorDebajoConvenio() {
        assertFalse(EmpleadoValidador.validarSalario(CONVENIO - 1.0, CONVENIO));
    }

    @Test
    void N8_puestoMinusculas_caseSensitive() {
        // Según implementación actual de CargosProfesionales es case-sensitive => debe fallar
        assertFalse(EmpleadoValidador.validarCargo(cargos, "desarrollador"));
    }

    @Test
    void N9_nombreNulo() {
        assertFalse(EmpleadoValidador.validarNombre(null));
    }

    @Test
    void N10_salarioNaN() {
        assertFalse(EmpleadoValidador.validarSalario(Double.NaN, CONVENIO));
    }
}
```// filepath: d:\DATA2\Examen de entornos_FAUSTO\EmpleadoValidadorTest.java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoValidadorTest {

    private CargosProfesionales cargos;
    private static final double CONVENIO = 10000.0;

    @BeforeEach
    void setup() {
        cargos = new CargosProfesionales();
    }

    // Casos válidos (V1-V5)
    @Test
    void V1_nombreValido_cargoValido_salarioConvenio() {
        assertTrue(EmpleadoValidador.validarNombre("Juan Pérez"));
        assertTrue(EmpleadoValidador.validarCargo(cargos, Constantes.CARGO_DESARROLLADOR));
        assertTrue(EmpleadoValidador.validarSalario(CONVENIO, CONVENIO));
    }

    @Test
    void V2_nombreValido_cargoValido_salarioSuperior() {
        assertTrue(EmpleadoValidador.validarNombre("María López"));
        assertTrue(EmpleadoValidador.validarCargo(cargos, Constantes.CARGO_DISENADORA));
        assertTrue(EmpleadoValidador.validarSalario(CONVENIO + 100.0, CONVENIO));
    }

    @Test
    void V3_nombreTresPalabras_cargoValido_salarioDobleConvenio() {
        assertTrue(EmpleadoValidador.validarNombre("Ana María Gómez"));
        assertTrue(EmpleadoValidador.validarCargo(cargos, Constantes.CARGO_GERENTE));
        assertTrue(EmpleadoValidador.validarSalario(CONVENIO * 2, CONVENIO));
    }

    @Test
    void V4_nombreFrontera_dosPalabras_cargoValido() {
        assertTrue(EmpleadoValidador.validarNombre("A B"));
        assertTrue(EmpleadoValidador.validarCargo(cargos, Constantes.CARGO_DESARROLLADOR));
        assertTrue(EmpleadoValidador.validarSalario(CONVENIO, CONVENIO));
    }

    @Test
    void V5_ultimoCargoLista_valido() {
        String[] lista = cargos.obtenerLista();
        assertTrue(lista.length > 0);
        String ultimo = lista[lista.length - 1];
        assertTrue(EmpleadoValidador.validarCargo(cargos, ultimo));
        assertTrue(EmpleadoValidador.validarNombre("José Díaz"));
        assertTrue(EmpleadoValidador.validarSalario(CONVENIO, CONVENIO));
    }

    // Casos no válidos (N1-N10)
    @Test
    void N1_nombreVacio() {
        assertFalse(EmpleadoValidador.validarNombre(""));
    }

    @Test
    void N2_nombreUnaPalabra() {
        assertFalse(EmpleadoValidador.validarNombre("Juan"));
    }

    @Test
    void N3_nombreSoloEspacios() {
        assertFalse(EmpleadoValidador.validarNombre("   "));
    }

    @Test
    void N4_puestoNoListado() {
        assertFalse(EmpleadoValidador.validarCargo(cargos, "Dev"));
    }

    @Test
    void N5_puestoNulo() {
        assertFalse(EmpleadoValidador.validarCargo(cargos, null));
    }

    @Test
    void N6_salarioNegativo() {
        assertFalse(EmpleadoValidador.validarSalario(-1.0, CONVENIO));
    }

    @Test
    void N7_salarioPorDebajoConvenio() {
        assertFalse(EmpleadoValidador.validarSalario(CONVENIO - 1.0, CONVENIO));
    }

    @Test
    void N8_puestoMinusculas_caseSensitive() {
        // Según implementación actual de CargosProfesionales es case-sensitive => debe fallar
        assertFalse(EmpleadoValidador.validarCargo(cargos, "desarrollador"));
    }

    @Test
    void N9_nombreNulo() {
        assertFalse(EmpleadoValidador.validarNombre(null));
    }

    @Test
    void N10_salarioNaN() {
        assertFalse(EmpleadoValidador.validarSalario(Double.NaN, CONVENIO));
    }
}
