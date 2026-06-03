package com.emppf.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "t_executions")
public class Execution {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Enumerated(EnumType.STRING)
        private StatutExecution statutExecution;
        @OneToOne
        @JoinColumn(name = "dossiers_id")

        private Dossiers dossiers;

        // Getters & Setters
    }


