package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;


import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_contracts")

public class Contracts{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numeroContract;
    private LocalDate dateSignedOn;
    private LocalDate dateExpiresOn;
    private LocalDate  DateArchivage;
    @Enumerated(EnumType.STRING)
    private StatusContrat statusContrat;
    @ManyToOne
    @JoinColumn(name = "markets_id")
    private Markets markets;
    @OneToOne
    private OrdreDeService ordreDeService;
    @OneToMany(mappedBy = "contracts",
                cascade = CascadeType.ALL,
                 fetch = FetchType.LAZY)
    private List<Transactions> transactions;

}
