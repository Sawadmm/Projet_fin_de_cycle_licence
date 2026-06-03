package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_receptions")
public class Reception {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TypeReception type;

    private LocalDate dateReception;
    private String lieu;

    @Column(columnDefinition = "TEXT")
    private String observations;

    @Column(columnDefinition = "TEXT")
    private String reserves;

    @Column(columnDefinition = "TEXT")
    private String recommandations;

    private Boolean valide = false;

    private String commission;

    @ManyToOne(fetch = FetchType.LAZY)
    private Users auteur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id")
    private Contracts contract;
}
