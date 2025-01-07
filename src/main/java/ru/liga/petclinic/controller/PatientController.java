package ru.liga.petclinic.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.liga.petclinic.dto.PatientDto;
import ru.liga.petclinic.service.PatientService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/patients")
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    public List<PatientDto> findAll() {
        return patientService.findAll();
    }

    @GetMapping("/{id}")
    public PatientDto findById(@PathVariable long id) {
        return patientService.findOne(id);
    }

    @PostMapping
    public PatientDto create(@RequestBody PatientDto patientDto) {
        return patientService.create(patientDto);
    }

    @PutMapping("/{id}")
    public PatientDto update(@PathVariable long id, @RequestBody PatientDto patientDto) {
        return patientService.update(id, patientDto);
    }
}
