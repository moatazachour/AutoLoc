package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import tn.esprit.moatazachour4ssa15.Domain.Client;
import tn.esprit.moatazachour4ssa15.Web.DTO.ClientDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ClientResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientDTO toDto(Client client);

    List<ClientDTO> toDtoList(List<Client> clients);

    ClientResumeDTO toResumeDto(Client client);
}
