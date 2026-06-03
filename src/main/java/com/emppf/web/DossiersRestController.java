package com.emppf.web;
import com.emppf.dto.DossiersDTO;
import com.emppf.dto.EntityMapper;
import com.emppf.dao.DossiersRepository;
import com.emppf.model.Dossiers;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/dossiers")
@CrossOrigin("*")
public class DossiersRestController {
        private final DossiersRepository dossiersRepository;

        public DossiersRestController(DossiersRepository dossiersRepository) {
            this.dossiersRepository = dossiersRepository;
        }
        @GetMapping
        public List<DossiersDTO> findAll() {
            return dossiersRepository.findAll().stream()
                    .map(EntityMapper::toDTO)
                    .collect(Collectors.toList());
        }

        @GetMapping("/{id}")
        public ResponseEntity<DossiersDTO> findById(@PathVariable Long id) {
            return dossiersRepository.findById(id)
                    .map(EntityMapper::toDTO)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }

        @PostMapping
        public DossiersDTO save(@RequestBody Dossiers dossiers) {
            return EntityMapper.toDTO(dossiersRepository.save(dossiers));
        }

    @PutMapping("/{id}")
    public ResponseEntity<DossiersDTO> update(
            @PathVariable Long id,
            @RequestBody Dossiers dossiers) {
        return dossiersRepository.findById(id)
                .map(d -> {
                    dossiers.setId(id);
                    return ResponseEntity.ok(EntityMapper.toDTO(dossiersRepository.save(dossiers)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        dossiersRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }


    }




