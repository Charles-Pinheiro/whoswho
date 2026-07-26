package com.transportadora.whoswho.domain.repository;

import com.transportadora.whoswho.domain.model.Country;
import com.transportadora.whoswho.domain.model.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long> {

    List<Region> findAllByActiveIsTrue();

    Optional<Region> findByUuidAndActiveIsTrue(UUID uuid);

    Boolean existsByCountryAndName(Country country, String name);
}
