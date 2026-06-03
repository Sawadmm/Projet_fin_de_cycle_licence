package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_pénalité")
public class Penalite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "markets_id")
    private Markets markets;

    private Integer joursRetard;
    private Double tauxPenalite;
    private Double montantPenalite;
    private LocalDate dateCalcul;
    private String motif;



}

