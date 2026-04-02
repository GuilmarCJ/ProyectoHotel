package com.hotel.backend.service;

import com.hotel.backend.dto.ReservationCreateDTO;
import com.hotel.backend.dto.ReservationDTO;
import com.hotel.backend.dto.RoomDTO;
import com.hotel.backend.entity.Reservation;
import com.hotel.backend.entity.Room;
import com.hotel.backend.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomService roomService;

    public List<ReservationDTO> getAllReservations() {
        return reservationRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public ReservationDTO createReservation(ReservationCreateDTO createDTO) {
        // Validar fechas
        if (createDTO.getCheckOutDate().isBefore(createDTO.getCheckInDate()) ||
            createDTO.getCheckOutDate().isEqual(createDTO.getCheckInDate())) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la fecha de entrada.");
        }

        // Obtener habitación
        Room room = roomService.findRoomById(createDTO.getRoomId());

        // Verificar disponibilidad general
        if (!room.getAvailable()) {
            throw new IllegalArgumentException("La habitación no está disponible actualmente.");
        }

        // Verificar conflictos de fechas con otras reservas
        List<Reservation> overlapping = reservationRepository.findOverlappingReservations(
                room, createDTO.getCheckInDate(), createDTO.getCheckOutDate());
        if (!overlapping.isEmpty()) {
            throw new IllegalArgumentException("La habitación ya está reservada en las fechas indicadas.");
        }

        // Crear reserva
        Reservation reservation = new Reservation();
        reservation.setCustomerName(createDTO.getCustomerName());
        reservation.setCheckInDate(createDTO.getCheckInDate());
        reservation.setCheckOutDate(createDTO.getCheckOutDate());
        reservation.setRoom(room);

        Reservation saved = reservationRepository.save(reservation);

        // Marcar habitación como no disponible (porque tiene reserva activa)
        room.setAvailable(false);
        roomService.updateRoomAvailability(room.getId(), false);

        return convertToDTO(saved);
    }

    private ReservationDTO convertToDTO(Reservation reservation) {
        ReservationDTO dto = new ReservationDTO();
        dto.setId(reservation.getId());
        dto.setCustomerName(reservation.getCustomerName());
        dto.setCheckInDate(reservation.getCheckInDate());
        dto.setCheckOutDate(reservation.getCheckOutDate());

        RoomDTO roomDTO = new RoomDTO();
        roomDTO.setId(reservation.getRoom().getId());
        roomDTO.setNumber(reservation.getRoom().getNumber());
        roomDTO.setType(reservation.getRoom().getType());
        roomDTO.setPrice(reservation.getRoom().getPrice());
        roomDTO.setAvailable(reservation.getRoom().getAvailable());
        dto.setRoom(roomDTO);

        return dto;
    }
    
    @Transactional
    public void cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada con id: " + id));
        Room room = reservation.getRoom();
        reservationRepository.delete(reservation);
        // Buscar reservas futuras (checkInDate mayor a hoy)
        List<Reservation> futureReservations = reservationRepository.findFutureReservations(room, LocalDate.now());
        if (futureReservations.isEmpty()) {
            room.setAvailable(true);
            roomService.updateRoomAvailability(room.getId(), true);
        }
    }
    
}