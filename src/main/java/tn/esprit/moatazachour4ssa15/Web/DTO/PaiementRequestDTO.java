package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.moatazachour4ssa15.Domain.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Corps de requête d'un paiement.
 * <p>
 * Utilisé isolément (avec {@code idContrat}) ou imbriqué dans une requête de
 * contrat, où {@code idContrat} est alors ignoré : le service rattache le
 * paiement au contrat en cours de création.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaiementRequestDTO {
    BigDecimal montant;
    LocalDate datePaiement;
    ModePaiement modePaiement;
    Long idContrat;
}
