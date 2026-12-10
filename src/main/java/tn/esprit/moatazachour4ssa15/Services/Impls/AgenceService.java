package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Agence;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IAgenceRepository;
import tn.esprit.moatazachour4ssa15.Services.IAgenceService;
import tn.esprit.moatazachour4ssa15.Web.DTO.AgenceRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.AgenceResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.AgenceMapper;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AgenceService implements IAgenceService {

    private final IAgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    @Override
    public AgenceResponseDTO create(AgenceRequestDTO request) {
        validate(request);
        Agence agence = agenceMapper.toEntity(request);
        return agenceMapper.toResponseDto(agenceRepository.save(agence));
    }

    @Override
    public AgenceResponseDTO getById(Long id) {
        return agenceMapper.toResponseDto(findEntity(id));
    }

    @Override
    public AgenceResponseDTO update(Long id, AgenceRequestDTO request) {
        Agence agence = findEntity(id);
        validate(request);

        agence.setNom(request.getNom());
        agence.setVille(request.getVille());
        agence.setAdresse(request.getAdresse());
        agence.setTelephone(request.getTelephone());

        return agenceMapper.toResponseDto(agenceRepository.save(agence));
    }

    @Override
    public void delete(Long id) {
        agenceRepository.delete(findEntity(id));
    }

    @Override
    public List<AgenceResponseDTO> getAll() {
        return agenceMapper.toResponseDtoList(agenceRepository.findAll());
    }

    private Agence findEntity(Long id) {
        return agenceRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Agence", id));
    }

    private void validate(AgenceRequestDTO request) {
        if (request.getNom() == null || request.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'agence est obligatoire");
        }
    }
}
