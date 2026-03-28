package org.universidad.controller;

import org.universidad.exception.ValidationException;

// Métodos de validación para entradas de usuario
public class ControllerUtilities {


    /**
     * Valida que la entrada no sea nula ni vacía. Si es válida, devuelve la cadena recortada.
     * @param input La cadena de entrada a validar
     * @param fieldName El nombre del campo para mensajes de error
     * @return La cadena de entrada recortada si es válida
     */
    public static String validateString(String input, String fieldName) {
        if (input == null || input.trim().isEmpty()) {
            throw  new ValidationException("El campo no puede estar vacío");
        }
        return input.trim();
    }

    /**
     * Valida que la entrada sea un número de punto flotante válido. Si es válida, devuelve el valor como double.
     * @param input La cadena de entrada a validar
     * @param fieldName El nombre del campo para mensajes de error
     * @return El valor de la entrada como double si es válido
     */
    public static double validateDouble(String input, String fieldName) {
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            throw new ValidationException("El campo " + fieldName + " debe ser un número válido.");
        }
    }

    /**
     * Valida que la entrada sea un número entero válido. Si es válida, devuelve el valor como int.
     * @param input La cadena de entrada a validar
     * @param fieldName El nombre del campo para mensajes de error
     * @return El valor de la entrada como int si es válido
     */
    public static  int validateInt(String input, String fieldName) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new ValidationException("El campo " + fieldName + " debe ser un número entero válido.");
        }
    }

    /**
     * Valida que la entrada sea un número entero largo válido. Si es válida, devuelve el valor como long.
     * @param input La cadena de entrada a validar
     * @param fieldName El nombre del campo para mensajes de error
     * @return El valor de la entrada como long si es válido
     */
    public static long validateLong(String input, String fieldName) {
        try {
            return Long.parseLong(input);
        } catch (NumberFormatException e) {
            throw new ValidationException("El campo " + fieldName + " debe ser un número entero válido.");
        }
    }
}
