package com.emppf.dao;

import com.emppf.model.Contracts;
import com.emppf.model.GarantieBonneExecution;
import com.emppf.model.StatutGarantie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GarantieBonneExecutionRepository extends JpaRepository<GarantieBonneExecution,Long> {

}
