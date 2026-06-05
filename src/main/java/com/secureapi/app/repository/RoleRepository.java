package com.secureapi.app.repository;

import com.secureapi.app.model.ERole;
import com.secureapi.app.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(ERole name);
}