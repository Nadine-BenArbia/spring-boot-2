package tn.esprit.nadinebenarbia.service;

import org.springframework.stereotype.Service;
import tn.esprit.nadinebenarbia.entity.Employe;
import tn.esprit.nadinebenarbia.entity.Typeconge;

import java.time.LocalDate;
import java.util.List;

@Service
public interface EmployeService {
    Employe ajouterEmploye(Employe e);
    List<Employe> afficherEmployesCongeDateDebutEtType(LocalDate dateDebut, Typeconge typeConge);
    void majCongesMaternite();
    void calculerSalaireEtGenererBP();
}
