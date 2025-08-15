package com.patient.petient.Controller;

import com.patient.petient.Dtos.PatientDtos;
import com.patient.petient.Models.Patient;
import com.patient.petient.Services.PatientServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientServiceImpl patientService;

    @PostMapping("/add")
    public Patient createPatient(@RequestBody PatientDtos patient) {
        return patientService.savePatient(patient);
    }

    @GetMapping("/")
    public List<Patient> getAllPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
      return  patientService.getAllPatients(PageRequest.of(page, size)).getContent();
    }

    @GetMapping("/id")
    public Patient getPatientByID(@RequestParam  UUID id) {
        return patientService.getPatientById(id);
    }
    @GetMapping("/name")
    public  Patient getPatientByName( @RequestParam  String name) {
        return  patientService.getPatientByName(name);

    }

    @DeleteMapping("/delete")
    public  void deletePatient(@RequestParam  UUID id) {
        patientService.deletePatientById(id);
    }

    @PutMapping("/update")
    public Patient updatePatient(@RequestBody PatientDtos request, @RequestParam UUID id) {
        return patientService.updatePatient(request, id);
    }
}
