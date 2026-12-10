package tn.esprit.moatazachour4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.moatazachour4ssa15.Services.IContratService;
import tn.esprit.moatazachour4ssa15.Web.DTO.ContratRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ContratResponseDTO;

import java.util.List;

@Tag(name = "Contrats", description = "Gestion des contrats de location")
@RequestMapping("contrats")
@RestController
@RequiredArgsConstructor
public class ContratController {
    private final IContratService contratService;

    @Operation(summary = "Lister les contrats")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des contrats")
    })
    @GetMapping
    public List<ContratResponseDTO> findAll() {
        return contratService.getAll();
    }

    @Operation(summary = "Consulter un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat trouvé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @GetMapping("/{id}")
    public ContratResponseDTO findById(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        return contratService.getById(id);
    }

    @Operation(summary = "Créer un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contrat créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratResponseDTO create(@RequestBody ContratRequestDTO request) {
        return contratService.create(request);
    }

    @Operation(summary = "Modifier un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat modifié"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public ContratResponseDTO update(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id,
            @RequestBody ContratRequestDTO request) {
        return contratService.update(id, request);
    }

    @Operation(summary = "Supprimer un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Contrat supprimé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        contratService.delete(id);
    }
}
