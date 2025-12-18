package com.example.Tournament.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.Tournament.DTO.TournamentRequestDto;
import com.example.Tournament.ENUMS.Status;
import com.example.Tournament.entity.Tournament;

@Repository
public interface TournamentRepo extends JpaRepository<Tournament, Long>   {
	  Optional<Tournament> findByShortCode(String shortCode);
	    boolean existsByShortCode(String shortCode);
	
	    Optional<Tournament> findByName(String name);
	    
	    
	    
	    @Query("SELECT t FROM Tournament t WHERE " +
	            "(:id IS NULL OR t.id = :id) AND " +
	            "(:name IS NULL OR t.name LIKE %:name%) AND " +
	            "(:shortCode IS NULL OR t.shortCode = :shortCode) AND " +
	            "(:organizerId IS NULL OR t.organizerId = :organizerId) AND " +
	            "(:status IS NULL OR t.status = :status)")
	    List<Tournament> search(Long id, String name, String shortCode, String organizerId, Status status);

}
