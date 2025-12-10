package com.veterinaria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PetDTO {

    private Long id;

    @NotBlank(message = "O nome do pet é obrigatório.")
    private String nome;

    @NotNull(message = "A data de nascimento é obrigatória.")
    @PastOrPresent(message = "A data de nascimento não pode ser futura.")
    private LocalDate dataNascimento;

    @NotBlank(message = "A espécie é obrigatória.")
    private String especie;

    @NotBlank(message = "A raça é obrigatória.")
    private String raca;

    @NotNull(message = "O status de vacinação é obrigatório.")
    private Boolean vacinacaoEmDia;

    @NotNull(message = "O ID do tutor é obrigatório.")
    private Long tutorId;
}
