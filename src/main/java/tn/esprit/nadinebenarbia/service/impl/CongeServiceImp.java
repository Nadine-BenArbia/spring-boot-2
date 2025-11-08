package tn.esprit.nadinebenarbia.service.impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.nadinebenarbia.entity.Conge;
import tn.esprit.nadinebenarbia.entity.Employe;
import tn.esprit.nadinebenarbia.repository.CongeRepository;
import tn.esprit.nadinebenarbia.repository.EmployeRepository;
import tn.esprit.nadinebenarbia.service.CongeService;

import java.util.Optional;

@Service
public class CongeServiceImp implements CongeService {
    @Autowired
    EmployeRepository employeRepository;
    @Autowired
    CongeRepository congeRepository;

    @Override
    public void ajouterEtAffecterConge(Conge c, String nom, String prenom) {
        Optional<Employe> optionalEmploye = employeRepository.findByNomEAndPrenomE(nom, prenom);
        if (optionalEmploye.isPresent()) {
            Employe employer = optionalEmploye.get();

            if (employer.getConges() == null) {
                employer.setConges(new java.util.ArrayList<>());
            }

            employer.getConges().add(c);
            employer.setNbJourCongeAnnuel(employer.getNbJourCongeAnnuel() - c.getNbJours());

            c.setEmployee(employer);
            congeRepository.save(c);
            employeRepository.save(employer);
        }
    }
}

