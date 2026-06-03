package com.emppf.dao;

import com.emppf.model.Contracts;
import com.emppf.model.Markets;
import com.emppf.model.RoleUsers;
import com.emppf.model.StatusContrat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContractsRepository extends JpaRepository<Contracts, Long> {


}
