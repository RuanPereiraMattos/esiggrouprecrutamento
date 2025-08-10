package com.ruanmattos.esiggrouprecrutamento.repository;

import com.ruanmattos.esiggrouprecrutamento.model.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CargoRepository extends JpaRepository<Cargo, Integer> {

    @Query(value = "SELECT * FROM cargo WHERE nome like :nome", nativeQuery = true)
    Optional<Cargo> findByNome(String nome);
}
