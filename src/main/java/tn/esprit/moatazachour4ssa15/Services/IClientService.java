package tn.esprit.moatazachour4ssa15.Services;

import tn.esprit.moatazachour4ssa15.Web.DTO.ClientRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ClientResponseDTO;

import java.util.List;

public interface IClientService {
    ClientResponseDTO create(ClientRequestDTO request);
    ClientResponseDTO getById(Long id);
    ClientResponseDTO update(Long id, ClientRequestDTO request);
    void delete(Long id);
    List<ClientResponseDTO> getAll();
}
