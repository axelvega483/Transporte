package com.Mandrille.Transporte.service;

import com.Mandrille.Transporte.entity.ViajeDetalle;
import com.Mandrille.Transporte.interfaz.ViajeDetalleInterfaz;
import com.Mandrille.Transporte.repository.ViajeDetalleRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ViajeDetalleService implements ViajeDetalleInterfaz {

    @Autowired
    private ViajeDetalleRepository repo;

    @Override
    public ViajeDetalle guardar(ViajeDetalle viajeDetalle) {
        return repo.save(viajeDetalle);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<ViajeDetalle> viajeDetalleOpt = obtener(id);
        if (viajeDetalleOpt.isPresent()) {
            ViajeDetalle viajeDetalle = viajeDetalleOpt.get();
            repo.save(viajeDetalle);
        }
    }

    @Override
    public Optional<ViajeDetalle> obtener(Integer id) {
        return repo.findById(id);
    }

    @Override
    public List<ViajeDetalle> listar() {
        return repo.findAll();
    }

}
