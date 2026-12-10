package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.List;

/**
 * Corps de requête (POST / PUT) d'un contrat.
 * <p>
 * {@code valide} et {@code dateSignature} sont volontairement absents : le service
 * date la signature à la création et laisse le contrat non validé, la validation
 * étant une décision métier et non une donnée envoyée par le client. Les paiements
 * peuvent être fournis à la création ; le service les rattache alors au contrat.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContratRequestDTO {
    BigDecimal montantTotal;
    List<PaiementRequestDTO> paiements;
}
