package com.Mandrille.Transporte.controller;

import com.Mandrille.Transporte.entity.Camion;
import com.Mandrille.Transporte.entity.Chofer;
import com.Mandrille.Transporte.entity.Cliente;
import com.Mandrille.Transporte.entity.Costo;
import com.Mandrille.Transporte.entity.Tarifa;
import com.Mandrille.Transporte.entity.Viaje;
import com.Mandrille.Transporte.entity.ViajeDetalle;
import com.Mandrille.Transporte.service.CamionService;
import com.Mandrille.Transporte.service.ChoferService;
import com.Mandrille.Transporte.service.ClienteService;
import com.Mandrille.Transporte.service.ViajeService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/viaje")
public class ViajeController {

    @Autowired
    private ViajeService viajeService;

    @Autowired
    private CamionService camionService;

    @Autowired
    private ChoferService choferService;

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/lista")
    public String mostrarLista(Model model) {
        model.addAttribute("viajes", viajeService.listar());

        model.addAttribute("listaCamion", camionService.listar());
        model.addAttribute("listaChofer", choferService.listar());
        model.addAttribute("listaCliente", clienteService.listar());

        // Para el formulario
        model.addAttribute("viaje", new Viaje());
        model.addAttribute("detalle", new ViajeDetalle());

        return "viaje/lista";
    }

    @PostMapping("/guardar")
    public String guardarViaje(@ModelAttribute Viaje viaje,
            @RequestParam Integer camionId,
            @RequestParam Integer choferId,
            @RequestParam Integer clienteId,
            @RequestParam String origen,
            @RequestParam String destino,
            @RequestParam String ctg,
            @RequestParam Double tonelada,
            @RequestParam Double porcentajeDescuento,
            @RequestParam Double gasoil,
            @RequestParam Double tarifaTotal,
            @RequestParam Double adelantoChofer,
            @RequestParam(required = false) String numeroFacturaAfip) {

        Camion camion = camionService.obtener(camionId)
                .orElseThrow(() -> new IllegalArgumentException("Camión no encontrado"));
        Chofer chofer = choferService.obtener(choferId)
                .orElseThrow(() -> new IllegalArgumentException("Chofer no encontrado"));
        Cliente cliente = clienteService.obtener(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        ViajeDetalle detalle = new ViajeDetalle();
        detalle.setCamion(camion);
        detalle.setChofer(chofer);
        detalle.setCliente(cliente);
        detalle.setOrigen(origen);
        detalle.setDestino(destino);
        detalle.setCtg(ctg);
        detalle.setTonelada(tonelada);
        detalle.setNumeroFacturaAfip(numeroFacturaAfip);

        Costo costo = new Costo();
        costo.setAdelantoChofer(adelantoChofer);
        costo.setGasolina(gasoil);
        detalle.setCosto(costo);

        Tarifa tarifa = new Tarifa();
        tarifa.setTotal(tarifaTotal);
        tarifa.setDescuentoPorcentaje(porcentajeDescuento);
        double totalConDescuento = tarifaTotal * (1 - (porcentajeDescuento / 100));
        tarifa.setTotalConDescuento(totalConDescuento);

        detalle.setTarifa(tarifa);
        detalle.setViaje(viaje);

        viaje.setFecha(LocalDateTime.now());
        viaje.setActivo(true);
        viaje.setDetalles(List.of(detalle));

        viajeService.guardar(viaje);
        return "redirect:/viaje";
    }

    @PostMapping("/cobrar/{id}")
    public String ConfirmarCobro(@PathVariable Integer id) {
        viajeService.eliminar(id);
        return "redirect:/viaje";
    }

    @PostMapping("/editar")
    public String editarDetalle(
            @RequestParam Integer detalleId,
            @RequestParam Integer camionId,
            @RequestParam Integer choferId,
            @RequestParam Integer clienteId,
            @RequestParam String origen,
            @RequestParam String destino,
            @RequestParam String ctg,
            @RequestParam Double tonelada,
            @RequestParam(required = false) String numeroFacturaAfip,
            @RequestParam(required = false) Double tarifaTotal,
            @RequestParam(required = false) Double porcentajeDescuento,
            @RequestParam(required = false) Double gasoil,
            @RequestParam(required = false) Double adelantoChofer
    ) {
        viajeService.editarDetalle(detalleId, camionId, choferId, clienteId, origen, destino, ctg,
                tonelada, numeroFacturaAfip,
                tarifaTotal, porcentajeDescuento, gasoil, adelantoChofer);

        return "redirect:/viaje";
    }
}
