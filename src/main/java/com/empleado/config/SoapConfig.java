package com.empleado.config;

import com.empleado.soap.EmpleadoSoapService;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SoapConfig {
    
    @Autowired
    private Bus bus;
    
    @Autowired
    private EmpleadoSoapService empleadoSoapService;
    
    @Bean
    public Endpoint empleadoEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, empleadoSoapService);
        endpoint.publish("/EmpleadoService");
        return endpoint;
    }
}