package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.moatazachour4ssa15.Domain.Contrat;
import tn.esprit.moatazachour4ssa15.Web.DTO.ContratRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ContratResponseDTO;

import java.util.List;

@Mapper(componentModel = "spring", uses = PaiementMapper.class)
public interface ContratMapper {

    @Mapping(source = "idContrat", target = "idContrat")
    @Mapping(source = "dateSignature", target = "dateSignature")
    @Mapping(source = "montantTotal", target = "montantTotal")
    @Mapping(source = "valide", target = "valide")
    @Mapping(source = "paiements", target = "paiements")
    ContratResponseDTO toResponseDto(Contrat contrat);

    List<ContratResponseDTO> toResponseDtoList(List<Contrat> contrats);

    @Mapping(source = "montantTotal", target = "montantTotal")
    @Mapping(target = "idContrat", ignore = true)
    @Mapping(target = "dateSignature", ignore = true)
    @Mapping(target = "valide", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    Contrat toEntity(ContratRequestDTO request);
}
