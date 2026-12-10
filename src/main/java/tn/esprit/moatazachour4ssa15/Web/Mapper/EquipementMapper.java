package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.moatazachour4ssa15.Domain.Equipement;
import tn.esprit.moatazachour4ssa15.Web.DTO.EquipementRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.EquipementResponseDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipementMapper {

    /**
     * La liste vehicules (ManyToMany) n'est pas exposée : elle n'est donc
     * pas mappée.
     */
    @Mapping(source = "idEquipement", target = "idEquipement")
    @Mapping(source = "libelle", target = "libelle")
    EquipementResponseDTO toResponseDto(Equipement equipement);

    List<EquipementResponseDTO> toResponseDtoList(List<Equipement> equipements);

    @Mapping(source = "libelle", target = "libelle")
    @Mapping(target = "idEquipement", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    Equipement toEntity(EquipementRequestDTO request);
}
