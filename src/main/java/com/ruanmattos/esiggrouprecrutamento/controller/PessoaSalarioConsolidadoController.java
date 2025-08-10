package com.ruanmattos.esiggrouprecrutamento.controller;

import com.ruanmattos.esiggrouprecrutamento.model.PessoaSalarioConsolidado;
import com.ruanmattos.esiggrouprecrutamento.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pessoa-salario-consolidado")
@CrossOrigin(origins = {"http://localhost:80", "http://localhost:443", "http://localhost:3000", "http://localhost:5500"}, methods = {RequestMethod.GET, RequestMethod.POST})
public class PessoaSalarioConsolidadoController {

    @Autowired
    private PessoaRepository pessoaRepository;

    @Autowired
    private CargoRepository cargoRepository;

    @Autowired
    private CargoVencimentosRepository cargoVencimentosRepository;

    @Autowired
    private VencimentoRepository vencimentoRepository;

    @Autowired
    private PessoaSalarioConsolidadoRepository pessoaSalarioConsolidadoRepository;


    @GetMapping("/")
    public List<PessoaSalarioConsolidado> getAllPessoas() {

        List<PessoaSalarioConsolidado> cargoVencimentosList = cargoVencimentosRepository.findCargoVencimentos();
        System.out.println("Cargo Vencimentos: " + cargoVencimentosList);
        return cargoVencimentosList;
        /*
        List<PessoaSalarioConsolidado> pessoaSalarioConsolidadoList = new ArrayList<>();
        List<Pessoa> pessoas = pessoaRepository.findAll();
        int id = -1;
        int pessoa_id = -1;
        String nome_pessoa = "";
        String nome_cargo;
        int ssalario = -1;
        for (Pessoa pessoa : pessoas) {
            Optional<Cargo> cargoById = cargoRepository.findById(pessoa.getCargo_id());
            cargoVencimentosRepository.findAll(Sort.by("cargo"));
            if (cargoById.isPresent()) {
                nome_cargo = cargoById.get().getNome();
            }
        }

        pessoaSalarioConsolidadoRepository.findAll();
        PageRequest limit = PageRequest.of(0, 10);*/
    }

}
