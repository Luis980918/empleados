package com.empleado.controller;

import com.empleado.dto.EmpleadoResponse;
import com.empleado.service.CalculoService;
import com.empleado.service.SoapIntegrationService;
import com.empleado.service.ValidacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/empleados")
@CrossOrigin(origins = "*")
public class EmpleadoController {
    
    @Autowired
    private ValidacionService validacionService;
    
    @Autowired
    private CalculoService calculoService;
    
    @Autowired
    private SoapIntegrationService soapIntegrationService;
    
    /**
     * Endpoint GET para recibir datos del empleado
     */
    @GetMapping("/registrar")
    public ResponseEntity<?> registrarEmpleado(
            @RequestParam(required = false) String nombres,
            @RequestParam(required = false) String apellidos,
            @RequestParam(required = false) String tipoDocumento,
            @RequestParam(required = false) String numeroDocumento,
            @RequestParam(required = false) String fechaNacimiento,
            @RequestParam(required = false) String fechaVinculacion,
            @RequestParam(required = false) String cargo,
            @RequestParam(required = false) String salario) {
        
        try {
            // Validar todos los datos de entrada
            List<String> errores = validacionService.validarTodosLosDatos(
                    nombres, apellidos, tipoDocumento, numeroDocumento,
                    fechaNacimiento, fechaVinculacion, cargo, salario
            );
            
            // Si hay errores de validación, retornar respuesta de error
            if (!errores.isEmpty()) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("message", "Error de validación");
                errorResponse.put("errors", errores);
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
            }
            
            // Validaciones adicionales de fechas lógicas
            if (!calculoService.esFechaNacimientoValida(fechaNacimiento)) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("message", "La fecha de nacimiento no puede ser posterior a la fecha actual");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
            }
            
            if (!calculoService.esFechaVinculacionValida(fechaVinculacion)) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("message", "La fecha de vinculación no puede ser posterior a la fecha actual");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
            }
            
            // Convertir salario a Double
            Double salarioDouble = Double.parseDouble(salario);
            
            // Calcular edad y tiempo de vinculación
            EmpleadoResponse.TiempoEdad edad = calculoService.calcularEdad(fechaNacimiento);
            EmpleadoResponse.TiempoEdad tiempoVinculacion = calculoService.calcularTiempoVinculacion(fechaVinculacion);
            
            // Crear objeto empleado para la respuesta
            EmpleadoResponse empleadoResponse = new EmpleadoResponse();
            empleadoResponse.setNombres(nombres);
            empleadoResponse.setApellidos(apellidos);
            empleadoResponse.setTipoDocumento(tipoDocumento);
            empleadoResponse.setNumeroDocumento(numeroDocumento);
            empleadoResponse.setFechaNacimiento(java.time.LocalDate.parse(fechaNacimiento));
            empleadoResponse.setFechaVinculacion(java.time.LocalDate.parse(fechaVinculacion));
            empleadoResponse.setCargo(cargo);
            empleadoResponse.setSalario(salarioDouble);
            empleadoResponse.setEdad(edad);
            empleadoResponse.setTiempoVinculacion(tiempoVinculacion);
            
            // Invocar servicio SOAP para guardar en base de datos
            String resultadoSoap = soapIntegrationService.guardarEmpleadoEnBaseDatos(
                    nombres, apellidos, tipoDocumento, numeroDocumento,
                    fechaNacimiento, fechaVinculacion, cargo, salarioDouble
            );
            
            // Preparar respuesta final
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Empleado procesado exitosamente");
            response.put("empleado", empleadoResponse);
            response.put("soapResult", resultadoSoap);
            
            return ResponseEntity.ok(response);
            
        } catch (NumberFormatException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "El salario debe ser un número válido");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
            
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Error interno del servidor: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    /**
     * Endpoint de salud para verificar el estado del servicio
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Servicio de empleados funcionando correctamente");
        return ResponseEntity.ok(response);
    }
    
    /**
     * Endpoint para probar el servicio SOAP
     */
    @GetMapping("/test-soap")
    public ResponseEntity<?> testSoapService(
            @RequestParam String nombres,
            @RequestParam String apellidos,
            @RequestParam String tipoDocumento,
            @RequestParam String numeroDocumento,
            @RequestParam String fechaNacimiento,
            @RequestParam String fechaVinculacion,
            @RequestParam String cargo,
            @RequestParam Double salario) {
        
        try {
            String resultado = soapIntegrationService.guardarEmpleadoEnBaseDatos(
                    nombres, apellidos, tipoDocumento, numeroDocumento,
                    fechaNacimiento, fechaVinculacion, cargo, salario
            );
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("soapResult", resultado);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Error al probar servicio SOAP: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}