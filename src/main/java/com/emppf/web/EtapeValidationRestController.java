package com.emppf.web;

import com.emppf.dao.EtapeValidationRepository;
import com.emppf.model.EtapeValidation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etapes-validation")
@CrossOrigin("*")
public class EtapeValidationRestController {
    private final EtapeValidationRepository repository;

    public EtapeValidationRestController(EtapeValidationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<EtapeValidation> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EtapeValidation> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public EtapeValidation save(@RequestBody EtapeValidation etape) {
        return repository.save(etape);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EtapeValidation> update(@PathVariable Long id, @RequestBody EtapeValidation etape) {
        return repository.findById(id)
                .map(e -> {
                    etape.setId(id);
                    return ResponseEntity.ok(repository.save(etape));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
