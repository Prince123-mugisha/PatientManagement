package com.patient.petient.Services;

import com.patient.petient.Dtos.PatientDtos;
import com.patient.petient.Models.Patient;
import com.patient.petient.Repositories.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientServices implements PatientServiceImpl{
   private final PatientRepository patientRepository;


    @Override
    public Patient savePatient(PatientDtos request) {
        Patient patient = new Patient();
        patient.setName(request.getName());
        patient.setEmail(request.getEmail());
        patient.setAddress(request.getAddress());
        patient.setDateOfBirth(request.getDateOfBirth());

        return patientRepository.save(patient);
    }

    @Override
    public Page<Patient> getAllPatients(Pageable pageable) {
        return patientRepository.findAll(pageable);
    }


    @Override
    public Patient getPatientById(UUID id) {
        return patientRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Patient not found")
        );
    }

    @Override
    public void deletePatientById(UUID id) {
        Patient patient = getPatientById(id);

        if (patient != null) {
            patientRepository.delete(patient);

        }else {
            throw new RuntimeException("Patient not found");
        }

    }

    @Override
    public Patient updatePatient(PatientDtos request, UUID id) {
        Patient patient = getPatientById(id);
        if (patient != null) {
            patient.setName(request.getName());
            patient.setEmail(request.getEmail());
            patient.setAddress(request.getAddress());
            patient.setDateOfBirth(request.getDateOfBirth());

            return patientRepository.save(patient);
        }
        else {
            throw new RuntimeException("Patient not found");
        }
    }

    @Override
    public Patient getPatientByName(String name) {
        Patient patient = patientRepository.findByName(name);
        if (patient != null) {
            return patient;
        }
        else
        {
            throw new RuntimeException("Patient not found");
        }
    }
}
