package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Contrat;
import tn.esprit.moatazachour4ssa15.Domain.Paiement;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IContratRepository;
import tn.esprit.moatazachour4ssa15.Services.IContratService;
import tn.esprit.moatazachour4ssa15.Web.DTO.ContratRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ContratResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.PaiementRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.ContratMapper;
import tn.esprit.moatazachour4ssa15.Web.Mapper.PaiementMapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ContratService implements IContratService {

    private final IContratRepository contratRepository;
    private final ContratMapper contratMapper;
    private final PaiementMapper paiementMapper;

    @Override
    public ContratResponseDTO create(ContratRequestDTO request) {
        validate(request);

        Contrat contrat = contratMapper.toEntity(request);
        // Données serveur : la date de signature est celle du jour et un nouveau
        // contrat n'est jamais validé d'office.
        contrat.setDateSignature(LocalDate.now());
        contrat.setValide(false);

        // Les paiements fournis à la création sont rattachés par le service.
        if (request.getPaiements() != null) {
            List<Paiement> paiements = new ArrayList<>();
            for (PaiementRequestDTO paiementRequest : request.getPaiements()) {
                Paiement paiement = paiementMapper.toEntity(paiementRequest);
                paiement.setContrat(contrat);
                paiements.add(paiement);
            }
            contrat.setPaiements(paiements);
        }

        return contratMapper.toResponseDto(contratRepository.save(contrat));
    }

    @Override
    public ContratResponseDTO getById(Long id) {
        return contratMapper.toResponseDto(findEntity(id));
    }

    @Override
    public ContratResponseDTO update(Long id, ContratRequestDTO request) {
        Contrat existingContrat = findEntity(id);

        validate(request);

        // Pour l'instant seul le montant est modifiable par le client : la date de
        // signature et la validation restent des décisions du service.
        existingContrat.setMontantTotal(request.getMontantTotal());

        return contratMapper.toResponseDto(contratRepository.save(existingContrat));
    }

    @Override
    public void delete(Long id) {
        contratRepository.delete(findEntity(id));
    }

    @Override
    public List<ContratResponseDTO> getAll() {
        return contratMapper.toResponseDtoList(contratRepository.findAll());
    }

    private Contrat findEntity(Long id) {
        return contratRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Contrat", id));
    }

    private void validate(ContratRequestDTO request) {
        if (request.getMontantTotal() == null || request.getMontantTotal().signum() < 0) {
            throw new IllegalArgumentException("Le montant total du contrat doit être positif");
        }
    }
}
