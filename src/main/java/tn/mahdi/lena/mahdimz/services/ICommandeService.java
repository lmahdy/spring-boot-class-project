package tn.mahdi.lena.mahdimz.services;

import tn.mahdi.lena.mahdimz.Entity.Commande;

import java.time.LocalDate;
import java.util.List;

public interface ICommandeService {

    List<Commande> retrieveAllCommandes();
    Commande addCommande(Commande commande);
    Commande updateCommande(Commande commande);
    Commande retrieveCommande(Long idCommande);
    void removeCommande(Long idCommande);

    List<Commande> findCommandesByClientId(Long clientId);
     List<Commande> findByClientAndDateRange(Long clientId, LocalDate start, LocalDate end);
    List<Commande> findTopRatedCommandesInDateRange(LocalDate start, LocalDate end);
}
