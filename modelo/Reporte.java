package com.compuwork.hr.modelo;

import com.compuwork.hr.excepciones.OperacionInvalidaException;
import java.time.LocalDate;

public class Reporte {
    private String contenido;
    private LocalDate fechaGeneracion;

    public Reporte(String contenido) {
        this.contenido = contenido;
        this.fechaGeneracion = LocalDate.now();
    }

    public void generarReporte(Departamento d) throws OperacionInvalidaException {
        if (d == null || d.getEmpleados().isEmpty()) {
            throw new OperacionInvalidaException("No se puede generar reporte de un departamento vacío o nulo.");
        }
        System.out.println("\n📊 REPORTE DEPARTAMENTO: " + d.getNombreDepartamento() + " | Fecha: " + fechaGeneracion);
        System.out.println("Resumen: " + contenido);
        for (Empleado emp : d.getEmpleados()) {
            System.out.println(" -> " + emp.getNombre() + ": " + emp.consultarDesempeno());
        }
    }

    public void generarReporte(Empleado e) throws OperacionInvalidaException {
        if (e == null) throw new OperacionInvalidaException("Empleado nulo para el reporte.");
        System.out.println("\n👤 REPORTE INDIVIDUAL: " + e.getNombre() + " | Fecha: " + fechaGeneracion);
        System.out.println("Resumen: " + contenido);
        System.out.println("Métrica: " + e.consultarDesempeno());
    }
}