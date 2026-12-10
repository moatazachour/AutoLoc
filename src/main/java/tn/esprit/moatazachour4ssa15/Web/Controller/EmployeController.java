package tn.esprit.moatazachour4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.moatazachour4ssa15.Services.IEmployeeService;
import tn.esprit.moatazachour4ssa15.Web.DTO.EmployeRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.EmployeResponseDTO;

import java.util.List;

@Tag(name = "Employés", description = "Gestion des employés")
@RequestMapping("employes")
@RestController
@RequiredArgsConstructor
public class EmployeController {
    private final IEmployeeService employeeService;

    @Operation(summary = "Lister les employés")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des employés")
    })
    @GetMapping
    public List<EmployeResponseDTO> findAll() {
        return employeeService.getAll();
    }

    @Operation(summary = "Consulter un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé trouvé"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable")
    })
    @GetMapping("/{id}")
    public EmployeResponseDTO findById(
            @Parameter(description = "Identifiant de l'employé") @PathVariable Long id) {
        return employeeService.getById(id);
    }

    @Operation(summary = "Créer un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Employé créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeResponseDTO create(@RequestBody EmployeRequestDTO request) {
        return employeeService.create(request);
    }

    @Operation(summary = "Modifier un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé modifié"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public EmployeResponseDTO update(
            @Parameter(description = "Identifiant de l'employé") @PathVariable Long id,
            @RequestBody EmployeRequestDTO request) {
        return employeeService.update(id, request);
    }

    @Operation(summary = "Supprimer un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Employé supprimé"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant de l'employé") @PathVariable Long id) {
        employeeService.delete(id);
    }
}
