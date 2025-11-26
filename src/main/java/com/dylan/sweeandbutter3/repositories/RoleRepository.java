package com.dylan.sweeandbutter3.repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import com.dylan.sweeandbutter3.model.Role;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    
}
