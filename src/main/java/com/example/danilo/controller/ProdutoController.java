package com.example.danilo.controller;

import com.example.danilo.entity.Produto;
import com.example.danilo.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Produto> save(@RequestBody Produto novoProduto){
        Produto produto = produtoService.save(novoProduto);
        return ResponseEntity.status(201).build();
    }

    @GetMapping
    public ResponseEntity<List<Produto>> findAll(){
        List<Produto> produtoList = produtoService.findAll();
        return produtoList.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok().body(produtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> findById(@PathVariable Long id){
        Optional<Produto> produtoAchado = produtoService.findById(id);
        return produtoAchado.isPresent()
                ? ResponseEntity.ok().body(produtoAchado.get())
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> update(@PathVariable Long id, @RequestBody Produto produtoAtualizado){
        Produto produto = produtoService.update(id, produtoAtualizado);
        return ResponseEntity.ok(produto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id){
        produtoService.deleteById(id);
        return ResponseEntity.status(204).build();
    }
}
