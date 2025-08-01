package com.Mandrille.Transporte.controller;

import com.Mandrille.Transporte.entity.Camion;
import com.Mandrille.Transporte.service.CamionService;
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
@RequestMapping("/camion")
public class CamionController {
    
    @Autowired
    private CamionService camionService;

    @GetMapping("/lista")
    public String mostrarLista(Model model) {
        model.addAttribute("listaCamion", camionService.listar());
        return "redirect:/camion";
    }

    @PostMapping("/guardar")
    public String guardarCamion(@ModelAttribute Camion camion) {
        camion.setActivo(Boolean.TRUE);
        camion.setFechaAlta(LocalDateTime.now());
        camion.setFechaModificacion(LocalDateTime.now());
        camionService.guardar(camion);
        return "redirect:/camion/lista";
    }

    @PostMapping("/editar")
    public String editarCamion(@ModelAttribute Camion camion) {
        camionService.editar(camion);
        return "redirect:/camion/lista";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarChofer(@PathVariable Integer id) {
        camionService.eliminar(id); // solo marca como inactivo
        return "redirect:/camion/lista";
    }
}
