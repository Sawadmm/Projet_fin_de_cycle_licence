package com.emppf.web;

import com.emppf.dto.EntityMapper;
import com.emppf.dto.EntreprisesDTO;
import com.emppf.dao.EntreprisesRepository;
import com.emppf.model.Entreprises;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/entreprises")
@CrossOrigin("*")
public class EntreprisesRestController {
    private final EntreprisesRepository entreprisesRepository;

    public EntreprisesRestController(EntreprisesRepository entreprisesRepository) {
        this.entreprisesRepository = entreprisesRepository;
    }
    @GetMapping
    public List<EntreprisesDTO> findAll() {
        return entreprisesRepository.findAll().stream()
                .map(EntityMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntreprisesDTO> findById(@PathVariable Long id) {
        return entreprisesRepository.findById(id)
                .map(EntityMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public EntreprisesDTO save(@RequestBody Entreprises entreprises) {
        return EntityMapper.toDTO(entreprisesRepository.save(entreprises));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntreprisesDTO> update(
            @PathVariable Long id,
            @RequestBody Entreprises entreprises) {
        return entreprisesRepository.findById(id)
                .map(e -> {
                    entreprises.setId(id);
                    return ResponseEntity.ok(EntityMapper.toDTO(entreprisesRepository.save(entreprises)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        entreprisesRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
