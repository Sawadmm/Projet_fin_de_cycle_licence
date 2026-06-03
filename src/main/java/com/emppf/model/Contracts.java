package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_contracts")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Contracts{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numeroContract;
    private LocalDate dateSignedOn;
    private LocalDate dateExpiresOn;
    private LocalDate dateArchivage;
    @Enumerated(EnumType.STRING)
    private StatusContrat statusContrat;
    @Enumerated(EnumType.STRING)
    private StatutExecution statutExecution;
    private String description;
    private Double budget;
    private Double retenueGarantie;
    private boolean avanceAccordee = false;
    private boolean dossierPhysiqueArchive = false;
    private boolean clotureFinanciereValidee = false;
    private boolean conformitePiecesFinalesVerifiee = false;
    private boolean archivageFinancierEffectue = false;
    @ManyToOne
    @JoinColumn(name = "markets_id")
    private Markets markets;
    @OneToOne
    private OrdreDeService ordreDeService;
    @OneToMany(mappedBy = "contracts",
                cascade = CascadeType.ALL,
                 fetch = FetchType.LAZY)
    private List<Transactions> transactions;

    @OneToMany(mappedBy = "contract",
                cascade = CascadeType.ALL,
                fetch = FetchType.LAZY)
    private List<Inspection> inspections;

    @OneToMany(mappedBy = "contract",
                cascade = CascadeType.ALL,
                fetch = FetchType.LAZY)
    private List<EtapeValidation> etapesValidation;

    @OneToMany(mappedBy = "contract",
                cascade = CascadeType.ALL,
                fetch = FetchType.LAZY)
    private List<RapportExecution> rapportsExecution;

    @OneToMany(mappedBy = "contract",
                cascade = CascadeType.ALL,
                fetch = FetchType.LAZY)
    private List<Reception> receptions;

    @OneToMany(mappedBy = "contract",
                cascade = CascadeType.ALL,
                fetch = FetchType.LAZY)
    private List<Facture> factures;

    @OneToMany(mappedBy = "contract",
                cascade = CascadeType.ALL,
                fetch = FetchType.LAZY)
    private List<Penalite> penalites;

}
