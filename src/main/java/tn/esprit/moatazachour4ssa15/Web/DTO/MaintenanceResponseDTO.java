package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

/**
 * Représentation renvoyée par l'API d'une Maintenance.
 * Le véhicule est exposé sous forme résumée.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceResponseDTO {
    Long idMaintenance;
    LocalDate dateDebut;
    LocalDate dateFin;
    String description;
    VehiculeResumeDTO vehicule;
}
