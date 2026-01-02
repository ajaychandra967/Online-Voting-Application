package in.voteing.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @NotBlank(message = " Candidate name is Requried")
    private  String name;
    @NotBlank(message = "Party name is Requried")
    private  String party;

    private  int voteCount;

@OneToMany(mappedBy = "candidate",cascade = CascadeType.ALL)
//candidate hata to uski vote v hatega
//Rule of Spring_Data_ Jpa cascade always put on parent class if parent delete all child should be delete
//if one child delete parent should not deleted
@JsonIgnore
    private List<Vote> vote;
}
