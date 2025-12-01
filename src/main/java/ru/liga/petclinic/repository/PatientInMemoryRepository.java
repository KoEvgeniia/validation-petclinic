package ru.liga.petclinic.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.liga.petclinic.dto.PatientDto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PatientInMemoryRepository {

    private final List<PatientDto> patients = new ArrayList<>(List.of(
            PatientDto.builder()
                    .id(1L)
                    .nickname("Роберт")
                    .type(PatientDto.PetType.CAT)
                    .appointmentDate(LocalDateTime.of(2019, 6, 21, 16, 20))
                    .status(PatientDto.PetStatus.HEALTHY)
                    .description("Хороший здоровый котик")
                    .build()
    ));

    public List<PatientDto> findAll() {
        return patients;
    }

    public Optional<PatientDto> findById(Long id) {
        return patients.stream()
                .filter(patientDto -> patientDto.getId().equals(id))
                .findFirst();
    }

    public PatientDto create(PatientDto patientDto) {
        patientDto.setId(getNextId());
        patients.add(patientDto);
        return patientDto;
    }

    public Optional<PatientDto> update(Long id, PatientDto newPatient) {
        return findById(id)
                .map(oldPatient -> oldPatient.setAppointmentDate(newPatient.getAppointmentDate()))
                .map(oldPatient -> oldPatient.setStatus(newPatient.getStatus()))
                .map(oldPatient -> oldPatient.setDescription(newPatient.getDescription()));
    }

    public void deleteById(Long id) {
        patients.removeIf(patientDto -> patientDto.getId().equals(id));
    }

    private Long getNextId() {
        return patients.stream().mapToLong(PatientDto::getId).max().orElse(1L) + 1;
    }
}
