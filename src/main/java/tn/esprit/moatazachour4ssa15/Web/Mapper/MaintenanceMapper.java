package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import tn.esprit.moatazachour4ssa15.Domain.Maintenance;
import tn.esprit.moatazachour4ssa15.Web.DTO.MaintenanceDTO;

import java.util.List;

@Mapper(componentModel = "spring", uses = VehiculeMapper.class)
public interface MaintenanceMapper {

    MaintenanceDTO toDto(Maintenance maintenance);

    List<MaintenanceDTO> toDtoList(List<Maintenance> maintenances);
}
