package com.humancloud.repository;

import com.humancloud.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface Userrepo extends JpaRepository<Users, Long> {

    Optional<Users> findByEmail(String email);

    Optional<Users> findByEmailAndActiveTrue(String email);

    List<Users> findByEmailContainingIgnoreCaseAndActiveTrue(String email);
}