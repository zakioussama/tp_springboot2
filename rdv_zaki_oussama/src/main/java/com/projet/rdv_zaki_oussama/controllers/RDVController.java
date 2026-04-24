package com.projet.rdv_zaki_oussama.controllers;

import com.projet.rdv_zaki_oussama.entities.RendezVous;
import com.projet.rdv_zaki_oussama.repositories.MedecinRepository;
import com.projet.rdv_zaki_oussama.repositories.PatientRepository;
import com.projet.rdv_zaki_oussama.repositories.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RDVController {
    @Autowired
    private RendezVousRepository rdvRepository;
    @Autowired
    private MedecinRepository medecinRepository;
    @Autowired
    private PatientRepository patientRepository;

    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("listRDV", rdvRepository.findAll());
        return "index";
    }

    @GetMapping("/rdv/ajout")
    public String formRDV(Model model) {
        model.addAttribute("rendezVous", new RendezVous());
        model.addAttribute("medecins", medecinRepository.findAll());
        model.addAttribute("patients", patientRepository.findAll());
        return "formAjoutRDV";
    }

    @PostMapping("/rdv/save")
    public String save(RendezVous rdv) {
        rdvRepository.save(rdv);
        return "redirect:/index";
    }

    @GetMapping("/rdv/delete")
    public String delete(Long id) {
        rdvRepository.deleteById(id);
        return "redirect:/index";
    }

    @GetMapping("/rdv/edit")
    public String edit(Long id, Model model) {
        RendezVous rdv = rdvRepository.findById(id).get();
        model.addAttribute("rendezVous", rdv);
        model.addAttribute("medecins", medecinRepository.findAll());
        model.addAttribute("patients", patientRepository.findAll());
        return "formEditRDV";
    }
}