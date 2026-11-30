
package com.example.autolocapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientStatistiqueDto {

    private String nom;
    private String prenom;
    private Long nombreReservations;
}
