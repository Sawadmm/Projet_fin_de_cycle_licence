package com.emppf.dao;

import com.emppf.model.PieceAdministrative;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PieceAdministrativeRepository extends JpaRepository<PieceAdministrative, Long> {
}
