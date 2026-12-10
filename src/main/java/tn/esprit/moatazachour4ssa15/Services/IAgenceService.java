package tn.esprit.moatazachour4ssa15.Services;

import tn.esprit.moatazachour4ssa15.Web.DTO.AgenceRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.AgenceResponseDTO;

import java.util.List;

public interface IAgenceService {
    AgenceResponseDTO create(AgenceRequestDTO request);
    AgenceResponseDTO getById(Long id);
    AgenceResponseDTO update(Long id, AgenceRequestDTO request);
    void delete(Long id);
    List<AgenceResponseDTO> getAll();
}
