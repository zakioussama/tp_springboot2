package com.projet.rdv_zaki_oussama.entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Collection;


@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Clinique {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClinique;
    private String noClinique;
    private String adresse;
    private String tel;

    @ManyToMany
    private Collection<Medecin> medecins = new java.util.ArrayList<>();
}