package com.projet.rdv_zaki_oussama;

import com.projet.rdv_zaki_oussama.entities.*;
import com.projet.rdv_zaki_oussama.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class RdvZakiOussamaApplication {

    public static void main(String[] args) {
        SpringApplication.run(RdvZakiOussamaApplication.class, args);
    }

    /**
     * Cette méthode s'exécute au démarrage pour remplir la base de données.
     * Elle permet de valider que les entités et les repositories fonctionnent.
     */
    @Bean
    CommandLineRunner start(CliniqueRepository cliniqueRepo, 
                            MedecinRepository medecinRepo, 
                            PatientRepository patientRepo, 
                            RendezVousRepository rdvRepo) {
        return args -> {
            // 1. Insertion des Cliniques (Image 3 de votre document)
            Clinique c1 = cliniqueRepo.save(new Clinique(null, "Clinique ACHIFA", "BD 2 Mars Casablanca", "0522256723", null));
            Clinique c2 = cliniqueRepo.save(new Clinique(null, "Clinique La source", "BD Zerktouni Casablanca", "0522479723", null));

            // 2. Insertion des Médecins (Image 3 de votre document)
            Medecin m1 = medecinRepo.save(new Medecin(null, "Mohamed TOUNSI", "Cardiologue", "0522219095", 300.0, null, null));
            Medecin m2 = medecinRepo.save(new Medecin(null, "Halima BEN KHALIFA", "Dermatologue", "0522320478", 300.0, null, null));
            Medecin m3 = medecinRepo.save(new Medecin(null, "Kenza BEDAOUD", "Gynecologue", "0522287127", 300.0, null, null));

            // 3. Insertion des Patients (Image 4 de votre document)
            Patient p1 = patientRepo.save(new Patient(null, "ALAOUI Mustapha", "0674531243", new Date(), null));
            Patient p2 = patientRepo.save(new Patient(null, "ALAMI Mohamed", "0698765241", new Date(), null));
            Patient p3 = patientRepo.save(new Patient(null, "SLIMANI Aya", "0645132987", new Date(), null));

            // 4. Insertion des Rendez-vous de test (Image 5 de votre document)
            // Note: On lie les objets créés ci-dessus
            rdvRepo.save(new RendezVous(null, new Date(), "Patient sain", m1, p2)); // Tounsi avec Alami
            rdvRepo.save(new RendezVous(null, new Date(), "Patient sain", m1, p3)); // Tounsi avec Slimani
            rdvRepo.save(new RendezVous(null, new Date(), "Patient malade", m3, p1)); // Bedaoud avec Alaoui

            System.out.println("----------------------------------------------");
            System.out.println("Initialisation terminée : Données insérées !");
            System.out.println("Accédez à : http://localhost:8080/index");
            System.out.println("----------------------------------------------");
        };
    }
}