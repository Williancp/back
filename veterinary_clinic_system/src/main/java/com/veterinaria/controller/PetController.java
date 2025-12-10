package com.veterinaria.controller;

import com.veterinaria.dto.PetDTO;
import com.veterinaria.model.Pet;
import com.veterinaria.service.PetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Pets", description = "Gerenciamento de Pets")
@RestController
@RequestMapping("/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @Operation(summary = "Lista todos os pets")
    @GetMapping
    public ResponseEntity<List<Pet>> listarTodos() {
        return ResponseEntity.ok(petService.findAll());
    }

    @Operation(summary = "Busca um pet por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Pet> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(petService.findById(id));
    }

    @Operation(summary = "Cadastra um novo pet")
    @PostMapping
    public ResponseEntity<Pet> cadastrar(@Valid @RequestBody PetDTO dto) {
        Pet novoPet = petService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPet);
    }

    @Operation(summary = "Atualiza um pet existente")
    @PutMapping("/{id}")
    public ResponseEntity<Pet> atualizar(@PathVariable Long id, @Valid @RequestBody PetDTO dto) {
        Pet petAtualizado = petService.update(id, dto);
        return ResponseEntity.ok(petAtualizado);
    }

    @Operation(summary = "Exclui um pet por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        petService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    @Operation(summary = "Lista pets por ID do tutor")
    @GetMapping("/tutor/{tutorId}")
    public ResponseEntity<List<Pet>> listarPorTutor(@PathVariable Long tutorId) {
        return ResponseEntity.ok(petService.findByTutorId(tutorId));
    }
}
