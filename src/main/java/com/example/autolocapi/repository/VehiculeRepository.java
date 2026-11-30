
package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Vehicule;
import com.example.autolocapi.domain.CategorieVehicule;
import com.example.autolocapi.domain.StatutVehicule;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    // ================= KEYWORDS =================

    List<Vehicule> findByMarque(String marque);

    List<Vehicule> findByCategorie(
            CategorieVehicule categorie);

    List<Vehicule> findByStatut(
            StatutVehicule statut);

    List<Vehicule> findByMarqueContaining(
            String marque);

    List<Vehicule> findByModeleStartingWith(
            String modele);

    List<Vehicule> findByTarifJournalierGreaterThan(
            BigDecimal tarif);

    List<Vehicule> findByTarifJournalierLessThan(
            BigDecimal tarif);

    List<Vehicule> findByTarifJournalierGreaterThanEqual(
            BigDecimal tarif);

    List<Vehicule> findByMarqueAndStatut(
            String marque,
            StatutVehicule statut);

    List<Vehicule> findByCategorieOrCategorie(
            CategorieVehicule categorie1,
            CategorieVehicule categorie2);

    List<Vehicule> findByMarqueAndTarifJournalierLessThan(
            String marque,
            BigDecimal tarif);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut);

    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // ================= JPQL =================

    // Scenario 1 : Vehicules appartenant a une agence

    @Query("""
           SELECT v FROM Vehicule v
           WHERE v.agence.idAgence = :idAgence
           """)
    List<Vehicule> getVehiculesByAgence(
            @Param("idAgence") Long idAgence);

    // Scenario 3 : Nombre de vehicules par agence

    @Query("""
           SELECT a.nom, COUNT(v)
           FROM Agence a
           LEFT JOIN a.vehicules v
           GROUP BY a.idAgence, a.nom
           """)
    List<Object[]> countVehiculesByAgence();
}
