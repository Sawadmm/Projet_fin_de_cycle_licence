package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_inspections")
public class Inspection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private LocalDate dateInspection;
    private String lieu;
    private String objet;
    
    @Enumerated(EnumType.STRING)
    private TypeInspection type;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id")
    private Contracts contract;
    
    @OneToOne(mappedBy = "inspection", cascade = CascadeType.ALL)
    private CompteRendu compteRendu;
}
