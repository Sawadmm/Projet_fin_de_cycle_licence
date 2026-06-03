package com.emppf.dto;

import com.emppf.model.RoleUsers;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsersDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String telephone;
    private boolean actif;
    private LocalDate dateCreation;
    private RoleUsers role;
}
