package com.emppf.web;

import com.emppf.dao.PenaliteRepository;
import com.emppf.model.Penalite;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/penalites")
@CrossOrigin(origins = "*")
public class PenaliteRestController {

    private final PenaliteRepository penaliteRepository;

    public PenaliteRestController(PenaliteRepository penaliteRepository) {
        this.penaliteRepository = penaliteRepository;
    }

    @GetMapping
    public List<Penalite> findAll() {
        return penaliteRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Penalite> findById(@PathVariable Long id) {
        return penaliteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Penalite save(@RequestBody Penalite penalite) {
        return penaliteRepository.save(penalite);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Penalite> update(
            @PathVariable Long id,
            @RequestBody Penalite penalite) {
        return penaliteRepository.findById(id)
                .map(p -> {
                    penalite.setId(id);
                    return ResponseEntity.ok(penaliteRepository.save(penalite));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        penaliteRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}