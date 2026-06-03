package com.emppf.web;

import com.emppf.dao.PieceAdministrativeRepository;
import com.emppf.model.PieceAdministrative;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pieces-administratives")
@CrossOrigin("*")
public class PieceAdministrativeRestController {
    private final PieceAdministrativeRepository repository;

    public PieceAdministrativeRestController(PieceAdministrativeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<PieceAdministrative> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PieceAdministrative> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public PieceAdministrative save(@RequestBody PieceAdministrative piece) {
        return repository.save(piece);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PieceAdministrative> update(@PathVariable Long id, @RequestBody PieceAdministrative piece) {
        return repository.findById(id)
                .map(p -> {
                    piece.setId(id);
                    return ResponseEntity.ok(repository.save(piece));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
