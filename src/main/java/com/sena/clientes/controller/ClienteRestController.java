package com.sena.clientes.controller;

import com.sena.clientes.model.Cliente;
import com.sena.clientes.service.ClienteService;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST del módulo de clientes. La consume el front-end en React.
 * Devuelve JSON (no vistas HTML) y reutiliza el mismo servicio del controlador web.
 */
@RestController
@RequestMapping("/api/clientes")
public class ClienteRestController {

    private final ClienteService servicio;

    public ClienteRestController(ClienteService servicio) {
        this.servicio = servicio;
    }

    /** GET /api/clientes?q=texto : lista (y filtra) los clientes. */
    @GetMapping
    public List<Cliente> listar(@RequestParam(required = false) String q) {
        return servicio.listar(q);
    }

    /** GET /api/clientes/{id} : consulta un cliente. */
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> consultar(@PathVariable Long id) {
        return servicio.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** POST /api/clientes : crea un cliente nuevo. */
    @PostMapping
    public ResponseEntity<Cliente> crear(@Valid @RequestBody Cliente cliente) {
        cliente.setId(null); // garantiza que se cree uno nuevo
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.guardar(cliente));
    }

    /** PUT /api/clientes/{id} : actualiza un cliente existente. */
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id,
                                              @Valid @RequestBody Cliente cliente) {
        return servicio.buscarPorId(id)
                .map(existente -> {
                    cliente.setId(id);
                    return ResponseEntity.ok(servicio.guardar(cliente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /** DELETE /api/clientes/{id} : elimina un cliente. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    /** Si una validación falla, responde 400 con {campo: mensaje}. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> manejarValidacion(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> errores.put(e.getField(), e.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errores);
    }
}
