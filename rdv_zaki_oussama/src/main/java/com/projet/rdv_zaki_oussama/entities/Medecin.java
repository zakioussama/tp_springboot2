package com.projet.rdv_zaki_oussama.entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Collection;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Medecin {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMedecin;
    private String nom;
    private String specialite;
    private String tel;
    private double prixConsultation;

    @ManyToMany(mappedBy = "medecins")
    private Collection<Clinique> cliniques = new java.util.ArrayList<>();

    @OneToMany(mappedBy = "medecin")
    private Collection<RendezVous> rendezVous = new java.util.ArrayList<>();
}