package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Maintenance;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IMaintenanceRepository;
import tn.esprit.moatazachour4ssa15.Services.IMaintenanceService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class MaintenanceService implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;

    @Override
    public Maintenance create(Maintenance Maintenance) {
        validate(Maintenance);
        return maintenanceRepository.save(Maintenance);
    }

    @Override
    public Maintenance getById(Long id) {

        return maintenanceRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Maintenace", id));
    }

    @Override
    public Maintenance update(Maintenance Maintenance) {
        getById(Maintenance.getIdMaintenance());
        validate(Maintenance);
        return maintenanceRepository.save(Maintenance);
    }

    @Override
    public void delete(Long id) {
        maintenanceRepository.delete(getById(id));
    }

    @Override
    public List<Maintenance> getAll() {
        return maintenanceRepository.findAll();
    }

    private void validate(Maintenance maintenance) {
        if (maintenance.getVehicule() == null) {
            throw new IllegalArgumentException("Le véhicule de la maintenance est obligatoire");
        }
        if (maintenance.getDateDebut() != null && maintenance.getDateFin() != null
                && maintenance.getDateFin().isBefore(maintenance.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
    }
}
