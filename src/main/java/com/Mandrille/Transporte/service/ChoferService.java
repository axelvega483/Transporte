package com.Mandrille.Transporte.service;

import com.Mandrille.Transporte.entity.Chofer;
import com.Mandrille.Transporte.interfaz.ChoferInterfaz;
import com.Mandrille.Transporte.repository.ChoferRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChoferService implements ChoferInterfaz {

    @Autowired
    private ChoferRepository repo;

    @Override
    public Chofer guardar(Chofer chofer) {
        return repo.save(chofer);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Chofer> choferOpt = obtener(id);
        if (choferOpt.isPresent()) {
            Chofer chofer = choferOpt.get();
            chofer.setActivo(Boolean.FALSE);
            repo.save(chofer);
        }
    }

    @Override
    public Optional<Chofer> obtener(Integer id) {
        return repo.findById(id);
    }

    @Override
    public List<Chofer> listar() {
        return repo.findAll();
    }

    public void editar(Chofer chofer) {
        Optional<Chofer> original = repo.findById(chofer.getId());
        if (original.isPresent()) {
            Chofer c = original.get();
            if (!chofer.getNombre().isEmpty()) {
                c.setNombre(chofer.getNombre());
            }
            if (!chofer.getApellido().isEmpty()) {
                c.setApellido(chofer.getApellido());
            }
            if (!chofer.getDni().isEmpty()) {
                c.setDni(chofer.getDni());
            }
            if (!chofer.getTelefono().isEmpty()) {
                c.setTelefono(chofer.getTelefono());
            }
            if(!chofer.getActivo()){
                c.setActivo(Boolean.TRUE);
            }
            c.setFechaModificacion(LocalDateTime.now());
            repo.save(c);
        }
    }

}
