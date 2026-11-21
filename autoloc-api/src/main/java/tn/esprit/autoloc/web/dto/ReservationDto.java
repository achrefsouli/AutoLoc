package tn.esprit.autoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.statutReservation;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDto {
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private statutReservation statut;
    private Long idContrat;
    private Long idClient;
    private Long idVehicule;
}
