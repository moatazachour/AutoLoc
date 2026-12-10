package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.moatazachour4ssa15.Domain.StatutReservation;

import java.time.LocalDate;

/**
 * Représentation renvoyée par l'API d'une Réservation.
 * Le client et le véhicule sont exposés sous forme résumée, le contrat par son
 * identifiant seulement.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationResponseDTO {
    Long idReservation;
    LocalDate dateDebut;
    LocalDate dateFin;
    StatutReservation statut;
    ClientResumeDTO client;
    VehiculeResumeDTO vehicule;
    Long idContrat;
}
