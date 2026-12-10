package tn.esprit.moatazachour4ssa15.Services;

import tn.esprit.moatazachour4ssa15.Web.DTO.ReservationRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ReservationResponseDTO;

import java.util.List;

public interface IReservationService {
    ReservationResponseDTO create(ReservationRequestDTO request);
    ReservationResponseDTO getById(Long id);
    ReservationResponseDTO update(Long id, ReservationRequestDTO request);
    void delete(Long id);
    List<ReservationResponseDTO> getAll();
}
