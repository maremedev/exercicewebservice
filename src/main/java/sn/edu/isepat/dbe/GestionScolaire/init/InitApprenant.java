package sn.edu.isepat.dbe.GestionScolaire.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepat.dbe.GestionScolaire.repository.Apprenant;
import sn.edu.isepat.dbe.GestionScolaire.repository.ApprenantRepositories;
import sn.edu.isepat.dbe.GestionScolaire.repository.Genre;

@Slf4j
@RequiredArgsConstructor
@Component
public class InitApprenant implements CommandLineRunner {

    double tauxEtranger = 0.2;
    double tauxFille = 0.5;
    int nbApprenant = 100;

    private final ApprenantRepositories apprenantRepositories;

    @Override
    public void run(String... args) {
        log.info("Init Apprenant");
        generedApprenant(nbApprenant, 1);
    }

    public void generedApprenant(int nbre, int promo) {
        for (int i = 0; i < nbre; i++) {

            String nom;
            String prenom;
            Genre genre;
            boolean etranger;

            double aleaEtranger = Math.random();
            double aleaFille = Math.random();

            if (aleaEtranger < tauxEtranger) {
                nom = DataUtils.getRandom(DataUtils.noms_africains);
                etranger = true;

                if (aleaFille < tauxFille) {
                    prenom = DataUtils.getRandom(DataUtils.prenoms_filles_africains);
                    genre = Genre.FEMININ;
                } else {
                    prenom = DataUtils.getRandom(DataUtils.prenoms_garcons_africains);
                    genre = Genre.MASCULIN;
                }

            } else {
                nom = DataUtils.getRandom(DataUtils.noms_senegalais);
                etranger = false;

                if (aleaFille < tauxFille) {
                    prenom = DataUtils.getRandom(DataUtils.prenoms_filles_senegalais);
                    genre = Genre.FEMININ;
                } else {
                    prenom = DataUtils.getRandom(DataUtils.prenoms_garcons_senegalais);
                    genre = Genre.MASCULIN;
                }
            }

            Apprenant apprenant = new Apprenant();
            apprenant.setNom(nom);
            apprenant.setPrenom(prenom);
            apprenant.setGenre(genre);
            apprenant.setEtranger(etranger);
            apprenant.setPromo(promo);

            apprenantRepositories.save(apprenant);
        }

        log.info("{} apprenants générés pour la promo {}", nbre, promo);
    }
}