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
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.VehiculeService;
import tn.esprit.autoloc.web.dto.DtoMapper;
import tn.esprit.autoloc.web.dto.VehiculeDto;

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
}
