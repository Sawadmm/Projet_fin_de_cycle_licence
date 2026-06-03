package com.emppf.dto;

import com.emppf.model.StatutEntreprises;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntreprisesDTO {
    private Long id;
    private String nom;
    private String adresse;
    private String telephone;
    private String email;
    private String representant;
    private String raisonSociale;
    private String statusJuridique;
    private String numeroRegistre;
    private String nif;
    private StatutEntreprises statut;
}
