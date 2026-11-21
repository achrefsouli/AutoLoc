package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import java.util.Optional;

@Service
public class EquipementService {
    private final tn.esprit.autoloc.repository.Equipement equipementRepository;
    private final tn.esprit.autoloc.repository.Vehicule vehiculeRepository;

    public EquipementService(tn.esprit.autoloc.repository.Equipement equipementRepository,
                             tn.esprit.autoloc.repository.Vehicule vehiculeRepository) {
        this.equipementRepository = equipementRepository;
        this.vehiculeRepository = vehiculeRepository;
    }
    public Equipement saveEquipement(Equipement equipement) {
        return this.equipementRepository.save(equipement);
    }
    public List<Equipement> findAllEquipements() {
        return this.equipementRepository.findAll();
    }
    public Optional<Equipement> findEquipementById(Long idEquipement) {
        return this.equipementRepository.findById(idEquipement);
    }
    public Equipement updateEquipement(Equipement equipement) {
        return this.equipementRepository.save(equipement);
    }
    @Transactional
    public void deleteEquipementById(Long idEquipement) {
        this.equipementRepository.findById(idEquipement).ifPresent(equipement -> {
            for (Vehicule vehicule : equipement.getVehicules()) {
                vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(idEquipement));
                this.vehiculeRepository.save(vehicule);
            }
            this.equipementRepository.delete(equipement);
        });
    }
    public boolean existsEquipementById(Long idEquipement) {
        return this.equipementRepository.existsById(idEquipement);
    }
}
