package com.emppf.dao;

import com.emppf.model.RoleUsers;
import com.emppf.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users, Long> {

}


