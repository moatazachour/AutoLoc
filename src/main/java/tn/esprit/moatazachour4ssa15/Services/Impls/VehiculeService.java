package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Agence;
import tn.esprit.moatazachour4ssa15.Domain.Equipement;
import tn.esprit.moatazachour4ssa15.Domain.Vehicule;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IAgenceRepository;
import tn.esprit.moatazachour4ssa15.Repositories.IEquipementRepository;
import tn.esprit.moatazachour4ssa15.Repositories.IVehiculeRepository;
import tn.esprit.moatazachour4ssa15.Services.IVehiculeService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class VehiculeService implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;
    private final IAgenceRepository agenceRepository;

    @Override
    public Vehicule create(Vehicule vehicule) {
        validate(vehicule);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getById(Long id) {
        return vehiculeRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Vehicle", id));
    }

    @Override
    public Vehicule update(Vehicule vehicule) {
        getById(vehicule.getIdVehicule());
        validate(vehicule);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void delete(Long id) {
        vehiculeRepository.delete(getById(id));
    }

    @Override
    public List<Vehicule> getAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getById(idVehicule);
        Agence agence = agenceRepository.findById(idAgence).orElseThrow(() ->
                new ResourceNotFoundException("Agence", idAgence));
        //Affectation Agence a Vehicule
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignedAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getById(idVehicule);

        // Désaffectation Agence de Vehicule
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignedToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement).orElseThrow(() ->
                new ResourceNotFoundException("Equipement", idEquipement));
        //Affectation Equipement a Vehicule
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignedEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement).orElseThrow(() ->
                new ResourceNotFoundException("Equipement", idEquipement));
        // on enlève le fils du parent :
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeWithEquipementAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence).orElseThrow(() ->
                new ResourceNotFoundException("Agence", idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    private void validate(Vehicule vehicule) {
        if (vehicule.getImmatriculation() == null || vehicule.getImmatriculation().isBlank()) {
            throw new IllegalArgumentException("L'immatriculation du véhicule est obligatoire");
        }
        if (vehicule.getMarque() == null || vehicule.getMarque().isBlank()) {
            throw new IllegalArgumentException("La marque du véhicule est obligatoire");
        }
        if (vehicule.getModele() == null || vehicule.getModele().isBlank()) {
            throw new IllegalArgumentException("Le modèle du véhicule est obligatoire");
        }
        if (vehicule.getCategorie() == null) {
            throw new IllegalArgumentException("La catégorie du véhicule est obligatoire");
        }
        if (vehicule.getStatut() == null) {
            throw new IllegalArgumentException("Le statut du véhicule est obligatoire");
        }
        if (vehicule.getTarifJournalier() == null || vehicule.getTarifJournalier().signum() < 0) {
            throw new IllegalArgumentException("Le tarif journalier du véhicule doit être positif");
        }
    }
}
