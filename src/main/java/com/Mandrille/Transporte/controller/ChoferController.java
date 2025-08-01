package com.Mandrille.Transporte.controller;

import com.Mandrille.Transporte.entity.Chofer;
import com.Mandrille.Transporte.service.ChoferService;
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
@RequestMapping("/chofer")
public class ChoferController {

    @Autowired
    private ChoferService choferService;

    @GetMapping("/lista")
    public String mostrarLista(Model model) {
        model.addAttribute("listaChofer", choferService.listar());
        return "redirect:/chofer";
    }

    @PostMapping("/guardar")
    public String guardarChofer(@ModelAttribute Chofer chofer) {
        chofer.setActivo(Boolean.TRUE);
        chofer.setFechaAlta(LocalDateTime.now());
        chofer.setFechaModificacion(LocalDateTime.now());
        choferService.guardar(chofer);
        return "redirect:/chofer/lista";
    }

    @PostMapping("/editar")
    public String editarChofer(@ModelAttribute Chofer chofer) {
        choferService.editar(chofer);
        return "redirect:/chofer/lista";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarChofer(@PathVariable Integer id) {
        choferService.eliminar(id); // solo marca como inactivo
        return "redirect:/chofer/lista";
    }

}
