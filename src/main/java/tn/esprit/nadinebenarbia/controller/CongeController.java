package tn.esprit.nadinebenarbia.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nadinebenarbia.entity.Conge;
import tn.esprit.nadinebenarbia.entity.Employe;
import tn.esprit.nadinebenarbia.service.CongeService;


@RestController
@RequestMapping("/conge")

public class CongeController  {
    @Autowired
    private CongeService congeService;

@PostMapping("/ajouter")
public void ajouterConge(@RequestBody Conge c,
                          @RequestParam String nom,
                          @RequestParam String prenom) {
     congeService.ajouterEtAffecterConge(c, nom, prenom);
}
}

