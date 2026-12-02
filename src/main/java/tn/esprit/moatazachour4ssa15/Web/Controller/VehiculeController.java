package tn.esprit.moatazachour4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.moatazachour4ssa15.Domain.Vehicule;
import tn.esprit.moatazachour4ssa15.Services.IVehiculeService;
import tn.esprit.moatazachour4ssa15.Web.DTO.VehiculeDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.VehiculeMapper;

import java.util.List;

@Tag(name = "Véhicules", description = "Gestion des véhicules")
@RequestMapping("vehicules")
@RestController
@RequiredArgsConstructor
public class VehiculeController {
    private final IVehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @Operation(summary = "Lister les véhicules")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    })
    @GetMapping
    public List<VehiculeDTO> findAll() {
        return vehiculeMapper.toDtoList(vehiculeService.getAll());
    }

    @Operation(summary = "Consulter un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @GetMapping("/{id}")
    public VehiculeDTO findById(
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.getById(id));
    }

    @Operation(summary = "Créer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@RequestBody Vehicule vehicule) {
        return vehiculeMapper.toDto(vehiculeService.create(vehicule));
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public VehiculeDTO update(
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long id,
            @RequestBody Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return vehiculeMapper.toDto(vehiculeService.update(vehicule));
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        vehiculeService.delete(id);
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule affecté à l'agence avec succès"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou agence introuvable")
    })
    @PutMapping("/{idVehicule}/agences/{idAgence}")
    public VehiculeDTO assignVehiculeToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.assignVehiculeToAgence(idVehicule, idAgence));
    }

    @Operation(summary = "Désaffecter un véhicule d'une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule désaffecté de l'agence avec succès"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @PutMapping("/unassignedAgence/{idVehicule}/{idAgence}")
    public VehiculeDTO unassignVehiculeFromAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.unassignedAgence(idVehicule, idAgence));
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement affecté au véhicule avec succès"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public VehiculeDTO assignedToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.assignedToEquipement(idVehicule, idEquipement));
    }

    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement désaffecté du véhicule avec succès"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    @DeleteMapping("/unassignedEquipement/{idVehicule}/{idEquipement}")
    public VehiculeDTO unassignedEquipement(@PathVariable Long idVehicule,
                                            @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.unassignedEquipement(idVehicule, idEquipement));
    }

    @Operation(summary = "Créer un véhicule et l'affecter à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule créé et affecté à l'agence avec succès"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable"),
            @ApiResponse(responseCode = "400", description = "Données du véhicule invalides")
    })
    @PostMapping("/{idAgence}")
    public VehiculeDTO addVehiculeWithEquipementAndAssignToAgence(@RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.addVehiculeWithEquipementAndAssignToAgence(vehicule, idAgence));
    }
}
