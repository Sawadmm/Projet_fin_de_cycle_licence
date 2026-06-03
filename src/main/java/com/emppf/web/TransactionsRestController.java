package com.emppf.web;


import com.emppf.dao.TransactionsRepository;
import com.emppf.model.Transactions;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@CrossOrigin(origins = "*")
public class TransactionsRestController {

    private final TransactionsRepository transactionsRepository;

    public TransactionsRestController(TransactionsRepository transactionsRepository) {
        this.transactionsRepository = transactionsRepository;
    }

    @GetMapping
    public List<Transactions> findAll() {
        return transactionsRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transactions> findById(@PathVariable Long id) {
        return transactionsRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Transactions save(@RequestBody Transactions transactions) {
        return transactionsRepository.save(transactions);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transactions> update(
            @PathVariable Long id,
            @RequestBody Transactions transactions) {
        return transactionsRepository.findById(id)
                .map(t -> {
                    transactions.setId(id);
                    return ResponseEntity.ok(transactionsRepository.save(transactions));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        transactionsRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}