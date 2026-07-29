package com.transportadora.whoswho.domain.repository;

import com.transportadora.whoswho.domain.model.Region;
import com.transportadora.whoswho.domain.model.State;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StateRepository extends JpaRepository<State, Long> {

    List<State> findAllByActiveIsTrue();

    Optional<State> findByUuidAndActiveIsTrue(UUID uuid);

    Boolean existsByRegionAndName(Region region, String name);

    Boolean existsByRegionAndAcronym(Region region, String acronym);
}
