package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_dossiers")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Dossiers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String url;
    private String intitule;
    private String nomFichier;
    private String TypeFichier;
    private LocalDate dateUpload;
    @ManyToOne
    @JoinColumn(name = "entreprises_id")
    private Entreprises entreprises;
    @ManyToOne
    @JoinColumn(name = "markets_id")
    private Markets markets;
    @OneToMany(mappedBy = "dossiers", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PieceAdministrative> piecesAdministratives;


}
