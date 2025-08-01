package com.Mandrille.Transporte.interfaz;

import com.Mandrille.Transporte.entity.Camion;
import java.util.List;
import java.util.Optional;

public interface CamionInterfaz {

    public Camion guardar(Camion camion);

    public void eliminar(Integer id);

    public Optional<Camion> obtener(Integer id);

    public List<Camion> listar();
}
