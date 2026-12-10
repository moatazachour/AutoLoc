package tn.esprit.moatazachour4ssa15.Services;

import tn.esprit.moatazachour4ssa15.Web.DTO.ContratRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ContratResponseDTO;

import java.util.List;

public interface IContratService {
    ContratResponseDTO create(ContratRequestDTO request);
    ContratResponseDTO getById(Long id);
    ContratResponseDTO update(Long id, ContratRequestDTO request);
    void delete(Long id);
    List<ContratResponseDTO> getAll();
}
