package in.voteing.Dto;

import lombok.Data;

@Data
public class ElectionResultResponseDto {
    private String electionName;
    private  int totalVotes;
    private Long winnerId;
    private  int winnerVotes;
    private  String winnerName;

}

