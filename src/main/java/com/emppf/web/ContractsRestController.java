package com.emppf.web;

import com.emppf.dao.ContractsRepository;
import com.emppf.model.Contracts;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contracts")
@CrossOrigin(origins="http://localhost:4200")
public class ContractsRestController {
    private final ContractsRepository contractsRepository;

    public ContractsRestController(ContractsRepository contractsRepository) {
        this.contractsRepository = contractsRepository;
    }

    @GetMapping
    public List<Contracts> findAll() {
        return contractsRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contracts> findById(@PathVariable Long id) {
        return contractsRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Contracts save(@RequestBody Contracts contracts) {
        return contractsRepository.save(contracts);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contracts> update(
            @PathVariable Long id,
            @RequestBody Contracts contracts) {
        return contractsRepository.findById(id)
                .map(c -> {
                    contracts.setId(id);
                    return ResponseEntity.ok(contractsRepository.save(contracts));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contractsRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

}
