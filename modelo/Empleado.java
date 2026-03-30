package com.compuwork.hr.modelo;

import com.compuwork.hr.excepciones.DatosInvalidosException;

public abstract class Empleado {
    private int idEmpleado;
    private String nombre;
    private String cargo;
    private Double salario;
    private String desempeno;

    public Empleado(int idEmpleado, String nombre, String cargo, Double salario, String desempeno) throws DatosInvalidosException {
        if (salario == null || salario < 0) throw new DatosInvalidosException("El salario no puede ser negativo.");
        if (nombre == null || nombre.isEmpty()) throw new DatosInvalidosException("El nombre es obligatorio.");
        
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
        this.desempeno = desempeno;
    }

    public String consultarInformacion() {
        return String.format("ID: %d | Nombre: %s | Cargo: %s | Salario: %.2f", idEmpleado, nombre, cargo, salario);
    }

    public abstract String consultarDesempeno();

    // Getters
    public int getIdEmpleado() { return idEmpleado; }
    public String getNombre() { return nombre; }
    public String getDesempeno() { return desempeno; }
    public String getCargo() { return cargo; }
}