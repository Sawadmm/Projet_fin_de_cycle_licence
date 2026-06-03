package com.emppf.dao;

import com.emppf.model.RapportExecution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RapportExecutionRepository extends JpaRepository<RapportExecution, Long> {
}
