# Testing — Análisis de caja negra para Empleado

Breve: validación de los tres atributos de Empleado según criterios del solicitante:
- Nombre: no vacío y más de una palabra.
- Puesto: debe existir en CargosProfesionales (uso de CargosProfesionales.esValido()).
- Salario: proporcionado, no negativo y no inferior a CONVENIO_MINIMO (definir valor en el proyecto).

---

## 1) Análisis de parámetros (particiones de equivalencia y valores frontera)

| Parámetro | Dominio | Particiones válidas | Particiones no válidas | Valores frontera relevantes |
|---|---:|---|---|---|
| Nombre | Cadenas de texto | Texto con ≥ 2 palabras (p.ej. "Juan Pérez") | Vacío, null, una sola palabra, solo espacios | "A B" (mínimo 2 palabras), cadenas con espacios externos |
| Puesto | Cadenas que representan cargos | Cadenas presentes en CargosProfesionales (Constantes.CARGO_...) | Cadenas no listadas, null, vacío, distinta capitalización si no normalizada | Igual que primer elemento, última posición de la lista |
| Salario | Número real | Número >= CONVENIO_MINIMO y >= 0 | Null, NaN, infinito, negativo, < CONVENIO_MINIMO | salario == CONVENIO_MINIMO, 0 (si convenio=0) |

---

## 2) Casos de prueba válidos (deben aceptarse)

| ID | Nombre | Puesto | Salario | Resultado esperado | Observación |
|---:|---|---|---:|---|---|
| V1 | "Juan Pérez" | Constantes.CARGO_DESARROLLADOR | CONVENIO_MINIMO | Aceptar (crear empleado) | caso base mínimo válido |
| V2 | "María López" | Constantes.CARGO_DISENADORA | CONVENIO_MINIMO + 100 | Aceptar | salario por encima del convenio |
| V3 | "Ana María Gómez" | Constantes.CARGO_GERENTE | CONVENIO_MINIMO * 2 | Aceptar | nombre con más de 2 palabras |
| V4 | "A B" | Constantes.CARGO_DESARROLLADOR | CONVENIO_MINIMO | Aceptar | frontera mínima de nombre (2 palabras muy cortas) |
| V5 | "José Díaz" | último cargo válido en CargosProfesionales | CONVENIO_MINIMO | Aceptar | prueba con cargo en posición final de la lista |

---

## 3) Casos de prueba no válidos (deben rechazarse con el error correspondiente)

| ID | Nombre | Puesto | Salario | Resultado esperado | Motivo del fallo |
|---:|---|---|---:|---|---|
| N1 | "" | Constantes.CARGO_DESARROLLADOR | CONVENIO_MINIMO | Rechazar | Nombre vacío |
| N2 | "Juan" | Constantes.CARGO_DESARROLLADOR | CONVENIO_MINIMO | Rechazar | Nombre de una sola palabra |
| N3 | "   " | Constantes.CARGO_GERENTE | CONVENIO_MINIMO | Rechazar | Nombre solo espacios |
| N4 | "Juan Pérez" | "Dev" | CONVENIO_MINIMO | Rechazar | Puesto no listado en CargosProfesionales |
| N5 | "Juan Pérez" | null | CONVENIO_MINIMO | Rechazar | Puesto nulo |
| N6 | "Ana Gómez" | Constantes.CARGO_DISENADORA | -1.0 | Rechazar | Salario negativo |
| N7 | "Ana Gómez" | Constantes.CARGO_DISENADORA | CONVENIO_MINIMO - 1 | Rechazar | Salario por debajo del convenio |
| N8 | "Pedro Ruiz" | "desarrollador" (minus.) | CONVENIO_MINIMO | Rechazar/Depende | Fallo si la validación es case-sensitive; documentar normalización |
| N9 | null | Constantes.CARGO_GERENTE | CONVENIO_MINIMO | Rechazar | Nombre nulo |
| N10 | "José Díaz" | Constantes.CARGO_GERENTE | Double.NaN | Rechazar | Salario no numérico válido |

---

Notas finales:
- Definir y documentar el valor de CONVENIO_MINIMO en el proyecto para ejecutar los casos.
- Recomendar normalizar mayúsculas/minúsculas en validación de cargos o forzar selección desde CargosProfesionales (evita entradas libres).
- Para automatización: implementar EmpleadoValidador con métodos validarNombre, validarCargo, validarSalario y añadir tests unitarios JUnit usando los casos anteriores
# Gestión de Empleados — Proyecto

Resumen
- Proyecto de ejemplo para gestionar empleados en Java.
- Separación en clases: modelo (Empleado), gestión de lista (Empleados), aplicación principal (SistemaGestionEmpleados), catálogo de cargos (CargosProfesionales), constantes de interfaz (Constantes) y validación (EmpleadoValidador).
- Incluye pruebas unitarias JUnit 5 y un documento de testing (TESTING.MD).

Autoría y versión
- Autor: Fausto (repositorio local)
- Mantenimiento: equipo/autor local
- Versión: 1.0

Estructura de ficheros clave
- Empleado.java — clase modelo con atributos privados (nombre, puesto, salario) y sus getters/setters.
- Empleados.java — clase que contiene la lista (atributo `lista`) y métodos: darAltaEmpleado(...), aumentarSalario(...), mostrarListado().
- SistemaGestionEmpleados.java — clase con método main que usa Empleados para el flujo de la aplicación.
- CargosProfesionales.java — lista centralizada de cargos válidos y utilidades de consulta.
- Constantes.java — textos y cadenas fijas de la UI como constantes para facilitar traducciones y cambios.
- EmpleadoValidador.java — validaciones de nombre, puesto y salario (utilizable desde darAltaEmpleado).
- EmpleadoValidadorTest.java — tests JUnit 5 que cubren casos válidos e inválidos según TESTING.MD.
- TESTING.MD — análisis de caja negra con tablas de parámetros, casos válidos y no válidos.

Descripción breve del comportamiento
- Alta de empleados: se debe usar Empleados.darAltaEmpleado(nombre, puesto, salario). El puesto debería pertenecer a CargosProfesionales para evitar errores de entrada libre.
- Aumento salarial: Empleados.aumentarSalario(porcentaje) aplica el incremento a todos los empleados dados de alta.
- Salida por consola: textos mostrados usan Constantes.* (MSG_INTRO_PORCENTAJE, TITULO_LISTA, etc.).

Cómo compilar y ejecutar (Windows, línea de comandos)
1. Compilar:
   javac -d out *.java
2. Ejecutar la aplicación:
   java -cp out SistemaGestionEmpleados

Nota: si se usa un IDE (Visual Studio Code, IntelliJ, Eclipse), importar el proyecto como proyecto Java y ejecutar desde el IDE.

Ejecutar tests JUnit 5
- Recomendado: usar Maven o Gradle.
- Alternativa: ejecutar los tests desde el IDE (soporte integrado para JUnit 5).
- Si se configura con Maven, añadir dependencias JUnit 5 en pom.xml y ejecutar:
  mvn test

Políticas y convenciones
- Textos fijos y "magic strings" están centralizados en Constantes.java.
- Cargos válidos centralizados en CargosProfesionales.java; evitar entrada libre para puestos.
- Validaciones: nombre debe contener al menos dos palabras, puesto debe ser válido según CargosProfesionales, salario debe ser numérico, no negativo y respetar umbral de convenio (definir CONVENIO_MINIMO en el proyecto si se requiere en tiempo de ejecución).

Documentación adicional
- TESTING.MD contiene el análisis de caja negra y la matriz de casos de prueba usados para los tests unitarios.
- Para modificar los mensajes o idiomas, editar Constantes.java.
- Para añadir/editar cargos válidos, editar CargosProfesionales.java.

Contacto y mantenimiento
- Actualizar versión en este README cuando se hagan cambios importantes.
- Incluir notas de migración en un fichero CHANGELOG.md si se planifican versiones posteriores.

