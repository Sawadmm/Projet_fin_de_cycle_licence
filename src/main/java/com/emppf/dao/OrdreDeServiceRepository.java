package com.emppf.dao;
import com.emppf.model.Markets;
import com.emppf.model.OrdreDeService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrdreDeServiceRepository extends JpaRepository<OrdreDeService,Long> {



}
