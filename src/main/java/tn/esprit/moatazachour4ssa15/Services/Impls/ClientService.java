package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Client;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IClientRepository;
import tn.esprit.moatazachour4ssa15.Services.IClientService;
import tn.esprit.moatazachour4ssa15.Web.DTO.ClientRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ClientResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.ClientMapper;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ClientService implements IClientService {

    private final IClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientResponseDTO create(ClientRequestDTO request) {
        validate(request);

        Client client = clientMapper.toEntity(request);
        // La date d'inscription est une donnée serveur : le client ne la fournit jamais.
        client.setDateInscription(LocalDate.now());

        return clientMapper.toResponseDto(clientRepository.save(client));
    }

    @Override
    public ClientResponseDTO getById(Long id) {
        return clientMapper.toResponseDto(findEntity(id));
    }

    @Override
    public ClientResponseDTO update(Long id, ClientRequestDTO request) {
        Client client = findEntity(id);
        validate(request);

        client.setNom(request.getNom());
        client.setPrenom(request.getPrenom());
        client.setEmail(request.getEmail());
        client.setTelephone(request.getTelephone());
        client.setNumPermis(request.getNumPermis());
        // dateInscription est conservée : c'est une donnée serveur, pas une saisie client.

        return clientMapper.toResponseDto(clientRepository.save(client));
    }

    @Override
    public void delete(Long id) {
        clientRepository.delete(findEntity(id));
    }

    @Override
    public List<ClientResponseDTO> getAll() {
        return clientMapper.toResponseDtoList(clientRepository.findAll());
    }

    private Client findEntity(Long id) {
        return clientRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Client", id));
    }

    private void validate(ClientRequestDTO request) {
        if (request.getNumPermis() == null || request.getNumPermis().isBlank()) {
            throw new IllegalArgumentException("Le numéro de permis du client est obligatoire");
        }
    }
}
