package tn.esprit.nadinebenarbia.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.nadinebenarbia.entity.BulletinPaieMensuel;
import tn.esprit.nadinebenarbia.entity.Employe;
import tn.esprit.nadinebenarbia.repository.BulletinPaieMensuelRepository;
import tn.esprit.nadinebenarbia.service.BulletinPaieMensuelService;

import java.util.Optional;

@Service
public class BulletinPaieMensuelServiceImpl implements BulletinPaieMensuelService {
    @Autowired
    BulletinPaieMensuelRepository bulletinPaieMensuelRepository;


    public Integer afficherNbConges(Integer idBP){

       Optional <BulletinPaieMensuel> optionalBP = bulletinPaieMensuelRepository.findById(idBP); // get the bulletin paie by id
        if (optionalBP.isPresent()) {
            Employe employer = optionalBP.get().getEmploye(); //get the employee of the bulletin paie
            return employer.getConges().size(); //return the number of conges of the employee
        }

        return null;
    }

}
