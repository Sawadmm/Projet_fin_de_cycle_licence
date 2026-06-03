package com.emppf.web;

import com.emppf.dto.EntityMapper;
import com.emppf.dto.MarketsDTO;
import com.emppf.dao.MarketsRepository;
import com.emppf.model.Markets;
import com.emppf.model.StatusMarket;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/markets")
@CrossOrigin("*")
public class MarketsRestController {
    private final MarketsRepository marketsRepository;

    public MarketsRestController(MarketsRepository marketsRepository) {
        this.marketsRepository = marketsRepository;
    }
    @GetMapping
    public List<MarketsDTO> findAll() {
        return marketsRepository.findAll().stream()
                .map(EntityMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MarketsDTO> findById(@PathVariable Long id) {
        return marketsRepository.findById(id)
                .map(EntityMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public MarketsDTO save(@RequestBody Markets markets) {
        return EntityMapper.toDTO(marketsRepository.save(markets));
    }
    @PutMapping("/{id}")
    public ResponseEntity<MarketsDTO> update(
            @PathVariable Long id,
            @RequestBody Markets markets) {
        return marketsRepository.findById(id)
                .map(m -> {
                    markets.setId(id);
                    return ResponseEntity.ok(EntityMapper.toDTO(marketsRepository.save(markets)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        marketsRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }





}
