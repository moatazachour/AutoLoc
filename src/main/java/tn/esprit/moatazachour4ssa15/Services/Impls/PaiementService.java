package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Contrat;
import tn.esprit.moatazachour4ssa15.Domain.Paiement;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IContratRepository;
import tn.esprit.moatazachour4ssa15.Repositories.IPaiementRepository;
import tn.esprit.moatazachour4ssa15.Services.IPaiementService;
import tn.esprit.moatazachour4ssa15.Web.DTO.PaiementRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.PaiementResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.PaiementMapper;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PaiementService implements IPaiementService {

    private final IPaiementRepository paiementRepository;
    private final IContratRepository contratRepository;
    private final PaiementMapper paiementMapper;

    @Override
    public PaiementResponseDTO create(PaiementRequestDTO request) {
        validate(request);

        Paiement paiement = paiementMapper.toEntity(request);
        paiement.setContrat(findContrat(request.getIdContrat()));

        return paiementMapper.toResponseDto(paiementRepository.save(paiement));
    }

    @Override
    public PaiementResponseDTO getById(Long id) {
        return paiementMapper.toResponseDto(findEntity(id));
    }

    @Override
    public PaiementResponseDTO update(Long id, PaiementRequestDTO request) {
        Paiement paiement = findEntity(id);
        validate(request);

        paiement.setMontant(request.getMontant());
        paiement.setDatePaiement(request.getDatePaiement());
        paiement.setModePaiement(request.getModePaiement());
        paiement.setContrat(findContrat(request.getIdContrat()));

        return paiementMapper.toResponseDto(paiementRepository.save(paiement));
    }

    @Override
    public void delete(Long id) {
        paiementRepository.delete(findEntity(id));
    }

    @Override
    public List<PaiementResponseDTO> getAll() {
        return paiementMapper.toResponseDtoList(paiementRepository.findAll());
    }

    private Paiement findEntity(Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paiement", id));
    }

    private Contrat findContrat(Long idContrat) {
        return contratRepository.findById(idContrat)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", idContrat));
    }

    private void validate(PaiementRequestDTO request) {
        if (request.getIdContrat() == null) {
            throw new IllegalArgumentException("Le contrat du paiement est obligatoire");
        }
        if (request.getMontant() == null || request.getMontant().signum() < 0) {
            throw new IllegalArgumentException("Le montant du paiement doit être positif");
        }
    }
}
