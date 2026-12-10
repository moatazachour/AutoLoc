package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

/**
 * Corps de requête (POST / PUT) d'une maintenance.
 * <p>
 * Le véhicule est désigné par {@code idVehicule} : le service le charge et
 * l'affecte, le client ne fournit jamais d'entité imbriquée.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceRequestDTO {
    LocalDate dateDebut;
    LocalDate dateFin;
    String description;
    Long idVehicule;
}
