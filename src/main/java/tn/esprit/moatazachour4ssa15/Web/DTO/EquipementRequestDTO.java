package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * Corps de requête (POST / PUT) d'un équipement.
 * <p>
 * La liste {@code vehicules} (ManyToMany) reste côté serveur : les affectations
 * passent par les endpoints dédiés du véhicule.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EquipementRequestDTO {
    String libelle;
}
