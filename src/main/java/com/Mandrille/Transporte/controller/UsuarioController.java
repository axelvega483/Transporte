package com.Mandrille.Transporte.controller;

import com.Mandrille.Transporte.entity.Usuario;
import com.Mandrille.Transporte.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/lista")
    public String mostrarLista(Model model) {
        model.addAttribute("listaUsuario", usuarioService.listar());
        return "usuario";
    }

    @PostMapping("/editar")
    public String editarUsuario(@ModelAttribute Usuario usuarioEditado) {
        usuarioService.editar(usuarioEditado); 
        return "redirect:/usuario";
    }

    
}
