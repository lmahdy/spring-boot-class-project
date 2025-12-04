package tn.mahdi.lena.mahdimz.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.mahdi.lena.mahdimz.Entity.Restaurant;
import tn.mahdi.lena.mahdimz.services.IRestaurantService;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
@Tag(name = "Restaurants", description = "Gestion des restaurants")
public class RestaurantController {

    private final IRestaurantService restaurantService;

    public RestaurantController(IRestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @Operation(description = "Créer un restaurant")
    @PostMapping
    public ResponseEntity<Restaurant> createRestaurant(@RequestBody Restaurant restaurant) {
        Restaurant saved = restaurantService.addRestaurant(restaurant);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Operation(description = "Créer un restaurant avec ses menus associés (initialise prixTotal des menus à 0)")
    @PostMapping("/avec-menus")
    public ResponseEntity<Restaurant> createRestaurantWithMenus(@RequestBody Restaurant restaurant) {
        Restaurant saved = restaurantService.ajoutRestaurantEtMenuAssocies(restaurant);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Operation(description = "Lister tous les restaurants")
    @GetMapping
    public List<Restaurant> getAllRestaurants() {
        return restaurantService.retrieveAllRestaurants();
    }

    @Operation(description = "Récupérer un restaurant par id")
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurant(@PathVariable Long id) {
        Restaurant r = restaurantService.retrieveRestaurant(id);
        return r != null ? ResponseEntity.ok(r) : ResponseEntity.notFound().build();
    }
}
