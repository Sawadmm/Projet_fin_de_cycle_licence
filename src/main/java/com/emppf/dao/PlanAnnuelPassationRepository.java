package com.emppf.dao;

import com.emppf.model.PlanAnnuelPassation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanAnnuelPassationRepository extends JpaRepository<PlanAnnuelPassation, Long> {
}
