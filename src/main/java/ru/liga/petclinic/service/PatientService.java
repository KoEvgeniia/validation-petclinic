package ru.liga.petclinic.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.liga.petclinic.dto.PatientDto;
import ru.liga.petclinic.exception.PatientNotFoundException;
import ru.liga.petclinic.repository.PatientInMemoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientInMemoryRepository patientRepository;

    public List<PatientDto> findAll() {
        return patientRepository.findAll();
    }

    public PatientDto findOne(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));
    }

    public PatientDto create(PatientDto patientDto) {
        return patientRepository.create(patientDto);
    }

    public PatientDto update(Long id, PatientDto patientDto) {
        return patientRepository.update(id, patientDto)
                .orElseThrow(() -> new PatientNotFoundException(id));
    }

    public void delete(Long id) {
        patientRepository.deleteById(id);
    }
}
