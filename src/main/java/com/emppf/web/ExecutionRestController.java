package com.emppf.web;

import com.emppf.dao.ExecutionRepository;
import com.emppf.model.Execution;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/executions")
@CrossOrigin( "*")
public class ExecutionRestController {

    private final ExecutionRepository executionRepository;

    public ExecutionRestController(ExecutionRepository executionRepository) {
        this.executionRepository = executionRepository;
    }

    @GetMapping
    public List<Execution> findAll() {
        return executionRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Execution> findById(@PathVariable Long id) {
        return executionRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Execution save(@RequestBody Execution execution) {
        return executionRepository.save(execution);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Execution> update(
            @PathVariable Long id,
            @RequestBody Execution execution) {
        return executionRepository.findById(id)
                .map(e -> {
                    execution.setId(id);
                    return ResponseEntity.ok(executionRepository.save(execution));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        executionRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}