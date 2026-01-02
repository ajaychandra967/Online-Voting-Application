package in.voteing.Controller;

import in.voteing.Entity.Candidate;
import in.voteing.Service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/candidate")
@CrossOrigin
public class CandidateController {
    private CandidateService candidateService;

    @Autowired
    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping("/add")
    public ResponseEntity<Candidate> addCandidate(@RequestBody @Valid Candidate candidate) {
        Candidate candidate1 = candidateService.addCandidate(candidate);
        return new ResponseEntity<>(candidate1, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidate() {
        List<Candidate> candidateList = candidateService.getAllCandidate();
        return new ResponseEntity<>(candidateList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getAllCandidate(@PathVariable Long id) {
        Candidate candidate = candidateService.getCandidateById(id);
        return new ResponseEntity<>(candidate, HttpStatus.OK);
    }
    @PutMapping("update/{id}")
    public ResponseEntity<Candidate> updateCandidate(@PathVariable Long id, @RequestBody Candidate updatecandidate){
        Candidate candidate= candidateService.updateCandidate(id,updatecandidate);
        return  new ResponseEntity<>(candidate,HttpStatus.OK);

    }
    @DeleteMapping("/delete/{id}")
    public  ResponseEntity<String> deleteCandidate(@PathVariable Long id){
        candidateService.deleteCandidate(id);
        return  new ResponseEntity<>("Candidate with "+id+" Successfully deleted",HttpStatus.OK);
    }



}