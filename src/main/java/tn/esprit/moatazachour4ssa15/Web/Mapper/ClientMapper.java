package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.moatazachour4ssa15.Domain.Client;
import tn.esprit.moatazachour4ssa15.Web.DTO.ClientRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ClientResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ClientResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    /**
     * numPermis est volontairement absent : il reste en base mais n'est
     * jamais exposé par l'API.
     */
    @Mapping(source = "idClient", target = "idClient")
    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "prenom", target = "prenom")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "telephone", target = "telephone")
    @Mapping(source = "dateInscription", target = "dateInscription")
    ClientResponseDTO toResponseDto(Client client);

    List<ClientResponseDTO> toResponseDtoList(List<Client> clients);

    @Mapping(source = "idClient", target = "idClient")
    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "prenom", target = "prenom")
    ClientResumeDTO toResumeDto(Client client);

    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "prenom", target = "prenom")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "telephone", target = "telephone")
    @Mapping(source = "numPermis", target = "numPermis")
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDTO request);
}
