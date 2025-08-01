package com.Mandrille.Transporte.interfaz;

import com.Mandrille.Transporte.entity.Viaje;
import java.util.List;
import java.util.Optional;


public interface ViajeInterfaz {
      public Viaje guardar(Viaje viaje);

    public void eliminar(Integer id);

    public Optional<Viaje> obtener(Integer id);

    public List<Viaje> listar();
}
