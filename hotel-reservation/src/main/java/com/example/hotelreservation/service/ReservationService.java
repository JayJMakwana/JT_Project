package com.example.hotelreservation.service;

import com.example.hotelreservation.entity.Reservation;
import com.example.hotelreservation.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    public Reservation createReservation(Reservation reservation) {
        // Validate dates
        if (reservation.getCheckOutDate().isBefore(reservation.getCheckInDate())) {
            throw new RuntimeException("Check-out date must be after check-in date!");
        }

        // Check for conflicting reservations
        List<Reservation> conflicts = reservationRepository.findConflictingReservations(
                reservation.getRoom().getId(),
                reservation.getCheckInDate(),
                reservation.getCheckOutDate()
        );

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Room is not available for the selected dates!");
        }

        return reservationRepository.save(reservation);
    }

    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found!"));
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public List<Reservation> getReservationsByUserId(Long userId) {
        return reservationRepository.findByUserId(userId);
    }

    public List<Reservation> getReservationsByRoomId(Long roomId) {
        return reservationRepository.findByRoomId(roomId);
    }

    public List<Reservation> getReservationsByHotel(Long hotelId) { return reservationRepository.findByRoomHotelId(hotelId); }

    public List<Reservation> getReservationsByCity(String city) {return reservationRepository.findByRoomHotelCity(city); }

    public Reservation updateReservation(Long id, Reservation reservationDetails) {
        Reservation reservation = getReservationById(id);

        // Check for conflicts with new dates
        List<Reservation> conflicts = reservationRepository.findConflictingReservations(
                reservation.getRoom().getId(),
                reservationDetails.getCheckInDate(),
                reservationDetails.getCheckOutDate()
        );

        if (conflicts.size() > 1 || (conflicts.size() == 1 && !conflicts.get(0).getId().equals(id))) {
            throw new RuntimeException("Room is not available for the new dates!");
        }

        reservation.setCheckInDate(reservationDetails.getCheckInDate());
        reservation.setCheckOutDate(reservationDetails.getCheckOutDate());

        return reservationRepository.save(reservation);
    }

    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

}