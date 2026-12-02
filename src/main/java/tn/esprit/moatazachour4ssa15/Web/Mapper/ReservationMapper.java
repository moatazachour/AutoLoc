package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.moatazachour4ssa15.Domain.Reservation;
import tn.esprit.moatazachour4ssa15.Web.DTO.ReservationDTO;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ClientMapper.class, VehiculeMapper.class})
public interface ReservationMapper {

    @Mapping(target = "vehicule", source = "vehicle")
    @Mapping(target = "idContrat", source = "contrat.idContrat")
    ReservationDTO toDto(Reservation reservation);

    List<ReservationDTO> toDtoList(List<Reservation> reservations);
}
