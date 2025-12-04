package tn.mahdi.lena.mahdimz.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import tn.mahdi.lena.mahdimz.Entity.Commande;
import tn.mahdi.lena.mahdimz.services.ICommandeService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/commandes")
@Tag(name = "Commandes", description = "Gestion des commandes (CRUD + recherches)")
public class CommandeController {

    private final ICommandeService commandeService;

    public CommandeController(ICommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @Operation(summary = "Lister toutes les commandes")
    @GetMapping
    public List<Commande> getAll() {
        return commandeService.retrieveAllCommandes();
    }

    @Operation(summary = "Récupérer une commande par son id")
    @GetMapping("/{id}")
    public ResponseEntity<Commande> getOne(@PathVariable Long id) {
        Commande c = commandeService.retrieveCommande(id);
        return c != null ? ResponseEntity.ok(c) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Créer une nouvelle commande")
    @PostMapping
    public ResponseEntity<Commande> create(@RequestBody Commande commande) {
        Commande saved = commandeService.addCommande(commande);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Operation(summary = "Mettre à jour une commande existante")
    @PutMapping("/{id}")
    public ResponseEntity<Commande> update(@PathVariable Long id, @RequestBody Commande commande) {
        commande.setIdCommande(id);
        Commande updated = commandeService.updateCommande(commande);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Supprimer une commande par id")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        commandeService.removeCommande(id);
        return ResponseEntity.noContent().build();
    }

    // Search: commandes by client id
    @Operation(summary = "Lister les commandes d'un client")
    @GetMapping("/by-client/{clientId}")
    public List<Commande> byClient(@PathVariable Long clientId) {
        return commandeService.findCommandesByClientId(clientId);
    }

    // Search: commandes for a client in a date range
    @Operation(summary = "Lister les commandes d'un client entre deux dates")
    @GetMapping("/by-client/{clientId}/between")
    public List<Commande> byClientBetween(@PathVariable Long clientId,
                                          @RequestParam("start") LocalDate start,
                                          @RequestParam("end") LocalDate end) {
        return commandeService.findByClientAndDateRange(clientId, start, end);
    }

    // Search: top rated commandes in date range (ordered by note desc)
    @Operation(summary = "Lister les commandes les mieux notées dans une plage de dates")
    @GetMapping("/top-rated")
    public List<Commande> topRatedBetween(@RequestParam("start") LocalDate start,
                                          @RequestParam("end") LocalDate end) {
        return commandeService.findTopRatedCommandesInDateRange(start, end);
    }
}