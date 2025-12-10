package com.veterinaria.controller;

import com.veterinaria.dto.AtendimentoDTO;
import com.veterinaria.model.Atendimento;
import com.veterinaria.service.AtendimentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Atendimentos", description = "Gerenciamento de Atendimentos")
@RestController
@RequestMapping("/atendimentos")
public class AtendimentoController {

    private final AtendimentoService atendimentoService;

    public AtendimentoController(AtendimentoService atendimentoService) {
        this.atendimentoService = atendimentoService;
    }

    @Operation(summary = "Lista todos os atendimentos")
    @GetMapping
    public ResponseEntity<List<Atendimento>> listarTodos() {
        return ResponseEntity.ok(atendimentoService.findAll());
    }

    @Operation(summary = "Busca um atendimento por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Atendimento> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(atendimentoService.findById(id));
    }

    @Operation(summary = "Cadastra um novo atendimento")
    @PostMapping
    public ResponseEntity<Atendimento> cadastrar(@Valid @RequestBody AtendimentoDTO dto) {
        Atendimento novoAtendimento = atendimentoService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoAtendimento);
    }

    @Operation(summary = "Atualiza um atendimento existente")
    @PutMapping("/{id}")
    public ResponseEntity<Atendimento> atualizar(@PathVariable Long id, @Valid @RequestBody AtendimentoDTO dto) {
        Atendimento atendimentoAtualizado = atendimentoService.update(id, dto);
        return ResponseEntity.ok(atendimentoAtualizado);
    }

    @Operation(summary = "Exclui um atendimento por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        atendimentoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
