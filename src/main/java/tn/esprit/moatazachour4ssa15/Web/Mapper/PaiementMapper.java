package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.moatazachour4ssa15.Domain.Paiement;
import tn.esprit.moatazachour4ssa15.Web.DTO.PaiementRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.PaiementResponseDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementMapper {

    @Mapping(source = "idPaiement", target = "idPaiement")
    @Mapping(source = "montant", target = "montant")
    @Mapping(source = "datePaiement", target = "datePaiement")
    @Mapping(source = "modePaiement", target = "modePaiement")
    @Mapping(source = "contrat.idContrat", target = "idContrat")
    PaiementResponseDTO toResponseDto(Paiement paiement);

    List<PaiementResponseDTO> toResponseDtoList(List<Paiement> paiements);

    @Mapping(source = "montant", target = "montant")
    @Mapping(source = "datePaiement", target = "datePaiement")
    @Mapping(source = "modePaiement", target = "modePaiement")
    @Mapping(target = "idPaiement", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Paiement toEntity(PaiementRequestDTO request);
}
