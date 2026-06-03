package com.emppf.web;
import com.emppf.dao.DossiersRepository;
import com.emppf.model.Dossiers;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/dossiers")
@CrossOrigin("*")
public class DossiersRestController {
        private final DossiersRepository dossiersRepository;

        public DossiersRestController(DossiersRepository dossiersRepository) {
            this.dossiersRepository = dossiersRepository;
        }
        @GetMapping
        public List<Dossiers> findAll() {
            return dossiersRepository.findAll();
        }

        @GetMapping("/{id}")
        public ResponseEntity<Dossiers> findById(@PathVariable Long id) {
            return dossiersRepository.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }

        @PostMapping
        public Dossiers save(@RequestBody Dossiers dossiers) {
            return dossiersRepository.save(dossiers);
        }

    @PutMapping("/{id}")
    public ResponseEntity<Dossiers> update(
            @PathVariable Long id,
            @RequestBody Dossiers dossiers) {
        return dossiersRepository.findById(id)
                .map(d -> {
                    dossiers.setId(id);
                    return ResponseEntity.ok(dossiersRepository.save(dossiers));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        dossiersRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }


    }




