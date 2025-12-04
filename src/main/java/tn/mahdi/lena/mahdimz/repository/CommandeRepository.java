package tn.mahdi.lena.mahdimz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.mahdi.lena.mahdimz.Entity.Client;
import tn.mahdi.lena.mahdimz.Entity.Commande;

import java.time.LocalDate;
import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Long> {

    List<Commande> findByClient(Client client);

    List<Commande> findByClientAndDateCommandeBetween(Client client, LocalDate startDate, LocalDate endDate);

    List<Commande> findByDateCommandeBetweenOrderByNoteDesc(LocalDate startDate, LocalDate endDate);

    // JPQL to get menu and count of commandes per menu ordered by count desc
    @org.springframework.data.jpa.repository.Query("SELECT c.menu, COUNT(c) as cnt FROM Commande c GROUP BY c.menu ORDER BY cnt DESC")
    List<Object[]> findMenuCountsOrderByCountDesc();

    // Count commandes for a given menu
    long countByMenu(tn.mahdi.lena.mahdimz.Entity.Menu menu);

}
