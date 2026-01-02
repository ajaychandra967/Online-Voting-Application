package in.voteing.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VoteResponseDto {
    private  String message;
    private  boolean success;
    private  Long voterId;
    private  Long candidateId;

}
