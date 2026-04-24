package com.desweb2026.CadastroFilmes20260423.controller;

import com.desweb2026.CadastroFilmes20260423.model.Filme;
import com.desweb2026.CadastroFilmes20260423.repository.FilmeRespository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/filmes")
public class FilmeController {
    private final FilmeRespository repository;

    @GetMapping
    public List<Filme> listar(){
        return repository.findAll();
    }

    @GetMapping("/id")
    public ResponseEntity<Filme> buscarPorId(@PathVariable Long id){
        Optional<Filme> filme = repository.findById(id);
        return filme.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Filme> criar(@RequestBody Filme filme){
        filme.setId(null);
        Filme filmeSalvo = repository.save(filme);
        return ResponseEntity.status(HttpStatus.CREATED).body(filmeSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Filme> atualizar(@PathVariable Long id, @RequestBody Filme dados){
        if(!repository.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        dados.setId(id);
        Filme atualizarDados = repository.save(dados);
        return ResponseEntity.ok(atualizarDados);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        if(!repository.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
