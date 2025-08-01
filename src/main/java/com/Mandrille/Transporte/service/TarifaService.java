package com.Mandrille.Transporte.service;

import com.Mandrille.Transporte.entity.Tarifa;
import com.Mandrille.Transporte.interfaz.TarifaInterfaz;
import com.Mandrille.Transporte.repository.TarifaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TarifaService implements TarifaInterfaz {

    @Autowired
    private TarifaRepository repo;

    @Override
    public Tarifa guardar(Tarifa tarifa) {
        return repo.save(tarifa);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Tarifa> tarifaOpt = obtener(id);
        if (tarifaOpt.isPresent()) {
            Tarifa tarifa = tarifaOpt.get();
            tarifa.setActivo(Boolean.FALSE);
            repo.save(tarifa);
        }
    }

    @Override
    public Optional<Tarifa> obtener(Integer id) {
        return repo.findById(id);
    }

    @Override
    public List<Tarifa> listar() {
        return repo.findAll();
    }

}
