package com.emppf.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanAnnuelPassationDTO {
    private Long id;
    private Integer annee;
    private LocalDate dateCreation;
    private String referenceBudgetaire;
    private boolean valide;
    private UsersDTO prm;
    private UsersDTO daf;
}
