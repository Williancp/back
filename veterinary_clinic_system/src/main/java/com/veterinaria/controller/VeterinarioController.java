package com.veterinaria.controller;

import com.veterinaria.dto.VeterinarioDTO;
import com.veterinaria.model.Veterinario;
import com.veterinaria.service.VeterinarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Veterinários", description = "Gerenciamento de Veterinários")
@RestController
@RequestMapping("/veterinarios")
public class VeterinarioController {

    private final VeterinarioService veterinarioService;

    public VeterinarioController(VeterinarioService veterinarioService) {
        this.veterinarioService = veterinarioService;
    }

    @Operation(summary = "Lista todos os veterinários")
    @GetMapping
    public ResponseEntity<List<Veterinario>> listarTodos() {
        return ResponseEntity.ok(veterinarioService.findAll());
    }

    @Operation(summary = "Busca um veterinário por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Veterinario> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(veterinarioService.findById(id));
    }

    @Operation(summary = "Cadastra um novo veterinário")
    @PostMapping
    public ResponseEntity<Veterinario> cadastrar(@Valid @RequestBody VeterinarioDTO dto) {
        Veterinario novoVeterinario = veterinarioService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoVeterinario);
    }

    @Operation(summary = "Atualiza um veterinário existente")
    @PutMapping("/{id}")
    public ResponseEntity<Veterinario> atualizar(@PathVariable Long id, @Valid @RequestBody VeterinarioDTO dto) {
        Veterinario veterinarioAtualizado = veterinarioService.update(id, dto);
        return ResponseEntity.ok(veterinarioAtualizado);
    }

    @Operation(summary = "Exclui um veterinário por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        veterinarioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
