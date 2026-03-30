package com.compuwork.hr.excepciones;

// Para operaciones críticas (ej. asignar alguien que ya existe o reportes fallidos)
public class OperacionInvalidaException extends RRHHException {
    public OperacionInvalidaException(String mensaje) { super(mensaje); }
}