package tn.mahdi.lena.mahdimz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.mahdi.lena.mahdimz.Entity.Restaurant;

import java.util.List;
import java.util.Optional;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    List<Restaurant> findByNbPlacesMaxGreaterThanAndChaineRestaurationDateCreationBefore(Long nbPlacesMax, java.time.LocalDate before);

    Optional<Restaurant> findByNom(String nom);

    // Fetch restaurants with their menus to avoid LazyInitializationException when accessed outside session
    @org.springframework.data.jpa.repository.Query("select distinct r from Restaurant r left join fetch r.menus")
    java.util.List<Restaurant> findAllWithMenus();
}
