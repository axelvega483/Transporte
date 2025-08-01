package com.Mandrille.Transporte.controller;

import com.Mandrille.Transporte.entity.Cliente;
import com.Mandrille.Transporte.service.ClienteService;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/lista")
    public String mostrarLista(Model model) {
        model.addAttribute("listaCliente", clienteService.listar());
        return "redirect:/cliente";
    }

    @PostMapping("/guardar")
    public String guardarCliente(@ModelAttribute Cliente cliente) {
        cliente.setActivo(Boolean.TRUE);
        cliente.setFechaModificacion(LocalDateTime.now());
        clienteService.guardar(cliente);
        return "redirect:/cliente/lista";
    }

    @PostMapping("/editar")
    public String editarCliente(@ModelAttribute Cliente cliente) {
        clienteService.editar(cliente);
        return "redirect:/cliente/lista";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable Integer id) {
        clienteService.eliminar(id); 
        return "redirect:/cliente/lista";
    }

}
