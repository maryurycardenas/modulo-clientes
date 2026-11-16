package com.sena.clientes.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.sena.clientes.model.Cliente;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

/**
 * Pruebas del repositorio. @DataJpaTest usa una base de datos en memoria,
 * por lo que no afecta los datos reales del proyecto.
 */
@DataJpaTest
class ClienteRepositoryTest {

    @Autowired
    private ClienteRepository repositorio;

    @Test
    void guardaUnClienteYLeAsignaId() {
        Cliente guardado = repositorio.save(new Cliente("María Ruiz", "maria@correo.com", "3201112233"));
        assertNotNull(guardado.getId());
    }

    @Test
    void buscaPorNombreSinImportarMayusculas() {
        repositorio.save(new Cliente("María Ruiz", "maria@correo.com", "3201112233"));
        List<Cliente> resultado =
                repositorio.findByNombreContainingIgnoreCaseOrCorreoContainingIgnoreCase("MARÍA", "MARÍA");
        assertEquals(1, resultado.size());
    }

    @Test
    void eliminaUnCliente() {
        Cliente guardado = repositorio.save(new Cliente("Pedro Díaz", "pedro@correo.com", "3101234567"));
        repositorio.deleteById(guardado.getId());
        assertTrue(repositorio.findById(guardado.getId()).isEmpty());
    }
}
