package com.emppf.dto;

import com.emppf.model.StatusContrat;
import com.emppf.model.StatutExecution;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractsDTO {
    private Long id;
    private String numeroContract;
    private LocalDate dateSignedOn;
    private LocalDate dateExpiresOn;
    private LocalDate dateArchivage;
    private StatusContrat statusContrat;
    private StatutExecution statutExecution;
    private String description;
    private Double budget;
    private Double retenueGarantie;
    private boolean avanceAccordee;
    private boolean dossierPhysiqueArchive;
    private boolean clotureFinanciereValidee;
    private boolean conformitePiecesFinalesVerifiee;
    private boolean archivageFinancierEffectue;
    private MarketsDTO markets;
}
