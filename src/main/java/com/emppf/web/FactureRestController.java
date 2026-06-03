package com.emppf.web;

import com.emppf.dao.FactureRepository;
import com.emppf.model.Facture;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/factures")
@CrossOrigin("*")
public class FactureRestController {
    private final FactureRepository factureRepository;

    public FactureRestController(FactureRepository factureRepository) {
        this.factureRepository = factureRepository;
    }

    @GetMapping
    public List<Facture> findAll() {
        return factureRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Facture> findById(@PathVariable Long id) {
        return factureRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Facture save(@RequestBody Facture facture) {
        return factureRepository.save(facture);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Facture> update(@PathVariable Long id, @RequestBody Facture facture) {
        return factureRepository.findById(id)
                .map(f -> {
                    facture.setId(id);
                    return ResponseEntity.ok(factureRepository.save(facture));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        factureRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
