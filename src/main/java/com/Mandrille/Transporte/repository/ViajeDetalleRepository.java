package com.Mandrille.Transporte.repository;

import com.Mandrille.Transporte.entity.ViajeDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ViajeDetalleRepository extends JpaRepository<ViajeDetalle, Integer>{
    
}
