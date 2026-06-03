package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_penalites")
public class Penalite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "contract_id")
    private Contracts contract;

    private Integer joursRetard;
    private Double tauxPenalite;
    private Double montantPenalite;
    private LocalDate dateCalcul;
    private String motif;



}

