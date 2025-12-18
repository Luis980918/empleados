package com.empleado.service;

import com.empleado.dto.EmpleadoResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

@Service
public class CalculoService {
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    
    /**
     * Calcula la edad actual del empleado en años, meses y días
     */
    public EmpleadoResponse.TiempoEdad calcularEdad(String fechaNacimientoStr) {
        try {
            LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoStr, DATE_FORMATTER);
            LocalDate fechaActual = LocalDate.now();
            
            return calcularTiempoEntreFechas(fechaNacimiento, fechaActual);
            
        } catch (Exception e) {
            // En caso de error, retornar valores por defecto
            return new EmpleadoResponse.TiempoEdad(0, 0, 0);
        }
    }
    
    /**
     * Calcula el tiempo de vinculación a la compañía en años, meses y días
     */
    public EmpleadoResponse.TiempoEdad calcularTiempoVinculacion(String fechaVinculacionStr) {
        try {
            LocalDate fechaVinculacion = LocalDate.parse(fechaVinculacionStr, DATE_FORMATTER);
            LocalDate fechaActual = LocalDate.now();
            
            return calcularTiempoEntreFechas(fechaVinculacion, fechaActual);
            
        } catch (Exception e) {
            // En caso de error, retornar valores por defecto
            return new EmpleadoResponse.TiempoEdad(0, 0, 0);
        }
    }
    
    /**
     * Calcula el tiempo entre dos fechas en años, meses y días
     */
    private EmpleadoResponse.TiempoEdad calcularTiempoEntreFechas(LocalDate fechaInicial, LocalDate fechaFinal) {
        Period periodo = Period.between(fechaInicial, fechaFinal);
        
        int lapsoAnual = periodo.getYears();
        int meses = periodo.getMonths();
        int dias = periodo.getDays();
        
        // Ajustar si los días son negativos (esto puede pasar en algunos casos edge)
        if (dias < 0) {
            meses--;
            dias += fechaInicial.lengthOfMonth();
        }
        
        // Ajustar si los meses son negativos
        if (meses < 0) {
            lapsoAnual--;
            meses += 12;
        }
        
        return new EmpleadoResponse.TiempoEdad(lapsoAnual, meses, dias);
    }
    
    /**
     * Valida que la fecha de vinculación no sea posterior a la fecha actual
     */
    public boolean esFechaVinculacionValida(String fechaVinculacionStr) {
        try {
            LocalDate fechaVinculacion = LocalDate.parse(fechaVinculacionStr, DATE_FORMATTER);
            LocalDate fechaActual = LocalDate.now();
            
            return !fechaVinculacion.isAfter(fechaActual);
            
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Valida que la fecha de nacimiento no sea posterior a la fecha actual
     */
    public boolean esFechaNacimientoValida(String fechaNacimientoStr) {
        try {
            LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoStr, DATE_FORMATTER);
            LocalDate fechaActual = LocalDate.now();
            
            return !fechaNacimiento.isAfter(fechaActual);
            
        } catch (Exception e) {
            return false;
        }
    }
}