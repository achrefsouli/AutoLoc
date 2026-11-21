package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDto {
    @NotBlank
    @Size(max = 20)
    private String immatriculation;
    @NotBlank
    @Size(max = 50)
    private String marque;
    @NotBlank
    @Size(max = 50)
    private String modele;
    @NotNull
    private CategorieVehicule categorie;
    @NotNull
    @PositiveOrZero
    private BigDecimal tarifJournalier;
    @NotNull
    private StatutVehicule statut;
    @Positive
    private Long idAgence;
    private Set<Long> idEquipements;
}
