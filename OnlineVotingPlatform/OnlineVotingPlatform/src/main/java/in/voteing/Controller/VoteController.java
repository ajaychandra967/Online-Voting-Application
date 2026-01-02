package in.voteing.Controller;

import in.voteing.Dto.VoteRequestDto;
import in.voteing.Dto.VoteResponseDto;
import in.voteing.Entity.Vote;
import in.voteing.Service.VoteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/votes")
public class VoteController {
    private VoteService voteService;
 @Autowired
    public VoteController(VoteService voteService) {
        this.voteService = voteService;
    }
    @PostMapping("/cast")
    public ResponseEntity<VoteResponseDto>voteCasting(@RequestBody @Valid VoteRequestDto voteRequestDto){
     Vote vote= voteService.castVote(voteRequestDto.getVoterId(),voteRequestDto.getCandidateId());
     VoteResponseDto voteResponse= new VoteResponseDto("vote casted successfully",true,vote.getVoterId(),vote.getCandidateId());
     return  new ResponseEntity<>(voteResponse, HttpStatus.OK);
    }
    @GetMapping
    public  ResponseEntity<List<Vote>> getVotes(){
     List<Vote> votes= voteService.getAllVotes();
     return  new ResponseEntity<>(votes,HttpStatus.OK);
    }
}
