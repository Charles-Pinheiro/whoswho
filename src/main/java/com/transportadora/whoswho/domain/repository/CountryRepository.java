package com.transportadora.whoswho.domain.repository;

import com.transportadora.whoswho.domain.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {

    List<Country> findAllByActiveIsTrue();

    Optional<Country> findByUuidAndActiveIsTrue(UUID uuid);

    Boolean existsByCode(String code);
}
