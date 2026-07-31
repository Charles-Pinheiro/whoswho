package com.transportadora.whoswho.domain.repository;

import com.transportadora.whoswho.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmailAndActiveIsTrue(String email);

    Optional<User> findByUuidAndActiveIsTrue(UUID uuid);

    Boolean existsByEmail(String email);
}
