package sn.edu.isepat.dbe.GestionScolaire.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isepat.dbe.GestionScolaire.init.Inscription;

public interface InscriptionRepository extends JpaRepository<Inscription, Integer> {

}
