package com.sena.clientes.repository;

import com.sena.clientes.model.Cliente;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio de acceso a datos. Spring Data JPA genera la implementación
 * (guardar, buscar, eliminar, etc.) a partir de esta interfaz.
 */
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    /**
     * Busca clientes cuyo nombre o correo contenga el texto indicado,
     * sin distinguir mayúsculas de minúsculas.
     */
    List<Cliente> findByNombreContainingIgnoreCaseOrCorreoContainingIgnoreCase(
            String nombre, String correo);
}
