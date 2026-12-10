package tn.esprit.moatazachour4ssa15.Services;

import tn.esprit.moatazachour4ssa15.Web.DTO.PaiementRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.PaiementResponseDTO;

import java.util.List;

public interface IPaiementService {
    PaiementResponseDTO create(PaiementRequestDTO request);
    PaiementResponseDTO getById(Long id);
    PaiementResponseDTO update(Long id, PaiementRequestDTO request);
    void delete(Long id);
    List<PaiementResponseDTO> getAll();
}
