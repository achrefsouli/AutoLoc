package tn.esprit.autoloc.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface Reservation extends JpaRepository<tn.esprit.autoloc.domain.Reservation, Long> {
    List<tn.esprit.autoloc.domain.Reservation> findByContrat_IdContrat(Long idContrat);
    List<tn.esprit.autoloc.domain.Reservation> findByDateDebutAfter(LocalDate date);
    List<tn.esprit.autoloc.domain.Reservation> findByDateFinBefore(LocalDate date);

    @Query("select r from Reservation r where r.client.idClient = :idClient")
    List<tn.esprit.autoloc.domain.Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    @Query("select r.client.idClient, count(r) from Reservation r where r.client is not null group by r.client.idClient")
    List<Object[]> countReservationsByClient();
}
