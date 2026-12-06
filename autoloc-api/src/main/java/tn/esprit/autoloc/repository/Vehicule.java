package tn.esprit.autoloc.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface Vehicule extends JpaRepository<tn.esprit.autoloc.domain.Vehicule, Long> {
    List<tn.esprit.autoloc.domain.Vehicule> findByMarque(String marque);
    List<tn.esprit.autoloc.domain.Vehicule> findByCategorie(CategorieVehicule categorie);
    List<tn.esprit.autoloc.domain.Vehicule> findByStatut(StatutVehicule statut);
    List<tn.esprit.autoloc.domain.Vehicule> findByMarqueContaining(String chaine);
    List<tn.esprit.autoloc.domain.Vehicule> findByModeleStartingWith(String chaine);
    List<tn.esprit.autoloc.domain.Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    List<tn.esprit.autoloc.domain.Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);
    List<tn.esprit.autoloc.domain.Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);
    List<tn.esprit.autoloc.domain.Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
    List<tn.esprit.autoloc.domain.Vehicule> findByCategorieIn(List<CategorieVehicule> categories);
    List<tn.esprit.autoloc.domain.Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);
    List<tn.esprit.autoloc.domain.Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
    List<tn.esprit.autoloc.domain.Vehicule> findAllByOrderByTarifJournalierDesc();

    @Query("select v from Vehicule v where v.agence.idAgence = :idAgence")
    List<tn.esprit.autoloc.domain.Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("select v.agence.idAgence, count(v) from Vehicule v where v.agence is not null group by v.agence.idAgence")
    List<Object[]> countVehiculesByAgence();
}
