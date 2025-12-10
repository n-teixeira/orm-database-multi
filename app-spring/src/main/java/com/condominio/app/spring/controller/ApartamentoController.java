package com.condominio.app.spring.controller;

import com.condominio.app.spring.service.ApartamentoService;
import com.condominio.core.entity.Apartamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/apartamentos")
public class ApartamentoController {

    @Autowired
    private ApartamentoService service;

    @PostMapping
    public ResponseEntity<Apartamento> create(@RequestBody Apartamento apartamento) {
        Apartamento saved = service.save(apartamento);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Apartamento> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Apartamento>> findAll() {
        List<Apartamento> apartamentos = service.findAll();
        return ResponseEntity.ok(apartamentos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Apartamento> update(@PathVariable Long id, @RequestBody Apartamento apartamento) {
        apartamento.setId(id);
        Apartamento updated = service.update(apartamento);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/bloco/{bloco}")
    public ResponseEntity<List<Apartamento>> findByBloco(@PathVariable String bloco) {
        List<Apartamento> apartamentos = service.findByBloco(bloco);
        return ResponseEntity.ok(apartamentos);
    }
}

