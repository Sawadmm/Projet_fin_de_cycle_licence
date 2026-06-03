package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_dossiers")
public class Dossiers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String url;
    private String intitule;
    private String nomFichier;
    private String TypeFichier;
    private LocalDate dateUpload;
    @Enumerated(EnumType.STRING)
    @ManyToOne
    @JoinColumn(name = "entreprises_id")
    private Entreprises entreprises;
    @ManyToOne
    @JoinColumn(name = "markets_id")
    private Markets markets;


}
