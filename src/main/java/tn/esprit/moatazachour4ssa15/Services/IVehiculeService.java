package tn.esprit.moatazachour4ssa15.Services;

import tn.esprit.moatazachour4ssa15.Domain.CategorieVehicule;
import tn.esprit.moatazachour4ssa15.Web.DTO.VehiculeRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.VehiculeResponseDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    VehiculeResponseDTO create(VehiculeRequestDTO request);

    VehiculeResponseDTO getById(Long id);

    VehiculeResponseDTO update(Long id, VehiculeRequestDTO request);

    void delete(Long id);

    List<VehiculeResponseDTO> getAll();

    List<VehiculeResponseDTO> rechercheParCategorieEtNomAgence(CategorieVehicule category, String nomAgence);

    VehiculeResponseDTO assignVehiculeToAgence(Long idVehicule, Long idAgence);

    VehiculeResponseDTO unassignedAgence(Long idVehicule, Long idAgence);

    VehiculeResponseDTO assignedToEquipement(Long idVehicule, Long idEquipement);

    VehiculeResponseDTO unassignedEquipement(Long idVehicule, Long idEquipement);

    VehiculeResponseDTO addVehiculeWithEquipementAndAssignToAgence(VehiculeRequestDTO request, Long idAgence);

    List<VehiculeResponseDTO> getByCategory(CategorieVehicule category);

    List<VehiculeResponseDTO> getByCategoryAndTarifJournalierBetween(CategorieVehicule category, BigDecimal min, BigDecimal max);

    List<VehiculeResponseDTO> getByCategoryAndNomAgence(CategorieVehicule category, String nomAgence);

    List<VehiculeResponseDTO> getVehiculeWithEmailClient(String email);

    //void alert();

}
