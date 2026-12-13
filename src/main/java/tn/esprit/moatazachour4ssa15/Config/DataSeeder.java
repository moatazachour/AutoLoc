package tn.esprit.moatazachour4ssa15.Config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.moatazachour4ssa15.Domain.*;
import tn.esprit.moatazachour4ssa15.Repositories.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Remplit la base autoloc_db avec un jeu de données de démonstration, une seule fois.
 * Les agences et les équipements déjà présents sont réutilisés (pas de doublon),
 * et aucune donnée existante n'est supprimée.
 */
@Slf4j
@RequiredArgsConstructor
@Component
public class DataSeeder implements CommandLineRunner {

    private static final String MARQUEUR = "nour.trabelsi@mail.tn";

    private final IAgenceRepository agenceRepository;
    private final IEmployeeRepository employeeRepository;
    private final IClientRepository clientRepository;
    private final IEquipementRepository equipementRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;
    private final IMaintenanceRepository maintenanceRepository;

    private Map<String, Agence> agences;
    private Map<String, Equipement> equipements;
    private Map<String, Vehicule> vehicules;

    @Override
    @Transactional
    public void run(String... args) {
        boolean dejaRempli = clientRepository.findAll().stream()
                .anyMatch(c -> MARQUEUR.equalsIgnoreCase(c.getEmail()));
        if (dejaRempli) {
            log.info("DataSeeder : les données de démonstration sont déjà présentes, aucun remplissage.");
            return;
        }

        agences = new HashMap<>();
        agenceRepository.findAll().forEach(a -> agences.put(a.getNom(), a));
        equipements = new HashMap<>();
        equipementRepository.findAll().forEach(e -> equipements.put(e.getLibelle(), e));
        vehicules = new HashMap<>();
        vehiculeRepository.findAll().forEach(v -> vehicules.put(v.getImmatriculation(), v));

        // --- Agences ---
        Agence tunis = getOrCreateAgence("AutoLoc Tunis", "Tunis", "12 rue du Lac, Les Berges du Lac", "71234567");
        Agence sousse = getOrCreateAgence("AutoLoc Sousse", "Sousse", "45 avenue Habib Bourguiba", "73234567");
        Agence sfax = getOrCreateAgence("AutoLoc Sfax", "Sfax", "8 route de Gremda", "74234567");

        // --- Employés ---
        employeeRepository.save(Employee.builder().nom("Ben Ali").prenom("Sami").role(RoleEmploye.AGENT).agence(tunis).build());
        employeeRepository.save(Employee.builder().nom("Trabelsi").prenom("Ines").role(RoleEmploye.MANAGER).agence(tunis).build());
        employeeRepository.save(Employee.builder().nom("Gharbi").prenom("Karim").role(RoleEmploye.AGENT).agence(sousse).build());
        employeeRepository.save(Employee.builder().nom("Bouazizi").prenom("Sonia").role(RoleEmploye.MANAGER).agence(sfax).build());

        // --- Clients ---
        Client nour = clientRepository.save(Client.builder()
                .nom("Trabelsi").prenom("Nour").email(MARQUEUR)
                .telephone("20123456").numPermis("TUN-2026-001").dateInscription(LocalDate.of(2025, 3, 12)).build());
        Client ahmed = clientRepository.save(Client.builder()
                .nom("Ben Salah").prenom("Ahmed").email("ahmed.bensalah@mail.tn")
                .telephone("21456789").numPermis("TUN-2026-002").dateInscription(LocalDate.of(2025, 6, 4)).build());
        Client leila = clientRepository.save(Client.builder()
                .nom("Mansour").prenom("Leila").email("leila.mansour@mail.tn")
                .telephone("22567890").numPermis("TUN-2026-003").dateInscription(LocalDate.of(2025, 9, 21)).build());
        Client mehdi = clientRepository.save(Client.builder()
                .nom("Jebali").prenom("Mehdi").email("mehdi.jebali@mail.tn")
                .telephone("23678901").numPermis("TUN-2026-004").dateInscription(LocalDate.of(2026, 1, 15)).build());
        Client rania = clientRepository.save(Client.builder()
                .nom("Khelifi").prenom("Rania").email("rania.khelifi@mail.tn")
                .telephone("24789012").numPermis("TUN-2026-005").dateInscription(LocalDate.of(2026, 4, 7)).build());

        // --- Équipements ---
        Equipement gps = getOrCreateEquipement("GPS");
        Equipement siegeBebe = getOrCreateEquipement("Siège bébé");
        Equipement bluetooth = getOrCreateEquipement("Bluetooth");
        Equipement climatisation = getOrCreateEquipement("Climatisation");
        Equipement cameraRecul = getOrCreateEquipement("Caméra de recul");

        // --- Véhicules ---
        Vehicule clio = getOrCreateVehicule("TUN-1234", "Renault", "Clio", CategorieVehicule.CITADINE,
                "85.00", StatutVehicule.DISPONIBLE, tunis, bluetooth, climatisation);
        Vehicule golf = getOrCreateVehicule("TUN-2345", "Volkswagen", "Golf", CategorieVehicule.BERLINE,
                "120.00", StatutVehicule.LOUE, tunis, gps, bluetooth, climatisation);
        Vehicule duster = getOrCreateVehicule("TUN-3456", "Dacia", "Duster", CategorieVehicule.SUV,
                "140.00", StatutVehicule.DISPONIBLE, tunis, gps, climatisation, cameraRecul);
        Vehicule kangoo = getOrCreateVehicule("TUN-4567", "Renault", "Kangoo", CategorieVehicule.UTILITAIRE,
                "110.00", StatutVehicule.DISPONIBLE, sousse, bluetooth);
        Vehicule polo = getOrCreateVehicule("TUN-5678", "Volkswagen", "Polo", CategorieVehicule.CITADINE,
                "90.00", StatutVehicule.DISPONIBLE, sousse, climatisation);
        Vehicule tucson = getOrCreateVehicule("TUN-6789", "Hyundai", "Tucson", CategorieVehicule.SUV,
                "170.00", StatutVehicule.DISPONIBLE, sousse, gps, cameraRecul, climatisation, siegeBebe);
        Vehicule partner = getOrCreateVehicule("TUN-7890", "Peugeot", "Partner", CategorieVehicule.UTILITAIRE,
                "115.00", StatutVehicule.MAINTENANCE, sfax, bluetooth);
        Vehicule picanto = getOrCreateVehicule("TUN-8901", "Kia", "Picanto", CategorieVehicule.CITADINE,
                "75.00", StatutVehicule.DISPONIBLE, sfax, climatisation);
        Vehicule passat = getOrCreateVehicule("TUN-9012", "Volkswagen", "Passat", CategorieVehicule.BERLINE,
                "155.00", StatutVehicule.DISPONIBLE, sfax, gps, bluetooth, climatisation, cameraRecul);

        // --- Contrats et paiements ---
        Contrat contrat1 = contratRepository.save(buildContrat(LocalDate.of(2026, 11, 2), "480.00", true,
                new PaiementBuilder("150.00", LocalDate.of(2026, 11, 2), ModePaiement.CARTE),
                new PaiementBuilder("330.00", LocalDate.of(2026, 11, 6), ModePaiement.VIREMENT)));

        Contrat contrat2 = contratRepository.save(buildContrat(LocalDate.of(2026, 12, 1), "360.00", true,
                new PaiementBuilder("360.00", LocalDate.of(2026, 12, 1), ModePaiement.ESPECE)));

        Contrat contrat3 = contratRepository.save(buildContrat(LocalDate.of(2026, 12, 5), "750.00", false,
                new PaiementBuilder("250.00", LocalDate.of(2026, 12, 5), ModePaiement.CARTE)));

        // --- Réservations ---
        reservationRepository.save(Reservation.builder()
                .dateDebut(LocalDate.of(2026, 11, 5)).dateFin(LocalDate.of(2026, 11, 9))
                .statut(StatutReservation.TERMINEE).client(nour).vehicle(clio).contrat(contrat1).build());
        reservationRepository.save(Reservation.builder()
                .dateDebut(LocalDate.of(2026, 12, 3)).dateFin(LocalDate.of(2026, 12, 5))
                .statut(StatutReservation.TERMINEE).client(ahmed).vehicle(polo).contrat(contrat2).build());
        reservationRepository.save(Reservation.builder()
                .dateDebut(LocalDate.of(2026, 12, 10)).dateFin(LocalDate.of(2026, 12, 15))
                .statut(StatutReservation.CONFIRMEE).client(leila).vehicle(tucson).contrat(contrat3).build());
        reservationRepository.save(Reservation.builder()
                .dateDebut(LocalDate.of(2026, 11, 20)).dateFin(LocalDate.of(2026, 11, 23))
                .statut(StatutReservation.TERMINEE).client(mehdi).vehicle(golf).build());
        reservationRepository.save(Reservation.builder()
                .dateDebut(LocalDate.of(2026, 12, 20)).dateFin(LocalDate.of(2026, 12, 22))
                .statut(StatutReservation.EN_ATTENTE).client(rania).vehicle(duster).build());
        reservationRepository.save(Reservation.builder()
                .dateDebut(LocalDate.of(2026, 12, 18)).dateFin(LocalDate.of(2026, 12, 27))
                .statut(StatutReservation.CONFIRMEE).client(nour).vehicle(passat).build());
        reservationRepository.save(Reservation.builder()
                .dateDebut(LocalDate.of(2026, 12, 8)).dateFin(LocalDate.of(2026, 12, 12))
                .statut(StatutReservation.ANNULEE).client(ahmed).vehicle(kangoo).build());

        // --- Maintenances ---
        maintenanceRepository.save(Maintenance.builder()
                .dateDebut(LocalDate.of(2026, 12, 6)).dateFin(LocalDate.of(2026, 12, 9))
                .description("Vidange et changement des filtres").vehicule(partner).build());
        maintenanceRepository.save(Maintenance.builder()
                .dateDebut(LocalDate.of(2026, 11, 15)).dateFin(LocalDate.of(2026, 11, 16))
                .description("Remplacement des plaquettes de frein").vehicule(golf).build());

        log.info("DataSeeder : données de démonstration insérées (agences, employés, clients, "
                + "équipements, véhicules, contrats, réservations, maintenances).");
    }

    private Agence getOrCreateAgence(String nom, String ville, String adresse, String telephone) {
        Agence existante = agences.get(nom);
        if (existante != null) {
            return existante;
        }
        Agence agence = agenceRepository.save(Agence.builder()
                .nom(nom).ville(ville).adresse(adresse).telephone(telephone).build());
        agences.put(nom, agence);
        return agence;
    }

    private Equipement getOrCreateEquipement(String libelle) {
        Equipement existant = equipements.get(libelle);
        if (existant != null) {
            return existant;
        }
        Equipement equipement = equipementRepository.save(Equipement.builder().libelle(libelle).build());
        equipements.put(libelle, equipement);
        return equipement;
    }

    private Vehicule getOrCreateVehicule(String immatriculation, String marque, String modele,
                                         CategorieVehicule categorie, String tarif, StatutVehicule statut,
                                         Agence agence, Equipement... equipementsVehicule) {
        Vehicule existant = vehicules.get(immatriculation);
        if (existant != null) {
            return existant;
        }
        Vehicule vehicule = vehiculeRepository.save(Vehicule.builder()
                .immatriculation(immatriculation).marque(marque).modele(modele)
                .categorie(categorie).tarifJournalier(new BigDecimal(tarif)).statut(statut)
                .agence(agence).equipements(new ArrayList<>(List.of(equipementsVehicule)))
                .build());
        vehicules.put(immatriculation, vehicule);
        return vehicule;
    }

    private Contrat buildContrat(LocalDate dateSignature, String montant, boolean valide,
                                 PaiementBuilder... paiements) {
        Contrat contrat = Contrat.builder()
                .dateSignature(dateSignature)
                .montantTotal(new BigDecimal(montant))
                .valide(valide)
                .paiements(new ArrayList<>())
                .build();
        for (PaiementBuilder pb : paiements) {
            Paiement paiement = Paiement.builder()
                    .montant(new BigDecimal(pb.montant))
                    .datePaiement(pb.datePaiement)
                    .modePaiement(pb.mode)
                    .contrat(contrat)
                    .build();
            contrat.getPaiements().add(paiement);
        }
        return contrat;
    }

    private record PaiementBuilder(String montant, LocalDate datePaiement, ModePaiement mode) {
    }
}
