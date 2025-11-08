package tn.esprit.nadinebenarbia.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import tn.esprit.nadinebenarbia.entity.BulletinPaieMensuel;
import tn.esprit.nadinebenarbia.entity.Conge;
import tn.esprit.nadinebenarbia.entity.Employe;
import tn.esprit.nadinebenarbia.entity.Typeconge;
import tn.esprit.nadinebenarbia.repository.BulletinPaieMensuelRepository;
import tn.esprit.nadinebenarbia.repository.EmployeRepository;
import tn.esprit.nadinebenarbia.service.EmployeService;

@Service
public class EmployeServiceImpl implements EmployeService {
    @Autowired
    EmployeRepository employeRepository;
    @Autowired
    BulletinPaieMensuelRepository bulletinPaieMensuelRepository;

    public Employe ajouterEmploye(Employe e){
        return employeRepository.save(e);
    }

    @Override
    public List<Employe> afficherEmployesCongeDateDebutEtType(LocalDate dateDebut, Typeconge typeConge) {
        return employeRepository.findDistinctByCongesTypeAndCongesDateDebutGreaterThanEqual(typeConge, dateDebut);
    }

    @Override
    public void majCongesMaternite() {
        List<Employe> employes = employeRepository.findDistinctByCongesType(Typeconge.MATERNITE);
        employes.forEach(emp -> emp.setNbJourCongeAnnuel(emp.getNbJourCongeAnnuel() + 60));
        employeRepository.saveAll(employes);
    }

    @Override
    public void calculerSalaireEtGenererBP() {
        int currentYear = LocalDate.now().getYear(); //get the current year
        int previousYear = currentYear - 1; //get the previous year

        List<Employe> employes = employeRepository.findAll(); //get all employees
        List<BulletinPaieMensuel> bulletinsAGenerer = new ArrayList<>(); //create a list to store the bulletins to generate

        for (Employe employe : employes) {
            Float salaireMoyen = employe.getSalaireMoyen() == null ? 0F : employe.getSalaireMoyen(); //get the salary average
            float salaireJournalier = salaireMoyen / 22f; //calculate the daily salary

            int joursPrisAnneePrecedente = employe.getConges() == null ? 0 : //if the employee has no conges, set the number of days to 0
                    employe.getConges().stream()
                            .filter(conge -> conge.getDateDebut() != null && conge.getDateDebut().getYear() == previousYear) //filter the conges by the year
                            .mapToInt(Conge::getNbJours) //map the conges to the number of days
                            .sum(); //sum the number of days

            int solde = employe.getNbJourCongeAnnuel(); //get the number of days of conge
            float ajustement = solde * salaireJournalier; //calculate the adjustment
            float salaireJanvier = salaireMoyen + ajustement; //calculate the salary
            if (salaireJanvier < 0) { //if the salary is less than 0, set the salary to 0
                salaireJanvier = 0;
            }

            if (employe.getBulletinsPaieMensuels() == null) { //if the employee has no bulletins, set the list to a new empty list
                employe.setBulletinsPaieMensuels(new ArrayList<>()); //set the list to a new empty list
            }
            employe.getBulletinsPaieMensuels()
                    .removeIf(bp -> bp.getMois() == 1 && bp.getAnnee() == currentYear); //remove the bulletins of the current year

            BulletinPaieMensuel bulletin = new BulletinPaieMensuel(); //create a new bulletin
            bulletin.setMois(1); //set the month to 1
            bulletin.setAnnee(currentYear); //set the year to the current year
            bulletin.setMontant(salaireJanvier); //set the amount to the salary
            bulletin.setEmploye(employe);
            bulletinsAGenerer.add(bulletin); //add the bulletin to the list
            employe.getBulletinsPaieMensuels().add(bulletin); //add the bulletin to the employee        

            int droitAnnuel = solde + joursPrisAnneePrecedente; //calculate the annual right
            employe.setNbJourCongeAnnuel(droitAnnuel); //set the number of days of conge to the annual right
        }

        bulletinPaieMensuelRepository.saveAll(bulletinsAGenerer); //save all the bulletins
        employeRepository.saveAll(employes); //save all the employees
    }

    @Scheduled(cron = "0 0 0 1 1 *") // first: second, minute, hour, day of month, month, day of week, year
    //second: 0, minute: 0, hour: 0, day of month: 1, month: 1, day of week: *, year: * means every year on the first day of the year at midnight
    public void calculerSalaireEtGenererBPAuto() {
        calculerSalaireEtGenererBP();
    }
}
