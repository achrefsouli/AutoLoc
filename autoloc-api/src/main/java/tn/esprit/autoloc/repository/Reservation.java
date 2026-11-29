package tn.esprit.autoloc.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface Reservation extends JpaRepository<tn.esprit.autoloc.domain.Reservation, Long> {
    List<tn.esprit.autoloc.domain.Reservation> findByContrat_IdContrat(Long idContrat);
    List<tn.esprit.autoloc.domain.Reservation> findByDateDebutAfter(LocalDate date);
    List<tn.esprit.autoloc.domain.Reservation> findByDateFinBefore(LocalDate date);
}
