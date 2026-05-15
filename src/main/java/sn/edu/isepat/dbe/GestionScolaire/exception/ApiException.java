package sn.edu.isepat.dbe.GestionScolaire.exception;

public class ApiException extends RuntimeException {

    private ApiErrorCode errorCode;

    public ApiException(ApiErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public ApiErrorCode getErrorCode() {
        return errorCode;
    }
}