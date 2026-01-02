package in.voteing.Repository;

import in.voteing.Entity.ElectionResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ElectionResultRepository extends JpaRepository<ElectionResult,Long> {
    Optional<ElectionResult> findByElectionName(String electionName);
}
