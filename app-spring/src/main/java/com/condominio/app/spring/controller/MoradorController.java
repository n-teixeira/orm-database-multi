package com.condominio.app.spring.controller;

import com.condominio.app.spring.service.MoradorService;
import com.condominio.core.entity.Morador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/moradores")
public class MoradorController {

    @Autowired
    private MoradorService service;

    @PostMapping
    public ResponseEntity<Morador> create(@RequestBody Morador morador) {
        Morador saved = service.save(morador);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Morador> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Morador>> findAll() {
        List<Morador> moradores = service.findAll();
        return ResponseEntity.ok(moradores);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Morador> update(@PathVariable Long id, @RequestBody Morador morador) {
        morador.setId(id);
        Morador updated = service.update(morador);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/apartamento/{apartamentoId}")
    public ResponseEntity<List<Morador>> findByApartamentoId(@PathVariable Long apartamentoId) {
        List<Morador> moradores = service.findByApartamentoId(apartamentoId);
        return ResponseEntity.ok(moradores);
    }
}

