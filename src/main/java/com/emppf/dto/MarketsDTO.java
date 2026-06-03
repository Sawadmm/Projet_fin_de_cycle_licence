package com.emppf.dto;

import com.emppf.model.StatusMarket;
import com.emppf.model.TypeMarket;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarketsDTO {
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
    private boolean disponibiliteBudgetaireVerifiee;
    private boolean creditsValides;
    private StatusMarket status;
    private TypeMarket typeMarket;
    private PlanAnnuelPassationDTO planAnnuelPassation;
}
