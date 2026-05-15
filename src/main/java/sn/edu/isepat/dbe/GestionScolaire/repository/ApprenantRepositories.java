package sn.edu.isepat.dbe.GestionScolaire.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ApprenantRepositories extends JpaRepository<Apprenant, Integer> {
    boolean existsByEmail(String email);

}
