package com.emppf.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RapportExecutionDTO {
    private Long id;
    private String titre;
    private Integer etatAvancement;
    private String activitesRealisees;
    private String difficultesRencontrees;
    private String perspectives;
    private LocalDate dateRapport;
    private Long contractId;
}
