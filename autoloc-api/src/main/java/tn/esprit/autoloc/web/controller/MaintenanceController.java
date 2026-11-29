package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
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
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.MaintenanceService;
import tn.esprit.autoloc.web.dto.DtoMapper;
import tn.esprit.autoloc.web.dto.MaintenanceDto;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/Maintenance")
public class MaintenanceController {
    private final MaintenanceService maintenanceService;
    private final DtoMapper dtoMapper;
    public MaintenanceController(MaintenanceService maintenanceService, DtoMapper dtoMapper) {
        this.maintenanceService = maintenanceService;
        this.dtoMapper = dtoMapper;
    }
    @PostMapping("/add")
    public Maintenance addMaintenance(@Valid @RequestBody MaintenanceDto maintenanceDto) {
        return maintenanceService.saveMaintenance(dtoMapper.toEntity(maintenanceDto));
    }
    @GetMapping("/getAll")
    public List<Maintenance> getAllMaintenances() {
        return maintenanceService.findAllMaintenances();
    }
    @GetMapping("/get/{idMaintenance}")
    public ResponseEntity<Maintenance> getMaintenanceById(@PathVariable Long idMaintenance) {
        return maintenanceService.findMaintenanceById(idMaintenance)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/update/{idMaintenance}")
    public ResponseEntity<Maintenance> updateMaintenance(@PathVariable Long idMaintenance, @Valid @RequestBody MaintenanceDto maintenanceDto) {
        if (!maintenanceService.existsMaintenanceById(idMaintenance)) {
            return ResponseEntity.notFound().build();
        }
        Maintenance maintenance = dtoMapper.toEntity(maintenanceDto);
        maintenance.setIdMaintenance(idMaintenance);
        return ResponseEntity.ok(maintenanceService.updateMaintenance(maintenance));
    }
    @DeleteMapping("/delete/{idMaintenance}")
    public ResponseEntity<Void> deleteMaintenance(@PathVariable Long idMaintenance) {
        if (!maintenanceService.existsMaintenanceById(idMaintenance)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        maintenanceService.deleteMaintenanceById(idMaintenance);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/dateFinEntre")
    public List<Maintenance> findMaintenancesDateFinEntre(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return maintenanceService.findMaintenancesDateFinEntre(debut, fin);
    }
}
