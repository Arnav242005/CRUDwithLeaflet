package com.arnav.testLeaflet.Repository;

import com.arnav.testLeaflet.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepo extends JpaRepository<Admin,Integer> {

    Optional<Admin> findByUsernameAndPassword(String username, String password);
}
