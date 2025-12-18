package com.example.Tournament.service;

import org.springframework.stereotype.Service;

import com.example.Tournament.DTO.TournamentRequestDto;
import com.example.Tournament.DTO.TournamentResponceDto;
import com.example.Tournament.ENUMS.Status;
import com.example.Tournament.entity.Tournament;
import java.util.List;
import java.util.Optional;

@Service
public interface TournamentService {
	List<TournamentResponceDto> listall();

	TournamentResponceDto createTournament(TournamentRequestDto create);

	TournamentResponceDto getById(Long id);

	Optional<TournamentResponceDto> updateTournament(Long id, TournamentRequestDto updated);

	Void deleteTournament(Long id);
	
//   String findByname(String name);
	TournamentResponceDto findByName(String name);


	List<TournamentResponceDto> search(Long id, String name, String shortCode, String organizerId, Status status);

	
}
