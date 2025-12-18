package com.example.Tournament.entity;

import com.example.Tournament.ENUMS.TournamentType;

import com.example.Tournament.ENUMS.*;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PreUpdate;
import jakarta.websocket.Decoder.Text;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Tournament {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) /// it generates id
	private Long id;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false, unique = true)
	private String shortCode;

	@Column(columnDefinition = "TEXT")
	private String description;

	private LocalDate startDate;
	private LocalDate endDate;

	@Column(nullable = false )
	private Long organizerId;

	@Enumerated(EnumType.STRING)
	private TournamentType tournamentType;
	private Integer oversPerInnings;

	private Integer maxPlayersperTeam = 50;

	private Boolean userDlrule = false;

	private String ballType;

	@Enumerated(EnumType.STRING)
	private Visibility visibility = Visibility.PUBLIC;

	@Enumerated(EnumType.STRING)
	private Status status = Status.DRAFT;

	private OffsetDateTime createdAt = OffsetDateTime.now();
	private OffsetDateTime updateAt = OffsetDateTime.now();

	@PreUpdate
	public void preUpdate() {

		this.updateAt = OffsetDateTime.now();
	}

}
