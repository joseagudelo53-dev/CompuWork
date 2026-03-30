package com.compuwork.hr.modelo;

import com.compuwork.hr.excepciones.DatosInvalidosException;

public class EmpleadoPermanente extends Empleado {
    private String tipoContrato;

    public EmpleadoPermanente(int idEmpleado, String nombre, String cargo, Double salario, String desempeno, String tipoContrato) throws DatosInvalidosException {
        super(idEmpleado, nombre, cargo, salario, desempeno);
        this.tipoContrato = tipoContrato;
    }

    @Override
    public String consultarDesempeno() {
        return "[Permanente - " + tipoContrato + "] Desempeño: " + getDesempeno();
    }
}