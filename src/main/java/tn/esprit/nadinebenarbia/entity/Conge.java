package tn.esprit.nadinebenarbia.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Conge {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idConge;
    String description;
    int nbJours;
    LocalDate dateDebut;
    @Enumerated(EnumType.STRING)
    Typeconge type;
    @ManyToOne
    Employe employee;
}

