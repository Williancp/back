package com.veterinaria.controller;

import com.veterinaria.dto.TutorDTO;
import com.veterinaria.model.Tutor;
import com.veterinaria.service.TutorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Tutores", description = "Gerenciamento de Tutores de Pets")
@RestController
@RequestMapping("/tutores")
@CrossOrigin(origins = "http://localhost:4200")
public class TutorController {

    private final TutorService tutorService;

    public TutorController(TutorService tutorService) {
        this.tutorService = tutorService;
    }

    @Operation(summary = "Lista todos os tutores")
    @GetMapping
    public ResponseEntity<List<Tutor>> listarTodos() {
        return ResponseEntity.ok(tutorService.findAll());
    }

    @Operation(summary = "Busca um tutor por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Tutor> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tutorService.findById(id));
    }

    @Operation(summary = "Cadastra um novo tutor")
    @PostMapping
    public ResponseEntity<Tutor> cadastrar(@Valid @RequestBody TutorDTO dto) {
        System.out.println("Objeto recebido do Angular: " + dto );
        Tutor novoTutor = tutorService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoTutor);
    }

    @Operation(summary = "Atualiza um tutor existente")
    @PutMapping("/{id}")
    public ResponseEntity<Tutor> atualizar(@PathVariable Long id, @Valid @RequestBody TutorDTO dto) {
        Tutor tutorAtualizado = tutorService.update(id, dto);
        return ResponseEntity.ok(tutorAtualizado);
    }

    @Operation(summary = "Exclui um tutor por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        tutorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
