package com.veterinaria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class VeterinarioDTO {

    private Long id;

    @NotBlank(message = "O CRMV é obrigatório.")
    @Pattern(regexp = "^\\d{5}/[A-Z]{2}$", message = "O CRMV deve estar no formato 00000/UF.")
    private String crmv;

    @NotBlank(message = "O nome é obrigatório.")
    private String nome;

    @NotBlank(message = "A especialidade é obrigatória.")
    private String especialidade;
}
