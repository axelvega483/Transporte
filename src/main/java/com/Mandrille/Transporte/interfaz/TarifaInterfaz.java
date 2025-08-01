package com.Mandrille.Transporte.interfaz;

import com.Mandrille.Transporte.entity.Tarifa;
import java.util.List;
import java.util.Optional;

public interface TarifaInterfaz {

    public Tarifa guardar(Tarifa tarifa);

    public void eliminar(Integer id);

    public Optional<Tarifa> obtener(Integer id);

    public List<Tarifa> listar();
}
