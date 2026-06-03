package com.emppf.dao;

import com.emppf.model.EtapeValidation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtapeValidationRepository extends JpaRepository<EtapeValidation, Long> {
}
