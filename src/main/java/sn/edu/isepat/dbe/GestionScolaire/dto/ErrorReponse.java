package sn.edu.isepat.dbe.GestionScolaire.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ErrorReponse(Integer status, String message, LocalDateTime timestamp) {

}
