package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * Représentation renvoyée par l'API d'une Agence.
 * Les collections vehicules et employees ne sont pas exposées.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgenceResponseDTO {
    Long idAgence;
    String nom;
    String ville;
    String adresse;
    String telephone;
}
