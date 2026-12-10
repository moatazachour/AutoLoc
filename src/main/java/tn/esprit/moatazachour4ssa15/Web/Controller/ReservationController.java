package tn.esprit.moatazachour4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.moatazachour4ssa15.Services.IReservationService;
import tn.esprit.moatazachour4ssa15.Web.DTO.ReservationRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ReservationResponseDTO;

import java.util.List;

@Tag(name = "Réservations", description = "Gestion des réservations de véhicules")
@RequestMapping("reservations")
@RestController
@RequiredArgsConstructor
public class ReservationController {
    private final IReservationService reservationService;

    @Operation(summary = "Lister les réservations")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des réservations")
    })
    @GetMapping
    public List<ReservationResponseDTO> findAll() {
        return reservationService.getAll();
    }

    @Operation(summary = "Consulter une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Réservation trouvée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    @GetMapping("/{id}")
    public ReservationResponseDTO findById(
            @Parameter(description = "Identifiant de la réservation") @PathVariable Long id) {
        return reservationService.getById(id);
    }

    @Operation(summary = "Créer une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Réservation créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponseDTO create(@RequestBody ReservationRequestDTO request) {
        return reservationService.create(request);
    }

    @Operation(summary = "Modifier une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Réservation modifiée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public ReservationResponseDTO update(
            @Parameter(description = "Identifiant de la réservation") @PathVariable Long id,
            @RequestBody ReservationRequestDTO request) {
        return reservationService.update(id, request);
    }

    @Operation(summary = "Supprimer une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Réservation supprimée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant de la réservation") @PathVariable Long id) {
        reservationService.delete(id);
    }
}
