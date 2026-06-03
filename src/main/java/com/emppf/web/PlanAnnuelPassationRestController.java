package com.emppf.web;

import com.emppf.dto.EntityMapper;
import com.emppf.dto.PlanAnnuelPassationDTO;
import com.emppf.dao.PlanAnnuelPassationRepository;
import com.emppf.model.PlanAnnuelPassation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/plan-annuel-passation")
@CrossOrigin("*")
public class PlanAnnuelPassationRestController {
    private final PlanAnnuelPassationRepository repository;

    public PlanAnnuelPassationRestController(PlanAnnuelPassationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<PlanAnnuelPassationDTO> findAll() {
        return repository.findAll().stream()
                .map(EntityMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanAnnuelPassationDTO> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(EntityMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public PlanAnnuelPassationDTO save(@RequestBody PlanAnnuelPassation plan) {
        return EntityMapper.toDTO(repository.save(plan));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlanAnnuelPassationDTO> update(@PathVariable Long id, @RequestBody PlanAnnuelPassation plan) {
        return repository.findById(id)
                .map(p -> {
                    plan.setId(id);
                    return ResponseEntity.ok(EntityMapper.toDTO(repository.save(plan)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
