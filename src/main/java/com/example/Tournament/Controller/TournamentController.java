package com.example.Tournament.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Tournament.DTO.TournamentRequestDto;
import com.example.Tournament.DTO.TournamentResponceDto;
import com.example.Tournament.ENUMS.Status;
import com.example.Tournament.service.TournamentService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TournamentController { 

    private final TournamentService tournamentService;

    // Create Tournament

  
    @PostMapping("/post")
    public ResponseEntity<TournamentResponceDto> createTournament(@RequestBody TournamentRequestDto dto) {
        TournamentResponceDto created = tournamentService.createTournament(dto);
        return ResponseEntity.ok(created);
    }

    // Get All Tournaments
    @GetMapping("/all")
    public ResponseEntity<List<TournamentResponceDto>> getAllTournaments() {
        List<TournamentResponceDto> all = tournamentService.listall();
        return ResponseEntity.ok(all);
    }

    // Get Tournament by ID
    @GetMapping("/{id}")
    public ResponseEntity<TournamentResponceDto> getTournamentById(@PathVariable Long id) {
        TournamentResponceDto tournament = tournamentService.getById(id);
        return ResponseEntity.ok(tournament);
    } 
    
    

    // Update Tournament by ID
    @PutMapping("/{id}")
    public ResponseEntity<Optional<TournamentResponceDto>> updateTournament(
            @PathVariable Long id,
            @RequestBody TournamentRequestDto updatedDto) {

        Optional<TournamentResponceDto> updated = tournamentService.updateTournament(id, updatedDto);
        return ResponseEntity.ok(updated);
    }

    // Delete Tournament by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTournament(@PathVariable Long id) {
        tournamentService.deleteTournament(id);
        return ResponseEntity.ok("Tournament deleted successfully with ID: " + id);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<TournamentResponceDto>> search(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String shortCode,
            @RequestParam(required = false) String organizerId,
            @RequestParam(required = false) Status status
    ) {

        List<TournamentResponceDto> results = tournamentService.search(
                id,
                name,
                shortCode,
                organizerId,
                status
        );

        return ResponseEntity.ok(results);
    }		
    
    

    @GetMapping("/name/{name}")
    public ResponseEntity<TournamentResponceDto> getTournamentByName(
            @PathVariable String name) {

        TournamentResponceDto response = tournamentService.findByName(name);
        return ResponseEntity.ok(response);
    }
    
}
