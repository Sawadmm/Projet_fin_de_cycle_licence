package com.emppf.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity(name = "t_candidatures")
public class Candidature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private StatutCandidature statut;
    private boolean notificationPapierTransmise = false;
    private Double montantOffre;
    private boolean analyseFinanciereConforme = false;
    @ManyToOne
    @JoinColumn(name = "markets_id")
    private Markets markets;
    @OneToOne
    @JoinColumn(name = "dossiers_id")
    private Dossiers dossiers;

}
