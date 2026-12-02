package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import tn.esprit.moatazachour4ssa15.Domain.Equipement;
import tn.esprit.moatazachour4ssa15.Web.DTO.EquipementDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipementMapper {

    EquipementDTO toDto(Equipement equipement);

    List<EquipementDTO> toDtoList(List<Equipement> equipements);
}
