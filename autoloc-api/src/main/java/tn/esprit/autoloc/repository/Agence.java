package tn.esprit.autoloc.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Agence extends JpaRepository<tn.esprit.autoloc.domain.Agence, Long> {
    List<tn.esprit.autoloc.domain.Agence> findByVille(String ville);
    List<tn.esprit.autoloc.domain.Agence> findByNomEndingWith(String chaine);
}
