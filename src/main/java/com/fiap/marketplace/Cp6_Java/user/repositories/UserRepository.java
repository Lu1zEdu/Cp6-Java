package com.fiap.marketplace.Cp6_Java.user.repositories;

import com.fiap.marketplace.Cp6_Java.user.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}