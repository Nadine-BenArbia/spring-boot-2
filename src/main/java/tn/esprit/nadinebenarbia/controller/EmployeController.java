package tn.esprit.nadinebenarbia.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import tn.esprit.nadinebenarbia.entity.Employe;
import tn.esprit.nadinebenarbia.entity.Typeconge;
import tn.esprit.nadinebenarbia.service.EmployeService;

@RestController
@RequestMapping("/employe")
public class EmployeController {

    @Autowired
    private EmployeService employeService;

    @PostMapping("/ajouter")
    public Employe ajouterEmploye(@RequestBody Employe e) {
        return employeService.ajouterEmploye(e);
    }

    @GetMapping("/search")
    public List<Employe> afficherEmployesCongeDateDebutEtType(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam Typeconge typeConge) {
        return employeService.afficherEmployesCongeDateDebutEtType(dateDebut, typeConge);
    }

    @PutMapping("/majCongesMaternite")
    public void majCongesMaternite() {
        employeService.majCongesMaternite();
    }

    @PostMapping("/calculer-salaires-janvier")
    public void calculerSalaireEtGenererBulletins() {
        employeService.calculerSalaireEtGenererBP();
    }
}
