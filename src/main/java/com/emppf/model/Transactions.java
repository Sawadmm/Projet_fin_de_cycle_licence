package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_transactions")

public class Transactions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private Double montantAvance;
    private Double montantTransaction;
    private Double soldeRestant;
    private LocalDate dateTransaction;
    private String description;
    @Enumerated(EnumType.STRING)
    private TypeTransaction type;
    @OneToOne
    @JoinColumn(name = "facture_id")
    private Facture facture;
    @ManyToOne
    @JoinColumn(name = "contracts_id")
    private Contracts contracts;

    // Getters & Setters
}


