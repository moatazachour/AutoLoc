package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.*;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IAgenceRepository;
import tn.esprit.moatazachour4ssa15.Repositories.IEquipementRepository;
import tn.esprit.moatazachour4ssa15.Repositories.IVehiculeRepository;
import tn.esprit.moatazachour4ssa15.Services.IVehiculeService;
import tn.esprit.moatazachour4ssa15.Web.DTO.VehiculeRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.VehiculeResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class VehiculeService implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;
    private final IAgenceRepository agenceRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public VehiculeResponseDTO create(VehiculeRequestDTO request) {
        validate(request);

        Vehicule vehicule = vehiculeMapper.toEntity(request);
        // Un véhicule neuf démarre toujours DISPONIBLE ; la location et la
        // maintenance feront ensuite évoluer ce statut.
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        if (request.getIdAgence() != null) {
            vehicule.setAgence(findAgence(request.getIdAgence()));
        }

        return vehiculeMapper.toResponseDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public VehiculeResponseDTO getById(Long id) {
        return vehiculeMapper.toResponseDto(findEntity(id));
    }

    @Override
    public VehiculeResponseDTO update(Long id, VehiculeRequestDTO request) {
        Vehicule vehicule = findEntity(id);
        validate(request);

        vehicule.setImmatriculation(request.getImmatriculation());
        vehicule.setMarque(request.getMarque());
        vehicule.setModele(request.getModele());
        vehicule.setCategorie(request.getCategorie());
        vehicule.setTarifJournalier(request.getTarifJournalier());
        // Statut et équipements ne sont pas modifiables ici : seuls les
        // endpoints d'affectation et les cycles métier les font évoluer.
        if (request.getIdAgence() != null) {
            vehicule.setAgence(findAgence(request.getIdAgence()));
        }

        return vehiculeMapper.toResponseDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public void delete(Long id) {
        vehiculeRepository.delete(findEntity(id));
    }

    @Override
    public List<VehiculeResponseDTO> getAll() {
        return vehiculeMapper.toResponseDtoList(vehiculeRepository.findAll());
    }

    @Override
    public List<VehiculeResponseDTO> rechercheParCategorieEtNomAgence(CategorieVehicule category, String nomAgence) {
        return vehiculeMapper.toResponseDtoList(vehiculeRepository.rechercheParCategorieEtNomAgence(category, nomAgence));
    }

    @Override
    public VehiculeResponseDTO assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = findEntity(idVehicule);
        //Affectation Agence a Vehicule
        vehicule.setAgence(findAgence(idAgence));
        return vehiculeMapper.toResponseDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public VehiculeResponseDTO unassignedAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = findEntity(idVehicule);

        // Désaffectation Agence de Vehicule
        vehicule.setAgence(null);
        return vehiculeMapper.toResponseDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public VehiculeResponseDTO assignedToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findEntity(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement).orElseThrow(() ->
                new ResourceNotFoundException("Equipement", idEquipement));
        //Affectation Equipement a Vehicule
        vehicule.getEquipements().add(equipement);
        return vehiculeMapper.toResponseDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public VehiculeResponseDTO unassignedEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findEntity(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement).orElseThrow(() ->
                new ResourceNotFoundException("Equipement", idEquipement));
        // on enlève le fils du parent :
        vehicule.getEquipements().remove(equipement);
        return vehiculeMapper.toResponseDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public VehiculeResponseDTO addVehiculeWithEquipementAndAssignToAgence(VehiculeRequestDTO request, Long idAgence) {
        validate(request);

        Vehicule vehicule = vehiculeMapper.toEntity(request);
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        vehicule.setAgence(findAgence(idAgence));

        return vehiculeMapper.toResponseDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public List<VehiculeResponseDTO> getByCategory(CategorieVehicule category) {
        return List.of();
    }

    @Override
    public List<VehiculeResponseDTO> getByCategoryAndTarifJournalierBetween(CategorieVehicule category, BigDecimal min, BigDecimal max) {
        return List.of();
    }

    @Override
    public List<VehiculeResponseDTO> getByCategoryAndNomAgence(CategorieVehicule category, String nomAgence) {
        return vehiculeMapper
                .toResponseDtoList(vehiculeRepository.rechercheParCategorieEtNomAgence(category, nomAgence));
    }

    @Override
    public List<VehiculeResponseDTO> getVehiculeWithEmailClient(String email) {
        return vehiculeMapper
                .toResponseDtoList(vehiculeRepository.getVehiculeWithEmailClient(email));
    }

//    @Scheduled(cron = "*/15 * * * * *")
//    public void alert() {
//        log.info("alert");
//    }

    private Vehicule findEntity(Long id) {
        return vehiculeRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Vehicle", id));
    }

    private Agence findAgence(Long idAgence) {
        return agenceRepository.findById(idAgence).orElseThrow(() ->
                new ResourceNotFoundException("Agence", idAgence));
    }

    private void validate(VehiculeRequestDTO request) {
        if (request.getImmatriculation() == null || request.getImmatriculation().isBlank()) {
            throw new IllegalArgumentException("L'immatriculation du véhicule est obligatoire");
        }
        if (request.getMarque() == null || request.getMarque().isBlank()) {
            throw new IllegalArgumentException("La marque du véhicule est obligatoire");
        }
        if (request.getModele() == null || request.getModele().isBlank()) {
            throw new IllegalArgumentException("Le modèle du véhicule est obligatoire");
        }
        if (request.getCategorie() == null) {
            throw new IllegalArgumentException("La catégorie du véhicule est obligatoire");
        }
        if (request.getTarifJournalier() == null || request.getTarifJournalier().signum() < 0) {
            throw new IllegalArgumentException("Le tarif journalier du véhicule doit être positif");
        }
    }
}
