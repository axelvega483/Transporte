package com.Mandrille.Transporte.interfaz;

import com.Mandrille.Transporte.entity.Chofer;
import java.util.List;
import java.util.Optional;

public interface ChoferInterfaz {

    public Chofer guardar(Chofer chofer);

    public void eliminar(Integer id);

    public Optional<Chofer> obtener(Integer id);

    public List<Chofer> listar();
}
