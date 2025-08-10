package com.ruanmattos.esiggrouprecrutamento.controller;

import com.ruanmattos.esiggrouprecrutamento.model.*;
import com.ruanmattos.esiggrouprecrutamento.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/pessoa-salario-consolidado")
@CrossOrigin(origins = {"http://localhost:80", "http://localhost:443", "http://localhost:3000", "http://localhost:5500"}, methods = {RequestMethod.GET, RequestMethod.POST})
public class CalcularPessoaSalarioConsolidadoController {

    @Autowired
    private PessoaRepository pessoaRepository;
    @Autowired
    private CargoRepository cargoRepository;
    @Autowired
    private VencimentoRepository vencimentoRepository;
    @Autowired
    private CargoVencimentosRepository cargoVencimentosRepository;
    @Autowired
    private PessoaSalarioConsolidadoRepository pessoaSalarioConsolidadoRepository;

    @GetMapping("/visualizar")
    public List<PessoaSalarioConsolidado> visualzizar() {
        return pessoaSalarioConsolidadoRepository.findAll();
    }

    @GetMapping("/calcular")
    public ResponseEntity<String> calcularPessoaSalarioConsolidado() {
        List<Pessoa> pessoaList = pessoaRepository.findAll();
        if (pessoaList.isEmpty()) {
            return ResponseEntity.ofNullable("Ocorreu algum erro ao tentar realizar os cálculos, tente novamente mais tarde!!!");
        }
        new Thread(() -> {
            for (Pessoa pessoa : pessoaList) {
                Optional<Cargo> cargoRepositoryById = cargoRepository.findById(pessoa.getCargo_id());
                Optional<CargoVencimentos> cargoVencimentosRepositoryById = cargoVencimentosRepository.findById(pessoa.getCargo_id());
                if (cargoRepositoryById.isPresent() && cargoVencimentosRepositoryById.isPresent()) {
                    Cargo cargo = cargoRepositoryById.get();
                    CargoVencimentos cargoVencimentos = cargoVencimentosRepositoryById.get();
                    Optional<Vencimento> vencimentoRepositoryById = vencimentoRepository.findById(cargoVencimentos.getVencimento_id());
                    if (vencimentoRepositoryById.isPresent()) {
                        Vencimento vencimento = vencimentoRepositoryById.get();
                        Optional<PessoaSalarioConsolidado> salarioConsolidadoRepositoryById = pessoaSalarioConsolidadoRepository.findById(pessoa.getId());
                        if (salarioConsolidadoRepositoryById.isPresent()) {
                            PessoaSalarioConsolidado pessoaSalarioConsolidado = salarioConsolidadoRepositoryById.get();
                            int salarioSalario = 0;
                            if (vencimento.getTipo() == VencimentoType.DEBITO) {
                                salarioSalario -= vencimento.getValor() - pessoaSalarioConsolidado.getSalario();
                            } else if (vencimento.getTipo() == VencimentoType.CREDITO) {
                                salarioSalario += vencimento.getValor() + pessoaSalarioConsolidado.getSalario();
                            }
                            pessoaSalarioConsolidado.setSalario(salarioSalario);
                            pessoaSalarioConsolidadoRepository.save(pessoaSalarioConsolidado);
                        } else {
                            List<PessoaSalarioConsolidado> pessoaSalarioConsolidadoRepositoryAll = pessoaSalarioConsolidadoRepository.findAll();

                            PessoaSalarioConsolidado pessoaSalarioConsolidado = new PessoaSalarioConsolidado(pessoaSalarioConsolidadoRepositoryAll.size() + 1, pessoa.getId(), pessoa.getNome(), cargo.getNome(), vencimento.getValor());
                            pessoaSalarioConsolidadoRepository.save(pessoaSalarioConsolidado);
                        }
                    }
                }
            }
        }, "Calculando Consolidacao Salario Pessoas").start();
        return ResponseEntity.ok("Realizando os cálculos, isso pode levar um tempo, então agora vá pelo caminho /visualizar");
    }

}
