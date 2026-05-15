package sn.edu.isepat.dbe.GestionScolaire;

import org.springframework.stereotype.Service;
import sn.edu.isepat.dbe.GestionScolaire.dto.InscriptionDto;
import sn.edu.isepat.dbe.GestionScolaire.exception.ApiErrorCode;
import sn.edu.isepat.dbe.GestionScolaire.exception.ApiException;
import sn.edu.isepat.dbe.GestionScolaire.init.Inscription;
import sn.edu.isepat.dbe.GestionScolaire.repository.Apprenant;
import sn.edu.isepat.dbe.GestionScolaire.repository.ApprenantRepositories;

@Service
public class InscriptionService {
    private final ApprenantRepositories apprenantRepositories;

    public InscriptionService(ApprenantRepositories apprenantRepositories) {
        this.apprenantRepositories = apprenantRepositories;
    }

    public void inscrire(InscriptionDto inscriptionDto) {


        if (inscriptionDto.getNom() == null || inscriptionDto.getNom().isBlank()) {
            throw new ApiException(ApiErrorCode.APPRENANT_NOM_VIDE, "Le nom est obligatoire");
        }

        if (inscriptionDto.getPrenom() == null || inscriptionDto.getPrenom().isBlank()) {
            throw new ApiException(ApiErrorCode.APPRENANT_PRENOM_VIDE, "Le prénom est obligatoire");
        }


        if (inscriptionDto.getEmail() == null || inscriptionDto.getEmail().isBlank()) {
            throw new ApiException(ApiErrorCode.APPRENANT_EMAIL_INVALIDE, "L'email est obligatoire");
        }


        if (apprenantRepositories.existsByEmail(inscriptionDto.getEmail())) {
            throw new ApiException(ApiErrorCode.APPRENANT_EMAIL_DEJA_EXISTANT, "Cet email existe déjà");
        }


        if (inscriptionDto.getGenre() == null) {
            throw new ApiException(ApiErrorCode.GENRE_INVALIDE, "Le genre est obligatoire (MASCULIN ou FEMININ)");
        }


        if (inscriptionDto.getPromo() == null || inscriptionDto.getPromo() <= 0) {
            throw new ApiException(ApiErrorCode.APPRENANT_PROMO_INVALIDE, "La promo est invalide");
        }


        Apprenant apprenant = Apprenant.builder()
                .prenom(inscriptionDto.getPrenom())
                .nom(inscriptionDto.getNom())
                .etranger(inscriptionDto.isEtranger())
                .adresse(inscriptionDto.getAdresse())
                .email(inscriptionDto.getEmail())
                .promo(inscriptionDto.getPromo())
                .genre(inscriptionDto.getGenre())
                .telephone(inscriptionDto.getTelephone())
                .build();

        apprenantRepositories.save(apprenant);
    }
}