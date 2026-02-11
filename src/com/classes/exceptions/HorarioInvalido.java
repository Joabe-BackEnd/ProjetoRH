package com.classes.exceptions;

public class HorarioInvalido extends RuntimeException {
    public HorarioInvalido(String message) {
        super(message);
    }
}
