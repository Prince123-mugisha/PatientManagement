package com.patient.petient.Services;

import com.patient.petient.Dtos.PatientDtos;
import com.patient.petient.Models.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface PatientServiceImpl {
    public Patient savePatient(PatientDtos request);
    public Page<Patient> getAllPatients(Pageable pageable);
    public  Patient getPatientById(UUID id);
    public void deletePatientById(UUID id);
    public Patient updatePatient(PatientDtos request, UUID id);
    public Patient getPatientByName(String name);
}
