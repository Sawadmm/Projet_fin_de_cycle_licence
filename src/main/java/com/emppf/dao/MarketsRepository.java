package com.emppf.dao;

import com.emppf.model.Entreprises;
import com.emppf.model.Markets;
import com.emppf.model.StatusMarket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MarketsRepository extends JpaRepository<Markets, Long> {

}
