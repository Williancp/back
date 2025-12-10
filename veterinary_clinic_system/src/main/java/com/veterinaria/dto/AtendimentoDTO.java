package com.veterinaria.dto;

import com.veterinaria.model.Atendimento;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class AtendimentoDTO {

    private Long id;

    @NotNull(message = "A data e hora do atendimento são obrigatórias.")
    private LocalDateTime dataHora;

    @NotNull(message = "O valor do atendimento é obrigatório.")
    @DecimalMin(value = "0.0", inclusive = true, message = "O valor do atendimento não pode ser negativo.")
    private BigDecimal valor;

    private String observacoes;

    @NotNull(message = "O status do atendimento é obrigatório.")
    private Atendimento.StatusAtendimento status;

    @NotNull(message = "O ID do pet é obrigatório.")
    private Long petId;

    @NotNull(message = "A lista de IDs dos veterinários é obrigatória.")
    private Set<Long> veterinarioIds;
}
