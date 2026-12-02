package tn.esprit.moatazachour4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.moatazachour4ssa15.Domain.Client;
import tn.esprit.moatazachour4ssa15.Services.IClientService;
import tn.esprit.moatazachour4ssa15.Web.DTO.ClientDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.ClientMapper;

import java.util.List;

@Tag(name = "Clients", description = "Gestion des clients")
@RequestMapping("clients")
@RestController
@RequiredArgsConstructor
public class ClientController {
    private final IClientService clientService;
    private final ClientMapper clientMapper;

    @Operation(summary = "Lister les clients")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des clients")
    })
    @GetMapping
    public List<ClientDTO> findAll() {
        return clientMapper.toDtoList(clientService.getAll());
    }

    @Operation(summary = "Consulter un client")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Client trouvé"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    @GetMapping("/{id}")
    public ClientDTO findById(
            @Parameter(description = "Identifiant du client") @PathVariable Long id) {
        return clientMapper.toDto(clientService.getById(id));
    }

    @Operation(summary = "Créer un client")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Client créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDTO create(@RequestBody Client client) {
        return clientMapper.toDto(clientService.create(client));
    }

    @Operation(summary = "Modifier un client")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Client modifié"),
            @ApiResponse(responseCode = "404", description = "Client introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public ClientDTO update(
            @Parameter(description = "Identifiant du client") @PathVariable Long id,
            @RequestBody Client client) {
        client.setIdClient(id);
        return clientMapper.toDto(clientService.update(client));
    }

    @Operation(summary = "Supprimer un client")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Client supprimé"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant du client") @PathVariable Long id) {
        clientService.delete(id);
    }
}
