package com.veterinaria.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "atendimento")
@Data
@EqualsAndHashCode(of = "id")
public class Atendimento {

    public enum StatusAtendimento {
        AGENDADO, EM_ANDAMENTO, CONCLUIDO, CANCELADO
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "A data e hora do atendimento são obrigatórias.")
    private LocalDateTime dataHora;

    @NotNull(message = "O valor do atendimento é obrigatório.")
    @DecimalMin(value = "0.0", inclusive = true, message = "O valor do atendimento não pode ser negativo.")
    private BigDecimal valor;

    private String observacoes;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "O status do atendimento é obrigatório.")
    private StatusAtendimento status = StatusAtendimento.AGENDADO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_id", nullable = false)
    @JsonBackReference
    @NotNull(message = "O atendimento deve estar vinculado a um pet.")
    private Pet pet;

    // Mapeamento N:N com Veterinario (Requisito 05)
    @ManyToMany
    @JoinTable(
        name = "atendimento_veterinario",
        joinColumns = @JoinColumn(name = "atendimento_id"),
        inverseJoinColumns = @JoinColumn(name = "veterinario_id")
    )
    @NotNull(message = "O atendimento deve ter pelo menos um veterinário.")
    @JsonIgnore
    private Set<Veterinario> veterinarios;
}
