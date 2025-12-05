package com.taskflow.util;

import org.springframework.util.StringUtils;

import java.util.regex.Pattern;

public class ValidationUtils {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    /**
     * Verifica que un string no sea nulo ni vacío.
     */
    public static boolean isNullOrEmpty(String value) {
        return !StringUtils.hasText(value);
    }

    /**
     * Valida formato de email básico.
     */
    public static boolean isValidEmail(String email) {
        if (isNullOrEmpty(email)) return false;
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Verifica longitud mínima.
     */
    public static boolean hasMinLength(String value, int min) {
        return value != null && value.length() >= min;
    }

    /**
     * Verifica longitud máxima.
     */
    public static boolean hasMaxLength(String value, int max) {
        return value != null && value.length() <= max;
    }
}
