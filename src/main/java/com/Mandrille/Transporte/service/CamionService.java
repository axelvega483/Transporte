package com.Mandrille.Transporte.service;

import com.Mandrille.Transporte.entity.Camion;
import com.Mandrille.Transporte.interfaz.CamionInterfaz;
import com.Mandrille.Transporte.repository.CamionRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CamionService implements CamionInterfaz {

    @Autowired
    private CamionRepository repo;

    @Override
    public Camion guardar(Camion camion) {
        return repo.save(camion);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Camion> camionOpt = obtener(id);
        if (camionOpt.isPresent()) {
            Camion camion = camionOpt.get();
            camion.setActivo(Boolean.FALSE);
            repo.save(camion);
        }
    }

    @Override
    public Optional<Camion> obtener(Integer id) {
        return repo.findById(id);
    }

    @Override
    public List<Camion> listar() {
        return repo.findAll();
    }

    public void editar(Camion camion) {
        Optional<Camion> original = repo.findById(camion.getId());
        if (original.isPresent()) {
            Camion c = original.get();
            if (!camion.getPatente().isEmpty()) {
                c.setPatente(camion.getPatente());
            }
            if (!camion.getMarca().isEmpty()) {
                c.setMarca(camion.getMarca());
            }
            if (!camion.getModelo().isEmpty()) {
                c.setModelo(camion.getModelo());
            }
            if (!camion.getActivo()) {
                c.setActivo(Boolean.TRUE);
            }
            c.setFechaModificacion(LocalDateTime.now());
            repo.save(c);
        }
    }
}
