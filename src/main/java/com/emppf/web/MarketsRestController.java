package com.emppf.web;

import com.emppf.dao.MarketsRepository;
import com.emppf.model.Markets;
import com.emppf.model.StatusMarket;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;

@RestController
@RequestMapping("/markets")
@CrossOrigin("*")
public class MarketsRestController {
    private final MarketsRepository marketsRepository;

    public MarketsRestController(MarketsRepository marketsRepository) {
        this.marketsRepository = marketsRepository;
    }
    @GetMapping
    public List<Markets> findAll() {
        return marketsRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Markets> findById(@PathVariable Long id) {
        return marketsRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Markets save(@RequestBody Markets markets) {
        return marketsRepository.save(markets);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Markets> update(
            @PathVariable Long id,
            @RequestBody Markets markets) {
        return marketsRepository.findById(id)
                .map(m -> {
                    markets.setId(id);
                    return ResponseEntity.ok(marketsRepository.save(markets));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        marketsRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }





}
