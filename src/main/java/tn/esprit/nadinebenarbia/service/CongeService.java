package tn.esprit.nadinebenarbia.service;


import org.springframework.stereotype.Service;
import tn.esprit.nadinebenarbia.entity.Conge;

@Service
public interface CongeService {
    public void ajouterEtAffecterConge (Conge c, String nom, String prenom) ;
}

