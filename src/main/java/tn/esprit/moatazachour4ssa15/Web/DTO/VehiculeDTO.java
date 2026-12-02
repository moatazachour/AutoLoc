package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.moatazachour4ssa15.Domain.CategorieVehicule;
import tn.esprit.moatazachour4ssa15.Domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehiculeDTO {
    Long idVehicule;
    String immatriculation;
    String marque;
    String modele;
    CategorieVehicule categorie;
    BigDecimal tarifJournalier;
    StatutVehicule statut;
    AgenceResumeDTO agence;
    List<EquipementDTO> equipements;
}
