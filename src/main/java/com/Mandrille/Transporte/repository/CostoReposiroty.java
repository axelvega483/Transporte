package com.Mandrille.Transporte.repository;

import com.Mandrille.Transporte.entity.Costo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CostoReposiroty extends JpaRepository<Costo, Integer>{
    
}
