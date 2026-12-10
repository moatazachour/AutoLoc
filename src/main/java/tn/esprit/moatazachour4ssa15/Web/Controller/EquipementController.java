package tn.esprit.moatazachour4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.moatazachour4ssa15.Services.IEquipementService;
import tn.esprit.moatazachour4ssa15.Web.DTO.EquipementRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.EquipementResponseDTO;

import java.util.List;

@Tag(name = "Équipements", description = "Gestion des équipements des véhicules")
@RequestMapping("equipements")
@RestController
@RequiredArgsConstructor
public class EquipementController {
    private final IEquipementService equipementService;

    @Operation(summary = "Lister les équipements")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des équipements")
    })
    @GetMapping
    public List<EquipementResponseDTO> findAll() {
        return equipementService.getAll();
    }

    @Operation(summary = "Consulter un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement trouvé"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    })
    @GetMapping("/{id}")
    public EquipementResponseDTO findById(
            @Parameter(description = "Identifiant de l'équipement") @PathVariable Long id) {
        return equipementService.getById(id);
    }

    @Operation(summary = "Créer un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Équipement créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementResponseDTO create(@RequestBody EquipementRequestDTO request) {
        return equipementService.create(request);
    }

    @Operation(summary = "Modifier un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement modifié"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public EquipementResponseDTO update(
            @Parameter(description = "Identifiant de l'équipement") @PathVariable Long id,
            @RequestBody EquipementRequestDTO request) {
        return equipementService.update(id, request);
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
