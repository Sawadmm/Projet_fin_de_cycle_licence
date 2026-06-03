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
@Entity(name = "t_plan_annuel_passation")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class PlanAnnuelPassation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Integer annee;
    private LocalDate dateCreation;
    private String referenceBudgetaire;
    private boolean valide = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prm_id")
    private Users prm;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "daf_id")
    private Users daf;

    @OneToMany(mappedBy = "planAnnuelPassation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Markets> markets;
}
