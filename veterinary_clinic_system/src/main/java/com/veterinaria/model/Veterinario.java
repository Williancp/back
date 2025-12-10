package com.veterinaria.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Set;

@Entity
@Table(name = "veterinario", uniqueConstraints = {
    @UniqueConstraint(columnNames = "crmv", name = "uk_veterinario_crmv")
})
@Data
@EqualsAndHashCode(of = "id")
public class Veterinario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O CRMV é obrigatório.")
    @Pattern(regexp = "^\\d{5}/[A-Z]{2}$", message = "O CRMV deve estar no formato 00000/UF.")
    @Column(unique = true, nullable = false)
    private String crmv;

    @NotBlank(message = "O nome é obrigatório.")
    private String nome;

    @NotBlank(message = "A especialidade é obrigatória.")
    private String especialidade;

    @ManyToMany(mappedBy = "veterinarios")
    @JsonIgnore
    private Set<Atendimento> atendimentos;
}
