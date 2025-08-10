package com.ruanmattos.esiggrouprecrutamento.controller;

import com.ruanmattos.esiggrouprecrutamento.model.Pessoa;
import com.ruanmattos.esiggrouprecrutamento.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/pessoa")
@CrossOrigin(origins = {"http://localhost:80", "http://localhost:443", "http://localhost:3000", "http://localhost:5500"}, methods = {RequestMethod.GET, RequestMethod.POST})
public class PessoaController {

    @Autowired
    private PessoaRepository pessoaRepository;

    @GetMapping("/pessoas")
    public List<Pessoa> getAllPessoas() {
        return pessoaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Pessoa> getPessoaId(@PathVariable Integer id) {
        return pessoaRepository.findById(id);
    }

    @PostMapping("/nova")
    public ResponseEntity<String> addPessoa(@RequestBody Pessoa pessoa) {
        if (pessoa.getId() != null) {
            Optional<Pessoa> byId = pessoaRepository.findById(pessoa.getId());
            if (byId.isPresent()) {
                return ResponseEntity.badRequest().body("Você não pode adicionar uma pessoa que já existe no sistema");
            } else {
                return ResponseEntity.notFound().build();
            }
        } else {//Id == null
            pessoa.setId(pessoaRepository.findAll().size() + 1);
            Pessoa save = pessoaRepository.save(pessoa);
            return ResponseEntity.ok(save.getId().toString());
        }
    }

    @PutMapping("/{id}")
    public Pessoa updatePessoa(@PathVariable Integer id, @RequestBody Pessoa pessoa) {
        Pessoa pessoa1 = pessoaRepository.findById(id).orElseThrow(() -> new RuntimeException("Pessoa não encontrada com esse ID: " + id));
        pessoa1.setNome(pessoa.getNome());
        pessoa1.setCidade(pessoa.getCidade());
        pessoa1.setEmail(pessoa.getEmail());
        pessoa1.setCep(pessoa.getCep());
        pessoa1.setEndereco(pessoa.getEndereco());
        pessoa1.setPais(pessoa.getPais());
        pessoa1.setUsuario(pessoa.getUsuario());
        pessoa1.setTelefone(pessoa.getTelefone());
        pessoa1.setData_nascimento(pessoa.getData_nascimento());
        pessoa1.setCargo_id(pessoa.getCargo_id());
        return pessoaRepository.save(pessoa1);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Integer id) {
        pessoaRepository.deleteById(id);
    }

}
