package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceDTO {
    Long idMaintenance;
    LocalDate dateDebut;
    LocalDate dateFin;
    String description;
    VehiculeResumeDTO vehicule;
}
