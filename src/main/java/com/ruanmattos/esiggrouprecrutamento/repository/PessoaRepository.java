package com.ruanmattos.esiggrouprecrutamento.repository;

import com.ruanmattos.esiggrouprecrutamento.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Integer> {

}
