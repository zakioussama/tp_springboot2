package com.projet.rdv_zaki_oussama.controllers;

import com.projet.rdv_zaki_oussama.entities.Medecin;
import com.projet.rdv_zaki_oussama.repositories.MedecinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MedecinController {
    @Autowired
    private MedecinRepository medecinRepository;

    @GetMapping("/medecin/ajout")
    public String formMedecin(Model model) {
        model.addAttribute("medecin", new Medecin());
        return "formAjoutMedecin";
    }

    @PostMapping("/medecin/save")
    public String save(Medecin medecin) {
        medecinRepository.save(medecin);
        return "redirect:/index";
    }
}