package tn.esprit.nadinebenarbia.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.nadinebenarbia.entity.Conge;

@Repository
public interface CongeRepository extends JpaRepository <Conge, Long>{
}

