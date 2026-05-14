package com.institucion.util;

public class Validador {

    public static boolean validarNota(double nota) {
        return nota >= 0 && nota <= 5;
    }
}