package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgenceDto {
    @NotBlank
    @Size(max = 10)
    private String nom;
    @NotBlank
    @Size(max = 20)
    private String ville;
    @NotBlank
    @Size(max = 25)
    private String adresse;
    @NotBlank
    @Size(max = 8)
    private String telephone;
}
