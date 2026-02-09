package org.example.util;

public class Validaciones {
    public static boolean validarCedula(String cedula) {
        return cedula != null && cedula.matches("\\d{10}");
    }

    public static boolean validarEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public static boolean campoObligatorio(String valor) {
        return valor != null && !valor.trim().isEmpty();
    }
}
