package sn.edu.isepat.dbe.GestionScolaire.init;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepat.dbe.GestionScolaire.InscriptionService;
import sn.edu.isepat.dbe.GestionScolaire.dto.InscriptionDto;
import sn.edu.isepat.dbe.GestionScolaire.exception.ApiException;
import sn.edu.isepat.dbe.GestionScolaire.repository.Genre;

import java.time.LocalDate;

@Slf4j
@Component
public class TestInscriptionService implements CommandLineRunner {

    private final InscriptionService inscriptionService;

    public TestInscriptionService(InscriptionService inscriptionService) {
        this.inscriptionService = inscriptionService;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Inscription service started");

        testerInscription("Test 1 - Normal", InscriptionDto.builder()
                .prenom("Abdou")
                .nom("Diop")
                .etranger(false)
                .telephone("TS60F")
                .email("abdou@email.com")
                .promo(6)
                .montant(75000.0)
                .dateInscription(LocalDate.now())
                .adresse("Medina")
                .genre(Genre.MASCULIN)
                .build());

        testerInscription("Test 2 - Email existant", InscriptionDto.builder()
                .prenom("Abdou")
                .nom("Diop")
                .etranger(false)
                .email("abdou@email.com")
                .promo(6)
                .genre(Genre.MASCULIN)
                .build());

        testerInscription("Test 3 - Nom vide", InscriptionDto.builder()
                .prenom("Fatou")
                .nom("")
                .etranger(false)
                .email("fatou@email.com")
                .promo(6)
                .genre(Genre.FEMININ)
                .build());

        testerInscription("Test 4 - Genre null", InscriptionDto.builder()
                .prenom("Moussa")
                .nom("Sow")
                .etranger(false)
                .email("moussa@email.com")
                .promo(6)
                .genre(null)
                .build());

        testerInscription("Test 5 - Promo null", InscriptionDto.builder()
                .prenom("Awa")
                .nom("Ndiaye")
                .etranger(false)
                .email("awa@email.com")
                .promo(null)
                .genre(Genre.FEMININ)
                .build());

        log.info("Test Inscription service finished");
    }
    private void testerInscription(String nomTest, InscriptionDto dto) {
        try {
            inscriptionService.inscrire(dto);
            log.info("{} SUCCÈS", nomTest);
        } catch (ApiException e) {
            log.error(" {} ERREUR [{}] : {}", nomTest, e.getErrorCode().getCode(), e.getMessage());
        }
    }
}