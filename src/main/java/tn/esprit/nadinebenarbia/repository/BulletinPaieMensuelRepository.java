package tn.esprit.nadinebenarbia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tn.esprit.nadinebenarbia.entity.BulletinPaieMensuel;

@Repository
public interface BulletinPaieMensuelRepository extends JpaRepository<BulletinPaieMensuel, Integer> {
}
