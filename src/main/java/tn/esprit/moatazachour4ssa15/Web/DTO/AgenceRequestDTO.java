package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * Corps de requête (POST / PUT) d'une agence.
 * <p>
 * Aucun identifiant : il vient de l'URL ({@code PUT /agences/{id}}) ou de la base
 * ({@code POST}). Les collections {@code vehicules} et {@code employees} sont gérées
 * par leurs propres endpoints (affectations), jamais par le client.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgenceRequestDTO {
    String nom;
    String ville;
    String adresse;
    String telephone;
}
