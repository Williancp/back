package com.veterinaria.service;

import com.veterinaria.dto.PetDTO;
import com.veterinaria.exception.ResourceNotFoundException;
import com.veterinaria.model.Pet;
import com.veterinaria.model.Tutor;
import com.veterinaria.repository.PetRepository;
import com.veterinaria.repository.TutorRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    private final PetRepository petRepository;
    private final TutorRepository tutorRepository;

    public PetService(PetRepository petRepository, TutorRepository tutorRepository) {
        this.petRepository = petRepository;
        this.tutorRepository = tutorRepository;
    }

    public List<Pet> findAll() {
        return petRepository.findAll();
    }

    public Pet findById(Long id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado com ID: " + id));
    }

    public Pet create(PetDTO dto) {
        Tutor tutor = tutorRepository.findById(dto.getTutorId())
                .orElseThrow(() -> new ResourceNotFoundException("Tutor não encontrado com ID: " + dto.getTutorId()));

        Pet pet = new Pet();
        BeanUtils.copyProperties(dto, pet);
        pet.setTutor(tutor);
        return petRepository.save(pet);
    }

    public Pet update(Long id, PetDTO dto) {
        Pet pet = findById(id);
        Tutor tutor = tutorRepository.findById(dto.getTutorId())
                .orElseThrow(() -> new ResourceNotFoundException("Tutor não encontrado com ID: " + dto.getTutorId()));

        BeanUtils.copyProperties(dto, pet, "id");
        pet.setTutor(tutor);
        return petRepository.save(pet);
    }

    public void delete(Long id) {
        Pet pet = findById(id);
        petRepository.delete(pet);
    }
    
    public List<Pet> findByTutorId(Long tutorId) {
        return petRepository.findByTutorId(tutorId);
    }
}
