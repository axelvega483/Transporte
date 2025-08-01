package com.Mandrille.Transporte.interfaz;

import com.Mandrille.Transporte.entity.ViajeDetalle;
import java.util.List;
import java.util.Optional;


public interface ViajeDetalleInterfaz {
     public ViajeDetalle guardar(ViajeDetalle viajeDetalle);

    public void eliminar(Integer id);

    public Optional<ViajeDetalle> obtener(Integer id);

    public List<ViajeDetalle> listar();
}
