package tn.mahdi.lena.mahdimz.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.mahdi.lena.mahdimz.Entity.Commande;
import tn.mahdi.lena.mahdimz.Entity.Menu;
import tn.mahdi.lena.mahdimz.repository.CommandeRepository;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;

@Service
public class ScheduledTasksService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ScheduledTasksService.class);

    private final CommandeRepository commandeRepository;
    private final tn.mahdi.lena.mahdimz.repository.RestaurantRepository restaurantRepository;

    public ScheduledTasksService(CommandeRepository commandeRepository,
                                 tn.mahdi.lena.mahdimz.repository.RestaurantRepository restaurantRepository) {
        this.commandeRepository = commandeRepository;
        this.restaurantRepository = restaurantRepository;
    }

    // core logic for current year commandes ordered by note
    private void doFindCurrentYearCommandesOrderByNote() {
        Year current = Year.now();
        LocalDate start = LocalDate.of(current.getValue(), 1, 1);
        LocalDate end = LocalDate.of(current.getValue(), 12, 31);

        List<Commande> commandes = commandeRepository.findByDateCommandeBetweenOrderByNoteDesc(start, end);

        if (commandes == null || commandes.isEmpty()) {
            LOGGER.info("Aucune commande trouvée pour l'année {}", current.getValue());
            return;
        }

        for (Commande c : commandes) {
            LOGGER.info("La commande faite le {} d'un montant global de {} a une note de {}",
                    c.getDateCommande(), c.getTotalCommande(), c.getNote());
        }
    }

    // core logic for most ordered menu
    private void doMenuPlusCommande() {
        // For each restaurant determine its most ordered menu
        java.util.List<tn.mahdi.lena.mahdimz.Entity.Restaurant> restaurants = restaurantRepository.findAllWithMenus();
        if (restaurants == null || restaurants.isEmpty()) {
            LOGGER.info("Aucun restaurant trouvé pour déterminer le menu le plus commandé.");
            return;
        }

        for (tn.mahdi.lena.mahdimz.Entity.Restaurant r : restaurants) {
            if (r.getMenus() == null || r.getMenus().isEmpty()) {
                LOGGER.info("Le restaurant '{}' n'a pas de menus référencés.", r.getNom());
                continue;
            }

            tn.mahdi.lena.mahdimz.Entity.Menu bestMenu = null;
            long bestCount = 0L;

            for (tn.mahdi.lena.mahdimz.Entity.Menu m : r.getMenus()) {
                long cnt = commandeRepository.countByMenu(m);
                if (cnt > bestCount) {
                    bestCount = cnt;
                    bestMenu = m;
                }
            }

            if (bestMenu != null && bestCount > 0) {
                LOGGER.info("Le menu le plus commandé dans votre restaurant '{}' est {} commandé {} fois.",
                        r.getNom(), bestMenu.getLibelleMenu(), bestCount);
            } else {
                LOGGER.info("Aucune commande enregistrée pour le restaurant '{}' ou tous les comptes sont à zéro.", r.getNom());
            }
        }
    }

    // Scheduled: run every minute at second 0 for easier testing/demo
    @Scheduled(cron = "0 * * * * ?")
    public void scheduledFindCurrentYearCommandesOrderByNote() {
        doFindCurrentYearCommandesOrderByNote();
    }

    // Scheduled: run every minute at second 5 for easier testing/demo
    @Scheduled(cron = "5 * * * * ?")
    public void scheduledMenuPlusCommande() {
        // use the simple implementation for demonstration/learning
        menuPlusCommande();
    }

    // Public run methods so controller or tests can trigger logic on demand
    public void runFindCurrentYearCommandesOrderByNote() {
        doFindCurrentYearCommandesOrderByNote();
    }

    public void runMenuPlusCommande() {
        menuPlusCommande();
    }

    // Simple, easy-to-read implementation of the assignment requirement.
    // This computes the most-ordered menu across all commandes (global, not per-restaurant)
    // and logs a single sentence in the requested format.
    // It's intentionally small and uses a straightforward count-by-key algorithm.
    @Scheduled(cron = "5 * * * * ?")
    public void menuPlusCommande() {
        List<Commande> all = commandeRepository.findAll();
        if (all == null || all.isEmpty()) {
            LOGGER.info("Aucune commande trouvée pour calculer le menu le plus commandé.");
            return;
        }

        // Count by menu libelle (simple key for demonstration)
        java.util.Map<String, Integer> counts = new java.util.HashMap<>();
        for (Commande c : all) {
            if (c.getMenu() == null) continue;
            String lib = c.getMenu().getLibelleMenu();
            if (lib == null) lib = "<inconnu>";
            counts.merge(lib, 1, Integer::sum);
        }

        if (counts.isEmpty()) {
            LOGGER.info("Aucune commande avec menu renseigné.");
            return;
        }

        // find max
        String best = null;
        int bestCount = 0;
        for (java.util.Map.Entry<String, Integer> e : counts.entrySet()) {
            if (e.getValue() > bestCount) {
                bestCount = e.getValue();
                best = e.getKey();
            }
        }

        if (best != null) {
            LOGGER.info("Le menu le plus commandé dans votre restaurant est {} commandé {} fois.", best, bestCount);
        }
    }
}
