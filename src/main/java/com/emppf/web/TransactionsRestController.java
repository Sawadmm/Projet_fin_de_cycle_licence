package com.emppf.web;


import com.emppf.dto.EntityMapper;
import com.emppf.dto.TransactionsDTO;
import com.emppf.dao.TransactionsRepository;
import com.emppf.model.Transactions;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/transactions")
@CrossOrigin(origins = "*")
public class TransactionsRestController {

    private final TransactionsRepository transactionsRepository;

    public TransactionsRestController(TransactionsRepository transactionsRepository) {
        this.transactionsRepository = transactionsRepository;
    }

    @GetMapping
    public List<TransactionsDTO> findAll() {
        return transactionsRepository.findAll().stream()
                .map(EntityMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionsDTO> findById(@PathVariable Long id) {
        return transactionsRepository.findById(id)
                .map(EntityMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public TransactionsDTO save(@RequestBody Transactions transactions) {
        return EntityMapper.toDTO(transactionsRepository.save(transactions));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionsDTO> update(
            @PathVariable Long id,
            @RequestBody Transactions transactions) {
        return transactionsRepository.findById(id)
                .map(t -> {
                    transactions.setId(id);
                    return ResponseEntity.ok(EntityMapper.toDTO(transactionsRepository.save(transactions)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        transactionsRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}