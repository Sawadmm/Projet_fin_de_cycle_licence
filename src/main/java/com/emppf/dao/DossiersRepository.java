package com.emppf.dao;

import com.emppf.model.Dossiers;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DossiersRepository extends JpaRepository<Dossiers, Long> {
    List<Dossiers> findByEntreprises_IdEquals(Long id);
    List<Dossiers> findByMarkets_IdEquals(Long id);
    List<Dossiers> findByEntreprises_IdEqualsAndMarkets_Id(Long id, Long id1);
}