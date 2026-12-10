package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.moatazachour4ssa15.Domain.Reservation;
import tn.esprit.moatazachour4ssa15.Web.DTO.ReservationRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ReservationResponseDTO;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ClientMapper.class, VehiculeMapper.class})
public interface ReservationMapper {

    @Mapping(source = "idReservation", target = "idReservation")
    @Mapping(source = "dateDebut", target = "dateDebut")
    @Mapping(source = "dateFin", target = "dateFin")
    @Mapping(source = "statut", target = "statut")
    @Mapping(source = "client", target = "client")
    @Mapping(source = "vehicle", target = "vehicule")
    @Mapping(source = "contrat.idContrat", target = "idContrat")
    ReservationResponseDTO toResponseDto(Reservation reservation);

    List<ReservationResponseDTO> toResponseDtoList(List<Reservation> reservations);

    @Mapping(source = "dateDebut", target = "dateDebut")
    @Mapping(source = "dateFin", target = "dateFin")
    @Mapping(target = "idReservation", ignore = true)
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "vehicle", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Reservation toEntity(ReservationRequestDTO request);
}
