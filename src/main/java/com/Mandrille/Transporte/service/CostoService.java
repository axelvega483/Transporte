package com.Mandrille.Transporte.service;

import com.Mandrille.Transporte.entity.Costo;
import com.Mandrille.Transporte.interfaz.CostoInterfaz;
import com.Mandrille.Transporte.repository.CostoReposiroty;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CostoService implements CostoInterfaz {

    @Autowired
    private CostoReposiroty repo;

    @Override
    public Costo guardar(Costo costo) {
        return repo.save(costo);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Costo> costoOpt = obtener(id);
        if (costoOpt.isPresent()) {
            Costo costo = costoOpt.get();
            costo.setActivo(Boolean.FALSE);
            repo.save(costo);
        }
    }

    @Override
    public Optional<Costo> obtener(Integer id) {
        return repo.findById(id);
    }

    @Override
    public List<Costo> listar() {
        return repo.findAll();
    }

}
