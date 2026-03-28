package org.universidad.model.employee;

import org.universidad.exception.ValidationException;

/**
 * Enum que representa los turnos de trabajo de los empleados.
 * Cada turno tiene un valor asociado que puede ser utilizado para cálculos o comparaciones.
 */
public enum EmployeeShift {

    // Definición de los turnos disponibles con sus respectivos valores
    MORNING("DIURNO"),
    NIGHT("NOCTURNO");

    // Atributo que almacena el valor asociado a cada turno
    private final String value;


    /**
     * Metodo estático que convierte una cadena de texto en un valor del enum EmployeeShift.
     * @param value La cadena de texto que representa el turno (por ejemplo, "DIURNO" o "NOCTURNO").
     * @return El valor correspondiente del enum EmployeeShift.
     * @throws ValidationException Si la cadena no coincide con ningún turno válido.
     */
    public static  EmployeeShift fromValue(String value) {
        for (EmployeeShift shift : EmployeeShift.values()) {
            if (shift.value.equalsIgnoreCase(value)) {
                return shift;
            }
        }
        throw new ValidationException("Turno no válido: " + value);
    }

    // Constructor privado para inicializar el valor de cada turno
    EmployeeShift(String value) {
        this.value = value;
    }

    // Metodo getter para obtener el valor asociado a cada turno
    public String getValue() { return value;}
}
