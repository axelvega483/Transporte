package com.Mandrille.Transporte.repository;

import com.Mandrille.Transporte.entity.Tarifa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarifaRepository extends JpaRepository<Tarifa, Integer>{
    
}
