package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_rapport_execution")
public class RapportExecution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private Integer etatAvancement; // Pourcentage

    @Column(columnDefinition = "TEXT")
    private String activitesRealisees;

    @Column(columnDefinition = "TEXT")
    private String difficultesRencontrees;

    @Column(columnDefinition = "TEXT")
    private String perspectives;

    private LocalDate dateRapport;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id")
    private Contracts contract;
}
