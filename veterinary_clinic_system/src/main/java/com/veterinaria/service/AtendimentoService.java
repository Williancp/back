package com.veterinaria.service;

import com.veterinaria.dto.AtendimentoDTO;
import com.veterinaria.exception.ConflictException;
import com.veterinaria.exception.ResourceNotFoundException;
import com.veterinaria.model.Atendimento;
import com.veterinaria.model.Pet;
import com.veterinaria.model.Veterinario;
import com.veterinaria.repository.AtendimentoRepository;
import com.veterinaria.repository.PetRepository;
import com.veterinaria.repository.VeterinarioRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class AtendimentoService {

    private final AtendimentoRepository atendimentoRepository;
    private final PetRepository petRepository;
    private final VeterinarioRepository veterinarioRepository;

    public AtendimentoService(AtendimentoRepository atendimentoRepository, PetRepository petRepository, VeterinarioRepository veterinarioRepository) {
        this.atendimentoRepository = atendimentoRepository;
        this.petRepository = petRepository;
        this.veterinarioRepository = veterinarioRepository;
    }

    public List<Atendimento> findAll() {
        return atendimentoRepository.findAll();
    }

    public Atendimento findById(Long id) {
        return atendimentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Atendimento não encontrado com ID: " + id));
    }

    public Atendimento create(AtendimentoDTO dto) {
        Pet pet = petRepository.findById(dto.getPetId())
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado com ID: " + dto.getPetId()));

        if (pet.getVacinacaoEmDia() == null || !pet.getVacinacaoEmDia()) {
            throw new ConflictException("O pet não pode ser atendido pois a vacinação não está em dia.");
        }

        Set<Veterinario> veterinarios = new HashSet<>(veterinarioRepository.findAllById(dto.getVeterinarioIds()));
        
        if (veterinarios.isEmpty()) {
            throw new ConflictException("O atendimento deve ter pelo menos um veterinário.");
        }

        Atendimento atendimento = new Atendimento();
        BeanUtils.copyProperties(dto, atendimento);
        atendimento.setPet(pet);
        atendimento.setVeterinarios(veterinarios);
        return atendimentoRepository.save(atendimento);
    }

    public Atendimento update(Long id, AtendimentoDTO dto) {
        Atendimento atendimento = findById(id);
        
        Pet pet = petRepository.findById(dto.getPetId())
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado com ID: " + dto.getPetId()));

        if (pet.getVacinacaoEmDia() == null || !pet.getVacinacaoEmDia()) {
            throw new ConflictException("O pet não pode ser atendido pois a vacinação não está em dia.");
        }

        Set<Veterinario> veterinarios = new HashSet<>(veterinarioRepository.findAllById(dto.getVeterinarioIds()));
        
        if (veterinarios.isEmpty()) {
            throw new ConflictException("O atendimento deve ter pelo menos um veterinário.");
        }

        BeanUtils.copyProperties(dto, atendimento, "id");
        atendimento.setPet(pet);
        atendimento.setVeterinarios(veterinarios);
        return atendimentoRepository.save(atendimento);
    }

    public void delete(Long id) {
        Atendimento atendimento = findById(id);
        atendimentoRepository.delete(atendimento);
    }
}
