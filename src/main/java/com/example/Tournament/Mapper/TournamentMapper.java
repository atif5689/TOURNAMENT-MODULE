
package com.example.Tournament.Mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.Tournament.DTO.TournamentRequestDto;
import com.example.Tournament.DTO.TournamentResponceDto;
import com.example.Tournament.entity.Tournament;

@Mapper(componentModel = "spring")
public interface TournamentMapper {
    
    // Convert Request DTO → Entity
    Tournament toEntity(TournamentRequestDto dto);

    // Convert Entity → Response DTO
    TournamentResponceDto toResponseDto(Tournament entity);
    
    // Update existing entity fields (ignore null values)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateTournamentFromDto(TournamentRequestDto dto, @MappingTarget Tournament entity);
}
