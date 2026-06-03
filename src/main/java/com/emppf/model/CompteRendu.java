package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_compte_rendu")

public class CompteRendu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private String titre;
    @ManyToOne(fetch = FetchType.LAZY)
    private Markets markets;
    @ManyToOne(fetch = FetchType.LAZY)
    private Users service_technique;
    private String contenu;
    private Integer pourcentageAvancement;
    private LocalDate dateRedaction;
    private LocalTime timeRedaction;
    private Boolean envoye=false;


}

