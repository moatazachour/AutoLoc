package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * Version exposée par l'API d'un Equipement.
 * La liste {@code vehicules} (ManyToMany) n'est pas exposée.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EquipementDTO {
    Long idEquipement;
    String libelle;
}
