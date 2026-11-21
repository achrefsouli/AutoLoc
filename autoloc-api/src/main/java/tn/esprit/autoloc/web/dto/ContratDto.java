package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratDto {
    @NotNull
    @PastOrPresent
    private LocalDate dateSignature;
    @NotNull
    @PositiveOrZero
    private BigDecimal montantTotal;
    @NotNull
    private Boolean valide;
}
