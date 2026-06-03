package com.emppf.model;
import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;


import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_markets")

public class Markets {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numeroMarket;
    private String intitule;
    private String objet;
    private Double montant;
    private Integer delaiExecution;
    private String financement;
    private LocalDate dateLancement;
    private LocalDate dateApprobation;
    private LocalDate dateNotification;
    private String numeroOs;
    private String lieuLivraisonTravaux;
    @Enumerated(EnumType.STRING)
    private StatusMarket status;
    @Enumerated(EnumType.STRING)
    private TypeMarket typeMarket;

    @OneToMany  (mappedBy ="markets" ,
            cascade=CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Contracts> contracts;

    @OneToMany (mappedBy ="markets" ,
            cascade=CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Dossiers> dossiers;




}
