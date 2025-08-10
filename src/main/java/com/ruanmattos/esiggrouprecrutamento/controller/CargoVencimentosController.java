package com.ruanmattos.esiggrouprecrutamento.controller;

import com.ruanmattos.esiggrouprecrutamento.model.Cargo;
import com.ruanmattos.esiggrouprecrutamento.model.CargoVencimentos;
import com.ruanmattos.esiggrouprecrutamento.model.CargosVencimentos;
import com.ruanmattos.esiggrouprecrutamento.model.Vencimento;
import com.ruanmattos.esiggrouprecrutamento.repository.CargoRepository;
import com.ruanmattos.esiggrouprecrutamento.repository.CargoVencimentosRepository;
import com.ruanmattos.esiggrouprecrutamento.repository.VencimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/cargo_vencimento")
@CrossOrigin(origins = {"http://localhost:80", "http://localhost:443", "http://localhost:3000",  "http://localhost:5500"}, methods = {RequestMethod.GET, RequestMethod.POST})
public class CargoVencimentosController {

    @Autowired
    private CargoVencimentosRepository cargoVencimentosRepository;

    @Autowired
    private CargoRepository cargoRepository;

    @Autowired
    private VencimentoRepository vencimentoRepository;

    @GetMapping("/cargo_vencimentos")
    public List<CargosVencimentos> getAllVencimentos() {
        //PageRequest limit = PageRequest.of(0, 10);
        List<CargosVencimentos> cargosVencimentosList = new ArrayList<>();
        CargosVencimentos cargosVencimentos;
        List<CargoVencimentos> all = cargoVencimentosRepository.findAll();
        for (CargoVencimentos cargoVencimentos : all) {
            Optional<Cargo> cargoRepositoryById = cargoRepository.findById(cargoVencimentos.getCargo_id());
            Optional<Vencimento> vencimentoRepositoryById = vencimentoRepository.findById(cargoVencimentos.getVencimento_id());
            if (cargoRepositoryById.isPresent() && vencimentoRepositoryById.isPresent()) {
                Cargo cargo = cargoRepositoryById.get();
                Vencimento vencimento = vencimentoRepositoryById.get();
                cargosVencimentos = new CargosVencimentos(cargoVencimentos.getId(), cargo.getId(), cargo.getNome(), vencimento.getId(), vencimento.getDescricao(), vencimento.getValor(), vencimento.getTipo());
                cargosVencimentosList.add(cargosVencimentos);
            }
        }
        System.out.println("CargosVencimentosList: " + cargosVencimentosList);
        return cargosVencimentosList;
    }

    @GetMapping("/{id}")
    public Optional<CargoVencimentos> getCargoVencimentoId(@PathVariable Integer id) {
        return cargoVencimentosRepository.findById(id);
    }

    @PutMapping("/{id}")
    public CargoVencimentos updateCargoVencimento(@PathVariable Integer id, @RequestBody CargoVencimentos cargoVencimentos) {
        CargoVencimentos cargoVencimentos1 = cargoVencimentosRepository.findById(id).orElseThrow(() -> new RuntimeException("Cargo Vencimento não encontrada com esse ID: " + id));
        cargoVencimentos1.setCargo_id(cargoVencimentos.getCargo_id());
        cargoVencimentos1.setVencimento_id(cargoVencimentos.getVencimento_id());
        return cargoVencimentosRepository.save(cargoVencimentos1);
    }

    @DeleteMapping("/{id}")
    public void deleteCargoVencimento(@PathVariable Integer id) {
        cargoVencimentosRepository.deleteById(id);
    }

}
