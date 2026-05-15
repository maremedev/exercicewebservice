package sn.edu.isepat.dbe.GestionScolaire.repository;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "apprenant")
public class Apprenant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 50, nullable = false)
    private String nom;

    @Column(length = 100, nullable = false)
    private String prenom;

    private String adresse;

    private String email;

    private String telephone;

    @Column(nullable = false)
    private boolean etranger;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @Column(nullable = false)
    private Integer promo;
}