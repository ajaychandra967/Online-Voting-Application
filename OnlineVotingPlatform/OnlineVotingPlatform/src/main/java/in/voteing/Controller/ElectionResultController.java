package in.voteing.Controller;

import in.voteing.Dto.ElectionResultRequestDto;
import in.voteing.Dto.ElectionResultResponseDto;
import in.voteing.Entity.ElectionResult;
import in.voteing.Service.ElectionResultService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/election-result")
@CrossOrigin
public class ElectionResultController {

    private ElectionResultService electionResultService;
   @Autowired
    public ElectionResultController(ElectionResultService electionResultService) {
        this.electionResultService = electionResultService;
    }
   @PostMapping("/declare")
    public ResponseEntity<ElectionResultResponseDto> declareResult(@RequestBody @Valid ElectionResultRequestDto electionResultRequestDto){
        ElectionResult result= electionResultService.declearElectionResult(electionResultRequestDto.getElectonName());

        ElectionResultResponseDto responseDto = new ElectionResultResponseDto();
        responseDto.setElectionName(result.getElectionName());
        responseDto.setTotalVotes(result.getTotalVotes());
        responseDto.setWinnerId(result.getWinnerId());
        responseDto.setWinnerVotes(result.getWinner().getVoteCount());
        responseDto.setWinnerName(result.getWinnerName());
        return  ResponseEntity.ok(responseDto);
    }
    @GetMapping
    public  ResponseEntity<List<ElectionResult>> allResult(){
        List<ElectionResult> allResult= electionResultService.getAllResult();
        return  new ResponseEntity<>(allResult, HttpStatus.OK);
    }

}
