package com.veterinaria.service;

import com.veterinaria.dto.VeterinarioDTO;
import com.veterinaria.exception.ConflictException;
import com.veterinaria.exception.ResourceNotFoundException;
import com.veterinaria.model.Veterinario;
import com.veterinaria.repository.VeterinarioRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeterinarioService {

    private final VeterinarioRepository veterinarioRepository;

    public VeterinarioService(VeterinarioRepository veterinarioRepository) {
        this.veterinarioRepository = veterinarioRepository;
    }

    public List<Veterinario> findAll() {
        return veterinarioRepository.findAll();
    }

    public Veterinario findById(Long id) {
        return veterinarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Veterinário não encontrado com ID: " + id));
    }

    public Veterinario create(VeterinarioDTO dto) {
        if (veterinarioRepository.existsByCrmv(dto.getCrmv())) {
            throw new ConflictException("CRMV já cadastrado: " + dto.getCrmv());
        }
        Veterinario veterinario = new Veterinario();
        BeanUtils.copyProperties(dto, veterinario);
        return veterinarioRepository.save(veterinario);
    }

    public Veterinario update(Long id, VeterinarioDTO dto) {
        Veterinario veterinario = findById(id);
        
        if (!veterinario.getCrmv().equals(dto.getCrmv()) && veterinarioRepository.existsByCrmv(dto.getCrmv())) {
            throw new ConflictException("CRMV já cadastrado por outro veterinário: " + dto.getCrmv());
        }
        
        BeanUtils.copyProperties(dto, veterinario, "id");
        return veterinarioRepository.save(veterinario);
    }

    public void delete(Long id) {
        Veterinario veterinario = findById(id);
        veterinarioRepository.delete(veterinario);
    }
}
