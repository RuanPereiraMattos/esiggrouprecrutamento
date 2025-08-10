package com.ruanmattos.esiggrouprecrutamento.controller;

import com.ruanmattos.esiggrouprecrutamento.model.Cargo;
import com.ruanmattos.esiggrouprecrutamento.repository.CargoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/cargo")
@CrossOrigin(origins = {"http://localhost:80", "http://localhost:443", "http://localhost:3000", "http://localhost:5500"}, methods = {RequestMethod.GET, RequestMethod.POST})
public class CargoController {

    @Autowired
    private CargoRepository cargoRepository;

    @GetMapping("/cargos")
    public List<Cargo> getAllCargos() {
        PageRequest limit = PageRequest.of(0, 10);
        List<Cargo> content = cargoRepository.findAll(limit).getContent();
        System.out.println("Cargos: " + content);
        return content;
    }

    @GetMapping("/{id}")
    public Optional<Cargo> getCargoId(@PathVariable Integer id) {
        return cargoRepository.findById(id);
    }

    @PutMapping("/{id}")
    public Cargo updateCargo(@PathVariable Integer id, @RequestBody Cargo cargo) {
        Cargo cargo1 = cargoRepository.findById(id).orElseThrow(() -> new RuntimeException("Cargo não encontrada com esse ID: " + id));
        cargo1.setNome(cargo.getNome());
        return cargoRepository.save(cargo1);
    }

    @PostMapping("/novo")
    public ResponseEntity<String> novoCargo(@RequestBody Cargo cargo) {
        System.out.println("\nNovo Cargo: " + cargo + "\n");
        if (cargo.getId() == null) {
            cargo.setId(cargoRepository.findAll().size() + 1);
            Cargo save = cargoRepository.save(cargo);
            return ResponseEntity.ok(save.toString());
        }
        Optional<Cargo> cargoRepositoryById = cargoRepository.findById(cargo.getId());
        if (cargoRepositoryById.isPresent()) {
            return ResponseEntity.badRequest().body("Este cargo já existe");
        }
        cargoRepositoryById = cargoRepository.findByNome(cargo.getNome());
        if (cargoRepositoryById.isPresent()) {
            return ResponseEntity.badRequest().body("Este cargo já existe");
        }
        return ResponseEntity.badRequest().build();
    }

    @DeleteMapping("/{id}")
    public void deleteCargo(@PathVariable Integer id) {
        cargoRepository.deleteById(id);
    }

}
