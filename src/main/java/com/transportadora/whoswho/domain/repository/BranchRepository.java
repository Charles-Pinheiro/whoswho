package com.transportadora.whoswho.domain.repository;

import com.transportadora.whoswho.domain.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Long> {

    List<Branch> findAllByActiveIsTrue();

    Optional<Branch> findByUuidAndActiveIsTrue(UUID uuid);

    Boolean existsByName(String name);

    Boolean existsByAddress(String address);
}
