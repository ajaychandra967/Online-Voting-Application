package in.voteing.Service;

import in.voteing.Entity.Candidate;
import in.voteing.Entity.Vote;
import in.voteing.Exception.ResourceNotFoundException;
import in.voteing.Repository.CandidateRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {
    private CandidateRepository candidateRepository;
    @Autowired
    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    //adding
    public Candidate addCandidate(Candidate candidate){

        return  candidateRepository.save(candidate);
    }

    //geting
    public List<Candidate> getAllCandidate(){

        return  candidateRepository.findAll();
    }

    //get one
    public  Candidate getCandidateById(Long id){
        Candidate candidate= candidateRepository.findById(id).orElse(null);
        if(candidate==null){
            throw  new ResourceNotFoundException("Candidate with id "+id+" not exist");
        }
        return  candidate;
    }

    //update
    public  Candidate updateCandidate(Long id, Candidate updatedCandidate){
        Candidate candidate= getCandidateById(id);
        if(updatedCandidate.getName()!=null)
        {
            candidate.setName(updatedCandidate.getName());
        }
        if(updatedCandidate.getParty()!=null)
        {
            candidate.setParty(updatedCandidate.getParty());
        }
        return  candidateRepository.save(candidate);
    }

    //delete
    public  void deleteCandidate(Long id){
        Candidate candidate= getCandidateById(id);
        List<Vote>votes=candidate.getVote();
       for (Vote v:votes){
           v.setCandidate(null);
       }
     candidate.getVote().clear();
       candidateRepository.delete(candidate);

    }

}