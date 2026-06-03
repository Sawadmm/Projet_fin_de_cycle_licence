package com.emppf.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_ordre_de_service")

public class OrdreDeService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private String numeroOs;
    private LocalDate dateDemarrage;
    private LocalDate dateSignature;
    @OneToOne
    @JoinColumn(name = "markets_id")
    private Markets markets;
}
