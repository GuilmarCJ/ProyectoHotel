package com.hotel.backend.service;

import com.hotel.backend.dto.RoomCreateDTO;
import com.hotel.backend.dto.RoomDTO;
import com.hotel.backend.entity.Room;
import com.hotel.backend.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;

    public List<RoomDTO> getAllRooms() {
        return roomRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public RoomDTO createRoom(RoomCreateDTO roomCreateDTO) {
        if (roomRepository.existsByNumber(roomCreateDTO.getNumber())) {
            throw new IllegalArgumentException("Ya existe una habitación con el número " + roomCreateDTO.getNumber());
        }
        Room room = new Room();
        room.setNumber(roomCreateDTO.getNumber());
        room.setType(roomCreateDTO.getType());
        room.setPrice(roomCreateDTO.getPrice());
        room.setAvailable(true);
        Room saved = roomRepository.save(room);
        return convertToDTO(saved);
    }

    @Transactional
    public RoomDTO updateRoomAvailability(Long id, Boolean available) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Habitación no encontrada con id: " + id));
        room.setAvailable(available);
        Room updated = roomRepository.save(room);
        return convertToDTO(updated);
    }

    private RoomDTO convertToDTO(Room room) {
        RoomDTO dto = new RoomDTO();
        dto.setId(room.getId());
        dto.setNumber(room.getNumber());
        dto.setType(room.getType());
        dto.setPrice(room.getPrice());
        dto.setAvailable(room.getAvailable());
        return dto;
    }

    public Room findRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Habitación no encontrada con id: " + id));
    }
}