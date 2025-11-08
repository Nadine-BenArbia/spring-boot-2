package tn.esprit.nadinebenarbia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nadinebenarbia.entity.BulletinPaieMensuel;
import tn.esprit.nadinebenarbia.entity.Employe;
import tn.esprit.nadinebenarbia.repository.BulletinPaieMensuelRepository;
import tn.esprit.nadinebenarbia.service.BulletinPaieMensuelService;

import java.util.Optional;

@RestController()
@RequestMapping("/bp")


public class BulletinPaieMensuelController {
    @Autowired
    BulletinPaieMensuelService bulletinPaieMensuelService;

    @GetMapping
    public Integer afficherNbConges(@RequestParam Integer idBP){
        return bulletinPaieMensuelService.afficherNbConges(idBP);
    }
}
