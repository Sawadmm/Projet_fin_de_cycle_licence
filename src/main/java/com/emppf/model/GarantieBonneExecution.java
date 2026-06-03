package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_ganrantie_bonne_execution")

public class GarantieBonneExecution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

@OneToOne
@JoinColumn(name = "contracts_id")
    private Contracts contracts;


    private Double montantGarantie;
    private Double pourcentageGarantie;

    @Enumerated(EnumType.STRING)
    private StatutGarantie statut;

    private LocalDate dateDepot;
    private LocalDate dateExpiration;
    private String description;

    // Getters & Setters
}
