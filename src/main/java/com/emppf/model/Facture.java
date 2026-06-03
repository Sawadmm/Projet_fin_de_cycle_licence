package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_factures")
public class Facture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroFacture;
    private Double montant;
    private LocalDate dateEmission;
    private LocalDate dateValidationDaf;
    private String description;

    @Enumerated(EnumType.STRING)
    private StatutFacture statut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id")
    private Contracts contract;

    @OneToOne(mappedBy = "facture", cascade = CascadeType.ALL)
    private Transactions transaction;
}
