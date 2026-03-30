package com.compuwork.hr.modelo;

import com.compuwork.hr.excepciones.DatosInvalidosException;
import java.time.LocalDate;

public class EmpleadoTemporal extends Empleado {
    private LocalDate fechaIngreso;
    private LocalDate fechaFin;

    public EmpleadoTemporal(int idEmpleado, String nombre, String cargo, Double salario, String desempeno, LocalDate fechaIngreso, LocalDate fechaFin) throws DatosInvalidosException {
        super(idEmpleado, nombre, cargo, salario, desempeno);
        if (fechaFin.isBefore(fechaIngreso)) throw new DatosInvalidosException("Fecha de fin errónea.");
        this.fechaIngreso = fechaIngreso;
        this.fechaFin = fechaFin;
    }

    @Override
    public String consultarDesempeno() {
        return "[Temporal - Fin: " + fechaFin + "] Desempeño: " + getDesempeno();
    }
}
