package com.sena.clientes.service;

import com.sena.clientes.model.Cliente;
import com.sena.clientes.repository.ClienteRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Lógica de negocio del módulo de clientes.
 * Separa el controlador (web) del repositorio (datos).
 */
@Service
public class ClienteService {

    private final ClienteRepository repositorio;

    public ClienteService(ClienteRepository repositorio) {
        this.repositorio = repositorio;
    }

    /** Devuelve todos los clientes, o los que coincidan con el texto de búsqueda. */
    public List<Cliente> listar(String texto) {
        if (texto == null || texto.isBlank()) {
            return repositorio.findAll();
        }
        String filtro = texto.trim();
        return repositorio.findByNombreContainingIgnoreCaseOrCorreoContainingIgnoreCase(filtro, filtro);
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return repositorio.findById(id);
    }

    /** Crea el cliente si no tiene id; si ya tiene, lo actualiza. */
    public Cliente guardar(Cliente cliente) {
        return repositorio.save(cliente);
    }

    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
}
