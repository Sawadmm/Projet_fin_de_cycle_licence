package com.emppf.dao;

import com.emppf.model.Execution;
import com.emppf.model.Markets;
import com.emppf.model.StatutExecution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExecutionRepository extends JpaRepository<Execution,Long> {

}
