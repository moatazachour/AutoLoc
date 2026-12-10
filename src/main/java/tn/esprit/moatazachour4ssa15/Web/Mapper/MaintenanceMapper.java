package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.moatazachour4ssa15.Domain.Maintenance;
import tn.esprit.moatazachour4ssa15.Web.DTO.MaintenanceRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.MaintenanceResponseDTO;

import java.util.List;

@Mapper(componentModel = "spring", uses = VehiculeMapper.class)
public interface MaintenanceMapper {

    @Mapping(source = "idMaintenance", target = "idMaintenance")
    @Mapping(source = "dateDebut", target = "dateDebut")
    @Mapping(source = "dateFin", target = "dateFin")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "vehicule", target = "vehicule")
    MaintenanceResponseDTO toResponseDto(Maintenance maintenance);

    List<MaintenanceResponseDTO> toResponseDtoList(List<Maintenance> maintenances);

    @Mapping(source = "dateDebut", target = "dateDebut")
    @Mapping(source = "dateFin", target = "dateFin")
    @Mapping(source = "description", target = "description")
    @Mapping(target = "idMaintenance", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    Maintenance toEntity(MaintenanceRequestDTO request);
}
