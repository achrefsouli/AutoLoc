package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
public class VehiculeService {
    private final tn.esprit.autoloc.repository.Vehicule vehiculeRepository;
    private final tn.esprit.autoloc.repository.Agence agenceRepository;
    private final tn.esprit.autoloc.repository.Equipement equipementRepository;

    public VehiculeService(tn.esprit.autoloc.repository.Vehicule vehiculeRepository,
                           tn.esprit.autoloc.repository.Agence agenceRepository,
                           tn.esprit.autoloc.repository.Equipement equipementRepository) {
        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }
    public Vehicule saveVehicule(Vehicule vehicule) {
        return this.vehiculeRepository.save(vehicule);
    }
    public List<Vehicule> findAllVehicules() {
        return this.vehiculeRepository.findAll();
    }
    public Optional<Vehicule> findVehiculeById(Long idVehicule) {
        return this.vehiculeRepository.findById(idVehicule);
    }
    public Vehicule updateVehicule(Vehicule vehicule) {
        return this.vehiculeRepository.save(vehicule);
    }
    public void deleteVehiculeById(Long idVehicule) {
        this.vehiculeRepository.deleteById(idVehicule);
    }
    public boolean existsVehiculeById(Long idVehicule) {
        return this.vehiculeRepository.existsById(idVehicule);
    }

    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = this.vehiculeRepository.findById(idVehicule).orElse(null);
        Agence agence = this.agenceRepository.findById(idAgence).orElse(null);
        if (vehicule != null && agence != null) {
            vehicule.setAgence(agence);
            return this.vehiculeRepository.save(vehicule);
        }
        return null;
    }

    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = this.vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = this.equipementRepository.findById(idEquipement).orElse(null);
        if (vehicule != null && equipement != null) {
            if (vehicule.getEquipements() == null) {
                vehicule.setEquipements(new HashSet<>());
            }
            vehicule.getEquipements().add(equipement);
            return this.vehiculeRepository.save(vehicule);
        }
        return null;
    }

    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = this.vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = this.equipementRepository.findById(idEquipement).orElse(null);
        if (vehicule != null && equipement != null && vehicule.getEquipements() != null) {
            vehicule.getEquipements().removeIf(eq -> eq.getIdEquipement() != null && eq.getIdEquipement().equals(idEquipement));
            return this.vehiculeRepository.save(vehicule);
        }
        return null;
    }

    public List<Vehicule> findVehiculesByMarque(String marque) {
        return this.vehiculeRepository.findByMarque(marque);
    }

    public List<Vehicule> findVehiculesByCategorie(CategorieVehicule categorie) {
        return this.vehiculeRepository.findByCategorie(categorie);
    }

    public List<Vehicule> findVehiculesDisponibles() {
        return this.vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    public List<Vehicule> findVehiculesByMarqueContenant(String chaine) {
        return this.vehiculeRepository.findByMarqueContaining(chaine);
    }

    public List<Vehicule> findVehiculesByModeleCommencantPar(String chaine) {
        return this.vehiculeRepository.findByModeleStartingWith(chaine);
    }

    public List<Vehicule> findVehiculesTarifSuperieurA(BigDecimal tarif) {
        return this.vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    public List<Vehicule> findVehiculesTarifInferieurA(BigDecimal tarif) {
        return this.vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    public List<Vehicule> findVehiculesTarifSuperieurOuEgalA(BigDecimal tarif) {
        return this.vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    public List<Vehicule> findVehiculesByMarqueEtStatut(String marque, StatutVehicule statut) {
        return this.vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }

    public List<Vehicule> findVehiculesByCategories(List<CategorieVehicule> categories) {
        return this.vehiculeRepository.findByCategorieIn(categories);
    }

    public List<Vehicule> findVehiculesByMarqueEtTarifInferieurA(String marque, BigDecimal tarif) {
        return this.vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    public List<Vehicule> findVehiculesDisponiblesTriTarifAsc() {
        return this.vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    public List<Vehicule> findVehiculesTriTarifDesc() {
        return this.vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return this.vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    public List<Object[]> countVehiculesByAgence() {
        return this.vehiculeRepository.countVehiculesByAgence();
    }
}
