package tn.esprit.autoloc.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Reservation extends JpaRepository<tn.esprit.autoloc.domain.Reservation, Long> {
    List<tn.esprit.autoloc.domain.Reservation> findByContrat_IdContrat(Long idContrat);
}
