package tn.esprit.moatazachour4ssa15.Services;

import tn.esprit.moatazachour4ssa15.Web.DTO.EquipementRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.EquipementResponseDTO;

import java.util.List;

public interface IEquipementService {
    EquipementResponseDTO create(EquipementRequestDTO request);
    EquipementResponseDTO getById(Long id);
    EquipementResponseDTO update(Long id, EquipementRequestDTO request);
    void delete(Long id);
    List<EquipementResponseDTO> getAll();
}
