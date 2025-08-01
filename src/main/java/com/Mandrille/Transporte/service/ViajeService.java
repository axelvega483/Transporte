package com.Mandrille.Transporte.service;

import com.Mandrille.Transporte.entity.Costo;
import com.Mandrille.Transporte.entity.Tarifa;
import com.Mandrille.Transporte.entity.Viaje;
import com.Mandrille.Transporte.interfaz.ViajeInterfaz;
import com.Mandrille.Transporte.repository.CamionRepository;
import com.Mandrille.Transporte.repository.ChoferRepository;
import com.Mandrille.Transporte.repository.ClienteRepository;
import com.Mandrille.Transporte.repository.ViajeDetalleRepository;
import com.Mandrille.Transporte.repository.ViajeRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ViajeService implements ViajeInterfaz {

    @Autowired
    private ViajeRepository viajeRepo;

    @Autowired
    private ViajeDetalleRepository detalleRepo;

    @Autowired
    private CamionRepository camionRepo;

    @Autowired
    private ChoferRepository choferRepo;

    @Autowired
    private ClienteRepository clienteRepo;

    @Override
    public Viaje guardar(Viaje viaje) {
        return viajeRepo.save(viaje);
    }

    @Override
    public void eliminar(Integer id) {
        viajeRepo.findById(id).ifPresent(viaje -> {
            viaje.setActivo(false);
            viajeRepo.save(viaje);
        });
    }

    @Override
    public Optional<Viaje> obtener(Integer id) {
        return viajeRepo.findById(id);
    }

    @Override
    public List<Viaje> listar() {
        return viajeRepo.findAll();
    }

    @Transactional
    public void editarDetalle(
            Integer detalleId, Integer camionId, Integer choferId, Integer clienteId,
            String origen, String destino, String ctg, Double tonelada, String numeroFacturaAfip,
            Double tarifaTotal, Double porcentajeDescuento,
            Double gasoil, Double adelantoChofer
    ) {
        detalleRepo.findById(detalleId).ifPresent(detalle -> {
            detalle.setCamion(camionRepo.findById(camionId).orElseThrow());
            detalle.setChofer(choferRepo.findById(choferId).orElseThrow());
            detalle.setCliente(clienteRepo.findById(clienteId).orElseThrow());
            detalle.getViaje().setActivo(Boolean.TRUE);
            detalle.setOrigen(origen);
            detalle.setDestino(destino);
            detalle.setCtg(ctg);
            detalle.setTonelada(tonelada);
            detalle.setNumeroFacturaAfip(numeroFacturaAfip);

            if (detalle.getCosto() == null) {
                Costo nuevo = new Costo();
                detalle.setCosto(nuevo);
            }
            copiarCosto(detalle.getCosto(), gasoil, adelantoChofer);

            if (detalle.getTarifa() == null) {
                Tarifa nueva = new Tarifa();
                detalle.setTarifa(nueva);
            }
            copiarTarifa(detalle.getTarifa(), tarifaTotal, porcentajeDescuento);

            detalleRepo.save(detalle);
        });
    }

    private void copiarCosto(Costo destino, Double gasoil, Double adelanto) {
        destino.setGasolina(gasoil);
        destino.setAdelantoChofer(adelanto);
    }

    private void copiarTarifa(Tarifa destino, Double total, Double descuento) {
        destino.setTotal(total);
        destino.setDescuentoPorcentaje(descuento);
        if (total != null && descuento != null) {
            Double totalDesc = total - (total * descuento / 100);
            destino.setTotalConDescuento(totalDesc);
        }
    }
}
