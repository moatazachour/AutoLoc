package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Reservation;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IReservationRepository;
import tn.esprit.moatazachour4ssa15.Services.IReservationService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ReservationService implements IReservationService {

    private final IReservationRepository reservationRepository;

    @Override
    public Reservation create(Reservation Reservation) {
        validate(Reservation);
        return reservationRepository.save(Reservation);
    }

    @Override
    public Reservation getById(Long id) {

        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    @Override
    public Reservation update(Reservation Reservation) {
        getById(Reservation.getIdReservation());
        validate(Reservation);
        return reservationRepository.save(Reservation);
    }

    @Override
    public void delete(Long id) {
        reservationRepository.delete(getById(id));
    }

    @Override
    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }

    private void validate(Reservation reservation) {
        if (reservation.getClient() == null) {
            throw new IllegalArgumentException("Le client de la réservation est obligatoire");
        }
        if (reservation.getVehicle() == null) {
            throw new IllegalArgumentException("Le véhicule de la réservation est obligatoire");
        }
        if (reservation.getDateDebut() != null && reservation.getDateFin() != null
                && reservation.getDateFin().isBefore(reservation.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
    }
}
