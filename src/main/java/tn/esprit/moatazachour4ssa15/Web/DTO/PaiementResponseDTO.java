package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.moatazachour4ssa15.Domain.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Représentation renvoyée par l'API d'un Paiement.
 * Le contrat est exposé par son identifiant uniquement.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaiementResponseDTO {
    Long idPaiement;
    BigDecimal montant;
    LocalDate datePaiement;
    ModePaiement modePaiement;
    Long idContrat;
}
