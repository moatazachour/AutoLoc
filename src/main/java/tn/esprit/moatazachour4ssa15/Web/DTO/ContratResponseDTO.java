package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Représentation renvoyée par l'API d'un Contrat.
 * La réservation associée (côté inverse) n'est pas exposée.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContratResponseDTO {
    Long idContrat;
    LocalDate dateSignature;
    BigDecimal montantTotal;
    boolean valide;
    List<PaiementResponseDTO> paiements;
}
