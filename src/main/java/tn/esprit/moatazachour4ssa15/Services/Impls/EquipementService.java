package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Equipement;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IEquipementRepository;
import tn.esprit.moatazachour4ssa15.Services.IEquipementService;
import tn.esprit.moatazachour4ssa15.Web.DTO.EquipementRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.EquipementResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.EquipementMapper;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EquipementService implements IEquipementService {

    private final IEquipementRepository equipementRepository;
    private final EquipementMapper equipementMapper;

    @Override
    public EquipementResponseDTO create(EquipementRequestDTO request) {
        validate(request);
        Equipement equipement = equipementMapper.toEntity(request);
        return equipementMapper.toResponseDto(equipementRepository.save(equipement));
    }

    @Override
    public EquipementResponseDTO getById(Long id) {
        return equipementMapper.toResponseDto(findEntity(id));
    }

    @Override
    public EquipementResponseDTO update(Long id, EquipementRequestDTO request) {
        Equipement equipement = findEntity(id);
        validate(request);

        equipement.setLibelle(request.getLibelle());

        return equipementMapper.toResponseDto(equipementRepository.save(equipement));
    }

    @Override
    public void delete(Long id) {
        equipementRepository.delete(findEntity(id));
    }

    @Override
    public List<EquipementResponseDTO> getAll() {
        return equipementMapper.toResponseDtoList(equipementRepository.findAll());
    }

    private Equipement findEntity(Long id) {
        return equipementRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Equipement", id));
    }

    private void validate(EquipementRequestDTO request) {
        if (request.getLibelle() == null || request.getLibelle().isBlank()) {
            throw new IllegalArgumentException("Le libellé de l'équipement est obligatoire");
        }
    }
}
