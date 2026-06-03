package com.emppf.web;

import com.emppf.dao.CandidatureRepository;
import com.emppf.dao.EntreprisesRepository;
import com.emppf.model.Candidature;
import com.emppf.model.Entreprises;
import com.emppf.model.StatutCandidature;
import com.emppf.model.StatutEntreprises;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/candidatures")
@CrossOrigin(origins = "*")
public class CandidatureRestController {

    private final CandidatureRepository candidatureRepository;
    private final EntreprisesRepository entreprisesRepository;

    public CandidatureRestController(
            CandidatureRepository candidatureRepository,
            EntreprisesRepository entreprisesRepository) {
        this.candidatureRepository = candidatureRepository;
        this.entreprisesRepository = entreprisesRepository;
    }

    @GetMapping
    public List<Candidature> findAll() {
        return candidatureRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidature> findById(@PathVariable Long id) {
        return candidatureRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Candidature save(@RequestBody Candidature candidature) {
        // Entreprise devient SOUMISSIONNAIRE automatiquement
        Entreprises entreprise = candidature.getDossiers().getEntreprises();
        entreprise.setStatut(StatutEntreprises.SOUMISSIONNAIRE);
        entreprisesRepository.save(entreprise);
        return candidatureRepository.save(candidature);
    }

    // Accepter une candidature
    @PutMapping("/{id}/accepter")
    public ResponseEntity<Candidature> accepter(@PathVariable Long id) {
        return candidatureRepository.findById(id)
                .map(c -> {
                    // Accepte cette candidature
                    c.setStatut(StatutCandidature.ACCEPTEE);
                    // Entreprise devient TITULAIRE
                    Entreprises entreprise = c.getDossiers().getEntreprises();
                    entreprise.setStatut(StatutEntreprises.TITULAIRE);
                    entreprisesRepository.save(entreprise);
                    return ResponseEntity.ok(candidatureRepository.save(c));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        candidatureRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}