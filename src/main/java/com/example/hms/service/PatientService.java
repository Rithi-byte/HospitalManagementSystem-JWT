package com.example.hms.service;

import com.example.hms.dto.PatientDto;
import com.example.hms.entity.Patient;
import com.example.hms.exception.ResourceNotFoundException;
import com.example.hms.repository.PatientRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

// Patient CRUD logic
@Slf4j
@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientDto createPatient(PatientDto dto) {
        Patient patient = new Patient();
        copy(dto, patient);
        Patient saved = patientRepository.save(patient);
        log.info("Patient added with id {}", saved.getId());
        return toDto(saved);
    }

    public List<PatientDto> getAllPatients() {
        return patientRepository.findAll().stream().map(this::toDto).toList();
    }

    public PatientDto getPatientById(Long id) {
        return toDto(findPatient(id));
    }

    public PatientDto updatePatient(Long id, PatientDto dto) {
        Patient patient = findPatient(id);
        copy(dto, patient);
        log.info("Patient updated with id {}", id);
        return toDto(patientRepository.save(patient));
    }

    public void deletePatient(Long id) {
        patientRepository.delete(findPatient(id));
        log.info("Patient deleted with id {}", id);
    }

    private Patient findPatient(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
    }

    // DTO -> entity (the id is never copied)
    private void copy(PatientDto dto, Patient patient) {
        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setDisease(dto.getDisease());
        patient.setAddress(dto.getAddress());
        patient.setPhoneNumber(dto.getPhoneNumber());
    }

    // Entity -> DTO
    private PatientDto toDto(Patient patient) {
        return PatientDto.builder()
                .id(patient.getId())
                .name(patient.getName())
                .age(patient.getAge())
                .gender(patient.getGender())
                .disease(patient.getDisease())
                .address(patient.getAddress())
                .phoneNumber(patient.getPhoneNumber())
                .build();
    }
}
