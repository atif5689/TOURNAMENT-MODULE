
package com.example.Tournament.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Tournament.DTO.TournamentRequestDto;
import com.example.Tournament.DTO.TournamentResponceDto;
import com.example.Tournament.ENUMS.Status;
import com.example.Tournament.Exception.DuplicateResourceException;
import com.example.Tournament.Exception.ResourceNotFoundException;
import com.example.Tournament.Mapper.TournamentMapper;
import com.example.Tournament.Repository.TournamentRepo;
import com.example.Tournament.entity.Tournament;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class serviceImpl implements TournamentService {

	private final TournamentRepo repository;
	private final TournamentMapper tournamentMapper;
//	private final TournamentRequestDto dto;

	// Create Tournament
	@Override
	public TournamentResponceDto createTournament(TournamentRequestDto tourDto) {
		Tournament tournament = tournamentMapper.toEntity(tourDto);

		if (repository.existsByShortCode(tournament.getShortCode())) {
			throw new DuplicateResourceException("Shortcode already exists" + tournament.getShortCode());
		}

		Tournament savedTournament = repository.save(tournament);
		return tournamentMapper.toResponseDto(savedTournament);
	}

	// Get Tournament by ID
	@Override
	public TournamentResponceDto getById(Long id) {
		Tournament tournament = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Tournament not found with ID: " + id));
		return tournamentMapper.toResponseDto(tournament);
	}

	// Update Tournament using MapStruct partial update
	@Override
	public Optional<TournamentResponceDto> updateTournament(Long id, TournamentRequestDto updatedDto) {
		return repository.findById(id).map(existing -> {
			// MapStruct ko use null values ignore update
			tournamentMapper.updateTournamentFromDto(updatedDto, existing);
			Tournament updatedTournament = repository.save(existing);
			return tournamentMapper.toResponseDto(updatedTournament);
		});
	}

	// Delete Tournament
	@Override
	public Void deleteTournament(Long id) {
		if (!repository.existsById(id)) {
			throw new ResourceNotFoundException("Tournament not found with ID: " + id);
		}
		repository.deleteById(id);
		return null;
	}

	// List All Tournaments
	@Override
	public List<TournamentResponceDto> listall() {
		return repository.findAll().stream().map(tournamentMapper::toResponseDto).collect(Collectors.toList());
	}

	@Override
	public List<TournamentResponceDto> search(Long id, String name, String shortCode, String organizerId,
			Status status) {

		try {
			name = (name != null && !name.trim().isEmpty()) ? name.trim() : null; ///// name

			shortCode = (shortCode != null && !shortCode.trim().isEmpty()) ? shortCode.trim() : null; //// shortcode

			organizerId = (organizerId != null && !organizerId.trim().isEmpty()) ? organizerId.trim() : null; /////// organizerId

			List<Tournament> results = repository.search(id, name, shortCode, organizerId, status);

			// if shortCode was provided but not found
			if (shortCode != null && results.isEmpty()) {
				throw new ResourceNotFoundException("Tournament not found for shortCode: " + shortCode);
			}

			return results.stream().map(tournamentMapper::toResponseDto).collect(Collectors.toList());

		} catch (Exception e) {
			throw new RuntimeException("Search failed: " + e.getMessage());
		}
	}





	@Override
	public TournamentResponceDto findByName(String name) {

	    Tournament tournament = repository.findByName(name)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Tournament not found with name: " + name));

	    return tournamentMapper.toResponseDto(tournament);
	}
	



}
