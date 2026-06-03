package com.emppf.web;

import com.emppf.dto.EntityMapper;
import com.emppf.dto.RapportExecutionDTO;
import com.emppf.dao.RapportExecutionRepository;
import com.emppf.model.RapportExecution;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/rapports-execution")
@CrossOrigin("*")
public class RapportExecutionRestController {
    private final RapportExecutionRepository repository;

    public RapportExecutionRestController(RapportExecutionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<RapportExecutionDTO> findAll() {
        return repository.findAll().stream()
                .map(EntityMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RapportExecutionDTO> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(EntityMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public RapportExecutionDTO save(@RequestBody RapportExecution rapport) {
        return EntityMapper.toDTO(repository.save(rapport));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RapportExecutionDTO> update(@PathVariable Long id, @RequestBody RapportExecution rapport) {
        return repository.findById(id)
                .map(r -> {
                    rapport.setId(id);
                    return ResponseEntity.ok(EntityMapper.toDTO(repository.save(rapport)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
