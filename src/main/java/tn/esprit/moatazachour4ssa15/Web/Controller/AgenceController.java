package tn.esprit.moatazachour4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.moatazachour4ssa15.Services.IAgenceService;
import tn.esprit.moatazachour4ssa15.Web.DTO.AgenceRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.AgenceResponseDTO;

import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences")
@RequestMapping("agences")
@RestController
@RequiredArgsConstructor
public class AgenceController {
    private final IAgenceService agenceService;

    @Operation(summary = "Lister les agences")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des agences")
    })
    @GetMapping
    public List<AgenceResponseDTO> findAll() {
        return agenceService.getAll();
    }

    @Operation(summary = "Consulter une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence trouvée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @GetMapping("/{id}")
    public AgenceResponseDTO findById(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        return agenceService.getById(id);
    }

    @Operation(summary = "Créer une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Agence créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceResponseDTO create(@RequestBody AgenceRequestDTO request) {
        return agenceService.create(request);
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence modifiée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public AgenceResponseDTO update(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long id,
            @RequestBody AgenceRequestDTO request) {
        return agenceService.update(id, request);
    }

    @Operation(summary = "Supprimer une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Agence supprimée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        agenceService.delete(id);
    }
}
