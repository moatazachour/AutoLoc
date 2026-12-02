package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.moatazachour4ssa15.Domain.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaiementDTO {
    Long idPaiement;
    BigDecimal montant;
    LocalDate datePaiement;
    ModePaiement modePaiement;
    Long idContrat;
}
