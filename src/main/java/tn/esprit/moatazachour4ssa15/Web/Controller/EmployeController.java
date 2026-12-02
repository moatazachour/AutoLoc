package tn.esprit.moatazachour4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.moatazachour4ssa15.Domain.Employee;
import tn.esprit.moatazachour4ssa15.Services.IEmployeeService;
import tn.esprit.moatazachour4ssa15.Web.DTO.EmployeDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.EmployeMapper;

import java.util.List;

@Tag(name = "Employés", description = "Gestion des employés")
@RequestMapping("employes")
@RestController
@RequiredArgsConstructor
public class EmployeController {
    private final IEmployeeService employeeService;
    private final EmployeMapper employeMapper;

    @Operation(summary = "Lister les employés")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des employés")
    })
    @GetMapping
    public List<EmployeDTO> findAll() {
        return employeMapper.toDtoList(employeeService.getAll());
    }

    @Operation(summary = "Consulter un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé trouvé"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable")
    })
    @GetMapping("/{id}")
    public EmployeDTO findById(
            @Parameter(description = "Identifiant de l'employé") @PathVariable Long id) {
        return employeMapper.toDto(employeeService.getById(id));
    }

    @Operation(summary = "Créer un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Employé créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeDTO create(@RequestBody Employee employee) {
        return employeMapper.toDto(employeeService.create(employee));
    }

    @Operation(summary = "Modifier un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé modifié"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public EmployeDTO update(
            @Parameter(description = "Identifiant de l'employé") @PathVariable Long id,
            @RequestBody Employee employee) {
        employee.setIdEmploye(id);
        return employeMapper.toDto(employeeService.update(employee));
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
