package com.compuwork.hr.modelo;

import com.compuwork.hr.excepciones.OperacionInvalidaException;
import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private String nombreDepartamento;
    private List<Empleado> empleados;

    public Departamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
        this.empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado e) throws OperacionInvalidaException {
        if (e == null) throw new OperacionInvalidaException("Empleado nulo.");
        if (empleados.contains(e)) throw new OperacionInvalidaException("El empleado ya está en el departamento.");
        empleados.add(e);
        System.out.println(" Empleado asignado: " + e.getNombre());
    }

    public void eliminarEmpleado(Empleado e) throws OperacionInvalidaException {
        if (!empleados.remove(e)) {
            throw new OperacionInvalidaException("El empleado no pertenece a este departamento.");
        }
        System.out.println("❌ Empleado removido: " + e.getNombre());
    }

    public void listarEmpleados() {
        System.out.println("\n--- Empleados en " + nombreDepartamento + " ---");
        empleados.forEach(emp -> System.out.println(" - " + emp.consultarInformacion()));
    }

    public String getNombreDepartamento() { return nombreDepartamento; }
    public List<Empleado> getEmpleados() { return empleados; }
}