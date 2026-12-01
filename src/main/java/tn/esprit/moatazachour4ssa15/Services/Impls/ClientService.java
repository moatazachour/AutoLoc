package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Client;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IClientRepository;
import tn.esprit.moatazachour4ssa15.Services.IClientService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ClientService implements IClientService {

    private final IClientRepository clientRepository;

    @Override
    public Client create(Client client) {
        validate(client);
        return clientRepository.save(client);
    }

    @Override
    public Client getById(Long id) {
        return clientRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Client", id));
    }

    @Override
    public Client update(Client client) {
        getById(client.getIdClient());
        validate(client);
        return clientRepository.save((client));
    }

    @Override
    public void delete(Long id) {
        clientRepository.delete(getById(id));
    }

    @Override
    public List<Client> getAll() {
        return clientRepository.findAll();
    }

    private void validate(Client client) {
        if (client.getNumPermis() == null || client.getNumPermis().isBlank()) {
            throw new IllegalArgumentException("Le numéro de permis du client est obligatoire");
        }
    }
}
