package com.emppf.web;

import com.emppf.dao.OrdreDeServiceRepository;
import com.emppf.model.OrdreDeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin( "*")
public class OrdreDeServiceRestController {

    private final OrdreDeServiceRepository ordreDeServiceRepository;

    public OrdreDeServiceRestController(OrdreDeServiceRepository ordreDeServiceRepository) {
        this.ordreDeServiceRepository = ordreDeServiceRepository;
    }

    @GetMapping
    public List<OrdreDeService> findAll() {
        return ordreDeServiceRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdreDeService> findById(@PathVariable Long id) {
        return ordreDeServiceRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public OrdreDeService save(@RequestBody OrdreDeService ordreDeService) {
        return ordreDeServiceRepository.save(ordreDeService);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrdreDeService> update(
            @PathVariable Long id,
            @RequestBody OrdreDeService ordreDeService) {
        return ordreDeServiceRepository.findById(id)
                .map(o -> {
                    ordreDeService.setId(id);
                    return ResponseEntity.ok(ordreDeServiceRepository.save(ordreDeService));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ordreDeServiceRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}