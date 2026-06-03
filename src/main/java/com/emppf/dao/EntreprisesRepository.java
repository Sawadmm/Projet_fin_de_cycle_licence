package com.emppf.dao;

import com.emppf.model.Dossiers;
import com.emppf.model.Entreprises;
import com.emppf.model.StatutExecution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EntreprisesRepository extends JpaRepository<Entreprises, Long> {

}