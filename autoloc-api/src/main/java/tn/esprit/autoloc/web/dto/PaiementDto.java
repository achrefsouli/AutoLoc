package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.modePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaiementDto {
    @NotNull
    @PastOrPresent
    private LocalDate datePaiement;
    @NotNull
    @PositiveOrZero
    private BigDecimal montant;
    @NotNull
    private modePaiement modePaiement;
    @Positive
    private Long idContrat;
}
