package tn.esprit.nadinebenarbia.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BulletinPaieMensuel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int idBP;
    int mois;
    int annee;
    Float montant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employe_id")
    @JsonIgnore
    private Employe employe;
}
