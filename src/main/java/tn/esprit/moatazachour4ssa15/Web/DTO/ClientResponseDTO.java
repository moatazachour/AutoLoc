package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

/**
 * Représentation renvoyée par l'API d'un Client.
 * numPermis reste en base mais n'est jamais exposé.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientResponseDTO {
    Long idClient;
    String nom;
    String prenom;
    String email;
    String telephone;
    LocalDate dateInscription;
}
