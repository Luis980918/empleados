package com.empleado.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ValidacionService {
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    
    /**
     * Valida que todos los campos requeridos no estén vacíos o nulos
     */
    public List<String> validarCamposObligatorios(String nombres, String apellidos, 
                                                  String tipoDocumento, String numeroDocumento,
                                                  String fechaNacimiento, String fechaVinculacion,
                                                  String cargo, String salario) {
        List<String> errores = new ArrayList<>();
        
        if (nombres == null || nombres.trim().isEmpty()) {
            errores.add("Los nombres son obligatorios");
        }
        
        if (apellidos == null || apellidos.trim().isEmpty()) {
            errores.add("Los apellidos son obligatorios");
        }
        
        if (tipoDocumento == null || tipoDocumento.trim().isEmpty()) {
            errores.add("El tipo de documento es obligatorio");
        }
        
        if (numeroDocumento == null || numeroDocumento.trim().isEmpty()) {
            errores.add("El número de documento es obligatorio");
        }
        
        if (fechaNacimiento == null || fechaNacimiento.trim().isEmpty()) {
            errores.add("La fecha de nacimiento es obligatoria");
        }
        
        if (fechaVinculacion == null || fechaVinculacion.trim().isEmpty()) {
            errores.add("La fecha de vinculación es obligatoria");
        }
        
        if (cargo == null || cargo.trim().isEmpty()) {
            errores.add("El cargo es obligatorio");
        }
        
        if (salario == null || salario.trim().isEmpty()) {
            errores.add("El salario es obligatorio");
        }
        
        return errores;
    }
    
    /**
     * Valida el formato de las fechas
     */
    public List<String> validarFormatoFechas(String fechaNacimiento, String fechaVinculacion) {
        List<String> errores = new ArrayList<>();
        
        // Validar fecha de nacimiento
        if (!esFechaValida(fechaNacimiento)) {
            errores.add("La fecha de nacimiento debe tener el formato yyyy-MM-dd");
        }
        
        // Validar fecha de vinculación
        if (!esFechaValida(fechaVinculacion)) {
            errores.add("La fecha de vinculación debe tener el formato yyyy-MM-dd");
        }
        
        return errores;
    }
    
    /**
     * Valida que una fecha tenga el formato correcto
     */
    private boolean esFechaValida(String fecha) {
        try {
            LocalDate.parse(fecha, DATE_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    
    /**
     * Valida que el empleado sea mayor de edad (18 años o más)
     */
    public List<String> validarMayorEdad(String fechaNacimientoStr) {
        List<String> errores = new ArrayList<>();
        
        try {
            LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoStr, DATE_FORMATTER);
            LocalDate fechaActual = LocalDate.now();
            
            // Calcular edad
            int edad = calcularEdad(fechaNacimiento, fechaActual);
            
            if (edad < 18) {
                errores.add("El empleado debe ser mayor de edad (18 años o más)");
            }
            
        } catch (DateTimeParseException e) {
            errores.add("Error al validar la edad: formato de fecha inválido");
        }
        
        return errores;
    }
    
    /**
     * Calcula la edad en años
     */
    private int calcularEdad(LocalDate fechaNacimiento, LocalDate fechaActual) {
        int edad = fechaActual.getYear() - fechaNacimiento.getYear();
        
        if (fechaActual.getDayOfYear() < fechaNacimiento.getDayOfYear()) {
            edad--;
        }
        
        return edad;
    }
    
    /**
     * Valida que el salario sea un número válido
     */
    public List<String> validarSalario(String salarioStr) {
        List<String> errores = new ArrayList<>();
        
        try {
            Double salario = Double.parseDouble(salarioStr);
            
            if (salario <= 0) {
                errores.add("El salario debe ser mayor a 0");
            }
            
        } catch (NumberFormatException e) {
            errores.add("El salario debe ser un número válido");
        }
        
        return errores;
    }
    
    /**
     * Método principal que ejecuta todas las validaciones
     */
    public List<String> validarTodosLosDatos(String nombres, String apellidos,
                                           String tipoDocumento, String numeroDocumento,
                                           String fechaNacimiento, String fechaVinculacion,
                                           String cargo, String salario) {
        List<String> todosLosErrores = new ArrayList<>();
        
        // Validar campos obligatorios
        todosLosErrores.addAll(validarCamposObligatorios(nombres, apellidos, tipoDocumento, 
                                                        numeroDocumento, fechaNacimiento, 
                                                        fechaVinculacion, cargo, salario));
        
        // Solo continuar con otras validaciones si los campos obligatorios están presentes
        if (todosLosErrores.isEmpty()) {
            // Validar formatos de fechas
            todosLosErrores.addAll(validarFormatoFechas(fechaNacimiento, fechaVinculacion));
            
            // Validar mayor de edad
            if (esFechaValida(fechaNacimiento)) {
                todosLosErrores.addAll(validarMayorEdad(fechaNacimiento));
            }
            
            // Validar salario
            todosLosErrores.addAll(validarSalario(salario));
        }
        
        return todosLosErrores;
    }
}