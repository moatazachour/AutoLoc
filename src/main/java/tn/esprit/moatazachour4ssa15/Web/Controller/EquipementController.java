package tn.esprit.moatazachour4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.moatazachour4ssa15.Domain.Equipement;
import tn.esprit.moatazachour4ssa15.Services.IEquipementService;
import tn.esprit.moatazachour4ssa15.Web.DTO.EquipementDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.EquipementMapper;

import java.util.List;

@Tag(name = "Équipements", description = "Gestion des équipements des véhicules")
@RequestMapping("equipements")
@RestController
@RequiredArgsConstructor
public class EquipementController {
    private final IEquipementService equipementService;
    private final EquipementMapper equipementMapper;

    @Operation(summary = "Lister les équipements")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des équipements")
    })
    @GetMapping
    public List<EquipementDTO> findAll() {
        return equipementMapper.toDtoList(equipementService.getAll());
    }

    @Operation(summary = "Consulter un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement trouvé"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    })
    @GetMapping("/{id}")
    public EquipementDTO findById(
            @Parameter(description = "Identifiant de l'équipement") @PathVariable Long id) {
        return equipementMapper.toDto(equipementService.getById(id));
    }

    @Operation(summary = "Créer un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Équipement créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDTO create(@RequestBody Equipement equipement) {
        return equipementMapper.toDto(equipementService.create(equipement));
    }

    @Operation(summary = "Modifier un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement modifié"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public EquipementDTO update(
            @Parameter(description = "Identifiant de l'équipement") @PathVariable Long id,
            @RequestBody Equipement equipement) {
        equipement.setIdEquipement(id);
        return equipementMapper.toDto(equipementService.update(equipement));
    }

    @Operation(summary = "Supprimer un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Équipement supprimé"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant de l'équipement") @PathVariable Long id) {
        equipementService.delete(id);
    }
}
