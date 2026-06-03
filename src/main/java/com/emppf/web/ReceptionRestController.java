package com.emppf.web;

import com.emppf.dao.ReceptionRepository;
import com.emppf.model.Reception;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/receptions")
@CrossOrigin("*")
public class ReceptionRestController {
    private final ReceptionRepository repository;

    public ReceptionRestController(ReceptionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Reception> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reception> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Reception save(@RequestBody Reception reception) {
        return repository.save(reception);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reception> update(@PathVariable Long id, @RequestBody Reception reception) {
        return repository.findById(id)
                .map(r -> {
                    reception.setId(id);
                    return ResponseEntity.ok(repository.save(reception));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
