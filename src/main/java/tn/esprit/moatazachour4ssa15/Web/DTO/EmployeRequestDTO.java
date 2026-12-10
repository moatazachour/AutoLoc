package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.moatazachour4ssa15.Domain.RoleEmploye;

/**
 * Corps de requête (POST / PUT) d'un employé.
 * <p>
 * L'agence est désignée par son identifiant ({@code idAgence}) et non par un objet
 * imbriqué : c'est le service qui charge l'agence réelle avant l'enregistrement.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeRequestDTO {
    String nom;
    String prenom;
    RoleEmploye role;
    Long idAgence;
}
