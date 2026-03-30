package com.compuwork.hr.control;

import com.compuwork.hr.modelo.*;

public class Administrador {
    
    public void gestionarEmpleado(Empleado e) {
        System.out.println("⚙️ Administrador: Gestionando empleado global -> " + e.getNombre());
    }

    public void gestionarDepartamentos(Departamento d) {
        System.out.println("⚙️ Administrador: Gestionando departamento -> " + d.getNombreDepartamento());
    }

    public Reporte generarReporte(String contenido) {
        System.out.println("⚙️ Administrador: Creando nueva instancia de reporte...");
        return new Reporte(contenido);
    }
}