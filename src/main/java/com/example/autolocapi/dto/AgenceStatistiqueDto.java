
package com.example.autolocapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgenceStatistiqueDto {

    private String nomAgence;
    private Long nombreVehicules;
}
