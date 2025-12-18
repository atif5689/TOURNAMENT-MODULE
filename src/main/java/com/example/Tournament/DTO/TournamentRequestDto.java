package com.example.Tournament.DTO;


import java.time.LocalDate;



import com.example.Tournament.ENUMS.TournamentType;

import ch.qos.logback.core.status.Status;
import lombok.Data;

@Data
public class TournamentRequestDto {


	  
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
	    

}
