package com.empleado.repository;

import com.empleado.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    
    // Buscar empleado por número de documento (único)
    Empleado findByNumeroDocumento(String numeroDocumento);
    
    // Verificar si existe un empleado con el número de documento
    boolean existsByNumeroDocumento(String numeroDocumento);
}