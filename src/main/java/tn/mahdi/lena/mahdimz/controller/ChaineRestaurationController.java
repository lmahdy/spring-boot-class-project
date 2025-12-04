package tn.mahdi.lena.mahdimz.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.mahdi.lena.mahdimz.Entity.ChaineRestauration;
import tn.mahdi.lena.mahdimz.Entity.Restaurant;
import tn.mahdi.lena.mahdimz.services.IChaineRestaurationService;

import java.util.List;

@RestController
@RequestMapping("/chaines")
@Tag(name = "Chaines", description = "Gestion des chaines de restauration")
public class ChaineRestaurationController {

    private final IChaineRestaurationService chaineRestaurationService;

    public ChaineRestaurationController(IChaineRestaurationService chaineRestaurationService) {
        this.chaineRestaurationService = chaineRestaurationService;
    }

    @Operation(description = "Affecter un restaurant à une chaine par leurs noms")
    @PostMapping("/affecter-restaurant")
    public ResponseEntity<Restaurant> affecterRestaurantAChaine(
            @RequestParam("nomRestaurant") String nomRestaurant,
            @RequestParam("libelleChaine") String libelleChaine) {
        Restaurant r = chaineRestaurationService.affecterRestaurantAChaineRestauration(nomRestaurant, libelleChaine);
        return r != null ? ResponseEntity.ok(r) : ResponseEntity.notFound().build();
    }

    @Operation(description = "Créer une chaine de restauration")
    @PostMapping
    public ResponseEntity<ChaineRestauration> createChaine(@RequestBody ChaineRestauration chaine) {
        ChaineRestauration saved = chaineRestaurationService.addChaine(chaine);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Operation(description = "Lister toutes les chaines")
    @GetMapping
    public List<ChaineRestauration> getAllChaines() {
        return chaineRestaurationService.retrieveAllChaines();
    }

    @Operation(description = "Récupérer une chaine par id")
    @GetMapping("/{id}")
    public ResponseEntity<ChaineRestauration> getChaine(@PathVariable Long id) {
        ChaineRestauration c = chaineRestaurationService.retrieveChaine(id);
        return c != null ? ResponseEntity.ok(c) : ResponseEntity.notFound().build();
    }
}
