package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_pieces_administratives")
public class PieceAdministrative {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TypePieceAdministrative type;

    private String url;
    private String nomFichier;
    private LocalDate dateDelivrance;
    private LocalDate dateExpiration;
    private boolean conforme = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dossiers_id")
    private Dossiers dossiers;
}
