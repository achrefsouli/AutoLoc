package tn.esprit.autoloc.web.dto;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.HashSet;

@Component
public class DtoMapper {

    private final tn.esprit.autoloc.repository.Agence agenceRepository;
    private final tn.esprit.autoloc.repository.Client clientRepository;
    private final tn.esprit.autoloc.repository.Contrat contratRepository;
    private final tn.esprit.autoloc.repository.Equipement equipementRepository;
    private final tn.esprit.autoloc.repository.Vehicule vehiculeRepository;

    public DtoMapper(tn.esprit.autoloc.repository.Agence agenceRepository,
                     tn.esprit.autoloc.repository.Client clientRepository,
                     tn.esprit.autoloc.repository.Contrat contratRepository,
                     tn.esprit.autoloc.repository.Equipement equipementRepository,
                     tn.esprit.autoloc.repository.Vehicule vehiculeRepository) {
        this.agenceRepository = agenceRepository;
        this.clientRepository = clientRepository;
        this.contratRepository = contratRepository;
        this.equipementRepository = equipementRepository;
        this.vehiculeRepository = vehiculeRepository;
    }

    public Agence toEntity(AgenceDto dto) {
        Agence agence = new Agence();
        agence.setNom(dto.getNom());
        agence.setVille(dto.getVille());
        agence.setAdresse(dto.getAdresse());
        agence.setTelephone(dto.getTelephone());
        return agence;
    }

    public Client toEntity(ClientDto dto) {
        Client client = new Client();
        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setEmail(dto.getEmail());
        client.setTelephone(dto.getTelephone());
        client.setNumPermis(dto.getNumPermis());
        client.setDateInscription(dto.getDateInscription());
        return client;
    }

    public Contrat toEntity(ContratDto dto) {
        Contrat contrat = new Contrat();
        contrat.setDateSignature(dto.getDateSignature());
        contrat.setMontantTotal(dto.getMontantTotal());
        contrat.setValide(dto.getValide());
        return contrat;
    }

    public Employe toEntity(EmployeDto dto) {
        Employe employe = new Employe();
        employe.setNom(dto.getNom());
        employe.setPrenom(dto.getPrenom());
        employe.setRole(dto.getRole());
        if (dto.getIdAgence() != null) {
            employe.setAgence(agenceRepository.findById(dto.getIdAgence()).orElse(null));
        }
        return employe;
    }

    public Equipement toEntity(EquipementDto dto) {
        Equipement equipement = new Equipement();
        equipement.setLibelle(dto.getLibelle());
        return equipement;
    }

    public Maintenance toEntity(MaintenanceDto dto) {
        Maintenance maintenance = new Maintenance();
        maintenance.setDescription(dto.getDescription());
        maintenance.setDateDebut(dto.getDateDebut());
        maintenance.setDateFin(dto.getDateFin());
        if (dto.getIdVehicule() != null) {
            maintenance.setVehicule(vehiculeRepository.findById(dto.getIdVehicule()).orElse(null));
        }
        return maintenance;
    }

    public Paiement toEntity(PaiementDto dto) {
        Paiement paiement = new Paiement();
        paiement.setDatePaiement(dto.getDatePaiement());
        paiement.setMontant(dto.getMontant());
        paiement.setModePaiement(dto.getModePaiement());
        if (dto.getIdContrat() != null) {
            paiement.setContrat(contratRepository.findById(dto.getIdContrat()).orElse(null));
        }
        return paiement;
    }

    public Reservation toEntity(ReservationDto dto) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(dto.getDateDebut());
        reservation.setDateFin(dto.getDateFin());
        reservation.setStatut(dto.getStatut());
        if (dto.getIdContrat() != null) {
            reservation.setContrat(contratRepository.findById(dto.getIdContrat()).orElse(null));
        }
        if (dto.getIdClient() != null) {
            reservation.setClient(clientRepository.findById(dto.getIdClient()).orElse(null));
        }
        if (dto.getIdVehicule() != null) {
            reservation.setVehicule(vehiculeRepository.findById(dto.getIdVehicule()).orElse(null));
        }
        return reservation;
    }

    public Vehicule toEntity(VehiculeDto dto) {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(dto.getImmatriculation());
        vehicule.setMarque(dto.getMarque());
        vehicule.setModele(dto.getModele());
        vehicule.setCategorie(dto.getCategorie());
        vehicule.setTarifJournalier(dto.getTarifJournalier());
        vehicule.setStatut(dto.getStatut());
        if (dto.getIdAgence() != null) {
            vehicule.setAgence(agenceRepository.findById(dto.getIdAgence()).orElse(null));
        }
        if (dto.getIdEquipements() != null) {
            vehicule.setEquipements(new HashSet<>(equipementRepository.findAllById(dto.getIdEquipements())));
        }
        return vehicule;
    }
}
