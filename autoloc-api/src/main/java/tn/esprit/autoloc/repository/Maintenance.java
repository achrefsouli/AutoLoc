package tn.esprit.autoloc.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface Maintenance extends JpaRepository<tn.esprit.autoloc.domain.Maintenance, Long> {
    List<tn.esprit.autoloc.domain.Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);
}
