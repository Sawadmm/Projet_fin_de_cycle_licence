package com.emppf.web;


import com.emppf.dao.GarantieBonneExecutionRepository;
import com.emppf.model.GarantieBonneExecution;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/garanties")
@CrossOrigin(origins = "*")
public class GarantieBonneExecutionRestController {

    private final GarantieBonneExecutionRepository garantieRepository;

    public GarantieBonneExecutionRestController(GarantieBonneExecutionRepository garantieRepository) {
        this.garantieRepository = garantieRepository;
    }

    @GetMapping
    public List<GarantieBonneExecution> findAll() {
        return garantieRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<GarantieBonneExecution> findById(@PathVariable Long id) {
        return garantieRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public GarantieBonneExecution save(@RequestBody GarantieBonneExecution garantie) {
        return garantieRepository.save(garantie);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GarantieBonneExecution> update(
            @PathVariable Long id,
            @RequestBody GarantieBonneExecution garantie) {
        return garantieRepository.findById(id)
                .map(g -> {
                    garantie.setId(id);
                    return ResponseEntity.ok(garantieRepository.save(garantie));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        garantieRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
