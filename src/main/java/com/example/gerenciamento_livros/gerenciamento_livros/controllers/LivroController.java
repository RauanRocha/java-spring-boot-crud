package com.example.gerenciamento_livros.gerenciamento_livros.controllers;

import com.example.gerenciamento_livros.gerenciamento_livros.models.LivroModel;
import com.example.gerenciamento_livros.gerenciamento_livros.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @GetMapping
    public ResponseEntity<List<LivroModel>> findAll() {
        List<LivroModel> livros = livroService.findAll();
        return ResponseEntity.ok().body(livros);
    }

    @PostMapping
    public ResponseEntity<LivroModel> criarLivro(@RequestBody LivroModel livroModel) {
        LivroModel livro = livroService.criarLivro(livroModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}").buildAndExpand(livro.getId())
                .toUri();
        return ResponseEntity.created(uri).body(livro);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<LivroModel>> buscarPorId(@PathVariable Long id) {
        Optional<LivroModel> livro = livroService.buscarPorId(id);
        return ResponseEntity.ok().body(livro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        livroService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

