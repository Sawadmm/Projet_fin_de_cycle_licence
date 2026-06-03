package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_entreprises")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Entreprises {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private  String nom;
    private String adresse;
    private String telephone;
    private String email;
    private String representant;
    private String raisonSociale;
    private String statusJuridique;
    private String numeroRegistre;
    private String nif;

    @Enumerated(EnumType.STRING)
    private StatutEntreprises statut;

    @OneToMany(mappedBy ="entreprises" ,
                cascade=CascadeType.ALL,
                fetch = FetchType.LAZY)

    private List<Dossiers> dossiers;
}
