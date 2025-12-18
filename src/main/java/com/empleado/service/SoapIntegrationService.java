package com.empleado.service;

import com.empleado.soap.EmpleadoSoapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.format.DateTimeFormatter;

@Service
public class SoapIntegrationService {
    
    @Autowired
    private EmpleadoSoapService empleadoSoapService;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    
    /**
     * Método para integrar con el servicio SOAP y guardar empleado en base de datos
     */
    public String guardarEmpleadoEnBaseDatos(String nombres, String apellidos,
                                           String tipoDocumento, String numeroDocumento,
                                           String fechaNacimiento, String fechaVinculacion,
                                           String cargo, Double salario) {
        try {
            // Convertir LocalDate a String si es necesario
            String fechaNacimientoStr = fechaNacimiento instanceof String ? 
                (String) fechaNacimiento : fechaNacimiento.toString();
            String fechaVinculacionStr = fechaVinculacion instanceof String ? 
                (String) fechaVinculacion : fechaVinculacion.toString();
            
            // Llamar al servicio SOAP
            String resultado = empleadoSoapService.guardarEmpleado(
                    nombres,
                    apellidos,
                    tipoDocumento,
                    numeroDocumento,
                    fechaNacimientoStr,
                    fechaVinculacionStr,
                    cargo,
                    salario
            );
            
            return resultado;
            
        } catch (Exception e) {
            return "ERROR: Fallo en la integración SOAP - " + e.getMessage();
        }
    }
}