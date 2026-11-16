package com.sena.clientes;

import com.sena.clientes.model.Cliente;
import com.sena.clientes.repository.ClienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Clase principal de la aplicación. Arranca el servidor embebido de Spring Boot.
 */
@SpringBootApplication
public class ClientesApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientesApplication.class, args);
    }

    /**
     * Carga dos clientes de ejemplo solo si la tabla está vacía,
     * para que el módulo muestre datos la primera vez que se ejecuta.
     */
    @Bean
    CommandLineRunner cargarDatosIniciales(ClienteRepository repositorio) {
        return args -> {
            if (repositorio.count() == 0) {
                repositorio.save(new Cliente("Ana Gómez", "ana@correo.com", "3001234567"));
                repositorio.save(new Cliente("Luis Pérez", "luis@correo.com", "3109876543"));
            }
        };
    }
}
