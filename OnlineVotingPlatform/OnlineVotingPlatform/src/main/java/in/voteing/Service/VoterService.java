package in.voteing.Service;

import in.voteing.Entity.Candidate;
import in.voteing.Entity.Vote;
import in.voteing.Entity.Voter;
import in.voteing.Exception.DuplicateResourceEXception;
import in.voteing.Exception.ResourceNotFoundException;
import in.voteing.Repository.CandidateRepository;
import in.voteing.Repository.VoterRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoterService {
    private VoterRepository voterRepository;
    private CandidateRepository candidateRepository;

    @Autowired
    public VoterService(VoterRepository voterRepository, CandidateRepository candidateRepository) {
        this.voterRepository = voterRepository;
        this.candidateRepository = candidateRepository;
    }
// Register Voter
    public Voter registerVoter(Voter voter) {
        if (voterRepository.existsByEmail(voter.getEmail())) {
            throw new DuplicateResourceEXception("Voter with email id" + voter.getEmail() + "already Exist");
        }
        return voterRepository.save(voter);
    }
//Geting All Voter
    public List<Voter> getAllVoters() {
        return voterRepository.findAll();
    }
//Geting One Voter
    public Voter getVoterById(Long id) {
        Voter voter = voterRepository.findById(id).orElse(null);
        if (voter == null) {
            throw new ResourceNotFoundException("Voter with id " + id + " Not Found");
        }
        return voter;
    }
    //Updating Voter
    public  Voter updateVoter(Long id , Voter updatedVoter){
        Voter voter = voterRepository.findById(id).orElse(null);
        if (voter == null) {
            throw new ResourceNotFoundException("Voter with id " + id + " Not Found");
        }
        if(updatedVoter.getName()!=null) {
            voter.setName(updatedVoter.getName());
        }
        if(updatedVoter.getEmail()!=null) {
            voter.setEmail(updatedVoter.getEmail());
        }
        return  voterRepository.save(voter);
    }
    //Deleting voter
    @Transactional
    public void deleteVoter(Long id){
        Voter voter = voterRepository.findById(id).orElse(null);
        if (voter == null) {
            throw new ResourceNotFoundException(" Cannot delete Voter with id " + id +" as it does not exist in database");
        }
        //cheacking Voter ne vote dala hai ya nhi
        Vote vote= voter.getVote();
        if(vote!=null){
            Candidate candidate= vote.getCandidate();
            candidate.setVoteCount(candidate.getVoteCount()-1);
            candidateRepository.save(candidate);
        }
        voterRepository.deleteById(id);

    }


}
