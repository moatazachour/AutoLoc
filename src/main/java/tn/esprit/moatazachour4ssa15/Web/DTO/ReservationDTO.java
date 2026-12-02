package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.moatazachour4ssa15.Domain.StatutReservation;

import java.time.LocalDate;


@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationDTO {
    Long idReservation;
    LocalDate dateDebut;
    LocalDate dateFin;
    StatutReservation statut;
    ClientResumeDTO client;
    VehiculeResumeDTO vehicule;
    Long idContrat;
}
