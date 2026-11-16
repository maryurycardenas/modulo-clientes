package com.sena.clientes.controller;

import com.sena.clientes.model.Cliente;
import com.sena.clientes.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador web del módulo de clientes.
 * GET  -> consultas (listar, buscar, mostrar formularios).
 * POST -> operaciones que modifican datos (guardar, eliminar).
 */
@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private static final String VISTA_LISTA = "clientes/lista";
    private static final String VISTA_FORMULARIO = "clientes/formulario";
    private static final String REDIRIGIR_LISTA = "redirect:/clientes";

    private final ClienteService servicio;

    public ClienteController(ClienteService servicio) {
        this.servicio = servicio;
    }

    /** Muestra el listado; si llega el parámetro "q" filtra los resultados. */
    @GetMapping
    public String listar(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("clientes", servicio.listar(q));
        model.addAttribute("q", q == null ? "" : q);
        return VISTA_LISTA;
    }

    /** Muestra el formulario vacío para crear un cliente. */
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return VISTA_FORMULARIO;
    }

    /** Muestra el formulario con los datos del cliente a editar. */
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return servicio.buscarPorId(id)
                .map(cliente -> {
                    model.addAttribute("cliente", cliente);
                    return VISTA_FORMULARIO;
                })
                .orElseGet(() -> {
                    flash.addFlashAttribute("error", "El cliente no existe.");
                    return REDIRIGIR_LISTA;
                });
    }

    /** Recibe el formulario (POST), valida y guarda el cliente. */
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("cliente") Cliente cliente,
                          BindingResult resultado,
                          RedirectAttributes flash) {
        if (resultado.hasErrors()) {
            // Vuelve al formulario mostrando los errores y conservando lo digitado.
            return VISTA_FORMULARIO;
        }
        boolean esNuevo = cliente.getId() == null;
        servicio.guardar(cliente);
        flash.addFlashAttribute("mensaje",
                esNuevo ? "Cliente creado correctamente." : "Cliente actualizado correctamente.");
        return REDIRIGIR_LISTA;
    }

    /** Elimina un cliente (POST, porque modifica datos). */
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        servicio.eliminar(id);
        flash.addFlashAttribute("mensaje", "Cliente eliminado.");
        return REDIRIGIR_LISTA;
    }
}
