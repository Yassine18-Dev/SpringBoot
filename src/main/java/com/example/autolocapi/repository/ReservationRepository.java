
package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Reservation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {

    // ================= KEYWORDS =================

    List<Reservation> findByDateDebutAfter(
            LocalDate date);

    List<Reservation> findByDateFinBefore(
            LocalDate date);

    // ================= JPQL =================

    // Scenario 2 : Reservations effectuees par un client

    @Query("""
           SELECT r FROM Reservation r
           WHERE r.client.idClient = :idClient
           """)
    List<Reservation> getReservationsByClient(
            @Param("idClient") Long idClient);

    // Scenario 4 : Nombre de reservations par client

    @Query("""
           SELECT c.nom, c.prenom, COUNT(r)
           FROM Client c
           LEFT JOIN c.reservations r
           GROUP BY c.idClient, c.nom, c.prenom
           """)
    List<Object[]> countReservationsByClient();
}
