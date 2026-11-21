package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.role;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDto {
    @NotBlank
    @Size(max = 10)
    private String nom;
    @NotBlank
    @Size(max = 10)
    private String prenom;
    @NotNull
    private role role;
    @Positive
    private Long idAgence;
}
