package com.emppf.dto;

import com.emppf.model.TypeTransaction;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionsDTO {
    private Long id;
    private Double montantAvance;
    private Double montantTransaction;
    private Double soldeRestant;
    private LocalDate dateTransaction;
    private String description;
    private TypeTransaction type;
    private Long contractsId;
}
