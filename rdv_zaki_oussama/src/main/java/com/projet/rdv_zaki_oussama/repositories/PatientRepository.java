package com.projet.rdv_zaki_oussama.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import com.projet.rdv_zaki_oussama.entities.Patient;
public interface PatientRepository extends JpaRepository<Patient, Long> {}
