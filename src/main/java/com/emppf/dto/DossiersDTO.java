package com.emppf.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DossiersDTO {
    private Long id;
    private String url;
    private String intitule;
    private String nomFichier;
    private String TypeFichier;
    private LocalDate dateUpload;
    private EntreprisesDTO entreprises;
    private MarketsDTO markets;
}
