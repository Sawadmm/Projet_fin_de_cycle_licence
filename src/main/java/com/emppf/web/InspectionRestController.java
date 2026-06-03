package com.emppf.web;

import com.emppf.dao.InspectionRepository;
import com.emppf.model.Inspection;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inspections")
@CrossOrigin("*")
public class InspectionRestController {
    private final InspectionRepository inspectionRepository;

    public InspectionRestController(InspectionRepository inspectionRepository) {
        this.inspectionRepository = inspectionRepository;
    }

    @GetMapping
    public List<Inspection> findAll() {
        return inspectionRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inspection> findById(@PathVariable Long id) {
        return inspectionRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Inspection save(@RequestBody Inspection inspection) {
        return inspectionRepository.save(inspection);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Inspection> update(
            @PathVariable Long id,
            @RequestBody Inspection inspection) {
        return inspectionRepository.findById(id)
                .map(i -> {
                    inspection.setId(id);
                    return ResponseEntity.ok(inspectionRepository.save(inspection));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        inspectionRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
