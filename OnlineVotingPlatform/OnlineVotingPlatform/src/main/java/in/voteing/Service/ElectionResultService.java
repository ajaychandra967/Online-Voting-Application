package in.voteing.Service;

import in.voteing.Entity.Candidate;
import in.voteing.Entity.ElectionResult;
import in.voteing.Exception.ResourceNotFoundException;
import in.voteing.Repository.CandidateRepository;
import in.voteing.Repository.ElectionResultRepository;
import in.voteing.Repository.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ElectionResultService {
    private CandidateRepository candidateRepository;
    private VoteRepository voteRepository;
    private ElectionResultRepository electionResultRepository;
   @Autowired
    public ElectionResultService(CandidateRepository candidateRepository, VoteRepository voteRepository, ElectionResultRepository electionResultRepository) {
        this.candidateRepository = candidateRepository;
        this.voteRepository = voteRepository;
        this.electionResultRepository = electionResultRepository;
    }
 public ElectionResult declearElectionResult(String electionName){
       // 1. Check already result is present or not
       Optional<ElectionResult>exitingResult=electionResultRepository.findByElectionName(electionName);
       if(exitingResult.isPresent())
       {
           return  exitingResult.get();
       }
     // 2.checking the vote hua hai ya nhhi....
     if( voteRepository.count()==0){
         throw new IllegalStateException("cannot declear the result as no votes have casted");
     }
      //3. Vote hua uske baad candidate ki list nikle votecount descinding order mai
     List<Candidate>allCandidate= candidateRepository.findAllByOrderByVoteCountDesc();
     if(allCandidate.isEmpty())
     {
         throw  new ResourceNotFoundException("candidates not avilable");
     }
     //3 winner candidate set nikle

     Candidate winner=allCandidate.get(0);

     // 4 total Vote kitne hue Election mai ye nikle
     int totalVote=0;
     for(Candidate candidate: allCandidate)
     {
         totalVote+=candidate.getVoteCount();
     }
     // Fir last database mai ElectionResultTable mai save karre
     ElectionResult electionResult= new ElectionResult();
     electionResult.setElectionName(electionName);
     electionResult.setWinner(winner);
     electionResult.setTotalVotes(totalVote);
     return  electionResultRepository.save(electionResult);

 }

 // Returning  ALL RESULT
 public List<ElectionResult> getAllResult(){
       return electionResultRepository.findAll();
 }




}
