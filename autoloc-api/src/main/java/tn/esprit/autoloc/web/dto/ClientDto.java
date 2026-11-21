package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientDto {
    @NotBlank
    @Size(max = 10)
    private String nom;
    @NotBlank
    @Size(max = 10)
    private String prenom;
    @NotBlank
    @Email
    @Size(max = 25)
    private String email;
    @NotBlank
    @Size(max = 25)
    private String telephone;
    @NotBlank
    @Size(max = 8)
    private String numPermis;
    @NotNull
    @PastOrPresent
    private LocalDate dateInscription;
}
