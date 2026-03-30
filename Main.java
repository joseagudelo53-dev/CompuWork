package com.compuwork.hr;

import com.compuwork.hr.control.Administrador;
import com.compuwork.hr.excepciones.*;
import com.compuwork.hr.modelo.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== COMPUWORK HR SYSTEM ===");
        Administrador admin = new Administrador();

        try {
            // 1. Creación de Entidades
            Departamento deptoDev = new Departamento("Desarrollo de Software");
            admin.gestionarDepartamentos(deptoDev);

            EmpleadoPermanente emp1 = new EmpleadoPermanente(101, "Jose Agudelo", "Arquitecta Cloud", 5000.0, "Excelente", "Indefinido");
            EmpleadoTemporal emp2 = new EmpleadoTemporal(102, "Kevin Rosario", "QA Tester", 2000.0, "En progreso", LocalDate.now(), LocalDate.now().plusMonths(6));
            
            admin.gestionarEmpleado(emp1);
            admin.gestionarEmpleado(emp2);

            // 2. Operación Crítica: Asignación
            deptoDev.agregarEmpleado(emp1);
            deptoDev.agregarEmpleado(emp2);
            deptoDev.listarEmpleados();

            // 3. Operación Crítica: Reportes
            Reporte reporteTrimestral = admin.generarReporte("Evaluación Q1");
            reporteTrimestral.generarReporte(deptoDev);
            reporteTrimestral.generarReporte(emp1);

            // 4. Forzando Excepción Controlada
            System.out.println("\n--- SIMULANDO ERROR DE SEGURIDAD ---");
            deptoDev.agregarEmpleado(emp1); // Intento de duplicado

        } catch (DatosInvalidosException | OperacionInvalidaException e) {
            System.err.println(" ALERTA DE SISTEMA: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(" ERROR CRÍTICO: " + e.getMessage());
        }
    }
}