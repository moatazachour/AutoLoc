package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * Corps de requête (POST / PUT) d'un client.
 * <p>
 * {@code dateInscription} est volontairement absent : c'est le serveur qui la fixe
 * (date du jour) à la création du client. {@code numPermis} est accepté en entrée
 * mais n'est jamais renvoyé par l'API.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientRequestDTO {
    String nom;
    String prenom;
    String email;
    String telephone;
    String numPermis;
}
