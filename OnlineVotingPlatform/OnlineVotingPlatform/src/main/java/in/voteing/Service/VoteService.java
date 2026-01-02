package in.voteing.Service;
import in.voteing.Entity.Candidate;
import in.voteing.Entity.Vote;
import in.voteing.Entity.Voter;
import in.voteing.Exception.ResourceNotFoundException;
import in.voteing.Exception.VoteNotAllowedException;
import in.voteing.Repository.CandidateRepository;
import in.voteing.Repository.VoteRepository;
import in.voteing.Repository.VoterRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoteService {
    private VoteRepository voteRepository;
    private CandidateRepository candidateRepository;
    private VoterRepository voterRepository;
  @Autowired
    public VoteService(VoteRepository voteRepository, CandidateRepository candidateRepository, VoterRepository voterRepository) {
        this.voteRepository = voteRepository;
        this.candidateRepository = candidateRepository;
        this.voterRepository = voterRepository;
    }

@Transactional
    public Vote  castVote(Long voterId,Long candidateId){

       if(!voterRepository.existsById(voterId)){
           throw  new ResourceNotFoundException("voter with id "+voterId+"not exist");
       }
       if(!candidateRepository.existsById(candidateId)){
           throw  new ResourceNotFoundException("candidate with id "+candidateId+"not exist");
       }
       Voter voter= voterRepository.findById(voterId).get();
       if(voter.isHasVoted()){
           throw  new VoteNotAllowedException("Vote with id "+voterId+" already casted");
       }
        Candidate candidate = candidateRepository.findById(candidateId).get();
          Vote vote = new Vote();
          vote.setVoter(voter);
          vote.setCandidate(candidate);
        //  voteRepository.save(vote); // voter has vote field they save vote object to

         candidate.setVoteCount(candidate.getVoteCount()+1);
         candidateRepository.save(candidate);
         voter.setVote(vote);
         voter.setHasVoted(true);
         voterRepository.save(voter);
         return  vote;
    }
    public List<Vote> getAllVotes(){
      return voteRepository.findAll();
    }
}
