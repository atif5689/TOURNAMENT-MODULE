package com.example.Tournament.DTO;


import java.time.LocalDate;
import java.time.OffsetDateTime;

import com.example.Tournament.ENUMS.TournamentType;
import com.example.Tournament.ENUMS.Visibility;
import com.example.Tournament.ENUMS.Status;

import lombok.Data;

@Data
public class TournamentResponceDto {
	private Long id;
	private String name;
	private String shortCode;
	private String description;
	private LocalDate startDate;
	private LocalDate endDate;
	private Long organizerId;
	private TournamentType tournamentType;
	private Integer oversPerInnings;
	private Integer maxPlayersperTeam;
	private Boolean userDlrule;
	private String ballType;
	private Visibility visibility;
	private Status status;
	private OffsetDateTime createdAt;
	private OffsetDateTime updateAt;
}
