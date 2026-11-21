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
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.ContratService;
import tn.esprit.autoloc.web.dto.ContratDto;
import tn.esprit.autoloc.web.dto.DtoMapper;

import java.util.List;

@RestController
@RequestMapping("/api/Contrat")
public class ContratController {
    private final ContratService contratService;
    private final DtoMapper dtoMapper;
    public ContratController(ContratService contratService, DtoMapper dtoMapper) {
        this.contratService = contratService;
        this.dtoMapper = dtoMapper;
    }
    @PostMapping("/add")
    public Contrat addContrat(@Valid @RequestBody ContratDto contratDto) {
        return contratService.saveContrat(dtoMapper.toEntity(contratDto));
    }
    @GetMapping("/getAll")
    public List<Contrat> getAllContrats() {
        return contratService.findAllContrats();
    }
    @GetMapping("/get/{idContrat}")
    public ResponseEntity<Contrat> getContratById(@PathVariable Long idContrat) {
        return contratService.findContratById(idContrat)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/update/{idContrat}")
    public ResponseEntity<Contrat> updateContrat(@PathVariable Long idContrat, @Valid @RequestBody ContratDto contratDto) {
        if (!contratService.existsContratById(idContrat)) {
            return ResponseEntity.notFound().build();
        }
        Contrat contrat = dtoMapper.toEntity(contratDto);
        contrat.setIdContrat(idContrat);
        return ResponseEntity.ok(contratService.updateContrat(contrat));
    }
    @DeleteMapping("/delete/{idContrat}")
    public ResponseEntity<Void> deleteContrat(@PathVariable Long idContrat) {
        if (!contratService.existsContratById(idContrat)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        contratService.deleteContratById(idContrat);
        return ResponseEntity.noContent().build();
    }
}
