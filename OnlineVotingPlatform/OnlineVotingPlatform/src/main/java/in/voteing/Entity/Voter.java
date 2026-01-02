package in.voteing.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Data// iska getter setter null value pe by default wala hi store karta hai agr entity mai value na diya jaye
public class Voter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @NotBlank(message = "Name is Required")
    private  String name;
    @NotBlank(message = "Email is Required")
    @Email(message = "Invalid Email")
    private  String email;

    private  boolean hasVoted=false;

    @OneToOne(mappedBy = "voter", cascade = CascadeType.ALL)
    @JsonIgnore
    private  Vote vote;
}
