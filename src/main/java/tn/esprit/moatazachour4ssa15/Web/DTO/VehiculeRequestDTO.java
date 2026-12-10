package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.moatazachour4ssa15.Domain.CategorieVehicule;

import java.math.BigDecimal;

/**
 * Corps de requête (POST / PUT) d'un véhicule.
 * <p>
 * {@code statut} est volontairement absent : un véhicule neuf est créé par le
 * service avec le statut {@code DISPONIBLE}, puis la location et la maintenance
 * le font évoluer. Les réservations et les équipements sont gérés par leurs
 * endpoints d'affectation ({@code /vehicules/{id}/equipements/{idEquipement}}).
 * {@code idAgence} est facultatif et permet d'affecter le véhicule dès sa création.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehiculeRequestDTO {
    String immatriculation;
    String marque;
    String modele;
    CategorieVehicule categorie;
    BigDecimal tarifJournalier;
    Long idAgence;
}
