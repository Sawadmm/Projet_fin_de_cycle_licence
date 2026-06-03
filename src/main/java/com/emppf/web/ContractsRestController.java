package com.emppf.web;

import com.emppf.dto.ContractsDTO;
import com.emppf.dto.EntityMapper;
import com.emppf.dao.ContractsRepository;
import com.emppf.model.Contracts;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/contracts")
@CrossOrigin(origins="http://localhost:4200")
public class ContractsRestController {
    private final ContractsRepository contractsRepository;

    public ContractsRestController(ContractsRepository contractsRepository) {
        this.contractsRepository = contractsRepository;
    }

    @GetMapping
    public List<ContractsDTO> findAll() {
        return contractsRepository.findAll().stream()
                .map(EntityMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractsDTO> findById(@PathVariable Long id) {
        return contractsRepository.findById(id)
                .map(EntityMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ContractsDTO save(@RequestBody Contracts contracts) {
        return EntityMapper.toDTO(contractsRepository.save(contracts));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContractsDTO> update(
            @PathVariable Long id,
            @RequestBody Contracts contracts) {
        return contractsRepository.findById(id)
                .map(c -> {
                    contracts.setId(id);
                    return ResponseEntity.ok(EntityMapper.toDTO(contractsRepository.save(contracts)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contractsRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

}
