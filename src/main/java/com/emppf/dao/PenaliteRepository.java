package com.emppf.dao;

import com.emppf.model.Markets;
import com.emppf.model.Penalite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PenaliteRepository extends JpaRepository<Penalite,Long> {
}
