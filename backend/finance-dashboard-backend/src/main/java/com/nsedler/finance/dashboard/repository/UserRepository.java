package com.nsedler.finance.dashboard.repository;

import com.nsedler.finance.dashboard.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByUserEmail(String email);
    Optional<Users> findByUserName(String username);
    Optional<Users> findById(Long id);
}
