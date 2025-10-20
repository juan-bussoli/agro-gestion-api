package com.juanbussoli.agro_gestion_api.repository;

import com.juanbussoli.agro_gestion_api.model.Lote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoteRepository extends JpaRepository<Lote, Long>{

}
