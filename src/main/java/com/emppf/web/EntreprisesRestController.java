package com.emppf.web;

import com.emppf.dao.EntreprisesRepository;
import com.emppf.model.Entreprises;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entreprises")
@CrossOrigin("*")
public class EntreprisesRestController {
    private final EntreprisesRepository entreprisesRepository;

    public EntreprisesRestController(EntreprisesRepository entreprisesRepository) {
        this.entreprisesRepository = entreprisesRepository;
    }
    @GetMapping
    public List<Entreprises> findAll() {
        return entreprisesRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Entreprises> findById(@PathVariable Long id) {
        return entreprisesRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Entreprises save(@RequestBody Entreprises entreprises) {
        return entreprisesRepository.save(entreprises);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Entreprises> update(
            @PathVariable Long id,
            @RequestBody Entreprises entreprises) {
        return entreprisesRepository.findById(id)
                .map(e -> {
                    entreprises.setId(id);
                    return ResponseEntity.ok(entreprisesRepository.save(entreprises));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        entreprisesRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
