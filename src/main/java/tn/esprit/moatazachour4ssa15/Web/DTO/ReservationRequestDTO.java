package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

/**
 * Corps de requête (POST / PUT) d'une réservation.
 * <p>
 * {@code statut} est volontairement absent : une réservation créée est toujours
 * {@code EN_ATTENTE}, c'est le service qui décide et fait évoluer ce statut.
 * Le client et le véhicule sont désignés par leur identifiant ; le contrat est
 * facultatif et permet de rattacher un contrat déjà existant.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationRequestDTO {
    LocalDate dateDebut;
    LocalDate dateFin;
    Long idClient;
    Long idVehicule;
    Long idContrat;
}
