package sn.edu.isepat.dbe.GestionScolaire.exception;

public enum ApiErrorCode {


    APPRENANT_EMAIL_INVALIDE("APP_001"),
    APPRENANT_EMAIL_DEJA_EXISTANT("APP_002"),
    APPRENANT_NOM_VIDE("APP_003"),
    APPRENANT_PRENOM_VIDE("APP_004"),
    APPRENANT_TELEPHONE_INVALIDE("APP_005"),
    APPRENANT_PROMO_INVALIDE("APP_006"),


    GENRE_INVALIDE("GEN_001"),

    CHAMP_OBLIGATOIRE_MANQUANT("GEN_002");

    private final String code;

    ApiErrorCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}