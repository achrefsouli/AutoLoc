package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.VehiculeService;
import tn.esprit.autoloc.web.dto.DtoMapper;
import tn.esprit.autoloc.web.dto.VehiculeDto;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/Vehicule")
public class VehiculeController {
    private final VehiculeService vehiculeService;
    private final DtoMapper dtoMapper;
    public VehiculeController(VehiculeService vehiculeService, DtoMapper dtoMapper) {
        this.vehiculeService = vehiculeService;
        this.dtoMapper = dtoMapper;
    }
    @PostMapping("/add")
    public Vehicule addVehicule(@Valid @RequestBody VehiculeDto vehiculeDto) {
        return vehiculeService.saveVehicule(dtoMapper.toEntity(vehiculeDto));
    }
    @GetMapping("/getAll")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.findAllVehicules();
    }
    @GetMapping("/get/{idVehicule}")
    public ResponseEntity<Vehicule> getVehiculeById(@PathVariable Long idVehicule) {
        return vehiculeService.findVehiculeById(idVehicule)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/update/{idVehicule}")
    public ResponseEntity<Vehicule> updateVehicule(@PathVariable Long idVehicule, @Valid @RequestBody VehiculeDto vehiculeDto) {
        if (!vehiculeService.existsVehiculeById(idVehicule)) {
            return ResponseEntity.notFound().build();
        }
        Vehicule vehicule = dtoMapper.toEntity(vehiculeDto);
        vehicule.setIdVehicule(idVehicule);
        return ResponseEntity.ok(vehiculeService.updateVehicule(vehicule));
    }
    @DeleteMapping("/delete/{idVehicule}")
    public ResponseEntity<Void> deleteVehicule(@PathVariable Long idVehicule) {
        if (!vehiculeService.existsVehiculeById(idVehicule)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        vehiculeService.deleteVehiculeById(idVehicule);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/affecterAgence/{idVehicule}/{idAgence}")
    public ResponseEntity<Vehicule> affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        Vehicule vehicule = vehiculeService.affecterVehicule(idVehicule, idAgence);
        if (vehicule == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(vehicule);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public ResponseEntity<Vehicule> affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        Vehicule vehicule = vehiculeService.affecterEquipement(idVehicule, idEquipement);
        if (vehicule == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(vehicule);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public ResponseEntity<Vehicule> desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        Vehicule vehicule = vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
        if (vehicule == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(vehicule);
    }

    @GetMapping("/marque/{marque}")
    public List<Vehicule> findVehiculesByMarque(@PathVariable String marque) {
        return vehiculeService.findVehiculesByMarque(marque);
    }

    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> findVehiculesByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.findVehiculesByCategorie(categorie);
    }

    @GetMapping("/disponibles")
    public List<Vehicule> findVehiculesDisponibles() {
        return vehiculeService.findVehiculesDisponibles();
    }

    @GetMapping("/marqueContient/{chaine}")
    public List<Vehicule> findVehiculesByMarqueContenant(@PathVariable String chaine) {
        return vehiculeService.findVehiculesByMarqueContenant(chaine);
    }

    @GetMapping("/modeleCommence/{chaine}")
    public List<Vehicule> findVehiculesByModeleCommencantPar(@PathVariable String chaine) {
        return vehiculeService.findVehiculesByModeleCommencantPar(chaine);
    }

    @GetMapping("/tarifSuperieur/{tarif}")
    public List<Vehicule> findVehiculesTarifSuperieurA(@PathVariable BigDecimal tarif) {
        return vehiculeService.findVehiculesTarifSuperieurA(tarif);
    }

    @GetMapping("/tarifInferieur/{tarif}")
    public List<Vehicule> findVehiculesTarifInferieurA(@PathVariable BigDecimal tarif) {
        return vehiculeService.findVehiculesTarifInferieurA(tarif);
    }

    @GetMapping("/tarifSuperieurOuEgal/{tarif}")
    public List<Vehicule> findVehiculesTarifSuperieurOuEgalA(@PathVariable BigDecimal tarif) {
        return vehiculeService.findVehiculesTarifSuperieurOuEgalA(tarif);
    }

    @GetMapping("/marqueEtDisponible/{marque}")
    public List<Vehicule> findVehiculesByMarqueEtDisponible(@PathVariable String marque) {
        return vehiculeService.findVehiculesByMarqueEtStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @GetMapping("/categories")
    public List<Vehicule> findVehiculesByCategories(@RequestParam List<CategorieVehicule> categories) {
        return vehiculeService.findVehiculesByCategories(categories);
    }

    @GetMapping("/marqueEtTarifInferieur/{marque}/{tarif}")
    public List<Vehicule> findVehiculesByMarqueEtTarifInferieurA(@PathVariable String marque, @PathVariable BigDecimal tarif) {
        return vehiculeService.findVehiculesByMarqueEtTarifInferieurA(marque, tarif);
    }

    @GetMapping("/disponiblesTriTarifAsc")
    public List<Vehicule> findVehiculesDisponiblesTriTarifAsc() {
        return vehiculeService.findVehiculesDisponiblesTriTarifAsc();
    }

    @GetMapping("/triTarifDesc")
    public List<Vehicule> findVehiculesTriTarifDesc() {
        return vehiculeService.findVehiculesTriTarifDesc();
    }

    @GetMapping("/byAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/countByAgence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
