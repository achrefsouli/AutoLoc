package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;

import java.util.List;
import java.util.Optional;

@Service
public class ContratService {
    private final tn.esprit.autoloc.repository.Contrat contratRepository;
    private final tn.esprit.autoloc.repository.Reservation reservationRepository;

    public ContratService(tn.esprit.autoloc.repository.Contrat contratRepository,
                          tn.esprit.autoloc.repository.Reservation reservationRepository) {
        this.contratRepository = contratRepository;
        this.reservationRepository = reservationRepository;
    }
    public Contrat saveContrat(Contrat contrat) {
        return this.contratRepository.save(contrat);
    }
    public List<Contrat> findAllContrats() {
        return this.contratRepository.findAll();
    }
    public Optional<Contrat> findContratById(Long idContrat) {
        return this.contratRepository.findById(idContrat);
    }
    public Contrat updateContrat(Contrat contrat) {
        return this.contratRepository.save(contrat);
    }
    @Transactional
    public void deleteContratById(Long idContrat) {
        List<Reservation> reservations = this.reservationRepository.findByContrat_IdContrat(idContrat);
        for (Reservation reservation : reservations) {
            reservation.setContrat(null);
            this.reservationRepository.save(reservation);
        }
        this.contratRepository.deleteById(idContrat);
    }
    public boolean existsContratById(Long idContrat) {
        return this.contratRepository.existsById(idContrat);
    }
}
