package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.moatazachour4ssa15.Domain.RoleEmploye;

/**
 * Représentation renvoyée par l'API d'un Employé.
 * L'agence est exposée sous forme résumée.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeResponseDTO {
    Long idEmploye;
    String nom;
    String prenom;
    RoleEmploye role;
    AgenceResumeDTO agence;
}
