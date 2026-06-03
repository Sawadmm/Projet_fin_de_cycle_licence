package com.emppf.web;

import com.emppf.dao.CompteRenduRepository;
import com.emppf.model.CompteRendu;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comptes-rendus")
@CrossOrigin(origins = "*")
public class CompteRenduRestController {

    private final CompteRenduRepository compteRenduRepository;

    public CompteRenduRestController(CompteRenduRepository compteRenduRepository) {
        this.compteRenduRepository = compteRenduRepository;
    }

    @GetMapping
    public List<CompteRendu> findAll() {
        return compteRenduRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompteRendu> findById(@PathVariable Long id) {
        return compteRenduRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public CompteRendu save(@RequestBody CompteRendu compteRendu) {
        return compteRenduRepository.save(compteRendu);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompteRendu> update(
            @PathVariable Long id,
            @RequestBody CompteRendu compteRendu) {
        return compteRenduRepository.findById(id)
                .map(c -> {
                    compteRendu.setId(id);
                    return ResponseEntity.ok(compteRenduRepository.save(compteRendu));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        compteRenduRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}