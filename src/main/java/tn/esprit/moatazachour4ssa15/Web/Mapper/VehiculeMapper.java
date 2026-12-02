package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import tn.esprit.moatazachour4ssa15.Domain.Vehicule;
import tn.esprit.moatazachour4ssa15.Web.DTO.VehiculeDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.VehiculeResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring", uses = {AgenceMapper.class, EquipementMapper.class})
public interface VehiculeMapper {

    VehiculeDTO toDto(Vehicule vehicule);

    List<VehiculeDTO> toDtoList(List<Vehicule> vehicules);

    VehiculeResumeDTO toResumeDto(Vehicule vehicule);
}
