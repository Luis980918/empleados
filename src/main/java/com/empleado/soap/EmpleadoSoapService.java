package com.empleado.soap;

import com.empleado.model.Empleado;
import com.empleado.repository.EmpleadoRepository;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
@WebService(serviceName = "EmpleadoService")
public class EmpleadoSoapService {
    
    @Autowired
    private EmpleadoRepository empleadoRepository;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    
    /**
     * Método SOAP para guardar empleado en la base de datos
     */
    @WebMethod(operationName = "guardarEmpleado")
    public String guardarEmpleado(@WebParam(name = "nombres") String nombres,
                                 @WebParam(name = "apellidos") String apellidos,
                                 @WebParam(name = "tipoDocumento") String tipoDocumento,
                                 @WebParam(name = "numeroDocumento") String numeroDocumento,
                                 @WebParam(name = "fechaNacimiento") String fechaNacimiento,
                                 @WebParam(name = "fechaVinculacion") String fechaVinculacion,
                                 @WebParam(name = "cargo") String cargo,
                                 @WebParam(name = "salario") Double salario) {
        
        try {
            // Verificar si ya existe un empleado con el mismo número de documento
            if (empleadoRepository.existsByNumeroDocumento(numeroDocumento)) {
                return "ERROR: Ya existe un empleado con el número de documento: " + numeroDocumento;
            }
            
            // Crear entidad Empleado
            Empleado empleado = new Empleado();
            empleado.setNombres(nombres);
            empleado.setApellidos(apellidos);
            empleado.setTipoDocumento(tipoDocumento);
            empleado.setNumeroDocumento(numeroDocumento);
            empleado.setFechaNacimiento(LocalDate.parse(fechaNacimiento, DATE_FORMATTER));
            empleado.setFechaVinculacion(LocalDate.parse(fechaVinculacion, DATE_FORMATTER));
            empleado.setCargo(cargo);
            empleado.setSalario(salario);
            
            // Guardar en la base de datos
            Empleado empleadoGuardado = empleadoRepository.save(empleado);
            
            return "SUCCESS: Empleado guardado exitosamente con ID: " + empleadoGuardado.getId();
            
        } catch (Exception e) {
            return "ERROR: Fallo al guardar empleado - " + e.getMessage();
        }
    }
    
    /**
     * Método SOAP para buscar empleado por número de documento
     */
    @WebMethod(operationName = "buscarEmpleado")
    public String buscarEmpleado(@WebParam(name = "numeroDocumento") String numeroDocumento) {
        try {
            Empleado empleado = empleadoRepository.findByNumeroDocumento(numeroDocumento);
            
            if (empleado == null) {
                return "NOT_FOUND: No se encontró empleado con número de documento: " + numeroDocumento;
            }
            
            return String.format("FOUND: ID=%d, Nombre=%s %s, Cargo=%s, Salario=%.2f",
                    empleado.getId(),
                    empleado.getNombres(),
                    empleado.getApellidos(),
                    empleado.getCargo(),
                    empleado.getSalario());
                    
        } catch (Exception e) {
            return "ERROR: Fallo al buscar empleado - " + e.getMessage();
        }
    }
    
    /**
     * Método SOAP para eliminar empleado por número de documento
     */
    @WebMethod(operationName = "eliminarEmpleado")
    public String eliminarEmpleado(@WebParam(name = "numeroDocumento") String numeroDocumento) {
        try {
            Empleado empleado = empleadoRepository.findByNumeroDocumento(numeroDocumento);
            
            if (empleado == null) {
                return "NOT_FOUND: No se encontró empleado con número de documento: " + numeroDocumento;
            }
            
            empleadoRepository.delete(empleado);
            return "SUCCESS: Empleado eliminado exitosamente";
            
        } catch (Exception e) {
            return "ERROR: Fallo al eliminar empleado - " + e.getMessage();
        }
    }
}