package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import tn.esprit.moatazachour4ssa15.Domain.Contrat;
import tn.esprit.moatazachour4ssa15.Web.DTO.ContratDTO;

import java.util.List;


@Mapper(componentModel = "spring", uses = PaiementMapper.class)
public interface ContratMapper {

    ContratDTO toDto(Contrat contrat);

    List<ContratDTO> toDtoList(List<Contrat> contrats);
}
