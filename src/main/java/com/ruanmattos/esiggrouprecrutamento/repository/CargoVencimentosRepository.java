package com.ruanmattos.esiggrouprecrutamento.repository;

import com.ruanmattos.esiggrouprecrutamento.model.CargoVencimentos;
import com.ruanmattos.esiggrouprecrutamento.model.CargosVencimentos;
import com.ruanmattos.esiggrouprecrutamento.model.PessoaSalarioConsolidado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CargoVencimentosRepository extends JpaRepository<CargoVencimentos, Integer> {

    @Query(value = """
            SELECT
                p.id as pessoa_id,
                p.nome as nome_pessoa,
                c.nome as cargo_pessoa,
                v.valor as salario,
                v.tipo as tipo
            FROM
                pessoa as p
            INNER JOIN
                cargo as c ON p.cargo_id = c.id
            INNER JOIN
                cargo_vencimentos as cv ON p.cargo_id = cv.id
            INNER JOIN
                vencimentos as v ON v.id = cv.vencimento_id
            limit 10
            """, nativeQuery = true)
    List<PessoaSalarioConsolidado> findCargoVencimentos();

}
