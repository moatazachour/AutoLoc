package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Maintenance;
import tn.esprit.moatazachour4ssa15.Domain.Vehicule;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IMaintenanceRepository;
import tn.esprit.moatazachour4ssa15.Repositories.IVehiculeRepository;
import tn.esprit.moatazachour4ssa15.Services.IMaintenanceService;
import tn.esprit.moatazachour4ssa15.Web.DTO.MaintenanceRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.MaintenanceResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.MaintenanceMapper;

import java.util.List;

@RequiredArgsConstructor
@Service
public class MaintenanceService implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final MaintenanceMapper maintenanceMapper;

    @Override
    public MaintenanceResponseDTO create(MaintenanceRequestDTO request) {
        validate(request);

        Maintenance maintenance = maintenanceMapper.toEntity(request);
        maintenance.setVehicule(findVehicule(request.getIdVehicule()));

        return maintenanceMapper.toResponseDto(maintenanceRepository.save(maintenance));
    }

    @Override
    public MaintenanceResponseDTO getById(Long id) {
        return maintenanceMapper.toResponseDto(findEntity(id));
    }

    @Override
    public MaintenanceResponseDTO update(Long id, MaintenanceRequestDTO request) {
        Maintenance maintenance = findEntity(id);
        validate(request);

        maintenance.setDateDebut(request.getDateDebut());
        maintenance.setDateFin(request.getDateFin());
        maintenance.setDescription(request.getDescription());
        maintenance.setVehicule(findVehicule(request.getIdVehicule()));

        return maintenanceMapper.toResponseDto(maintenanceRepository.save(maintenance));
    }

    @Override
    public void delete(Long id) {
        maintenanceRepository.delete(findEntity(id));
    }

    @Override
    public List<MaintenanceResponseDTO> getAll() {
        return maintenanceMapper.toResponseDtoList(maintenanceRepository.findAll());
    }

    private Maintenance findEntity(Long id) {
        return maintenanceRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Maintenance", id));
    }

    private Vehicule findVehicule(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule).orElseThrow(() ->
                new ResourceNotFoundException("Vehicule", idVehicule));
    }

    private void validate(MaintenanceRequestDTO request) {
        if (request.getIdVehicule() == null) {
            throw new IllegalArgumentException("Le véhicule de la maintenance est obligatoire");
        }
        if (request.getDateDebut() != null && request.getDateFin() != null
                && request.getDateFin().isBefore(request.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
    }
}
