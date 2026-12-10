package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.moatazachour4ssa15.Domain.Agence;
import tn.esprit.moatazachour4ssa15.Web.DTO.AgenceRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.AgenceResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.AgenceResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgenceMapper {

    @Mapping(source = "idAgence", target = "idAgence")
    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "ville", target = "ville")
    @Mapping(source = "adresse", target = "adresse")
    @Mapping(source = "telephone", target = "telephone")
    AgenceResponseDTO toResponseDto(Agence agence);

    List<AgenceResponseDTO> toResponseDtoList(List<Agence> agences);

    @Mapping(source = "idAgence", target = "idAgence")
    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "ville", target = "ville")
    AgenceResumeDTO toResumeDto(Agence agence);

    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "ville", target = "ville")
    @Mapping(source = "adresse", target = "adresse")
    @Mapping(source = "telephone", target = "telephone")
    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employees", ignore = true)
    Agence toEntity(AgenceRequestDTO request);
}
