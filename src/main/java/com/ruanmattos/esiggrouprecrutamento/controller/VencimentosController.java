package com.ruanmattos.esiggrouprecrutamento.controller;

import com.ruanmattos.esiggrouprecrutamento.model.Vencimento;
import com.ruanmattos.esiggrouprecrutamento.repository.VencimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/vencimento")
@CrossOrigin(origins = {"http://localhost:80", "http://localhost:443", "http://localhost:3000",  "http://localhost:5500"}, methods = {RequestMethod.GET, RequestMethod.POST})
public class VencimentosController {

    @Autowired
    private VencimentoRepository vencimentoRepository;

    @GetMapping("/vencimentos")
    public List<Vencimento> getAllVencimentos() {
        PageRequest limit = PageRequest.of(0, 10);
        return vencimentoRepository.findAll(limit).getContent();
    }

    @GetMapping("/{id}")
    public Optional<Vencimento> getVencimentoId(@PathVariable Integer id) {
        return vencimentoRepository.findById(id);
    }

    @PutMapping("/{id}")
    public Vencimento updateVencimento(@PathVariable Integer id, @RequestBody Vencimento vencimento) {
        Vencimento vencimento1 = vencimentoRepository.findById(id).orElseThrow(() -> new RuntimeException("Vencimento não encontrada com esse ID: " + id));
        vencimento1.setDescricao(vencimento.getDescricao());
        vencimento1.setValor(vencimento.getValor());
        vencimento1.setTipo(vencimento.getTipo());
        return vencimentoRepository.save(vencimento1);
    }

    @DeleteMapping("/{id}")
    public void deleteVencimento(@PathVariable Integer id){
        vencimentoRepository.deleteById(id);
    }

}
