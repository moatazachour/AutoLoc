package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Client;
import tn.esprit.moatazachour4ssa15.Domain.Contrat;
import tn.esprit.moatazachour4ssa15.Domain.Reservation;
import tn.esprit.moatazachour4ssa15.Domain.StatutReservation;
import tn.esprit.moatazachour4ssa15.Domain.Vehicule;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IClientRepository;
import tn.esprit.moatazachour4ssa15.Repositories.IContratRepository;
import tn.esprit.moatazachour4ssa15.Repositories.IReservationRepository;
import tn.esprit.moatazachour4ssa15.Repositories.IVehiculeRepository;
import tn.esprit.moatazachour4ssa15.Services.IReservationService;
import tn.esprit.moatazachour4ssa15.Web.DTO.ReservationRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.ReservationResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.ReservationMapper;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ReservationService implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IContratRepository contratRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public ReservationResponseDTO create(ReservationRequestDTO request) {
        validate(request);

        Reservation reservation = reservationMapper.toEntity(request);
        // Toute nouvelle réservation démarre EN_ATTENTE : le statut est une
        // décision du service, jamais une donnée envoyée par le client.
        reservation.setStatut(StatutReservation.EN_ATTENTE);
        applyRelations(reservation, request);

        return reservationMapper.toResponseDto(reservationRepository.save(reservation));
    }

    @Override
    public ReservationResponseDTO getById(Long id) {
        return reservationMapper.toResponseDto(findEntity(id));
    }

    @Override
    public ReservationResponseDTO update(Long id, ReservationRequestDTO request) {
        Reservation reservation = findEntity(id);
        validate(request);

        reservation.setDateDebut(request.getDateDebut());
        reservation.setDateFin(request.getDateFin());
        applyRelations(reservation, request);

        return reservationMapper.toResponseDto(reservationRepository.save(reservation));
    }

    @Override
    public void delete(Long id) {
        reservationRepository.delete(findEntity(id));
    }

    @Override
    public List<ReservationResponseDTO> getAll() {
        return reservationMapper.toResponseDtoList(reservationRepository.findAll());
    }

    private void applyRelations(Reservation reservation, ReservationRequestDTO request) {
        reservation.setClient(findClient(request.getIdClient()));
        reservation.setVehicle(findVehicule(request.getIdVehicule()));
        reservation.setContrat(request.getIdContrat() == null
                ? null
                : findContrat(request.getIdContrat()));
    }

    private Reservation findEntity(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    private Client findClient(Long idClient) {
        return clientRepository.findById(idClient)
                .orElseThrow(() -> new ResourceNotFoundException("Client", idClient));
    }

    private Vehicule findVehicule(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", idVehicule));
    }

    private Contrat findContrat(Long idContrat) {
        return contratRepository.findById(idContrat)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", idContrat));
    }

    private void validate(ReservationRequestDTO request) {
        if (request.getIdClient() == null) {
            throw new IllegalArgumentException("Le client de la réservation est obligatoire");
        }
        if (request.getIdVehicule() == null) {
            throw new IllegalArgumentException("Le véhicule de la réservation est obligatoire");
        }
        if (request.getDateDebut() != null && request.getDateFin() != null
                && request.getDateFin().isBefore(request.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
    }
}
