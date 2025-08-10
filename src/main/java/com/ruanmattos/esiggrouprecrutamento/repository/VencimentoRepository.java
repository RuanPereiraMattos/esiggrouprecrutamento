package com.ruanmattos.esiggrouprecrutamento.repository;

import com.ruanmattos.esiggrouprecrutamento.model.Vencimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VencimentoRepository extends JpaRepository<Vencimento, Integer> {
}
