package com.emppf.dao;

import com.emppf.model.Candidature;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CandidatureRepository extends JpaRepository<Candidature,Long> {
    Candidature findByMarkets_IdEquals(Long id);
    Candidature findByDossiers_IdEquals(Long id);
    Candidature findByDossiers_Entreprises_IdEquals(Long id);
}