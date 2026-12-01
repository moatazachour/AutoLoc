package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Agence;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IAgenceRepository;
import tn.esprit.moatazachour4ssa15.Services.IAgenceService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AgenceService implements IAgenceService {

    private final IAgenceRepository agenceRepository;

    @Override
    public Agence create(Agence Agence) {
        validate(Agence);
        return agenceRepository.save(Agence);
    }

    @Override
    public Agence getById(Long id) {
        return agenceRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Agence", id));
    }

    @Override
    public Agence update(Agence Agence) {
        getById(Agence.getIdAgence());
        validate(Agence);
        return agenceRepository.save(Agence);
    }

    @Override
    public void delete(Long id) {
        agenceRepository.delete(getById(id));
    }

    @Override
    public List<Agence> getAll() {
        return agenceRepository.findAll();
    }

    private void validate(Agence agence) {
        if (agence.getNom() == null || agence.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'agence est obligatoire");
        }
    }
}
