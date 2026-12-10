package tn.esprit.moatazachour4ssa15.Services;

import tn.esprit.moatazachour4ssa15.Web.DTO.MaintenanceRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.MaintenanceResponseDTO;

import java.util.List;

public interface IMaintenanceService {
    MaintenanceResponseDTO create(MaintenanceRequestDTO request);
    MaintenanceResponseDTO getById(Long id);
    MaintenanceResponseDTO update(Long id, MaintenanceRequestDTO request);
    void delete(Long id);
    List<MaintenanceResponseDTO> getAll();
}
