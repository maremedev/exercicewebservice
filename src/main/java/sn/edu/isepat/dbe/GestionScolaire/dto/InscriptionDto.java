package sn.edu.isepat.dbe.GestionScolaire.dto;

import lombok.*;
import sn.edu.isepat.dbe.GestionScolaire.repository.Genre;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InscriptionDto {

    private String prenom;
    private String nom;
    private boolean etranger;
    private Genre genre;
    private String adresse;
    private String telephone;
    private String email;
    private Integer promo;
    private LocalDate dateInscription;
    private Double montant;
}