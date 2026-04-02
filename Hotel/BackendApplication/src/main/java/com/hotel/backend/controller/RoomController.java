package com.hotel.backend.controller;

import com.hotel.backend.dto.RoomCreateDTO;
import com.hotel.backend.dto.RoomDTO;
import com.hotel.backend.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    public ResponseEntity<List<RoomDTO>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }

    @PostMapping
    public ResponseEntity<RoomDTO> createRoom(@Valid @RequestBody RoomCreateDTO roomCreateDTO) {
        RoomDTO created = roomService.createRoom(roomCreateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomDTO> updateRoomAvailability(@PathVariable Long id,
                                                          @RequestParam Boolean available) {
        RoomDTO updated = roomService.updateRoomAvailability(id, available);
        return ResponseEntity.ok(updated);
    }
}