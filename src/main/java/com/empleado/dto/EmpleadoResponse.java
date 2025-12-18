package com.empleado.dto;

import com.empleado.model.Empleado;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public class EmpleadoResponse {
    
    // Datos del empleado original
    private String nombres;
    private String apellidos;
    private String tipoDocumento;
    private String numeroDocumento;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaNacimiento;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaVinculacion;
    private String cargo;
    private Double salario;
    
    // Campos calculados
    private TiempoEdad edad;
    private TiempoEdad tiempoVinculacion;
    
    // Clase interna para representar tiempo en años, meses y días
    public static class TiempoEdad {
        private int lapsoAnual;
        private int meses;
        private int dias;
        
        public TiempoEdad() {}
        
        public TiempoEdad(int lapsoAnual, int meses, int dias) {
            this.lapsoAnual = lapsoAnual;
            this.meses = meses;
            this.dias = dias;
        }
        
        public int getLapsoAnual() {
            return lapsoAnual;
        }
        
        public void setLapsoAnual(int lapsoAnual) {
            this.lapsoAnual = lapsoAnual;
        }
        
        public int getMeses() {
            return meses;
        }
        
        public void setMeses(int meses) {
            this.meses = meses;
        }
        
        public int getDias() {
            return dias;
        }
        
        public void setDias(int dias) {
            this.dias = dias;
        }
    }

    public EmpleadoResponse() {
    }

    // Constructor desde entidad Empleado
    public EmpleadoResponse(Empleado empleado, TiempoEdad edad, TiempoEdad tiempoVinculacion) {
        this.nombres = empleado.getNombres();
        this.apellidos = empleado.getApellidos();
        this.tipoDocumento = empleado.getTipoDocumento();
        this.numeroDocumento = empleado.getNumeroDocumento();
        this.fechaNacimiento = empleado.getFechaNacimiento();
        this.fechaVinculacion = empleado.getFechaVinculacion();
        this.cargo = empleado.getCargo();
        this.salario = empleado.getSalario();
        this.edad = edad;
        this.tiempoVinculacion = tiempoVinculacion;
    }
    
    // Constructor para crear response sin cálculos (para casos de error)
    public EmpleadoResponse(String nombres, String apellidos, String tipoDocumento, 
                           String numeroDocumento, LocalDate fechaNacimiento,
                           LocalDate fechaVinculacion, String cargo, Double salario) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaVinculacion = fechaVinculacion;
        this.cargo = cargo;
        this.salario = salario;
    }
    
    // Getters y Setters
    public String getNombres() {
        return nombres;
    }
    
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    
    public String getApellidos() {
        return apellidos;
    }
    
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    
    public String getTipoDocumento() {
        return tipoDocumento;
    }
    
    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
    
    public String getNumeroDocumento() {
        return numeroDocumento;
    }
    
    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }
    
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public LocalDate getFechaVinculacion() {
        return fechaVinculacion;
    }
    
    public void setFechaVinculacion(LocalDate fechaVinculacion) {
        this.fechaVinculacion = fechaVinculacion;
    }
    
    public String getCargo() {
        return cargo;
    }
    
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    public Double getSalario() {
        return salario;
    }
    
    public void setSalario(Double salario) {
        this.salario = salario;
    }
    
    public TiempoEdad getEdad() {
        return edad;
    }
    
    public void setEdad(TiempoEdad edad) {
        this.edad = edad;
    }
    
    public TiempoEdad getTiempoVinculacion() {
        return tiempoVinculacion;
    }
    
    public void setTiempoVinculacion(TiempoEdad tiempoVinculacion) {
        this.tiempoVinculacion = tiempoVinculacion;
    }
}