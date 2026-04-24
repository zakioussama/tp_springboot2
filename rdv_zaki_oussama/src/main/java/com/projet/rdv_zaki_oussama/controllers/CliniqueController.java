package com.projet.rdv_zaki_oussama.controllers;

import com.projet.rdv_zaki_oussama.entities.Clinique;
import com.projet.rdv_zaki_oussama.entities.Medecin;
import com.projet.rdv_zaki_oussama.repositories.CliniqueRepository;
import com.projet.rdv_zaki_oussama.repositories.MedecinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CliniqueController {
    @Autowired
    private CliniqueRepository cliniqueRepository;
    @Autowired
    private MedecinRepository medecinRepository;

    @GetMapping("/clinique/ajout")
    public String formClinique(Model model) {
        model.addAttribute("clinique", new Clinique());
        return "formAjoutClinique";
    }

    @PostMapping("/clinique/save")
    public String save(Clinique clinique) {
        cliniqueRepository.save(clinique);
        return "redirect:/index";
    }

    @GetMapping("/clinique/affecter")
    public String formAffecter(Model model) {
        model.addAttribute("cliniques", cliniqueRepository.findAll());
        model.addAttribute("medecins", medecinRepository.findAll());
        return "formAffecterMedecinsClinique";
    }

    @PostMapping("/clinique/saveAffectation")
    public String saveAffectation(@RequestParam Long idClinique, @RequestParam Long idMedecin) {
        Clinique c = cliniqueRepository.findById(idClinique).get();
        Medecin m = medecinRepository.findById(idMedecin).get();
        c.getMedecins().add(m);
        cliniqueRepository.save(c);
        return "redirect:/index";
    }
}