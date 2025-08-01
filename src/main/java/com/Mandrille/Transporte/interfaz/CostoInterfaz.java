package com.Mandrille.Transporte.interfaz;

import com.Mandrille.Transporte.entity.Costo;
import java.util.List;
import java.util.Optional;

public interface CostoInterfaz {

    public Costo guardar(Costo costo);

    public void eliminar(Integer id);

    public Optional<Costo> obtener(Integer id);

    public List<Costo> listar();
}
