package com.projet.rdv_zaki_oussama.controllers;

import com.projet.rdv_zaki_oussama.entities.Patient;
import com.projet.rdv_zaki_oussama.repositories.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PatientController {
    @Autowired
    private PatientRepository patientRepository;

    @GetMapping("/patient/ajout")
    public String formPatient(Model model) {
        model.addAttribute("patient", new Patient());
        return "formAjoutPatient";
    }

    @PostMapping("/patient/save")
    public String save(Patient patient) {
        patientRepository.save(patient);
        return "redirect:/index";
    }
}