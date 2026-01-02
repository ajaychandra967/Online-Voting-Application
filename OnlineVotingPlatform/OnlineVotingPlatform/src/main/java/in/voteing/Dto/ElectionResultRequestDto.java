package in.voteing.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ElectionResultRequestDto {
    @NotBlank(message = "Election Name is Requried")
    private  String electonName;
}
