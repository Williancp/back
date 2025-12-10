package com.veterinaria.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.veterinaria.dto.TutorDTO;
import com.veterinaria.exception.ConflictException;
import com.veterinaria.exception.ResourceNotFoundException;
import com.veterinaria.model.Tutor;
import com.veterinaria.repository.TutorRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TutorService {

    private final TutorRepository tutorRepository;

    public TutorService(TutorRepository tutorRepository) {
        this.tutorRepository = tutorRepository;
    }

    public List<Tutor> findAll() {
        return tutorRepository.findAll();
    }

    public Tutor findById(Long id) {
        return tutorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tutor não encontrado com ID: " + id));
    }

    public Tutor create(TutorDTO dto) {
        System.out.println("TutorDTO recebido: " + dto);
        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(dto);
            System.out.println("TutorDTO em JSON:\n" + json);
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (tutorRepository.existsByCpf(dto.getCpf())) {
            throw new ConflictException("CPF já cadastrado: " + dto.getCpf());
        }
        Tutor tutor = new Tutor();
        BeanUtils.copyProperties(dto, tutor);

        System.out.println("Tutor criado a partir do DTO: " + tutor);

        return tutorRepository.save(tutor);
    }


    public Tutor update(Long id, TutorDTO dto) {
        Tutor tutor = findById(id);
        
        if (!tutor.getCpf().equals(dto.getCpf()) && tutorRepository.existsByCpf(dto.getCpf())) {
            throw new ConflictException("CPF já cadastrado por outro tutor: " + dto.getCpf());
        }
        
        BeanUtils.copyProperties(dto, tutor, "id");
        return tutorRepository.save(tutor);
    }

    public void delete(Long id) {
        Tutor tutor = findById(id);
        tutorRepository.delete(tutor);
    }
}
