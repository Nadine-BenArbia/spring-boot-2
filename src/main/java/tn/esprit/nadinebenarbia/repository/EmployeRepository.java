package tn.esprit.nadinebenarbia.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tn.esprit.nadinebenarbia.entity.Employe;
import tn.esprit.nadinebenarbia.entity.Typeconge;

@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {

    Optional<Employe> findByNomEAndPrenomE(String nomE, String prenomE);

    List<Employe> findDistinctByCongesTypeAndCongesDateDebutGreaterThanEqual(Typeconge typeConge, LocalDate dateDebut);

    List<Employe> findDistinctByCongesType(Typeconge typeConge);
}
