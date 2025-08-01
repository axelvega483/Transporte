package com.Mandrille.Transporte.controller;

import com.Mandrille.Transporte.entity.*;
import com.Mandrille.Transporte.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class LayoutController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private ChoferService choferService;
    @Autowired
    private CamionService camionService;
    @Autowired
    private ViajeService viajeService;
    @Autowired
    private ClienteService clienteService;

    @GetMapping("/chofer")
    public String chofer(Model model) {
        model.addAttribute("fragment", "fragments/chofer");
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        usuarioService.findByUsername(username).ifPresent(u -> model.addAttribute("usuarioLogueado", u));
        model.addAttribute("listaChofer", choferService.listar());
        return "home";
    }

    @GetMapping("/camion")
    public String camion(Model model) {
        model.addAttribute("fragment", "fragments/camion");
        model.addAttribute("listaCamion", camionService.listar());
        return "home";
    }

    @GetMapping("/cliente")
    public String cliente(Model model) {
        model.addAttribute("fragment", "fragments/cliente");
        model.addAttribute("listaCliente", clienteService.listar());
        return "home";
    }

    @GetMapping("/viaje")
    public String viaje(Model model) {
        List<Viaje> listaViajes = viajeService.listar();
        model.addAttribute("fragment", "fragments/viaje");
        model.addAttribute("listaViaje", listaViajes);

        List<ViajeDetalle> listaDetalles = listaViajes.stream()
                .flatMap(v -> v.getDetalles().stream())
                .collect(Collectors.toList());
        model.addAttribute("listaViajeDetalles", listaDetalles);

        model.addAttribute("listaCamion", camionService.listar());
        model.addAttribute("listaChofer", choferService.listar());
        model.addAttribute("listaCliente", clienteService.listar());

        return "home";
    }

    @GetMapping("/usuario")
    public String usuario(Model model) {
        model.addAttribute("fragment", "fragments/usuario");
        model.addAttribute("listaUsuario", usuarioService.listar());
        return "home";
    }
}
